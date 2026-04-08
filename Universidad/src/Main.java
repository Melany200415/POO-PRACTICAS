public class Main {
    public static void main(String[] args) {

        // Estudiantes

        Estudiantes est1 = new Estudiantes(
                "Melany Perugachi",
                "Tecnología en desarrollo de software",
                21,
                8
        );

        Estudiantes est2 = new Estudiantes(
                "Brillith Toapanta",
                "Tecnología Redes y telecomunicaciones",
                20,
                9
        );

        // Cursos
        Cursos curso1 = new Cursos(
                "Programación Orientada a Objetos",
                "TDSD314",
                4,
                5
        );

        Cursos curso2 = new Cursos(
                "Electricidad",
                "TRTD212",
                2,
                3
        );
        // Profesores
        Profesor prof1 = new Profesor("Yadira Franco", "Ingeniera", 40, 1200);
        Profesor prof2 = new Profesor("Sergio Granizo", "Ingeniero", 45, 1300);

        // Mostrar información
        est1.mostrarInfo();
        System.out.println();
        est2.mostrarInfo();
        System.out.println();
        curso1.mostrarInfo();
        System.out.println();
        curso2.mostrarInfo();
        System.out.println();
        prof1.mostrarInfo();
        System.out.println();
        prof2.mostrarInfo();
    }
}