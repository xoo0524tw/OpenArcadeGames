package ro.fr33styler.arcade.engine.game.ui;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;

public class GameMenu {

    private final List<InventoryMenu> list = new ArrayList<>();

    private static final int[] ARENA_SLOTS = new int[] { 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34 };

    private final AbstractGameManager manager;

    private final Supplier<List<Session>> sessionsSupplier;

    public GameMenu(AbstractGameManager manager2, Supplier<List<Session>> supplier) {
        this.manager = manager2;
        this.sessionsSupplier = supplier;
    }

    public void open(DefaultUser defaultUser) {
        if (!this.list.isEmpty()) {
            defaultUser.openMenu(this.list.get(0));
        }
    }

    private void reopenMenu(InventoryMenu inventoryMenu, HumanEntity humanEntity) {
        DefaultUser defaultUser = (DefaultUser) this.manager.getEngine().getUsers().a(humanEntity.getUniqueId());
        if (defaultUser == null) {
            humanEntity.closeInventory();
        } else {
            defaultUser.openMenu(inventoryMenu);
        }
    }

    private void linkPages(int index, InventoryMenu inventoryMenu, InventoryMenu inventoryMenu2) {
        Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("page") ? String.valueOf(index - 1) : null);
        inventoryMenu.setSlot(18, defaultUser -> defaultUser.openMenu(inventoryMenu2), new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasChangePageName().render(context)).build());
        Context context2 = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("page") ? String.valueOf(index) : null);
        inventoryMenu2.setSlot(26, defaultUser2 -> defaultUser2.openMenu(inventoryMenu), new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasChangePageName().render(context2)).build());
    }

    private void expandPages(int index) {
        if (index == 1) {
            this.list.add(new InventoryMenu(this.manager.getMessages().getJoinArenasName(), 45));
        }
        for (int index2 = this.list.size(); index2 < index; index2++) {
            int index3 = index2 + 1;
            Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("page") ? String.valueOf(index3) : null);
            InventoryMenu inventoryMenu = new InventoryMenu(this.manager.getMessages().getJoinArenasPageName().render(context), 45);
            if (!this.list.isEmpty()) {
                this.linkPages(index3, inventoryMenu, this.list.get(this.list.size() - 1));
            }
            this.list.add(inventoryMenu);
        }
    }

    private void shrinkPages(int index) {
        ArrayList<HumanEntity> list2 = new ArrayList<>();
        while (this.list.size() > index) {
            list2.addAll(this.list.remove(this.list.size() - 1).getInventory().getViewers());
        }
        InventoryMenu inventoryMenu = this.list.get(index - 1);
        if (index == 1) {
            inventoryMenu.setTitle(this.manager.getMessages().getJoinArenasName());
        }
        inventoryMenu.setSlot(17, null, null);
        for (HumanEntity humanEntity : list2) {
            this.reopenMenu(inventoryMenu, humanEntity);
        }
    }

    private void resizePages(int index) {
        if (index != this.list.size()) {
            if (index > this.list.size()) {
                this.expandPages(index);
            } else {
                this.shrinkPages(index);
            }
        }
    }

    public void update() {
        List<Session> list2 = this.sessionsSupplier.get();
        list2.removeIf(session -> session.getStatus().phaseType() != PhaseType.WAITING);
        list2.sort(Comparator.comparingInt(session2 -> session2.getStatus().players()));
        this.resizePages(Math.max(1, IntMath.divide(list2.size(), 21, RoundingMode.CEILING)));
        for (InventoryMenu inventoryMenu : this.list) {
            inventoryMenu.setSlot(40, defaultUser -> {
                InventoryMenu inventoryMenu2 = defaultUser.getMenu();
                if (inventoryMenu2 != null) {
                    defaultUser.openMenu(inventoryMenu2);
                }
            }, new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasGoBack()).build());
            for (int index = 0; index < 21; index++) {
                if (!list2.isEmpty()) {
                    this.setArenaButton(inventoryMenu, ARENA_SLOTS[index], (Session) list2.remove(list2.size() - 1));
                } else {
                    inventoryMenu.setSlot(ARENA_SLOTS[index], null, null);
                }
            }
        }
    }

    private void setArenaButton(InventoryMenu inventoryMenu, int index, Session session) {
        ItemBuilder itemBuilder = new ItemBuilder(ArcadeMaterial.FIREWORK_STAR);
        itemBuilder.setDisplayName(this.manager.getMessages().getJoinArenasArenaName().render(session));
        itemBuilder.setLore(TextRenderer.render(this.manager.getMessages().getJoinArenasArenaLore(), session));
        inventoryMenu.setSlot(index, defaultUser -> {
            Player player = defaultUser.toPlayer();
            player.closeInventory();
            Result result = session.canPlay(defaultUser);
            if (result.successful()) {
                session.addPlayer(defaultUser);
            } else {
                defaultUser.sendMessage(result.errorMessage());
            }
        }, itemBuilder.build());
    }
}
