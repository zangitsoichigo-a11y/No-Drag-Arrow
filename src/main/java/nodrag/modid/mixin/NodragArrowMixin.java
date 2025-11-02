package nodrag.modid.mixin;

import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Mixin(AbstractArrow.class)
public class NodragArrowMixin {
    private static final Logger LOGGER = LoggerFactory.getLogger("arrow-no-drag");
    // Log every invocation for verification. This may be chatty.
	  @Redirect(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/phys/Vec3;multiply(DDD)Lnet/minecraft/world/phys/Vec3;"
        )
    )
    private Vec3 removeArrowDrag(Vec3 original, double x, double y, double z) {
        // Log original and the resulting vector after replacing drag
        Vec3 result = original.multiply(1.0, 1.0, 1.0);
        LOGGER.info("Nodrag mixin: original={} -> result={}", original, result);
        return result;
    }
}

