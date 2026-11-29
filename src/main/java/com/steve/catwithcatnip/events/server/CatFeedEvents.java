package com.steve.catwithcatnip.events.server;

import com.steve.catwithcatnip.constants.ModConstants;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ModConstants.MODID)
public class CatFeedEvents {

    @SubscribeEvent
    public static void onPlayerEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!event.getSide().isServer()) return;
        if (!(event.getTarget() instanceof Cat cat)) return;

        Player player = event.getEntity();
        ItemStack held = event.getItemStack();

        if (!cat.isTame() || !cat.isOwnedBy(player)) return;

        Item item = held.getItem();

        if (item == Items.GRASS) {
            if (!player.getAbilities().instabuild)
                held.shrink(1);
            event.setCanceled(true);
            feedGrass(cat, 5 * 20, 0, 1);
        } else if (item == Items.TALL_GRASS) {
            if (!player.getAbilities().instabuild)
                held.shrink(1);
            event.setCanceled(true);
            feedGrass(cat, 10 * 20, 1, 2);
        } /*else if (item == Items.GOLDEN_APPLE) {
            if (!player.getAbilities().instabuild)
                held.shrink(1);
            event.setCanceled(true);
            feedGoldenApple(cat, false);
        } else if (item == Items.ENCHANTED_GOLDEN_APPLE) {
            if (!player.getAbilities().instabuild)
                held.shrink(1);
            event.setCanceled(true);
            feedGoldenApple(cat, true);
        } else if (item == Items.CAKE) {
            if (!player.getAbilities().instabuild)
                held.shrink(1);
            event.setCanceled(true);
            feedCake(cat);
        }*/
    }
    private static void feedGrass(Cat cat,
                                  int durationTicks, int regenAmplifier, int resistAmplifier) {

        cat.addEffect(new MobEffectInstance(MobEffects.REGENERATION, durationTicks, regenAmplifier));
        cat.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, durationTicks, resistAmplifier));

        cat.playSound(SoundEvents.CAT_AMBIENT, 1.0F, 1.0F);
        cat.playSound(SoundEvents.CAT_EAT, 1.0F, 1.0F);

        SpawnParticles(cat, ParticleTypes.HEART, 6, 0.0);
    }
    /*
    private static void feedGoldenApple(Cat cat, boolean enchanted) {
        if (enchanted) {
            cat.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 400, 1));
            cat.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 0));
            cat.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0));
            cat.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 3));
            cat.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 6000, 0));

            spawnParticles(cat, ParticleTypes.ENCHANT, 12, 0.5);
            spawnParticles(cat, ParticleTypes.HEART, 5, 0.0);
        }
        else {
            cat.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1));
            cat.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0));
            cat.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 2400, 0));

            spawnParticles(cat, ParticleTypes.HEART, 6, 0.0);
        }
        cat.playSound(SoundEvents.CAT_AMBIENT, 1.0F, 1.0F);
        cat.playSound(SoundEvents.CAT_EAT, 1.0F, 1.0F);
    }
    private static void feedCake(Cat cat) {
        cat.setHealth(cat.getMaxHealth());

        cat.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1));
        cat.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0));
        cat.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0));
        cat.addEffect(new MobEffectInstance(MobEffects.JUMP, 600, 0));

        cat.playSound(SoundEvents.CAT_EAT, 1.0F, 1.0F);
        cat.playSound(SoundEvents.PLAYER_BURP, 0.8F, 1.2F);

        spawnParticles(cat, ParticleTypes.HEART, 8, 0.0);
        spawnParticles(cat, ParticleTypes.HAPPY_VILLAGER, 8, 0.0);
    }
    */
    public static void SpawnParticles(Cat cat, ParticleOptions type, int count, double speed) {
        if (!(cat.level() instanceof ServerLevel world)) return;

        double width = cat.getBbWidth();
        double height = cat.getBbHeight();
        for (int i = 0; i < count; i++) {
            double x = cat.getX() + (world.random.nextDouble() - 0.5) * width * 1.4;
            double y = cat.getY() + world.random.nextDouble() * height + 0.2;
            double z = cat.getZ() + (world.random.nextDouble() - 0.5) * width * 1.4;
            world.sendParticles(type, x, y, z, 1, 0, 0, 0, speed);
        }
    }
}