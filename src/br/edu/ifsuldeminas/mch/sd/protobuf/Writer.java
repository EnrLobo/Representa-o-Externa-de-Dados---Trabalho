package br.edu.ifsuldeminas.mch.sd.protobuf;

import java.io.FileOutputStream;
import java.io.IOException;

public class Writer {

    public void serialize(PersonProtos.Person person, String outputFilePath) throws IOException {
        // Try-with-resources: garante o fechamento automático do arquivo
        try (FileOutputStream output = new FileOutputStream(outputFilePath)) {
            person.writeTo(output);
            System.out.println("Objeto serializado com sucesso em: " + outputFilePath);
        }
    }
}