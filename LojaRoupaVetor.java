package br.com.logica;

import javax.swing.JOptionPane;

public class LojaRoupaVetor {

    public static void main(String[] args) {

        /*
         * ==============================
         * ETAPA 1 - PRODUTOS DA LOJA
         * ==============================
         */
        String[] roupas = {"CAMISETA", "CALÇA", "JAQUETA"};
        double[] precos = {50.00, 120.00, 200.00};

        /*
         * ==============================
         * ETAPA 2 - VETORES DA COMPRA
         * ==============================
         */
        String[] roupasCompradas = new String[50];
        int[] quantidades = new int[50];
        double[] subtotais = new double[50];

        int cont = 0;
        String continuar = "S";

        /*
         * ==============================
         * ETAPA 3 - MOSTRAR MENU
         * ==============================
         */
        JOptionPane.showMessageDialog(
                null,
                "LOJA DE ROUPAS - VESTE BEM\n"
               +"--------------------------------------------\n\n"
               + "1 - CAMISETA = R$ 50,00\n"
               + "2 - CALÇA =    R$ 120,00\n"
               + "3 - JAQUETA =  R$ 200,00\n"
               +"--------------------------------------------" );

        /*
         * ==============================
         * ETAPA 4 - LOOP DE COMPRAS
         * ==============================
         */
        for (; continuar.equalsIgnoreCase("S"); ) {

            int opcao;

            /*
             * ETAPA 4.1 - ESCOLHA DO PRODUTO
             */
            do {
                opcao = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                "ESCOLHA UMA ROUPA:\n"
                                + "1 - CAMISETA\n"
                                + "2 - CALÇA\n"
                                + "3 - JAQUETA"));

                if (opcao < 1 || opcao > 3) {
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                }

            } while (opcao < 1 || opcao > 3);

            int quantidade;

            /*
             * ETAPA 4.2 - INFORMAR QUANTIDADE
             */
            quantidade = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Quantidade:"));

            /*
             * ETAPA 4.3 - CONVERTER OPÇÃO PARA ÍNDICE
             */
            int i = opcao - 1;

            /*
             * ETAPA 4.4 - ARMAZENAR COMPRA
             */
            roupasCompradas[cont] = roupas[i];
            quantidades[cont] = quantidade;
            subtotais[cont] = precos[i] * quantidade;

            cont++;

            /*
             * ETAPA 4.5 - CONTINUA COMPRA?
             */
            continuar = JOptionPane.showInputDialog(
                    "Deseja comprar mais itens?\n(S) Sim / (N) Não");
        }

        /*
         * ==============================
         * ETAPA 5 - GERAR RECIBO
         * ==============================
         */
        String recibo = "";
        double total = 0;

        for (int i = 0; i < cont; i++) {

            recibo += roupasCompradas[i]
                    + " | Quantidade: " + quantidades[i]
                    + " | Subtotal: R$ "
                    + String.format("%.2f", subtotais[i])
                    + "\n";

            total += subtotais[i];
        }
        /*
         * ==============================
         * ETAPA 6 - EXIBIR RESULTADO FINAL
         * ==============================
         */
        JOptionPane.showMessageDialog(
                null,
                "                   RECIBO FINAL\n\n"
                + "===============================================\n\n"
                + recibo
                + "\nTOTAL: R$ " + String.format("%.2f", total)
                + "\n==============================================="
        );
        
    }
        
}