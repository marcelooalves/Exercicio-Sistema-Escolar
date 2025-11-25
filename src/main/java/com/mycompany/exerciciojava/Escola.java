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
 class Escola {
    public String nome;
    public String diretor;
    public List<Turma> Turmas = new ArrayList<>();
    public List<Aluno> Alunos = new ArrayList<>();
    public List<Professor> professores = new ArrayList<>();
    public List<Colaborador> colaboradores = new ArrayList<>();
    
    public Escola (String nome, String diretor) {
        this.nome = nome;
        this.diretor = diretor;
        this.professores = new ArrayList<>();
        this.Alunos = new ArrayList<>();
        this.Turmas = new ArrayList<>();
        this.colaboradores = new ArrayList<>();
        
    }
    public void matriculaAluno(){
        
        Scanner imprimir = new Scanner (System.in);
        System.out.println("Quantos alunos voce deseja matricular? ");
        int qtd = imprimir.nextInt();
        imprimir.nextLine();
        
        for (int i = 0; i < qtd; i++){
            System.out.println("Aluno matriculado " + (i + 1) + "---");
            
            System.out.println("Nome: ");
            String nomeA = imprimir.nextLine();
            
            System.out.println("CPF: ");
            String cpf = imprimir.nextLine ();
            
            
            System.out.println("Por favor , digite a idade do aluno: ");
           int idade = imprimir.nextInt ();
            imprimir.nextLine();
            
            System.out.println("Por favor, digite o genero do estudante");
           String genero = imprimir.nextLine();
            
            System.out.println("Por favor, digite o nome do responsavel do aluno: ");
            String responsavel = imprimir.nextLine();
            
            System.out.println("Por favor, digite o numero da matricula do aluno: ");
            String matricula = imprimir.nextLine();
                    
            Aluno aluno = new Aluno (nomeA, cpf, idade, genero, responsavel, matricula);
            
            Alunos.add(aluno);
            System.out.println("Aluno matriculado com sucesso!");
        }
    }
    public void expulsarAluno(){ 
        System.out.println("Aluno expulso:");
    }
    public void orientarAluno(Aluno aluno, String orientacao){
        System.out.println("Orientaçao dada ao aluno " + Alunos.get(1));
        
    }
    public void contratarProfessor (Professor p){
        professores.add(p);
        System.out.println("Professor contratado: " + p.nome);
    }
    public void demitirProfessor (Professor p){
        professores.remove(p);
        System.out.println("Professor demitido: " + p.nome);
    }
    public void suspenderProfessor (Professor prof){
        System.out.println("Professor suspenso: " + prof.nome);
    }   
    public void contratarColaborador (Colaborador c) {
        colaboradores.add(c);
        System.out.println("Colaborador contratado: " + c.nome);
    }
    public void demitirColaborador (Colaborador c){
        colaboradores.remove(c);
        System.out.println("Colaborador demitido: " + c.nome);
    }
    public void suspenderColaborador (Colaborador c){
        System.out.println("Colaborador suspenso: " + c.nome);
    }
    public void definirEscalaDoColaborador (Colaborador c, String escala){
        c.escala = escala;
        System.out.println("A escala do colaborador eh: " + c.nome + ":" + escala);
    }
    
}
