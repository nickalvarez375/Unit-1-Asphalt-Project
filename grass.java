import org.code.neighborhood.*;
public class grass extends PainterPlus {
  public void grassPainting() {
// tells painter how to paint grass on bottom 3 rows //
    turnRight();
   while(canMove("south")){
     move();
   }
    turnLeft();
    while(canMove("east")) {
    paint("green");
    move();
      paint("green");
  }
turnLeft();
move();
    turnLeft();
   while (canMove("west")){
      paint("green");
    move();
     paint("green");
  }
turnRight();
move();
    turnRight();
   while (canMove("east")){
      paint("green");
    move();
     paint("green");
  }

}

}