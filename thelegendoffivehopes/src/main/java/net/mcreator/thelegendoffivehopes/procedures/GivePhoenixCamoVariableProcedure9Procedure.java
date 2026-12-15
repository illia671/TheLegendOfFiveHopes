package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;

public class GivePhoenixCamoVariableProcedure9Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			double _setval = 9;
			entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.PhoenixCamo = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}
