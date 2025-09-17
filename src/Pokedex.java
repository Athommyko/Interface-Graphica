import javax.swing.JFrame;

public class Pokedex extends JFrame{
  
    public Pokedex pokedex(Pokemon pokemon){
        setTitle("Pokedex");
       setSize(300, 300);
       setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
       setLocationRelativeTo(null);

    }
}