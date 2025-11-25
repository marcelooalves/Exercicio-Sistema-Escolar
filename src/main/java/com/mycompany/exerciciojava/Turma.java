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
class Turma {
   public String identificador;
   public String horario;
   public String local;
   
   
   public List<Professor> professores = new ArrayList<>();
   public List<Aluno> alunos = new ArrayList<>();
    
    public int limiteDeAlunos;
    public Turma (String identificador, String horario, String local) {
        this.identificador = identificador;
        this.horario = horario;
        this.local = local;
        
    }
    public void definirLimiteDeAlunos (){
        Scanner imprimir = new Scanner(System.in);
        
        System.out.println("Digite o limite de alunos para a turma : " + identificador + ":");
        limiteDeAlunos = imprimir.nextInt();
        
        System.out.println("Limite definido: " + limiteDeAlunos);
    }
    public void inserirProfessorNaTurma (Professor p){
        professores.add(p);
        System.out.println("Professor " + p.nome + "adicionado à turma " + identificador);
    }
    public void inserirAlunosNaTurma (Aluno a) {
        alunos.add(a);
        System.out.println("Aluno " + a.nome + "adicionado à turma." + identificador);
    }
    public void removerProfessorNaTurma (Professor p) {
        if (professores.remove(p)){
            System.out.println("Professor " + p.nome + "removido da turma" + identificador);
        } else {
            System.out.println("Professor não encontrado na turma.");
        }
    }
    public void removerAlunosNaTurma (Aluno a) {
        if(alunos.remove(a)){
            System.out.println("Aluno " + a.nome + "removido da turma " + identificador);
        }
    }
    
    
}
