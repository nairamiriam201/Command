package command;

public class ConcluirTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private String tarefa;

    public ConcluirTarefaCommand(GerenciadorTarefas gerenciador, String tarefa) {
        this.gerenciador = gerenciador;
        this.tarefa = tarefa;
    }

    @Override
    public void execute() {
        gerenciador.concluirTarefa(tarefa);
    }

    @Override
    public void undo() {
        gerenciador.desfazerConclusao(tarefa);
    }
}