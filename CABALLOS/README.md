# Protocolo de Mensajes - Carrera de Caballos

## Formato Base

Todos los mensajes siguen la estructura:

```json
[ID_CABALLO, MENSAJE]
```

## Mensajes del Cliente

### Avanzar

El cliente comunica que avanza en la carrera.

```json
[ID_CABALLO, 8]
```

### He Ganado

El cliente notifica que ha ganado la carrera.

```json
[ID_CABALLO, WIN]
```

### He Perdido

El cliente notifica que ha perdido la carrera.

```json
[ID_CABALLO, LOSE]
```

## Mensajes del Servidor

### Consulta de Victoria

El servidor pregunta al cliente si ha ganado.

```json
[ID_CABALLO, U_WIN?]
```

### Registro de Participante

El servidor recibe el nombre del participante al inicio.

```json
[null, Alvaro]
```

## Flujo de Comunicación

1. **Inicio**: El servidor recibe el nombre del participante: `[null, "Alvaro"]`
2. **Durante la carrera**: El cliente envía `[ID_CABALLO, 8]` para avanzar
3. **Fin de carrera**: El servidor consulta `[ID_CABALLO, U_WIN?]`
4. **Resultado**: El cliente responde con `[ID_CABALLO, WIN]` o `[ID_CABALLO, LOSE]`

## Diagrama de Flujo

```mermaid
flowchart TD
    Inicio["Inicio"]
    EsperaJugadores["Servidor espera los caballos<br/>y jugadores se registran"]
    InicioCarrera["Empieza la Carrera"]
    SeleccionaJugador["Se selecciona un jugador random ID_CABALLO"]
    GeneraCasillas["Genera X casillas random<br/>para avanzar"]
    EnviaCliente["Envío a cliente<br/>[ID_CABALLO, X]"]
    ClienteAvanza["Cliente avanza X casillas"]
    CompruebaCiente["Cliente comprueba si gana"]
    EsGanador{¿Ha ganado?}
    EnviaWin["Cliente envía WIN<br/>[ID_CABALLO, WIN]"]
    EnviaLose["Cliente envía LOSE<br/>[ID_CABALLO, LOSE]"]
    ServerComprueba["Server comprueba<br/>variable de puntos"]
    AsignaGanador["Se asigna GANADOR"]
    AsignaPerder["Se asigna LOSE<br/>a los demás"]
    Fin["Fin de la Carrera"]
    
    Inicio --> EsperaJugadores
    EsperaJugadores --> InicioCarrera
    InicioCarrera --> SeleccionaJugador
    SeleccionaJugador --> GeneraCasillas
    GeneraCasillas --> EnviaCliente
    EnviaCliente --> ClienteAvanza
    ClienteAvanza --> CompruebaCiente
    CompruebaCiente --> EsGanador
    EsGanador -->|Sí| EnviaWin
    EsGanador -->|No| EnviaLose
    EnviaWin --> ServerComprueba
    EnviaLose --> SeleccionaJugador
    ServerComprueba --> AsignaGanador
    ServerComprueba --> AsignaPerder
    AsignaGanador --> Fin
    AsignaPerder --> Fin
```
