package J_SistemaDePontuacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */

import java.io.*;
import javax.swing.*;

public class ClasseMetodos 
{
    public Aluno[] GravaAluno (Aluno[] aluno) throws IOException 
    {
        String fileName = "ArquivoAluno.txt";
        BufferedWriter gravar = new BufferedWriter(new FileWriter(fileName));
        
        for(int i = 0; i < 3; i++)
        {
            aluno[i] = new Aluno();
        }
        
        for(int i = 0; i < 3; i++)
        {
            aluno[i].pnome = JOptionPane.showInputDialog("Digite o primeiro nome do aluno:");
            gravar.write(aluno[i].pnome);
            gravar.newLine();
            aluno[i].unome = JOptionPane.showInputDialog("Digite o último nome do aluno:");
            gravar.write(aluno[i].unome);
            gravar.newLine();
            aluno[i].pontos = Integer.parseInt(JOptionPane.showInputDialog("Pontos:"));
            gravar.write(Integer.toString(aluno[i].pontos));
            gravar.newLine();
        }
        
        System.out.println("GRAVACAO FEITA COM SUCESSO");
        gravar.close();
        return aluno;
    }
    
    public void LerAluno (Aluno[] aluno) throws IOException
    {
        String fileName = "ArquivoAluno.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));
        for (int i = 0; i < 3; i++)
        {
            aluno[i] = new Aluno();
        }
        for (int i = 0; i < 3; i++)
        {
            aluno[i].pnome = ler.readLine();
            aluno[i].unome = ler.readLine();
            aluno[i].pontos = Integer.parseInt(ler.readLine());
        }
        for (int i = 0; i < 3; i++)
        {
            System.out.println(aluno[i].pnome + " " + aluno[i].unome + " pontos: " + aluno[i].pontos);
            ler.close();
        }
    }
}
