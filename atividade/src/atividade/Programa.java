package atividade;

import java.util.Scanner;

public class Programa {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		Pessoa pessoa = new Pessoa();
		
		System.out.println("Digite seu nome: ");
		pessoa.nome = entrada.next();
		
		System.out.println("Digite sua idade: ");
		pessoa.idade = entrada.nextInt();
		
		System.out.println("Digite sua altura: ");
		pessoa.altura = entrada.nextFloat();
		
		entrada.close();
		pessoa.imprimir();
		
		
	}
	

}
