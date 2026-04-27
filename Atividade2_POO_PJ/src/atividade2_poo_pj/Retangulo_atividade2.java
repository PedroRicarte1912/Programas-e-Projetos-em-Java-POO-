/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package atividade2_poo_pj;

/**
 *
 * @author Aluno
 */
public class Retangulo_atividade2 {
    public double a,l;
    public double area(){
        double A=(l*a);
        return A;
    }
    public double perimetro(){
        double P=(l*2)+(a*2);
        return P;
    }
    public double diagonal(){
        double D=(a*a)+(l*l);
        return Math.sqrt(D);
    }
}
