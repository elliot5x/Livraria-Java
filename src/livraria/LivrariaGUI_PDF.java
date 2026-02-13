package livraria;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class LivrariaGUI_PDF {
    public static void main(String[] args) {
        // --- A MÁGICA ACONTECE AQUI ---
        // Força o Java a usar o visual nativo do seu Sistema Operacional (Ex: Windows 11)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Erro ao carregar o tema nativo.");
        }
        // ------------------------------

        // Configurando uma fonte padrão mais moderna para o projeto todo
        Font fonteModerna = new Font("Segoe UI", Font.PLAIN, 14);

        JFrame frame = new JFrame("Livraria Digital d3dsec");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 450);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.WHITE); // Fundo branco mais clean

        // Painel principal da lista
        JPanel painelLista = new JPanel();
        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));
        painelLista.setBackground(Color.WHITE);

        JScrollPane scrollLista = new JScrollPane(painelLista);
        scrollLista.getVerticalScrollBar().setUnitIncrement(16);
        scrollLista.setBorder(BorderFactory.createEmptyBorder()); // Tira a borda feia do scroll

        // Painel inferior
        JPanel painelAdicionar = new JPanel();
        painelAdicionar.setLayout(new FlowLayout(FlowLayout.CENTER));
        painelAdicionar.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        painelAdicionar.setBackground(new Color(240, 244, 248)); // Um tom de azul super clarinho

        JButton btnAdicionarPDF = new JButton("Adicionar Livro (PDF)");
        btnAdicionarPDF.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdicionarPDF.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cursor de mãozinha
        btnAdicionarPDF.setFocusPainted(false);
        painelAdicionar.add(btnAdicionarPDF);

        // --- LÓGICA DO BOTÃO BUSCAR PDF ---
        btnAdicionarPDF.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser buscador = new JFileChooser();
                buscador.setDialogTitle("Selecione o livro em PDF");
                FileNameExtensionFilter filtro = new FileNameExtensionFilter("Arquivos PDF (*.pdf)", "pdf");
                buscador.setFileFilter(filtro);
                buscador.setAcceptAllFileFilterUsed(false);

                int retorno = buscador.showOpenDialog(frame);

                if (retorno == JFileChooser.APPROVE_OPTION) {
                    File arquivoPDF = buscador.getSelectedFile();
                    criarLinhaLivro(arquivoPDF, painelLista, fonteModerna);
                }
            }
        });

        frame.add(scrollLista, BorderLayout.CENTER);
        frame.add(painelAdicionar, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Adicionei a fonteModerna como parâmetro para padronizar
    private static void criarLinhaLivro(File arquivoPDF, JPanel painelLista, Font fonte) {
        JPanel linhaLivro = new JPanel();
        linhaLivro.setLayout(new BorderLayout());
        linhaLivro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)), // Linha divisória sutil
                BorderFactory.createEmptyBorder(10, 15, 10, 15) // Espaçamento interno (Padding)
        ));
        linhaLivro.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        linhaLivro.setBackground(Color.WHITE);

        JLabel labelNome = new JLabel("📄 " + arquivoPDF.getName());
        labelNome.setFont(fonte);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        painelBotoes.setBackground(Color.WHITE);

        JButton btnAbrir = new JButton("Abrir");
        btnAbrir.setFont(fonte);
        btnAbrir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAbrir.setFocusPainted(false);

        JButton btnX = new JButton("X");
        btnX.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnX.setForeground(new Color(220, 53, 69)); // Vermelho moderno (Bootstrap)
        btnX.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnX.setFocusPainted(false);
        btnX.setContentAreaFilled(false); // Deixa o fundo do botão X invisível
        btnX.setBorderPainted(false); // Tira a borda do botão X

        // --- LÓGICA DO BOTÃO ABRIR ---
        btnAbrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().open(arquivoPDF);
                    } else {
                        JOptionPane.showMessageDialog(null, "Seu sistema não suporta abertura automática.");
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao tentar abrir o PDF: " + ex.getMessage());
                }
            }
        });

        // --- LÓGICA DO BOTÃO EXCLUIR [X] ---
        btnX.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                painelLista.remove(linhaLivro);
                painelLista.revalidate();
                painelLista.repaint();
            }
        });

        painelBotoes.add(btnAbrir);
        painelBotoes.add(btnX);

        linhaLivro.add(labelNome, BorderLayout.CENTER);
        linhaLivro.add(painelBotoes, BorderLayout.EAST);

        painelLista.add(linhaLivro);
        painelLista.revalidate();
        painelLista.repaint();
    }
}