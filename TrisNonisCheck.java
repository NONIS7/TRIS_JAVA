public class TrisNonisCheck {
    public  TrisNonisCheck(){  
    }
    public static void matchCheck(TrisNonis var0) { 
        // STatic = non serve chiamare ogni volta New TrisNonis
        //TrisNonis Var0 = passi come parametro thsi il var0
        if (var0.bton[0].getText() == "X" && var0.bton[1].getText() == "X" && var0.bton[2].getText() == "X") {
           var0.xWins(0, 1, 2);
        } else if (var0.bton[0].getText() == "X" && var0.bton[4].getText() == "X" && var0.bton[8].getText() == "X") {
           var0.xWins(0, 4, 8);
        } else if (var0.bton[0].getText() == "X" && var0.bton[3].getText() == "X" && var0.bton[6].getText() == "X") {
           var0.xWins(0, 3, 6);
        } else if (var0.bton[1].getText() == "X" && var0.bton[4].getText() == "X" && var0.bton[7].getText() == "X") {
           var0.xWins(1, 4, 7);
        } else if (var0.bton[2].getText() == "X" && var0.bton[4].getText() == "X" && var0.bton[6].getText() == "X") {
           var0.xWins(2, 4, 6);
        } else if (var0.bton[2].getText() == "X" && var0.bton[5].getText() == "X" && var0.bton[8].getText() == "X") {
           var0.xWins(2, 5, 8);
        } else if (var0.bton[3].getText() == "X" && var0.bton[4].getText() == "X" && var0.bton[5].getText() == "X") {
           var0.xWins(3, 4, 5);
        } else if (var0.bton[6].getText() == "X" && var0.bton[7].getText() == "X" && var0.bton[8].getText() == "X") {
           var0.xWins(6, 7, 8);
        } else if (var0.bton[0].getText() == "O" && var0.bton[1].getText() == "O" && var0.bton[2].getText() == "O") {
           var0.oWins(0, 1, 2);
        } else if (var0.bton[0].getText() == "O" && var0.bton[3].getText() == "O" && var0.bton[6].getText() == "O") {
           var0.oWins(0, 3, 6);
        } else if (var0.bton[0].getText() == "O" && var0.bton[4].getText() == "O" && var0.bton[8].getText() == "O") {
           var0.oWins(0, 4, 8);
        } else if (var0.bton[1].getText() == "O" && var0.bton[4].getText() == "O" && var0.bton[7].getText() == "O") {
           var0.oWins(1, 4, 7);
        } else if (var0.bton[2].getText() == "O" && var0.bton[4].getText() == "O" && var0.bton[6].getText() == "O") {
           var0.oWins(2, 4, 6);
        } else if (var0.bton[2].getText() == "O" && var0.bton[5].getText() == "O" && var0.bton[8].getText() == "O") {
           var0.oWins(2, 5, 8);
        } else if (var0.bton[3].getText() == "O" && var0.bton[4].getText() == "O" && var0.bton[5].getText() == "O") {
           var0.oWins(3, 4, 5);
        } else if (var0.bton[6].getText() == "O" && var0.bton[7].getText() == "O" && var0.bton[8].getText() == "O") {
           var0.oWins(6, 7, 8);
        } else if (var0.chance_flag == 9) {
           var0.textfield.setText("Abbinamento pareggio");
           var0.gameOver("Abbinamento pareggio");
        }
  
     }
    
}
