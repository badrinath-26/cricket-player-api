package com.example.player.controller;

import com.example.player.model.Player;
import com.example.player.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/player")  // Changed from /players to /player
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    // GET: Get all players
    @GetMapping
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    // GET: Get player by ID
    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable int id) {
        return playerService.getPlayerById(id);
    }

    // POST: Add new player
    @PostMapping
    public String addPlayer(@RequestBody Player player) {
        playerService.addPlayer(player);
        return "Player added successfully";
    }

    // PUT: Update player by ID
    @PutMapping("/{id}")
    public String updatePlayer(@PathVariable int id, @RequestBody Player player) {
        playerService.updatePlayer(id, player);
        return "Player updated successfully";
    }

    // DELETE: Delete player by ID
    @DeleteMapping("/{id}")
    public String deletePlayer(@PathVariable int id) {
        playerService.deletePlayer(id);
        return "Player deleted successfully";
    }
}
