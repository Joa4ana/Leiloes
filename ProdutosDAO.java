import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;

    // SALVAR PRODUTO NO BANCO
    public void cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        conn = new conectaDAO().connectDB();

        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());

            prep.executeUpdate();
            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto: " + erro.getMessage());

        } finally {
            try {
                conn.close();
            } catch (Exception e) {
            }
        }
    }

    // LISTAR PRODUTOS DO BANCO
    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos";

        conn = new conectaDAO().connectDB();

        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO obj = new ProdutosDTO();
                obj.setId(resultset.getInt("id"));
                obj.setNome(resultset.getString("nome"));
                obj.setValor(resultset.getInt("valor"));
                obj.setStatus(resultset.getString("status"));

                lista.add(obj);
            }

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + erro.getMessage());

        } finally {
            try {
                conn.close();
            } catch (Exception e) {
            }
        }

        return lista;
    }

    void venderProduto(int id) {
      String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";

    Connection conn = new conectaDAO().connectDB();
    PreparedStatement pstm = null;

    try {
        pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        pstm.execute();

        pstm.close();
    } catch (SQLException erro) {
        JOptionPane.showMessageDialog(null, "Erro ao vender produto: " + erro.getMessage());
    }
    }
    public ArrayList<ProdutosDTO> listarVendas() {

    ArrayList<ProdutosDTO> lista = new ArrayList<>();
    String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

    conn = new conectaDAO().connectDB();

    try {
        prep = conn.prepareStatement(sql);
        resultset = prep.executeQuery();

        while (resultset.next()) {
            ProdutosDTO obj = new ProdutosDTO();
            obj.setId(resultset.getInt("id"));
            obj.setNome(resultset.getString("nome"));
            obj.setValor(resultset.getInt("valor"));
            obj.setStatus(resultset.getString("status"));

            lista.add(obj);
        }

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null, "Erro ao listar vendas: " + erro.getMessage());

    } finally {
        try {
            conn.close();
        } catch (Exception e) {}
    }

    return lista;
    }

}