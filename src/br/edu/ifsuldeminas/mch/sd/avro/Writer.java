package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.Schema;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.io.Encoder;
import org.apache.avro.io.EncoderFactory;
import org.apache.avro.reflect.ReflectDatumWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;

public class Writer {
    public static void main(String[] args) throws Exception {
        // Data fixa: 12 de janeiro de 2005
        Calendar cal = Calendar.getInstance();
        cal.set(2005, Calendar.JANUARY, 12);

        Address address = new Address("Rua do KKJão", 24, "Pobres", "69.666-000", "Machado", "MG");
        Person joao = new Person("João Henrique", "123.321.221.21", cal.getTime(), address);

        Schema schema = new Schema.Parser().parse(new File("src/br/edu/ifsuldeminas/mch/sd/avro/person.avsc"));
        DatumWriter<Person> writer = new ReflectDatumWriter<>(Person.class);

        FileOutputStream out = new FileOutputStream("person.avro");
        Encoder encoder = EncoderFactory.get().binaryEncoder(out, null);

        writer.write(joao, encoder);
        encoder.flush();
        out.close();
        System.out.println("Serializado com sucesso!");
    }
}