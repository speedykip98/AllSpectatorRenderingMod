package com.example.allspectatorrender;

    import net.fabricmc.api.ClientModInitializer;

    public class AllSpectatorRender implements ClientModInitializer {
        @Override
        public void onInitializeClient() {
            System.out.println("All Spectator Rendering enabled.");
        }
    }
