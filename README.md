# 📊 Excel QR Label Generator - VERSIÓN MEJORADA

Aplicación Java avanzada que lee datos de archivos Excel con **N columnas** y genera códigos QR con etiquetas diseñadas profesionalmente en PDF.

## 🎯 Características principales

- ✅ **Lectura de datos dinámicos** - Cualquier número de columnas en Excel
- ✅ **Generación de QR flexible** - Selecciona qué campo usar para el QR
- ✅ **Etiquetas personalizadas** - Todos los datos del Excel en cada etiqueta
- ✅ **Configuración ajustable** - Tamaño de etiquetas, QR, columnas por página
- ✅ **Soporte multi-Excel** - .xlsx y .xls
- ✅ **Logging completo** - Registro de todas las operaciones
- ✅ **Manejo robusto de errores**

## 🛠️ Tecnologías

- Java 11+
- Apache POI 5.2.3
- ZXing 3.5.1 (QR)
- iText 5.5.13
- SLF4J + Logback

## 📦 Instalación

```bash
# Clonar repositorio
git clone https://github.com/ArmandoCortes19/java-excel-qr-labels.git
cd java-excel-qr-labels

# Compilar
mvn clean package
```

## 🚀 Uso - Versión Dinámica

### Forma 1: Ejecución Simple
```bash
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain datos.xlsx ./etiquetas/
```

### Forma 2: Con campo QR personalizado
```bash
# Usar el campo "Codigo" para generar QR
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain datos.xlsx ./etiquetas/ Codigo
```

### Forma 3: Completa
```bash
# 2 columnas por página, QR del campo "SKU"
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain datos.xlsx ./etiquetas/ SKU 2
```

## 📋 Formato de Excel

El Excel puede tener **cualquier número de columnas**. Solo requiere una primera fila con encabezados:

### Ejemplo 1: Productos
```
| SKU   | Nombre       | Marca    | Precio | Stock |
|-------|--------------|----------|--------|-------|
| SKU01 | Producto A   | Brand X  | 99.99  | 100   |
| SKU02 | Producto B   | Brand Y  | 49.99  | 50    |
| SKU03 | Producto C   | Brand Z  | 129.99 | 75    |
```

### Ejemplo 2: Inventario
```
| ID    | Descripción     | Ubicación | Cantidad | Tipo |
|-------|-----------------|-----------|----------|------|
| LOC01 | Almacén Centro  | A-1-5     | 500      | Bin  |
| LOC02 | Almacén Norte   | B-2-3     | 300      | Box  |
```

### Ejemplo 3: Servicios
```
| Codigo  | Servicio         | Empresa     | Precio  | Vigencia |
|---------|------------------|-------------|---------|----------|
| SRV001  | Mantenimiento    | TechCorp    | 1500.00 | 12 meses |
| SRV002  | Consultoría      | ConsultXYZ  | 2500.00 | 6 meses  |
```

## 📊 Parámetros de línea de comandos

| Parámetro | Tipo | Descripción | Ejemplo |
|-----------|------|-------------|---------|
| input | String | Ruta archivo Excel | datos.xlsx |
| output | String | Directorio de salida | ./etiquetas/ |
| qr | String | Campo para QR (opcional) | ID, SKU, Codigo |
| cols | Integer | Columnas por página 1-5 (opcional) | 2, 3, 4 |

## 🎨 Ejemplos de uso

### Ejemplo 1: Etiquetas de inventario
```bash
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain inventario.xlsx ./etiquetas/ ID
```

### Ejemplo 2: Etiquetas de productos (2 por fila)
```bash
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain productos.xlsx ./output/ SKU 2
```

### Ejemplo 3: Etiquetas de servicios (1 por fila - máx detalle)
```bash
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain servicios.xlsx ./etiquetas/ Codigo 1
```

## 📁 Estructura del proyecto

```
src/main/java/com/qr/labels/
├── Main.java                           # Entrada original (simple)
├── DynamicMain.java                    # Entrada mejorada (flexible)
├── model/
│   ├── LabelData.java                 # Modelo simple
│   └── DynamicLabelData.java          # Modelo dinámico
├── reader/
│   ├── ExcelReader.java               # Lector simple
│   └── DynamicExcelReader.java        # Lector dinámico
├── generator/
│   ├── QRCodeGenerator.java           # Generador QR
│   ├── LabelGenerator.java            # Generador PDF simple
│   └── DynamicLabelGenerator.java     # Generador PDF dinámico
├── config/
│   └── LabelConfig.java               # Configuración flexible
└── util/
    └── FileUtil.java                  # Utilidades
```

## 💡 Casos de uso

### Caso 1: Etiquetas de inventario con múltiples datos
```
Entrada: inventario.xlsx (ID, Descripción, Ubicación, Cantidad, Vencimiento)
Salida: etiquetas.pdf con 3 etiquetas por página, QR del ID
```

### Caso 2: Etiquetas de productos con información completa
```
Entrada: catalogo.xlsx (SKU, Nombre, Marca, Precio, Stock, Proveedor)
Salida: etiquetas.pdf con 2 etiquetas grandes por página, QR del SKU
```

### Caso 3: Etiquetas de envíos
```
Entrada: envios.xlsx (Tracking, Destino, Peso, Valor, Urgencia)
Salida: etiquetas.pdf con 4 etiquetas por página, QR del Tracking
```

## 🔧 Programmatic Usage

```java
import com.qr.labels.config.LabelConfig;
import com.qr.labels.generator.DynamicLabelGenerator;
import com.qr.labels.model.DynamicLabelData;
import com.qr.labels.reader.DynamicExcelReader;
import java.util.List;

public class Example {
    public static void main(String[] args) throws Exception {
        // 1. Leer Excel dinámicamente
        DynamicExcelReader reader = new DynamicExcelReader("datos.xlsx");
        List<DynamicLabelData> labels = reader.readDynamicLabels();
        
        // 2. Configurar etiquetas
        LabelConfig config = new LabelConfig(200, 100, 10);
        config.addColumns(reader.getColumnHeaders().toArray(new String[0]));
        config.setQrDataField("SKU"); // Usar SKU para QR
        config.setColumnsPerPage(2);
        
        // 3. Generar PDF
        DynamicLabelGenerator generator = new DynamicLabelGenerator(config);
        generator.generateDynamicLabelsPDF(labels, "output/etiquetas.pdf");
        
        System.out.println("✅ Etiquetas generadas!");
    }
}
```

## 🎯 Configuración avanzada

```java
LabelConfig config = new LabelConfig();
config.setLabelWidth(200);      // Ancho en puntos
config.setLabelHeight(100);     // Altura en puntos
config.setMargin(8);            // Márgenes
config.setQrSize(80);           // Tamaño del QR (50-500)
config.setColumnsPerPage(3);    // Etiquetas por fila (1-5)
config.setQrDataField("ID");    // Campo para QR
config.addColumns("ID", "Nombre", "Precio", "Stock");
```

## ✨ Características especiales

- **QR Dinámico**: Elige cualquier columna como fuente del QR
- **Datos Flexibles**: Soporta cualquier número de columnas
- **Diseño Adaptable**: 1-5 etiquetas por página
- **Información Completa**: Todas las columnas aparecen en cada etiqueta
- **Validación Inteligente**: Detecta automáticamente tipos de datos
- **Logging Detallado**: Seguimiento completo del proceso

## 📄 Salida

El programa genera:
- `etiquetas_dinamicas.pdf` - PDF con todas las etiquetas y QR
- `logs/excel-qr-generator.log` - Registro detallado de operaciones

## 🐛 Troubleshooting

| Problema | Solución |
|----------|----------|
| ClassNotFoundException | Usa `-cp` con la ruta correcta del JAR |
| File not found | Verifica la ruta del Excel |
| Empty labels | Revisa que Excel tenga datos desde fila 2 |
| QR generation failed | Verifica que el campo QR no esté vacío |

## 📞 Soporte

Para reportar problemas: [Issues en GitHub](https://github.com/ArmandoCortes19/java-excel-qr-labels/issues)

## 📄 Licencia

MIT License - Ver LICENSE

## 👨‍💻 Autor

**Armando Cortes** - ArmandoCortes19

---

⭐ Si este proyecto te ayudó, ¡no olvides darle una estrella!
