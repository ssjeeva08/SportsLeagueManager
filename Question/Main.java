package Question;
//Main.java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
 private static final Scanner sc = new Scanner(System.in);
 private static final Map<String, Team> teams = new LinkedHashMap<>();
 private static final Map<String, Fixture> fixtures = new LinkedHashMap<>();
 private static final Map<String, Match> matches = new LinkedHashMap<>();
 private static final Map<String, Player> playersById = new LinkedHashMap<>();
 private static int teamCounter = 1, playerCounter = 1, fixtureCounter = 1, matchCounter = 1, discCounter = 1;

 private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

 public static void main(String[] args) {
     boolean running = true;
     while (running) {
         showMenu();
         String choice = sc.nextLine().trim();
         switch (choice) {
             case "1": addTeam(); break;
             case "2": addPlayer(); break;
             case "3": createFixture(); break;
             case "4": recordMatch(); break;
             case "5": updateResult(); break;
             case "6": viewStandings(); break;
             case "7": viewDisciplinaryLog(); break;
             case "8": viewFixtures(); break;
             case "0": running = false; System.out.println("Exiting..."); break;
             default: System.out.println("Invalid choice.");
         }
         System.out.println();
     }
     sc.close();
 }

 private static void showMenu() {
     System.out.println("=== Sports League Menu ===");
     System.out.println("1. Add Team");
     System.out.println("2. Add Player");
     System.out.println("3. Create Fixture");
     System.out.println("4. Record Match (create match object and add disciplinary/participants)");
     System.out.println("5. Update Result (record result & update standings)");
     System.out.println("6. View Standings");
     System.out.println("7. View Disciplinary Log");
     System.out.println("8. View Fixtures");
     System.out.println("0. Exit");
     System.out.print("Choose: ");
 }

 private static void addTeam() {
     System.out.print("Team name: ");
     String name = sc.nextLine().trim();
     if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }
     String id = "T" + (teamCounter++);
     Team t = new Team(id, name);
     teams.put(id, t);
     System.out.println("Added team: " + t);
 }

 private static void addPlayer() {
     if (teams.isEmpty()) { System.out.println("No teams exist. Create a team first."); return; }
     System.out.print("Player name: ");
     String name = sc.nextLine().trim();
     System.out.print("Position: ");
     String pos = sc.nextLine().trim();
     System.out.print("Age: ");
     int age;
     try { age = Integer.parseInt(sc.nextLine().trim()); }
     catch(Exception e) { System.out.println("Invalid age."); return; }

     System.out.println("Select team by ID:");
     teams.forEach((id, t) -> System.out.println(id + ": " + t.getName()));
     System.out.print("Team ID: ");
     String tid = sc.nextLine().trim();
     Team team = teams.get(tid);
     if (team == null) { System.out.println("Invalid team id."); return; }

     String pid = "P" + (playerCounter++);
     Player p = new Player(pid, name, pos, age);
     team.addPlayer(p);
     playersById.put(pid, p);
     System.out.println("Added player: " + p + " to team " + team.getName());
 }

 private static void createFixture() {
     if (teams.size() < 2) { System.out.println("Need at least two teams."); return; }
     System.out.println("Teams:");
     teams.forEach((id,t)-> System.out.println(id + ": " + t.getName()));
     System.out.print("Home team ID: ");
     String homeId = sc.nextLine().trim();
     System.out.print("Away team ID: ");
     String awayId = sc.nextLine().trim();
     Team home = teams.get(homeId);
     Team away = teams.get(awayId);
     if (home == null || away == null) { System.out.println("Invalid team ids."); return; }
     if (homeId.equals(awayId)) { System.out.println("Teams must be different."); return; }

     System.out.print("Date & time (yyyy-MM-dd HH:mm): ");
     String dtStr = sc.nextLine().trim();
     LocalDateTime dt;
     try { dt = LocalDateTime.parse(dtStr, dtf); } 
     catch(Exception e) { System.out.println("Invalid date format."); return; }

     // Business Rule: Fixtures must be scheduled without team clashes at the same time.
     boolean clash = fixtures.values().stream()
         .anyMatch(f -> f.getDatetime().equals(dt) && (f.involvesTeam(home) || f.involvesTeam(away)));
     if (clash) { System.out.println("Scheduling clash: one of the teams already has a fixture at that time."); return; }

     String fid = "F" + (fixtureCounter++);
     Fixture fx = new Fixture(fid, home, away, dt);
     fixtures.put(fid, fx);
     System.out.println("Created fixture: " + fx);
 }

 private static void recordMatch() {
     if (fixtures.isEmpty()) { System.out.println("No fixtures exist."); return; }
     System.out.println("Fixtures:");
     fixtures.forEach((id, f) -> System.out.println(id + ": " + f));
     System.out.print("Fixture ID to create match for: ");
     String fid = sc.nextLine().trim();
     Fixture fx = fixtures.get(fid);
     if (fx == null) { System.out.println("Invalid fixture id."); return; }
     if (fx.getMatch() != null) { System.out.println("Match already exists for fixture."); return; }

     String mid = "M" + (matchCounter++);
     Match m = new Match(mid, fx);
     fx.setMatch(m);
     matches.put(mid, m);
     System.out.println("Match created: " + m);

     // Allow adding participants (optional)
     System.out.print("Add participants? (y/n): ");
     String ans = sc.nextLine().trim();
     if (ans.equalsIgnoreCase("y")) {
         addParticipants(m);
     }

     // Add disciplinary items optionally
     System.out.print("Add disciplinary entries now? (y/n): ");
     ans = sc.nextLine().trim();
     if (ans.equalsIgnoreCase("y")) {
         addDisciplinaryToMatch(m);
     }
 }

 private static void addParticipants(Match m) {
     System.out.println("Add players from home team (" + m.getFixture().getHome().getName() + ")");
     listPlayers(m.getFixture().getHome());
     System.out.print("Comma separated player IDs (or empty): ");
     String line = sc.nextLine().trim();
     if (!line.isEmpty()) {
         String[] ids = line.split(",");
         for (String id : ids) {
             id = id.trim();
             Player p = playersById.get(id);
             if (p == null) { System.out.println("No player " + id); continue; }
             try { m.addParticipantForHome(p); } catch(Exception e) { System.out.println(e.getMessage()); }
         }
     }
     System.out.println("Add players from away team (" + m.getFixture().getAway().getName() + ")");
     listPlayers(m.getFixture().getAway());
     System.out.print("Comma separated player IDs (or empty): ");
     line = sc.nextLine().trim();
     if (!line.isEmpty()) {
         String[] ids = line.split(",");
         for (String id : ids) {
             id = id.trim();
             Player p = playersById.get(id);
             if (p == null) { System.out.println("No player " + id); continue; }
             try { m.addParticipantForAway(p); } catch(Exception e) { System.out.println(e.getMessage()); }
         }
     }
 }

 private static void addDisciplinaryToMatch(Match m) {
     System.out.print("Enter number of disciplinary records to add: ");
     int n;
     try { n = Integer.parseInt(sc.nextLine().trim()); } catch(Exception e) { System.out.println("Invalid num."); return; }
     for (int i = 0; i < n; i++) {
         System.out.print("Team ID (home/away): ");
         String tid = sc.nextLine().trim();
         Team team = teams.get(tid);
         if (team == null) { System.out.println("Invalid team id"); i--; continue; }
         System.out.print("Player ID (or blank if team-level): ");
         String pid = sc.nextLine().trim();
         Player p = pid.isEmpty() ? null : playersById.get(pid);
         if (pid.length() > 0 && p == null) { System.out.println("Invalid player id"); i--; continue; }
         System.out.print("Type (YELLOW/RED/PENALTY): ");
         String type = sc.nextLine().trim();
         System.out.print("Description: ");
         String desc = sc.nextLine().trim();
         String did = "D" + (discCounter++);
         DisciplinaryRecord rec = new DisciplinaryRecord(did, java.time.LocalDate.now(), team, p, type, desc);
         m.addDisciplinary(rec);
         System.out.println("Added disciplinary: " + rec);
     }
 }

 private static void updateResult() {
     if (matches.isEmpty()) { System.out.println("No matches exist."); return; }
     System.out.println("Matches:");
     matches.forEach((id, m) -> System.out.println(id + ": " + m));
     System.out.print("Match ID to record result for: ");
     String mid = sc.nextLine().trim();
     Match m = matches.get(mid);
     if (m == null) { System.out.println("Invalid match id"); return; }
     if (m.getResult() != null) { System.out.println("Result already recorded: " + m.getResult()); return; }
     System.out.print("Goals for home (" + m.getFixture().getHome().getName() + "): ");
     int gA, gB;
     try { gA = Integer.parseInt(sc.nextLine().trim()); } catch(Exception e) { System.out.println("Invalid number"); return; }
     System.out.print("Goals for away (" + m.getFixture().getAway().getName() + "): ");
     try { gB = Integer.parseInt(sc.nextLine().trim()); } catch(Exception e) { System.out.println("Invalid number"); return; }

     Result r = new Result(gA, gB);
     m.recordResult(r);
     System.out.println("Result recorded: " + r);
 }

 private static void viewStandings() {
     if (teams.isEmpty()) { System.out.println("No teams."); return; }
     List<Standing> list = new ArrayList<>();
     for (Team t : teams.values()) list.add(t.getStanding());
     // Sort by points desc, goal diff desc, goals for desc, team name asc
     list.sort(Comparator.comparingInt(Standing::getPoints).reversed()
         .thenComparingInt(Standing::getGoalDifference).reversed()
         .thenComparingInt(Standing::getGoalsFor).reversed()
         .thenComparing(s -> s.getTeam().getName()));
     System.out.println("=== Standings ===");
     int pos = 1;
     for (Standing s : list) {
         System.out.println(String.format("%d. %s", pos++, s.toString()));
     }
 }

 private static void viewDisciplinaryLog() {
     System.out.println("Disciplinary records by team:");
     for (Team t : teams.values()) {
         System.out.println("Team: " + t.getName());
         List<DisciplinaryRecord> logs = t.getDisciplinaryLog();
         if (logs.isEmpty()) System.out.println("  No records");
         else logs.forEach(r -> System.out.println("  " + r));
     }
 }

 private static void viewFixtures() {
     if (fixtures.isEmpty()) { System.out.println("No fixtures."); return; }
     fixtures.forEach((id, f) -> System.out.println(id + ": " + f));
 }

 private static void listPlayers(Team team) {
     System.out.println("Players for " + team.getName());
     team.getPlayers().forEach(p -> System.out.println(p.getId() + ": " + p.getName() + " pos:" + p.getPosition()));
 }
}
