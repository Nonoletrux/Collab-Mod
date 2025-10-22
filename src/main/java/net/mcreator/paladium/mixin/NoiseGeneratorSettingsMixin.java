package net.mcreator.paladium.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import net.mcreator.paladium.init.PaladiumModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements PaladiumModBiomes.PaladiumModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> paladium_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.paladium_dimensionTypeReference != null) {
			retval = PaladiumModBiomes.adaptSurfaceRule(retval, this.paladium_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setpaladiumDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.paladium_dimensionTypeReference = dimensionType;
	}
}