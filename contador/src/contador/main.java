package contador;

import javax.swing.JOptionPane;

public class main {

	public static void main(String[] args) {

  int inicio = Integer.parseInt(JOptionPane.showInputDialog("insira um numero para começar a contagem"));
  int fim = Integer.parseInt(JOptionPane.showInputDialog("insira um numero para terminar a contagem"));
  int contador = 1;
  
  for (int i = inicio; i < fim; i++) {
	  JOptionPane.showMessageDialog(null, i);
	  contador++;
  }
  
  int entre = contador - 2;
  
  JOptionPane.showMessageDialog(null, fim);
  JOptionPane.showMessageDialog(null, "A contagem possui " + contador + " numeros");
  JOptionPane.showMessageDialog(null, "A contagem possui " + entre + " numeros entre " + inicio + " e " + fim);
	}

}
