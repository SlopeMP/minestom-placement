package ch.njol.skript.conditions;

import ch.njol.skript.conditions.base.PropertyCondition;
import net.minestom.server.instance.block.Block;
import net.minestom.server.MinecraftServer;

public final class CondPlacementRule extends PropertyCondition<Block> {
    static {
        register(CondPlacementRule.class, PropertyType.HAVE, "a placement rule", "blocks");
    }

    @Override
    public boolean check(Block value) {
        return MinecraftServer.getBlockManager().getBlockPlacementRule(value) != null;
    }

    @Override protected PropertyType getPropertyType() { return PropertyType.HAVE; }
    @Override protected String getPropertyName() { return "a placement rule"; }
}
