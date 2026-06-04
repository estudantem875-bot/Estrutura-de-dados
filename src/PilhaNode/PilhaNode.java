package PilhaNode;

public class PilhaNode<T> {
    private T data;
    private PilhaNode<T> next;
    private int Prioridade;

    public PilhaNode(T data) {
        this.data = data;
        this.next = null;
    }
    public PilhaNode(T data, int Prioridade) {
        this.data = data;
        this.Prioridade = Prioridade;
    }

    public int getPrioridade(){
        return Prioridade;
    }
    public void setPrioridade(int Prioridade){
        this.Prioridade = Prioridade;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public PilhaNode<T> getNext() {
        return next;
    }

    public void setNext(PilhaNode<T> next) {
        this.next = next;
    }
}



