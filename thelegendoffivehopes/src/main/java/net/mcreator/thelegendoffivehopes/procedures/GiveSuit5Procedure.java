package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;

public class GiveSuit5Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			String _setval = "Lemonsua";
			entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.PhoenixSuit = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}
