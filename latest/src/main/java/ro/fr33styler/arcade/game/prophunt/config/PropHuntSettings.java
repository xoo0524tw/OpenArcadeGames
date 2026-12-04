package ro.fr33styler.arcade.game.prophunt.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import org.bukkit.Material;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class PropHuntSettings extends BaseGameSettings {
   @BoundedInteger(min = 1)
   @Setting("grace-period")
   private int b = 20;
   @BoundedInteger(min = 1)
   @Setting("ability-cooldown")
   private int c = 20;
   @Setting("stun-duration")
   @BoundedInteger(min = 1)
   private int d = 4;
   @Setting("stun-duration")
   @BoundedInteger(min = 1)
   private int e = 8;
   @BoundedInteger(min = 0)
   @Setting("prop-tool-custom-model-data")
   private int f = 0;
   @BoundedInteger(min = 0)
   @Setting("prop-block-custom-model-data")
   private int g = 0;
   @Setting("hide-seeker-name-tag")
   private boolean h = false;
   @Setting("give-bow")
   private boolean i = true;
   @Setting("give-seeker-tool")
   private boolean j = true;
   @BoundedInteger(min = 20)
   @Setting("time-duration")
   private int k = 600;
   @Setting("spectate-on-death")
   private boolean l = false;
   @Setting("tools-material")
   private Material[] m = new Material[]{
      Material.IRON_SWORD,
      Material.DIAMOND_SWORD,
      Material.IRON_PICKAXE,
      Material.DIAMOND_PICKAXE,
      Material.IRON_AXE,
      Material.DIAMOND_AXE,
      Material.IRON_HOE,
      Material.DIAMOND_HOE,
      Material.STICK
   };
   @Setting("blocks-material")
   private Material[] n = new Material[]{
      Material.TNT,
      Material.FURNACE,
      Material.BOOKSHELF,
      Material.COAL_ORE,
      Material.OAK_LOG,
      Material.OAK_PLANKS,
      Material.JUNGLE_LOG,
      Material.JUNGLE_PLANKS,
      Material.DARK_OAK_LOG,
      Material.DARK_OAK_PLANKS,
      Material.NOTE_BLOCK,
      Material.HAY_BLOCK,
      Material.EMERALD_BLOCK,
      Material.CRAFTING_TABLE,
      Material.ENCHANTING_TABLE
   };
   @Setting("npc-skin")
   private SkinTexture o = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1ODUxNzM0NzM2MzUsInByb2ZpbGVJZCI6ImMxYWYxODI5MDYwZTQ0OGRhNjYwOWRmZGM2OGEzOWE4IiwicHJvZmlsZU5hbWUiOiJCQVJLeDQiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2MxMjAyNmU5OTRhYzI5NTBiODMwYTQxZTY5NTQzOTNmMmQ4YzFkY2E4YzU2ZWU1MWIyZDE1M2FkODYyZjVkNTIifX19",
      "W4H9H8ibiYumltADjAo/dNvu8rlKcrNRPXCQmhAiOTHkn8lR/DUnvyHhg89K943RhcG9VSmIFu23qcdXuKkYagVF/1VAES23lBNW3OeT28lBrMffjMK4Bwx2PJGcArFoRP06k3Pdd4ZIV5y7HdmY/xIEXV/vLp1jEtHMeCLildi1KNAONPUDbbHn1u0Yf7JMYBBiGutOznKnG+wq7P/qS7jW4GgQUaNS9gWG1sHZwVG0lj3siDB1bYVFSZ1lJfxqucoumLjpWXMIKbmuz/iE2P6UmPYIDE2y/BHQNEv+3i4+uXKCoxzsHZOc/fwi9waSeBA0DzAY6x3CUfrvAGZtZMVODkNLHnm722SUpMhF9zBI5WK+udIZEU3Hx6VSHBKMeYUpFuwSgLY0qjEZTqzkxLYw7cPd0EvlftSRRWiGCSwTMq2qRyWYrHk0Yrs78xA+TIH1JLNKtoYwuPXJElzTe5AE4Atxe0QDHP6bdQ9OQGgQgK+6n/S6Vg/lKRZvh+pnP/CnkDOLkiohmrNGbJTcK0Pl1bxswcHfq96Z5zHrwK8CyHqKwbF0R2tvps23IBp3Jm0CA4+1LuOnt/pu0h/wGVEqo4Pa9UfWX859TYSogno1tWcBH6XhDkBT3kFeCbyKgoT7tzBJi8J29wRx+x+aDOL8pvOFSDQP+EEpapRUodM="
   );
   @Setting("npc-equipment")
   private NpcEquipment p = new NpcEquipment();

   public PropHuntSettings() {
      this.l().add("prophunt");
      this.l().add("ph");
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

   public int s() {
      return this.f;
   }

   public int t() {
      return this.g;
   }

   public boolean u() {
      return this.h;
   }

   public boolean v() {
      return this.i;
   }

   public boolean w() {
      return this.j;
   }

   public int x() {
      return this.k;
   }

   public boolean y() {
      return this.l;
   }

   public Material[] z() {
      return this.m;
   }

   public Material[] A() {
      return this.n;
   }

   @Override
   public SkinTexture m() {
      return this.o;
   }

   @Override
   public NpcEquipment n() {
      return this.p;
   }
}
