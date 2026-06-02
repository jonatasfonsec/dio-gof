package com.jonatas.dio_gof.model;

public class Conta {
	
	private Long numeroDeConta;
	private Cliente cliente;
	private Double saldo;
	
	public void depositar(double valor) {
		saldo += valor;
	}
	
	public void sacar(double valor) {
		saldo -= valor;
	}

	public Long getNumeroDeConta() {
		return numeroDeConta;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Double getSaldo() {
		return saldo;
	}
	
	
}
