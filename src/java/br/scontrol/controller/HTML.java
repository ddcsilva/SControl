package br.scontrol.controller;

import java.util.*;

/**
 * Cole��o de m�todos para aux�lio na apresenta��o dos componenes HTML com JSTL
 *
 */
public class HTML
{

    /**
     * Cria lista de op��es ( list, combo, check, radio, etc )
     * @param String[] - valores do atributo (value, option) da tag  HTML 
     * @param String[] - valores que ser�o exibidos
     * @param String   - valor que ser� marcado ao apresentar as op��es dispon�veis
     * @return Collection - lista de objetos da classe Option configurada
     */
    public static Collection createListOptions(String values[], String labels[], String selectedValue)
    {
        ArrayList optionsList = new ArrayList();
        for(int indexValues = 0; indexValues < values.length; indexValues++)
        {
            Option option = new Option(values[indexValues], labels[indexValues]);
            if(values[indexValues].equals(selectedValue))
                option.setSelected(true);
            optionsList.add(option);
        }

        return optionsList;
    }

    /**
     * Cria lista de op��es com label vazio ( null )
     * @param String[] - valores do atributo ( value, option ) da tag HTML
     * @param String   - valor que ser� selecionado ao apresentar as op��es dispon�veis
     * @return Collection - lista de objetos da classe Option configurada
     */
    public static Collection createListOptions(String values[], String selectedValue)
    {
        String labels[] = new String[values.length];
        Arrays.fill(labels, null);
        ArrayList optionsList = (ArrayList)createListOptions(values, labels, selectedValue);
        return optionsList;
    }

    
    /**
     * Cria lista de multiplas op��es ( list, combo, check, radio, etc )
     * @param String[] - valores do atributo (value, option) da tag  HTML 
     * @param String[] - valores que ser�o exibidos
     * @param String[] - valores que ser�o marcado ao apresentar as op��es dispon�veis
     * @return Collection - lista de objetos da classe Option configurada
     */
    public static Collection createListOptionsMultiSelect(String values[], String labels[], String selectedValues[])
    {
        ArrayList optionsList = (ArrayList)createListOptions(values, labels, null);
        Iterator list = optionsList.iterator();
        Arrays.sort(selectedValues);
        Option option = null;
        do
        {
            if(!list.hasNext())
                break;
            option = (Option)list.next();
            if(Arrays.binarySearch(selectedValues, option.getValue()) >= 0)
                option.setSelected(true);
        } while(true);
        return optionsList;
    }

    /**
     * Cria lista de multiplas op��es com label vazios (null)
     * @param String[] - valores do atributo (value, option) da tag  HTML 
     * @param String[] - valores que ser�o marcado ao apresentar as op��es dispon�veis
     * @return Collection - lista de objetos da classe Option configurada
     */
    public static Collection createOptionsMultiSelect(String values[], String selectedValue[])
    {
        String labels[] = new String[values.length];
        Arrays.fill(labels, null);
        ArrayList optionsList = (ArrayList)createListOptionsMultiSelect(values, labels, selectedValue);
        return optionsList;
    }

    /**
     * Seleciona multiplas op��es em uma lista de objetos da classe Option
     * @param List - lista de objetos da classe Option preenchido
     * @param String[] - lista de valores a serem encontrados e selecionados (Option.selected=true)
     * @return List - lista de objeto da classe Option configurados
     */
    public static Collection selectOptionsMultiSelect(List optionsList, String selectedValues[])
    {
        if(selectedValues != null)
        {
            Iterator list = optionsList.iterator();
            Arrays.sort(selectedValues);
            Option option = null;
            do
            {
                if(!list.hasNext())
                    break;
                option = (Option)list.next();
                if(Arrays.binarySearch(selectedValues, option.getValue()) >= 0)
                    option.setSelected(true);
            } while(true);
        }
        return optionsList;
    }

    /**
     * Seleciona op��o em uma lista de objetos da classe Option
     * @param List - lista de objetos da classe Option preenchido
     * @param String - valor a ser encontrado e selecionado ( Option.selected = true)
     * @return List - lista de objetos da clsse Option configurados
     */
    public static Collection selectOption(List optionsList, String selectedValue)
    {
        String selectedValues[] = { selectedValue };
        return selectOptionsMultiSelect(optionsList, selectedValues);
    }

    /**
     * Desmarca toda uma lista de objetos Option
     * @param List - lista de objetos da classe Option
     * @return Collection - lista de objetos com o atributo 'selected' igual a false
     */
    public static Collection unselectAllOptions(List optionsList)
    {
        return allOption(optionsList, false);
    }

    /**
     * Seleciona toda uma lista de objetos Option
     * @param List - lista de objetos da classe Option
     * @return Collection - lista de objetos com o atributo 'selected' igual a true
     */
    public static Collection selectAllOptions(List optionsList)
    {
        return allOption(optionsList, true);
    }

    /**
     * Seleciona/Desmarca toda uma lista de objetos Option
     * @param List - lista de objetos da classe Option
     * @param bollean - op��o para o atributo 'selected'
     * @return Collection - lista de objetos 
     */
    private static Collection allOption(List optionsList, boolean select)
    {
        Iterator list = optionsList.iterator();
        Option option = null;
        for(; list.hasNext(); option.setSelected(select))
            option = (Option)list.next();

        return optionsList;
    }
}
