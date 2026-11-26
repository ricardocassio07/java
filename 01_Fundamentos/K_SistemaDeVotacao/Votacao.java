package K_SistemaDeVotacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Votacao 
{
    private int NumeroSecao; 
    private int NumeroCandidato;
    
    public Votacao()
    {
        this(0, 0);
    }
    
    public Votacao(int NumSecao, int NumCandidato)
    {
        this.NumeroSecao = NumSecao;
        this.NumeroCandidato = NumCandidato;
    }
    
    public void setNumeroSecao(int numeroSecao){this.NumeroSecao = numeroSecao;}
    public int getNumeroSecao(){return NumeroSecao;}
    public void setNumeroCandidato(int numeroCandidato){this.NumeroCandidato = numeroCandidato;}
    public int getNumeroCandidato(){return NumeroCandidato;}
}
