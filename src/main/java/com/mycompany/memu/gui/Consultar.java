package com.mycompany.memu.gui;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import org.apache.poi.ss.usermodel.Cell;
import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;
import static org.apache.poi.ss.usermodel.CellType.STRING;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Consultar extends javax.swing.JFrame {

    int col = 0;
    
    public Consultar() {
        initComponents();
        cargarRegistros();
        
        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrarRegistros();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrarRegistros();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrarRegistros();
            }
        }); 
        
        tblRegistros.getTableHeader().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                col = tblRegistros.columnAtPoint(evt.getPoint());
                if (col >= 0) {
                    int lastSortedColumn = col;                    
                }
            }
        });
    }
        
    private void filtrarRegistros() {
        String searchText = txtBuscar.getText().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) tblRegistros.getModel();
        TableRowSorter<DefaultTableModel> sort = new TableRowSorter<>(model);
        tblRegistros.setRowSorter(sort);
        RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("(?i)" + searchText);
        sort.setRowFilter(rf);  
        sort.setSortKeys(Collections.singletonList(new RowSorter.SortKey(col, SortOrder.ASCENDING)));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRegistros = new javax.swing.JTable();
        btnEditar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("MEMU - Consultar registros");

        jLabel1.setText("Buscar:");

        tblRegistros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tblRegistros);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 685, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscar)))
                .addGap(18, 18, 18)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int[] selectedRows = tblRegistros.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(null, "Por favor, selecciona un registro para editar.");
        } else if (selectedRows.length > 1) {
            JOptionPane.showMessageDialog(null, "Por favor, selecciona solo un registro a la vez.");
        } else {
            int rowIndex = selectedRows[0];
            String numero = tblRegistros.getValueAt(rowIndex, tblRegistros.getColumn("NUMERO").getModelIndex()).toString();
            EditarRegistro editarRegistro = new EditarRegistro(numero);
            editarRegistro.setVisible(true);
            editarRegistro.setLocationRelativeTo(null);
            this.dispose();
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblRegistros;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables

    private void cargarRegistros() {
        new Thread(() -> {
            try (FileInputStream fis = new FileInputStream(new File("datos.xlsx"));
                Workbook workbook = new XSSFWorkbook(fis)) {
                Sheet sheet = workbook.getSheetAt(0);
                DefaultTableModel model = new DefaultTableModel(){

                @Override
                public boolean isCellEditable (int row, int column) {

                    int columnArchivo = 6; 
                    return column == columnArchivo;
                }
                };

                Row headerRow = sheet.getRow(0);
                for (Cell cell : headerRow) {
                    model.addColumn(cell.getStringCellValue());
                }

                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    Object[] rowData = new Object[row.getLastCellNum()];
                    for (int j = 0; j < row.getLastCellNum(); j++) {
                        Cell cell = row.getCell(j);
                        if (cell == null) {
                            rowData[j] = "";
                        } else {
                            switch (cell.getCellType()) {
                                case STRING:
                                    rowData[j] = cell.getStringCellValue();
                                    break;
                                case NUMERIC:
                                    rowData[j] = cell.getNumericCellValue();
                                    break;
                                case BOOLEAN:
                                    rowData[j] = cell.getBooleanCellValue();
                                    break;
                                default:
                                    rowData[j] = "";
                                    break;
                            }
                        }
                    }
                    model.addRow(rowData);
                }

                SwingUtilities.invokeLater(() -> {
                    tblRegistros.setModel(model);

                    tblRegistros.getColumn("ARCHIVO").setCellRenderer(new ButtonRenderer());
                    tblRegistros.getColumn("ARCHIVO").setCellEditor(new ButtonEditor(new JCheckBox()));

                    TableRowSorter<DefaultTableModel> sort = new TableRowSorter<>(model);
                    tblRegistros.setRowSorter(sort);
                    sort.setSortKeys(Collections.singletonList(new RowSorter.SortKey(0, SortOrder.DESCENDING)));
                });
            } catch (IOException ex) {
                ex.printStackTrace();                
            }
        }).start();
    }        
}