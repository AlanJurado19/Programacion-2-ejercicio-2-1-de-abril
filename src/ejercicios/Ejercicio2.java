import java.util.Scanner;

public class Ejercicio2 {

    private String nombre;
    private String paralelo;
    private String cedula;
    private int edad;

    // MATEMATICA, NATURALES, SOCIALES, QUIMICA
    private float[] notas = new float[4];

    public void ingresarDatos() {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese el nombre: ");
        nombre = teclado.nextLine();

        System.out.println("Ingrese el paralelo: ");
        paralelo = teclado.nextLine();

        System.out.println("Ingrese edad: ");
        edad = teclado.nextInt();
        teclado.nextLine(); // limpia el Enter pendiente

        System.out.println("Ingrese cedula: ");
        cedula = teclado.nextLine();

        ingresarNotas();
    }

    public void ingresarNotas() {
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Ingrese la nota de la materia " + (i + 1));
            notas[i] = teclado.nextFloat();
        }
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Paralelo: " + paralelo);
        System.out.println("Edad: " + edad);
        System.out.println("Cedula: " + cedula);

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Materia " + (i + 1) + ": " + notas[i]);
        }

        System.out.println("Promedio: " + promedio());
    }

    public float promedio() {
        float acum = 0;
        for (int i = 0; i < notas.length; i++) {
            acum = acum + notas[i];
        }
        return acum / notas.length;
    }
}