import java.util.Scanner;

/** Interface de linha de comando. Só lê comandos e imprime resultados. */
public class Main {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner in = new Scanner(System.in);

        System.out.println("Gerenciador de tarefas. Comandos: add, done, list, quit");

        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) break;
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length < 2) {
                        System.out.println("Uso: add <titulo> [low|medium|high]");
                        break;
                    }
                    System.out.println("Criada: " + addFromText(manager, parts[1]));
                    break;
                case "done":
                    if (parts.length < 2) {
                        System.out.println("Uso: done <id>");
                        break;
                    }
                    completeFromText(manager, parts[1]);
                    break;
                case "list":
                    manager.listByPriority().forEach(System.out::println);
                    break;
                case "quit":
                    System.out.println("Ate mais!");
                    return;
                default:
                    System.out.println("Comando desconhecido: " + command);
            }
        }
    }

    /** Se a última palavra for uma prioridade válida, usa ela; senão, usa MEDIUM. */
    private static Task addFromText(TaskManager manager, String text) {
        int lastSpace = text.lastIndexOf(' ');
        if (lastSpace > 0) {
            String last = text.substring(lastSpace + 1).toUpperCase();
            try {
                Task.Priority priority = Task.Priority.valueOf(last);
                return manager.add(text.substring(0, lastSpace).trim(), priority);
            } catch (IllegalArgumentException ignored) {
                // a última palavra não é prioridade, então faz parte do título
            }
        }
        return manager.add(text, Task.Priority.MEDIUM);
    }

    private static void completeFromText(TaskManager manager, String text) {
        try {
            int id = Integer.parseInt(text.trim());
            System.out.println(manager.complete(id) ? "Concluida!" : "Tarefa nao encontrada.");
        } catch (NumberFormatException e) {
            System.out.println("O id precisa ser um numero.");
        }
    }
}
