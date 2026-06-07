package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.io.DatumReader;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.DecoderFactory;
import org.apache.avro.reflect.ReflectDatumReader;

import java.io.FileInputStream;
import java.io.IOException;

public class Reader {

    public Person deserialize(String inputFilePath) throws IOException {
        // Define o leitor por reflexão a partir do POJO (não precisa do .avsc aqui)
        DatumReader<Person> reader = new ReflectDatumReader<>(Person.class);

        // Try-with-resources: garante o fechamento automático do FileInputStream
        try (FileInputStream in = new FileInputStream(inputFilePath)) {
            Decoder decoder = DecoderFactory.get().binaryDecoder(in, null);

            // Faz a leitura e reconstrói o objeto
            return reader.read(null, decoder);
        }
    }
}