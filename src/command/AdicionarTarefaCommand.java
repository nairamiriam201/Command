package command;

public class AdicionarTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private String tarefa;

    public AdicionarTarefaCommand(GerenciadorTarefas gerenciador, String tarefa) {
        this.gerenciador = gerenciador;
        this.tarefa = tarefa;
    }

    @Override
    public void execute() {
        gerenciador.adicionarTarefa(tarefa);
    }

    @Override
    public void undo() {
        gerenciador.removerUltimaTarefa();
    }
}