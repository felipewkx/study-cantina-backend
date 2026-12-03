
/*
 * Tela Principal - Cantina
 */
public class TelaPrincipal extends javax.swing.JFrame {

    private final Usuario usuarioLogado;

    private final TelaLogin telaLogin;

    /**
     * Construtor
     */
    public TelaPrincipal(Usuario usuario, TelaLogin telaLogin) {

        initComponents();

        this.usuarioLogado = usuario;
        this.telaLogin = telaLogin;

        configurarJanela();
        configurarInformacoesUsuario();
    }

    // Configurações da janela
    private void configurarJanela() {

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);
    }

    // Configura informações do usuário
    private void configurarInformacoesUsuario() {

        if (usuarioLogado != null) {

            rotuloBemVindo.setText(
                    "Bem-vindo, " + usuarioLogado.getNome()
            );

        } else {

            rotuloBemVindo.setText("Bem-vindo");
        }
    }

    // Abre cadastro de clientes
    private void abrirCadastroCliente() {

        TelaCadastroCliente tela
                = new TelaCadastroCliente();

        tela.setLocationRelativeTo(this);
        tela.setVisible(true);
    }

    // Retorna ao login quando a principal for fechada
    @Override
    public void dispose() {

        super.dispose();

        if (telaLogin != null && telaLogin.isDisplayable()) {

            java.awt.EventQueue.invokeLater(() -> {

                telaLogin.setVisible(true);
                telaLogin.toFront();
                telaLogin.requestFocus();

            });
        }
    }

    /**
     * Inicialização dos componentes
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        rotuloBemVindo = new javax.swing.JLabel();
        rotuloOrientacao = new javax.swing.JLabel();

        menuCadastro = new javax.swing.JMenuBar();

        jMenu1 = new javax.swing.JMenu();

        itemClientes = new javax.swing.JMenuItem();

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );

        rotuloBemVindo.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 24)
        );

        rotuloBemVindo.setText("| Bem-vindo |");

        rotuloOrientacao.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 18)
        );

        rotuloOrientacao.setText(
                "Escolha uma opção no botão 'Cadastros' do topo."
        );

        jMenu1.setText("Cadastros");

        itemClientes.setText("Clientes");

        itemClientes.addActionListener(
                evt -> abrirCadastroCliente()
        );

        jMenu1.add(itemClientes);

        menuCadastro.add(jMenu1);

        setJMenuBar(menuCadastro);

        javax.swing.GroupLayout layout
                = new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                )
                        .addGroup(
                                layout.createSequentialGroup()
                                        .addGap(138, 138, 138)
                                        .addGroup(
                                                layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.CENTER
                                                )
                                                        .addComponent(rotuloBemVindo)
                                                        .addComponent(rotuloOrientacao)
                                        )
                                        .addContainerGap(134, Short.MAX_VALUE)
                        )
        );

        layout.setVerticalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                )
                        .addGroup(
                                layout.createSequentialGroup()
                                        .addGap(94, 94, 94)
                                        .addComponent(rotuloBemVindo)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED
                                        )
                                        .addComponent(rotuloOrientacao)
                                        .addContainerGap(229, Short.MAX_VALUE)
                        )
        );

        pack();
    }

    // Componentes
    private javax.swing.JMenuItem itemClientes;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar menuCadastro;

    private javax.swing.JLabel rotuloBemVindo;
    private javax.swing.JLabel rotuloOrientacao;
}
