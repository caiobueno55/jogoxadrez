import javax.swing.*;
public class HelloSwing {
 public static void main(String[] args) {
 // Criar a janela principal
 JFrame frame = new JFrame("Meu Primeiro Programa Swing");
 frame.setSize(300, 200);
 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

 // Criar um rótulo com texto
 JLabel label = new JLabel("Olá, Java Swing!");
 label.setHorizontalAlignment(JLabel.CENTER);

 // Adicionar o rótulo à janela
 frame.add(label);

 // Exibir a janela
 frame.setVisible(true);
 }
}