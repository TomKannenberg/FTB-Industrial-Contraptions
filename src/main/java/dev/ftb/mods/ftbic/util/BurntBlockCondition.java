package dev.ftb.mods.ftbic.util;

import com.mojang.serialization.MapCodec;
import dev.ftb.mods.ftbic.block.entity.ElectricBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class BurntBlockCondition implements LootItemCondition {
    public static final MapCodec<BurntBlockCondition> CODEC = MapCodec.unit(BurntBlockCondition::new);

    @Override
    public LootItemConditionType getType() {
        return FTBICUtils.BURNT_BLOCK;
    }

    @Override
    public boolean test(LootContext ctx) {
        BlockEntity be = ctx.getParamOrNull(LootContextParams.BLOCK_ENTITY);
        return be instanceof ElectricBlockEntity e && e.isBurnt();
    }

    public static class Builder implements LootItemCondition.Builder {
        @Override
        public LootItemCondition build() {
            return new BurntBlockCondition();
        }
    }
}