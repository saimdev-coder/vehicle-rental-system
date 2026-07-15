import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class AlternateRowRenderer extends DefaultTableCellRenderer {
    private static final long serialVersionUID = 1L;

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        if (!isSelected) {
            if (row % 2 == 0) {
                c.setBackground(UITheme.CARD_WHITE);
            } else {
                c.setBackground(new Color(245, 245, 245));
            }
            c.setForeground(UITheme.TEXT_PRIMARY);
        } else {
            c.setBackground(UITheme.PRIMARY_BLUE);
            c.setForeground(UITheme.TEXT_LIGHT);
        }
        
        return c;
    }
}
