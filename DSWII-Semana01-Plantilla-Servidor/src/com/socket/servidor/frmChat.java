package com.socket.servidor;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.socket.entidad.Mensaje;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.ImageIcon;
public class frmChat extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel lbl9;
	public JLabel lblIP;
	public JTextArea txtS;
	private JScrollPane scrollPane;
	private JTextArea txtRespuesta;
	private JScrollPane scrollPane_1;
	private JButton btnEnviar;
	private JButton btnCierre;
	public JLabel lblEquipo;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmChat frame = new frmChat();
					frame.setVisible(true);
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public frmChat() {
		setResizable(false);
		setTitle("Conversar con Equipo");
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setDefaultCloseOperation(0);
		setBounds(100, 100, 797, 472);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lbl9 = new JLabel("Equipo:");
		lbl9.setFont(new Font("Tahoma", Font.BOLD, 11));
		lbl9.setBounds(10, 11, 57, 14);
		contentPane.add(lbl9);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 36, 763, 244);
		contentPane.add(scrollPane);
		
		txtS = new JTextArea();
		txtS.setFont(new Font("Monospaced", Font.BOLD, 13));
		txtS.setBackground(SystemColor.controlHighlight);
		txtS.setEditable(false);
		scrollPane.setViewportView(txtS);
		
		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 291, 663, 142);
		contentPane.add(scrollPane_1);
		
		txtRespuesta = new JTextArea();
		scrollPane_1.setViewportView(txtRespuesta);
		
		btnEnviar = new JButton("");
		btnEnviar.setToolTipText("Enviar mensaje");
		btnEnviar.setIcon(new ImageIcon(frmChat.class.getResource("/img/mensajeServidor.png")));
		btnEnviar.addActionListener(this);
		btnEnviar.setBounds(684, 291, 89, 63);
		contentPane.add(btnEnviar);
		
		btnCierre = new JButton("");
		btnCierre.setToolTipText("Cerrar Chat");
		btnCierre.setIcon(new ImageIcon(frmChat.class.getResource("/img/cerrarServidor.png")));
		btnCierre.addActionListener(this);
		btnCierre.setBounds(683, 361, 89, 72);
		contentPane.add(btnCierre);
		
		lblIP = new JLabel("192.168.1.1");
		lblIP.setBounds(683, 11, 90, 14);
		contentPane.add(lblIP);
		
		JLabel lblIp = new JLabel("IP:");
		lblIp.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblIp.setBounds(660, 11, 22, 14);
		contentPane.add(lblIp);
		
		lblEquipo = new JLabel("192.168.1.1");
		lblEquipo.setBounds(63, 11, 90, 14);
		contentPane.add(lblEquipo);

	}
	public void actionPerformed(final ActionEvent arg0) {
		if (arg0.getSource() == btnCierre) {
			actionPerformedBtnCierre(arg0);
		}
		if (arg0.getSource() == btnEnviar) {
			actionPerformedBtnEnviar(arg0);
		}
	}
	protected void actionPerformedBtnEnviar(final ActionEvent arg0) {
		try {
			Socket envia = new Socket(lblIP.getText(), 1025);
			Mensaje men = new Mensaje();
			men.setAccion("RESPUESTA");
			men.setRespuesta(txtRespuesta.getText());
			ObjectOutputStream salida = new ObjectOutputStream(envia.getOutputStream());
			salida.writeObject(men);
			salida.close();
			envia.close();
			
		} catch (Exception e) { e.printStackTrace(); }
	
	}
	protected void actionPerformedBtnCierre(final ActionEvent arg0) {
		dispose();
	}
}
