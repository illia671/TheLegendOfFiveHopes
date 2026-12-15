
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

public class ThelegendoffivehopesModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, ThelegendoffivehopesMod.MODID);
	public static final RegistryObject<SimpleParticleType> FIRE_FLAME = REGISTRY.register("fire_flame", () -> new SimpleParticleType(false));
}
