package calculator;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class calc extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JButton btn7;
	private JButton btn4;
	private JButton btn1;
	private JButton btnDot;
	private JButton btnClear;
	private JButton btn8;
	private JButton btn5;
	private JButton btn2;
	private JButton btn0;
	private JButton btnPercent;
	private JButton btn9;
	private JButton btn6;
	private JButton btn3;
	private JButton btn00;
	private JButton btnDiv;
	private JButton btnMult;
	private JButton btnSub;
	private JButton btnPlus;
	private JButton btnEqual;
	
	double first, second, result;
	String operation, answer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					calc frame = new calc();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public calc() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 374, 615);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		textField = new JTextField();
		textField.setBackground(new Color(30, 30, 30));
		textField.setForeground(Color.WHITE);
		textField.setBorder(null);
		textField.setHorizontalAlignment(SwingConstants.RIGHT);
		textField.setFont(new Font("Franklin Gothic Book", Font.BOLD, 50));
		textField.setBounds(10, 11, 338, 106);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnBackSpace = new JButton("\uF0E7");
		btnBackSpace.setBackground(new Color(0, 205, 209)); 
		btnBackSpace.setForeground(Color.BLACK);
		btnBackSpace.setFont(new Font("Arial", Font.BOLD, 20));
		btnBackSpace.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btnBackSpace.setOpaque(true);
		btnBackSpace.setBorderPainted(true);
		btnBackSpace.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String BackSpace = null;
				if (textField.getText().length()>0) {
					StringBuilder str = new StringBuilder(textField.getText());
					str.deleteCharAt(textField.getText().length()-1);
					BackSpace = str.toString();
					textField.setText(BackSpace);
				}
			}
		});
		btnBackSpace.setFont(new Font("Windings", Font.BOLD, 30));
		btnBackSpace.setBounds(10, 135, 77, 75);
		contentPane.add(btnBackSpace);
		
		btn7 = new JButton("7");
		btn7.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn7.setForeground(Color.WHITE);          // White Text
		btn7.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn7.setOpaque(true); 
		btn7.setBorderPainted(true);
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn7.getText();
				textField.setText(number);
			}
		});
		btn7.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn7.setBounds(10, 221, 77, 75);
		contentPane.add(btn7);
		
		btn4 = new JButton("4");
		btn4.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn4.setForeground(Color.WHITE);          // White Text
		btn4.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn4.setOpaque(true); 
		btn4.setBorderPainted(true);
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn4.getText();
				textField.setText(number);
			}
		});
		btn4.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn4.setBounds(10, 307, 77, 75);
		contentPane.add(btn4);
		
		btn1 = new JButton("1");
		btn1.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn1.setForeground(Color.WHITE);          // White Text
		btn1.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn1.setOpaque(true); 
		btn1.setBorderPainted(true);
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn1.getText();
				textField.setText(number);
				
			}
		});
		btn1.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn1.setBounds(10, 393, 77, 75);
		contentPane.add(btn1);
		
		btnDot = new JButton(".");
		btnDot.setBackground(new Color(74, 74, 74)); // Darker Gray
		btnDot.setForeground(Color.WHITE);          // White Text
		btnDot.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btnDot.setOpaque(true); 
		btnDot.setBorderPainted(true);
		btnDot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btnDot.getText();
				textField.setText(number);
			}
		});
		btnDot.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnDot.setBounds(10, 482, 77, 75);
		contentPane.add(btnDot);
		
		btnClear = new JButton("AC");
		btnClear.setBackground(new Color(0, 205, 209)); 
		btnClear.setForeground(Color.BLACK);
		btnClear.setFont(new Font("Arial", Font.BOLD, 20));
		btnClear.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btnClear.setOpaque(true);
		btnClear.setBorderPainted(true);
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText(null);
			}
		});
		btnClear.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnClear.setBounds(97, 135, 77, 75);
		contentPane.add(btnClear);
		
		btn8 = new JButton("8");
		btn8.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn8.setForeground(Color.WHITE);          // White Text
		btn8.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn8.setOpaque(true); 
		btn8.setBorderPainted(true);
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn8.getText();
				textField.setText(number);
			}
		});
		btn8.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn8.setBounds(97, 221, 77, 75);
		contentPane.add(btn8);
		
		btn5 = new JButton("5");
		btn5.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn5.setForeground(Color.WHITE);          // White Text
		btn5.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn5.setOpaque(true); 
		btn5.setBorderPainted(true);
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn5.getText();
				textField.setText(number);
			}
		});
		btn5.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn5.setBounds(97, 307, 77, 75);
		contentPane.add(btn5);
		
		btn2 = new JButton("2");
		btn2.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn2.setForeground(Color.WHITE);          // White Text
		btn2.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn2.setOpaque(true); 
		btn2.setBorderPainted(true);
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn2.getText();
				textField.setText(number);
			}
		});
		btn2.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn2.setBounds(97, 393, 77, 75);
		contentPane.add(btn2);
		
		btn0 = new JButton("0");
		btn0.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn0.setForeground(Color.WHITE);          // White Text
		btn0.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn0.setOpaque(true); 
		btn0.setBorderPainted(true);
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn0.getText();
				textField.setText(number);
			}
		});
		btn0.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn0.setBounds(97, 482, 77, 75);
		contentPane.add(btn0);
		
		btnPercent = new JButton("%");
		btnPercent.setBackground(new Color(0, 205, 209)); 
		btnPercent.setForeground(Color.BLACK);
		btnPercent.setFont(new Font("Arial", Font.BOLD, 20));
		btnPercent.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btnPercent.setOpaque(true);
		btnPercent.setBorderPainted(true);
		btnPercent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				first=Double.parseDouble(textField.getText());
				textField.setText("");
				operation = "%";
			}
		});
		btnPercent.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnPercent.setBounds(184, 135, 77, 75);
		contentPane.add(btnPercent);
		
		btn9 = new JButton("9");
		btn9.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn9.setForeground(Color.WHITE);          // White Text
		btn9.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn9.setOpaque(true); 
		btn9.setBorderPainted(true);
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn9.getText();
				textField.setText(number);
			}
		});
		btn9.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn9.setBounds(184, 221, 77, 75);
		contentPane.add(btn9);
		
		btn6 = new JButton("6");
		btn6.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn6.setForeground(Color.WHITE);          // White Text
		btn6.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn6.setOpaque(true); 
		btn6.setBorderPainted(true);
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn6.getText();
				textField.setText(number);
			}
		});
		btn6.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn6.setBounds(184, 307, 77, 75);
		contentPane.add(btn6);
		
		btn3 = new JButton("3");
		btn3.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn3.setForeground(Color.WHITE);          // White Text
		btn3.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn3.setOpaque(true); 
		btn3.setBorderPainted(true);
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn3.getText();
				textField.setText(number);
			}
		});
		btn3.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn3.setBounds(184, 393, 77, 75);
		contentPane.add(btn3);
		
		btn00 = new JButton("00");
		btn00.setBackground(new Color(74, 74, 74)); // Darker Gray
		btn00.setForeground(Color.WHITE);          // White Text
		btn00.setBorder(BorderFactory.createSoftBevelBorder(BevelBorder.RAISED));
		btn00.setOpaque(true); 
		btn00.setBorderPainted(true);
		btn00.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn00.getText();
				textField.setText(number);
			}
		});
		btn00.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btn00.setBounds(184, 482, 77, 75);
		contentPane.add(btn00);
		
		btnDiv = new JButton("/");
		btnDiv.setBackground(new Color(255, 149, 0)); 
		btnDiv.setForeground(Color.WHITE);
		btnDiv.setFont(new Font("Arial", Font.BOLD, 24));
		btnDiv.setBorderPainted(false); 
		btnDiv.setOpaque(true);
		btnDiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				first=Double.parseDouble(textField.getText());
				textField.setText("");
				operation = "/";
			}
		});
		btnDiv.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnDiv.setBounds(271, 135, 77, 75);
		contentPane.add(btnDiv);
		
		btnMult = new JButton("*");
		btnMult.setBackground(new Color(255, 149, 0)); 
		btnMult.setForeground(Color.WHITE);
		btnMult.setFont(new Font("Arial", Font.BOLD, 24));
		btnMult.setBorderPainted(false); 
		btnMult.setOpaque(true);
		btnMult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				first=Double.parseDouble(textField.getText());
				textField.setText("");
				operation = "*";
			}
		});
		btnMult.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnMult.setBounds(271, 221, 77, 75);
		contentPane.add(btnMult);
		
		btnSub = new JButton("-");
		btnSub.setBackground(new Color(255, 149, 0)); 
		btnSub.setForeground(Color.WHITE);
		btnSub.setFont(new Font("Arial", Font.BOLD, 24));
		btnSub.setBorderPainted(false); 
		btnSub.setOpaque(true);
		btnSub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				first=Double.parseDouble(textField.getText());
				textField.setText("");
				operation = "-";
			}
		});
		btnSub.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnSub.setBounds(271, 307, 77, 75);
		contentPane.add(btnSub);
		
		btnPlus = new JButton("+");
		btnPlus.setBackground(new Color(255, 149, 0)); 
		btnPlus.setForeground(Color.WHITE);
		btnPlus.setFont(new Font("Arial", Font.BOLD, 24));
		btnPlus.setBorderPainted(false); 
		btnPlus.setOpaque(true);
		btnPlus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				first=Double.parseDouble(textField.getText());
				textField.setText("");
				operation = "+";
			}
		});
		btnPlus.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnPlus.setBounds(271, 393, 77, 75);
		contentPane.add(btnPlus);
		
		btnEqual = new JButton("=");
		btnEqual.setBackground(new Color(255, 149, 0)); 
		btnEqual.setForeground(Color.WHITE);
		btnEqual.setFont(new Font("Arial", Font.BOLD, 24));
		btnEqual.setBorderPainted(false); 
		btnEqual.setOpaque(true);
		btnEqual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String answer;
				second=Double.parseDouble(textField.getText());
				if (operation == "+") {
					result = first + second;
					answer = String.format("%.2f",  result);
					textField.setText(answer);
				}
				else if (operation == "-") {
					result = first - second;
					answer = String.format("%.2f",  result);
					textField.setText(answer);
				}
				else if (operation == "*") {
					result = first * second;
					answer = String.format("%.2f",  result);
					textField.setText(answer);
				}
				else if (operation == "/") {
					result = first / second;
					answer = String.format("%.2f",  result);
					textField.setText(answer);
				}
				else if (operation == "%") {
					result = first % second;
					answer = String.format("%.2f",  result);
					textField.setText(answer);
				}
			}
		});
		btnEqual.setFont(new Font("Franklin Gothic Book", Font.BOLD, 30));
		btnEqual.setBounds(271, 482, 77, 75);
		contentPane.add(btnEqual);

	}
}