package ro.fr33styler.arcade.engine.leaderboard.display;

import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.lang.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardEntry;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.support.text.Strings;

public class LeaderboardDisplay implements Context, Viewable {

    private LeaderboardPeriod leaderboardPeriod;

    private LeaderboardSource leaderboardSource;

    private int viewerRank;

    private LeaderboardEntry leaderboardEntry;

    private final Player player;

    private final Hologram hologram;

    private final LeaderboardGroup leaderboardGroup;

    public LeaderboardDisplay(Player player2, LeaderboardGroup leaderboardGroup2) {
        this.player = player2;
        this.leaderboardGroup = leaderboardGroup2;
        this.hologram = new Hologram(leaderboardGroup2.getLocation());
        this.leaderboardPeriod = leaderboardGroup2.getEngine().getSettings().getLeaderboardDefaultPosition();
        this.leaderboardSource = (LeaderboardSource) Iterables.getFirst(leaderboardGroup2.getMap().values(), null);
        this.refreshViewerPosition();
    }

    public LeaderboardGroup getLeaderboardGroup() {
        return this.leaderboardGroup;
    }

    public LeaderboardPeriod getLeaderboardPeriod() {
        return this.leaderboardPeriod;
    }

    public void setLeaderboardPeriod(LeaderboardPeriod leaderboardPeriod2) {
        this.leaderboardPeriod = leaderboardPeriod2;
        this.refreshViewerPosition();
    }

    public void setMode(String text) {
        this.leaderboardSource = (LeaderboardSource) this.leaderboardGroup.getMap().get(text);
        this.refreshViewerPosition();
    }

    public boolean hasEntityId(int index) {
        return this.hologram.hasEntityId(index);
    }

    public Location getLocation() {
        return this.hologram.getLocation();
    }

    public Set<UUID> getSet() {
        return this.hologram.getSet();
    }

    public void setVisible(Player player2, boolean flag) {
        this.hologram.setVisible(player2, flag);
    }

    public Boolean getCondition(String text) {
        return switch(text) {
            case "LIFETIME" ->
                this.leaderboardPeriod == LeaderboardPeriod.LIFETIME;
            case "MONTHLY" ->
                this.leaderboardPeriod == LeaderboardPeriod.MONTHLY;
            case "WEEKLY" ->
                this.leaderboardPeriod == LeaderboardPeriod.WEEKLY;
            case "IN_TOP" ->
                this.leaderboardEntry == null;
            default ->
                null;
        };
    }

    public String getVariable(String text) {
        if (text.startsWith("position_")) {
            boolean flag = text.endsWith("_score");
            int index = NumberUtils.toInt(text.substring(9, text.length() - (flag ? 6 : 0))) - 1;
            LeaderboardEntry[] leaderboardEntrys = this.leaderboardSource.getTopEntries(this.leaderboardPeriod);
            if (index < 0 || index >= leaderboardEntrys.length) {
                return null;
            } else {
                return flag ? Strings.groupDigits(leaderboardEntrys[index].score(), 3) : this.formatPlayerName(leaderboardEntrys[index].name());
            }
        } else {
            return switch(text) {
                case "type" ->
                    this.leaderboardSource.getSourceTitle();
                case "mode" ->
                    this.leaderboardSource.getModeTitle();
                case "time" ->
                    this.leaderboardPeriod.getDisplayName(this.getLeaderboardGroup().getEngine().getMessages());
                case "viewer_rank" ->
                    this.leaderboardEntry == null ? null : Strings.groupDigits(this.viewerRank, 3);
                case "viewer_name" ->
                    this.leaderboardEntry == null ? null : this.formatPlayerName(this.leaderboardEntry.name());
                case "viewer_score" ->
                    this.leaderboardEntry == null ? null : Strings.groupDigits(this.leaderboardEntry.score(), 3);
                default ->
                    null;
            };
        }
    }

    private String formatPlayerName(String text) {
        DefaultEngine defaultEngine = this.leaderboardGroup.getEngine();
        if (defaultEngine.getSettings().isLeaderboardWithPapiSupport() && defaultEngine.hasPlaceholderResolver()) {
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(text);
            String text2 = defaultEngine.getMessages().getLeaderboardNamePapiFormat();
            return Strings.translateHexColors(defaultEngine.getPlaceholderResolver().resolve(offlinePlayer, text2.replace("%name%", text)));
        } else {
            return text;
        }
    }

    public void refreshViewerPosition() {
        this.viewerRank = 0;
        this.leaderboardEntry = null;
        if (this.leaderboardSource != null && this.getLeaderboardGroup().getEngine().getSettings().isLeaderboardViewerPosition()) {
            this.leaderboardSource.fetchPlayerRank(this.player, this.leaderboardPeriod, (leaderboardEntry2, integer) -> {
                if (integer > 10) {
                    this.viewerRank = integer;
                    this.leaderboardEntry = leaderboardEntry2;
                }
            });
        }
    }

    public void render(ServerPlatform serverPlatform, List<Text> list) {
        if (this.leaderboardSource == null) {
            this.hologram.setLines(serverPlatform, new String[] { ChatColor.RED + "No modes found!" });
        } else {
            this.hologram.setLines(serverPlatform, TextRenderer.render(list, this));
        }
    }
}
