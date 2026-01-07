public class MovingDownState implements ElevatorState{
    @Override
    public  void requestFloor(Elevator elevator,int floor){
        if(floor<= elevator.getCurrentFloor()){
            elevator.downRequests.add(floor);
        } else {
            elevator.upRequests.add(floor);
        }
    }
    @Override
    public void move(Elevator elevator){
        if(elevator.downRequests.isEmpty()){
            elevator.setState(new IdleState());
            return;
        }
        int nextFloor = elevator.downRequests.pollFirst();
        System.out.println(nextFloor);
        if(elevator.downRequests.isEmpty() && !elevator.upRequests.isEmpty()){
            elevator.setState(new MovingUpState());
        }
    }
}
