
package net.mcreator.thelegendoffivehopes.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.thelegendoffivehopes.world.inventory.PheonixCamoPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixPreferencMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure9Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure8Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure7Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure6Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure5Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure4Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure3Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure2Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure1Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixCamoVariableProcedure0Procedure;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PheonixCamoPreferencMenuButtonMessage {
	private final int buttonID, x, y, z;

	public PheonixCamoPreferencMenuButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public PheonixCamoPreferencMenuButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(PheonixCamoPreferencMenuButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(PheonixCamoPreferencMenuButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> {
			Player entity = context.getSender();
			int buttonID = message.buttonID;
			int x = message.x;
			int y = message.y;
			int z = message.z;
			handleButtonAction(entity, buttonID, x, y, z);
		});
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		HashMap guistate = PheonixCamoPreferencMenuMenu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			OpenPhoenixPreferencMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			GivePhoenixCamoVariableProcedure0Procedure.execute(entity);
		}
		if (buttonID == 2) {

			GivePhoenixCamoVariableProcedure1Procedure.execute(entity);
		}
		if (buttonID == 3) {

			GivePhoenixCamoVariableProcedure2Procedure.execute(entity);
		}
		if (buttonID == 4) {

			GivePhoenixCamoVariableProcedure3Procedure.execute(entity);
		}
		if (buttonID == 5) {

			GivePhoenixCamoVariableProcedure4Procedure.execute(entity);
		}
		if (buttonID == 6) {

			GivePhoenixCamoVariableProcedure5Procedure.execute(entity);
		}
		if (buttonID == 7) {

			GivePhoenixCamoVariableProcedure6Procedure.execute(entity);
		}
		if (buttonID == 8) {

			GivePhoenixCamoVariableProcedure7Procedure.execute(entity);
		}
		if (buttonID == 9) {

			GivePhoenixCamoVariableProcedure8Procedure.execute(entity);
		}
		if (buttonID == 10) {

			GivePhoenixCamoVariableProcedure9Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ThelegendoffivehopesMod.addNetworkMessage(PheonixCamoPreferencMenuButtonMessage.class, PheonixCamoPreferencMenuButtonMessage::buffer, PheonixCamoPreferencMenuButtonMessage::new, PheonixCamoPreferencMenuButtonMessage::handler);
	}
}
