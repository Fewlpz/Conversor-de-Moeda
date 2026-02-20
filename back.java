import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;

public class back {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Backend de Conversão de Moedas ---");
        System.out.print("Digite a moeda de origem (ex: USD):");
        String from = scanner.next().toUpperCase();

        System.out.print("Digite a moeda de destino (ex: BRL): ");
        String to = scanner.next().toUpperCase();

        try {
            double rate = getExchangeRate(from, to);
            System.out.println("A taxa de câmbio atual de " + from + " para " + to + " é: " + rate);

            System.out.print("Digite o valor a ser convertido: ");
            double amount = scanner.nextDouble();

            double result = amount * rate;
            System.out.printf("Resultado: %.2f %s\n", result, to);

        } catch (Exception e) {
            System.out.println("Erro ao buscar cotação: " + e.getMessage());
        }
        scanner.close();
    }

    public static double getExchangeRate(String from, String to) throws Exception {
        // Usando a AwesomeAPI (gratuita e sem chave)
        String urlString = "https://economia.awesomeapi.com.br/last/" + from + "-" + to;
        URL url = new URL(urlString);
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader( new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }

        in.close();

        String response = content.toString();
        String searchKey = "\"bid\":\"";
        int startIndex = response.indexOf(searchKey) + searchKey.length();
        int endIndex = response.indexOf("\"", startIndex);
        String bidValue = response.substring(startIndex, endIndex);
        
        return Double.parseDouble(bidValue);


    }
}