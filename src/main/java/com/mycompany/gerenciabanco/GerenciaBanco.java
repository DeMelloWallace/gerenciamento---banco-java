/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gerenciabanco;

import java.util.Scanner;

/**
 *
 * @author walla
 */
 class GerenciaBanco {
    public String nome;
    public String sobrenome;
    public String cpf;
    public double saldo;
    
    public GerenciaBanco (String nome, String sobrenome, String cpf){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0;
        
    }
    
    public double consultarSaldo() {
        return saldo;
    }
    
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Deposito de R$ +" + valor + "realizado com sucesso!");
    }
    
    public void sacar (double valor) {
        if (saldo >= valor){
            saldo -= valor;
            System.out.println("Saque de R$" + valor + "realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
    
    public void exibirMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n****Menu****");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Realizar deposito");
            System.out.println("3. Realizar saque");
            System.out.println("4. Finalizar");
            System.out.println("Selecione uma opcao:");
            opcao = scanner.nextInt();
            
            switch(opcao) {
                case 1:
                    System.out.println("Saldo: R$ " + consultarSaldo());
                    break;
                    case 2:
                    System.out.println("Digite o valor a depositar: ");
                    double valorDoDeposito = scanner.nextDouble();
                    depositar(valorDoDeposito);
                    break;
                    case 3:
                    System.out.println("Digite o valor que deseja sacar: ");
                    double ValorDoSaque = scanner.nextDouble();
                    sacar(ValorDoSaque);
                    
                    case 4:
                    System.out.println("Finalizando...");
                    break;
                    default:
                    System.out.println("Opcao invalida");
                         
            }
            
         } while (opcao != 4);
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Bem-vindo ao nosso sistema bancario");
        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Digite seu sobrenome: ");
        String sobrenome = scanner.nextLine();
        System.out.println("Digite seu CPF: ");
        String cpf = scanner.nextLine();
        
        GerenciaBanco conta = new GerenciaBanco(nome, sobrenome, cpf);
        
        conta.exibirMenu();
        
        System.out.println("Obrigado por utilizar nosso servico");
        scanner.close();
        
        System.out.println("Hello World!");
    }
}
