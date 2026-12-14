package dev.hackfire.mobileshaderfix.mixin;

import dev.hackfire.mobileshaderfix.MobileShaderFix;
import dev.hackfire.mobileshaderfix.ShaderCompatibility;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.EnumMap;
import java.util.Map;

/**
 * Iris compiles deferred/composite passes through CompositeProgram rather than
 * ExtendedShader. Patch this source map before CompositeProgram stores it.
 */
@Mixin(targets = "net.irisshaders.iris.pipeline.programs.CompositeProgram", remap = false)
public abstract class CompositeProgramMixin {
    @ModifyVariable(
        method = "<init>",
        at = @At("HEAD"),
        argsOnly = true,
        index = 3,
        require = 1,
        remap = false
    )
    private static Map<PatchShaderType, String> mobileShaderFix$patchCompositeSources(
        Map<PatchShaderType, String> original
    ) {
        if (original == null || original.isEmpty()) {
            return original;
        }

        Map<PatchShaderType, String> patched = new EnumMap<>(PatchShaderType.class);
        int changedStages = 0;

        for (Map.Entry<PatchShaderType, String> entry : original.entrySet()) {
            String before = entry.getValue();
            String after = ShaderCompatibility.patch(before);
            patched.put(entry.getKey(), after);
            if (before != null && !before.equals(after)) {
                changedStages++;
            }
        }

        if (changedStages > 0) {
            MobileShaderFix.LOGGER.info(
                "Patched unsupported NVIDIA noperspective syntax in {} composite shader stage(s).",
                changedStages
            );
        }

        return patched;
    }
}
