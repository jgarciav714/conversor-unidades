
import java.util.Scanner;

public class ConversorUnidadesCli {

    private final Scanner scanner = new Scanner(System.in);

    public void iniciar() {

        boolean ejecutando = true;

        while (ejecutando) {

            mostrarMenu();

            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    double kilometros = leerDouble("Ingrese los kilometros: ");
                    System.out.printf("Resultado: %.2f millas%n",
                            ConversorUnidades.kilometrosAMillas(kilometros));
                    break;

                case 2:
                    double celsius = leerDouble("Ingrese los grados Celsius: ");
                    System.out.printf("Resultado: %.2f Fahrenheit%n",
                            ConversorUnidades.celsiusAFahrenheit(celsius));
                    break;

                case 3:
                    double kilogramos = leerDouble("Ingrese los kilogramos: ");
                    System.out.printf("Resultado: %.2f libras%n",
                            ConversorUnidades.kilogramosALibras(kilogramos));
                    break;

                case 4:
                    double centimetros = leerDouble("Ingrese los centimetros: ");
                    System.out.printf("Resultado: %.2f pulgadas%n",
                            ConversorUnidades.centimetrosAPulgadas(centimetros));
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el conversor.");
                    ejecutando = false;
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

            if (ejecutando) {
                System.out.println();
            }
        }
    }

    private void mostrarMenu() {

        System.out.println("================================");
        System.out.println("       CONVERSOR DE UNIDADES");
        System.out.println("================================");
        System.out.println("1. Kilometros a millas");
        System.out.println("2. Celsius a Fahrenheit");
        System.out.println("3. Kilogramos a libras");
        System.out.println("4. Centimetros a pulgadas");
        System.out.println("5. Salir");
        System.out.println("================================");
    }

    private int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una opcion numerica valida.");
            }
        }
    }

    private double leerDouble(String mensaje) {

        while (true) {

            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().replace(',', '.');

            try {
                double valor = Double.parseDouble(entrada);

                if (Double.isFinite(valor)) {
                    return valor;
                }

                System.out.println("Ingrese un numero valido.");

            } catch (NumberFormatException e) {
                System.out.println("Entrada incorrecta. Ingrese un valor numerico.");
            }
        }
    }
}
