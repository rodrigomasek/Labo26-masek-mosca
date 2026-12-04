package poliBots;

import java.util.HashMap;

public class Sistema {
    private HashMap<Integer, Robot> robots;
    private HashMap<Competitivo, Double> robotsPuntajes;

    public Sistema(HashMap<Integer, Robot> robots, HashMap<Competitivo, Double> robotsPuntajes) {
        this.robots = robots;
        this.robotsPuntajes = robotsPuntajes;
    }

    public HashMap<Integer, Robot> getRobots() {
        return robots;
    }

    public void setRobots(HashMap<Integer, Robot> robots) {
        this.robots = robots;
    }

    public HashMap<Competitivo, Double> getRobotsPuntajes() {
        return robotsPuntajes;
    }

    public void setRobotsPuntajes(HashMap<Competitivo, Double> robotsPuntajes) {
        this.robotsPuntajes = robotsPuntajes;
    }

    public void registrarRobot(Robot robot, int numero)
    {
        if(this.robots.containsKey(numero)){throw new RobotYaRegistradoException("Ya existe un robot registrado con ese número de serie");}
        if(robot instanceof Competitivo){this.robotsPuntajes.put((Competitivo) robot, 0.0);}
        this.robots.put(numero, robot);
    }

    public void registrarResultado(int numeroRobot, float cmPista, int objCumplidos, float segundos)
    {

    }

}
