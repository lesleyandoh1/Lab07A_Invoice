import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class InvoiceFrame extends JFrame {

    private JTextField productNameField, productPriceField, quantityField;
    private JTextArea receiptArea;
    private JButton addItemButton, generateInvoiceButton, quitButton;

    private ArrayList<LineItem> tempLineItems = new ArrayList<>();

    public InvoiceFrame() {
        setTitle("Invoice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = createInputPanel();
        JPanel buttonPanel = createButtonPanel();
        JPanel receiptPanel = createReceiptPanel();

        add(inputPanel, BorderLayout.NORTH);
        add(receiptPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));

        productNameField = new JTextField(10);
        productPriceField = new JTextField(10);
        quantityField = new JTextField(10);
        addItemButton = new JButton("Add Item");

        panel.add(new JLabel("Product Name:"));
        panel.add(productNameField);
        panel.add(new JLabel("Unit Price:"));
        panel.add(productPriceField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        panel.add(new JLabel());
        panel.add(addItemButton);

        addItemButton.addActionListener(e -> addItem());

        return panel;
    }

    private JPanel createReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Invoice Receipt"));
        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("MONOSPACED", Font.PLAIN, 12));
        JScrollPane scroller = new JScrollPane(receiptArea);
        panel.add(scroller, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        generateInvoiceButton = new JButton("Generate Invoice");
        quitButton = new JButton("Quit");

        panel.add(generateInvoiceButton);
        panel.add(quitButton);

        generateInvoiceButton.addActionListener(e -> generateInvoice());
        quitButton.addActionListener(e -> System.exit(0));

        return panel;
    }

    private void addItem() {
        try {
            String name = productNameField.getText();
            double price = Double.parseDouble(productPriceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            if (name.isEmpty() || price <= 0 || quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid data.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Product product = new Product(name, price);
            LineItem item = new LineItem(product, quantity);
            tempLineItems.add(item);

            receiptArea.append("Added: " + item.format() + "\n");

            productNameField.setText("");
            productPriceField.setText("");
            quantityField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid number for price and quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    private void generateInvoice() {
        if (tempLineItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add at least one item before generating an invoice.", "Invoice Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Address address = new Address("Sam's Small Appliances", "100 Main Street", "Anytown", "CA 98765");
        Invoice finalInvoice = new Invoice(address);

        for (LineItem item : tempLineItems) {
            finalInvoice.addLineItem(new Product(item.format().split("\\s{2,}")[0], Double.parseDouble(item.format().split("\\s{2,}")[2])), Integer.parseInt(item.format().split("\\s{2,}")[1].trim()));
        }

        receiptArea.setText(finalInvoice.format());
        tempLineItems.clear();
    }
}