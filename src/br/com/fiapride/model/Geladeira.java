package br.com.fiapride.model;

public class Geladeira {

    // 1. Atributos sempre privados (Encapsulamento)
    private String cor;
    private String modelo;
    private int capacidade;

    // 2. O CONSTRUTOR (O Cartório)
    public Geladeira(String cor, String modelo, int capacidade) {
        // Usamos o setter privado para validar a placa logo no nascimento!
        this.cor = cor;
        this.modelo = modelo;
        this.capacidade = capacidade;
        System.out.println("Registro inicial: Uma geladeira" + this.modelo + " de cor " + this.cor + " de capacidade: " + this.capacidade+ "L");
    }

    // 3. Getters (Apenas leitura)
    public String getCor() {
        return this.cor;
    }

    public String getModelo() {
        return this.modelo;
    }
    public int getCapacidade() {
        return this.capacidade;
    }


    // Obs: O modelo do carro é IMUTÁVEL na vida real.
    // Portanto, a regra de negócio exige que NÃO exista um método setModelo()!
}