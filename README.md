Conversor de Unidades

Aplicación de consola desarrollada en Java que permite convertir diferentes unidades de medida utilizadas en contextos de logística internacional.

Integrantes y roles

INTEGRANTE		USUARIO DE GITHUB	ROL Y FUNCIONALIDADES
Jose Garcia		jgarciav714		Integrador del proyecto y conversión de kilómetros a millas
Andres Gutierrez	Pipeganga		Conversión de Celsius a Fahrenheit y de centímetros a pulgadas
Salomon Garcia		sgarcias2-byte		Conversión de kilogramos a libras

El equipo está conformado por tres integrantes. Debido a que el ejercicio contempla cuatro funcionalidades, Andres asumió el desarrollo de dos conversiones.
Funcionalidades

El programa ofrece un menú interactivo con las siguientes opciones:

    Kilómetros a millas.

    Celsius a Fahrenheit.

    Kilogramos a libras.

    Centímetros a pulgadas.

    Salir.

Fórmulas utilizadas

    Kilómetros a millas: kilómetros × 0.621371.

    Celsius a Fahrenheit: (Celsius × 9 / 5) + 32.

    Kilogramos a libras: kilogramos × 2.20462.

    Centímetros a pulgadas: centímetros / 2.54.

Tecnologías utilizadas

    Java.

    Git.

    GitHub.

    PowerShell para ejecutar y probar la aplicación.

Estructura del proyecto

```text
conversor-unidades/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── ConversorUnidades.java
    └── ConversorUnidadesCli.java


Requisitos

    Tener instalado Java JDK.

    Tener Git instalado para trabajar con el repositorio.

Instrucciones de ejecución

Clonar el repositorio:

git clone https://github.com/jgarciav714/conversor-unidades.git

Entrar en la carpeta:

cd conversor-unidades

Compilar el proyecto:

javac -d out src/*.java

Ejecutar la aplicación:

java -cp out Main

Flujo de trabajo colaborativo

El desarrollo se realizó utilizando Git y GitHub, siguiendo un flujo de trabajo basado en ramas y Pull Requests.

Cada funcionalidad fue desarrollada en una rama independiente. Posteriormente, se creó un Pull Request hacia main, se solicitó la revisión de otro integrante, se registró un comentario de revisión, se obtuvo la aprobación y finalmente se realizó el merge.

Las cuatro funcionalidades fueron integradas en la rama principal mediante cuatro Pull Requests.
Pruebas realizadas

Se ejecutó el programa desde la rama principal y se verificaron las cuatro conversiones utilizando los siguientes valores:
Conversión	Entrada	Resultado esperado aproximado
Kilómetros a millas	10 km	6.21 millas
Celsius a Fahrenheit	10 °C	50 °F
Kilogramos a libras	10 kg	22.05 libras
Centímetros a pulgadas	10 cm	3.94 pulgadas

```markdown
### Pruebas de validación

También se realizaron pruebas adicionales:

- Introducción de letras cuando se solicita un valor numérico.
- Selección de opciones no numéricas en el menú.
- Introducción de números decimales utilizando coma.
- Ejecución de varias conversiones sin reiniciar el programa.
- Finalización mediante la opción 5.

https://github.com/jgarciav714/conversor-unidades
