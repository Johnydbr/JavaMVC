package view;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class FormSplash extends JFrame{

	JLabel lbNome;
    public JLabel lbPorcentagem;

	Color fundoSplash = Color.decode("#0000");
	public JProgressBar pbProgresso;
	
	public FormSplash() {
			//background
			this.getContentPane().setBackground(fundoSplash);
			this.setTitle("");
	
			this.setSize(500,300);
			this.setLocationRelativeTo(null);
			this.setDefaultCloseOperation(EXIT_ON_CLOSE);		
			this.setLayout(null);
			
			Container c = getContentPane();
			
			lbNome = new JLabel();
			lbNome.setFont(new Font("Arial", Font.BOLD, 14));
			lbNome.setForeground(Color.WHITE);
			lbNome.setText("CARREGANDO...");
			lbNome.setBounds(50,90,200,30);
			c.add(lbNome);
			
			lbPorcentagem = new JLabel();
			lbPorcentagem.setFont(new Font("Arial", Font.BOLD, 14));
			lbPorcentagem.setForeground(Color.WHITE);
			lbPorcentagem.setText("");
			lbPorcentagem.setBounds(160,90,100,30);
			c.add(lbPorcentagem);
			
			pbProgresso = new JProgressBar();
			pbProgresso.setBackground(Color.LIGHT_GRAY);
			pbProgresso.setForeground(Color.WHITE);
			pbProgresso.setBounds(20,220,450,30);
			c.add(pbProgresso);
							
			this.setVisible(true);
	}
}