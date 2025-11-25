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
class Disciplina {
   public String nome;
   public String horario;
   
   
   public List<Professor> Professores = new ArrayList<>();
   public List<Turma> Turmas = new ArrayList<>();
   public List<Aluno> Alunos = new ArrayList<>();
    
    public Disciplina(String nome, String horario) {
        this.nome = nome;
        this.horario = horario;
        
    }
    public void exibirGradeDeHorario (){
        System.out.println("Grade de horário da disciplina: " + nome + " - " + horario);
    }
    public void exibirProfessores () {
        System.out.println("Professores da disciplina " + nome + ":");
        for (Professor p : Professores){
            System.out.println(" " + p.nome);
        }
    } 
    
}
