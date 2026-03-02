import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // Instanciando os objetos
        Depositar depositar = new Depositar();
        Sacar sacar = new Sacar();
        VerSaldo verSaldo = new VerSaldo();

        // Compartilhar o mesmo saldo entre as classes
        float saldoCompartilhado = 1000; // Saldo inicial

        depositar.valorAtual = saldoCompartilhado;
        sacar.valorAtual = saldoCompartilhado;
        verSaldo.valorAtual = saldoCompartilhado;

        JOptionPane.showMessageDialog(null,
                "🏦 BEM VINDO AO SISTEMA BANCÁRIO 🏦\n\n" +
                        "Saldo inicial: R$" + saldoCompartilhado);

        // Menu principal
        while (true) {
            String menu = "=== MENU PRINCIPAL ===\n\n" +
                    "1 - Depositar\n" +
                    "2 - Sacar\n" +
                    "3 - Ver Saldo\n" +
                    "4 - Sair\n\n" +
                    "Escolha uma opção:";

            String opcaoStr = JOptionPane.showInputDialog(menu);

            if (opcaoStr == null) {
                JOptionPane.showMessageDialog(null, "Sistema encerrado!");
                return;
            }

            int opcao = Integer.parseInt(opcaoStr);

            switch(opcao) {
                case 1:
                    depositar.executar();
                    // Atualizar o saldo em todas as classes
                    saldoCompartilhado = depositar.valorAtual;
                    sacar.valorAtual = saldoCompartilhado;
                    verSaldo.valorAtual = saldoCompartilhado;
                    break;

                case 2:
                    sacar.executar();
                    // Atualizar o saldo em todas as classes
                    saldoCompartilhado = sacar.valorAtual;
                    depositar.valorAtual = saldoCompartilhado;
                    verSaldo.valorAtual = saldoCompartilhado;
                    break;

                case 3:
                    verSaldo.executar();
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null,
                            "Obrigado por usar o sistema bancário!");
                    return;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        }
    }
}