
package br.com.curso.switchcase.exemplo01;

public class Exemplo01SwitchInt {
    public static void main(String[] args) {
        int dia = 3;
        String nomeDia;

        switch (dia) {
            case 1: nomeDia = "Domingo"; break;
            case 2: nomeDia = "Segunda"; break;
            case 3: nomeDia = "Terça"; break;
            case 4: nomeDia = "Quarta"; break;
            case 5: nomeDia = "Quinta"; break;
            case 6: nomeDia = "Sexta"; break;
            case 7: nomeDia = "Sábado"; break;
            default: nomeDia = "Dia inválido";
        }

        System.out.println("Dia " + dia + " é: " + nomeDia);
    }
}
