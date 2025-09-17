import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MainApp extends JFrame {
    
    public MainApp() {
       setTitle("Pokedex");
       setSize(300, 300);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null);


       add(createButton(pikachu));
       add(createButton(charmander));
       add(createButton(bulbasaur));
       add(createButton(squirtle));
       add(createButton(jinglepuff));
       
       private JButton createButton(Pokemon pokemon){
        JButton button = new JButton(pokemon.getNome());
        button.addActionListener(e -> new Pokedex(pokemon));
        return button;
       }

       public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVision(true));
       }

        
    }
}
