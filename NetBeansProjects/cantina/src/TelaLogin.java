
/*
 * Tela de Login - Cantina
 */
public class TelaLogin extends javax.swing.JFrame {

    private final Autenticador autenticador = new Autenticador();

    private int tentativaLogin = 0;

    public TelaLogin() {

        initComponents();

        configurarJanela();
        configurarEventos();
    }

    // Configurações da janela
    private void configurarJanela() {

        setDefaultCloseOperation(
                javax.swing.WindowConstants.EXIT_ON_CLOSE
        );

        java.awt.Container conteudoOriginal = getContentPane();

        java.awt.Dimension tamanhoReal =
                conteudoOriginal.getPreferredSize();

        conteudoOriginal.setMinimumSize(tamanhoReal);
        conteudoOriginal.setMaximumSize(tamanhoReal);

        javax.swing.JPanel painelCentralizador =
                new javax.swing.JPanel(new java.awt.GridBagLayout());

        painelCentralizador.setBackground(Tema.FUNDO_TELA);

        painelCentralizador.add(
                conteudoOriginal,
                new java.awt.GridBagConstraints()
        );

        setContentPane(painelCentralizador);

        java.awt.Dimension tamanhoJanela =
                new java.awt.Dimension(800, 600);

        setMinimumSize(tamanhoJanela);
        setSize(tamanhoJanela);

        setLocationRelativeTo(null);

        getRootPane().setDefaultButton(botaoEntrar);
    }

    // Configura os eventos
    private void configurarEventos() {

        campoUsuario.addActionListener(e -> validarLogin());

        campoSenha.addActionListener(e -> validarLogin());
    }

    // Autenticação
    private void validarLogin() {

        String usuarioDigitado = campoUsuario.getText().trim();

        String senhaDigitada =
                new String(campoSenha.getPassword()).trim();

        if (usuarioDigitado.isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Informe o usuário.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );

            campoUsuario.requestFocus();
            return;
        }

        if (senhaDigitada.isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Informe a senha.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );

            campoSenha.requestFocus();
            return;
        }

        Usuario tentativa = new Usuario(
                usuarioDigitado,
                senhaDigitada
        );

        Usuario logado = autenticador.autenticar(tentativa);

        if (logado != null) {

            // Abre a tela principal
            TelaPrincipal telaPrincipal =
                    new TelaPrincipal(logado, this);

            telaPrincipal.setVisible(true);

            // Mantém o login vivo, mas oculto
            setVisible(false);

        } else {

            tentativaLogin++;

            if (tentativaLogin >= 3) {

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Número máximo de tentativas atingido.\n"
                        + "Acesse novamente pela tela inicial.",
                        "Limite atingido",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );

                tentativaLogin = 0;

                campoUsuario.setText("");
                campoSenha.setText("");

                botaoEntrar.setEnabled(false);

                javax.swing.Timer temporizador =
                        new javax.swing.Timer(3000, e -> {

                    botaoEntrar.setEnabled(true);
                    campoUsuario.requestFocus();

                });

                temporizador.setRepeats(false);
                temporizador.start();

            } else {

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Usuário ou senha inválidos.\n"
                        + "Tentativa " + tentativaLogin + " de 3.",
                        "Erro de autenticação",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );

                campoSenha.setText("");
                campoSenha.requestFocus();
            }
        }
    }

    // Mostrar ou esconder senha
    private void alternarVisibilidadeSenha() {

        campoSenha.setEchoChar(
                caixaMostrarSenha.isSelected()
                ? (char) 0
                : '•'
        );
    }

    // Voltar para tela inicial
    private void abrirTelaInicial() {

        TelaInicial telaInicial = new TelaInicial();

        telaInicial.setVisible(true);

        dispose();
    }

    // Inicialização dos componentes
    @SuppressWarnings("unchecked")
    private void initComponents() {

        rotuloUsuario = new javax.swing.JLabel();
        campoUsuario = new javax.swing.JTextField();

        rotuloSenha = new javax.swing.JLabel();
        campoSenha = new javax.swing.JPasswordField();

        rotuloAcessarConta = new javax.swing.JLabel();

        botaoEntrar = new javax.swing.JButton();
        botaoVoltar = new javax.swing.JButton();

        caixaMostrarSenha = new javax.swing.JCheckBox();

        setDefaultCloseOperation(
                javax.swing.WindowConstants.EXIT_ON_CLOSE
        );

        rotuloUsuario.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 18)
        );

        rotuloUsuario.setText("Usuário:");

        rotuloSenha.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 18)
        );

        rotuloSenha.setText("Senha:");

        rotuloAcessarConta.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 24)
        );

        rotuloAcessarConta.setText("ACESSAR CONTA");

        botaoEntrar.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 12)
        );

        botaoEntrar.setText("Entrar");

        botaoEntrar.addActionListener(
                evt -> validarLogin()
        );

        botaoVoltar.setFont(
                new java.awt.Font("Yu Gothic UI", 0, 12)
        );

        botaoVoltar.setText("Voltar");

        botaoVoltar.addActionListener(
                evt -> abrirTelaInicial()
        );

        caixaMostrarSenha.setText("Mostrar senha");

        caixaMostrarSenha.addActionListener(
                evt -> alternarVisibilidadeSenha()
        );

        javax.swing.GroupLayout layout =
                new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                )
                .addGroup(
                        layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addGroup(
                                layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.TRAILING
                                )
                                .addComponent(rotuloUsuario)
                                .addComponent(rotuloSenha)
                        )
                        .addGap(18, 18, 18)
                        .addGroup(
                                layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING
                                )
                                .addComponent(rotuloAcessarConta)
                                .addGroup(
                                        layout.createSequentialGroup()
                                        .addGroup(
                                                layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING,
                                                        false
                                                )
                                                .addComponent(campoUsuario)
                                                .addComponent(
                                                        campoSenha,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        200,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE
                                                )
                                        )
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED
                                        )
                                        .addComponent(caixaMostrarSenha)
                                )
                        )
                        .addContainerGap(44, Short.MAX_VALUE)
                )
                .addGroup(
                        javax.swing.GroupLayout.Alignment.TRAILING,
                        layout.createSequentialGroup()
                        .addContainerGap(
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE
                        )
                        .addGroup(
                                layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.CENTER
                                )
                                .addComponent(botaoEntrar)
                                .addComponent(botaoVoltar)
                        )
                        .addGap(216, 216, 216)
                )
        );

        layout.setVerticalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                )
                .addGroup(
                        layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(rotuloAcessarConta)
                        .addGap(26, 26, 26)
                        .addGroup(
                                layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.BASELINE
                                )
                                .addComponent(rotuloUsuario)
                                .addComponent(
                                        campoUsuario,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.PREFERRED_SIZE
                                )
                        )
                        .addGap(18, 18, 18)
                        .addGroup(
                                layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.BASELINE
                                )
                                .addComponent(rotuloSenha)
                                .addComponent(
                                        campoSenha,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.PREFERRED_SIZE
                                )
                                .addComponent(caixaMostrarSenha)
                        )
                        .addGap(32, 32, 32)
                        .addComponent(botaoEntrar)
                        .addGap(10, 10, 10)
                        .addComponent(botaoVoltar)
                        .addContainerGap(66, Short.MAX_VALUE)
                )
        );

        pack();
    }

    // Inicialização do programa
    public static void main(String args[]) {

        try {

            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {

                    javax.swing.UIManager.setLookAndFeel(
                            info.getClassName()
                    );

                    break;
                }
            }

        } catch (Exception ex) {

            java.util.logging.Logger.getLogger(TelaLogin.class.getName())
                    .log(
                            java.util.logging.Level.SEVERE,
                            null,
                            ex
                    );
        }

        java.awt.EventQueue.invokeLater(() -> {

            new TelaLogin().setVisible(true);

        });
    }

    // Componentes
    private javax.swing.JButton botaoEntrar;
    private javax.swing.JButton botaoVoltar;

    private javax.swing.JCheckBox caixaMostrarSenha;

    private javax.swing.JPasswordField campoSenha;
    private javax.swing.JTextField campoUsuario;

    private javax.swing.JLabel rotuloAcessarConta;
    private javax.swing.JLabel rotuloSenha;
    private javax.swing.JLabel rotuloUsuario;
}
