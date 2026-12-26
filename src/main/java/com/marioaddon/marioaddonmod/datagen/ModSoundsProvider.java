package com.marioaddon.marioaddonmod.datagen;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.sound.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    /**
     * Creates a new instance of this data provider.
     *
     * @param output The {@linkplain PackOutput} instance provided by the data generator.
     */
    public ModSoundsProvider(PackOutput output) {
        super(output, MarioAddonMod.MOD_ID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.SUPER_STAR_THEME.get(),definition().subtitle("sounds.marioaddonmod.super_star_theme")
                .with(sound(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"starman_theme")).stream())
        );
    }
}
