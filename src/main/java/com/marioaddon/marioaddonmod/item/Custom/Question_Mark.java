package com.marioaddon.marioaddonmod.item.Custom;

import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Question_Mark extends Item {
    public Question_Mark(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel){
            if (player.experienceLevel <= 5) {
                System.out.print("under level 5");
                player.addItem(ModItems.SUPER_MUSHROOM.toStack(1));
            } else if (player.experienceLevel <= 10) {
                System.out.print("under level 10 but above level 5");
                player.addItem(ModItems.SUPER_MUSHROOM.toStack(1));
            }else if (player.experienceLevel <= 15) {
                System.out.print("under level 15 but above level 10");
                player.addItem(ModItems.SUPER_MUSHROOM.toStack(1));
            }else {
                System.out.print("max level");
                player.addItem(ModItems.SUPER_MUSHROOM.toStack(1));

            }
        }

        ItemStack itemStack = player.getItemInHand(hand);
        itemStack.shrink(1);

        return super.use(level, player, hand);
    }
}
