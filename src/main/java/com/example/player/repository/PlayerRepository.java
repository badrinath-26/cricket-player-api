package com.example.player.repository;

import com.example.player.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PlayerRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Player> getAllPlayers() {
        String sql = "SELECT * FROM TEAM";
        return jdbcTemplate.query(sql, new PlayerRowMapper());
    }

    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM TEAM WHERE player_id = ?";
        return jdbcTemplate.queryForObject(sql, new PlayerRowMapper(), id);
    }

    public void addPlayer(Player player) {
        String sql = "INSERT INTO TEAM (player_name, role, jersey_number) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, player.getPlayerName(), player.getRole(), player.getJerseyNumber());
    }

    public void updatePlayer(int id, Player player) {
        String sql = "UPDATE TEAM SET player_name = ?, role = ?, jersey_number = ? WHERE player_id = ?";
        jdbcTemplate.update(sql, player.getPlayerName(), player.getRole(), player.getJerseyNumber(), id);
    }

    public void deletePlayer(int id) {
        String sql = "DELETE FROM TEAM WHERE player_id = ?";
        jdbcTemplate.update(sql, id);
    }
}
