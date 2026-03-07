import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();

        int opcion = 0;
        while (opcion != 3) {
            System.out.println("******************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda");
            System.out.println("1) Dólar => Peso Colombiano");
            System.out.println("2) Peso Colombiano => Dólar");
            System.out.println("3) Salir");
            System.out.print("Elija una opción válida: ");

            try {
                opcion = lectura.nextInt();

                if (opcion == 3) break;

                System.out.print("Ingrese el valor que desea convertir: ");
                double valor = lectura.nextDouble();

                if (opcion == 1) {
                    var monedas = consulta.buscarMoneda("USD");
                    double tasa = monedas.conversion_rates().get("COP");
                    System.out.println("El valor " + valor + " [USD] corresponde a: " + (valor * tasa) + " [COP]");
                } else if (opcion == 2) {
                    var monedas = consulta.buscarMoneda("COP");
                    double tasa = monedas.conversion_rates().get("USD");
                    System.out.println("El valor " + valor + " [COP] corresponde a: " + (valor * tasa) + " [USD]");
                }
            } catch (Exception e) {
                System.out.println("Error: Verifique su conexión o los datos ingresados.");
                lectura.nextLine(); // Limpiar el scanner
            }
        }
        System.out.println("¡Programa finalizado con éxito!");
    }
}