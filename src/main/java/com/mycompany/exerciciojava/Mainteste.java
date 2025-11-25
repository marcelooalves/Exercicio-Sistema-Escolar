/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exerciciojava;

/**
 *
 * @author EOCP
 */
public class Mainteste {
    public static void main(String[] args){
        //Classe escola
        Escola escola1 = new Escola("Escola Estadual Francisco Madeiros", "Leandro");
        
        System.out.println("Nome da escola " + escola1.nome);
        System.out.println("Diretor" + escola1.diretor);
        escola1.matriculaAluno();
        
        //Classe Professor
        Professor prof1 = new Professor("Maria Virginia", "71522431645", 24, "Feminino", 3.500);
        System.out.println("Nome da professora " + prof1.nome);
        System.out.println("CPF " + prof1.cpf);
        System.out.println("Idade do Professsor: " + prof1.idade);
        System.out.println("Genero do professor: " + prof1.genero);
        
        //Classe Aluno
        Aluno a1 = new Aluno("Marcelo", "75842146", 25, "Masculino", "Joao", "152018/2025");
        System.out.println("Nome do aluno " + a1.nome);
        System.out.println("CPF do aluno " + a1.cpf);
        System.out.println("Idade do aluno " + a1.idade);
        System.out.println("Genero do aluno " + a1.genero);
        System.out.println("Responsavel pelo aluno " + a1.responsavel);
        System.out.println("Comprovante da matricula do aluno" + a1.matricula);
        
        
       
        
    }
    
}
