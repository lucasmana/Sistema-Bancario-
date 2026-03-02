import javax.swing.*;

public class Sacar {
    float valorAtual;
    float sacar;

    public void executar() {
        int resposta = JOptionPane.showConfirmDialog(null,
                "Deseja fazer um saque?\nSaldo atual: R$" + valorAtual,
                "Saque",
                JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            String saq = JOptionPane.showInputDialog("Qual valor a ser sacado?");
            sacar = Float.parseFloat(saq);

            if (sacar <= valorAtual) {
                valorAtual = valorAtual - sacar;
                JOptionPane.showMessageDialog(null,
                        "Saque de R$" + sacar + " realizado!\n" +
                                "Saldo atual: R$" + valorAtual);

                System.out.println("Valor sacado: " + sacar);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Saldo insuficiente!\n" +
                                "Seu saldo é: R$" + valorAtual);
                System.out.println("Tentativa de saque: " + sacar + " - SALDO INSUFICIENTE");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Operação cancelada!");
        }
    }
}