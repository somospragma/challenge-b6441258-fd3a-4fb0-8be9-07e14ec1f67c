# Optimización de Desempeño con Caché en Aplicación de Gestión de Clientes

Una aplicación de gestión de clientes necesita mejorar su desempeño. La carga de solicitudes ha aumentado y la respuesta del servidor se ha vuelto lenta. El equipo de desarrollo ha decidido implementar una solución de caché para reducir el tiempo de respuesta y mejorar la experiencia del usuario. El objetivo es implementar prácticas de caché utilizando al menos una herramienta como Redis o Memcached para optimizar el desempeño de la aplicación.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Optimización de Desempeño con Caché: Redis y Memcached |
| **Nivel** | senior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 4-6 horas |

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

### Fase 1: Análisis de Requerimientos

**Objetivo:** Identificar las áreas de la aplicación que se beneficiarían más de la implementación de una solución de caché.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza la aplicación de gestión de clientes y determina cuáles son las consultas más frecuentes y que consumen más tiempo.
- Identifica los datos que pueden ser almacenados en caché para reducir la carga en el servidor.

**Entregable:** Reporte de análisis con las áreas identificadas y los datos a almacenar en caché.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los patrones de acceso a datos y la frecuencia de actualización de los mismos.
- Evalúa el impacto en el desempeño de la aplicación al almacenar ciertos datos en caché.

</details>

### Fase 2: Diseño de la Solución de Caché

**Objetivo:** Diseñar una solución de caché que integre Redis o Memcached en la aplicación de gestión de clientes.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Diseña la arquitectura de la solución de caché, incluyendo la integración de Redis o Memcached.
- Define las estrategias de caché a utilizar (por ejemplo, caché de lectura, escritura a través, escritura de vuelta).

**Entregable:** Diagrama de la arquitectura de la solución de caché y documentación de las estrategias de caché.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los pros y contras de cada estrategia de caché.
- Evalúa la consistencia de los datos al implementar la solución de caché.

</details>

### Fase 3: Implementación y Optimización

**Objetivo:** Implementar la solución de caché y optimizar su desempeño.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa la solución de caché diseñada en la fase anterior.
- Realiza pruebas de desempeño y optimiza la configuración de la caché para lograr el mejor desempeño posible.

**Entregable:** Código implementado de la solución de caché y reporte de pruebas de desempeño.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el tamaño y la frecuencia de actualización de los datos almacenados en caché.
- Evalúa el impacto de la configuración de la caché en el desempeño de la aplicación.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una solución de caché y cómo puede mejorar el desempeño de una aplicación?
- **paraQueSirve**: ¿Para qué sirve implementar una solución de caché en la aplicación de gestión de clientes?
- **comoSeUsa**: ¿Cómo se usa Redis o Memcached para implementar una solución de caché?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar una solución de caché y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica implementar una solución de caché y cómo afectan el desempeño de la aplicación?

## Criterios de Evaluacion

- Identificación de las áreas de la aplicación que se beneficiarían más de la implementación de una solución de caché.
- Diseño de una solución de caché que integre Redis o Memcached en la aplicación de gestión de clientes.
- Implementación de la solución de caché y optimización de su desempeño.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
