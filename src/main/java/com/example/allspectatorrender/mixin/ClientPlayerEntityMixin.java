package com.example.allspectatorrender.mixin;

    import net.minecraft.client.network.ClientPlayerEntity;
    import org.spongepowered.asm.mixin.Mixin;
    import org.spongepowered.asm.mixin.Overwrite;

    @Mixin(ClientPlayerEntity.class)
    public class ClientPlayerEntityMixin {

        /**
         * @author PythonGenerator
         * @reason Force spectator rendering rules in all gamemodes
         */
        @Overwrite
        public boolean isSpectator() {
            return true;
        }
    }
