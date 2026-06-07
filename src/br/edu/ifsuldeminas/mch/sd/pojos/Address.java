package br.edu.ifsuldeminas.mch.sd.pojos;

import java.io.Serializable;

public class Address implements Serializable {
    private static final long serialVersionUID = 1L;
    private String patio;
    private int number;
    private String neighborhood;
    private String zipCode;
    private String city;
    private String state;

    // Construtor vazio (Necessário para o MessagePack/Jackson)
    public Address() {}

    public Address(String patio, int number, String neighborhood, String zipCode, String city, String state) {
        this.patio = patio;
        this.number = number;
        this.neighborhood = neighborhood;
        this.zipCode = zipCode;
        this.city = city;
        this.state = state;
    }

    @Override
    public String toString() {
        return "  - Rua: " + patio + System.lineSeparator() +
                "  - Número: " + number + System.lineSeparator() +
                "  - Bairro: " + neighborhood + System.lineSeparator() +
                "  - CEP: " + zipCode + System.lineSeparator() +
                "  - Cidade: " + city + "/" + state;
    }
}