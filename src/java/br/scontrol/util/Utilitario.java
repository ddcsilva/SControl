package br.scontrol.util;

public final class Utilitario {
    private Utilitario() {}

    public static boolean isEmpty(String dado) {
        return dado == null || dado.trim().isEmpty();
    }
}
