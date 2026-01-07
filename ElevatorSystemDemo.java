public class ElevatorSystemDemo {
    public static  void  main(String[] args){
        Elevator elevator = new Elevator();
        elevator.requestFloor(0);
        elevator.requestFloor(1);
        elevator.requestFloor(2);
        for(int i=0;i<6;i++){
            elevator.move();
        }
    }
}
