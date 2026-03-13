import java.util.Scanner;

public class Doctores {

    int id;
    int edad;
    String nombre;
    String apellido;
    String especialidad;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // leer datos desde teclado

        System.out.println("Registro de doctores");

        System.out.print("Ingrese id del doctor: ");
        int id = sc.nextInt();

        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // limpiar el salto de línea

        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese la especialidad: ");
        String especialidad = sc.nextLine();

        Doctores doctor1 = new Doctores(id, edad, nombre, apellido, especialidad);

        System.out.println("\nMostrar datos del doctor");
        doctor1.mostrarDoctor();

        sc.close();
    }

    public Doctores(int id, int edad, String nombre, String apellido, String especialidad) {

        this.id = id;
        this.edad = edad;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;

    }

    public void mostrarDoctor() {
        System.out.println("Id: " + id);
        System.out.println("Edad: " + edad);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Especialidad: " + especialidad);
    }
}