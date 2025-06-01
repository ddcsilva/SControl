package br.scontrol.controller;


/**
 * Classe de aux�lio para apresenta��o de componentes HTML
 * @author Pedro Quina
 */
public class Option
{

    public Option()
    {
    }

    public Option(String value, String label)
    {
        inicializa(value, label,  false);
    }

    public Option(String value, String label, boolean selected)
    {
        inicializa(value, label, selected);
    }

    public Option(int value, String label, boolean selected)
    {
        inicializa(String.valueOf(value), label, selected);
    }
    public Option(int value, String label)
    {
        inicializa(String.valueOf(value), label, false);
    }

    
    private void inicializa(String value, String label, boolean selected){
        setValue(value);
        setLabel(label);
        setSelected(selected);
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        if(value == null)
            value = "";
        this.value = value;
    }

    public String getLabel()
    {
        return label;
    }

    public void setLabel(String label)
    {
        if(label == null)
            label = "";
        this.label = label;
    }

    public boolean isSelected()
    {
        return selected;
    }

    public void setSelected(boolean selected)
    {
        this.selected = selected;
    }

    private String value;
    private String label;
    private boolean selected;
}
