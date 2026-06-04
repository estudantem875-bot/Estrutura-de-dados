package PilhaNode;

import java.util.Arrays;

public class StackWithArrays<T> {

    private int topo;
    private T[] elemento;

    public StackWithArrays(int tamanho) {
        topo = -1;
        elemento = (T[]) new Object[tamanho];
    }

    public void empilhar(T valor) {
        if (topo == elemento.length - 1) {
            throw new RuntimeException("Pilha cheia");
        }
        //aqui ja vai dobrar se tiver cheia
        if(estaCheia())DobrarTamanho();
        topo++;
        elemento[topo] = valor;
    }

    public T removerTopo() {
        if (topo == -1) {
            throw new RuntimeException("Pilha vazia");
        }
        return elemento[topo--];
    }

    public T topo() {
        if (topo == -1) {
            throw new RuntimeException("Pilha vazia");
        }
        return elemento[topo];
    }

    public void imprimir() {
        for (int i = topo; i >= 0; i--) {
            System.out.println(elemento[i]);
        }
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        System.out.println("Pilha cheia");
        return topo == elemento.length - 1;
    }

//da pra mudar chamando esse metodo em inserir se a pilha tiver cheia
    public void DobrarTamanho(){
        if(estaCheia()) {
        elemento = Arrays.copyOf(elemento, elemento.length*2);
        }
    }

    public void descartarUltimoSeTiverCheio(){
        if(estaCheia()){
            removerTopo();
        }
    }

//leetcode entre aspas
    public int diamantesLeetCode(String Minerio){
        String brutos = Minerio.replaceAll("[^<>]","");
        int diamantes =0;
        while(brutos.contains("<>")){
            brutos = brutos.replaceFirst("<>","");
            diamantes++;
        }
        return diamantes;
    }
}