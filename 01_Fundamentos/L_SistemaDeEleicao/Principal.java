/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package L_SistemaDeEleicao;

import java.io.IOException;
import java.util.Scanner;

public class Principal 
{
    static Scanner scan = new Scanner(System.in);
    static ClasseMetodos cm = new ClasseMetodos(scan);
    static ClasseEstatisticas ce = new ClasseEstatisticas();
    public static void main(String[] args) throws IOException
    {
        int opc;
        do
        {
            System.out.println("----------------------------------");
            System.out.print("MENU PRINCIPAL:\n"
                    + "1- Cadastrar Eleitor\n"
                    + "2- Cadastrar Votacao 1 e 2\n"
                    + "3- Agrupar Apuracao\n"
                    + "4- Menu Estatistica\n"
                    + "9- FIM\n"
                    + "-> ");
           opc = scan.nextInt();
           System.out.println("----------------------------------");
           
           switch(opc)
           {
               case 1:
                   cm.cadastrarEleitor();
                   break;
               case 2:
                   cadastrarVotacao();
                   break;
               case 3:
                   cm.agruparVotacao();
                   break;
               case 4:
                   menuEstatistica();
                   break;
               case 9:
                   System.out.println("SISTEMA FINALIZADO!");
                   scan.close();
                   break;
               default:
                   System.out.println("OPCAO INVALIDA");
                   break;
           }
               
        }
        while(opc != 9);
    }
    
    public static void cadastrarVotacao() throws IOException
    {
        int opc;
        do
        {
            System.out.println("----------------------------------");
            System.out.print("CADASTRAR VOTACOES:\n"
                    + "1- Cadastrar Votacao 1\n"
                    + "2- Cadastrar Votacao 2\n"
                    + "9- Voltar\n"
                    + "-> ");
            opc = scan.nextInt();
            System.out.println("----------------------------------");
            
            switch(opc)
            {
                case 1:
                    cm.cadastrarVotacao1();
                    break;
                case 2:
                    cm.cadastrarVotacao2();
                    break;
                case 9:
                    break;
                default:
                   System.out.println("OPCAO INVALIDA");
                   break;
            }
        }
        while(opc != 9);
    }
    
    public static void menuEstatistica() throws IOException
    {
        int opc;
        do
        {
            System.out.println("----------------------------------");
            System.out.print("MENU ESTATISTICA:\n"
                    + "1- Vencedor\n"
                    + "2- Segundo colocado\n"
                    + "3- Quantidade de votos em branco\n"
                    + "4- Quantidade de votos nulos\n"
                    + "5- Mostrar eleitores\n"
                    + "6- Mostrar apuracao\n"
                    + "9- Voltar\n"
                    + "-> ");
           opc = scan.nextInt();
           System.out.println("----------------------------------");
           
           switch(opc)
           {
               case 1:
                   ce.vencedor();
                   break;
               case 2:
                   ce.segundoColocado();
                   break;
               case 3:
                   ce.qtdeVotosBrancos();
                   break;
               case 4:
                   ce.qtdeVotosNulos();
                   break;
               case 5:
                   ce.mostrarEleitores();
                   break;
               case 6:
                   ce.mostrarApuracao();
                   break;
               case 9:
                   break;
               default:
                   System.out.println("OPCAO INVALIDA");
                   break;
           }
        }
        while(opc != 9);
    }
}
