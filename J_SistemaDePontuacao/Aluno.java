package J_SistemaDePontuacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
public class Aluno 
{
    String pnome;
    String unome;
    int pontos;
    
    // Construtor:
    Aluno() 
    {
        this("", "", 0);
    }
    
    Aluno (String pNomeAluno, String uNomeAluno, int pontosAluno)
    {
        this.pnome = pNomeAluno;
        this.unome = uNomeAluno;
        this.pontos = pontosAluno;
    }           
}
