import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sismos sistema = new Sismos();

        try {
            System.out.print("Ingrese region: ");
            String region = sc.nextLine();

            System.out.print("Ingrese epicentro: ");
            String epicentro = sc.nextLine();

            System.out.print("Ingrese magnitud: ");
            float magnitud = Float.parseFloat(sc.nextLine());

            sistema.agregarSismo(region, epicentro, magnitud);
            System.out.println("Sismo agregado correctamente");
            System.out.println(" ");

        } catch (NumberFormatException e) {
            System.out.println("Error: la magnitud debe ser Float");

        } catch (SismoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Lista de sismos:");
        sistema.mostrarSismos();
    }
}