package controller;

import fila.FilaInt;
import pilha.PilhaInt;

public class SeparadorController {
    public void separa(PilhaInt origem, FilaInt pares, FilaInt impares) {
        while (!origem.isEmpty()) {
            int x = origem.pop();
            if (x % 2 == 0) pares.insert(x); else impares.insert(x);
        }
    }
}