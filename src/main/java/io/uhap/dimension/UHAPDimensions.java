package io.uhap.dimension;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public class UHAPDimensions {

    public static final ResourceKey<Level>
            SURVIVOR_DIMENSION =
            ResourceKey.create(
                    Registries.DIMENSION,
                    Identifier.fromNamespaceAndPath(
                            "uhap",
                            "survivor_dimension"
                    )
            );

    private UHAPDimensions() {
    }
}