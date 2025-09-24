package com.mycompany.memu.gui;

import javax.swing.table.TableCellRenderer;
import java.awt.*;
import javax.swing.JButton;
import javax.swing.JTable;

public class ButtonRenderer extends JButton implements TableCellRenderer {

    public ButtonRenderer() {
        setOpaque(true);
        setText("Abrir PDF");
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        //setText("PDF");
        return this;
    }
}
