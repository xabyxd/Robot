package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {

    private Zona zona;
    private Orientacion orientacion;
    private Coordenada coordenada;

    // Constructor por defecto
    public Robot() {
        zona = new Zona();
        coordenada = zona.getCentro();
        // Aparece en lel enunciado
        orientacion = Orientacion.NORTE;
    }

    // Constructor con un parámetro
    public Robot(Zona zona) {
        setZona(zona);
        setCoordenada(zona.getCentro());
        setOrientacion(Orientacion.NORTE);
    }

    // Constructor con dos parámetros
    public Robot(Zona zona, Orientacion orientacion) {
        setZona(zona);
        setCoordenada(zona.getCentro());
        setOrientacion(orientacion);
    }

    // Constructor con tres parámetros
    public Robot(Zona zona, Orientacion orientacion, Coordenada coordenada) {
        setZona(zona);
        setCoordenada(coordenada);
        setOrientacion(orientacion);
    }

    // Constructor copia
    public Robot(Robot robot) {
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");
        this.zona = robot.getZona();
        this.orientacion = robot.getOrientacion();
        this.coordenada = robot.getCoordenada();
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
        Objects.requireNonNull(zona, "La zona no puede ser nula.");
        this.zona = zona;
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");
        this.orientacion = orientacion;
    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada,"La coordenada no puede ser nula.");
        if (!zona.pertenece(coordenada)) {
            throw new IllegalArgumentException("La coordenada no pertenece a la zona.");
        }
        this.coordenada = coordenada;
    }

    public void avanzar() throws RobotExcepcion {
        int nuevaCoordenadaX = coordenada.x();
        int nuevaCoordenadaY = coordenada.y();
        switch (orientacion) {
            case NORTE -> nuevaCoordenadaY++;
            case NORESTE -> {
                nuevaCoordenadaX++;
                nuevaCoordenadaY++;
            }
            case ESTE -> nuevaCoordenadaX++;
            case SURESTE -> {
                nuevaCoordenadaX++;
                nuevaCoordenadaY--;
            }
            case SUR -> nuevaCoordenadaY--;
            case SUROESTE -> {
                nuevaCoordenadaX--;
                nuevaCoordenadaY--;
            }
            case OESTE -> nuevaCoordenadaX--;
            case NOROESTE -> {
                nuevaCoordenadaX--;
                nuevaCoordenadaY++;
            }
        }
        try {
            setCoordenada(new Coordenada(nuevaCoordenadaX, nuevaCoordenadaY));
        } catch (IllegalArgumentException iae) {
            throw new RobotExcepcion("No se puede avanzar, ya que se sale de la zona.");
        }
    }

    public void girarALaDerecha() {
        switch (orientacion) {
            case NORTE -> orientacion = Orientacion.NORESTE;
            case NORESTE -> orientacion = Orientacion.ESTE;
            case ESTE -> orientacion = Orientacion.SURESTE;
            case SURESTE -> orientacion = Orientacion.SUR;
            case SUR -> orientacion = Orientacion.SUROESTE;
            case SUROESTE-> orientacion = Orientacion.OESTE;
            case OESTE -> orientacion = Orientacion.NOROESTE;
            case NOROESTE -> orientacion = Orientacion.NORTE;
        }
    }

    public void girarALaIzquierda() {
        switch (orientacion) {
            case NORTE -> orientacion = Orientacion.NOROESTE;
            case NOROESTE -> orientacion = Orientacion.OESTE;
            case OESTE -> orientacion = Orientacion.SUROESTE;
            case SUROESTE -> orientacion = Orientacion.SUR;
            case SUR -> orientacion = Orientacion.SURESTE;
            case SURESTE -> orientacion = Orientacion.ESTE;
            case ESTE -> orientacion = Orientacion.NORESTE;
            case NORESTE -> orientacion = Orientacion.NORTE;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Robot robot = (Robot) o;
        return Objects.equals(zona, robot.zona) && orientacion == robot.orientacion && Objects.equals(coordenada, robot.coordenada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zona, orientacion, coordenada);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "zona=" + zona +
                ", orientación=" + orientacion +
                ", coordenada=" + coordenada +
                '}';
    }
}