package Question;
import java.util.*;

public class Team {
 private final String id;
 private String name;
 private final List<Player> players = new ArrayList<>();
 private final List<DisciplinaryRecord> disciplinaryLog = new ArrayList<>();
 private final Standing standing;

 public Team(String id, String name) {
     this.id = id;
     this.name = name;
     this.standing = new Standing(this);
 }

 public String getId() { return id; }
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }

 public List<Player> getPlayers() { return Collections.unmodifiableList(players); }
 public void addPlayer(Player p) {
     if (p == null) throw new IllegalArgumentException("Player null");
     p.setTeam(this);
     players.add(p);
 }

 public Optional<Player> getPlayerById(String pid) {
     return players.stream().filter(p -> p.getId().equals(pid)).findFirst();
 }

 public Standing getStanding() { return standing; }

 public void addDisciplinary(DisciplinaryRecord rec) {
     disciplinaryLog.add(rec);
 }

 public List<DisciplinaryRecord> getDisciplinaryLog() {
     return Collections.unmodifiableList(disciplinaryLog);
 }

 @Override
 public String toString() {
     return String.format("%s (%s)", name, id);
 }
}
