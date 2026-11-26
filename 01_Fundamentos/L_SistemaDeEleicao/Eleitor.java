/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package L_SistemaDeEleicao;

public class Eleitor 
{
    private int numEleitor;
    private String nomeEleitor;
    private int secao;
    private boolean voto_realizado;
    
    public Eleitor(){this(0, "", 0, false);}
    
    public Eleitor(int numEleitor, String nomeEleitor, int secao, boolean voto_realizado)
    {
        this.numEleitor = numEleitor;
        this.nomeEleitor = nomeEleitor;
        this.secao = secao;
        this.voto_realizado = voto_realizado;
    }
    
    public void setNumEleitor(int numEleitor){this.numEleitor = numEleitor;}
    public int getNumEleitor(){return numEleitor;}
    public void setNomeEleitor(String nomeEleitor){this.nomeEleitor = nomeEleitor;}
    public String getNomeEleitor(){return nomeEleitor;}
    public void setSecao(int secao){this.secao = secao;}
    public int getSecao(){return secao;}
    public void setVotoRealizado(boolean votou){this.voto_realizado = votou;}
    public boolean getVotoRealizado(){return voto_realizado;}
    
}
