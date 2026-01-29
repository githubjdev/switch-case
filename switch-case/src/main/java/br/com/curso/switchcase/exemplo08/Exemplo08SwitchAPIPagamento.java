
package br.com.curso.switchcase.exemplo08;

public class Exemplo08SwitchAPIPagamento {
    public static void main(String[] args) {
        String meio = "PIX";
        double valor = 100;

        double taxa = calcularTaxa(meio, valor);
        System.out.println("Valor final: " + (valor + taxa));
    }

    private static double calcularTaxa(String meio, double valor) {
        return switch (meio) {
            case "CARTAO" -> valor * 0.03;
            case "PIX" -> valor * 0.005;
            case "BOLETO" -> 2.50;
            default -> 0.0;
        };
    }
}
