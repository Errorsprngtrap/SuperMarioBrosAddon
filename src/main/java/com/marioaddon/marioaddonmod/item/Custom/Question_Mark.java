package com.marioaddon.marioaddonmod.item.Custom;

import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.*;

public class Question_Mark extends Item {
    public Question_Mark(Properties properties) {
        super(properties);
    }

    public record RewardPool (DeferredItem<Item> item, Integer weight) {}

    private static final List<RewardPool> LOW_LEVEL_POOL = List.of(
            new RewardPool(ModItems.SUPER_MUSHROOM,50),
            new RewardPool(ModItems.MINI_MUSHROOM,25),
            new RewardPool(ModItems.FIRE_FLOWER,15),
            new RewardPool(ModItems.ICE_FLOWER,15)
    );

//    private static final List<DeferredItem<Item>> LOW_LEVEL = List.of(
//            ModItems.SUPER_MUSHROOM,
//            ModItems.MINI_MUSHROOM
//    );
//
//    private ItemStack RewardSelector(List<DeferredItem<Item>> pool, Level level){
//        DeferredItem<Item> item = pool.get(level.getRandom().nextInt(pool.size()));
//        return item.toStack(1);
//    }


    private static ItemStack SelectedLoot(List<RewardPool> listPool, RandomSource random) {
        int totalWeight = 0;
        for(RewardPool p : listPool ){
            totalWeight += p.weight;
        }

        int roll = random.nextInt(totalWeight);
        for (RewardPool r : listPool) {
            roll -= r.weight();
            if (roll < 0) {
                return r.item().toStack(1);
            }
        }
        return null;
    };

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel){

            //just in case
            ItemStack reward = ModItems.SUPER_MUSHROOM.toStack(1);

            if (player.experienceLevel <= 5) {
                System.out.print("under level 5");
                reward = SelectedLoot(LOW_LEVEL_POOL,level.getRandom());

                //reward = RewardSelector(LOW_LEVEL, level);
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
