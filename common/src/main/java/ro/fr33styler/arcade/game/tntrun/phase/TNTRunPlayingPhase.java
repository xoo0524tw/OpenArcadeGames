package ro.fr33styler.arcade.game.tntrun.phase;
import ro.fr33styler.arcade.engine.item.ItemBuilder;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;

public class TNTRunPlayingPhase implements Phase {

    private final TNTRunGame game;

    public TNTRunPlayingPhase(TNTRunGame game2) {
        this.game = game2;
    }

    public void start() {
        this.game.setElapsedSeconds(0);
        this.game.setGamers((TNTRunGamer[]) this.game.getGamers().toArray(new TNTRunGamer[this.game.getGamers().size()]));
        for (TNTRunGamer tNTRunGamer : this.game.getGamers()) {
            this.game.getAliveGamers().add(tNTRunGamer);
            tNTRunGamer.setDoubleJumpsRemaining(this.game.getSettings().getDoubleJumps());
            Player player = tNTRunGamer.toPlayer();
            player.setGameMode(GameMode.ADVENTURE);
            player.teleport(this.game.getMap().getSpawn());
            player.getInventory().setItem(0, new ItemBuilder(Material.FEATHER).setDisplayName(this.game.getMessages().getItemDoubleJump()).build());
        }
    }

    public void stop() {
        this.game.getGamers().updateSidebars(this.game.getMessages().getSidebarPlaying());
        this.game.getAliveGamers().clear();
        this.game.getCrumblingBlocks().clear();
        this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
    }

    public String getName() {
        return this.game.getManager().getMessages().getGamePhasePlaying();
    }

    public PhaseType getType() {
        return PhaseType.PLAYING;
    }

    public void onTick(long longVal) {
        if (!this.game.getCrumblingBlocks().isEmpty()) {
            this.game.getCrumblingBlocks().entrySet().removeIf(entry -> {
                if ((Integer) entry.getValue() > 0) {
                    entry.setValue((Integer) entry.getValue() - 1);
                    return false;
                } else {
                    Block block = (Block) entry.getKey();
                    Block block2 = block.getRelative(0, -1, 0);
                    this.game.getRollbackQueue().add(block.getState());
                    this.game.getRollbackQueue().add(block2.getState());
                    block.setType(Material.AIR);
                    block2.setType(Material.AIR);
                    return true;
                }
            });
        }
        if (longVal % 20L == 0L) {
            this.game.setElapsedSeconds(this.game.getElapsedSeconds() + 1);
            for (TNTRunGamer tNTRunGamer : this.game.getGamers()) {
                tNTRunGamer.tickPlaying();
            }
        }
    }
}
