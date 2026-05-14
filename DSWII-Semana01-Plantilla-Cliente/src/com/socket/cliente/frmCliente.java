package com.socket.cliente;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.socket.entidad.Mensaje;

import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.ImageIcon;

public class frmCliente extends JFrame implements ActionListener, Runnable{
	
	private JPanel contentPane;
	private JTextArea txtS;
	private JButton btnEnviar;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane_1;
	private JTextArea txtPregunta;
	private JButton btnCierre;

	frmPantalla frmPantalla;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmCliente frame = new frmCliente();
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
	 * @throws IOException 
	 * @throws UnknownHostException 
	 */
	public frmCliente() throws UnknownHostException, IOException {
		setTitle("Chat Equipo");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		//setDefaultCloseOperation(0);
		setBounds(100, 100, 558, 477);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 522, 255);
		contentPane.add(scrollPane);
		
		txtS = new JTextArea();
		txtS.setEditable(false);
		scrollPane.setViewportView(txtS);
		
		btnEnviar = new JButton("");
		btnEnviar.setIcon(new ImageIcon(frmCliente.class.getResource("/img/mensajeCliente.png")));
		btnEnviar.addActionListener(this);
		btnEnviar.setBounds(443, 277, 89, 73);
		contentPane.add(btnEnviar);
		
		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 275, 409, 156);
		contentPane.add(scrollPane_1);
		
		txtPregunta = new JTextArea();
		scrollPane_1.setViewportView(txtPregunta);
		
		btnCierre = new JButton("");
		btnCierre.setIcon(new ImageIcon(frmCliente.class.getResource("/img/cerrarCliente.png")));
		btnCierre.addActionListener(this);
		btnCierre.setBounds(443, 358, 89, 73);
		contentPane.add(btnCierre);
		
		
		//Hilo
		Thread h = new Thread(this);
		h.start();
		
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
			
			// Crear objeto de la clase Socket, indicar servidor y puerto
			Socket envia = new Socket("localhost",1024);
			
			// Crear objeto de la clase 
			InetAddress  IP;
			IP = InetAddress.getLocalHost();
			
			// Crear objeto de la clase mensaje 
			Mensaje m = new Mensaje();
			
			// Setear 5 atributos 
			m.setAccion("PREGUNTA");
			m.setIpOrigen(IP.getHostAddress());
			m.setNombre(IP.getHostName());
			m.setHora(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss").format(LocalDateTime.now()));
			m.setPregunta(txtPregunta.getText());
			
			// Crear objeto de la clase 
			ObjectOutputStream  stream = new ObjectOutputStream(envia.getOutputStream());
			
			// Serializar objeto "m"dentro del objeto "stream"
			stream.writeObject(m);
			
			// Cerrar stream 
			stream.close();
			
			// Cerrar envia
			envia.close();
			
		} catch (Exception e) { e.printStackTrace(); }
	}
	
	protected void actionPerformedBtnCierre(ActionEvent arg0){
			dispose();
	}
	
	void tipoAccion(String accion){

	}

	@Override
	public void run() {
		try {
			ServerSocket server = new ServerSocket(1025);
			Socket socket;
			
			while (true) {
				socket = server.accept();
				ObjectInputStream stream = new ObjectInputStream(socket.getInputStream());
				Mensaje m = (Mensaje)stream.readObject();
				if(m.getAccion().equals("RESPUESTA")) {
					txtS.append("[SERVIDOR : ] " + m.getRespuesta() + "\n");
				}
			}
			
		} catch (Exception e) { e.printStackTrace(); }
	}
		
}
