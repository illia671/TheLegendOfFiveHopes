
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.entity.PhoenyckEntity;
import net.mcreator.thelegendoffivehopes.entity.PhoenixGlowOrbEntity;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ThelegendoffivehopesModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ThelegendoffivehopesMod.MODID);
	public static final RegistryObject<EntityType<PhoenyckEntity>> PHOENYCK = register("phoenyck",
			EntityType.Builder.<PhoenyckEntity>of(PhoenyckEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PhoenyckEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<PhoenixGlowOrbEntity>> PHOENIX_GLOW_ORB = register("phoenix_glow_orb", EntityType.Builder.<PhoenixGlowOrbEntity>of(PhoenixGlowOrbEntity::new, MobCategory.CREATURE)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PhoenixGlowOrbEntity::new).fireImmune().sized(0.6f, 1.8f));

	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			PhoenyckEntity.init();
			PhoenixGlowOrbEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(PHOENYCK.get(), PhoenyckEntity.createAttributes().build());
		event.put(PHOENIX_GLOW_ORB.get(), PhoenixGlowOrbEntity.createAttributes().build());
	}
}
