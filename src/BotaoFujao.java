
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Random;
import javax.swing.*;


public class BotaoFujao extends JFrame {  

    // Criação de componentes
    private JButton botao;
    private JPanel painel;
    private Random random = new Random();

    //Constructor = Ação de construir a classe
    public BotaoFujao(){
        //Titulo
        setTitle("Botão Fujão");
        //tamanho da tela
        setSize(600,400);
        //Para o programa quando a janela for fechada
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //local de aparição
        setLocationRelativeTo(null);

        //criação do painel
        painel = new JPanel(null);
        //adiciona painel na tela
        add(painel);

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
        //Torna a Tela visível
        setVisible(true);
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
        if(distancia < 100) {
            //Gerar nova posição X aleatória no painel
            int novoX = random.nextInt(
                Math.max(1, painel.getWidth() - botaoLargura)
            );

            //Gerar nova posição Y aleatória no painel
            int novoY = random.nextInt(
                Math.max(1, painel.getWidth() - botaoAltura)
            );

        //Define nova posição do botão
        botao.setLocation(novoX, novoY);
        }
    }


    public static void main(String[] args) throws Exception {
        //Interface gráfica para rodar a thread
        SwingUtilities.invokeLater(BotaoFujao::new);
    }
}
