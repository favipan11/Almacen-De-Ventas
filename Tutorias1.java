import javax.swing.*;
import java.util.*;
public class Tutorias1 {
    public static void main(String[] args) {
        int[] numero = new int[7];
        for (int i = 0; i < 7; i++) {
            numero[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número:"));
        }
        Arrays.sort(numero); //////estudiar un poco favi :3
        JOptionPane.showMessageDialog(null, "Números ordenados: " + Arrays.toString(numero));
    }
}
