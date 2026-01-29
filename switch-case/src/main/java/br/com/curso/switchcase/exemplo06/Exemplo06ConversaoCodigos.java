
package br.com.curso.switchcase.exemplo06;

public class Exemplo06ConversaoCodigos {
    public static void main(String[] args) {
        int statusCode = 404;
        String mensagem;

        switch (statusCode) {
            case 200: mensagem = "OK"; break;
            case 201: mensagem = "Criado"; break;
            case 400: mensagem = "Requisição inválida"; break;
            case 404: mensagem = "Não encontrado"; break;
            case 500: mensagem = "Erro interno"; break;
            default: mensagem = "Código desconhecido";
        }

        System.out.println(mensagem);
    }
}
