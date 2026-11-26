/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package L_SistemaDeEleicao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class ClasseEstatisticas 
{
    static Votacao[] votacoes = new Votacao[10];
    public static void lerApuracao() throws IOException
    {
        String arquivo = "Apuracao.txt";
        BufferedReader ler = new BufferedReader(new FileReader(arquivo));
        
        for (int i = 0; i < 10; i++)
        {
            votacoes[i] = new Votacao();
            int secao = Integer.parseInt(ler.readLine());
            votacoes[i].setSecao(secao);
            int codCandidato = Integer.parseInt(ler.readLine());
            votacoes[i].setCodCandidato(codCandidato);
            int numEleitor = Integer.parseInt(ler.readLine());
            votacoes[i].setNumEleitor(numEleitor);
        }
    }
    
    public static int[] contabilizarVotos() throws IOException
    {
        lerApuracao();
        // Quantidade de votos organizados pelo id: 0- JOSE; 1- MARIA; 2- BRANCO; 3- NULO
        int[] votos = new int[4];
        for (Votacao voto : votacoes)
        {
            votos[(voto.getCodCandidato() - 1)]+=1;
        }
        return votos;
    }
    
    public void vencedor() throws IOException
    {
        int[] votos = contabilizarVotos();
        String[] codCandidato = {"JOSE", "MARIA"};
        int id_vencedor;
        if (votos[0] == votos[1])
        {
            System.out.println("A ELEICAO ACABOU EMPATADA!");
        }
        else
        {
            if (votos[0] > votos[1]){
                id_vencedor = 0;
            }
            else
            {
                id_vencedor = 1;
            }
            System.out.println("VENCEDOR: " + codCandidato[id_vencedor]);
            System.out.println("QUANTIDADE DE VOTOS: " + votos[id_vencedor]);
        }
    }
    
    public void segundoColocado() throws IOException
    {
        int[] votos = contabilizarVotos();
        String[] codCandidato = {"JOSE", "MARIA"};
        int id_segundo;
        if (votos[0] == votos[1])
        {
            System.out.println("A ELEICAO ACABOU EMPATADA!");
        }
        else
        {
            if (votos[0] > votos[1]){
                id_segundo = 1;
            }
            else
            {
                id_segundo = 0;
            }
            System.out.println("SEGUNDO COLOCADO: " + codCandidato[id_segundo]);
            System.out.println("QUANTIDADE DE VOTOS: " + votos[id_segundo]);
        }
    }
    
    public void qtdeVotosBrancos() throws IOException
    {
        int[] votos = contabilizarVotos();
        System.out.println("QUANTIDADE DE VOTOS EM BRANCO: " + votos[2]);
    }
    
    public void qtdeVotosNulos() throws IOException
    {
        int[] votos = contabilizarVotos();
        System.out.println("QUANTIDADE DE VOTOS NULOS: " + votos[3]);
    }
    
    public void mostrarEleitores() throws IOException
    {
        String arquivo = "Eleitores.txt";
        BufferedReader ler = new BufferedReader(new FileReader(arquivo));
        
        System.out.println("ELEITORES:");
        for (int i = 0; i < 10; i++)
        {
            System.out.println("NUMERO DO ELEITOR: " + ler.readLine());
            System.out.println("NOME DO ELEITOR: " + ler.readLine());
            System.out.println("SECAO: " + ler.readLine() + "\n");
        }
    }
    
    public void mostrarApuracao() throws IOException
    {
        lerApuracao();
        String[] codCandidato = {"JOSE", "MARIA", "BRANCO", "NULO"};
        System.out.println("APURACAO:");
        for (Votacao voto : votacoes)
        {
            System.out.println("SECAO: " + voto.getSecao());
            System.out.println("CODIGO DO CANDIDATO: " + voto.getCodCandidato());
            System.out.println("CANDIDATO: " + codCandidato[(voto.getCodCandidato() - 1)]);
            System.out.println("NUMERO DO ELEITOR: " + voto.getNumEleitor());
            String nome = ClasseMetodos.buscarEleitor(voto.getNumEleitor());
            System.out.println("NOME DO ELEITOR: " + nome + "\n");
        }
    }
}
