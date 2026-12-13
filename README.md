# MobileShaderFix

An experimental Fabric client mod for Minecraft **26.4** and **Iris 1.12.4+26.4**.

## What it changes

The mixin targets Iris 1.12's `ExtendedShader` constructor and edits the already-transformed shader-stage source map before Iris discovers the shader resource layout and prepares the graphics pipeline. The source is based on the Iris 26.3-new rendering architecture; the exact 26.4 runtime target still needs verification.

It:
- removes `#extension GL_NV_shader_noperspective_interpolation : ...` directives;
- removes the `noperspective` interpolation qualifier.

The fallback is GLSL's default `smooth` interpolation. This is broadly supported, but **not visually identical** to `noperspective`; some effects may look slightly different.

## Important status

This is an experimental source starter, not a tested release. Iris 1.12 introduced a major rendering/backend rewrite, and the mixin target must be verified against the exact Iris 1.12.4 jar. The included GitHub Actions workflow compiles the project; a successful compile alone does not prove runtime compatibility with Iris or MobileGlues.

Back up your instance before testing. Keep a copy of the original shaderpack.

## Build

Use Java 25 and Gradle 9.8:

```sh
gradle build
```

The output JAR will be in `build/libs/`.

## Install

Copy the built `mobile-shader-fix-0.1.0.jar` into the instance's `mods` folder alongside Fabric Loader and Iris 1.12.4.

## Test plan

1. Launch Minecraft 26.4 with Fabric Loader 0.20.1, Iris 1.12.4, and MobileGlues.
2. Enable Aetheria.
3. Check `latest.log` for `MobileShaderFix loaded`.
4. Check whether the original `GL_NV_shader_noperspective_interpolation` / `noperspective` compile errors are gone.
5. If another shader compile error appears, share the new `latest.log` and the patched shader name.

## Credits

Iris is developed by the IrisShaders team: https://github.com/IrisShaders/Iris
