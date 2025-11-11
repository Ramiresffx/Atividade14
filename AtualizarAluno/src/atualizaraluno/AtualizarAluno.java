package atualizaraluno;

import java.sql.*;
import java.util.Scanner;

public class AtualizarAluno {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/escola";
        String usuario = "root";
        String senha = "";

        Scanner sc = new Scanner(System.in);
        System.out.println("ID do elemento: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Novo nome: ");
        String novoNome = sc.nextLine();

        String sql = "UPDATE alunos SET nome = ? WHERE id = ?";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, novoNome);
            ps.setInt(2, id);

            int linhas = ps.executeUpdate();
            if (linhas > 0)
                System.out.println("Nome atualizado com sucesso");
            else
                System.out.println("Nenhum aluno encontrado com esse ID");

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
}
