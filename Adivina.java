import java.util.Scanner;
import java.util.Random;
import javax.swing.JOptionPane;
public class Adivina {
    public static void main (String [] args){
        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();
        JOptionPane.showMessageDialog(null, "* * * ADIVINANZA * * *");
        Boolean respuesta = Boolean.parseBoolean(JOptionPane.showInputDialog("Quieres jugar?: true/false"));
        if(respuesta){
            int contador=1;
            int numAleatorio = aleatorio.nextInt(50);
            JOptionPane.showMessageDialog(null, "Jueguemos entonces");
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Adivina el numero: "));
            while(numero != numAleatorio){
                if(numero > numAleatorio){
                    JOptionPane.showMessageDialog(null, "Pista: es menor.");
                    numero = Integer.parseInt(JOptionPane.showInputDialog("Intenta de nuevo: "));
                }else if(numero < numAleatorio){
                    JOptionPane.showMessageDialog(null, "Pista: es mayor");
                    numero = Integer.parseInt(JOptionPane.showInputDialog("Intenta de nuevo: "));
                }
                contador++;
            }
            JOptionPane.showMessageDialog(null, "Adivinaste, el numero es: "+numAleatorio+" y realizaste "+contador+" intentos");
        }else if(!respuesta){
            JOptionPane.showMessageDialog(null, "ADIOS.");
        }
    }
}