import java.util.ArrayList;

public class Invoice {

    private final Address customerAddress;
    private final ArrayList<LineItem> lineItems;

    public Invoice(Address customerAddress) {
        this.customerAddress = customerAddress;
        this.lineItems = new ArrayList<>();
    }

    public void addLineItem(Product product, int quantity) {
        LineItem newLineItem = new LineItem(product, quantity);
        lineItems.add(newLineItem);
    }

    public double getTotalAmount() {
        double total = 0;
        for (LineItem item : lineItems) {
            total += item.getTotal();
        }
        return total;
    }

    public String format() {
        StringBuilder sb = new StringBuilder();
        sb.append("                          I N V O I C E\n\n");
        sb.append(customerAddress.format()).append("\n");
        sb.append("====================================================\n");
        sb.append(String.format("%-20s %3s %8s %8s\n", "Item", "Qty", "Price", "Total"));

        for (LineItem item : lineItems) {
            sb.append(item.format()).append("\n");
        }

        sb.append("====================================================\n");
        sb.append(String.format("AMOUNT DUE: $%8.2f", getTotalAmount()));

        return sb.toString();
    }
}
