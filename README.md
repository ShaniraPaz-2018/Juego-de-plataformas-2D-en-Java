# Juego-de-plataformas-2D-en-Java
Primera entrega del trabajo práctico de Programación 1 (UNGS). Juego de plataformas en 2D hecho en Java, con la librería gráfica entorno provista por la cátedra.


## Cómo se juega

- Controlás a un **caballero** que se mueve sobre islas flotantes.
- **← / →**: caminar
- **Espacio**: saltar
- **Clic izquierdo**: lanzar una bola de fuego
- Sobre las islas caminan **gnomos** (duendes) y **tortugas**. Al pisar un gnomo lo salvás y suma al contador de salvados.
- Hay un **temporizador** en pantalla: cuando llega a cero, termina el juego.

## Qué incluye

- Programación orientada a objetos, con una clase por elemento del juego: `Personaje`, `Duende`, `Tortuga`, `Isla`, `Fuego` y `Juego` (el ciclo principal).
- **Gravedad y salto** del personaje, con detección de apoyo sobre las islas y de golpes contra el techo.
- **Colisiones** con rectángulos que usan los bordes de cada objeto.
- **Movimiento automático** de gnomos y tortugas sobre las islas, con cambio de dirección en los bordes.
- Disposición de las islas en forma de pirámide, generada con bucles anidados.
- **Interfaz** con temporizador (en rojo en los últimos 30 segundos) y contador de gnomos salvados.

## Estado

Es la **primera parte** del trabajo: el juego base funciona, y algunas funciones quedaron para la siguiente entrega (por ejemplo, los contadores de "perdidos" y "eliminados" todavía son fijos).

## Estructura

```
src/
├── juego/
│   ├── Juego.java       # ciclo principal y colisiones
│   ├── Personaje.java
│   ├── Duende.java
│   ├── Tortuga.java
│   ├── Isla.java
│   └── Fuego.java
└── *.png / *.jpg        # imágenes del juego
entorno.jar              # librería gráfica de la cátedra
```

## Cómo ejecutarlo

1. Abrí el proyecto en Eclipse (File → Import → Existing Projects into Workspace).
2. Verificá que `entorno.jar` esté en el Build Path.
3. Ejecutá la clase `juego.Juego`.

Requiere Java 17 o superior.

## Tecnologías

Java · POO · Eclipse · librería `entorno` (UNGS)

## Autores

SHANIRA PAZ
