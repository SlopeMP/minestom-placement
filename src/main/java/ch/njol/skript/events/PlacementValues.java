package ch.njol.skript.events;

import ch.njol.skript.classes.Changer.ChangeMode;
import ch.njol.skript.events.wrapper.PlayerBlockPlaceWrapper;
import ch.njol.skript.registrations.EventValues;
import org.skriptlang.skript.bukkit.lang.eventvalue.EventValue;

import java.util.Locale;

public final class PlacementValues {
    static {
        EventValues.registerEventValue(EventValue.builder(PlayerBlockPlaceWrapper.class, String.class)
                .patterns("placement-face")
                .getter(wrapper -> wrapper.getEvent().getBlockFace().name().toLowerCase(Locale.ROOT))
                .build());
        EventValues.registerEventValue(EventValue.builder(PlayerBlockPlaceWrapper.class, Boolean.class)
                .patterns("consume-block")
                .getter(wrapper -> wrapper.getEvent().doesConsumeBlock())
                .registerChanger(ChangeMode.SET, (wrapper, consume) -> wrapper.getEvent().consumeBlock(consume))
                .build());
    }

    private PlacementValues() {}
}
