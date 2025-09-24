package com.mycompany.memu.logica;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Logica {
    
    private static final String FILE_NAME = "datos.xlsx";

    public static void guardarPersona(String nombres, String apellidos, String cargo, String area) {
        new Thread(() -> {
            Workbook workbook;
            Sheet sheet;
            try {
                File file = new File(FILE_NAME);

                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    workbook = new XSSFWorkbook(fileInputStream);
                    sheet = workbook.getSheetAt(1);
                } else {
                    workbook = new XSSFWorkbook();
                    sheet = workbook.createSheet("Personas");
                }

                int rowNum = sheet.getLastRowNum() + 1;
                Row row = sheet.createRow(rowNum);
                row.createCell(0).setCellValue(nombres);
                row.createCell(1).setCellValue(apellidos);
                row.createCell(2).setCellValue(cargo);
                row.createCell(3).setCellValue(area);

                try (FileOutputStream fileOut = new FileOutputStream(FILE_NAME)) {
                    workbook.write(fileOut);
                }
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void guardar(String fecha, String tipo, String numero, String asunto, String remitente, String destinatario, String archivo) {
        new Thread(() -> {
            String destinationPath = "src\\main\\java\\Archivos\\" + numero + ".pdf"; 
            if (!"".equals(archivo)) {   
                Path source = Paths.get(archivo);
                Path destination = Paths.get(destinationPath);
                Path destinationAbsolute = destination.toAbsolutePath();
                try {
                    Files.copy(source, destinationAbsolute);            
                } catch (IOException ex) {            
                }
            } else {
                destinationPath = "Sin archivo";
            }
            Workbook workbook;
            Sheet sheet;
            try {
                File file = new File(FILE_NAME);

                if (file.exists()) {
                    // Si el archivo existe, lo abre
                    FileInputStream fileInputStream = new FileInputStream(file);
                    workbook = new XSSFWorkbook(fileInputStream);
                    sheet = workbook.getSheetAt(0);
                } else {
                    // Si el archivo no existe, crea uno nuevo
                    workbook = new XSSFWorkbook();
                    sheet = workbook.createSheet("Datos");
                }

                int rowNum = sheet.getLastRowNum() + 1;
                Row row = sheet.createRow(rowNum);

                row.createCell(0).setCellValue(fecha);
                row.createCell(1).setCellValue(tipo);
                row.createCell(2).setCellValue(numero);
                row.createCell(3).setCellValue(asunto);
                row.createCell(4).setCellValue(remitente);
                row.createCell(5).setCellValue(destinatario);
                row.createCell(6).setCellValue(destinationPath);

                try (FileOutputStream fileOut = new FileOutputStream(FILE_NAME)) {
                    workbook.write(fileOut);
                }
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    public Set<String> obtenerNumerosExistentes() {
        Set<String> numerosExistentes = new HashSet<>();
        try (FileInputStream fis = new FileInputStream(new File("datos.xlsx"));
            Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                Cell cell = row.getCell(2);
                if (cell != null) {
                    numerosExistentes.add(cell.getStringCellValue());                    
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return numerosExistentes;
    }   

    public void editar(String fecha, String tipo, String numero, String asunto, String remitente, String destinatario) {
        new Thread(() -> {    
            try {
                FileInputStream fis = new FileInputStream(new File("datos.xlsx"));      
                Workbook workbook = new XSSFWorkbook(fis);
                Sheet sheet = workbook.getSheetAt(0);            
                for (Row row : sheet) {
                String num = row.getCell(2).toString();
                    if (numero.equals(num)) {
                        row.getCell(0).setCellValue(fecha);
                        row.getCell(1).setCellValue(tipo);
                        row.getCell(3).setCellValue(asunto);
                        row.getCell(4).setCellValue(remitente);
                        row.getCell(5).setCellValue(destinatario);
                        break;
                    }
                }     
                FileOutputStream fos = new FileOutputStream(new File("datos.xlsx"));
                workbook.write(fos);
                fos.close();
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
                }
        }).start();
    }
}
