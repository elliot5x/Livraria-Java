package livraria;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LivrariaGUI {
    public static void main(String[] args) {
        // Criação da janela principal
        JFrame frame = new JFrame("Livraria Marques");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLayout(new BorderLayout());

        // Este é o painel que vai funcionar como nossa lista visual.
        // O BoxLayout na vertical (Y_AXIS) empilha os itens um embaixo do outro.
        JPanel painelLista = new JPanel();
        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));

        // Colocamos o painelLista dentro de um Scroll para ter a barra de rolagem
        JScrollPane scrollLista = new JScrollPane(painelLista);
        scrollLista.getVerticalScrollBar().setUnitIncrement(16); // Scroll mais rápido/suave

        // Painel inferior (Caixa de texto e botão Adicionar)
        JPanel painelAdicionar = new JPanel();
        painelAdicionar.setLayout(new BorderLayout(5, 5));
        painelAdicionar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField campoNome = new JTextField();
        JButton btnAdicionar = new JButton("Adicionar Livro");

        painelAdicionar.add(campoNome, BorderLayout.CENTER);
        painelAdicionar.add(btnAdicionar, BorderLayout.EAST);

        // --- LÓGICA DO BOTÃO ADICIONAR ---
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = campoNome.getText();

                if (!nome.isBlank()) {
                    // 1. Cria o contêiner (a linha) para este livro específico
                    JPanel linhaLivro = new JPanel();
                    linhaLivro.setLayout(new BorderLayout());
                    linhaLivro.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                    linhaLivro.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35)); // Limita a altura da linha

                    // 2. Cria os elementos visuais desta linha
                    JLabel labelNome = new JLabel("-> " + nome);
                    JButton btnX = new JButton("X");
                    btnX.setForeground(Color.RED);
                    btnX.setFocusPainted(false); // Tira aquela bordinha feia de clique do Java

                    // 3. --- LÓGICA DO BOTÃO EXCLUIR [X] ---
                    btnX.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            // Remove esta linha específica do painel principal
                            painelLista.remove(linhaLivro);

                            // Avisa o Java para recalcular e redesenhar a tela sem o item
                            painelLista.revalidate();
                            painelLista.repaint();
                        }
                    });

                    // 4. Monta a linha e adiciona ao painelLista
                    linhaLivro.add(labelNome, BorderLayout.CENTER);
                    linhaLivro.add(btnX, BorderLayout.EAST);
                    painelLista.add(linhaLivro);

                    // 5. Atualiza a tela e prepara para o próximo livro
                    painelLista.revalidate();
                    campoNome.setText("");
                    campoNome.requestFocus(); // Mantém o cursor piscando na caixa
                }
            }
        });

        // Montando a janela final
        frame.add(scrollLista, BorderLayout.CENTER);
        frame.add(painelAdicionar, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // Centraliza a janela na tela
        frame.setVisible(true);
    }
}