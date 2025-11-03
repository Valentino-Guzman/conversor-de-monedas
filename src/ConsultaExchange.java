import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsultaExchange {
    private static final HttpClient client = HttpClient.newHttpClient();

    Monedas consultaConversion(String unidadValor1, String unidadValor2, double cantidadValor) {
        String apiKey = "7447a8ef22da84da0eef5551";
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/"+ unidadValor1 +"/"+unidadValor2 +"/" + cantidadValor);

        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        HttpResponse<String> response;

        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("No se encontró la moneda a convertir", e);
        }

        String json = response.body();

        return new Gson().fromJson(json, Monedas.class);
    }

    public void convertir(String monedaOrigen, String monedaDestino, Scanner teclado) {
        try {
            System.out.print("Ingrese la cantidad que desea convertir: ");
            double valor = teclado.nextDouble();

            var consulta = consultaConversion(monedaOrigen, monedaDestino, valor);
            System.out.println("El valor de " + valor + monedaOrigen + " corresponde al valor final de => " + consulta.conversion_result() + monedaDestino);
        } catch (InputMismatchException e) {
            System.out.println("Cantidad inválida. Debe ingresar un número (por ejemplo: 10.5 o 10,5).");
            teclado.nextLine();
        } catch (RuntimeException e) {
            System.out.println("Error al realizar la conversión: " + e.getMessage());
        }
    }
}
