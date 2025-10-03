package Question;
//DisciplinaryRecord.java
import java.time.LocalDate;

public class DisciplinaryRecord {
 private final String id;
 private final LocalDate date;
 private final Team team;
 private final Player player; // can be null if team fine
 private final String type; // YELLOW/RED/PENALTY etc.
 private final String description;

 public DisciplinaryRecord(String id, LocalDate date, Team team, Player player, String type, String description) {
     this.id = id;
     this.date = date;
     this.team = team;
     this.player = player;
     this.type = type;
     this.description = description;
 }

 public String getId() { return id; }
 public LocalDate getDate() { return date; }
 public Team getTeam() { return team; }
 public Player getPlayer() { return player; }
 public String getType() { return type; }
 public String getDescription() { return description; }

 @Override
 public String toString() {
     String p = player == null ? "-" : player.getName() + " (" + player.getId() + ")";
     return String.format("[%s] %s - Team:%s Player:%s Type:%s Desc:%s", id, date, team.getName(), p, type, description);
 }
}
