package br.scontrol.util;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;

/**
 *  @author Danilo/Lore
 *  @class AlunoTurmaDTO
 */
public class StringDateTimestamp {

    public static void main(String a[]) throws ParseException {

        String string = "22/03/2010";
        Date date;
        Timestamp timestamp, timestamp2;

        date = Utilitario.convertDate(string, "dd/MM/yyyy");

        timestamp = new Timestamp(date.getTime());

        timestamp2 = new Timestamp(Utilitario.convertDate(string, "dd/MM/yyyy").getTime());

        System.out.print(timestamp);
        System.out.print(timestamp2);
    }
}
