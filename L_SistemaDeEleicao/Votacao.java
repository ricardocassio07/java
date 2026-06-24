/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package L_SistemaDeEleicao;

public class Votacao 
{
    private int secao;
    private int codCandidato;
    private int numEleitor;
    
    public Votacao(){this(0, 0, 0);}
    
    public Votacao(int secao, int codCandidato, int numEleitor)
    {
        this.secao = secao;
        this.codCandidato = codCandidato;
        this.numEleitor = numEleitor;
    }
    
    public void setSecao(int secao){this.secao = secao;}
    public int getSecao(){return secao;}
    public void setCodCandidato(int cod){this.codCandidato = cod;}
    public int getCodCandidato(){return codCandidato;}
    public void setNumEleitor(int num){this.numEleitor = num;}
    public int getNumEleitor(){return numEleitor;}
    
}
