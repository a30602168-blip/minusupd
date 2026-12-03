package com.example.entity;

import com.example.sound.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/**
 * Godzilla Minus One (2023): massiger, brutaler, mit spitzen Rückenplatten. Sein Atemstrahl löst am
 * Einschlag eine Atomexplosion mit Pilzwolke aus (siehe NukeFx). Sonst gleiche Fähigkeiten wie Godzilla.
 */
public class GodzillaMinusOne extends Godzilla {
	public GodzillaMinusOne(EntityType<? extends Godzilla> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createMinusOneAttributes() {
		return Godzilla.createAttributes()
			.add(Attributes.MAX_HEALTH, 1200.0)
			.add(Attributes.MOVEMENT_SPEED, 0.17)
			.add(Attributes.ATTACK_DAMAGE, 40.0);
	}

	@Override
	public Ability breathAbility() {
		return Ability.NUCLEAR_BREATH;
	}

	@Override
	protected SoundEvent roarSound() {
		return ModSounds.MINUS_ROAR;
	}
}
