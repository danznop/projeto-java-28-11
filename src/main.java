import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final AlunoDAO dao = new AlunoDAO();

    public static void main(String[] args) {
        while (true) {
            menu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": cadastrar(); break;
                case "2": consultar(); break;
                case "3": listar(); break;
                case "0": System.out.println("Saindo..."); return;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void menu() {
        System.out.println("\n=== Sistema de Gestão de Alunos ===");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Consultar por matrícula");
        System.out.println("3 - Listar todos");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private static void cadastrar() {
        System.out.print("Nome: "); String nome = sc.nextLine().trim();
        System.out.print("Email: "); String email = sc.nextLine().trim();
        System.out.print("Matrícula: "); String mat = sc.nextLine().trim();
        System.out.print("Curso: "); String curso = sc.nextLine().trim();

        Aluno a = new Aluno(0, nome, email, mat, curso);
        boolean ok = dao.cadastrar(a);
        if (ok) System.out.println("Aluno cadastrado com sucesso.");
        else System.out.println("Falha ao cadastrar (verifique se matrícula já existe).");
    }

    private static void consultar() {
        System.out.print("Informe matrícula: ");
        String mat = sc.nextLine().trim();
        Aluno a = dao.consultarPorMatricula(mat);
        if (a != null) System.out.println("Encontrado: " + a);
        else System.out.println("Aluno não encontrado.");
    }

    private static void listar() {
        List<Aluno> todos = dao.listarTodos();
        if (todos.isEmpty()) System.out.println("Nenhum aluno cadastrado.");
        else {
            System.out.println("\n--- Lista de alunos ---");
            for (Aluno a : todos) System.out.println(a);
        }
    }
}

