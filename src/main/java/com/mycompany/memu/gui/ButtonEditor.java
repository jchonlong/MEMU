package com.mycompany.memu.gui;

import javax.swing.*;
import javax.swing.DefaultCellEditor;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;


public class ButtonEditor extends DefaultCellEditor {

    private JButton boton;
    private String filePath;

    public ButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        boton = new JButton("Abrir PDF");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (filePath != null && !filePath.isEmpty()) {
                    abrirPDF(filePath);
                } else {
                    System.out.println("La ruta del archivo está vacía o es nula.");
                }
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        filePath = (String) value;
        return boton;
    }

    @Override
    public Object getCellEditorValue() {
        return filePath;
    }

    private void abrirPDF(String filePath) {
        try {
            File pdfFile = new File(filePath);
            if (pdfFile.exists()) {                
                Desktop.getDesktop().open(pdfFile);
            } else {                
                JOptionPane.showMessageDialog(null, "Archivo no encontrado.");
            }
        } catch (IOException ex) {            
            ex.printStackTrace();
        }
    }
}
