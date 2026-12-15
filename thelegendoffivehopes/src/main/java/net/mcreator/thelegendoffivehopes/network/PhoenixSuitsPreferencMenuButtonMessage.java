
package net.mcreator.thelegendoffivehopes.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixSuitsPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixPreferencMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit9Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit8Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit7Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit6Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit5Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit4Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit3Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit2Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit1Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit12Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit11Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit10Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GiveSuit0Procedure;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PhoenixSuitsPreferencMenuButtonMessage {
	private final int buttonID, x, y, z;

	public PhoenixSuitsPreferencMenuButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public PhoenixSuitsPreferencMenuButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(PhoenixSuitsPreferencMenuButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(PhoenixSuitsPreferencMenuButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = PhoenixSuitsPreferencMenuMenu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			OpenPhoenixPreferencMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			GiveSuit0Procedure.execute(entity);
		}
		if (buttonID == 2) {

			GiveSuit1Procedure.execute(entity);
		}
		if (buttonID == 3) {

			GiveSuit11Procedure.execute(entity);
		}
		if (buttonID == 4) {

			GiveSuit2Procedure.execute(entity);
		}
		if (buttonID == 5) {

			GiveSuit3Procedure.execute(entity);
		}
		if (buttonID == 6) {

			GiveSuit4Procedure.execute(entity);
		}
		if (buttonID == 7) {

			GiveSuit6Procedure.execute(entity);
		}
		if (buttonID == 8) {

			GiveSuit5Procedure.execute(entity);
		}
		if (buttonID == 9) {

			GiveSuit7Procedure.execute(entity);
		}
		if (buttonID == 10) {

			GiveSuit8Procedure.execute(entity);
		}
		if (buttonID == 11) {

			GiveSuit9Procedure.execute(entity);
		}
		if (buttonID == 12) {

			GiveSuit10Procedure.execute(entity);
		}
		if (buttonID == 13) {

			GiveSuit12Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ThelegendoffivehopesMod.addNetworkMessage(PhoenixSuitsPreferencMenuButtonMessage.class, PhoenixSuitsPreferencMenuButtonMessage::buffer, PhoenixSuitsPreferencMenuButtonMessage::new, PhoenixSuitsPreferencMenuButtonMessage::handler);
	}
}
