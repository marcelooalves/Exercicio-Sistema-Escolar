/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exerciciojava;

import java.util.Scanner;

/**
 *
 * @author EOCP
 */
class Colaborador {
    //Atributos
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public String cargo;
    public double salario;
    public String escala;
    
    
    //Construtor
    public Colaborador(String nome, int idade, String cpf, String cargo, double salario, String genero){
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.genero = genero;
        this.idade = idade;
        this.salario = salario;
       
    }
    public void verificarEscalaDeTrabalho (){
       System.out.println("Qual é a sua funcao? (Cozinheiro, Porteiro) ");
       Scanner imprimir = new Scanner (System.in);
       escala = imprimir.nextLine();
       
       if (escala.equals("Cozinheiro")){
           escala = "Seg a Sex, 09:00 as 18:00";
       }
       else if (escala.equals("Porteiro")){
           escala = "Seg a Sex, 07:00 as 18:30";
       }
        System.out.println("Sua escala é: " + escala);
    }
    public void baterPonto() {
        Scanner imprimir = new Scanner(System.in);
        System.out.println("Digite o tipo de ponto: ");
        System.out.println("inicio,almoco,fim_almoco, fim_expediente");
        String tipo = imprimir.nextLine();
        
        switch (tipo) {
            case  "inicio":
                System.out.println("Você iniciou o expediente às 08:00");
                break;
            case "almoco":
                System.out.println("Você iniciou seu horário de almoço às 12:01");
                break;
            case "fim_almoco":
                System.out.println("Você retornou do almoço às 14:00");
                break;
            case "fim_expediente":
                System.out.println("Você finalizou o expediente às 18:00");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}
