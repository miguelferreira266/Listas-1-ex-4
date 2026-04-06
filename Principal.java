package view;

import java.util.*;
import controller.SeparadorController;
import fila.FilaInt;
import pilha.PilhaInt;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe inteiros da base->topo da pilha (ex.: 3 4 5 6), ou ENTER para padrão 3 4 5 6 7 8:");
        String line = sc.hasNextLine()? sc.nextLine().trim(): "";
        sc.close();
        int[] vals;
        if (line.isEmpty()) vals = new int[]{3,4,5,6,7,8};
        else { String[] t=line.split("\s+"); vals=new int[t.length]; for(int i=0;i<t.length;i++) vals[i]=Integer.parseInt(t[i]); }
        PilhaInt p = new PilhaInt();
        for (int v: vals) p.push(v);
        FilaInt A = new FilaInt();
        FilaInt B = new FilaInt();
        new SeparadorController().separa(p, A, B);
        System.out.println("Fila pares: "+A);
        System.out.println("Fila ímpares: "+B);
    }
}