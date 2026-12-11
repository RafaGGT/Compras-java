# Compras Java

Pequeña aplicación de consola que simula compras con una tarjeta. Permite indicar un límite, registrar compras si hay saldo disponible y consultar el detalle de las compras y el saldo restante.

## Tecnologías y ejecución

El código está escrito en Java y organizado en `src/` (`Principal`, `template` y `modelos`). El repositorio no incluye `pom.xml`, Gradle ni wrapper, por lo que no hay un comando de compilación configurado. Abre la carpeta como proyecto Java en un IDE y ejecuta la clase `Principal` con un JDK instalado.

## Componentes principales

- `src/modelos/Tarjeta.java`: saldo, límite y registro de compras.
- `src/modelos/Producto.java`: datos de una compra.
- `src/template/Menu.java`: opciones e interacción por consola.
