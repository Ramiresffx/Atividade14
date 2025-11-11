package excluiralunos;

import java.sql.*;
import javax.swing.JOptionPane;

public class ExcluirAlunos {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/escola";
        String user = "root";
        String senha = "";

        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do aluno que quer excluir:"));
            
            int confirmar = JOptionPane.showConfirmDialog(null, "quer realmente apagar o aluno com ID " + id + "?", "Confirmação", JOptionPane.YES_NO_OPTION);

            if (confirmar == JOptionPane.YES_OPTION) {
                Connection conexao = DriverManager.getConnection(url, user, senha);

                String sql = "DELETE FROM alunos WHERE id = ?";
                PreparedStatement ps = conexao.prepareStatement(sql);
                ps.setInt(1, id);

                int linhas = ps.executeUpdate();

                if (linhas > 0) {
                    JOptionPane.showMessageDialog(null, "Aluno excluído com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Nenhum aluno encontrado com esse ID.");
                }

                conexao.close();
            } else {
                JOptionPane.showMessageDialog(null, "exclusão cancelada.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro no banco de dados: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido! Digita um número certo aí.");
        }
    }
    
}
