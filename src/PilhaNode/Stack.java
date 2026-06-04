package PilhaNode;

import java.util.NoSuchElementException;
import java.util.regex.Pattern;

public class Stack <T> {

    private PilhaNode<T> head;
    private PilhaNode<T> base;
    private int tamanho;
    private T elemento;

    public Stack() {
        head = null;
        base = null;
        tamanho = 0;
    }

    //add na base
    public void addNaBase(T elemento){
    PilhaNode<T> novo = new PilhaNode<>(elemento);
    if(head == null){
        head = novo;
        base = novo;
    }else{
        base.setNext(head);
        head = novo;
    }
    tamanho++;
    }

    public void addFirst(T elemento) {
        PilhaNode<T> node = new PilhaNode<>(elemento);
        head.setNext(node);
        head = node;
        base = node;
        tamanho++;
    }

    public T peek(){
        if(head == null){
            throw  new NoSuchElementException("lista vazia");
        }
        return head.getData();
    }

    public T pop(){
        if(tamanho == 0 || head == null){
            throw  new NoSuchElementException("lista vazia");
        }
        T removido= head.getData();
        PilhaNode<T> aux = head.getNext();
        head = aux;
        tamanho--;
        if(head == null){base=null;}
        return removido;
    }

    public T push(T elemento) {
        PilhaNode<T> novo = new PilhaNode<>(elemento);
        novo.setNext(head.getNext());
        head.setNext(novo);
        if (tamanho == 0) {
            base = novo;
        }
        tamanho++;
        return elemento;
    }

    public T pushComElementos(T elemento, int Prioridade){
        PilhaNode<T> novo = new PilhaNode<>(elemento,Prioridade);

        if(head==null){
            head = novo;
            base = novo;
            tamanho++;
            return elemento;
        }
        if(Prioridade> head.getPrioridade()){
            novo.setNext(head);
            head = novo;
            tamanho++;
            return elemento;
        }
        if (novo.getNext() == null){
            base = novo;
        }
        PilhaNode<T> aux = head;

        while(aux.getNext()!=null && aux.getNext().getPrioridade()>=Prioridade){
            aux = aux.getNext();
        }
        novo.setNext(aux.getNext());
        aux.setNext(novo);

            tamanho++;
            return elemento;
    }
    
    public void desempilhar (int entrada) {
        if(entrada>tamanho||entrada<0){
            throw new NoSuchElementException("o valor de remocao nao é compativel" +
                    " com o tamanho da pilha");
        }
        for (int i = 0; i <entrada ; i++) {
            pop();
        }
    }


}
