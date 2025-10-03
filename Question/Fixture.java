package Question;
//Fixture.java
import java.time.LocalDateTime;

public class Fixture {
 private final String id;
 private final Team home;
 private final Team away;
 private final LocalDateTime datetime;
 private Match match; // assigned after playing

 public Fixture(String id, Team home, Team away, LocalDateTime dt) {
     if (home.getId().equals(away.getId())) throw new IllegalArgumentException("Teams must be different");
     this.id = id;
     this.home = home;
     this.away = away;
     this.datetime = dt;
 }

 public String getId() { return id; }
 public Team getHome() { return home; }
 public Team getAway() { return away; }
 public LocalDateTime getDatetime() { return datetime; }

 public Match getMatch() { return match; }
 public void setMatch(Match m) { this.match = m; }

 public boolean involvesTeam(Team t) {
     return home.getId().equals(t.getId()) || away.getId().equals(t.getId());
 }

 @Override
 public String toString() {
     String played = (match != null && match.getResult() != null) ? (" [Result: " + match.getResult() + "]") : "";
     return String.format("Fixture %s: %s vs %s at %s%s", id, home.getName(), away.getName(), datetime.toString(), played);
 }
}
