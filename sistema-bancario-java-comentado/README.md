# Sistema Bancario en Java - Version Comentada

Proyecto academico desarrollado en Java para demostrar Programacion Orientada a Objetos, principios de buenas practicas y patrones de diseno.

## Como abrir en IntelliJ

1. Descomprime el ZIP.
2. Abre IntelliJ IDEA.
3. Selecciona Open.
4. Elige la carpeta `sistema-bancario-java-comentado`.
5. Marca `src` como Sources Root si IntelliJ no lo detecta automaticamente.
6. Ejecuta `com.banco.Main`.

## Patrones implementados

- Factory Method / Simple Factory: `CuentaFactory`
- Singleton: `BancoRepository`
- Facade: `BancoService`
- Command: paquete `command`
- Strategy: paquete `strategy`
- Observer: paquete `observer`
- State: paquete `state`

## Funcionalidades

- Registrar clientes
- Crear cuentas de ahorro y corriente
- Depositar
- Retirar
- Transferir
- Consultar saldo
- Ver historial de movimientos
- Listar clientes
- Listar cuentas
- Bloquear cuentas
- Activar cuentas

## Nota

Los datos se guardan en memoria. Al cerrar el programa, se pierden. Esto es intencional para mantener el proyecto simple y enfocado en patrones de diseno.
