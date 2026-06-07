package br.edu.ifsuldeminas.mch.sd.protobuf;

import java.io.FileInputStream;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Reader {
    public static void main(String[] args) {
        try (FileInputStream input = new FileInputStream("person.protobuf")) {
            PersonProtos.Person joao = PersonProtos.Person.parseFrom(input);

            System.out.println("Dados recuperados:");
            System.out.println("Nome: " + joao.getName());
            System.out.println("CPF: " + joao.getCpf());
            Date dataNascimento = new Date(joao.getBirthDay());
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("Data de Aniversário: " + formato.format(dataNascimento));

            // Acessando os campos aninhados do endereço
            PersonProtos.Address addr = joao.getAddress();
            System.out.println("Endereço: " + addr.getPatio() + ", " + addr.getNumber());
            System.out.println("Bairro: " + addr.getNeighborhood());
            System.out.println("Cidade: " + addr.getCity() + " - " + addr.getState());
            System.out.println("CEP: " + addr.getZipCode());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}