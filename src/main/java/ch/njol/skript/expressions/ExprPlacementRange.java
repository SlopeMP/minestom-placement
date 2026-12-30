package ch.njol.skript.expressions;

import ch.njol.skript.expressions.base.SimplePropertyExpression;
import net.minestom.server.instance.block.Block;
import net.minestom.server.MinecraftServer;

public final class ExprPlacementRange extends SimplePropertyExpression<Block, Number> {
    static {
        register(ExprPlacementRange.class, Number.class, "placement update range", "blocks");
    }

    @Override
    public Number convert(Block value) {
        var rule = MinecraftServer.getBlockManager().getBlockPlacementRule(value);
        return rule == null ? null : rule.maxUpdateDistance();
    }

    @Override public Class<Number> getReturnType() { return Number.class; }
    @Override protected String getPropertyName() { return "placement update range"; }
}
