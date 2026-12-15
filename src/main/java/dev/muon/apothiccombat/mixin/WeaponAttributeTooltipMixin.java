package dev.muon.apothiccombat.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.bettercombat.client.WeaponAttributeTooltip;
import net.bettercombat.config.ClientConfig;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WeaponAttributeTooltip.class)
public class WeaponAttributeTooltipMixin {
    @WrapOperation(
            method = "modifyTooltip",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/bettercombat/config/ClientConfig;isTooltipAttackRangeEnabled:Z",
                    opcode = Opcodes.GETFIELD
            )
    )
    private static boolean disableBetterCombatRangeTooltip(ClientConfig config, Operation<Boolean> original) {
        return false;
    }
}
