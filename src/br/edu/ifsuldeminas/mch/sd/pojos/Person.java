package br.edu.ifsuldeminas.mch.sd.pojos;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

public class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String cpf;
    private Date birthDay;
    private Address address;

    // Construtor vazio (Necessário para o MessagePack/Jackson)
    public Person() {}

    public Person(String name, String cpf, Date birthDay, Address address) {
        this.name = name;
        this.cpf = cpf;
        this.birthDay = birthDay;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        String dataFormatada = (birthDay != null) ? new java.text.SimpleDateFormat("dd/MM/yyyy").format(birthDay) : "N/A";

        return "--- Dados da Pessoa ---" + System.lineSeparator() +
                "Nome: " + name + System.lineSeparator() +
                "CPF: " + cpf + System.lineSeparator() +
                "Data de Aniversário: " + dataFormatada + System.lineSeparator() +
                "Endereço: " + System.lineSeparator() + address;
    }

    public Address getAddress() {
        return address;
    }
}