package com.example.player.repository;

import com.example.player.model.Player;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerRowMapper implements RowMapper<Player> {
    @Override
    public Player mapRow(ResultSet rs, int rowNum) throws SQLException {
        Player player = new Player();
        player.setPlayerId(rs.getInt("player_id"));
        player.setPlayerName(rs.getString("player_name"));
        player.setRole(rs.getString("role"));
        player.setJerseyNumber(rs.getInt("jersey_number"));
        return player;
    }
}
