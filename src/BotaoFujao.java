
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Random;
import javax.swing.*;


public class BotaoFujao extends JFrame {  
    //
    private JButton botao;
    private JPanel painel;
    private Random random = new Random();

    public BotaoFujao(){
        setTitle("Botão Fujão");
        setSize(600,400);
        //Para o programa quando a janela for fechada
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        painel = new JPanel(null);
        add(painel);

        //propriedades do botão
        botao = new JButton("Clique aqui!");
        botao.setBounds(220, 150, 120, 40);

        //Cria o botão no painel
        painel.add(botao);
        painel.addMouseMotionListener(new MouseMotionAdapter() {

            @Override

            public void mouseMoved(MouseEvent e){
                fugirDoMouse(e);
            }
        });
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

        //
        int centroBotaoX = botaoX + botaoLargura /2;
        int centroBotaoY = botaoY + botaoAltura /2;

        //Calculo Distancia
        double distancia = Math.sqrt(
            Math.pow(mouseX - centroBotaoX, 2) + Math.pow(mouseY - centroBotaoY, 2)
        );

        if(distancia < 100) {
            //Gerar nova posição X aleatória no painel
            int novoX = random.nextInt(
                Math.max(1, painel.getWidth() - botaoLargura)
            );

            //Gerar nova posição Y aleatória
            int novoY = random.nextInt(
                Math.max(1, painel.getWidth() - botaoAltura)
            );

        botao.setLocation(novoX, novoY);
        }
    }


    public static void main(String[] args) throws Exception {
        //Interface gráfica para rodar a thread
        SwingUtilities.invokeLater(BotaoFujao::new);
    }
}
