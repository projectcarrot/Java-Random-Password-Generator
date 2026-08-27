package PasswordGenerator;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class GUI implements ActionListener {

	private JFrame frame;
	private JPanel panel;
	private JTextField nameText;
	private JTextField pwText;

	public static void main(String[] args) {
		new GUI(); // object
	}

	public GUI() { // constructor treated as method

		frame = new JFrame(); // invisible border guideline
		frame.setSize(380, 260);
		frame.setTitle("Key Craft");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // to close the frame properly
		frame.setBackground(Color.blue);
		frame.setLocationRelativeTo(null);

		Color blue1 = new Color(53, 111, 228);

		panel = new JPanel();
		panel.setBackground(blue1);
		frame.add(panel);
		panel.setLayout(null); // keep the bounds and size fit in the panel

		JLabel name = new JLabel("Username");
		name.setBounds(40, 30, 85, 50);
		name.setForeground(Color.WHITE);
		panel.add(name);

		nameText = new JTextField();
		nameText.setBounds(120, 30, 200, 40);
		panel.add(nameText);

		JLabel password = new JLabel("Password");
		password.setBounds(40, 110, 85, 50);
		password.setForeground(Color.WHITE);
		panel.add(password);

		pwText = new JTextField();
		pwText.setBounds(120, 110, 200, 40);
		panel.add(pwText);

		JButton login = new JButton("Login"); // actionListener -- listen to the action and activate the button,
		login.setBounds(140, 180, 100, 30); // buit-in functional interface (only one abstract methods, (object)
		login.addActionListener(this);
		panel.add(login);

		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String name = nameText.getText(); // save the inputs from textfield
		String password = pwText.getText();

		if (name.equals("admin") && password.equals("2025")) {
			frame.dispose(); // Login page disappears
			new Options();
		} else {
			JOptionPane.showMessageDialog(frame, "Invalid input!");
		}
	}

}

class Options {

	private JFrame frame;
	private JPanel panel;

	public Options() {

		Color blue1 = new Color(143, 175, 240);

		frame = new JFrame();
		frame.setSize(380, 260);
		frame.setTitle("Main Menu");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setBackground(Color.blue);
		frame.setLocationRelativeTo(null);

		panel = new JPanel();
		panel.setBackground(blue1);
		frame.add(panel);

		JButton simpleUI = new JButton("Simple");
		simpleUI.addActionListener(e -> { // e ->lambda expression: shortcut to implement an functional interface
			SimplePasswordGenerator simple = new SimplePasswordGenerator();
			String pwd = simple.generatePassword();
			String outcome = simple.crackability(26);
			String printResult = "Generated password: " + pwd + "\n" + outcome; // to show both results on the dialog
			JOptionPane.showMessageDialog(frame, printResult);
		});

		JButton strongUI = new JButton("Strong");
		strongUI.addActionListener(e -> {

			String input = JOptionPane.showInputDialog(frame, "Enter desired password length:");

			if (input != null && input.matches("\\d+")) { // check if user close the dialog and length input is digit (+
															// one or more digit)
				int length = Integer.parseInt(input);

				if (length < 8) {
					JOptionPane.showMessageDialog(frame, "Must be at least 8 numbers.");
				} else {
					StrongPasswordGenerator strong = new StrongPasswordGenerator(length);
					String pwd = strong.generatePassword();
					String outcome = strong.crackability(26 + 26 + 10 + 10);
					JOptionPane.showMessageDialog(frame, "Generated password: " + pwd + "\n" + outcome);
				}
			}

		});

		JButton customUI = new JButton("Custom");
		customUI.addActionListener(e -> {
			new Custom();
		});

		panel.add(simpleUI);
		panel.add(strongUI);
		panel.add(customUI);

		frame.setVisible(true);

	}

}

class Custom {

	private JFrame frame;
	private JTextField lengthBox;
	private JCheckBox numBox, upperBox, lowerBox, symbolBox;

	public Custom() {

		Color blue1 = new Color(143, 175, 240);

		frame = new JFrame();
		frame.setSize(380, 260);
		frame.setTitle("Custom");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setBackground(Color.blue);
		frame.setLocationRelativeTo(null);

		JPanel panel = new JPanel();
		panel.setBackground(blue1);
		panel.setLayout(new GridLayout(6, 2, 5, 5)); // row, col, hgaps, vgaps
		frame.add(panel);

		JLabel input = new JLabel("Password length:");
		panel.add(input);
		lengthBox = new JTextField();
		panel.add(lengthBox);

		numBox = new JCheckBox("Numbers");
		upperBox = new JCheckBox("Uppercase");
		lowerBox = new JCheckBox("Lowercase");
		symbolBox = new JCheckBox("Symbols");

		panel.add(numBox);
		panel.add(upperBox);
		panel.add(lowerBox);
		panel.add(symbolBox);

		JButton generate = new JButton("Generate");
		panel.add(generate);
		generate.addActionListener(e -> {

			int length = Integer.parseInt(lengthBox.getText()); // save from field and convert to int
			if (length < 8) {
				JOptionPane.showMessageDialog(frame, "Must be at least 8 numbers.");
			} else {
				CustomPasswordGenerator custom = new CustomPasswordGenerator(length);
				custom.checkOptions(numBox.isSelected(), upperBox.isSelected(), lowerBox.isSelected(),
						symbolBox.isSelected());
				String pwd = custom.generatePassword();
				int poolSize = custom.calculatePoolsize();
				String outcome = custom.crackability(poolSize);
				JOptionPane.showMessageDialog(frame, "Generated password: " + pwd + "\n" + outcome);
			}

		});

		JButton back = new JButton("Back");
		back.addActionListener(e -> {
			frame.dispose();
			new Options();
		});
		panel.add(back);

		frame.setVisible(true);
	}

}
