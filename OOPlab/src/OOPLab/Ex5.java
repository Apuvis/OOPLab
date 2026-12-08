package OOPLab;
import java.util.Scanner;

enum HandSign {
    ROCK,
    PAPER,
    SCISSOR 
}

class Arena {
    static boolean isGameOver;
    
    Gamer g1;
    Gamer g2;
    
    void addGamers(Gamer g1, Gamer g2) {
        this.g1 = g1;
        this.g2 = g2;
    }
    
    void startGame() {
        while (!isGameOver) {
            g1.move();
            g2.move();
            StatMaker.processMoves(g1, g2);
            StatMaker.displayScores(g1, g2);
        }
    }
}

class Gamer {
    static int numofDraw;
    static int numofTrials;
    int numofWin;
    String name;
    HandSign sign;
    
    Gamer(String name) {
        this.name = name;
    }
    
    void move() {
        boolean isInputValid = false;
        Scanner input = new Scanner(System.in);
        System.out.println(this.name + " please enter p: paper s:scissor: r rock q:quit");
        
        do {
            char inChar = input.next().toLowerCase().charAt(0);
            isInputValid = false; 
            
            switch (inChar) {
                case 'q':
                    Arena.isGameOver = true;
                    break;
                case 'p':
                    sign = HandSign.PAPER;
                    break;
                case 'r':
                    sign = HandSign.ROCK;
                    break;
                case 's':
                    sign = HandSign.SCISSOR;
                    break;
                default:
                    System.out.println("your input is invalid. Please try again");
                    isInputValid = true;
                    break;
            }
        } while (isInputValid);
    }
}

class StatMaker {
    static void processMoves(Gamer g1, Gamer g2) {
        if (g1.sign == null || g2.sign == null || Arena.isGameOver) return;
        else if (g1.sign == g2.sign)
            Gamer.numofDraw++;
        else if (g1.sign == HandSign.PAPER && g2.sign == HandSign.ROCK)
            g1.numofWin++;
        else if (g1.sign == HandSign.SCISSOR && g2.sign == HandSign.PAPER)
            g1.numofWin++;
        else if (g1.sign == HandSign.ROCK && g2.sign == HandSign.SCISSOR)
            g1.numofWin++;
        else
            g2.numofWin++;
            
        Gamer.numofTrials++;
    }
    
    static void displayScores(Gamer g1, Gamer g2) {
        System.out.println(g1.name + " :" + g1.numofWin + " %" + (Gamer.numofTrials == 0 ? 0 : (float) g1.numofWin / Gamer.numofTrials) * 100f);
        System.out.println(g2.name + " :" + g2.numofWin + " %" + (Gamer.numofTrials == 0 ? 0 : (float) g2.numofWin / Gamer.numofTrials) * 100f);
        System.out.println("Num of draws: " + Gamer.numofDraw);
    }
}

public class Ex5 {
    public static void main(String[] args) {                                           
        Gamer g1 = new Gamer("gamer 1");
        Gamer g2 = new Gamer("gamer 2");
        
        Arena arena = new Arena();
        arena.addGamers(g1, g2);
        arena.startGame();
    }
}