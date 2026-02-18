import ejercicio3.mediatorpattern.service.MediatorPatternService;
import ejercicio2.bridgepattern.service.BridgePatternService;

void main() {

    // Ejecuta la solución del ejercicio 2 a través del patrón Bridge.
    BridgePatternService.createAndExecuteTest();

    // Ejecuta la solución del ejercicio 3 a través del patrón mediador.
    MediatorPatternService.createAndExecuteChatRoom();
}
