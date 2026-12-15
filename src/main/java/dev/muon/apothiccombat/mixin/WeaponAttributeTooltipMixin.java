package dev.muon.apothiccombat.mixin;

import net.bettercombat.client.WeaponAttributeTooltip;
import net.bettercombat.config.ClientConfig;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(WeaponAttributeTooltip.class)
public class WeaponAttributeTooltipMixin {
    @Redirect(
            method = "modifyTooltip",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/bettercombat/config/ClientConfig;isTooltipAttackRangeEnabled:Z",
                    opcode = Opcodes.GETFIELD
            )
    )
    private static boolean disableBetterCombatRangeTooltip(ClientConfig config) {
        return false;
    }
}
