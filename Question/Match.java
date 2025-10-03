package Question;
//Match.java
import java.util.*;

public class Match {
 private final String id;
 private final Fixture fixture;
 private Result result;
 private final List<Player> participantsA = new ArrayList<>();
 private final List<Player> participantsB = new ArrayList<>();
 private final List<DisciplinaryRecord> disciplinary = new ArrayList<>();

 public Match(String id, Fixture fixture) {
     this.id = id;
     this.fixture = fixture;
 }

 public String getId() { return id; }
 public Fixture getFixture() { return fixture; }
 public Result getResult() { return result; }
 public List<DisciplinaryRecord> getDisciplinary() { return Collections.unmodifiableList(disciplinary); }

 public void addParticipantForHome(Player p) {
     if (!fixture.getHome().getPlayers().contains(p)) throw new IllegalArgumentException("Player not in home team");
     participantsA.add(p);
 }
 public void addParticipantForAway(Player p) {
     if (!fixture.getAway().getPlayers().contains(p)) throw new IllegalArgumentException("Player not in away team");
     participantsB.add(p);
 }

 public void addDisciplinary(DisciplinaryRecord rec) {
     disciplinary.add(rec);
     rec.getTeam().addDisciplinary(rec);
 }

 /**
  * Record result and update team standings immediately
  */
 public void recordResult(Result r) {
     if (r == null) throw new IllegalArgumentException("Result null");
     if (this.result != null) throw new IllegalStateException("Result already recorded");
     this.result = r;
     // update standings
     fixture.getHome().getStanding().updateFromResult(r.getGoalsA(), r.getGoalsB());
     fixture.getAway().getStanding().updateFromResult(r.getGoalsB(), r.getGoalsA());
 }

 @Override
 public String toString() {
     String res = (result == null) ? "Not played" : result.toString();
     return String.format("Match %s: %s vs %s -> %s", id, fixture.getHome().getName(), fixture.getAway().getName(), res);
 }
}
