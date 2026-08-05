package io.datajek.tennisplayerrest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @GetMapping("/welcome")
    public String sayHello() {
        return "Welcome to the Tennis Player API!";
    }

    @GetMapping
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable int id) {
        return playerService.getPlayerById(id);
    }

    @PostMapping
    public Player createPlayer(@RequestBody Player player) {
        return playerService.createPlayer(player);
    }

    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable int id, @RequestBody Player player) {
        return playerService.updatePlayer(id, player);
    }

    @PatchMapping("/{id}")
    public Player partialUpdatePlayer(@PathVariable int id, @RequestBody Map<String, Object> updates) {
        return playerService.patch(id, updates);
    }

    @PatchMapping("/{id}/titles")
    public void updateTitles(@PathVariable int id, @RequestBody int titles) {
        playerService.updateTitles(id, titles);
    }

    @DeleteMapping("/{id}")
    public String deletePlayer(@PathVariable int id) {
        playerService.deletePlayer(id);
        return "Player with id " + id + " deleted successfully";
    }
}