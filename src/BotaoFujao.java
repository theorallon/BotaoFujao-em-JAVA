import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Random;
import javax.swing.*;


public class BotaoFujao extends JFrame {  

    // Criação de componentes
    private JButton botao;
    private JPanel painel;
    private JLabel labelModo;
    private Random random = new Random();
    private String modo = "Fácil";
    private int distanciaLimite;
    

    //Construtor = Ação de construir a classe
    public BotaoFujao(){
        //Titulo
        setTitle("Botão Fujão");
        //tamanho da tela
        setSize(600,400);
        //Para o programa quando a janela for fechada
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //local de aparição
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        //criação do painel
        painel = new JPanel(null);
        labelModo = new JLabel("Modo: Fácil - Precissone ESPAÇO para trocar o modo", SwingConstants.CENTER);
        add(labelModo,BorderLayout.NORTH);
        painel.setBackground(Color.ORANGE);
        //adiciona painel na tela
        add(painel,BorderLayout.CENTER);

        //Cria o botão
        botao = new JButton("Clique aqui!");
        //Define tamanho do botão
        botao.setBounds(220, 150, 120, 40);

        //Adicionar o botão no painel
        painel.add(botao);
        //Movimento do mouse
        painel.addMouseMotionListener(new MouseMotionAdapter() {

            //Metodo chamado sempre que o mouse se move
            @Override

            public void mouseMoved(MouseEvent e){
                fugirDoMouse(e);
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override

            public void KeyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK+SAPCE){
                    atualizarModo();
                }
            }
        });
        setFocusable(true);
        //Torna a Tela visível
        setVisible(true);
    }

    private void atualizarModo(){
          if (modo.equals("Fácil")) {
             distanciaLimite = 100;
             modo = "Difícil";
            } else {
              distanciaLimite = 50;
              modo = "Fácil";
            }
            labelModo.setText("Modo: "+ modo + " - Pressione ESPAÇO para trocar");
    }


    private void fugirDoMouse(MouseEvent e){
        //Pega a posição do Mouse
        int mouseX = e.getX();
        int mouseY = e.getY();

        //Pega a posição do botão
        int botaoX = botao.getX();
        int botaoY = botao.getY();

        //Pega o tamanho
        int botaoLargura = botao.getWidth();
        int botaoAltura = botao.getHeight();

        //Calcular o centro do botão
        int centroBotaoX = botaoX + botaoLargura /2;
        int centroBotaoY = botaoY + botaoAltura /2;

        //Calculo Distancia (teorema de Pitagoras)
        double distancia = Math.sqrt(
            Math.pow(mouseX - centroBotaoX, 2) + Math.pow(mouseY - centroBotaoY, 2)
        );

        //Se o mouse estiver perto (menos de 100px)
        if(distancia < distanciaLimite) {
            int painelLargura = painel.getWidth();
            int painelAltura = painel.getHeight();
            int novoX,novoY;

            if(modo.equals("Fácil")){
                novoX= random.nextInt(Math.max(1,painelLargura-botaoLargura));
                novoY= random.nextInt(Math.max(1,painelAltura-botaoAltura));
            } else {
                int salto = 120;
                if (mouseX < centroBotaoX){
                    novoX = botaoX + salto;
                } else {
                    novoX = botaoX - salto;
                }
            }
            //Gerar nova posição X aleatória no painel

        //Define nova posição do botão
        botao.setLocation(novoX, novoY);
        }
    }


    public static void main(String[] args) throws Exception {
        //Interface gráfica para rodar a thread
        SwingUtilities.invokeLater(BotaoFujao::new);
    }
}
