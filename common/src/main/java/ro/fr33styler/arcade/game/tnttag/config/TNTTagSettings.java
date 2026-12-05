package ro.fr33styler.arcade.game.tnttag.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.compat.ConfiguredSkullSkin;

import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.FireworkEffect.Type;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class TNTTagSettings extends BaseGameSettings {
   @Setting("countdown")
   @BoundedInteger(min = 1)
   private int countdown = 50;
   @Setting("min-it-each-round")
   @BoundedInteger(min = 1)
   private int minItEachRound = 4;
   @Setting("max-it-each-round")
   @BoundedInteger(min = 1)
   private int maxItEachRound = 6;
   @BoundedInteger(min = 1)
   @Setting("deathmatch-at")
   private int deathmatchAt = 6;
   @Setting("it-hand")
   private Material itHand = Material.TNT;
   @Setting("it-head")
   private Material itHead = Material.TNT;
   @Setting("it-player-head-url")
   private ConfiguredSkullSkin itPlayerHeadUrl = new ConfiguredSkullSkin(
      "https://textures.minecraft.net/texture/f8e6bdfae6b71dd2a1578511f987d592c0bacb8c793c6abd058c7af5872dd41c",
      new SkinTexture(
         "ewogICJ0aW1lc3RhbXAiIDogMTc2OTI2NTQ1Mzg0OSwKICAicHJvZmlsZUlkIiA6ICJhYWMyZWNmMzJiNDI0NzE0YTQ5OWUzNTY0NDAwNjBjMiIsCiAgInByb2ZpbGVOYW1lIiA6ICJGb3hnaG9zdFgiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjhlNmJkZmFlNmI3MWRkMmExNTc4NTExZjk4N2Q1OTJjMGJhY2I4Yzc5M2M2YWJkMDU4YzdhZjU4NzJkZDQxYyIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
      )
   );
   @Setting("firework-type")
   private Type fireworkType = Type.BURST;
   @Setting("firework-colors")
   private Color[] fireworkColors = new Color[]{Color.ORANGE, Color.BLUE};
   @Setting("firework-power")
   @BoundedInteger(min = 0, max = 127)
   private int fireworkPower = 1;
   @Setting("auto-detonate")
   private boolean autoDetonate = true;
   @Setting("custom-knock-back")
   private boolean customKnockBack = true;
   @Setting("custom-knock-back-multiplier")
   private double customKnockBackMultiplier = 0.5;
   @Setting("explode-radius")
   private int explodeRadius = 9;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1NTkxNTQyODQ2MjYsInByb2ZpbGVJZCI6ImIwZDRiMjhiYzFkNzQ4ODlhZjBlODY2MWNlZTk2YWFiIiwicHJvZmlsZU5hbWUiOiJ4RmFpaUxlUiIsInNpZ25hdHVyZVJlcXVpcmVkIjp0cnVlLCJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjMwNjIxZjZlZDc2MDRjNjI3MDZjODFkY2NlZjk3Mjg3Y2NmYTgwOTFlNjlkZjJmZjM1MDBlMDkyYTdiOTAxZSJ9fX0=",
      "DzUYP0tirMAl+af7ToaiR/L+l1xi2QDd3Ob7jqhZyk7JSh9K7xlZRtcsqiyuRprwXpfR+XU5ss1b+ddvMkMso2Z0Sn+dEzz8FZLh55AFjxk3Wvs3Qdgp5Po4I1UnCy+Gt2KEFJARefN/PUH7A0KxFNlivsvA+UHliHwbDy/Rmwm5n1eyKSom15Q+TvqMfO5iFAeh+4rDisUpcejpbrPKjdv3B6gnwDlHQT++lP8lu2sLOfWdggO/HXec9oZv9hBmwYoLYst6klt8+m9NqdGF0XIxo3KKIdctoAZ2/GA/C+IwIFvBBebAlrfe3+lvpVtnCaJs+YRDW5mxoeWjklLVxQhYjVAyZ5XKM3fJ+Qg7MhHQrBQJFB27ZlWtpHe07D0ydEpy6xhqtEkHeyr5gXnaaNclS/R6aO2BMaKPXsiYbcsGrM647uHqpyAohJ6xN0laqw8mYCEvTYkByFshjOISFSYh9cowZ0GO/k6p6i3gvGUTejTjALQa7R1qb6cbu3ddLHBg6iaGlLXuZQ3AlfeI4OnSf4J1x3vlmYvFZs3yjivXWXJT/aOmkFad3dZVv659AePt5U9LyP5RiBQSVNERsGZsCZpsxKpja5bb27Bsys7G9gIt32oT66/qs3kg0MmadngtWxWUb4BWhBreg5seVGJfq1LoQAZrtkQIdEvSPBg="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public TNTTagSettings() {
      this.getCommandsAllowed().add("tnttag");
      this.getCommandsAllowed().add("tg");
   }

   public int getCountdown() {
      return this.countdown;
   }

   public int getMinItEachRound() {
      return this.minItEachRound;
   }

   public int getMaxItEachRound() {
      return this.maxItEachRound;
   }

   public int getDeathmatchAt() {
      return this.deathmatchAt;
   }

   public Material getItHand() {
      return this.itHand;
   }

   public Material getItHead() {
      return this.itHead;
   }

   public ConfiguredSkullSkin getItPlayerHeadUrl() {
      return this.itPlayerHeadUrl;
   }

   public Type getFireworkType() {
      return this.fireworkType;
   }

   public Color[] getFireworkColors() {
      return this.fireworkColors;
   }

   public int getFireworkPower() {
      return this.fireworkPower;
   }

   public boolean isAutoDetonate() {
      return this.autoDetonate;
   }

   public boolean isCustomKnockBack() {
      return this.customKnockBack;
   }

   public double getCustomKnockBackMultiplier() {
      return this.customKnockBackMultiplier;
   }

   public int getExplodeRadius() {
      return this.explodeRadius;
   }

   @Override
   public SkinTexture getNpcSkin() {
      return this.npcSkin;
   }

   @Override
   public NpcEquipment getNpcEquipment() {
      return this.npcEquipment;
   }
}
