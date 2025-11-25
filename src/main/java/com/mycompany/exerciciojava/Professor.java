/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exerciciojava;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author EOCP
 */
class Professor {
    //Atributos
   public String nome;
   public String cpf;
   public int idade;
   public String genero;
   public double salario;
   
   
   public List<Turma> turmas = new ArrayList<>();
   public List<Aluno> alunos = new ArrayList<>();
   public List<Disciplina> Disciplinas = new ArrayList<>();
    
   //Contrutor
    public Professor(String nome, String cpf, int idade, String genero, double salario) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.genero = genero;
        this.salario = salario;
        
    }
    // Buscar aluno peli nome
    public Aluno buscarAlunoPorNome(String nomeAluno){
        for (Aluno a : alunos) {
            if(a.nome.equalsIgnoreCase(nomeAluno)){
                return a;
            }
        }
        return null;
    }
    public void verificarDisciplinas (){
        System.out.println("Digite o nome do Professor ('Vírginia' ou  'Pedro')");
        Scanner imprimir = new Scanner(System.in);
        String nomeProfessor = imprimir.nextLine();
        if (nomeProfessor.equalsIgnoreCase("Virgina")){
            System.out.println("A disciplina do professor: " + nomeProfessor + " é: Logica de Progamacao. ");
        } 
        else if (nomeProfessor.equalsIgnoreCase("Pedro")){
            System.out.println("A disciplina do professor:" + nomeProfessor + "sao: Python. ");
        }
        else{ 
            System.out.println("Esse professor nao existe. ");
        }
    }
    
    public void inserirNotas (){
        System.out.println("Registro de Notas: ");
        Scanner imprimir = new Scanner(System.in);
        String nomeDoAluno = imprimir.nextLine();
        
        System.out.println("Digite o nome do aluno: ");
              
        Aluno aluno = buscarAlunoPorNome(nomeDoAluno);
        
        if (aluno == null){
            System.out.println("Aluno nao encontrado!");
            return;
        }
        
        aluno.vetor = new double[4];
        
        for (int i = 0; i < aluno.vetor.length; i++){
             
        System.out.println("Digite a nota" + (i + 1) + "do aluno: " + aluno.nome + ":");
        }
        imprimir.nextLine();
        System.out.println("As notas para " + aluno.nome + "foram registradas.");
        
    }
    public void colocarPresenca (String nomeDoAluno) {
        
        System.out.println("Presença do" + nomeDoAluno + " registrada");
    }
    public void verificarCronogramaDasDisciplinas (){
        System.out.println("Cronograma das Disciplinas do professor " + nome + ":");
        
        for(Disciplina d : Disciplinas){
            System.out.println("Disciplina: " + d.nome);
            System.out.println("Cronograma: " + d.nome + d.horario);
        }
    }
    public void verificarPresenca (){
        System.out.println("Presença dos alunos: ");
        
        for (Aluno a : alunos){
            String status = (a.totalFaltas == 0)? "Presente" : "Faltou";
            System.out.println(a.nome + ":" + status);     
        }
    }
    public void definirSituacaoAcademicaDoAluno (Aluno aluno){
        double media =0;
        for(double n : aluno.vetor){
            media += n;
    }   
        if (media >= 6){
            System.out.println("Aluno" + aluno.nome + " Está APROVADO.");
        } else {
            System.out.println("Aluno " + aluno.nome + " Está REPROVADO.");
        }
        }
    
    
}
