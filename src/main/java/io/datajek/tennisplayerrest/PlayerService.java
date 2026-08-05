package io.datajek.tennisplayerrest;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Transactional
    public void updateTitles(int id, int titles) {

        playerRepository.findById(id)
                .orElseThrow(() ->
                        new PlayerNotFoundException(
                                "Player with id " + id + " not found"
                        ));

        playerRepository.updateTitles(id, titles);
    }

    public Player createPlayer(Player player) {
        player.setId(0);
        return playerRepository.save(player);
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player getPlayerById(int id) {
        return playerRepository.findById(id)
                .orElseThrow(() ->
                        new PlayerNotFoundException(
                                "Player with id " + id + " not found"
                        ));
    }

    public Player updatePlayer(int id, Player player) {

        Player existingPlayer = playerRepository.findById(id)
                .orElseThrow(() ->
                        new PlayerNotFoundException(
                                "Player with id " + id + " not found"
                        ));

        existingPlayer.setName(player.getName());
        existingPlayer.setNationality(player.getNationality());
        existingPlayer.setBirthDate(player.getBirthDate());
        existingPlayer.setTitles(player.getTitles());

        return playerRepository.save(existingPlayer);
    }

    public Player patch(int id, Map<String, Object> updates) {

        Player player = playerRepository.findById(id)
                .orElseThrow(() ->
                        new PlayerNotFoundException("Player with id " + id + " not found"));

        updates.forEach((key, value) -> {

            // Prevent updating the primary key
            if ("id".equals(key)) {
                return;
            }

            Field field = ReflectionUtils.findField(Player.class, key);

            if (field != null) {

                ReflectionUtils.makeAccessible(field);

                ReflectionUtils.setField(field, player, value);
            }
        });

        return playerRepository.save(player);
    }

    public void deletePlayer(int id) {

        if (!playerRepository.existsById(id)) {
            throw new PlayerNotFoundException(
                    "Player with id " + id + " not found"
            );
        }

        playerRepository.deleteById(id);
    }
}