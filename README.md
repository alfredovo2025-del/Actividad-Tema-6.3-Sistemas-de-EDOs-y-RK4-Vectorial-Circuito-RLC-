Va, aquí va en *un solo archivo*, listo para copiar todo junto y pegarlo en tu `README.md`:
# Circuito RLC — Método RK4 Vectorial en Java

Solución numérica del sistema de ecuaciones diferenciales de un circuito RLC con el método de Runge-Kutta de orden 4 (RK4) vectorial, comparada con la solución exacta.

## Sistema que se resuelve

El circuito se modela como un sistema de primer orden:

y1' = y2
y2' = -y1 - 0.4 * y2

Con condiciones iniciales:

y1(0) = 1.0   -> carga q(0)
y2(0) = 0.0   -> derivada q'(0)

Solución exacta que usa el programa:

q(t) = exp(-0.2 _ t) _ [ cos(wd _ t) + (0.2 / wd) _ sin(wd * t) ]
wd = sqrt(0.96)

## Estructura del proyecto

CircuitoRLC/
├── README.md
└── src/
    └── CircuitoRLC/
        ├── Main.java
        ├── SistemaRLC.java
        ├── MetodoRK4.java
        └── SolucionExacta.java

### Descripción de cada archivo

| Archivo | Función |
| --- | --- |
| `SistemaRLC.java` | Define el sistema `dy1 = y2`, `dy2 = -y1 - 0.4 * y2` |
| `MetodoRK4.java` | Implementa un paso de RK4 vectorial con `k1, k2, k3, k4` |
| `SolucionExacta.java` | Calcula `qExacta`, error con signo y error absoluto |
| `Main.java` | Ejecuta 25 pasos con `h = 0.2`, de `t = 0.0` a `t = 5.0` e imprime la tabla |

## Requisitos

- Java JDK 17 o superior
- Git (solo para clonar)
- Terminal: CMD / PowerShell en Windows, Terminal en macOS / Linux

Para verificar que tienes Java:

```bash
java -version
javac -version
Si no te aparece versión, instala el JDK antes de continuar.

## 1. Clonación

Clona el repositorio en la carpeta donde quieras trabajar:
git clone https://github.com/TU-USUARIO/CircuitoRLC.git
Entra a la carpeta del proyecto:
cd CircuitoRLC
> Si no vas a usar Git, puedes descargar el ZIP del repositorio, descomprimirlo y entrar a la carpeta con `cd` de la misma forma.

## 2. Compilación

Desde la raíz del proyecto, compila todos los archivos:

### Windows (CMD / PowerShell)
javac -d bin src/CircuitoRLC/*.java
### macOS / Linux
javac -d bin src/CircuitoRLC/*.java
Si la compilación es correcta, no aparece ningún mensaje de error y se crea la carpeta `bin/CircuitoRLC/` con los archivos `.class`:
bin/
└── CircuitoRLC/
    ├── Main.class
    ├── SistemaRLC.class
    ├── MetodoRK4.class
    └── SolucionExacta.class
## 3. Ejecución

Ejecuta la clase principal desde la raíz del proyecto:

### Windows (CMD / PowerShell)
java -cp bin CircuitoRLC.Main
### macOS / Linux
java -cp bin CircuitoRLC.Main
> Importante: el comando se ejecuta desde la raíz, no desde dentro de `src/`. Si te da `Error: Could not find or load main class`, es porque no estás en la raíz o no usaste `-cp bin`.

## 4. Impresión en pantalla de su salida

Esta es la salida exacta que imprime el programa en la terminal:

RK4 VECTORIAL - CIRCUITO RLC

n    tn       y1(tn)         y2(tn)         qExacta        ErrorExacto    ErrorAbs

0    0.00     1.000000       0.000000       1.000000       0.0000000000   0.0000000000
1    0.20     0.980589       -0.190929      0.980587       -0.0000020087  0.0000020087
2    0.40     0.925102       -0.359864      0.925097       -0.0000044625  0.0000044625
3    0.60     0.838436       -0.502025      0.838429       -0.0000070536  0.0000070536
4    0.80     0.726310       -0.614021      0.726301       -0.0000094874  0.0000094874
5    1.00     0.594978       -0.693883      0.594966       -0.0000115001  0.0000115001
6    1.20     0.450946       -0.741020      0.450934       -0.0000128735  0.0000128735
7    1.40     0.300711       -0.756142      0.300698       -0.0000134458  0.0000134458
8    1.60     0.150505       -0.741131      0.150492       -0.0000131181  0.0000131181
9    1.80     0.006080       -0.698880      0.006068       -0.0000118573  0.0000118573
10   2.00     -0.127475      -0.633100      -0.127484      -0.0000096949  0.0000096949
11   2.20     -0.245878      -0.548122      -0.245884      -0.0000067222  0.0000067222
12   2.40     -0.345757      -0.448676      -0.345760      -0.0000030825  0.0000030825
13   2.60     -0.424711      -0.339686      -0.424710      0.0000010396   0.0000010396
14   2.80     -0.481323      -0.226060      -0.481318      0.0000054300   0.0000054300
15   3.00     -0.515142      -0.112509      -0.515132      0.0000098581   0.0000098581
16   3.20     -0.526624      -0.003377      -0.526610      0.0000140908   0.0000140908
17   3.40     -0.517047      0.097494       -0.517029      0.0000179047   0.0000179047
18   3.60     -0.488396      0.186875       -0.488375      0.0000210986   0.0000210986
19   3.80     -0.443236      0.262225       -0.443212      0.0000235033   0.0000235033
20   4.00     -0.384566      0.321735       -0.384541      0.0000249901   0.0000249901
21   4.20     -0.315673      0.364343       -0.315647      0.0000254764   0.0000254764
22   4.40     -0.239982      0.389717       -0.239957      0.0000249290   0.0000249290
23   4.60     -0.160915      0.398208       -0.160892      0.0000233644   0.0000233644
24   4.80     -0.081762      0.390790       -0.081741      0.0000208476   0.0000208476
25   5.00     -0.005562      0.368970       -0.005544      0.0000174873   0.0000174873
## Cómo leer la salida
Columna | Significado
`n` | Número de paso
`tn` | Tiempo actual
`y1(tn)` | Solución numérica RK4 para `q(t)`
`y2(tn)` | Solución numérica RK4 para `q'(t)`
`qExacta` | Solución exacta en ese tiempo
`ErrorExacto` | `qExacta - yNumerica`, con signo
`ErrorAbs` | Valor absoluto del error
## Interpretación rápida

- El error absoluto máximo en toda la corrida es de orden `10^-5`, con un máximo de `0.0000254764` en `t = 4.20`.
- Eso confirma que RK4 con `h = 0.2` es muy preciso para este sistema.
- Si reduces `h`, el error baja todavía más, pero necesitas más pasos para llegar al mismo `t = 5.0`.

## Errores comunes
Error | Causa | Solución
`javac: command not found` | No tienes JDK instalado o no está en el PATH | Instala el JDK y vuelve a abrir la terminal
`Could not find or load main class` | Estás en otra carpeta o no usaste `-cp bin` | Ejecuta desde la raíz: `java -cp bin CircuitoRLC.Main`
`file not found: src/CircuitoRLC/*.java` | No estás en la raíz del proyecto | Haz `cd CircuitoRLC` antes de compilar
## Autor

Proyecto académico de Métodos Numéricos — Circuito RLC con RK4 vectorial.
