package Question;
//Player.java
import java.util.*;
public class Player {
 private final String id;
 private String name;
 private String position;
 private int age;
 private Team team; // must be registered team

 public Player(String id, String name, String position, int age) {
     this.id = id;
     this.name = name;
     this.position = position;
     this.age = age;
 }

 public String getId() { return id; }
 public String getName() { return name; }
 public String getPosition() { return position; }
 public int getAge() { return age; }
 public Team getTeam() { return team; }

 public void setTeam(Team t) {
     this.team = t;
 }

 @Override
 public String toString() {
     return String.format("%s (%s) pos:%s age:%d", name, id, position, age);
 }
}
