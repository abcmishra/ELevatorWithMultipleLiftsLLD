public class MovingUpState implements  ElevatorState {

  @Override
  public void requestFloor(Elevator elevator,int floor){
   if(floor>= elevator.getCurrentFloor()){
     elevator.upRequests.add(floor);
   } else {
     elevator.downRequests.add(floor);
   }
  }
  @Override
  public  void move(Elevator elevator){
    if(elevator.upRequests.isEmpty()){
      elevator.setState(new IdleState());
      return;
    }
    int nextFloor = elevator.upRequests.pollFirst();
    System.out.println("Moving up to floor "+ nextFloor);
    elevator.setCurrentFloor(nextFloor);
    if(elevator.upRequests.isEmpty() && !elevator.downRequests.isEmpty()){
      elevator.setState(new MovingUpState());
    }
  }

}
