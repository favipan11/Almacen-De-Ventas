import javax.swing.JOptionPane;
import java.util.*;
public class tutoria2 {
    public static void main(String[] args) {
        int num [][] = new int[3][3];   
        int aux[][] = new int[3][3];

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num.length; j++) {
                num[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número:"));
                

                
            }
        }
        JOptionPane.showMessageDialog(null, "Matriz ingresada: " + Arrays.deepToString(num));
    }

}