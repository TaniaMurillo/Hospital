import java.util.Scanner;

public class Pacientes {

    int id;
    int edad;
    String nombre;
    String apellido;
    String enfermedad;
    double altura;


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Registro de Pacientes en el Hospital El Angel");

        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();

        System.out.print("Ingrese edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // salto de linea

        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese enfermedad: ");
        String enfermedad = sc.nextLine();

        System.out.print("Ingrese altura: ");
        double altura = sc.nextDouble();

        Pacientes paciente1 = new Pacientes(id, edad, nombre, apellido, enfermedad, altura);

        System.out.println("\nDATOS DEL PACIENTE");
        paciente1.mostrarPaciente();

        sc.close();
    }

    public Pacientes(int id, int edad, String nombre, String apellido, String enfermedad, double altura) {
        this.id = id;
        this.edad = edad;
        this.nombre = nombre;
        this.apellido = apellido;
        this.enfermedad = enfermedad;
        this.altura = altura;
    }

   
    public void mostrarPaciente() {
        System.out.println("Id: " + id);
        System.out.println("Edad: " + edad);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Enfermedad: " + enfermedad);
        System.out.println("Altura: " + altura);
    }
}