import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class TrisNonis implements ActionListener{
    JFrame frame= new JFrame();
    JPanel t_panel = new JPanel();
    JPanel bt_panel = new  JPanel();
    JLabel textfield = new JLabel();
    JButton[] bton = new JButton[9];
    int chance_flag=0;
    Random random = new Random();
    boolean pl1_chance;


    TrisNonis() {  // INTERFACCIA TRIS

        // INTERO QUADRATO PER GIOCARE A TRIS
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,800);
        frame.getContentPane().setBackground(new Color(50,50,50));
        frame.setTitle("TRISNONIS");
        frame.setLayout(new BorderLayout());

        // INTERFACCIA PER LA LABEL CARICAMENTO O TOCCA CHI
        textfield.setBackground(new Color(10,10,250));
        textfield.setForeground(new Color(250,10,0));
        textfield.setFont(new Font("Ink Free",Font.BOLD,75));
        textfield.setHorizontalAlignment(JLabel.CENTER);
        textfield.setOpaque(true);
        textfield.setText("TRISSS NONISS");


        // PANNELLO PER LA LABEL CON SCRITTO CARICAMENTO O TOCCA A CHI
        t_panel.setLayout(new BorderLayout());
        t_panel.setBounds(0,0,800,100); 

        // PANNELLO PER I BOTTONI
        bt_panel.setLayout(new GridLayout(3,3)); // GRIGLIA 3x3
        bt_panel.setBackground(new Color(150, 150, 150));
        for(int i =0;i<9;i++){
            bton[i]= new JButton();      // Crea fisicamente il bottone i-esimo
            bt_panel.add(bton[i]);// Lo aggiunge alla griglia
            bton[i].setFont(new Font("Ink Free", Font.BOLD, 120));  // Font enorme per X e O
            bton[i].setFocusable(false);        // Toglie il rettangolino tratteggiato quando clicchi
            bton[i].addActionListener(this);     // Dice al bottone: "Se vieni cliccato, avvisa questa classe"

        }

        t_panel.add(textfield);  // AGGIUNGERE AL PANNELLO IL TEXT FIELD CHE VOGLIA SCRIVERE
        frame.add(t_panel,BorderLayout.NORTH); // PER AGGIUNGERLO AL PANNELLO AL NORTH DEL FRAME 
        frame.add(bt_panel);
        frame.setVisible(true);  // PER VEDERE IL FRAME DEL GIOCO
        startGame();
    }

    public void startGame(){
        try {
            textfield.setText("Caricamentoo..");
            Thread.sleep(2000);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int chance = random.nextInt(100);

        if(chance%2==0){
            pl1_chance = true;
            textfield.setText("X turn");
        } else{
            pl1_chance=false;
            textfield.setText("O turn");
        }
    }

    public void gameOver(String s){
        chance_flag=0; // Per capire se il gioco è in corso oppure no 
        // crea un pop-up:
        /*
        int n = JOptionPane.showOptionDialog(
            frame,                     // La finestra "madre" sopra cui apparirà il pop-up
            "GAME OVER\n" + s,         // Il messaggio (s è la stringa che dice chi ha vinto)
            "GAME OVER",               // Il titolo della finestrella
            JOptionPane.YES_NO_CANCEL_OPTION, // Il tipo di opzioni standard (che noi sovrascriviamo)
            JOptionPane.QUESTION_MESSAGE,     // L'icona (punto di domanda)
            null,                      // Icona personalizzata (non usata)
            option,                    // L'array con i nostri testi ("ricominciare", "uscire")
            option[0]                  // Il tasto selezionato di default
        );
        */
        Object[] option ={"ricominciare", "uscire"};
        int n = JOptionPane.showOptionDialog(frame, "GAME OVER\n" + s, "GAME OVER", JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE, null, option, option[0]);
        if (n==0){
            //n conterrà un numero intero che rappresenta la scelta dell'utente:
            frame.dispose(); // Distrugge la finestra attuale e libera la memoria
            new TrisNonis(); // Crea una NUOVA istanza del gioco da zero
        } else{
            frame.dispose(); //// Chiude semplicemente la finestra e il programma termina
        }
    }

    public void xWins(int x1,int x2, int x3){
        bton[x1].setBackground(Color.RED);
        bton[x2].setBackground(Color.RED);
        bton[x3].setBackground(Color.RED);
        for(int i=0;i<9;i++){
            bton[i].setEnabled(false); //Disabilita tutti i 9 bottoni della griglia.
        }
        textfield.setText("X è il vincitore");
        gameOver("X è il vincitore");
    }

    public void oWins(int x1,int x2, int x3){
        bton[x1].setBackground(Color.BLUE);
        bton[x2].setBackground(Color.BLUE);
        bton[x3].setBackground(Color.BLUE);
        for(int i=0;i<9;i++){
            bton[i].setEnabled(false); //Disabilita tutti i 9 bottoni della griglia.
        }
        textfield.setText("O è il vincitore");
        gameOver("O è il vincitore");
    }

    /*
    actionPerformed è il cervello operativo del tuo gioco. È il pezzo di codice 
    che "si sveglia" ogni volta che un giocatore clicca su uno dei 9 bottoni della griglia.
     */
    public void actionPerformed(ActionEvent e){
        for(int i = 0; i<9; i++){
            if (e.getSource() == bton[i]){
                /*
                e.getSource() recupera l'oggetto che è stato appena cliccato. 
                Se corrisponde a bton[i], il programma sa esattamente su quale 
                casella della griglia (da 0 a 8) l'utente ha agito.
                 */
                    if (pl1_chance){ //logica per capire che giocatore tocca, TRUE
                        if (bton[i].getText().equals("")){
                            bton[i].setForeground(new Color(255,0,0));
                            bton[i].setText("X");
                            pl1_chance = false;
                            textfield.setText("O, Tocca a te");
                            chance_flag++;
                            TrisNonisCheck.matchCheck(this);
                        }
                    }else{ // FALSE
                        if (bton[i].getText().equals("")){ // controlla se il bottone è vuoto.
                            bton[i].setForeground(new Color(0,0,255)); // testo Blue
                            bton[i].setText("O"); // scrive O nel bottone  
                            pl1_chance = true; // passa la mano all'altro giocatore
                            textfield.setText("X, Tocca a te");
                            chance_flag++; // aumenta il numero di mosse fatte (utile per un pareggio)

                            TrisNonisCheck.matchCheck(this);
                                                        
                            /*
                            Dopo ogni singolo click, il programma chiama un metodo esterno 
                            ( un'altra classe chiamata TrisNonisCheck).

                                Passando this, permetti a quel metodo di "leggere" 
                                lo stato attuale della tua scacchiera.

                                Quel metodo controllerà se, dopo quest'ultima mossa, 
                                si è creata una linea da tre (orizzontale, verticale o diagonale).
                            
                            */

                        }
                    }
            }
        }
    }


}