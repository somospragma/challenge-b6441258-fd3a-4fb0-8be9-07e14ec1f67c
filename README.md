# Implementación de Caché para Optimización de Desempeño

En un sistema de gestión de pedidos de una tienda en línea, se ha identificado una brecha en el desempeño debido a la alta latencia en las consultas a la base de datos. El objetivo es implementar una solución de caché para reducir la latencia y mejorar la experiencia del usuario.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Optimización de Desempeño con Caché: Redis y Memcached |
| **Nivel** | senior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 4-5 horas |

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

### Fase 1: Identificación de Puntos de Caché

**Objetivo:** Identificar las consultas a la base de datos que pueden beneficiarse de la implementación de una caché.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza las operaciones del sistema y determina cuáles son las consultas que se realizan con más frecuencia y que podrían beneficiarse de una implementación de caché.
- Considera el impacto en el desempeño y la consistencia de los datos al elegir los puntos de caché.

**Entregable:** Lista de consultas candidatas para la implementación de caché.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que la caché debe ser utilizada para consultas que no cambian frecuentemente.
- Evalúa el trade-off entre la consistencia de los datos y el desempeño.

</details>

### Fase 2: Implementación de Caché

**Objetivo:** Implementar una solución de caché para las consultas identificadas en la fase anterior.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Elige una herramienta de caché (Redis o Memcached) y configura la caché para las consultas seleccionadas.
- Asegúrate de manejar correctamente los casos en los que la caché no tenga los datos solicitados.

**Entregable:** Solución de caché implementada y funcionando para las consultas seleccionadas.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda manejar correctamente los casos de caché perdida o nula.
- Evalúa el tiempo de vida de los datos en la caché y cómo afecta el desempeño.

</details>

### Fase 3: Evaluación y Optimización

**Objetivo:** Evaluar el desempeño del sistema con la implementación de caché y realizar optimizaciones si es necesario.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Realiza pruebas de desempeño del sistema con y sin la implementación de caché.
- Identifica áreas de mejora y realiza las optimizaciones necesarias.

**Entregable:** Reporte de desempeño con y sin la implementación de caché y optimizaciones realizadas.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda evaluar el impacto en la consistencia de los datos y el desempeño.
- Considera realizar pruebas de carga para evaluar el desempeño en condiciones de alta demanda.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una caché y para qué sirve en el contexto de este reto?
- **paraQueSirve**: ¿Cómo identificaste las consultas que se beneficiarían de una implementación de caché?
- **comoSeUsa**: ¿Cómo configuraste la caché para las consultas seleccionadas?
- **erroresComunes**: ¿Qué errores comunes consideras al implementar una caché y cómo los manejaste?
- **queDecisionesImplica**: ¿Qué decisiones tomaste al elegir la herramienta de caché y configurarla?

## Criterios de Evaluacion

- Identificación de consultas candidatas para la implementación de caché.
- Implementación correcta de una solución de caché.
- Manejo de casos de caché perdida o nula.
- Evaluación y optimización del desempeño del sistema con la implementación de caché.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
