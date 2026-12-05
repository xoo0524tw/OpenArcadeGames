package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartyAddFloorStep implements ClickSetupStep, RepeatableSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartyAddFloorStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to add the floors. You can ");
        defaultUser.sendMessage("§e  select a cube of floors to add them at once. ");
        defaultUser.sendMessage("§e  If you made a mistake click the red dye to reset!");
        defaultUser.sendMessage("§c  You need at least 25 floors but you can use images");
        defaultUser.sendMessage("§c  and skip this step. You can add multiple floors at");
        defaultUser.sendMessage("§c  once by stacking and selecting the whole cuboid");
    }

    public void b() {
        this.blockPartySetup.getMap().getFloors().clear();
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        this.blockPartySetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.blockPartySetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (this.blockPartySetup.getMap().getFloorZone().d() == cuboid.d() && this.blockPartySetup.getMap().getFloorZone().f() == cuboid.f()) {
                    for (int index = 0; index < cuboid.e(); index++) {
                        Block block3 = block.getWorld().getBlockAt(block.getX(), cuboid.b().getBlockY() + index, block.getZ());
                        Block block4 = block2.getWorld().getBlockAt(block2.getX(), cuboid.b().getBlockY() + index, block2.getZ());
                        BlockPartyFloorPattern blockPartyFloorPattern = BlockPartyFloorPattern.a(new Cuboid(block3, block4));
                        if (blockPartyFloorPattern == null) {
                            defaultUser.sendMessage("§cFloor at " + index + " couldn't be added! Make sure the floor is made of colored Terracotta!");
                        } else {
                            this.blockPartySetup.getMap().getFloors().add(blockPartyFloorPattern);
                        }
                    }
                    defaultUser.a((org.bukkit.block.Block) null);
                    defaultUser.b((org.bukkit.block.Block) null);
                    defaultUser.sendMessage("§eFloors added. §8(§b" + this.blockPartySetup.getMap().getFloors().size() + "§8)");
                } else {
                    defaultUser.sendMessage("§cThe length and width of the floor must be the same as the floor zone!");
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd floors").build());
        this.blockPartySetup.getHotbar().a(2, () -> {
            this.blockPartySetup.getMap().getFloors().clear();
            defaultUser.sendMessage("§eFloors have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset floors").build());
        this.blockPartySetup.getHotbar().a(3, () -> this.blockPartySetup.a(new BlockPartySetEndFloorStep(this.blockPartySetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§e§lGo to the next step").build());
    }
}
