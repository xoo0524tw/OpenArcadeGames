package ro.fr33styler.arcade.platform.config;

/** Version-specific names of the same configuration properties. */
public final class VariantSettings {
    private VariantSettings() {}
    public static int getEngineUpdateLeaderboardCacheInSeconds(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.i(); }
    public static boolean getEnginePermissionOnJoinCommand(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.e(); }
    public static boolean getEnginePermissionOnMapSelector(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.f(); }
    public static ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod getEngineLeaderboardDefaultPosition(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.g(); }
    public static boolean getEngineLeaderboardWithPapiSupport(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.h(); }
    public static boolean getEngineLeaderboardViewerPosition(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.k(); }
    public static int getQuakeShotCooldown(ro.fr33styler.arcade.game.quake.config.QuakeSettings settings) { return settings.p(); }
    public static int getQuakeKillsToWin(ro.fr33styler.arcade.game.quake.config.QuakeSettings settings) { return settings.t(); }
    public static int getTNTRunRemovalDelayInTicks(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.r(); }
    public static int getTNTRunDoubleJumps(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.o(); }
    public static int getTNTRunSafeDuration(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.p(); }
    public static int getTNTTagCountdown(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.o(); }
    public static int getTNTTagDeathmatchAt(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.r(); }
    public static int getTNTTagMinItEachRound(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.p(); }
    public static int getTNTTagMaxItEachRound(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.q(); }
}
