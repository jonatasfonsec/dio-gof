package com.jonatas.dio_gof.strategy;

public class TarifaPremiumStrategy implements TarifaStrategy {
	
	@Override
	public double calcularTarifa(double valor) {
		return valor * 0.01;
	}

}
