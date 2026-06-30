package com.qr.labels;

import com.qr.labels.config.LabelConfig;
import com.qr.labels.generator.DynamicLabelGenerator;
import com.qr.labels.model.DynamicLabelData;
import com.qr.labels.reader.DynamicExcelReader;
import com.qr.labels.util.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Punto de entrada mejorado para soporte de etiquetas dinámicas
 * Lee Excel con cualquier número de columnas y genera etiquetas personalizadas
 */
public class DynamicMain {
    private static final Logger logger = LoggerFactory.getLogger(DynamicMain.class);

    public static void main(String[] args) {
        logger.info("=== Iniciando Dynamic Excel QR Label Generator ===");

        try {
            // Validar argumentos
            if (args.length < 2) {
                printUsage();
                System.exit(1);
            }

            String inputExcelPath = args[0];
            String outputPath = args[1];
            String qrField = args.length > 2 ? args[2] : "ID"; // Campo para QR
            int columnsPerPage = args.length > 3 ? Integer.parseInt(args[3]) : 3;

            logger.info("Archivo de entrada: {}", inputExcelPath);
            logger.info("Ruta de salida: {}", outputPath);
            logger.info("Campo para QR: {}", qrField);
            logger.info("Columnas por página: {}", columnsPerPage);

            // Validar archivo
            if (!FileUtil.validateFile(inputExcelPath) || !FileUtil.isExcelFile(inputExcelPath)) {
                logger.error("Archivo Excel no válido");
                System.exit(1);
            }

            // Crear directorio de salida
            if (!FileUtil.createDirectory(outputPath)) {
                logger.error("No se pudo crear directorio de salida");
                System.exit(1);
            }

            // Leer Excel dinámicamente
            logger.info("Leyendo archivo Excel...");
            DynamicExcelReader reader = new DynamicExcelReader(inputExcelPath);
            List<DynamicLabelData> labels = reader.readDynamicLabels();

            if (labels.isEmpty()) {
                logger.warn("No hay datos en el Excel");
                System.exit(0);
            }

            logger.info("Se encontraron {} etiquetas con {} columnas", 
                labels.size(), reader.getColumnCount());
            logger.info("Columnas: {}", reader.getColumnHeaders());

            // Configurar etiquetas
            LabelConfig config = new LabelConfig(180, 90, 8);
            config.addColumns(reader.getColumnHeaders().toArray(new String[0]));
            config.setQrDataField(qrField);
            config.setColumnsPerPage(Math.min(columnsPerPage, 5));

            logger.info("Configuración: {}", config);

            // Generar PDF
            logger.info("Generando PDF con etiquetas personalizadas...");
            DynamicLabelGenerator generator = new DynamicLabelGenerator(config);
            String pdfPath = FileUtil.combinePath(outputPath, "etiquetas_dinamicas.pdf");
            generator.generateDynamicLabelsPDF(labels, pdfPath);

            logger.info("✅ Proceso completado exitosamente");
            logger.info("PDF generado: {}", pdfPath);
            logger.info("Total de etiquetas: {}", labels.size());

        } catch (Exception e) {
            logger.error("Error: {}", e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void printUsage() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     Dynamic Excel QR Label Generator v1.0.0                  ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ USAGE:                                                     ║");
        System.out.println("║  java -cp excel-qr-generator-1.0.0.jar:. \\                 ║");
        System.out.println("║    com.qr.labels.DynamicMain <input> <output> [qr] [cols] ║");
        System.out.println("║                                                            ║");
        System.out.println("║ PARÁMETROS:                                                ║");
        System.out.println("║  <input>  : Ruta al archivo Excel                         ║");
        System.out.println("║  <output> : Directorio de salida                          ║");
        System.out.println("║  [qr]     : Campo para generar QR (default: ID)           ║");
        System.out.println("║  [cols]   : Columnas por página 1-5 (default: 3)          ║");
        System.out.println("║                                                            ║");
        System.out.println("║ EJEMPLO 1 - Uso básico:                                    ║");
        System.out.println("║  java -cp ... DynamicMain datos.xlsx ./etiquetas/         ║");
        System.out.println("║                                                            ║");
        System.out.println("║ EJEMPLO 2 - QR personalizado:                              ║");
        System.out.println("║  java -cp ... DynamicMain datos.xlsx ./out/ Codigo 2      ║");
        System.out.println("║                                                            ║");
        System.out.println("║ FORMATO DE EXCEL:                                          ║");
        System.out.println("║  Primera fila: Encabezados (nombres de columnas)          ║");
        System.out.println("║  Filas 2+: Datos (cualquier número de columnas)           ║");
        System.out.println("║                                                            ║");
        System.out.println("║ EJEMPLO DE EXCEL:                                          ║");
        System.out.println("║  | ID    | Nombre     | Marca    | Precio |               ║");
        System.out.println("║  |-------|------------|----------|--------|               ║");
        System.out.println("║  | SKU01 | Producto A | Brand X  | $99.99 |               ║");
        System.out.println("║  | SKU02 | Producto B | Brand Y  | $49.99 |               ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }
}
