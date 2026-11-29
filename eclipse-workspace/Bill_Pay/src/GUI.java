
import javax.swing.*; // Contains the core AWT graphics classes
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
//import java.awt.Container;
import java.text.NumberFormat;
import java.util.Locale;

public class GUI {
	JTextArea output;
	JScrollPane scrollPane;
	JMenuBar menuBar;
	JMenu menu;
	JMenuItem item1, item2, item3;
	double amount;
	JLabel amountLabel;
	String amountString = "Working Amount";
	JFormattedTextField amountField;
	JPanel panel, panelObj;
	NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);

	// Creating object for panel row
	public JPanel billRow() {

		// Initializing variable to return
		panelObj = new JPanel();

		// Label for panel row
		amountLabel = new JLabel(amountString);

		// Textfield for panel row
		amountField = new JFormattedTextField ("100");
		amountField.setValue(amount);
		amountField.setColumns(10);
		//amountField.addPropertyChangeListener("value", this);

		// Add created components to the panel
		panelObj.add(amountLabel);
		panelObj.add(amountField);

		return panelObj;
	}

	public JPanel createPanel() {
        //Create the content-pane-to-be.
        panel = new JPanel();
		panel.setLayout(new GridLayout(0, 1));
		panel.setOpaque(true);
		panel.setBackground(Color.BLACK); // * Need to figure out what this does *

		// Creating label
		//label = new JLabel("Amount");

		// Adding a billrow
		panel.add(billRow());

        //Create a scrolled text area.
        //output = new JTextArea(5, 30);
        //output.setEditable(false);
        //scrollPane = new JScrollPane(output);

        //Add the text area to the content pane.
		//panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

	private JMenuBar menuBarSetUp() {

		// Create the menu bar
		menuBar = new JMenuBar();

		// Build the first menu
		menu = new JMenu("Menu");
		menuBar.add(menu);

		// Add menu items
		item1 = new JMenuItem("New");
		item2 = new JMenuItem("Save");
		item3 = new JMenuItem("Delete");

		menu.add(item1);
		menu.add(item2);
		menu.add(item3);

		//https://docs.oracle.com/javase/tutorial/uiswing/components/toplevel.html
		
		return menuBar;
	}

public static void createAndShowGUI() {
	// Create and set up the window
	JFrame frame = new JFrame("Bill Pay"); // Create and set up window
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set default operation when window closes


	// Create and set up the content pane
	GUI gui = new GUI();
	frame.setJMenuBar(gui.menuBarSetUp());
	frame.setContentPane(gui.createPanel());
	// Display the window
	//frame.pack();
	frame.setLocationRelativeTo(null);
	frame.setSize(800,600);
	frame.setVisible(true);
}

}
