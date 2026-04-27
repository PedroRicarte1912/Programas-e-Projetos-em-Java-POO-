/*
 * Recebe lado e altura, calcula area, perimetro, diagonal
 */
package atividade2_poo_pj;


/**
 * Pedro Ricarte
 * Julia Maciel
 * 3F
 * @author PedroRicarte1912
 */
import java.util.Scanner;
import java.util.Arrays;
public class Atividade2_POO_PJ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner SoNumero= new Scanner(System.in);
        double lado = 0.0;
        double altura=0.0;
        Retangulo_atividade2 ret = new Retangulo_atividade2();
        System.out.println("Exercício da página 51!!!");
        System.out.println("Insira o lado retângulo:");
        lado=SoNumero.nextDouble();
        System.out.println("Insira a altura do retângulo:");
        altura=SoNumero.nextDouble();
        while(lado<=0.0 || altura<=0.0){
            System.out.println("Insira o lado do retângulo maior que 0:");
        lado=SoNumero.nextDouble();
        System.out.println("Insira a altura do retângulo maior que 0:");
        altura=SoNumero.nextDouble();
        }
        ret.l=lado;
        ret.a=altura;
        System.out.println("Área do retâmgulo:"+ret.area());
        System.out.println("Perimetro do retângulo:"+ret.perimetro());
        System.out.println("Diagonal do retângulo:"+ret.diagonal());
    } 
}
