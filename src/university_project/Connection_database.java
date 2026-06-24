package university_project;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
public class Connection_database {
    Connection con;
    Statement st;
    ResultSet rs;
    PreparedStatement prs;

    public Connection_database() {
        try{
          con=DriverManager.getConnection("jdbc:mysql://localhost/university","root","648164Joinda!");
          st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null,"Connection faild!\n"+e.getMessage());
        }
        
    }
    String[][]lodadData(String query){
        try{
        rs=st.executeQuery(query);
        rs.last();
        int rows=rs.getRow();
        rs.beforeFirst();
        int colns=rs.getMetaData().getColumnCount();
        String[][]data=new String[rows][colns];
        int row=0;
        while(rs.next()){
            for(int column=0;column<colns;column++){
                data[row][column]=rs.getString(column+1);
            }
            row++;
        }
        return data;
        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null,"Something wring!\n"+e.getMessage());
        }return null;
    }
    void editList(String query){
        try{
              st.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Your data has been successfuly updated!");
        }
      catch(SQLException e){
          JOptionPane.showMessageDialog(null,"Something wrong!\n"+e.getMessage());
      }
        
    }
    String[]load_data_of_Combobox(JComboBox combobox,String query,String name,String id){
        try {
            rs=st.executeQuery(query);
            rs.last();
            int rows=rs.getRow();
            rs.beforeFirst();
            String[]names=new String[rows];
            String[]ids=new String[rows];
            int row=0;
            while(rs.next()){
                names[row]=rs.getString(name);
                ids[row]=rs.getString(id);
                row++;
            }
            DefaultComboBoxModel model=new DefaultComboBoxModel(names);
            combobox.setModel(model);
            return ids;
        } catch (SQLException ex) {
          JOptionPane.showMessageDialog(null,ex.getMessage());
          return null;
        }
    }
}
