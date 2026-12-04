package ro.fr33styler.arcade.engine.game.ui;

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
import ro.fr33styler.arcade.platform.item.VariantItems;

public class GameMenu {

    private final List<InventoryMenu> a = new ArrayList<>();

    private static final int[] b = new int[] { 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34 };

    private final AbstractGameManager c;

    private final Supplier<List<Session>> d;

    public GameMenu(AbstractGameManager var1, Supplier<List<Session>> var2) {
        this.c = var1;
        this.d = var2;
    }

    public void a(DefaultUser var1) {
        if (!this.a.isEmpty()) {
            var1.a(this.a.get(0));
        }
    }

    private void a(InventoryMenu var1, HumanEntity var2) {
        DefaultUser var3 = (DefaultUser) this.c.d().getUsers().a(var2.getUniqueId());
        if (var3 == null) {
            var2.closeInventory();
        } else {
            var3.a(var1);
        }
    }

    private void a(int var1, InventoryMenu var2, InventoryMenu var3) {
        Context var4 = Contexts.a((VariableProvider) var1x -> var1x.equals("page") ? String.valueOf(var1 - 1) : null);
        var2.a(18, var1x -> var1x.a(var3), VariantItems.newArrow().a(this.c.F().p().a(var4)).a());
        Context var5 = Contexts.a((VariableProvider) var1x -> var1x.equals("page") ? String.valueOf(var1) : null);
        var3.a(26, var1x -> var1x.a(var2), VariantItems.newArrow().a(this.c.F().p().a(var5)).a());
    }

    private void a(int var1) {
        if (var1 == 1) {
            this.a.add(new InventoryMenu(this.c.F().n(), 45));
        }
        for (int var2 = this.a.size(); var2 < var1; var2++) {
            int var3 = var2 + 1;
            Context var4 = Contexts.a((VariableProvider) var1x -> var1x.equals("page") ? String.valueOf(var3) : null);
            InventoryMenu var5 = new InventoryMenu(this.c.F().o().a(var4), 45);
            if (!this.a.isEmpty()) {
                this.a(var3, var5, this.a.get(this.a.size() - 1));
            }
            this.a.add(var5);
        }
    }

    private void b(int var1) {
        ArrayList<HumanEntity> var2 = new ArrayList<>();
        while (this.a.size() > var1) {
            var2.addAll(this.a.remove(this.a.size() - 1).a().getViewers());
        }
        InventoryMenu var3 = this.a.get(var1 - 1);
        if (var1 == 1) {
            var3.a(this.c.F().n());
        }
        var3.a(17, null, null);
        for (HumanEntity var5 : var2) {
            this.a(var3, var5);
        }
    }

    private void c(int var1) {
        if (var1 != this.a.size()) {
            if (var1 > this.a.size()) {
                this.a(var1);
            } else {
                this.b(var1);
            }
        }
    }

    public void a() {
        List<Session> var1 = this.d.get();
        var1.removeIf(var0 -> var0.getStatus().phaseType() != PhaseType.WAITING);
        var1.sort(Comparator.comparingInt(var0 -> var0.getStatus().players()));
        this.c(Math.max(1, IntMath.divide(var1.size(), 21, RoundingMode.CEILING)));
        for (InventoryMenu var3 : this.a) {
            var3.a(40, var0 -> {
                InventoryMenu var1x = var0.e();
                if (var1x != null) {
                    var0.a(var1x);
                }
            }, VariantItems.newArrow().a(this.c.F().q()).a());
            for (int var4 = 0; var4 < 21; var4++) {
                if (!var1.isEmpty()) {
                    this.a(var3, b[var4], (Session) var1.remove(var1.size() - 1));
                } else {
                    var3.a(b[var4], null, null);
                }
            }
        }
    }

    private void a(InventoryMenu var1, int var2, Session var3) {
        ItemBuilder var4 = VariantItems.newFireworkStar();
        var4.a(this.c.F().r().a(var3));
        var4.a(TextRenderer.a(this.c.F().s(), var3));
        var1.a(var2, var1x -> {
            Player var2x = var1x.toPlayer();
            var2x.closeInventory();
            Result var3x = var3.canPlay(var1x);
            if (var3x.successful()) {
                var3.addPlayer(var1x);
            } else {
                var1x.sendMessage(var3x.errorMessage());
            }
        }, var4.a());
    }
}
