import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {
    private Database db;

    public AlunoDAO() {
        db = Database.getInstance();
    }

    public boolean cadastrar(Aluno a) {
        String sql = "INSERT INTO alunos(nome, email, matricula, curso) VALUES(?,?,?,?)";
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getNome());
            ps.setString(2, a.getEmail());
            ps.setString(3, a.getMatricula());
            ps.setString(4, a.getCurso());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar: " + e.getMessage());
            return false;
        }
    }

    public Aluno consultarPorMatricula(String matricula) {
        String sql = "SELECT * FROM alunos WHERE matricula = ?";
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, matricula);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Aluno(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("matricula"),
                        rs.getString("curso")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar: " + e.getMessage());
        }
        return null;
    }

    public List<Aluno> listarTodos() {
        List<Aluno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alunos";
        try (Connection c = db.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Aluno(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("matricula"),
                    rs.getString("curso")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }
}
