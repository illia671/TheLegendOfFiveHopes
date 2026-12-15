package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.thelegendoffivehopes.init.ThelegendoffivehopesModItems;
import net.mcreator.thelegendoffivehopes.init.ThelegendoffivehopesModEntities;
import net.mcreator.thelegendoffivehopes.entity.PhoenyckEntity;
import net.mcreator.thelegendoffivehopes.entity.PhoenixGlowOrbEntity;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.Comparator;

public class KwamyPhoenixApearFromMiraculousProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ThelegendoffivehopesModItems.ACTIVE_PHOENIX_MIRACULOUS.get()) {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(ThelegendoffivehopesModItems.PHOENIX_CAMO.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = ThelegendoffivehopesModEntities.PHOENIX_GLOW_ORB.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
				}
			}
			ThelegendoffivehopesMod.queueServerWork(5, () -> {
				if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"playsound nastyas_miracle_stones_mod:kwami_apear player @a[distance=..10]");
					if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
						_entity.getNavigation().moveTo((entity.getX()), (entity.getY()), (entity.getZ()), 3);
					ThelegendoffivehopesMod.queueServerWork(15, () -> {
						if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
							if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
								}
							}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
								_entity.getNavigation().moveTo((entity.getX() + 1), (entity.getY()), (entity.getZ()), 3);
							ThelegendoffivehopesMod.queueServerWork(15, () -> {
								if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
									if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
										}
									}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
										_entity.getNavigation().moveTo((entity.getX()), (entity.getY()), (entity.getZ() - 1), 3);
									ThelegendoffivehopesMod.queueServerWork(15, () -> {
										if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
											if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
												}
											}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
												_entity.getNavigation().moveTo((entity.getX() - 1), (entity.getY() + 1), (entity.getZ()), 2);
											ThelegendoffivehopesMod.queueServerWork(15, () -> {
												if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
													if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
														}
													}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
														_entity.getNavigation().moveTo((entity.getX()), (entity.getY() + 1), (entity.getZ() + 1), 2);
													ThelegendoffivehopesMod.queueServerWork(15, () -> {
														if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
															if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																}
															}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
																_entity.getNavigation().moveTo((entity.getX() + 1), (entity.getY() + 1), (entity.getZ()), 2);
															ThelegendoffivehopesMod.queueServerWork(15, () -> {
																if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
																	if (((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																		}
																	}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof Mob _entity)
																		_entity.getNavigation().moveTo((entity.getX()), (entity.getY() + 1), (entity.getZ() - 1), 2);
																	ThelegendoffivehopesMod.queueServerWork(5, () -> {
																		if (!world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
																			if (world instanceof ServerLevel _level) {
																				Entity entityToSpawn = ThelegendoffivehopesModEntities.PHOENYCK.get().spawn(_level, BlockPos
																						.containing(((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
																							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																								return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																							}
																						}.compareDistOf(x, y, z)).findFirst().orElse(null)).getX(),
																								((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
																									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																										return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																									}
																								}.compareDistOf(x, y, z)).findFirst().orElse(null)).getY(),
																								((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
																									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																										return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																									}
																								}.compareDistOf(x, y, z)).findFirst().orElse(null)).getZ()),
																						MobSpawnType.MOB_SUMMONED);
																				if (entityToSpawn != null) {
																					entityToSpawn.setDeltaMovement(0, 0, 0);
																				}
																			}
																			if (!((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
																				Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																					return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																				}
																			}.compareDistOf(x, y, z)).findFirst().orElse(null)).level().isClientSide())
																				((Entity) world.getEntitiesOfClass(PhoenixGlowOrbEntity.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).stream().sorted(new Object() {
																					Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																						return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																					}
																				}.compareDistOf(x, y, z)).findFirst().orElse(null)).discard();
																			ThelegendoffivehopesMod.queueServerWork(2, () -> {
																				if (!world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).isEmpty()) {
																					if (((Entity) world.getEntitiesOfClass(PhoenyckEntity.class, AABB.ofSize(new Vec3(x, y, z), 20, 20, 20), e -> true).stream().sorted(new Object() {
																						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																							return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
																						}
																					}.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof TamableAnimal _toTame && entity instanceof Player _owner)
																						_toTame.tame(_owner);
																				}
																			});
																		}
																	});
																}
															});
														}
													});
												}
											});
										}
									});
								}
							});
						}
					});
				}
			});
		}
	}
}
