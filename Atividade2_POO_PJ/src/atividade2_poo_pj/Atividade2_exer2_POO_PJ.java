/*
 * Atividade que pede nome, salario e calcula salario liquido 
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
public class Atividade2_exer2_POO_PJ {
    
    public static void main(String[] args){
        SalarioLiquido_atvidade2 ret = new SalarioLiquido_atvidade2();
        Scanner SoNumero= new Scanner(System.in);
        Scanner SoTexto=new Scanner(System.in);
        String nome="";
        System.out.println("Exercício da página 52!!!");
        System.out.println("Insira seu nome:");
        nome=SoTexto.nextLine();
        System.out.println("Insira seu salário:");
        double Salario=SoNumero.nextDouble();
        System.out.println("Insira os impostos:");
        double imposto=SoNumero.nextDouble();
        while(Salario<=0.0 || imposto<=0.0){
         System.out.println("Insira seu salário:");
         Salario=SoNumero.nextDouble();
         System.out.println("Insira os impostos:");
         imposto=SoNumero.nextDouble();
        }
        ret.s=Salario;
        ret.i=imposto;
        
        System.out.println("Nome:"+nome+"Salario Liquido:"+ret.liquido());
        System.out.println("Salario + soma:"+ret.soma());
    }    
}
