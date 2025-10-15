import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        // Cria objeto Scanner para entrada de dados
        Scanner scanner = new Scanner(System.in);
        
        // Solicita a temperatura em Celsius ao usuário
        System.out.println("=== CONVERSOR DE TEMPERATURA ===");
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();
        
        // Realiza as conversões
        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;
        
        // Exibe os resultados de forma clara e informativa
        System.out.println("\n=== RESULTADOS DA CONVERSÃO ===");
        System.out.println("Temperatura original: " + celsius + " °C");
        System.out.println("Em Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Em Kelvin: " + kelvin + " K");
        System.out.println("================================");
        
        // Fecha o scanner
        scanner.close();
    }
}