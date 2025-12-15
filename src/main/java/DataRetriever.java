import java.util.List;

public class DataRetriever {
    Team findTeamById(Integer id) {
        throw new RuntimeException("Not supported");
    }

    List<Player> findPlayers(int page, int size) {
        throw new RuntimeException("Not supported");
    }

    List<Player> createPlayers(List<Player> newPlayers) {
        throw new RuntimeException("Not supported");
    }

    Team saveTeam(Team teamToSave) {
        throw new RuntimeException("Not supported");
    }

    List<Team> findTeamsByPlayerName(String playerName) {
        throw new RuntimeException("Not supported");
    }

    List<Player> findPlayersByCriteria(String playerName,
                                       PlayerPositionEnum position, String teamName,
                                       ContinentEnum continent, int page, int size) {
        throw new RuntimeException("Not supported");
    }
}
