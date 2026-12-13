package dev.hackfire.mobileshaderfix;

import java.util.regex.Pattern;

public final class ShaderCompatibility {
    private static final Pattern NVIDIA_EXTENSION = Pattern.compile(
        "(?m)^[\\t ]*#extension[\\t ]+GL_NV_shader_noperspective_interpolation[\\t ]*:[\\t ]*(?:require|enable|warn|disable)[\\t ]*(?://[^\\r\\n]*)?(?:\\R|$)"
    );
    private static final Pattern NOPERSPECTIVE = Pattern.compile("\\bnoperspective\\b");

    private ShaderCompatibility() {}

    public static String patch(String source) {
        if (source == null || source.isEmpty()) {
            return source;
        }

        String patched = NVIDIA_EXTENSION.matcher(source).replaceAll("");
        // GLSL's default smooth interpolation is the closest broadly supported fallback.
        // It is not mathematically identical to noperspective interpolation.
        return NOPERSPECTIVE.matcher(patched).replaceAll("");
    }
}
