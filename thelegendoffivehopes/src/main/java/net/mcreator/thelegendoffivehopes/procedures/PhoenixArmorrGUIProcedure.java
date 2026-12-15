package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;
import net.mcreator.thelegendoffivehopes.init.ThelegendoffivehopesModItems;

public class PhoenixArmorrGUIProcedure {
	public static Entity execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return null;
		Entity armor = null;
		armor = world instanceof Level _level ? new ArmorStand(EntityType.ARMOR_STAND, _level) : null;
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("PhenyKurat")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.PENY_KURAT_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("DelaksDele")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("PhenDiCare")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.PHEN_DI_CARE_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("Phenyla")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.PHENYLA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("Remantua")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.REMANTUA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("Lemonsua")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.LEMONSUA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("Lecrademontua")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.LECRADEMONTUA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("MissPhenura")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.MISS_PHENURA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("KellaMulerta")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.KELLA_MULERTA_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("FenixLord")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.FENIX_LORD_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("LadyPyrus")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.LADY_PYRUS_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("DelaksS6")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.DELAKS_DELE_S_6_BOOTS.get()));
				}
			}
		}
		if (((entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixSuit).equals("Pherolo")) {
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(3, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_HELMET.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_HELMET.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(2, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_CHESTPLATE.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_CHESTPLATE.get()));
				}
			}
			{
				Entity _entity = armor;
				if (_entity instanceof Player _player) {
					_player.getInventory().armor.set(0, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_BOOTS.get()));
					_player.getInventory().setChanged();
				} else if (_entity instanceof LivingEntity _living) {
					_living.setItemSlot(EquipmentSlot.FEET, new ItemStack(ThelegendoffivehopesModItems.PHEROLO_BOOTS.get()));
				}
			}
		}
		return armor;
	}
}
