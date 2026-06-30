# Guía Completa de Uso - Excel QR Label Generator

## 📌 Prerequisitos

- Java 11 o superior
- Maven 3.6+

## 🚀 Inicio Rápido

### 1. Compilar el proyecto

```bash
mvn clean package
```

### 2. Ejecutar con datos dinámicos

#### **Linux/Mac:**
```bash
./run.sh datos.xlsx
```

#### **Windows:**
```bash
run.bat datos.xlsx
```

#### **Cualquier SO (línea de comandos):**
```bash
java -cp target/excel-qr-generator-1.0.0.jar:. \
  com.qr.labels.DynamicMain datos.xlsx ./etiquetas/
```

---

## 📊 Preparar tu archivo Excel

### Paso 1: Crear estructura

Crea un archivo Excel con la primera fila de encabezados:

```
| ID    | Nombre       | Descripción | Cantidad |
|-------|--------------|-------------|----------|
| QR001 | Producto A   | Desc 1      | 100      |
| QR002 | Producto B   | Desc 2      | 50       |
```

### Paso 2: Flexibilidad total

Puedes agregar **cualquier número de columnas**:

```
| SKU   | Nombre    | Marca   | Precio | Stock | Proveedor  |
|-------|-----------|---------|--------|-------|------------|
| P001  | Product A | BrandX  | 99.99  | 100   | Supplier1  |
| P002  | Product B | BrandY  | 49.99  | 50    | Supplier2  |
```

---

## 💻 Ejemplos de ejecución

### Ejemplo 1: Básico (3 columnas por página)

```bash
./run.sh productos.xlsx
```

**Resultado:**
- Lee Excel con cualquier número de columnas
- QR generado del campo "ID" (por defecto)
- 3 etiquetas por página

### Ejemplo 2: Usar otro campo para QR

```bash
./run.sh productos.xlsx SKU
```

**Resultado:**
- QR generado del campo "SKU"
- Todas las columnas aparecen en la etiqueta

### Ejemplo 3: Personalizar layout

```bash
./run.sh inventario.xlsx ID 2 ./output/
```

**Parámetros:**
- Archivo: `inventario.xlsx`
- Campo QR: `ID`
- Columnas por página: `2` (más espacio por etiqueta)
- Directorio de salida: `./output/`

### Ejemplo 4: Una columna por página (máximo detalle)

```bash
./run.sh servicios.xlsx Codigo 1
```

**Resultado:**
- 1 etiqueta por página
- Máximo espacio para detalles
- QR del campo "Codigo"

---

## 🎨 Casos de uso prácticos

### Caso 1: Etiquetas de Inventario

**Excel: inventario.xlsx**
```
| ID     | Descripción    | Ubicación | Cantidad | Vencimiento |
|--------|----------------|-----------|----------|-------------|
| INV001 | Repuesto A     | A-1-5     | 500      | 2025-12-31  |
| INV002 | Repuesto B     | B-2-3     | 300      | 2025-06-15  |
```

**Ejecución:**
```bash
./run.sh inventario.xlsx ID 2
```

---

### Caso 2: Catálogo de Productos

**Excel: catalogo.xlsx**
```
| SKU   | Nombre      | Marca    | Precio | Stock | Categoría |
|-------|-------------|----------|--------|-------|-----------|
| SKU01 | Producto A  | BrandX   | 99.99  | 100   | A         |
| SKU02 | Producto B  | BrandY   | 49.99  | 50    | B         |
| SKU03 | Producto C  | BrandZ   | 129.99 | 75    | C         |
```

**Ejecución:**
```bash
./run.sh catalogo.xlsx SKU 3
```

---

### Caso 3: Sistema de Envíos

**Excel: envios.xlsx**
```
| Tracking | Destino    | Peso | Valor  | Urgencia | Remitente |
|----------|------------|------|--------|----------|-----------|
| TRK001   | CDMX       | 2.5  | 150.00 | Normal   | Empresa A |
| TRK002   | Guadalajara| 1.0  | 75.00  | Urgente  | Empresa B |
```

**Ejecución:**
```bash
./run.sh envios.xlsx Tracking 2
```

---

### Caso 4: Servicios y Suscripciones

**Excel: servicios.xlsx**
```
| Codigo | Servicio       | Cliente    | Precio   | Vigencia |
|--------|----------------|------------|----------|----------|
| SRV001 | Mantenimiento  | TechCorp   | 1500.00  | 12 meses |
| SRV002 | Consultoría    | ConsultXYZ | 2500.00  | 6 meses  |
```

**Ejecución:**
```bash
./run.sh servicios.xlsx Codigo 1
```

---

## 📋 Parámetros explicados

| Parámetro | Tipo | Default | Rango | Descripción |
|-----------|------|---------|-------|-------------|
| archivo | String | - | - | Ruta al Excel (.xlsx o .xls) |
| campo_qr | String | ID | Cualquier columna | Campo para generar QR |
| columnas | Integer | 3 | 1-5 | Etiquetas por página |
| salida | String | ./etiquetas/ | Cualquier ruta | Directorio de salida |

---

## 🎯 Salida generada

**Archivos creados:**

```
./etiquetas/
├── etiquetas_dinamicas.pdf    ← PDF principal
└── logs/
    └── excel-qr-generator.log ← Registro de operaciones
```

### Contenido del PDF

Cada página contiene:
- **Título:** "Etiquetas Personalizadas con QR"
- **Subtítulo:** Total de etiquetas
- **Etiquetas:** Con todos los datos del Excel + QR

Cada etiqueta muestra:
- **Lado izquierdo:** Datos de todas las columnas
- **Lado derecho:** Código QR
- **Borde:** Línea separadora

---

## 🔧 Opciones avanzadas

### Uso programático

```java
import com.qr.labels.config.LabelConfig;
import com.qr.labels.generator.DynamicLabelGenerator;
import com.qr.labels.reader.DynamicExcelReader;
import java.util.List;

public class Example {
    public static void main(String[] args) throws Exception {
        // Leer Excel
        DynamicExcelReader reader = new DynamicExcelReader("datos.xlsx");
        var labels = reader.readDynamicLabels();
        
        // Configurar
        LabelConfig config = new LabelConfig(200, 100, 10);
        config.addColumns(reader.getColumnHeaders().toArray(new String[0]));
        config.setQrDataField("ID");
        config.setColumnsPerPage(3);
        
        // Generar
        DynamicLabelGenerator generator = new DynamicLabelGenerator(config);
        generator.generateDynamicLabelsPDF(labels, "output/etiquetas.pdf");
    }
}
```

---

## ⚙️ Personalizar tamaño de etiquetas

En `DynamicMain.java`, línea ~48:

```java
LabelConfig config = new LabelConfig(180, 90, 8);
//                                   ^^^^  ^^  ^
//                                  width height margin
```

- **width**: 180 (ancho en puntos)
- **height**: 90 (alto en puntos)
- **margin**: 8 (márgenes)

---

## 🐛 Solucionar problemas

| Problema | Causa | Solución |
|----------|-------|----------|
| ClassNotFoundException | JAR no está en -cp | Verifica la ruta del JAR |
| File not found | Ruta del Excel incorrecta | Usa ruta absoluta o relativa correcta |
| No se genera PDF | Excel sin datos | Verifica que hay datos desde fila 2 |
| QR vacío o error | Campo QR está vacío | Verifica el nombre del campo |

---

## 📞 Ayuda adicional

- **Logs:** Revisar `logs/excel-qr-generator.log`
- **Validar Excel:** Abrir con Excel/LibreOffice
- **Issues:** GitHub Issues del repositorio

¡Listo para usar! 🎉
