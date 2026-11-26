/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package L_SistemaDeEleicao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ClasseMetodos 
{
    private Scanner scan;

    public ClasseMetodos(Scanner sc)
    {
        this.scan = sc;
    }
    
    public void cadastrarEleitor() throws IOException {
        String arquivo = "Eleitores.txt";
        //Eleitor[] eleitores = new Eleitor[10];
        Map<Integer, Eleitor> eleitores = new HashMap<>();
        
        /*for (int i = 0; i < 10; i++) {
           eleitores[i] = new Eleitor();
        }*/

        // Preenchimento do array
        for (int i = 0; i < 10; i++) {
            Eleitor e = new Eleitor();
            int numEleitor = 0;
            boolean invalido = true;
            while(invalido) {
                System.out.print("Digite o numero do eleitor " + (i + 1) + ":\n-> ");
                numEleitor = scan.nextInt();
                if (numEleitor > 0 && !eleitores.containsKey(numEleitor))
                {
                    invalido = false;
                }
            }
            e.setNumEleitor(numEleitor);
            
            scan.nextLine();

            System.out.print("Digite o nome do eleitor:\n-> ");
            String nomeEleitor = scan.nextLine(); 
            e.setNomeEleitor(nomeEleitor);

            int secao;
            do {
                System.out.print("Digite o numero da secao:\n-> ");
                secao = scan.nextInt();
                
                if ((secao != 1) && (secao != 3) && (secao != 4) && (secao != 5) && (secao != 9) && (secao != 10))
                {
                    System.out.println("SESSAO INEXISTENTE!");
                }
            } while ((secao != 1) && (secao != 3) && (secao != 4) && (secao != 5) && (secao != 9) && (secao != 10));
            e.setSecao(secao);
            
            eleitores.put(numEleitor, e);
            
            scan.nextLine();
        }

        // ESCRITA NO ARQUIVO
        BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo));
        for (Eleitor e : eleitores.values()) {
            // Converter int para String
            bw.write(String.valueOf(e.getNumEleitor()));
            bw.newLine();
            bw.write(e.getNomeEleitor());
            bw.newLine();
            bw.write(String.valueOf(e.getSecao()));
            bw.newLine();
        }
        System.out.println("Dados salvos com sucesso!");
         
        bw.close();
    }
    
    public static Eleitor[] lerEleitores() throws IOException
    {
        String arquivoEleitor = "Eleitores.txt";
        
        Eleitor[] eleitores = new Eleitor[10];
        
        BufferedReader ler = new BufferedReader(new FileReader(arquivoEleitor));
        for (int i = 0; i < 10; i++){
            eleitores[i] = new Eleitor();
            int num = Integer.parseInt(ler.readLine());
            eleitores[i].setNumEleitor(num);
            eleitores[i].setNomeEleitor(ler.readLine());
            int secao = Integer.parseInt(ler.readLine());
            eleitores[i].setSecao(secao);
        }
        
        // ordenando os numeros dos eleitores:
        quicksort(eleitores, 0, (eleitores.length - 1));
        
        ler.close();
        return eleitores;
    }
    
    public void cadastrarVotacao1() throws IOException
    {
        System.out.println("CADASTRAR - VOTACAO 1:");
        
        Eleitor[] eleitores = lerEleitores();
        
        Votacao[] votacoes = new Votacao[5];
        
        for (int i = 0; i < 5; i++)
        {
            votacoes[i] = new Votacao();
            
            System.out.println("Voto: " + (i+1));
            
            int numEleitor;
            int posicaoEleitor;
            int secao;
            do
            {
                do
                {
                    do
                    {
                        System.out.print("Digite o numero do eleitor:\n-> ");
                        numEleitor = scan.nextInt();
                        posicaoEleitor = buscaBinaria(eleitores, 0, eleitores.length - 1, numEleitor);
                        if (posicaoEleitor == -1){
                            System.out.println("ELEITOR INEXISTENTE!");
                        }
                    }
                    while(posicaoEleitor == -1);

                    scan.nextLine();

                    votacoes[i].setNumEleitor(numEleitor);

                    secao = eleitores[posicaoEleitor].getSecao();

                    if ((secao != 1) && (secao != 3) && (secao != 4)){
                        System.out.println("ELEITOR PERTENCE A UMA SESSAO DIFERENTE DESSA VOTACAO!");
                    }
                }
                while((secao != 1) && (secao != 3) && (secao != 4));

                votacoes[i].setSecao(secao);

                int codCandidato;
                do
                {
                    System.out.println("Opcoes de voto:"
                            + "\n01 - JOSE"
                            + "\n02 - MARIA"
                            + "\n03 - BRANCO"
                            + "\n04 - NULO");
                    System.out.print("Digite o voto:\n-> ");
                    codCandidato = scan.nextInt();
                }
                while((codCandidato < 1) || (codCandidato > 4));

                scan.nextLine();

                votacoes[i].setCodCandidato(codCandidato);
                
                if (eleitores[posicaoEleitor].getVotoRealizado() == true)
                {
                    System.out.println("ELEITOR JA REGISTROU O SEU VOTO!");
                }
            }
            while(eleitores[posicaoEleitor].getVotoRealizado() == true);
            eleitores[posicaoEleitor].setVotoRealizado(true);
        }
        
        String arquivoVotacoes = "Votacao1.txt";
        
        BufferedWriter escrever = new BufferedWriter(new FileWriter(arquivoVotacoes));
        
        for (int i = 0; i < 5; i++)
        {
            escrever.write(String.valueOf(votacoes[i].getSecao()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getCodCandidato()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getNumEleitor()));
            escrever.newLine();
        }
        
        escrever.close();
        
    }
    
    public void cadastrarVotacao2() throws IOException
    {   
        System.out.println("CADASTRAR - VOTACAO 2:");
        
        Eleitor[] eleitores = lerEleitores();
        
        Votacao[] votacoes = new Votacao[5];
        
        for (int i = 0; i < 5; i++)
        {
            votacoes[i] = new Votacao();
            
            System.out.println("Voto: " + (i+1));
            
            int numEleitor;
            int posicaoEleitor;
            int secao;
            do
            {
                do
                {
                    do
                    {
                        System.out.print("Digite o numero do eleitor:\n-> ");
                        numEleitor = scan.nextInt();
                        posicaoEleitor = buscaBinaria(eleitores, 0, eleitores.length - 1, numEleitor);
                        if (posicaoEleitor == -1){
                            System.out.println("ELEITOR INEXISTENTE!");
                        }
                    }
                    while(posicaoEleitor == -1);

                    scan.nextLine();

                    votacoes[i].setNumEleitor(numEleitor);

                    secao = eleitores[posicaoEleitor].getSecao();

                    if ((secao != 5) && (secao != 9) && (secao != 10)){
                        System.out.println("ELEITOR PERTENCE A UMA SESSAO DIFERENTE DESSA VOTACAO!");
                    }
                }
                while((secao != 5) && (secao != 9) && (secao != 10));

                votacoes[i].setSecao(secao);

                int codCandidato;
                do
                {
                    System.out.println("Opcoes de voto:"
                            + "\n01 - JOSE"
                            + "\n02 - MARIA"
                            + "\n03 - BRANCO"
                            + "\n04 - NULO");
                    System.out.print("Digite o voto:\n-> ");
                    codCandidato = scan.nextInt();
                }
                while((codCandidato < 1) || (codCandidato > 4));

                scan.nextLine();

                votacoes[i].setCodCandidato(codCandidato);
                
                if (eleitores[posicaoEleitor].getVotoRealizado() == true)
                {
                    System.out.println("ELEITOR JA REGISTROU O SEU VOTO!");
                }
            }
            while(eleitores[posicaoEleitor].getVotoRealizado() == true);
            eleitores[posicaoEleitor].setVotoRealizado(true);
        }
        
        String arquivoVotacoes = "Votacao2.txt";
        
        BufferedWriter escrever = new BufferedWriter(new FileWriter(arquivoVotacoes));
        
        for (int i = 0; i < 5; i++)
        {
            escrever.write(String.valueOf(votacoes[i].getSecao()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getCodCandidato()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getNumEleitor()));
            escrever.newLine();
        }
        
        escrever.close();
        
    }
    
    public void agruparVotacao() throws IOException
    {
        String arquivo1 = "Votacao1.txt";
        BufferedReader ler1 = new BufferedReader(new FileReader(arquivo1));
        
        Votacao[] votacoes = new Votacao[10];
        for (int i = 0; i < 5; i++)
        {
            votacoes[i] = new Votacao();
            votacoes[i].setSecao(Integer.parseInt(ler1.readLine()));
            votacoes[i].setCodCandidato(Integer.parseInt(ler1.readLine()));
            votacoes[i].setNumEleitor(Integer.parseInt(ler1.readLine()));
        }
        
        String arquivo2 = "Votacao2.txt";
        BufferedReader ler2 = new BufferedReader(new FileReader(arquivo2));
        
        for (int i = 5; i < 10; i++)
        {
            votacoes[i] = new Votacao();
            votacoes[i].setSecao(Integer.parseInt(ler2.readLine()));
            votacoes[i].setCodCandidato(Integer.parseInt(ler2.readLine()));
            votacoes[i].setNumEleitor(Integer.parseInt(ler2.readLine()));
        }
        
        bubbleSort(votacoes, 0, (votacoes.length - 1));
        
        String arquivoApuracao = "Apuracao.txt";
        BufferedWriter escrever = new BufferedWriter(new FileWriter(arquivoApuracao));
        
        for(int i = 0; i < 10; i++)
        {
            escrever.write(String.valueOf(votacoes[i].getSecao()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getCodCandidato()));
            escrever.newLine();
            escrever.write(String.valueOf(votacoes[i].getNumEleitor()));
            escrever.newLine();
        }
        
        ler1.close();
        ler2.close();
        escrever.close();
        
        System.out.println("VOTACAO AGRUPADA COM SUCESSO!");
        
    }
    
    public static void bubbleSort(Votacao[] votacoes, int inicio, int fim)
    {
        Votacao temp;
        boolean trocou = false;
        for (int i = 0; i < fim; i++)
        {
            for (int j = 0; j < fim - i - 1; j++)
            {
                if (votacoes[j].getCodCandidato() > votacoes[j+1].getCodCandidato())
                {
                    temp = votacoes[j];
                    votacoes[j] = votacoes[j+1];
                    votacoes[j+1] = temp;
                    trocou = true;
                }
            }
            if (trocou == false)
            {
                break;
            }
        }
    }
    
    
    public static void quicksort(Eleitor[] vetor, int inicio, int fim)
    {
        if (inicio < fim)
        {
            int pi = particao(vetor, inicio, fim);
            quicksort(vetor, inicio, pi-1);
            quicksort(vetor, pi+1, fim);
        }
    }
    
    public static int particao(Eleitor[] v, int ini, int fim)
    {
        int pivo = v[fim].getNumEleitor();
        int i = ini - 1;
        Eleitor temp;
        for (int j = ini; j < fim; j++)
        {
            if (v[j].getNumEleitor() <= pivo)
            {
                i+=1;
                temp = v[j];
                v[j] = v[i];
                v[i] = temp;
            }
        }
        temp = v[i + 1];
        v[i + 1] = v[fim];
        v[fim] = temp;
        return i + 1;
    }
    
    public static int buscaBinaria(Eleitor[] vetor, int inicio, int fim, int alvo)
    {
        if (inicio <= fim)
        {
            int meio = (inicio+fim)/2;
            if (vetor[meio].getNumEleitor() == alvo)
            {
                //System.out.print("ACHOU");
                return meio;
            }
            if (vetor[meio].getNumEleitor() < alvo)
            {
                //System.out.print("maior");
                return buscaBinaria(vetor, meio + 1, fim, alvo);
            } 
            else
            {
                //System.out.print("menor");
                return buscaBinaria(vetor, inicio, meio - 1, alvo);
            }
        }
        return -1;
    }
    
    public static String buscarEleitor(int numEleitor) throws IOException
    {
        Eleitor[] eleitores = lerEleitores();
        int posicao = buscaBinaria(eleitores, 0, (eleitores.length - 1), numEleitor);
        return eleitores[posicao].getNomeEleitor();
    }
}
