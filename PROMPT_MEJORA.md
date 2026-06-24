# Prompt para Mejorar el Codigo Base

Copia y pega el siguiente contenido completo en un asistente de IA (Claude, ChatGPT, etc.)
para obtener un ZIP con el proyecto corregido y listo para compilar.

---

```
Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Exportación en ZIP
Empaqueta todos los archivos en un único archivo ZIP descargable respetando exactamente
la estructura de rutas indicada por los marcadores.
El ZIP debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: El ZIP debe estar listo para descargar al finalizar. No preguntes si el usuario
quiere generarlo. Simplemente genera el archivo y proporciona el enlace de descarga; No debes desplegar en el chat el resumen de lo que arreglaste al Zip, solo entregalo.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación o descripciones sin código, genera los archivos
correspondientes sin aplicar análisis de compilación
No agregues texto después del enlace de descarga del ZIP
No preguntes si el usuario quiere el ZIP: simplemente generalo siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:
// === ARCHIVO: src/main/java/com/pragma/banking/api/AccountController.java ===
package com.pragma.banking.api;

import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/{id}")
    @Operation(summary = "Consultar saldo de una cuenta por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Saldo consultado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountDTO.class))),
        @ApiResponse(responseCode = "404", description = "Cuenta no encontrada")
    })
    public ResponseEntity<AccountDTO> getAccountBalance(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountBalance(id));
    }

    @GetMapping
    @Operation(summary = "Listar transacciones de todas las cuentas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transacciones listadas exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountDTO.class, type = "array"))),
        @ApiResponse(responseCode = "404", description = "No se encontraron transacciones")
    })
    public ResponseEntity<List<AccountDTO>> getTransactions() {
        return ResponseEntity.ok(accountService.getTransactions());
    }
}

// === ARCHIVO: src/main/java/com/pragma/banking/service/AccountService.java ===
package com.pragma.banking.service;

import com.pragma.banking.model.AccountDTO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {

    public AccountDTO getAccountBalance(Long id) {
        // Simular consulta a backend
        return new AccountDTO(id, 1000.0);
    }

    public List<AccountDTO> getTransactions() {
        // Simular consulta a backend
        return List.of(new AccountDTO(1L, 1000.0), new AccountDTO(2L, 2000.0));
    }
}

// === ARCHIVO: src/main/java/com/pragma/banking/model/AccountDTO.java ===
package com.pragma.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class AccountDTO {

    @Schema(description = "ID de la cuenta", example = "1")
    private Long id;
    @Schema(description = "Saldo de la cuenta", example = "1000.0")
    private Double balance;

    public AccountDTO() {
    }

    public AccountDTO(Long id, Double balance) {
        this.id = id;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}

// === ARCHIVO: src/main/resources/config/application.yml ===
server:
  port: 8080
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    username: sa
    password: 
    driver-class-name: org.h2.Driver
  h2:
    console:
      enabled: true

// === ARCHIVO: src/main/resources/config/openapi.yaml ===
openapi: 3.0.1
info:
  title: Banking API
  version: 1.0.0
paths:
  /api/accounts/{id}:
    get:
      summary: Consultar saldo de una cuenta por ID
      parameters:
        - name: id
          in: path
          required: true
          schema:
            type: integer
      responses:
        '200':
          description: Saldo consultado exitosamente
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/AccountDTO'
        '404':
          description: Cuenta no encontrada
  /api/accounts:
    get:
      summary: Listar transacciones de todas las cuentas
      responses:
        '200':
          description: Transacciones listadas exitosamente
          content:
            application/json:
              schema:
                type: array
                items:
                  $ref: '#/components/schemas/AccountDTO'
        '404':
          description: No se encontraron transacciones
components:
  schemas:
    AccountDTO:
      type: object
      properties:
        id:
          type: integer
          example: 1
        balance:
          type: number
          example: 1000.0

// === ARCHIVO: src/test/java/com/pragma/banking/AccountControllerTest.java ===
package com.pragma.banking;

import com.pragma.banking.api.AccountController;
import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(AccountController.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Test
    public void getAccountBalance() throws Exception {
        AccountDTO accountDTO = new AccountDTO(1L, 1000.0);
        Mockito.when(accountService.getAccountBalance(1L)).thenReturn(accountDTO);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/accounts/1"))
               .andExpect(MockMvcResultMatchers.status().isOk())
               .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
               .andExpect(MockMvcResultMatchers.jsonPath("$.balance").value(1000.0));
    }

    @Test
    public void getTransactions() throws Exception {
        AccountDTO accountDTO1 = new AccountDTO(1L, 1000.0);
        AccountDTO accountDTO2 = new AccountDTO(2L, 2000.0);
        Mockito.when(accountService.getTransactions()).thenReturn(List.of(accountDTO1, accountDTO2));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/accounts"))
               .andExpect(MockMvcResultMatchers.status().isOk())
               .andExpect(MockMvcResultMatchers.jsonPath("$.[0].id").value(1))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[0].balance").value(1000.0))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[1].id").value(2))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[1].balance").value(2000.0));
    }
}

// === ARCHIVO: src/test/java/com/pragma/banking/AccountServiceTest.java ===
package com.pragma.banking;

import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AccountServiceTest {

    @Test
    public void getAccountBalance() {
        AccountService accountService = new AccountService();
        AccountDTO accountDTO = accountService.getAccountBalance(1L);
        assertNotNull(accountDTO);
        assertEquals(1L, accountDTO.getId());
        assertEquals(1000.0, accountDTO.getBalance());
    }

    @Test
    public void getTransactions() {
        AccountService accountService = new AccountService();
        List<AccountDTO> transactions = accountService.getTransactions();
        assertNotNull(transactions);
        assertEquals(2, transactions.size());
        assertEquals(1L, transactions.get(0).getId());
        assertEquals(1000.0, transactions.get(0).getBalance());
        assertEquals(2L, transactions.get(1).getId());
        assertEquals(2000.0, transactions.get(1).getBalance());
    }
}

```
