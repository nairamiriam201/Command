package command;

public class Main {
    public static void main(String[] args) {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        PainelControle painel = new PainelControle();

        System.out.println("=== Execucao imediata ===");
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Estudar Command"));
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Implementar exercicio"));
        painel.executarComando(new ConcluirTarefaCommand(gerenciador, "Estudar Command"));

        System.out.println("\n=== Desfazendo ultimo comando ===");
        painel.desfazerUltimoComando();

        System.out.println("\n=== Adicionando comandos na fila ===");
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Revisar Observer"));
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility"));
        painel.adicionarNaFila(new ConcluirTarefaCommand(gerenciador, "Implementar exercicio"));

        System.out.println("\n=== Processando fila ===");
        painel.processarFila();

        System.out.println("\n=== Estado final ===");
        gerenciador.exibirTarefas();
    }
}