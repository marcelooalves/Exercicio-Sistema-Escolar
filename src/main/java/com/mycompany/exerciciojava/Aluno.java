/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exerciciojava;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author EOCP
 */
class Aluno {
  public  String nome;
  public  String cpf;
  public  int idade;
  public  String genero;
  public  String responsavel;
  public double [] vetor = new double[4];
  public String matricula;
  public Turma turma;  
  public int totalFaltas;
  public List<Disciplina> disciplinas = new ArrayList<>();
    
 public Aluno(String nome, String cpf, int idade, String genero, String responsavel, String matricula){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.genero = genero;
        this.responsavel = responsavel;
        this.matricula = "152018/2025";
        this.totalFaltas = 0;
    }
    public void verSuasNotas (){
        System.out.println("Notas do aluno " + nome + ":");
        for(double nota : this.vetor) {
            System.out.println(" " + nota);
        }
    }
    public void consultarSuaFrequencia (){
        System.out.println("Presenca dos alunos: " + nome);
        
        
    }
    public void consultarHistorico (){
        System.out.println("Historico escolar do aluno " + nome);
        
    }
    public void consultarCoprovanteMatricula (){
        System.out.println("Comprovante de matricula do aluno: " + matricula);
    }
    public void consultarGradeDeHorario() {
        System.out.println("Grade de horarios do aluno " + nome);
    }
    
    
    
}
