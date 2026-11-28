# EzTeam — Launcher de contenido digital

Proyecto final de Programación II (Programación Orientada a Objetos en Java).
Trabajo individual. Prof. Fontaine Digier.

## 1. Temática y problema que resuelve

EzTeam es un launcher, al estilo de las tiendas de juegos para PC, donde los usuarios compran contenido digital.
El catálogo tiene tres tipos de contenido: **juegos**, **software** y **bandas sonoras**. Cada tipo calcula su precio final de forma distinta:

- **Juego:** precio base + IVA (21 %). Un juego puede ser gratuito.
- **Software:** precio base + costo fijo de licencia ($1000).
- **Banda sonora:** precio base + $10 por cada canción del álbum.

Cada usuario tiene un saldo, una biblioteca con los contenidos que ya compró y un historial de compras.
El sistema permite:
- dar de alta contenidos y usuarios;
- buscarlos;
- cargar saldo;
- comprar contenido (se valida que el usuario no lo tenga y que le alcance el saldo);
- ver la biblioteca de cada usuario;
- generar un reporte de precios de todo el catálogo.

## 2. Estructura del proyecto

```
PROGRAMA/
├── dominio/   Contenido, Juego, Software, BandaSonora, Buscable
├── gestion/   Tienda (clase gestora), Usuario, Biblioteca, Compra
└── consola/   Consola (menú, lectura y mensajes), Main
docs/
└── diagrama-clases.png
README.md
```

El programa está separado en tres partes:
- **Clases de dominio:** `Contenido` y sus subclases, `Usuario`, `Biblioteca` y `Compra`. Representan el problema y no leen ni imprimen nada.
- **Clase gestora:** `Tienda`. Administra el catálogo y los usuarios, y coordina las operaciones.
- **Clase de consola:** `Consola`. Es la única que usa `Scanner` y `System.out`.

`Main` solo crea la tienda (el objeto `ezTeam`), carga los datos de prueba y lanza el menú.

## 3. Justificación de las herencias ("es un/a")

La jerarquía es `Contenido` (abstracta), con tres subclases concretas:

- **`Juego` es un `Contenido`**, porque es un producto digital con nombre, proveedor, peso y precio, que se vende en la tienda. Agrega el género y calcula su precio sumando el IVA. Además tiene un constructor para juegos gratuitos.
- **`Software` es un `Contenido`**, porque también es un producto digital del catálogo con los mismos datos comunes. Agrega la categoría y suma el costo de licencia a su precio.
- **`BandaSonora` es un `Contenido`**, porque es un álbum digital que se vende igual que el resto. Agrega la cantidad de canciones y cobra un monto por cada una.

`Contenido` es abstracta porque no existe un "contenido" genérico: siempre es un juego, un software o una banda sonora.
Por eso tampoco puede saber calcular su precio final, y declara `calcularPrecioFinal()` como método abstracto.

`Usuario`, `Biblioteca` y `Compra` no heredan de nada. Un usuario *tiene* una biblioteca, no *es* una biblioteca. Por eso se resolvieron con composición y asociación, y no con herencia.

## 4. Polimorfismo

`Contenido` declara el método abstracto `calcularPrecioFinal()`, y cada subclase lo implementa con `@Override` a su manera (IVA, licencia o precio por canción).

El polimorfismo se usa en dos lugares reales del programa:

- **Reporte de precios** (`Tienda.generarReportePrecios()`, opción 11 del menú). Recorre el catálogo, declarado como `ArrayList<Contenido>`, y llama a `calcularPrecioFinal()` sobre cada elemento sin preguntar de qué tipo es. Con eso arma el listado de precios, el valor total del catálogo y el precio promedio.
- **Compra** (`Usuario.comprar(Contenido)`). Recibe cualquier contenido y le pide su precio final para descontarlo del saldo.

En ninguna parte se usa `instanceof`. Si se agrega una subclase nueva (por ejemplo, `Dlc`), el reporte y la compra funcionan sin modificarse: alcanza con que la nueva clase implemente `calcularPrecioFinal()`.

## 5. Interfaz

La interfaz propia es **`Buscable`**. Define el contrato "este objeto se puede encontrar por texto", con dos métodos: `getNombre()` y `coincideCon(String texto)`.

La implementan dos clases que no pertenecen a la misma rama:
- **`Contenido`**, y por herencia sus tres subclases. Coincide si el texto aparece en el nombre o en el proveedor.
- **`Usuario`**, que no tiene relación de herencia con `Contenido`. Coincide si el texto aparece en su nombre de usuario.

`Tienda` usa estas clases **a través del tipo de la interfaz**, en los métodos privados `buscarPorNombre(...)` y `filtrar(...)`. Esos métodos reciben una lista de cualquier tipo `Buscable` (`<T extends Buscable>`). Así, la misma lógica de búsqueda sirve para el catálogo y para los usuarios sin duplicar código.

Las comparten clases distintas porque las une una capacidad (ser buscables), no un origen.

## 6. Tabla de trazabilidad de requisitos

| RM | Dónde se cumple |
|----|-----------------|
| RM-01 | Todo el proyecto: Java estándar, sin librerías externas. Se compila con `javac` y se ejecuta con `java` (ver sección 7). |
| RM-02 | 7 clases de dominio: `Contenido`, `Juego`, `Software`, `BandaSonora`, `Usuario`, `Biblioteca`, `Compra`. |
| RM-03 | Dominio en `dominio` y `gestion`; clase gestora `Tienda`; clase de consola `Consola`. |
| RM-04 | Ninguna clase de dominio usa `Scanner` ni `System.out`; solo `Consola`. El dominio devuelve `boolean` o `String`. |
| RM-05 | `Main.main()`: crea `Tienda ezTeam`, llama a `cargarDatosDePrueba()` y a `new Consola(ezTeam).iniciar()`. |
| RM-06 | Todos los atributos de instancia del dominio son `private` (por ejemplo, `Contenido.nombre` y `Usuario.saldo`). |
| RM-07 | Getters solo donde se necesitan: `getNombre()`, `getPrecio()`, `getSaldo()`, `getPrecioPagado()`. Setter validado solo para el precio: `Contenido.setPrecio()`. Sin setter: `Usuario.nombre` y los datos de `Compra` (`final`). |
| RM-08 | `Usuario.comprar()`, `Usuario.cargarSaldo()`, `Biblioteca.agregar()`, `Tienda.agregarContenido()`, `Tienda.registrarUsuario()` y `Contenido.setPrecio()` validan y devuelven `boolean`. Los constructores corrigen valores inválidos. |
| RM-09 | Métodos con nombre de acción: `Usuario.comprar(contenido)`, `Usuario.cargarSaldo(monto)`, `Tienda.registrarUsuario(usuario)`, `Tienda.comprar(...)`. |
| RM-10 | `Juego`: dos constructores, el de juego gratuito encadena con `this(..., 0)`. `Usuario`: `Usuario(nombre)` encadena con `this(nombre, 0)`. `this` distingue atributos de parámetros en todos los constructores. |
| RM-11 | `Tienda` tiene `ArrayList<Contenido> catalogo` y `ArrayList<Usuario> usuarios`. `Biblioteca` tiene `ArrayList<Contenido>`. `Usuario` tiene `ArrayList<Compra>` y compone una `Biblioteca`. |
| RM-12 | `Compra` conoce al `Contenido` comprado y le pide `getNombre()` en `Compra.toString()`. |
| RM-13 | Compra (`Tienda.comprar()`): la tienda busca al usuario y al contenido; `Usuario.comprar()` valida el saldo; `Contenido.calcularPrecioFinal()` da el precio; `Biblioteca.agregar()` guarda el contenido y se crea una `Compra`. |
| RM-14 | Superclase abstracta `Contenido` con 3 subclases concretas: `Juego`, `Software`, `BandaSonora`. |
| RM-15 | Sección 3 de este documento. |
| RM-16 | Los constructores de `Juego`, `Software` y `BandaSonora` llaman a `super(nombre, proveedor, pesoMb, precio)`. |
| RM-17 | `Juego`: `genero` e IVA. `Software`: `categoria` y licencia. `BandaSonora`: `cantidadCanciones` y precio por canción. |
| RM-18 | `toString()` con `@Override` en `Contenido`, `Juego`, `Software`, `BandaSonora`, `Usuario`, `Biblioteca`, `Compra` y `Tienda`. |
| RM-19 | `Contenido.calcularPrecioFinal()` es abstracto; cada subclase lo implementa con `@Override` y una fórmula distinta. |
| RM-20 | `Tienda.generarReportePrecios()` recorre `ArrayList<Contenido>` llamando a `calcularPrecioFinal()` (opción 11 del menú). |
| RM-21 | Interfaz `Buscable`, implementada por `Contenido` y `Usuario`, y usada por tipo en `Tienda.buscarPorNombre()` y `Tienda.filtrar()`. |
| RM-22 | No se usa `instanceof` ni casting. |
| RM-23 | `Consola.iniciar()`: bucle `do-while` con `Scanner` que se repite hasta elegir 0 (Salir). |
| RM-24 | Altas: `agregarJuego()`, `agregarSoftware()`, `agregarBandaSonora()` (opciones 3 a 5). Listado: opción 1. Búsqueda: `buscarContenido()` (opción 2). Operación propia: `comprar()` (opción 9). Reporte polimórfico: opción 11. |
| RM-25 | `Main.cargarDatosDePrueba()`: 2 juegos (uno gratuito), 2 programas, 1 banda sonora y 2 usuarios. |
| RM-26 | `Consola.leerTexto()`, `leerEntero()`, `leerDecimal()` y `leerSiNo()` vuelven a pedir el dato ante letras, números fuera de rango, negativos o vacíos. Los nombres inexistentes se informan en `Tienda.comprar()` y `Consola.pedirUsuario()`. |
| RM-27 | Clases en PascalCase, métodos y variables en camelCase, constantes en MAYÚSCULAS (`IVA`, `LICENCIA`, `PRECIO_POR_CANCION`), paquetes en minúscula. |
| RM-28 | Javadoc en todas las clases de dominio y sus métodos públicos, y también en `Tienda` y `Consola`. |
| RM-29 | Constantes `static final`: `IVA`, `LICENCIA`, `PRECIO_POR_CANCION`, `MINIMO_CANCIONES`. La búsqueda en las dos listas se resolvió con un único método genérico (`buscarPorNombre`/`filtrar`) y la validación de textos con `Contenido.validarTexto()`. |

## 7. Cómo compilar y ejecutar

Requisito: JDK 17 o superior (se usa `switch` con `->`).

Abrir una terminal en la carpeta `PROGRAMA` y ejecutar:

```
javac -d out dominio/*.java gestion/*.java consola/*.java
java -cp out consola.Main
```

El primer comando compila las clases y deja los `.class` en la carpeta `out`. Solo hace falta repetirlo si se modifica el código.
El segundo ejecuta el programa. Como `Main` está en el paquete `consola`, se lo nombra como `consola.Main`.

El programa arranca con datos precargados. Usuarios de prueba: `teo`, con $50000 de saldo, e `invitado`, sin saldo.

## 8. Diagrama de clases

Ver `docs/diagrama-clases.png`.

## 9. Declaración de uso de inteligencia artificial

Usé Claude (Anthropic) como asistente durante el desarrollo:
- para resolver dudas de diseño y de Java mientras programaba las clases de contenido;
- conocer nuevos comandos y como armar ciertas estructuras;
- corregir errores ortograficos y hacer mas eficaz algunos comandos o con menos caracteres;
- para corregir errores después de reorganizar los paquetes;
- para armar el diagrama de clases y este documento.

Revisé todo el código, pedí cambios donde no coincidía con lo que quería y puedo explicar y modificar cualquier parte en la defensa.
