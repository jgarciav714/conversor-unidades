import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("       CONVERSOR DE UNIDADES");
            System.out.println("================================");
            System.out.println("1. Kilometros a millas");
            System.out.println("2. Celsius a Fahrenheit");
            System.out.println("3. Kilogramos a libras");
            System.out.println("4. Centimetros a pulgadas");
            System.out.println("5. Salir");
            System.out.println("================================");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese los kilometros: ");
                    double kilometros = scanner.nextDouble();
                    System.out.printf("Resultado: %.2f millas%n",
                            ConversorUnidades.kilometrosAMillas(kilometros));
                    break;

                case 2:
                    System.out.print("Ingrese los grados Celsius: ");
                    double celsius = scanner.nextDouble();
                    System.out.printf("Resultado: %.2f Fahrenheit%n",
                            ConversorUnidades.celsiusAFahrenheit(celsius));
                    break;

                case 3:
                    System.out.print("Ingrese los kilogramos: ");
                    double kilogramos = scanner.nextDouble();
                    System.out.printf("Resultado: %.2f libras%n",
                            ConversorUnidades.kilogramosALibras(kilogramos));
                    break;

                case 4:
                    System.out.print("Ingrese los centimetros: ");
                    double centimetros = scanner.nextDouble();
                    System.out.printf("Resultado: %.2f pulgadas%n",
                            ConversorUnidades.centimetrosAPulgadas(centimetros));
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el conversor.");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}