package agenda.dao;

import agenda.model.AgendaModel;
import agenda.db.ConnectioDB;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import java.sql.Statement;
import java.sql.ResultSet;
     

public class AgendaDAO {
   private static final  String SQL_INSERT="INSERT INTO tb_agenda(nome,email,telefone) VALUES(?,?,?)";
   private static final String SQL_GET_ALL = "SELECT * FROM tb_agenda WHERE 1";

    
   public static void inserir(AgendaModel agenda){
       try(Connection conn = ConnectioDB.getConnection();
               PreparedStatement ps = conn.prepareStatement(SQL_INSERT)){
           ps.setString(1, agenda.getNome());
           ps.setString(2, agenda.getEmail());
           ps.setString(3, agenda.getTelefone());
           
           ps.executeUpdate();
       }catch(SQLException e){
            throw new RuntimeException("erro ao inserir:"+e.getMessage(),e);
       
   }
}
   public static List<AgendaModel> getAllUsers(){
        List<AgendaModel> lam = new ArrayList<>();
        try(Connection con = ConnectioDB.getConnection(); Statement stmt = con.createStatement();){
               ResultSet rs = stmt.executeQuery(SQL_GET_ALL);
               
               
               while(rs.next()){
                   AgendaModel am = new AgendaModel();
                   String id = rs.getString("id");
                   String nome = rs.getString("nome"); 
                   String email = rs.getString("email");     
                   String telefone = rs.getString("telefone");
                   am.setId(Integer.parseInt(id));
                   am.setNome(nome);
                   am.setEmail(email);
                   am.setTelefone(telefone);
                   lam.add(am);

               }
           
 }catch(SQLException e){
            System.out.println("Não foi possivel conectar-se ao banco de dados! ERROR: " + e.getMessage());
        }
        return lam;
    }
}              

