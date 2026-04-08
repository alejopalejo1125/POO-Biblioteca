public class Libro {
    private String titulo;
    private String autor;
    private String categoria;
    private int anio;
    private int cantidadEjemplares;

    // Constructor
    public Libro() {
        this.titulo = "Java para ingenieros";
        this.autor = "Paulo Guerra";
        this.categoria = "Programación";
        this.anio = 2023; // Añadido porque faltaba en tu constructor
        this.cantidadEjemplares = 5;
    }

    // Método para mostrar información
    public String mostrarInformacion() {
        String aux = "";
        aux += "Título: " + titulo + "\n";
        aux += "Autor: " + autor + "\n";
        aux += "Categoría: " + categoria + "\n";
        aux += "Año: " + anio + "\n";
        aux += "Cantidad: " + cantidadEjemplares + " ejemplar(es) \n";
        return aux;
    }

    // Método prestar (Lógica sugerida)
    public int prestar() {
        if (cantidadEjemplares > 0) {
            cantidadEjemplares--;
            System.out.println("Libro prestado con éxito.");
        } else {
            System.out.println("No hay ejemplares disponibles.");
        }
        return cantidadEjemplares;
    }
}