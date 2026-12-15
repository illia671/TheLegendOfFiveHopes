
package net.mcreator.thelegendoffivehopes.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixWeaponPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.procedures.OpenPhoenixPreferencMenuProcedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixWeapon4Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixWeapon3Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixWeapon2Procedure;
import net.mcreator.thelegendoffivehopes.procedures.GivePhoenixWeapon1Procedure;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PhoenixWeaponPreferencMenuButtonMessage {
	private final int buttonID, x, y, z;

	public PhoenixWeaponPreferencMenuButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public PhoenixWeaponPreferencMenuButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(PhoenixWeaponPreferencMenuButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(PhoenixWeaponPreferencMenuButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = PhoenixWeaponPreferencMenuMenu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			OpenPhoenixPreferencMenuProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			GivePhoenixWeapon1Procedure.execute(entity);
		}
		if (buttonID == 2) {

			GivePhoenixWeapon2Procedure.execute(entity);
		}
		if (buttonID == 3) {

			GivePhoenixWeapon3Procedure.execute(entity);
		}
		if (buttonID == 4) {

			GivePhoenixWeapon4Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ThelegendoffivehopesMod.addNetworkMessage(PhoenixWeaponPreferencMenuButtonMessage.class, PhoenixWeaponPreferencMenuButtonMessage::buffer, PhoenixWeaponPreferencMenuButtonMessage::new, PhoenixWeaponPreferencMenuButtonMessage::handler);
	}
}
