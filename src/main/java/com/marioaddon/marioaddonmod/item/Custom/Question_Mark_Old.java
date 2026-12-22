package com.marioaddon.marioaddonmod.item.Custom;

import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

public class Question_Mark_Old extends Item {
    public Question_Mark_Old(Properties properties) {
        super(properties);
    }

    private static final List<DeferredItem<Item>> LOW_LEVEL = List.of(
            ModItems.SUPER_MUSHROOM,
            ModItems.MINI_MUSHROOM
    );

    private ItemStack RewardSelector(List<DeferredItem<Item>> pool, Level level){
        DeferredItem<Item> item = pool.get(level.getRandom().nextInt(pool.size()));
        return item.toStack(1);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel){

            //just in case
            ItemStack reward = ModItems.SUPER_MUSHROOM.toStack(1);

            if (player.experienceLevel <= 5) {
                System.out.print("under level 5");
                reward = RewardSelector(LOW_LEVEL, level);
            } else if (player.experienceLevel <= 10) {
                System.out.print("under level 10 but above level 5");
            }else if (player.experienceLevel <= 15) {
                System.out.print("under level 15 but above level 10");
            }else {
                System.out.print("max level");
            }
            player.addItem(reward);

        }

        ItemStack itemStack = player.getItemInHand(hand);
        itemStack.shrink(1);

        return super.use(level, player, hand);
    }
}
