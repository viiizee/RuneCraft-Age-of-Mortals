package viiizee.runecraft;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(RuneCraft.MOD_ID)
public class RuneCraft
{
    public static final String MOD_ID = "runecraft";

    public static final Logger LOGGER = LogUtils.getLogger();

    public RuneCraft(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    public static ResourceLocation locate(String path) {
        return ResourceLocation.fromNamespaceAndPath(RuneCraft.MOD_ID, path);
    }

}
