package PilhaNode;

import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        testarStack();
        testarStackWithArrays();
    }

    static void testarStack() {
        System.out.println("\n=== TESTES: Stack (Pilha Encadeada) ===");

        // Stack<Integer> — push / peek / pop
        System.out.println("\n[Stack<Integer> — push / peek / pop]");
        Stack<Integer> s = new Stack<Integer>();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Elementos empilhados: 10, 20, 30");
        System.out.println("peek(): " + s.peek() + " (Esperado: 30)");
        System.out.println("pop(): " + s.pop() + " (Esperado: 30)");
        System.out.println("pop(): " + s.pop() + " (Esperado: 20)");
        System.out.println("size(): " + s.size() + " (Esperado: 1)");

        // Stack<Integer> — min / max
        System.out.println("\n[Stack<Integer> — min / max]");
        Stack<Integer> mm = new Stack<Integer>();
        mm.push(5);
        mm.push(1);
        mm.push(8);
        mm.push(3);
        System.out.println("Elementos empilhados: 5, 1, 8, 3");
        System.out.println("max(): " + mm.max() + " (Esperado: 8)");
        System.out.println("min(): " + mm.min() + " (Esperado: 1)");
        mm.pop();
        System.out.println("Após pop() (removeu 3):");
        System.out.println("max(): " + mm.max() + " (Esperado: 8)");
        System.out.println("min(): " + mm.min() + " (Esperado: 1)");
        mm.pop();
        System.out.println("Após pop() (removeu 8):");
        System.out.println("max(): " + mm.max() + " (Esperado: 5)");
        System.out.println("min(): " + mm.min() + " (Esperado: 1)");
        mm.pop();
        System.out.println("Após pop() (removeu 1):");
        System.out.println("max(): " + mm.max() + " (Esperado: 5)");
        System.out.println("min(): " + mm.min() + " (Esperado: 5)");

        // Stack<String> — addNaBase / addFirst
        System.out.println("\n[Stack<String> — addNaBase / addFirst]");
        Stack<String> ls = new Stack<String>();
        ls.addFirst("B");
        ls.addFirst("A");
        ls.addNaBase("C");
        System.out.println("Estrutura (addFirst B, addFirst A, addNaBase C):");
        System.out.println("peek(): " + ls.peek() + " (Esperado: A)");
        System.out.println("size(): " + ls.size() + " (Esperado: 3)");

        // Stack<String> — pushComElementos (prioridade)
        System.out.println("\n[Stack<String> — pushComElementos (prioridade)]");
        Stack<String> ps = new Stack<String>();
        ps.pushComElementos("baixo", 1);
        ps.pushComElementos("alto",  3);
        ps.pushComElementos("medio", 2);
        System.out.println("Inseridos: 'baixo' (prio 1), 'alto' (prio 3), 'medio' (prio 2)");
        System.out.println("peek() (maior prioridade): " + ps.peek() + " (Esperado: alto)");
        ps.pop();
        System.out.println("Após remover topo, novo peek(): " + ps.peek() + " (Esperado: medio)");

        // Stack<Integer> — desempilhar(n)
        System.out.println("\n[Stack<Integer> — desempilhar(n)]");
        Stack<Integer> ds = new Stack<Integer>();
        for (int i = 1; i <= 5; i++) ds.push(i);
        System.out.println("Pilha inicial de 1 a 5 criada.");
        ds.desempilhar(3);
        System.out.println("Após desempilhar(3) elementos:");
        System.out.println("size(): " + ds.size() + " (Esperado: 2)");
        System.out.println("peek(): " + ds.peek() + " (Esperado: 2)");

        // Stack<Integer> — isEmpty
        System.out.println("\n[Stack<Integer> — isEmpty]");
        Stack<Integer> empty = new Stack<Integer>();
        System.out.println("isEmpty() em pilha nova: " + empty.isEmpty() + " (Esperado: true)");
        empty.push(99);
        System.out.println("isEmpty() após push(99): " + empty.isEmpty() + " (Esperado: false)");

        // Stack<Integer> — imprimir
        System.out.println("\n[Stack<Integer> — imprimir]");
        Stack<Integer> imp = new Stack<Integer>();
        imp.push(1);
        imp.push(2);
        imp.push(3);
        System.out.println("Imprimindo pilha (Esperado: 3, 2, 1):");
        imp.imprimir();

        // Stack<Integer> — exceções
        System.out.println("\n[Stack<Integer> — exceções]");
        try {
            new Stack<Integer>().pop();
            System.out.println("Falha: Deveria ter lançado exceção");
        } catch (NoSuchElementException e) {
            System.out.println("Capturado pop() em pilha vazia: " + e.getMessage() + " (Esperado: Pilha vazia)");
        }
        try {
            new Stack<Integer>().desempilhar(5);
            System.out.println("Falha: Deveria ter lançado exceção");
        } catch (NoSuchElementException e) {
            System.out.println("Capturado desempilhar(5) inválido: " + e.getMessage() + " (Esperado: Valor de remoção incompatível...)");
        }
    }

    static void testarStackWithArrays() {
        System.out.println("\n=== TESTES: StackWithArrays (Pilha baseada em Array) ===");

        // StackWithArrays<Integer> — empilhar / topo / removerTopo
        System.out.println("\n[StackWithArrays<Integer> — empilhar / topo / removerTopo]");
        StackWithArrays<Integer> sa = new StackWithArrays<Integer>(3);
        sa.empilhar(10);
        sa.empilhar(20);
        sa.empilhar(30);
        System.out.println("Elementos empilhados: 10, 20, 30");
        System.out.println("topo(): " + sa.topo() + " (Esperado: 30)");
        System.out.println("removerTopo(): " + sa.removerTopo() + " (Esperado: 30)");
        System.out.println("topo(): " + sa.topo() + " (Esperado: 20)");

        // StackWithArrays<Integer> — DobrarTamanho automático
        System.out.println("\n[StackWithArrays<Integer> — DobrarTamanho automático]");
        StackWithArrays<Integer> auto = new StackWithArrays<Integer>(2);
        auto.empilhar(1);
        auto.empilhar(2);
        System.out.println("Pilha inicial de tamanho 2 cheia.");
        auto.empilhar(3); // Deve dobrar de tamanho automaticamente
        System.out.println("Após empilhar(3) (dobrou capacidade):");
        System.out.println("topo(): " + auto.topo() + " (Esperado: 3)");
        auto.empilhar(4);
        System.out.println("Após empilhar(4):");
        System.out.println("topo(): " + auto.topo() + " (Esperado: 4)");

        // StackWithArrays<String> — estaVazia / estaCheia
        System.out.println("\n[StackWithArrays<String> — estaVazia / estaCheia]");
        StackWithArrays<String> sv = new StackWithArrays<String>(2);
        System.out.println("estaVazia() inicial: " + sv.estaVazia() + " (Esperado: true)");
        sv.empilhar("x");
        System.out.println("estaVazia() após empilhar 'x': " + sv.estaVazia() + " (Esperado: false)");
        sv.empilhar("y");
        System.out.println("estaCheia() após empilhar 'y': " + sv.estaCheia() + " (Esperado: true)");

        // StackWithArrays<Integer> — descartarUltimoSeTiverCheio
        System.out.println("\n[StackWithArrays<Integer> — descartarUltimoSeTiverCheio]");
        StackWithArrays<Integer> dc = new StackWithArrays<Integer>(2);
        dc.empilhar(1);
        dc.empilhar(2);
        System.out.println("Pilha cheia com 1, 2.");
        dc.descartarUltimoSeTiverCheio();
        System.out.println("Após descartar topo se cheio:");
        System.out.println("topo(): " + dc.topo() + " (Esperado: 1)");

        // StackWithArrays<Integer> — imprimir
        System.out.println("\n[StackWithArrays<Integer> — imprimir]");
        StackWithArrays<Integer> imp2 = new StackWithArrays<Integer>(4);
        imp2.empilhar(1);
        imp2.empilhar(2);
        imp2.empilhar(3);
        System.out.println("Imprimindo pilha (Esperado: 3, 2, 1):");
        imp2.imprimir();

        // StackWithArrays — diamantesLeetCode
        System.out.println("\n[StackWithArrays — diamantesLeetCode]");
        StackWithArrays<String> dl = new StackWithArrays<String>(1);
        System.out.println("diamantesLeetCode(\"<><><>\"): " + dl.diamantesLeetCode("<><><>") + " (Esperado: 3)");
        System.out.println("diamantesLeetCode(\"<<>>\"): " + dl.diamantesLeetCode("<<>>") + " (Esperado: 2)");
        System.out.println("diamantesLeetCode(\"<lixo>\"): " + dl.diamantesLeetCode("<lixo>") + " (Esperado: 1)");
        System.out.println("diamantesLeetCode(\"abc\"): " + dl.diamantesLeetCode("abc") + " (Esperado: 0)");
        System.out.println("diamantesLeetCode(\"><\"): " + dl.diamantesLeetCode("><") + " (Esperado: 0)");

        // StackWithArrays — exceções
        System.out.println("\n[StackWithArrays — exceções]");
        try {
            new StackWithArrays<Integer>(2).removerTopo();
            System.out.println("Falha: Deveria ter lançado exceção");
        } catch (RuntimeException e) {
            System.out.println("Capturado removerTopo() em pilha vazia: " + e.getMessage() + " (Esperado: Pilha vazia1)");
        }
        try {
            new StackWithArrays<Integer>(2).topo();
            System.out.println("Falha: Deveria ter lançado exceção");
        } catch (RuntimeException e) {
            System.out.println("Capturado topo() em pilha vazia: " + e.getMessage() + " (Esperado: Pilha vazia)");
        }
    }
}