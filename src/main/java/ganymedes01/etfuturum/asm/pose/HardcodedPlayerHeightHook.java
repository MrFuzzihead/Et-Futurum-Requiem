package ganymedes01.etfuturum.asm.pose;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

import ganymedes01.etfuturum.pose.IPoseablePlayer;

public class HardcodedPlayerHeightHook {

    public static float adjustHeight(Entity player, float yOffset) {
        if (player instanceof IPoseablePlayer p) {
            float actualEyeHeight = p.etfu$getPose()
                .getEyeHeight() * p.etfu$getScale();
            // origin: 1.62f - yOffset
            // now: actualEyeHeight - yOffset;
            return 1.62f - actualEyeHeight + yOffset;
        }
        return yOffset;
    }

    public static double getOrientationThresholdDouble(EntityLivingBase player) {
        return Math.ceil(player.height);
    }
}
