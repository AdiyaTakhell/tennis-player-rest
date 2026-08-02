package io.datajek.tennisplayerrest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @GetMapping("/welcome")
    public String sayHello() {
        return "Welcome to the Tennis Player API!";
    }

    @GetMapping("/players")
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    @GetMapping("/players/{id}")
    public Player getPlayerById(@PathVariable int id) {

        Player player = playerService.getPlayerById(id);

        if (player != null) {
            return player;
        }

        throw new RuntimeException("Player with id " + id + " not found");
    }

    @PostMapping("/players")
    public Player createPlayer(@RequestBody Player player) {
        return playerService.createPlayer(player);
    }

    @PutMapping("/players/{id}")
    public Player updatePlayer(@PathVariable int id,
                               @RequestBody Player player) {

        Player updatedPlayer = playerService.updatePlayer(id, player);

        if (updatedPlayer != null) {
            return updatedPlayer;
        }

        throw new RuntimeException("Player with id " + id + " not found");
    }

    @PatchMapping("/players/{id}")
    public Player partialUpdatePlayer(@PathVariable int id,
                                      @RequestBody Map<String, Object> updates) {

        return playerService.patch(id, updates);
    }

    @PatchMapping("/players/{id}/titles")
    public void updateTitles(@PathVariable int id,
                             @RequestBody int titles) {

        playerService.updateTitles(id, titles);
    }

    @DeleteMapping("/players/{id}")
    public String deletePlayer(@PathVariable int id) {

        Player player = playerService.getPlayerById(id);

        if (player != null) {
            playerService.deletePlayer(id);
            return "Player with id " + id + " deleted successfully";
        }

        throw new RuntimeException("Player with id " + id + " not found");
    }
}