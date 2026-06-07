package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.Schema;
import org.apache.avro.io.DatumReader;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.DecoderFactory;
import org.apache.avro.reflect.ReflectDatumReader;

import java.io.File;
import java.io.FileInputStream;

public class Reader {
    public static void main(String[] args) throws Exception {
        Schema schema = new Schema.Parser().parse(new File("src/br/edu/ifsuldeminas/mch/sd/avro/person.avsc"));
        DatumReader<Person> reader = new ReflectDatumReader<>(Person.class);
        FileInputStream in = new FileInputStream("person.avro");
        Decoder decoder = DecoderFactory.get().binaryDecoder(in, null);

        Person joao = reader.read(null, decoder);
        System.out.println("Dados recuperados via Avro: " + joao.toString());
    }
}