public class IdleState implements ElevatorState {

    @Override
    public void requestFloor(Elevator elevator, int floor) {
        if (floor > elevator.getCurrentFloor()) {
            elevator.upRequests.add(floor);
            elevator.setState(new MovingUpState());
        } else if (floor < elevator.getCurrentFloor()) {
            elevator.downRequests.add(floor);
            elevator.setState(new MovingDownState());
        }
    }

    @Override
    public void move(Elevator elevator) {
        System.out.println("Elevator is idle at floor " + elevator.getCurrentFloor());
    }
}
