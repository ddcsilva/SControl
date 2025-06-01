// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3)
// Source File Name:   Format.java

package br.scontrol.util;

import java.math.BigDecimal;
import java.text.*;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Utilitario {
    
    /**
     * Converte uma data em string
     * @param Date - data
     * @param String - formto para convers�o da data
     * @return String - string com a data
     */
    public static String convertDate(Date date, String format) {
        if(date != null) {
            SimpleDateFormat sdf = format != null ? new SimpleDateFormat(format) : new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            return sdf.format(date);
        } else {
            return "";
        }
    }
    
    /**
     * Converte um string em uma data
     * @param String - string com uma data v�lida
     * @param String - formato da data na string
     * @return Date - data
     */
    public static Date convertDate(String date, String format)
    throws ParseException {
        if(date != null) {
            SimpleDateFormat sdf = format != null ? new SimpleDateFormat(format) : new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            return sdf.parse(date);
        } else {
            return null;
        }
    }
    
    /**
     * Converte um n�mero real em uma string formatada
     * @param double - n�mero
     * @param String - formato ( m�scara )
     * @return String - string com o n�mero no formato desejado
     */
    public static String convertNumber(double number, String format) {
        return convertNumber(number, format, new Locale("PT", "BR"));
    }
    
    /**
     * Converte um n�mero real em uma string formatada de acordo com a localidade
     * @param double - n�mero
     * @param String - formato ( m�scara )
     * @param Locale - localiza��o
     * @return String - string com o n�mero no formato desejado
     */
    public static String convertNumber(double number, String format, Locale locale) {
        DecimalFormat df = format != null ? new DecimalFormat(format) : new DecimalFormat("0.00");
        df.setDecimalFormatSymbols(new DecimalFormatSymbols(locale));
        return df.format(number);
    }
    
    /**
     * Converte uma string num�rica em um n�mero
     * @param String - string com um n�mero v�lido
     * @param String - formato ( m�scara )
     * @return double - n�mero convertido
     */
    public static double convertNumber(String number, String format)
    throws ParseException {
        return convertNumber(number, format, new Locale("PT", "BR"));
    }
    
    /**
     * Converte uma string num�rica em um n�mero
     * @param String - string com um n�mero v�lido
     * @param String - formato ( m�scara )
     * @param Locale - localiza��o
     * @return double - n�mero convertido
     */
    public static double convertNumber(String number, String format, Locale locale)
    throws ParseException {
        DecimalFormat df = format != null ? new DecimalFormat(format) : new DecimalFormat("0.00");
        df.setDecimalFormatSymbols(new DecimalFormatSymbols(locale));
        number = convertNumber(df.parse(number).doubleValue(), format);
        return df.parse(number).doubleValue();
    }
    
    /**
     * Converte uma string num�rica em um objeto da classe BigDecimal
     * @param String - string com um n�mero v�lido
     * @return BigDecimal - objeto 
     */
    public static BigDecimal convertNumber(String valorBr) {
        valorBr = valorBr.replace(".", "").replace(",", ".");
        return new BigDecimal(valorBr);
    }
    
    /**
     * Converte um objeto da classe BigDecimal em uma String
     * @param BigDecimal - valor a ser convertido
     * @return String - valor convertido 
     */
    public static String convertNumber(BigDecimal valorUs) {
        DecimalFormat decimalFormat = new DecimalFormat();
        return decimalFormat.format(valorUs);
    }
    
    /**
     * Verifica se uma string � um n�mero v�lido
     * @param String - n�mero a ser validado
     * @return boolean - true, false caso seja um n�mero v�lido
     */
    public static boolean isNaN(String str) {
        try {
            convertNumber(str);
        } catch(Exception e) {
            return false;
        }
        return true;
    }
    
    /**
     * Verifica se uma string � um inteiro v�lido
     * @param String - n�mero inteiro a ser validado
     * @return boolean - true, false caso seja um inteiro v�lido
     */
    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
        } catch(Exception e) {
            return false;
        }
        return true;
    }
    
    /**
     * Converte uma lista de string em um Array de string
     * @param List - lista de strings
     * @return String[] - array
     */
    public static String[] listToArray(List lista){
        
        String[] array= new String[lista.size()];
        for(int index=0; index < lista.size(); index++)
            array[index]= (String)lista.get(index);
        return array;
    }
    
    /**
     * Verifica se a String cont�m null ou ""
     * @param String - string a ser validada
     * @return boolean - true, ou false caso a string contenha dados
     */
    public static boolean isEmpty(String dado){
        return (dado.equals(null) || dado.equals("") )?true:false;
    }
    
    
}
