# La Matanza Decide — MVP
Aplicación de encuesta ciudadana no oficial. No es una votación electoral.

## Requisitos
Java 17+, IntelliJ IDEA, Node.js 20+, Docker Desktop.

## Ejecutar
1. En la carpeta raíz: `docker compose up -d`
2. Abrí `backend/pom.xml` en IntelliJ y ejecutá `LaMatanzaApplication.java`.
3. En una terminal: `cd frontend && npm install && npm run dev`
4. Abrí http://localhost:5173

Backend: http://localhost:8080

Endpoints:
- GET `/api/localidades`
- GET `/api/candidatos`
- POST `/api/encuestas` con `{"localidadId":1,"candidatoId":1}`
- GET `/api/encuestas/resultados`
- GET `/api/encuestas/resultados?localidadId=1`

## Alcance y privacidad
El mapa de esta primera versión usa marcadores aproximados, no polígonos oficiales.
No se solicitan nombres, DNI, teléfono ni domicilio. Este MVP no impide votos múltiples
ni verifica residencia. Los candidatos son ficticios. Antes de publicar, agregar controles
antiabuso, aviso metodológico, política de privacidad y revisión legal. Los resultados
son respuestas voluntarias, no una muestra representativa ni un pronóstico electoral.
