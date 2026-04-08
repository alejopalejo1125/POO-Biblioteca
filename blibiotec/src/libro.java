public class Libro {
    private String titulo;
    private String autor;
    private String categoria;
    private int anio;
    private int cantidadEjemplares;

    public Libro() {
        titulo = "Java para ingenieros";
        autor = "Paulo Guerra";
        categoria = "Programación";
        anio = 2024; // Le asignamos un valor ya que estaba vacío
        cantidadEjemplares = 1;
    }

    public String mostrarInformacion() {
        String aux = "";
        // El salto de línea es \n (barra invertida), no /n
        aux += "Titulo: " + titulo + "\n";
        aux += "Autor: " + autor + "\n";
        aux += "Categoria: " + categoria + "\n";
        aux += "Año: " + anio + "\n";
        aux += "Cantidad: " + cantidadEjemplares + "\n";

        return aux; // Es obligatorio devolver la variable aux
    }
}