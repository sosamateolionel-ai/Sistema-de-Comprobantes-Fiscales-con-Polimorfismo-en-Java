# Sistema de Comprobantes Fiscales con Polimorfismo en Java

## Descripción

Este proyecto implementa un sistema de emisión y administración de comprobantes fiscales que permite trabajar con diferentes documentos: Factura A, Factura B y Nota de Crédito.

Mediante programación orientada a objetos, cada tipo de comprobante aplica sus propias reglas de cálculo sobre un monto neto, considerando el IVA y los ajustes correspondientes.

El sistema centraliza los comprobantes en una caja registradora, permite emitirlos masivamente y calcular el balance acumulado de la última emisión.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea una caja registradora.
2. Obtiene la fecha actual mediante `LocalDate.now()`.
3. Registra tres comprobantes:
   - Factura A.
   - Factura B.
   - Nota de Crédito.
4. Establece un monto neto base de $10.000.
5. Emite los tres comprobantes aplicando sus respectivos cálculos.
6. Guarda el último importe calculado de cada comprobante.
7. Calcula y muestra el balance acumulado de la emisión.

## Clases principales

### `ComprobanteFiscal`

Clase abstracta que establece la estructura común de los comprobantes fiscales.

Contiene:
- Número de comprobante.
- Fecha de emisión.
- Último importe calculado.

También define:
- Validación del número de comprobante.
- Asignación de la fecha actual cuando no se proporciona una fecha.
- Validación del monto neto.
- Métodos abstractos para emitir el comprobante e identificar su tipo.

### `FacturaA`

Representa una factura de tipo A.

Aplica los siguientes cálculos:
- IVA del 21%.
- Retención adicional del 3%.
- Total: monto neto + IVA + retención.

### `FacturaB`

Representa una factura de tipo B.

Aplica:
- IVA del 21%.
- Total final: monto neto + IVA.

### `NotaCredito`

Representa una nota de crédito utilizada para registrar un ajuste negativo.

Aplica:
- Reversión del IVA del 21%.
- Importe total negativo: -(monto neto + IVA).

### `CajaRegistradora`

Administra los comprobantes fiscales registrados.

Sus responsabilidades incluyen:
- Agregar comprobantes.
- Evitar el registro de comprobantes nulos.
- Consultar la lista mediante una vista no modificable.
- Emitir todos los comprobantes utilizando un mismo monto neto.
- Calcular el balance acumulado de los últimos importes calculados.

### `SistemaComprobantesFiscales`

Contiene el método `main`, que inicializa la caja registradora, registra los comprobantes, ejecuta la emisión masiva y muestra el balance final.

## Resultados esperados

El programa procesa un monto neto base de $10.000 para cada comprobante.

| Comprobante | Monto neto | IVA (21%) | Retención / Ajuste | Importe calculado |
|---|---:|---:|---:|---:|
| Factura A | $10.000 | $2.100 | $300 | $12.400 |
| Factura B | $10.000 | $2.100 | $0 | $12.100 |
| Nota de Crédito | $10.000 | -$2.100 | -$10.000 | -$12.100 |

**Balance acumulado de la última emisión: $12.400.**

El resultado se obtiene sumando los tres importes calculados:

$12.400 + $12.100 - $12.100 = $12.400.

La consola también muestra el número y la fecha de emisión de cada comprobante.

## Conceptos de programación aplicados

- **Abstracción:** utilización de `ComprobanteFiscal` como clase abstracta.
- **Herencia:** las clases `FacturaA`, `FacturaB` y `NotaCredito` heredan de la clase base.
- **Polimorfismo:** cada comprobante implementa su propia versión de `emitirComprobante()`.
- **Encapsulamiento:** atributos privados y métodos públicos para acceder a la información.
- **Sobrescritura:** implementación de métodos abstractos mediante `@Override`.
- **Colecciones:** utilización de `ArrayList` y `List` para administrar comprobantes.
- **Fechas:** utilización de `LocalDate` para representar la fecha de emisión.
- **Constantes:** uso de `static final` para definir las alícuotas y porcentajes.
- **Validaciones:** control de números de comprobante vacíos, montos netos no válidos y referencias nulas.
- **Colecciones no modificables:** utilización de `Collections.unmodifiableList()` para proteger la lista de comprobantes.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Biblioteca: `java.time.LocalDate`.
- Colecciones: `java.util.ArrayList`, `java.util.Collections` y `java.util.List`.

## Ejecución del proyecto

<img width="1093" height="199" alt="image" src="https://github.com/user-attachments/assets/002d42a8-301c-4bac-a86f-351ed6d5a8ae" />

## Estructura del proyecto

```text
SistemaComprobantesFiscales/
└── src/
    └── SistemaComprobantesFiscales.java
```

El archivo contiene la clase abstracta, los tipos de comprobantes, la caja registradora y la clase principal.

## Objetivo del ejercicio

Aplicar abstracción, herencia y polimorfismo en Java mediante un sistema de comprobantes fiscales que permita representar diferentes documentos, calcular importes con reglas específicas y administrar los resultados mediante una clase centralizada.
