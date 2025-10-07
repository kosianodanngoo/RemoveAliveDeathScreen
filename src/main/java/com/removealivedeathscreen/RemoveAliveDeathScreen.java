package com.removealivedeathscreen;

import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

import java.util.Collection;

@Mod(RemoveAliveDeathScreen.MODID)
public class RemoveAliveDeathScreen {

    public static final String MODID = "remove_alive_death_screen";

    public RemoveAliveDeathScreen() {
        MinecraftForge.EVENT_BUS.register(this);

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }

    @SubscribeEvent
    public void omCommandRegister(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("remove_alive_death_screen").then(
                        Commands.literal("toggle").executes(ctx -> {
                            boolean isEnabled = Config.IS_ENABLED.get();
                            Config.IS_ENABLED.set(!isEnabled);
                            ctx.getSource().sendSuccess(() -> Component.translatable("commands.remove_alive_death_screen.toggle.success", !isEnabled ? Component.translatable("commands.remove_alive_death_screen.enabled") : Component.translatable("commands.remove_alive_death_screen.disabled")), false);
                            return 0;
                        })
                )
        );
    }
}
