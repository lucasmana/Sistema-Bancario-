import javax.swing.*;

public class VerSaldo {
    float valorAtual;

    public void executar() {
        JOptionPane.showMessageDialog(null,
                "=== SALDO DA CONTA ===\n" +
                        "Seu saldo atual é: R$" + valorAtual);

        System.out.println("Saldo consultado: " + valorAtual);
    }
}