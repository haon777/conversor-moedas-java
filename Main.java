import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        
        // Definição das taxas de câmbio (Valores fictícios para o exemplo)
        double taxaDolar = 5.00;
        double taxaEuro = 5.40;

        try {
            // 1. Janela de entrada de dados
            String input = JOptionPane.showInputDialog(null, 
                "Digite o valor em Reais (R$):", 
                "Conversor de Moedas do Noah", 
                JOptionPane.QUESTION_MESSAGE);

            // Se o usuário clicar em cancelar ou fechar a janela
            if (input == null) {
                System.exit(0);
            }

            double valorReal = Double.parseDouble(input.replace(",", "."));

            // 2. Janela de escolha de moeda
            Object[] opcoes = { "Dólar (USD)", "Euro (EUR)" };
            int escolha = JOptionPane.showOptionDialog(null, 
                "Para qual moeda deseja converter?", 
                "Escolha a Moeda",
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.INFORMATION_MESSAGE, 
                null, opcoes, opcoes[0]);

            double resultado = 0;
            String moedaNome = "";

            if (escolha == 0) { // Dólar
                resultado = valorReal / taxaDolar;
                moedaNome = "Dólares";
            } else if (escolha == 1) { // Euro
                resultado = valorReal / taxaEuro;
                moedaNome = "Euros";
            }

            // 3. Janela de resultado final formatado
            String mensagemFinal = String.format("Valor original: R$ %.2f\nConvertido: %.2f %s", 
                                                valorReal, resultado, moedaNome);
            
            JOptionPane.showMessageDialog(null, mensagemFinal, "Resultado da Conversão", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            // Se o usuário digitar letras em vez de números
            JOptionPane.showMessageDialog(null, "Erro: Digite apenas números válidos!", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }

        System.out.println("Programa finalizado com sucesso.");
    }
}