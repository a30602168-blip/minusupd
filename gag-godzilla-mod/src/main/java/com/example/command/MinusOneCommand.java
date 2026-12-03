package com.example.command;

import com.example.entity.Ability;
import com.example.entity.Godzilla;
import com.example.entity.GodzillaMinusOne;
import com.example.event.GodzillaAlert;
import com.example.event.GodzillaEvents;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

/** /minusone spawn | nuke | remove */
public final class MinusOneCommand {
	private MinusOneCommand() {
	}

	public static void register() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal("minusone");
			root.then(Commands.literal("spawn").executes(ctx -> spawn(ctx.getSource(), false)));
			root.then(Commands.literal("nuke").executes(ctx -> spawn(ctx.getSource(), true)));
			root.then(Commands.literal("remove").executes(ctx -> remove(ctx.getSource())));
			dispatcher.register(root);
		});
	}

	private static void say(CommandSourceStack source, String text) {
		source.sendSuccess(() -> Component.literal(text), true);
	}

	/** Spawnt Godzilla Minus One 100 Blöcke vor dir; mit "nuke" greift er dich sofort mit dem Nuklear-Strahl an. */
	private static int spawn(CommandSourceStack source, boolean nuke) {
		ServerLevel level = source.getLevel();
		Vec3 pos = source.getPosition();
		Vec2 rot = source.getRotation();
		float rad = rot.y * ((float) Math.PI / 180F);
		double x = pos.x - Mth.sin(rad) * 110.0;
		double z = pos.z + Mth.cos(rad) * 110.0;
		int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR, Mth.floor(x), Mth.floor(z));
		GodzillaAlert.trigger(source.getServer(), "GODZILLA MINUS ONE HAS ARRIVED");
		GodzillaMinusOne g = GodzillaEvents.spawnMinusOne(level, x, y, z, rot.y + 180.0F);
		if (nuke) {
			ServerPlayer player = source.getPlayer();
			if (player != null) {
				g.setTarget(player);
			}
			g.forceAbility(Ability.NUCLEAR_BREATH);
			say(source, "Godzilla Minus One feuert den Nuklear-Strahl! Geh in Deckung!");
		} else {
			say(source, "Godzilla Minus One ist erschienen!");
		}
		return 1;
	}

	private static int remove(CommandSourceStack source) {
		int n = 0;
		for (Godzilla g : GodzillaEvents.findGodzillas(source.getLevel())) {
			if (g instanceof GodzillaMinusOne) {
				g.discard();
				n++;
			}
		}
		say(source, n + " Godzilla Minus One entfernt.");
		return n;
	}
}
