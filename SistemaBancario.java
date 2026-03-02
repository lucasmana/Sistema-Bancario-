import javax.swing.*;
import javax.swing.JOptionPane;


public class SistemaBancario {
    static String deposito;
    static String sacar;
    static int verificar;
    static float saldo ;
    String nomeusuario ;


    public static void main(String[]args){
        JOptionPane.showMessageDialog(null,"Bem vindo ao BB");
        String nomeusuario = JOptionPane.showInputDialog("Digite o seu nome");

      String saldox =  JOptionPane.showInputDialog("Digite o seu saldo");
      saldo = Integer.parseInt(saldox);

      JOptionPane.showMessageDialog(null,"Qual opereacao Bancaria faremos Hoje?")
      ;

 String  deposito = String.valueOf(JOptionPane.showInternalConfirmDialog(null,"Deposito?"));
      verificar =  JOptionPane.showInternalConfirmDialog(null,"Verificacao de Saldo ");
          sacar = String.valueOf(JOptionPane.showInternalConfirmDialog(null,"Sacar?"));
                  }

    }

