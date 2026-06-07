package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.FileOutputStream;
import java.util.Date;

public class Writer {
    public static void main(String[] args) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(2005, java.util.Calendar.JANUARY, 12);

        Address address = new Address("Rua do KKJão", 24, "Pobres", "69.666-000", "Machado", "MG");
        Person joao = new Person("João Henrique", "123.321.221.21", calendar.getTime(), address);

        try {
            // Instancia o mapeador do Jackson configurado para MessagePack
            ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());

            objectMapper.setVisibility(com.fasterxml.jackson.annotation.PropertyAccessor.FIELD, com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.ANY);

            // Converte o objeto Java para um array de bytes no formato MessagePack
            byte[] bytes = objectMapper.writeValueAsBytes(joao);

            // Escreve os bytes no arquivo físico
            FileOutputStream out = new FileOutputStream("person.msgpack");
            out.write(bytes);
            out.close();

            System.out.println("Objeto serializado com sucesso usando MessagePack.");
        } catch (Exception e) {
            System.out.println("Objeto não pode ser serializado.");
            e.printStackTrace();
        }
    }
}