package com.jeff.pets.dungon_pets.neoforge;

import com.jeff.pets.dungon_pets.DungeonPets;
import com.jeff.pets.dungon_pets.client.DungeonPetsClient;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(DungeonPets.MOD_ID)
@EventBusSubscriber
public final class DungeonPetsNeoforge {
    public DungeonPetsNeoforge() {
    }

    @SubscribeEvent
    public static void onInit(FMLClientSetupEvent event) {
        DungeonPetsClient.clientInit();
    }

    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        if (event.getRegistry().equals(BuiltInClientRegistries.ENTITY_RENDERER)) {
            DungeonPetsClient.registerRenderers();
        }
        if (event.getRegistryKey().equals(Registries.ENTITY_TYPE)) {
            DungeonPets.init();
        }
    }

    @SubscribeEvent
    public static void onAttributeInit(EntityAttributeCreationEvent event) {
        DungeonPets.initAttributes(event::put);
    }
}
