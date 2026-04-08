public class Cursos {

    //  Atributos public
    public String nombre;
    public String codigo;
    private int creditos;
    private int horas;

    // Constructor
    public Cursos(String nom, String cod, int cr, int h) {
        nombre = nom;
        codigo = cod;
        creditos = cr;
        horas = h;
    }

    //
    public int totalHoras() {
        return horas * 16;
    }
    // Metodo  mostrar información
    public void mostrarInfo() {
        System.out.println("===========CURSOS===========");
        System.out.println("Curso: " + nombre);
        System.out.println("Codigo: " + codigo);
        System.out.println("Creditos: " + creditos);
        System.out.println("Horas: " + horas);
    }
}