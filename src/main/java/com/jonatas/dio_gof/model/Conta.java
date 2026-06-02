package com.jonatas.dio_gof.model;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Conta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private Long id;
	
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

	public void setId(Long id) {
		this.id = id;
	}

	public void setNumeroDeConta(Long numeroDeConta) {
		this.numeroDeConta = numeroDeConta;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	
	
	
}
