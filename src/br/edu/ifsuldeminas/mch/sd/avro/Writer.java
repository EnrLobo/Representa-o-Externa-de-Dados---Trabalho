package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.Schema;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.io.Encoder;
import org.apache.avro.io.EncoderFactory;
import org.apache.avro.reflect.ReflectDatumWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Writer {

    public void serialize(Person person, String outputFilePath) throws IOException {
        // Carrega o esquema do arquivo correspondente
        Schema schema = new Schema.Parser().parse(new File("src/br/edu/ifsuldeminas/mch/sd/avro/person.avsc"));

        // Define o escritor utilizando reflexão sobre o POJO
        DatumWriter<Person> writer = new ReflectDatumWriter<>(Person.class);

        // Try-with-resources: garante o fechamento do arquivo de forma segura
        try (FileOutputStream out = new FileOutputStream(outputFilePath)) {
            Encoder encoder = EncoderFactory.get().binaryEncoder(out, null);

            writer.write(person, encoder);
            encoder.flush();
            System.out.println("Objeto serializado com sucesso em: " + outputFilePath);
        }
    }
}