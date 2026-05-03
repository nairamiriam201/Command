package command;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    private List<String> tarefas = new ArrayList<>();
    private List<Boolean> concluidas = new ArrayList<>();

    public void adicionarTarefa(String tarefa) {
        tarefas.add(tarefa);
        concluidas.add(false);
        System.out.println("Tarefa adicionada: " + tarefa);
    }

    public String removerUltimaTarefa() {
        if (tarefas.isEmpty()) return null;

        int index = tarefas.size() - 1;
        String removida = tarefas.remove(index);
        concluidas.remove(index);

        System.out.println("Tarefa removida: " + removida);
        return removida;
    }

    public void concluirTarefa(String tarefa) {
        int index = tarefas.indexOf(tarefa);
        if (index != -1) {
            concluidas.set(index, true);
            System.out.println("Tarefa concluida: " + tarefa);
        }
    }

    public void desfazerConclusao(String tarefa) {
        int index = tarefas.indexOf(tarefa);
        if (index != -1) {
            concluidas.set(index, false);
            System.out.println("Tarefa voltou para pendente: " + tarefa);
        }
    }

    public void exibirTarefas() {
        System.out.println("\n=== Lista de Tarefas ===");
        for (int i = 0; i < tarefas.size(); i++) {
            String status = concluidas.get(i) ? "[X]" : "[ ]";
            System.out.println(status + " " + tarefas.get(i));
        }
    }
}