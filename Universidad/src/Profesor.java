public class Profesor {

    // Atributos
    public String nombre;
    public String titulo;
    private int edad;
    private double sueldo;

    // Constructor
    public Profesor(String n, String t, int e, double s) {
        nombre = n;
        titulo = t;
        edad = e;
        sueldo = s;
    }

    // Metodo mostrar información
    public void mostrarInfo() {
        System.out.println("===========PROFESORES===========");
        System.out.println("Profesor: " + nombre);
        System.out.println("Titulo: " + titulo);
        System.out.println("Edad: " + edad);
        System.out.println("Sueldo: " + sueldo);
    }
}