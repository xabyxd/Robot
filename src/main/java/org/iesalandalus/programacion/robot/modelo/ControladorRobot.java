package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class ControladorRobot {
    private Robot robot;

    public ControladorRobot(Robot robot) {
        new Robot(Objects.requireNonNull(robot, "El robot no puede ser nulo."));
        this.robot = robot;
    }

    public Robot getRobot() {
        return new Robot(robot);
    }

    public void ejecutar(char comando) throws RobotExcepcion {
        switch (comando) {
            case 'A', 'a' -> robot.avanzar();
            case 'I', 'i' -> robot.girarALaIzquierda();
            case 'D', 'd' -> robot.girarALaDerecha();
            default -> throw new RobotExcepcion("Comando desconocido.");
        }
    }
}