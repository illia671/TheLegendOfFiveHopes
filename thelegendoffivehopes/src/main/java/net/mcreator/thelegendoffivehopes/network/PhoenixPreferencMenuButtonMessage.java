
package net.mcreator.thelegendoffivehopes.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixWeaponPreferencMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixSuitsPreferencMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixPreferencCamoMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.OpenGeneralEgyptMenuProcedure;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PhoenixPreferencMenuButtonMessage {
	private final int buttonID, x, y, z;

	public PhoenixPreferencMenuButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public PhoenixPreferencMenuButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(PhoenixPreferencMenuButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(PhoenixPreferencMenuButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = PhoenixPreferencMenuMenu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			OpenGeneralEgyptMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			OpenPhoenixPreferencCamoMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			OpenPhoenixSuitsPreferencMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			OpenPhoenixWeaponPreferencMenuProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ThelegendoffivehopesMod.addNetworkMessage(PhoenixPreferencMenuButtonMessage.class, PhoenixPreferencMenuButtonMessage::buffer, PhoenixPreferencMenuButtonMessage::new, PhoenixPreferencMenuButtonMessage::handler);
	}
}
