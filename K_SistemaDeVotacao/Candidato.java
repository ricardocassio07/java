package K_SistemaDeVotacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ricar
 */
public class Candidato {
    private int numCandidato;
    private int numVotos;
    
    public Candidato()
    {
        this(0, 0);
    }
    
    public Candidato(int numeroCandidato, int numeroVotos)
    {
        this.numCandidato = numeroCandidato;
        this.numVotos = numeroVotos;
    }
    
    public void setNumCandidato(int numeroCandidato){this.numCandidato = numeroCandidato;}
    public int getNumCandidato(){return numCandidato;}
    public void setNumVotos(int numeroVotos){this.numVotos = numeroVotos;}
    public int getNumVotos(){return numVotos;}
}
