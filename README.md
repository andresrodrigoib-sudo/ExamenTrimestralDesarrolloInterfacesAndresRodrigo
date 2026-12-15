# Clinica Huellas

Este proyecto es el examen de Desarrollo de Interfaces de 2º de DAM. Es una aplicacion de escritorio hecha con JavaFX para que el personal de una clinica veterinaria pueda llevar el control de las mascotas y de sus visitas.

No usa base de datos ni ficheros: al arrancar carga unas cuantas mascotas de ejemplo que me inventé, y todo lo que se haga se pierde al cerrar la aplicacion.

## Que se puede hacer
- Ver el listado de mascotas con su especie y su dueño
- Buscar por nombre y filtrar por especie, y el listado se actualiza mientras escribes
- Dar de alta una mascota (nombre, especie y dueño son obligatorios y el telefono solo admite numeros)
- Dar de baja una mascota, pidiendo confirmacion antes por si te equivocas
- Abrir la ficha de una mascota para ver sus datos, sus visitas y lo que se ha facturado en total por ella
- Registrar una visita nueva desde la ficha
- Ver abajo del todo cuantas mascotas hay de cada especie, el numero de visitas y el total facturado por la clinica

## Como ejecutarlo
Necesitas tener instalado el JDK 17 o superior y Maven.

Desde la carpeta del proyecto, en la terminal:

    mvn javafx:run

Otra opcion es abrirlo en IntelliJ y ejecutar la clase `Main` (esta en `org.example`).

## Como esta organizado
- `src/main/java/org/example`: las clases Java. Por un lado el modelo (`Mascota`, `Visita`, `DatosClinica`) y por otro los controladores de cada ventana.
- `src/main/resources`: los FXML de las tres ventanas (hechos con Scene Builder), la hoja de estilos y el logo.

## Estilo
Todas las ventanas siguen el manual de estilo: verde `#2E7D6B` para cabeceras y botones principales, naranja `#F28C28` para las acciones destacadas y lo seleccionado, la misma tipografia en toda la app y mi nombre visible en cada ventana. El logo lo diseñé yo.

## Autor
Andres Rodrigo Ibañez, 2º de Desarrollo de Aplicaciones Multiplataforma (Cesur Malaga).