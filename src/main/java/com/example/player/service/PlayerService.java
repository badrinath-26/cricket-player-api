package com.example.player.service;

import com.example.player.model.Player;
import com.example.player.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository repository;

    public List<Player> getAllPlayers() {
        return repository.getAllPlayers();
    }

    public Player getPlayerById(int id) {
        try {
            return repository.getPlayerById(id);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("Player with ID " + id + " not found.");
            return null;
        }
    }

    public void addPlayer(Player player) {
        repository.addPlayer(player);
    }

    public void updatePlayer(int id, Player player) {
        try {
            repository.getPlayerById(id); // check existence
            repository.updatePlayer(id, player); // update if found
        } catch (EmptyResultDataAccessException e) {
            System.out.println("Cannot update. Player with ID " + id + " not found.");
        } catch (Exception e) {
            System.out.println("Error while updating player: " + e.getMessage());
        }
    }

    public void deletePlayer(int id) {
        try {
            repository.getPlayerById(id); // check existence
            repository.deletePlayer(id);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("Cannot delete. Player with ID " + id + " not found.");
        } catch (Exception e) {
            System.out.println("Error while deleting player: " + e.getMessage());
        }
    }
}
