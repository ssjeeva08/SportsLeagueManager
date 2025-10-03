package Question;
//Standing.java
public class Standing {
 private final Team team;
 private int played = 0;
 private int won = 0;
 private int draw = 0;
 private int lost = 0;
 private int goalsFor = 0;
 private int goalsAgainst = 0;
 private int points = 0;

 public Standing(Team team) {
     this.team = team;
 }

 public synchronized void updateFromResult(int gf, int ga) {
     played++;
     goalsFor += gf;
     goalsAgainst += ga;
     if (gf > ga) { won++; points += 3; }
     else if (gf == ga) { draw++; points += 1; }
     else { lost++; }
 }

 public Team getTeam() { return team; }
 public int getPlayed() { return played; }
 public int getWon() { return won; }
 public int getDraw() { return draw; }
 public int getLost() { return lost; }
 public int getGoalsFor() { return goalsFor; }
 public int getGoalsAgainst() { return goalsAgainst; }
 public int getPoints() { return points; }
 public int getGoalDifference() { return goalsFor - goalsAgainst; }

 public void reset() {
     played = won = draw = lost = goalsFor = goalsAgainst = points = 0;
 }

 @Override
 public String toString() {
     return String.format("%s P:%d W:%d D:%d L:%d GF:%d GA:%d GD:%d Pts:%d",
         team.getName(), played, won, draw, lost, goalsFor, goalsAgainst, getGoalDifference(), points);
 }
}
