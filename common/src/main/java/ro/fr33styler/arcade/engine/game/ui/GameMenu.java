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

    private static final int[] b = new int[] { 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34 };

    private final AbstractGameManager manager;

    private final Supplier<List<Session>> d;

    public GameMenu(AbstractGameManager manager2, Supplier<List<Session>> supplier) {
        this.manager = manager2;
        this.d = supplier;
    }

    public void a(DefaultUser defaultUser) {
        if (!this.list.isEmpty()) {
            defaultUser.a(this.list.get(0));
        }
    }

    private void a(InventoryMenu inventoryMenu, HumanEntity humanEntity) {
        DefaultUser defaultUser = (DefaultUser) this.manager.getEngine().getUsers().a(humanEntity.getUniqueId());
        if (defaultUser == null) {
            humanEntity.closeInventory();
        } else {
            defaultUser.a(inventoryMenu);
        }
    }

    private void a(int index, InventoryMenu inventoryMenu, InventoryMenu inventoryMenu2) {
        Context context = Contexts.a((VariableProvider) text -> text.equals("page") ? String.valueOf(index - 1) : null);
        inventoryMenu.a(18, defaultUser -> defaultUser.a(inventoryMenu2), new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasChangePageName().a(context)).build());
        Context context2 = Contexts.a((VariableProvider) text2 -> text2.equals("page") ? String.valueOf(index) : null);
        inventoryMenu2.a(26, defaultUser2 -> defaultUser2.a(inventoryMenu), new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasChangePageName().a(context2)).build());
    }

    private void a(int index) {
        if (index == 1) {
            this.list.add(new InventoryMenu(this.manager.getMessages().getJoinArenasName(), 45));
        }
        for (int index2 = this.list.size(); index2 < index; index2++) {
            int index3 = index2 + 1;
            Context context = Contexts.a((VariableProvider) text -> text.equals("page") ? String.valueOf(index3) : null);
            InventoryMenu inventoryMenu = new InventoryMenu(this.manager.getMessages().getJoinArenasPageName().a(context), 45);
            if (!this.list.isEmpty()) {
                this.a(index3, inventoryMenu, this.list.get(this.list.size() - 1));
            }
            this.list.add(inventoryMenu);
        }
    }

    private void b(int index) {
        ArrayList<HumanEntity> list2 = new ArrayList<>();
        while (this.list.size() > index) {
            list2.addAll(this.list.remove(this.list.size() - 1).a().getViewers());
        }
        InventoryMenu inventoryMenu = this.list.get(index - 1);
        if (index == 1) {
            inventoryMenu.a(this.manager.getMessages().getJoinArenasName());
        }
        inventoryMenu.a(17, null, null);
        for (HumanEntity humanEntity : list2) {
            this.a(inventoryMenu, humanEntity);
        }
    }

    private void c(int index) {
        if (index != this.list.size()) {
            if (index > this.list.size()) {
                this.a(index);
            } else {
                this.b(index);
            }
        }
    }

    public void a() {
        List<Session> list2 = this.d.get();
        list2.removeIf(session -> session.getStatus().phaseType() != PhaseType.WAITING);
        list2.sort(Comparator.comparingInt(session2 -> session2.getStatus().players()));
        this.c(Math.max(1, IntMath.divide(list2.size(), 21, RoundingMode.CEILING)));
        for (InventoryMenu inventoryMenu : this.list) {
            inventoryMenu.a(40, defaultUser -> {
                InventoryMenu inventoryMenu2 = defaultUser.getMenu();
                if (inventoryMenu2 != null) {
                    defaultUser.a(inventoryMenu2);
                }
            }, new ItemBuilder(Material.ARROW).setDisplayName(this.manager.getMessages().getJoinArenasGoBack()).build());
            for (int index = 0; index < 21; index++) {
                if (!list2.isEmpty()) {
                    this.a(inventoryMenu, b[index], (Session) list2.remove(list2.size() - 1));
                } else {
                    inventoryMenu.a(b[index], null, null);
                }
            }
        }
    }

    private void a(InventoryMenu inventoryMenu, int index, Session session) {
        ItemBuilder itemBuilder = new ItemBuilder(ArcadeMaterial.FIREWORK_STAR);
        itemBuilder.setDisplayName(this.manager.getMessages().getJoinArenasArenaName().a(session));
        itemBuilder.setLore(TextRenderer.a(this.manager.getMessages().getJoinArenasArenaLore(), session));
        inventoryMenu.a(index, defaultUser -> {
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
