package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.File;
import java.io.IOException;

public class Reader {

    public Person deserialize(String inputFilePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());

        // Mantém a visibilidade direta nos campos privados para contornar a falta de getters
        objectMapper.setVisibility(
                com.fasterxml.jackson.annotation.PropertyAccessor.FIELD,
                com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.ANY
        );

        File file = new File(inputFilePath);

        // Lê o arquivo binário e reconstrói o objeto Person
        return objectMapper.readValue(file, Person.class);
    }
}