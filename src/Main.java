import java.util.InputMismatchException;
import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in);
            int opcion;
            ConsultaExchange consulta = new ConsultaExchange();

            String menu = """
                        **********************************************
                        Sea bienvenido/a al Conversor de Moneda =]
                        
                        1) Dólar >> Peso argentino
                        2) Peso argentino >> Dólar
                        3) Dólar >> Real brasileño
                        4) Real brasileño >> Dólar
                        5) Dólar >> Peso colombiano
                        6) Peso colombiano >> Dólar
                        7) Salir
                        
                        **********************************************
                        """;
            do {
                System.out.println(menu);
                System.out.print("Elija una opción válida: ");
                try {
                    opcion = teclado.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida. Por favor ingrese un número.");
                    teclado.nextLine();
                    continue;
                }

                if (opcion == 7) {
                    System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
                    break;
                }

                switch (opcion) {
                    case 1:
                        consulta.convertir("USD", "ARS", teclado);
                        break;
                    case 2:
                        consulta.convertir("ARS", "USD", teclado);
                        break;
                    case 3:
                        consulta.convertir("USD", "BRL", teclado);
                        break;
                    case 4:
                        consulta.convertir("BRL", "USD", teclado);
                        break;
                    case 5:
                        consulta.convertir("USD", "COP", teclado);
                        break;
                    case 6:
                        consulta.convertir("COP", "USD", teclado);
                        break;
                    default:
                        System.out.println("Ingrese una opción valida...");
                }
            } while (true);
        }
    }