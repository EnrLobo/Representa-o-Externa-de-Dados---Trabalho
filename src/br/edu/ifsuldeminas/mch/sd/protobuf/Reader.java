package br.edu.ifsuldeminas.mch.sd.protobuf;

import java.io.FileInputStream;
import java.io.IOException;

public class Reader {

    public PersonProtos.Person deserialize(String inputFilePath) throws IOException {
        // Try-with-resources: garante o fechamento automático do FileInputStream
        try (FileInputStream input = new FileInputStream(inputFilePath)) {
            // Faz o parse do stream binário e reconstrói o objeto do Protobuf
            return PersonProtos.Person.parseFrom(input);
        }
    }
}