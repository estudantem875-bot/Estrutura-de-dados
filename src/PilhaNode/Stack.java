package PilhaNode;

import java.util.NoSuchElementException;

public class Stack<T> {

    private PilhaNode<T> head;
    private PilhaNode<T> base;
    private int tamanho;


    private PilhaNode<Integer> max;
    private PilhaNode<Integer> min;

    public Stack() {
        head = null;
        base = null;
        max = null;
        min = null;
        tamanho = 0;
    }

    public void addNaBase(T elemento) {
        PilhaNode<T> novo = new PilhaNode<>(elemento);

        if (head == null) {
            head = novo;
            base = novo;
        } else {
            base.setNext(novo);
            base = novo;
        }
        tamanho++;
    }

    public void addFirst(T elemento) {
        PilhaNode<T> node = new PilhaNode<>(elemento);

        if (isEmpty()) {
            head = node;
            base = node;
        } else {
            node.setNext(head);
            head = node;
        }
        tamanho++;
    }

    public T peek() {
        if (head == null) {
            throw new NoSuchElementException("Pilha vazia");
        }
        return head.getData();
    }

    public T pop() {
        if (head == null) {
            throw new NoSuchElementException("Pilha vazia");
        }

        PilhaNode<T> removido = head;
        head = head.getNext();
        tamanho--;

        if (head == null) {
            base = null;
            max = null;
            min = null;
        } else {
            // Recalcula min/max somente se o nó removido era o atual
            recalcularMaior(removido);
            recalcularMenor(removido);
        }

        return removido.getData();
    }

    public T push(T elemento) {
        PilhaNode<T> novo = new PilhaNode<>(elemento);

        if (isEmpty()) {
            head = novo;
            base = novo;
        } else {
            novo.setNext(head);
            head = novo;
        }
        tamanho++;


        if (elemento instanceof Integer) {
            atualizarMaior((PilhaNode<Integer>) novo);
            atualizarMenor((PilhaNode<Integer>) novo);
        }
        return elemento;
    }

    public T pushComElementos(T elemento, int prioridade) {
        PilhaNode<T> novo = new PilhaNode<>(elemento, prioridade);

        if (head == null) {
            head = novo;
            base = novo;
            tamanho++;
            return elemento;
        }

        if (prioridade > head.getPrioridade()) {
            novo.setNext(head);
            head = novo;
            tamanho++;
            return elemento;
        }

        PilhaNode<T> aux = head;
        while (aux.getNext() != null &&
                aux.getNext().getPrioridade() >= prioridade) {
            aux = aux.getNext();
        }

        novo.setNext(aux.getNext());
        aux.setNext(novo);

        if (novo.getNext() == null) {
            base = novo;
        }

        tamanho++;
        return elemento;
    }

    public void desempilhar(int entrada) {
        if (entrada > tamanho || entrada < 0) {
            throw new NoSuchElementException(
                    "Valor de remoção incompatível com o tamanho da pilha");
        }
        for (int i = 0; i < entrada; i++) {
            pop();
        }
    }

    private void atualizarMaior(PilhaNode<Integer> node) {
        if (max == null || node.getData() > max.getData()) {
            max = node;
        }
    }

    private void atualizarMenor(PilhaNode<Integer> node) {
        if (min == null || node.getData() < min.getData()) {
            min = node;
        }
    }

    private void recalcularMaior(PilhaNode<T> removido) {
        if (removido != (PilhaNode<?>) max) return;

        PilhaNode<Integer> atual = (PilhaNode<Integer>) head;
        PilhaNode<Integer> maxTemp = atual;

        while (atual != null) {
            if (atual.getData() > maxTemp.getData()) {
                maxTemp = atual;
            }
            atual = (PilhaNode<Integer>) atual.getNext();
        }
        max = maxTemp;
    }

    private void recalcularMenor(PilhaNode<T> removido) {
        if (removido != (PilhaNode<?>) min) return;

        PilhaNode<Integer> atual = (PilhaNode<Integer>) head;
        PilhaNode<Integer> minTemp = atual;

        while (atual != null) {
            if (atual.getData() < minTemp.getData()) {
                minTemp = atual;
            }
            atual = (PilhaNode<Integer>) atual.getNext();
        }
        min = minTemp;
    }

    public Integer max() {
        if (max == null) {
            throw new NoSuchElementException("Pilha vazia ou sem inteiros");
        }
        return max.getData();
    }

    public Integer min() {
        if (min == null) {
            throw new NoSuchElementException("Pilha vazia ou sem inteiros");
        }
        return min.getData();
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public int size() {
        return tamanho;
    }

    public void imprimir() {
        PilhaNode<T> aux = head;
        while (aux != null) {
            System.out.println(aux.getData());
            aux = aux.getNext();
        }
    }
}