package com.apdex;

public class Apdex {

    public float calcularApdex(int satisfeitas, int toleradas, int total) {
        if (total <= 0) return 0f;
        return (satisfeitas + 0.5f * toleradas) / total;
    }
}
