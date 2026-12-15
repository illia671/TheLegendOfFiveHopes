package net.mcreator.thelegendoffivehopes.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.thelegendoffivehopes.network.ThelegendoffivehopesModVariables;

public class PhoenixCamoZnachieniieSvoistvaProcedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		return (entity.getCapability(ThelegendoffivehopesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new ThelegendoffivehopesModVariables.PlayerVariables())).PhoenixCamo;
	}
}
