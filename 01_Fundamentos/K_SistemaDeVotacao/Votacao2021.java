package K_SistemaDeVotacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
    Exercício:

    Criar uma classe abstrata segundo:
    ............................................................................	
    .	              	Votação               	         	.
    .............................................................................
    .    NumeroSeção        :      NumeroCandidato      . 
    ............................................................................
    .             int	           :                 int                      .
    ............................................................................


    Criar classe Votação2021, conforme:

    1)	Cadastrar 200 registros com votos de eleitores a partir do método  
        NúmeroSeção       (0 a 10)     (1)
        NúmeroCandidato (0 a 300) (1) 
    (1)	Utilizar método RANDOM ()
                 FCADRASTRAVOTAÇÃO(função);

    2)	Classificar os registros em memória por NumeroSeção e exibir mensagem 
      “dados classificados”      
                 FCLASSIFICASEÇÃO(função);

    3)	Gravar dados da votação em arquivo Votação2021.txt e exibir mensagem “arquivo gerado”      
                 FGRAVAVOTAÇÃO(função);

    4)	Chamada de Menu para mostrar Indicadores;

    4.1) Quantidade de eleitores por Seção (procedimento);
    4.2) Número da Seção com maior e menor números de eleitores (procedimento);
    4.3) Quantidade de votos por candidato (procedimento);
    4.4) Exibir os 10 candidatos mais votados e suas quantidades (procedimento);


    ----------------------------------------------------------------
    |	SISTEMA DE VOTAÇÃO			|
    |      1 – Carregar Seção/Número Eleitor 	|
    |      2 – Classificar por Seção      		|
    |      3 – Gravar Registros                                	|
    |      4 – Mostrar Indicadores                                   |
    |      9 – Finalizar                                           	|
    ----------------------------------------------------------------

    -----------------------------------------------------------------------
    |	    Mostrar Indicadores			           |
    |        Estatísticas de Votação em 2021		           |
    | 1 – Quantidade Eleitores por Seção	                         |
    | 2 –Seção com Maior e Menor número de Eleitores   |
    | 3 – Quantidade de votos por candidato                       |
    | 4 – 10 primeiros colocadas (nro cand. e qtd votos)   |
    | 9 – Finaliza consulta	                		          |
    ------------------------------------------------------------------------
*/

/*
    Programador: Cássio
    Data: 30/04/2026
*/

import java.util.Scanner;
import java.io.IOException;
import java.util.Random;

public class Votacao2021 
{
    static Scanner scan = new Scanner(System.in);               
    static Votacao[] votacoes = new Votacao[200];  
    static ClasseMetodos m = new ClasseMetodos();
    public static void main(String args[]) throws IOException
    {   
        int opc;
        do
        {
            System.out.print("SISTEMA DE VOTACAO:"
                    + "\n1- Carregar Secao/Numero Eleitor"
                    + "\n2- Classificar por Secao"
                    + "\n3- Gravar Registros"
                    + "\n4- Mostrar Indicadores"
                    + "\n9- Finalizar"
                    + "\n-> ");
            opc = scan.nextInt();
            switch(opc)
            {
                case 1:
                    votacoes = m.fCadastraVotacao();
                    break;
                case 2:
                    votacoes = m.fClassificaVotacao(votacoes);
                    break;
                case 3:
                    m.fGravaVotacao(votacoes);
                    break;
                case 4:
                    mostrarIndicadores();
                    break;
                case 9:
                    System.out.println("PROGRAMA FINALIZADO!");
                    scan.close();
                    break;
                default:
                    System.out.println("OPCAO INVALIDA!");
                    break;
            }
        }
        while(opc != 9);
    }
    
    public static void mostrarIndicadores() throws IOException
    {
        int opc;
        do
        {
            System.out.print("MOSTRAR INDICADORES:"
                    + "\n1- Quantidade Eleitores por Secao"
                    + "\n2- Secao com Maior e Menor numero de Eleitores"
                    + "\n3- Quantidade de votos por candidato"
                    + "\n4- 10 primeiros colocados (nro. cand. e qtd. votos)"
                    + "\n9- Finalizar Consulta"
                    + "\n-> ");
            opc = scan.nextInt();
            
            switch (opc)
            {
                case 1:
                    m.procQtdeSecoes();
                    break;
                case 2:
                    m.procNumEleitores();
                    break;
                case 3:
                    m.procQtdeVotosCandidato();
                    break;
                case 4:
                    m.procCandidatosMaisVotados();
                    break;
                case 9:
                    System.out.println("--------------------------------------------");
                    break;
                default:
                    System.out.println("OPCAO INVALIDA!");
                    break;
            }
            
        }
        while(opc != 9);
    }
}
