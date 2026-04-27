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
public class SalarioLiquido_atvidade2 {
    public double s,i;
    public double liquido(){
        double L=(s-((s/100)*i));
        return L;
    }
    public double soma(){
        double SN=(s+((s/100)*i));
        return SN;
    }
}
