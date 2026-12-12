package com.liuqihao.liuqihaomod.world.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.AttackRange;

public class LongAxeItem extends Item {
    public static final AttackRange LONG_AXE_REACH = new AttackRange(0.0F, 5.0F, 0.0F, 7.5F, 0.3F, 1.0F);
    public LongAxeItem(Properties properties) {
        super(properties);
    }
}
