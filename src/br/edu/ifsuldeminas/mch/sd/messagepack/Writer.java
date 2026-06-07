package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.FileOutputStream;
import java.io.IOException;

public class Writer {

    public void serialize(Person person, String outputFilePath) throws IOException {
        // Instancia o mapeador do Jackson configurado para MessagePack
        ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());

        // Força o Jackson a ler os atributos privados diretamente (ignora a falta de getters)
        objectMapper.setVisibility(
                com.fasterxml.jackson.annotation.PropertyAccessor.FIELD,
                com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.ANY
        );

        // Converte o objeto Java para um array de bytes no formato MessagePack
        byte[] bytes = objectMapper.writeValueAsBytes(person);

        // Try-with-resources: garante que o arquivo seja devidamente fechado após a escrita
        try (FileOutputStream out = new FileOutputStream(outputFilePath)) {
            out.write(bytes);
            System.out.println("Objeto serializado com sucesso em: " + outputFilePath);
        }
    }
}