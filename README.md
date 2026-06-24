# Implementación de una API REST para gestión de cuentas bancarias

En el contexto de un banco digital, se requiere desarrollar una API REST que permita a los clientes realizar consultas sobre sus cuentas y transacciones. La API debe ser idempotente en las operaciones de consulta y debe manejar adecuadamente los errores de conexión con el sistema de backend. Los clientes se autentican mediante tokens OAuth2. La API debe registrar cada consulta con un identificador único y manejar la reintentabilidad en caso de fallos temporales del backend.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST en dominio de banca |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición del dominio y requisitos

**Objetivo:** Identificar y documentar los requisitos funcionales y no funcionales de la API en el contexto del dominio bancario.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Enumerar los actores involucrados (cliente, sistema de autenticación, backend de cuentas).
- Definir las operaciones permitidas (consulta de saldo, listado de transacciones).
- Especificar las propiedades operativas (idempotencia en consultas, manejo de errores de conexión).

**Entregable:** Documento de requisitos funcionales y no funcionales de la API.

<details>
<summary>Pistas de conocimiento</summary>

- Considera las reglas de negocio específicas del dominio bancario.
- Piensa en los posibles modos de falla y cómo la API debe responder a ellos.

</details>

### Fase 2: Implementación de la API REST

**Objetivo:** Desarrollar la API REST que cumpla con los requisitos documentados en la fase anterior.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Implementar los endpoints para consulta de saldo y listado de transacciones.
- Asegurar que las consultas sean idempotentes.
- Manejar adecuadamente los errores de conexión con el backend.

**Entregable:** Código fuente de la API REST funcional.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza patrones de diseño comunes en APIs REST.
- Considera el uso de mecanismos de autenticación y autorización.

</details>

### Fase 3: Documentación y pruebas

**Objetivo:** Documentar la API utilizando OpenAPI y realizar pruebas unitarias y de integración.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Generar la documentación de la API utilizando OpenAPI.
- Escribir pruebas unitarias para los endpoints.
- Realizar pruebas de integración con el backend simulado.

**Entregable:** Documentación OpenAPI y suite de pruebas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza herramientas de generación de documentación automática.
- Asegúrate de cubrir todos los casos de uso y edge cases en las pruebas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una API REST y cuáles son sus principales características?
- **paraQueSirve**: ¿Para qué se utiliza una API REST en el contexto de un banco digital?
- **comoSeUsa**: ¿Cómo se implementa un endpoint idempotente en una API REST?
- **erroresComunes**: ¿Cuáles son los errores comunes que puede encontrar una API REST y cómo se manejan?

## Criterios de Evaluacion

- Documentación de requisitos funcionales y no funcionales.
- Implementación de endpoints idempotentes.
- Manejo adecuado de errores de conexión.
- Documentación OpenAPI completa.
- Pruebas unitarias y de integración exhaustivas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
