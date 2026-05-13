package com.tuapp.postfix;

import java.util.HashMap;
import java.util.Map;

public class ConversorPostfix {

    private static Map<String, Integer> precedencia() {
        Map<String, Integer> p = new HashMap<>();
        p.put("+", 1);
        p.put("-", 1);
        p.put("*", 2);
        p.put("/", 2);
        return p;
    }

    public static String convertir(String infix) {
        Map<String, Integer> prec = precedencia();
        String[] pilaOp = new String[100];
        int topePila = -1;

        StringBuilder salida = new StringBuilder();
        String[] tokens = infix.trim().split("\\s+");

        for (String token : tokens) {
            if (esNumero(token)) {
                salida.append(token).append(" ");
            } else if (token.equals("(")) {
                pilaOp[++topePila] = token;
            } else if (token.equals(")")) {
                while (topePila >= 0 && !pilaOp[topePila].equals("(")) {
                    salida.append(pilaOp[topePila--]).append(" ");
                }
                if (topePila >= 0) topePila--;
            } else if (prec.containsKey(token)) {
                while (topePila >= 0
                        && prec.containsKey(pilaOp[topePila])
                        && prec.get(pilaOp[topePila]) >= prec.get(token)) {
                    salida.append(pilaOp[topePila--]).append(" ");
                }
                pilaOp[++topePila] = token;
            }
        }

        while (topePila >= 0) {
            salida.append(pilaOp[topePila--]).append(" ");
        }

        return salida.toString().trim();
    }

    private static boolean esNumero(String token) {
        try { Double.parseDouble(token); return true; }
        catch (NumberFormatException e) { return false; }
    }
}