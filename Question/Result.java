package Question;
//Result.java
public class Result {
 private final int goalsA;
 private final int goalsB;
 private final boolean played;

 public Result(int goalsA, int goalsB) {
     this.goalsA = goalsA;
     this.goalsB = goalsB;
     this.played = true;
 }

 public int getGoalsA() { return goalsA; }
 public int getGoalsB() { return goalsB; }
 public boolean isPlayed() { return played; }

 public String getWinner() {
     if (!played) return "N/A";
     if (goalsA > goalsB) return "A";
     if (goalsB > goalsA) return "B";
     return "DRAW";
 }

 @Override
 public String toString() {
     return String.format("%d - %d", goalsA, goalsB);
 }
}
