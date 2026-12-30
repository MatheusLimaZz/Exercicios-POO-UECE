package uece.trabalho3_biblioteca;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/*
 * Interface grafica Swing para o Sistema de Biblioteca (T3.pdf - Sistema 01).
 */
public class BibliotecaGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private final transient BibliotecaService service;
    private final JTextArea saida = new JTextArea(12, 50);

    public BibliotecaGUI(BibliotecaService service) {
        super("Sistema de Biblioteca - UECE (T3)");
        this.service = service;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 520);
        setLayout(new BorderLayout());

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Livros", criarPainelLivros());
        abas.addTab("Usuarios", criarPainelUsuarios());
        abas.addTab("Emprestimos", criarPainelEmprestimos());
        abas.addTab("Relatorios e Sugestoes", criarPainelRelatorios());

        saida.setEditable(false);
        add(abas, BorderLayout.NORTH);
        add(new JScrollPane(saida), BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    private JPanel criarPainelLivros() {
        JPanel p = new JPanel(new GridLayout(6, 2, 6, 6));
        JTextField id = new JTextField();
        JTextField titulo = new JTextField();
        JTextField autor = new JTextField();
        JTextField editora = new JTextField();
        JTextField assunto = new JTextField();
        JButton btnSalvar = new JButton("Salvar Livro");
        JButton btnListar = new JButton("Listar Livros");

        p.add(new JLabel("ID:")); p.add(id);
        p.add(new JLabel("Titulo:")); p.add(titulo);
        p.add(new JLabel("Autor:")); p.add(autor);
        p.add(new JLabel("Editora:")); p.add(editora);
        p.add(new JLabel("Assunto:")); p.add(assunto);
        p.add(btnSalvar); p.add(btnListar);

        btnSalvar.addActionListener(ev -> {
            try {
                service.salvarLivro(new Livro(id.getText().trim(), titulo.getText().trim(),
                    autor.getText().trim(), editora.getText().trim(), assunto.getText().trim()));
                saida.setText("Livro salvo com sucesso.\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnListar.addActionListener(ev -> {
            StringBuilder sb = new StringBuilder("=== LIVROS ===\n");
            for (Livro l : service.listarLivros()) sb.append(l).append("\n");
            saida.setText(sb.toString());
        });
        return p;
    }

    private JPanel criarPainelUsuarios() {
        JPanel p = new JPanel(new GridLayout(4, 2, 6, 6));
        JTextField mat = new JTextField();
        JTextField nome = new JTextField();
        JComboBox<UsuarioBiblioteca.Tipo> tipo = new JComboBox<>(UsuarioBiblioteca.Tipo.values());
        JButton btnSalvar = new JButton("Salvar Usuario");
        JButton btnListar = new JButton("Listar Usuarios");

        p.add(new JLabel("Matricula:")); p.add(mat);
        p.add(new JLabel("Nome:")); p.add(nome);
        p.add(new JLabel("Tipo:")); p.add(tipo);
        p.add(btnSalvar); p.add(btnListar);

        btnSalvar.addActionListener(ev -> {
            try {
                UsuarioBiblioteca.Tipo t = (UsuarioBiblioteca.Tipo) tipo.getSelectedItem();
                service.salvarUsuario(new UsuarioBiblioteca(mat.getText().trim(), nome.getText().trim(), t));
                saida.setText("Usuario salvo com sucesso.\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnListar.addActionListener(ev -> {
            StringBuilder sb = new StringBuilder("=== USUARIOS ===\n");
            for (UsuarioBiblioteca u : service.listarUsuarios()) sb.append(u).append("\n");
            saida.setText(sb.toString());
        });
        return p;
    }

    private JPanel criarPainelEmprestimos() {
        JPanel p = new JPanel(new GridLayout(4, 2, 6, 6));
        JTextField livroId = new JTextField();
        JTextField mat = new JTextField();
        JTextField empId = new JTextField();
        JButton btnEmp = new JButton("Emprestar (Hoje)");
        JButton btnDev = new JButton("Devolver por ID (Hoje)");

        p.add(new JLabel("ID do Livro:")); p.add(livroId);
        p.add(new JLabel("Matricula Usuario:")); p.add(mat);
        p.add(new JLabel("ID Emprestimo (devolucao):")); p.add(empId);
        p.add(btnEmp); p.add(btnDev);

        btnEmp.addActionListener(ev -> {
            try {
                Emprestimo e = service.emprestar(livroId.getText().trim(), mat.getText().trim(), LocalDate.now());
                saida.setText("Emprestimo criado: " + e.getId() + "\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDev.addActionListener(ev -> {
            try {
                double multa = service.devolver(empId.getText().trim(), LocalDate.now());
                saida.setText(String.format("Devolvido. Multa: R$ %.2f%n", multa));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        return p;
    }

    private JPanel criarPainelRelatorios() {
        JPanel p = new JPanel(new GridLayout(3, 2, 6, 6));
        JTextField mat = new JTextField();
        JTextField livroId = new JTextField();
        JButton btnRelUser = new JButton("Relatorio Usuario");
        JButton btnRelLivro = new JButton("Relatorio/Sugestoes Livro");

        p.add(new JLabel("Matricula Usuario:")); p.add(mat);
        p.add(new JLabel("ID do Livro:")); p.add(livroId);
        p.add(btnRelUser); p.add(btnRelLivro);

        btnRelUser.addActionListener(ev -> saida.setText(service.relatorioUsuario(mat.getText().trim())));
        btnRelLivro.addActionListener(ev -> {
            StringBuilder sb = new StringBuilder(service.relatorioLivro(livroId.getText().trim()));
            sb.append("Sugestoes do mesmo assunto:\n");
            for (Livro s : service.sugerirLivros(livroId.getText().trim())) sb.append(" * ").append(s).append("\n");
            saida.setText(sb.toString());
        });
        return p;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                BibliotecaService svc = new BibliotecaService(Paths.get("biblioteca_data"));
                new BibliotecaGUI(svc).setVisible(true);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
    }
}
