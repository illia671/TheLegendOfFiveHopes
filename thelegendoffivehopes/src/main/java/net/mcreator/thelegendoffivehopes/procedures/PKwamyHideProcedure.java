package net.mcreator.thelegendoffivehopes.procedures;

import top.theillusivec4.curios.api.CuriosApi;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;
import net.mcreator.thelegendoffivehopes.init.ThelegendoffivehopesModItems;
import net.mcreator.thelegendoffivehopes.init.ThelegendoffivehopesModEntities;
import net.mcreator.thelegendoffivehopes.entity.PhoenyckEntity;

import java.util.Comparator;

public class PKwamyHideProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ThelegendoffivehopesModItems.PHOENIX_CAMO.get()) {
			if ((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixKwamyHide == false) {
				{
					boolean _setval = true;
					entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PhoenixKwamyHide = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
				if (!world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).isEmpty()) {
					if (!((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)).level().isClientSide())
						((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
							}
						}.compareDistOf(x, y, z)).findFirst().orElse(null)).discard();
				}
			} else if ((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixKwamyHide == true) {
				{
					boolean _setval = false;
					entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PhoenixKwamyHide = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ThelegendoffivehopesModEntities.PHOENYCK.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
				if (!world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).isEmpty()) {
					if (((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof TamableAnimal _toTame && entity instanceof Player _owner)
						_toTame.tame(_owner);
				}
			}
		}
		if (entity instanceof LivingEntity lv ? CuriosApi.getCuriosHelper().findEquippedCurio(ThelegendoffivehopesModItems.PHOENIX_CAMO.get(), lv).isPresent() : false) {
			if ((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixKwamyHide == false) {
				{
					boolean _setval = true;
					entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PhoenixKwamyHide = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
				if (!world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).isEmpty()) {
					if (!((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)).level().isClientSide())
						((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
							}
						}.compareDistOf(x, y, z)).findFirst().orElse(null)).discard();
				}
			} else if ((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixKwamyHide == true) {
				{
					boolean _setval = false;
					entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PhoenixKwamyHide = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ThelegendoffivehopesModEntities.PHOENYCK.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
				if (!world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 15, 15, 15), e -> true).isEmpty()) {
					if (((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof TamableAnimal _toTame && entity instanceof Player _owner)
						_toTame.tame(_owner);
				}
			}
		}
	}
}
