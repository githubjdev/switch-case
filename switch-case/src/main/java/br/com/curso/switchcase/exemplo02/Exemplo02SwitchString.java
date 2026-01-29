
package br.com.curso.switchcase.exemplo02;

public class Exemplo02SwitchString {
    public static void main(String[] args) {
        String comando = "CRIAR";

        switch (comando) {
            case "CRIAR":
                System.out.println("Executando criação...");
                break;
            case "ATUALIZAR":
                System.out.println("Executando atualização...");
                break;
            case "DELETAR":
                System.out.println("Executando exclusão...");
                break;
            default:
                System.out.println("Comando inválido");
        }
    }
}
