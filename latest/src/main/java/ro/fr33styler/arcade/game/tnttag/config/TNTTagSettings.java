package ro.fr33styler.arcade.game.tnttag.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.FireworkEffect.Type;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class TNTTagSettings extends BaseGameSettings {
   @Setting("countdown")
   @BoundedInteger(min = 1)
   private int b = 50;
   @Setting("min-it-each-round")
   @BoundedInteger(min = 1)
   private int c = 4;
   @Setting("max-it-each-round")
   @BoundedInteger(min = 1)
   private int d = 6;
   @BoundedInteger(min = 1)
   @Setting("deathmatch-at")
   private int e = 6;
   @Setting("it-hand")
   private Material f = Material.TNT;
   @Setting("it-head")
   private Material g = Material.TNT;
   @Setting("it-player-head-url")
   private String h = "https://textures.minecraft.net/texture/f8e6bdfae6b71dd2a1578511f987d592c0bacb8c793c6abd058c7af5872dd41c";
   @Setting("firework-type")
   private Type i = Type.BURST;
   @Setting("firework-colors")
   private Color[] j = new Color[]{Color.ORANGE, Color.BLUE};
   @Setting("firework-power")
   @BoundedInteger(min = 0, max = 127)
   private int k = 1;
   @Setting("auto-detonate")
   private boolean l = true;
   @Setting("custom-knock-back")
   private boolean m = true;
   @Setting("custom-knock-back-multiplier")
   private double n = 0.5;
   @Setting("explode-radius")
   private int o = 9;
   @Setting("npc-skin")
   private SkinTexture p = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1NTkxNTQyODQ2MjYsInByb2ZpbGVJZCI6ImIwZDRiMjhiYzFkNzQ4ODlhZjBlODY2MWNlZTk2YWFiIiwicHJvZmlsZU5hbWUiOiJ4RmFpaUxlUiIsInNpZ25hdHVyZVJlcXVpcmVkIjp0cnVlLCJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjMwNjIxZjZlZDc2MDRjNjI3MDZjODFkY2NlZjk3Mjg3Y2NmYTgwOTFlNjlkZjJmZjM1MDBlMDkyYTdiOTAxZSJ9fX0=",
      "DzUYP0tirMAl+af7ToaiR/L+l1xi2QDd3Ob7jqhZyk7JSh9K7xlZRtcsqiyuRprwXpfR+XU5ss1b+ddvMkMso2Z0Sn+dEzz8FZLh55AFjxk3Wvs3Qdgp5Po4I1UnCy+Gt2KEFJARefN/PUH7A0KxFNlivsvA+UHliHwbDy/Rmwm5n1eyKSom15Q+TvqMfO5iFAeh+4rDisUpcejpbrPKjdv3B6gnwDlHQT++lP8lu2sLOfWdggO/HXec9oZv9hBmwYoLYst6klt8+m9NqdGF0XIxo3KKIdctoAZ2/GA/C+IwIFvBBebAlrfe3+lvpVtnCaJs+YRDW5mxoeWjklLVxQhYjVAyZ5XKM3fJ+Qg7MhHQrBQJFB27ZlWtpHe07D0ydEpy6xhqtEkHeyr5gXnaaNclS/R6aO2BMaKPXsiYbcsGrM647uHqpyAohJ6xN0laqw8mYCEvTYkByFshjOISFSYh9cowZ0GO/k6p6i3gvGUTejTjALQa7R1qb6cbu3ddLHBg6iaGlLXuZQ3AlfeI4OnSf4J1x3vlmYvFZs3yjivXWXJT/aOmkFad3dZVv659AePt5U9LyP5RiBQSVNERsGZsCZpsxKpja5bb27Bsys7G9gIt32oT66/qs3kg0MmadngtWxWUb4BWhBreg5seVGJfq1LoQAZrtkQIdEvSPBg="
   );
   @Setting("npc-equipment")
   private NpcEquipment q = new NpcEquipment();

   public TNTTagSettings() {
      this.l().add("tnttag");
      this.l().add("tg");
   }

   public int o() {
      return this.b;
   }

   public int p() {
      return this.c;
   }

   public int q() {
      return this.d;
   }

   public int r() {
      return this.e;
   }

   public Material s() {
      return this.f;
   }

   public Material t() {
      return this.g;
   }

   public String u() {
      return this.h;
   }

   public Type v() {
      return this.i;
   }

   public Color[] w() {
      return this.j;
   }

   public int x() {
      return this.k;
   }

   public boolean y() {
      return this.l;
   }

   public boolean z() {
      return this.m;
   }

   public double A() {
      return this.n;
   }

   public int B() {
      return this.o;
   }

   @Override
   public SkinTexture m() {
      return this.p;
   }

   @Override
   public NpcEquipment n() {
      return this.q;
   }
}
