package ch.njol.skript.events;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.Literal;
import ch.njol.skript.lang.SkriptEvent;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.events.wrapper.PlayerBlockPlaceWrapper;
import net.minestom.server.MinecraftServer;
import org.bukkit.event.Event;

public final class EvtRulePlacement extends SkriptEvent {
    static {
        Skript.registerEvent("Vanilla Placement", EvtRulePlacement.class, PlayerBlockPlaceWrapper.class, "vanilla placement");
    }

    @Override
    public boolean init(Literal<?>[] args, int pattern, SkriptParser.ParseResult result) { return true; }

    @Override
    public boolean check(Event event) {
        var nativeEvent = ((PlayerBlockPlaceWrapper) event).getEvent();
        return MinecraftServer.getBlockManager().getBlockPlacementRule(nativeEvent.getBlock()) != null;
    }

    @Override public String toString(Event event, boolean debug) { return "vanilla placement"; }
}
