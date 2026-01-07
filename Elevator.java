import java.util.TreeSet;

public class Elevator {

    private ElevatorState currentState;
    private int currentFloor;

    TreeSet<Integer> upRequests = new TreeSet<>();
    TreeSet<Integer> downRequests = new TreeSet<>((a, b) -> b - a);

    public Elevator() {
        this.currentFloor = 0;
        this.currentState = new IdleState();
    }

    public void setState(ElevatorState state) {
        this.currentState = state;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int floor) {
        this.currentFloor = floor;
    }

    public void requestFloor(int floor) {
        currentState.requestFloor(this, floor);
    }

    public void move() {
        currentState.move(this);
    }
}
