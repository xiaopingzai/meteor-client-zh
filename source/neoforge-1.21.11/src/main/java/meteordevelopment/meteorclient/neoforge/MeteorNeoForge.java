package meteordevelopment.meteorclient.neoforge;

import meteordevelopment.meteorclient.MeteorClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** NeoForge client entry point that bootstraps Meteor Client from Mojang-mapped bytecode. */
@Mod(value = MeteorNeoForge.MOD_ID, dist = Dist.CLIENT)
public class MeteorNeoForge {
    public static final String MOD_ID = "meteorclient";

    public MeteorNeoForge(IEventBus modEventBus) {
        if (MeteorClient.INSTANCE == null) {
            MeteorClient.INSTANCE = new MeteorClient();
        }
    }
}
