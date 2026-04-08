public class Estudiantes {
    // Atributos
    public String nombre;
    public String carrera;
    private int edad;
    private double notafi;
    // Constructor
    public Estudiantes(String n, String c, int e, double no) {
        nombre = n;
        carrera = c;
        edad = e;
        notafi = no;
    }

    // Metodo Calculo
    public double subirNota() {
        return notafi + 1;
    }
    //Metodo de morstrar
    public void mostrarInfo() {
        System.out.println("===========Estudiantes===========");
        System.out.println("Nombre: "+nombre);
        System.out.println("Carrera: "+carrera);
        System.out.println("Edad: "+edad);
        System.out.println("Nota final: "+notafi);
    }
}
