package bot;

import org.json.JSONArray;
import org.json.JSONObject;

public class LogicaBot {

    private final ClienteApi api = new ClienteApi();

    public String responder(String mensaje) {
        String texto = mensaje.trim();
        String minusculas = texto.toLowerCase();

        try {
            if (minusculas.equals("hola") || minusculas.equals("menu") || minusculas.equals("/start") || minusculas.equals("/ayuda") || minusculas.equals("/help")) {
                return menu();
            }
            if (minusculas.equals("listar") || minusculas.equals("/listar")) return listar();
            if (minusculas.equals("autores") || minusculas.equals("/autores")) return autores();
            if (minusculas.startsWith("buscar ") || minusculas.startsWith("/buscar ")) return buscar(texto);
            if (minusculas.startsWith("agregar ") || minusculas.startsWith("/agregar ")) return agregar(texto);
            return "No entendí. Escribe /start para ver los comandos.";
        } catch (Exception e) {
            return "No pude conectar con la API. Revisa que esté en línea e inténtalo de nuevo.";
        }
    }

    private String menu() {
        return "Hola, soy el bot de la biblioteca. Puedes usar:\n" + "/listar — ver libros\n" + "/buscar ID — consultar un libro\n" + "/autores — consultar autores e IDs\n" + "/agregar título | SECCION | autorId — agregar un libro";
    }

    private String listar() throws Exception {
        String json = api.get("/api/libros");
        if (json == null) return "La API no encontró la ruta de libros.";
        JSONArray libros = new JSONArray(json);
        if (libros.isEmpty()) return "No hay libros registrados.";

        StringBuilder respuesta = new StringBuilder("Libros:\n");
        for (int i = 0; i < libros.length(); i++) {
            JSONObject libro = libros.getJSONObject(i);
            respuesta.append(libro.optInt("id")).append(". ").append(libro.optString("titulo", "Sin título"));
            String autor = nombreAutor(libro);
            if (!autor.equals("Sin autor")) respuesta.append(" — ").append(autor);
            respuesta.append("\n");
        }
        return respuesta.toString();
    }

    private String buscar(String texto) throws Exception {
        String[] partes = texto.trim().split("\\s+");
        if (partes.length != 2 || !partes[1].matches("[1-9][0-9]*")) {
            return "Uso: /buscar ID. El ID debe ser un entero positivo.";
        }
        String json = api.get("/api/libros/" + partes[1]);
        if (json == null) return "No encontré un libro con ese ID.";

        JSONObject libro = new JSONObject(json);
        return "Libro: " + libro.optString("titulo", "Sin título") + "\nID: " + libro.optInt("id") + "\nSección: " + libro.optString("seccion", "Sin sección") + "\nAutor: " + nombreAutor(libro);
    }

    private String nombreAutor(JSONObject libro) {
        Object datoAutor = libro.opt("autor");
        if (datoAutor instanceof JSONObject autor) {
            String nombre = autor.optString("nombre", "").trim();
            if (!nombre.isEmpty()) return nombre;
        }
        String nombreAnterior = libro.optString("autorNombre", "").trim();
        return nombreAnterior.isEmpty() ? "Sin autor" : nombreAnterior;
    }

    private String autores() throws Exception {
        String json = api.get("/api/autores");
        if (json == null) return "La API no encontró la ruta de autores.";
        JSONArray autores = new JSONArray(json);
        if (autores.isEmpty()) return "No hay autores registrados.";

        StringBuilder respuesta = new StringBuilder("Autores:\n");
        for (int i = 0; i < autores.length(); i++) {
            JSONObject autor = autores.getJSONObject(i);
            respuesta.append(autor.optInt("id")).append(". ").append(autor.optString("nombre", "Sin nombre")).append("\n");
            JSONArray librosAutor = autor.optJSONArray("libros");
            if (librosAutor == null || librosAutor.isEmpty()) {
                respuesta.append("  Sin libros registrados\n");
            } else {
                for (int j = 0; j < librosAutor.length(); j++) {
                    JSONObject libro = librosAutor.getJSONObject(j);
                    respuesta.append("  - ").append(libro.optString("titulo", "Sin título")).append("\n");
                }
            }
        }
        return respuesta.toString();
    }

    private String agregar(String texto) throws Exception {
        String datos = texto.trim().replaceFirst("(?i)^/?agregar\\s+", "");
        String[] campos = datos.split("\\|", -1);
        if (campos.length != 3) {
            return "Uso: /agregar título | SECCION | autorId. Secciones: GENERAL, INFANTIL o REFERENCIA.";
        }

        String titulo = campos[0].trim();
        String seccion = campos[1].trim().toUpperCase();
        String idAutor = campos[2].trim();
        if (titulo.isEmpty()) return "El título es obligatorio.";
        if (!seccion.equals("GENERAL") && !seccion.equals("INFANTIL") && !seccion.equals("REFERENCIA")) {
            return "Sección inválida. Usa GENERAL, INFANTIL o REFERENCIA.";
        }
        if (!idAutor.matches("[1-9][0-9]*")) return "autorId debe ser positivo. Consulta los IDs con /autores.";

        JSONObject libro = new JSONObject();
        libro.put("titulo", titulo);
        libro.put("seccion", seccion);
        libro.put("autorId", Long.parseLong(idAutor));
        int estado = api.post("/api/libros", libro.toString());

        if (estado == 200 || estado == 201) return "Libro agregado correctamente: " + titulo;
        if (estado == 401 || estado == 403) return "La API no autorizó el alta. Revisa credenciales.txt.";
        if (estado == 400 || estado == 422) return "La API rechazó los datos. Revisa el título, la sección y el autor.";
        return "La API respondió con el estado " + estado + ".";
    }
}
