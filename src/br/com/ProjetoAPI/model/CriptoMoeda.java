package br.com.ProjetoAPI.model;

public class CriptoMoeda {
   private String moeda;
   private double valor;

   public CriptoMoeda(String moeda, double valor) {
       this.moeda = moeda;
       this.valor = valor;
   }

    public String getMoeda() {
        return moeda;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return moeda + " = " + valor + " BRL";
    }
}
