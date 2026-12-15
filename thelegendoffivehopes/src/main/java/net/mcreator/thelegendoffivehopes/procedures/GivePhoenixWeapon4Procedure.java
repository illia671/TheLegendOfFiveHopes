package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;

public class GivePhoenixWeapon4Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			double _setval = 4;
			entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.PhoenixWeapon = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}
