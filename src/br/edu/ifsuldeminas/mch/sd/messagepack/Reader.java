package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.File;

public class Reader {
    public static void main(String[] args) {
        try {
            ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());

            objectMapper.setVisibility(com.fasterxml.jackson.annotation.PropertyAccessor.FIELD, com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.ANY);

            File file = new File("person.msgpack");

            // Lê o arquivo binário e reconstrói o objeto Person
            Person joao = objectMapper.readValue(file, Person.class);

            if (joao != null) {
                System.out.println("Objeto recuperado com sucesso:\n");
                System.out.println(joao);
                System.out.println(joao.getAddress());
            }
        } catch (Exception e) {
            System.out.println("Objeto não pode ser desserializado.");
            e.printStackTrace();
        }
    }
}