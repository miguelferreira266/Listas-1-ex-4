package fila;

public class FilaInt {
    private static class No { int v; No nx; No(int v){ this.v=v; } }
    private No ini, fim; private int tam;
    public void insert(int v){ No n=new No(v); if(fim==null){ ini=fim=n; } else { fim.nx=n; fim=n; } tam++; }
    public int remove(){ if(isEmpty()) throw new IllegalStateException("Fila vazia"); int v=ini.v; ini=ini.nx; if(ini==null) fim=null; tam--; return v; }
    public boolean isEmpty(){ return ini==null; }
    public int size(){ return tam; }
    public int head(){ if(isEmpty()) throw new IllegalStateException("Fila vazia"); return ini.v; }
    public String list(){ StringBuilder sb=new StringBuilder("[frente -> "); for(No n=ini;n!=null;n=n.nx){ sb.append(n.v); if(n.nx!=null) sb.append(", "); } sb.append(" <- fim]"); return sb.toString(); }
    @Override public String toString(){ return list(); }
}