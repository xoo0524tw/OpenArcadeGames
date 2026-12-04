package ro.fr33styler.arcade.platform.config;

/** Version-specific names of the same configuration properties. */
public final class VariantSettings {
    private VariantSettings() {}
    public static int getEngineUpdateLeaderboardCacheInSeconds(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.g(); }
    public static boolean getEnginePermissionOnJoinCommand(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.c(); }
    public static boolean getEnginePermissionOnMapSelector(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.d(); }
    public static ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod getEngineLeaderboardDefaultPosition(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.e(); }
    public static boolean getEngineLeaderboardWithPapiSupport(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.f(); }
    public static boolean getEngineLeaderboardViewerPosition(ro.fr33styler.arcade.engine.config.EngineSettings settings) { return settings.i(); }
    public static int getQuakeShotCooldown(ro.fr33styler.arcade.game.quake.config.QuakeSettings settings) { return settings.q(); }
    public static int getQuakeKillsToWin(ro.fr33styler.arcade.game.quake.config.QuakeSettings settings) { return settings.u(); }
    public static int getTNTRunRemovalDelayInTicks(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.s(); }
    public static int getTNTRunDoubleJumps(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.p(); }
    public static int getTNTRunSafeDuration(ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings settings) { return settings.q(); }
    public static int getTNTTagCountdown(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.p(); }
    public static int getTNTTagDeathmatchAt(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.s(); }
    public static int getTNTTagMinItEachRound(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.q(); }
    public static int getTNTTagMaxItEachRound(ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings settings) { return settings.r(); }
}
