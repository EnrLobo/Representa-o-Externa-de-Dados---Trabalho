package br.edu.ifsuldeminas.mch.sd.protobuf;

import java.io.FileOutputStream;

public class Writer {
    public static void main(String[] args) {
        // Criando o objeto com o padrão Builder do Protobuf
        PersonProtos.Address address = PersonProtos.Address.newBuilder()
                .setPatio("Rua do KKJão")
                .setNumber(24)
                .setNeighborhood("Pobres")
                .setZipCode("69.666-000")
                .setCity("Machado")
                .setState("MG")
                .build();

        PersonProtos.Person joao = PersonProtos.Person.newBuilder()
                .setName("João Henrique")
                .setCpf("123.321.221.21")
                .setBirthDay(1105509000000L)
                .setAddress(address)
                .build();

        try (FileOutputStream output = new FileOutputStream("person.protobuf")) {
            joao.writeTo(output);
            System.out.println("Serializado com sucesso usando Protobuf!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}