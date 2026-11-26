package K_SistemaDeVotacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ricar
 */
import java.io.*;
import java.util.Random;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

public class ClasseMetodos 
{
    public Votacao[] fCadastraVotacao()
    {
        Random random = new Random();
        Votacao[] votacoes = new Votacao[200];
        
        for (int i = 0; i < 200; i++)
        {
            votacoes[i] = new Votacao();
            votacoes[i].setNumeroSecao(random.nextInt(11));
            votacoes[i].setNumeroCandidato(random.nextInt(301));
        }
        
       System.out.println("DADOS CADASTRADOS!");
       return votacoes;
    }
    
    public Votacao[] fClassificaVotacao(Votacao votacoes[])
    {
        if (votacoes == null || votacoes.length == 0)
        {
            System.out.println("SEM DADOS CADASTRADOS!");
            return null;
        }
        
        // Definir quantidade de elementos:
        int qtd = 0;
        while (qtd < votacoes.length && votacoes[qtd] != null)
        {
            qtd++;
        }
        
        if (qtd == 0)
        {
            System.out.println("SEM DADOS CADASTRADOS!");
            return null;
        }
        
        // Bubble organizando apenas a quantidade de elementos válidos:
        Votacao temp;
        boolean trocou;
        for (int i = 0; i < votacoes.length; i++)
        {
            trocou = false;
            for (int j = 0; j < (votacoes.length - 1 - i); j++)
            {
                if (votacoes[j].getNumeroSecao() > votacoes[j + 1].getNumeroSecao())
                {
                    temp = votacoes[j];
                    votacoes[j] = votacoes[j + 1];
                    votacoes[j + 1] = temp;
                    trocou = true;
                }
            }

            // Caso não ocorra nenhuma troca na primeira passagem, vamos parar antes do algoritmo realizar todas as verificações:
            if (!trocou) break;
        }
        System.out.println("DADOS CLASSIFICADOS!");
        return votacoes;
    }
    
    public void fGravaVotacao(Votacao votacoes[]) throws IOException
    {
        if (votacoes == null || votacoes.length == 0)
        {
            System.out.println("SEM DADOS CADASTRADOS!");
            return;
        }
        
        String fileName = "ArquivoVotacoes.txt";
        BufferedWriter gravar = new BufferedWriter(new FileWriter(fileName));

        for(int i = 0; i < votacoes.length; i++)
        {
            if (votacoes[i] != null)
            {
                Votacao voto = votacoes[i];
                //gravar.write("NUMERO DA SECAO: ");
                int numSec = voto.getNumeroSecao();
                gravar.write(String.valueOf(numSec));
                gravar.newLine();
                //gravar.write("NUMERO DO CANDIDATO: ");
                int numCand = voto.getNumeroCandidato();
                gravar.write(String.valueOf(numCand));
                gravar.newLine();
            }
        }
        
        System.out.println("GRAVACAO FEITA COM SUCESSO!");
        gravar.close();
    }
    
    public void procQtdeSecoes() throws IOException
    {
        String fileName = "ArquivoVotacoes.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));
        
        int[] contador = new int[11];
        int secao, numCandidato;
        for (int i = 0; i < 200; i++)
        {
            secao = Integer.parseInt(ler.readLine());
            numCandidato = Integer.parseInt(ler.readLine());
            contador[secao] += 1;
        }
        System.out.println("--------------------------------------------");
        for (int i = 0; i < 11; i++)
        {
            System.out.println("Secao: " + i + " - Qauntidade de Eleitores: " + contador[i]);
        }
    }
    public void procNumEleitores() throws IOException
    {
        String fileName = "ArquivoVotacoes.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));
        
        int[] contador = new int[11];
        int secao, numCandidato;
        for (int i = 0; i < 200; i++)
        {
            secao = Integer.parseInt(ler.readLine());
            numCandidato = Integer.parseInt(ler.readLine());
            contador[secao] += 1;
        }
        System.out.println("--------------------------------------------");
        int qtdeMaior = 0, qtdeMenor = 0, numSecaoMaior = 0, numSecaoMenor = 0;
        for (int i = 0; i < 11; i++)
        {
            if (i == 0)
            {
                qtdeMaior = contador[0];
                numSecaoMaior = i;
                qtdeMenor = contador[0];
                numSecaoMenor = i;
            }
            if (contador[i] > qtdeMaior)
            {
                qtdeMaior = contador[i];
                numSecaoMaior = i;
            }
            if (contador[i] < qtdeMenor)
            {
                qtdeMenor = contador[i];
                numSecaoMenor = i;
            }
        }
        System.out.println("Secao com maior numero de eleitores:"
                + "\nSecao " + numSecaoMaior + " - Quantidade de Eleitores: " + qtdeMaior + ""
                + "\nSecao com menor numero de eleitores:"
                + "\nSecao " + numSecaoMenor + " - Quantidade de Eleitores: " + qtdeMenor);
    }
    
    public void procQtdeVotosCandidato() throws IOException
    {
        String fileName = "ArquivoVotacoes.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));
        
        int[] contador = new int[301];
        int numSecao, numCandidato;
        for (int i = 0; i < 200; i++)
        {
            numSecao = Integer.parseInt(ler.readLine());
            numCandidato = Integer.parseInt(ler.readLine());
            contador[numCandidato] += 1;
        }
        
        System.out.println("--------------------------------------------");
        for (int i = 0; i < 301; i++)
        {
            System.out.println("Candidato: " + i + " - Qauntidade de Votos: " + contador[i]);
        }
    }
    public void procCandidatosMaisVotados() throws IOException
    {
        String fileName = "ArquivoVotacoes.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));
        
        Candidato[] contador = new Candidato[301];
        int numSecao, numCandidato;
        
        for (int i = 0; i < 301; i++)
        {
            contador[i] = new Candidato();
            contador[i].setNumCandidato(i);
        }
        
        for (int i = 0; i < 200; i++)
        {
            numSecao = Integer.parseInt(ler.readLine());
            numCandidato = Integer.parseInt(ler.readLine());
            int qtdeVotos = contador[numCandidato].getNumVotos();
            contador[numCandidato].setNumVotos(qtdeVotos + 1);
        }
        
        quicksort(contador, 0, (contador.length - 1));
        
        System.out.println("--------------------------------------------");
        
        for (int i = 0; i < 10; i++)
        {
            System.out.println("0" + (i + 1) + "- Candidato: " + contador[i].getNumCandidato() + " - Numero de Votos: " + contador[i].getNumVotos());
        }
        
        //System.out.println(Arrays.toString(contador));
        
    }
    
    public static void quicksort(Candidato[] vetor, int inicio, int fim)
    {
        if (inicio < fim)
        {
            int pi = particao(vetor, inicio, fim);
            quicksort(vetor, inicio, (pi - 1));
            quicksort(vetor, (pi + 1), fim);
        }
    }
    
    public static int particao(Candidato[] v, int inicio, int fim)
    {
        Candidato pivo = v[fim];
        int i = inicio - 1;
        for (int j = inicio; j < fim; j++)
        {
            if (v[j].getNumVotos() > pivo.getNumVotos())
            {
                i++;
                Candidato temp = v[i];
                v[i] = v[j];
                v[j] = temp;
            }
        }
        Candidato temp = v[i + 1];
        v[i + 1] = v[fim];
        v[fim] = temp;
        return i + 1;
    }
}
