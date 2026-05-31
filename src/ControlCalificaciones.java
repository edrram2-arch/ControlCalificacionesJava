public class ControlCalificaciones {

    public String nombre;
    public double[] calificaciones = new double[5];

    public double calcularPromedio(double[] notas) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return suma / notas.length;
    }

    public char obtenerLetraCalificacion(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    public void imprimirResultados(String nom, double[] notas, double prom, char letra) {
        System.out.println("Nombre del estudiante: " + nom);

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + notas[i]);
        }

        System.out.println("Promedio: " + prom);
        System.out.println("Calificación: " + letra);
    }

    public static void main(String[] args) {
        ControlCalificaciones alumno = new ControlCalificaciones();

        alumno.nombre = "Juan Pérez";
        alumno.calificaciones[0] = 85;
        alumno.calificaciones[1] = 90;
        alumno.calificaciones[2] = 78;
        alumno.calificaciones[3] = 92;
        alumno.calificaciones[4] = 88;

        double promedioFinal = alumno.calcularPromedio(alumno.calificaciones);
        char letraFinal = alumno.obtenerLetraCalificacion(promedioFinal);

        alumno.imprimirResultados(alumno.nombre, alumno.calificaciones, promedioFinal, letraFinal);
    }
}
