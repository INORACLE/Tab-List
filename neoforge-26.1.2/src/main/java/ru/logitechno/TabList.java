package ru.logitechno;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(TabList.MOD_ID)
public class TabList {
    public static final String MOD_ID = "tablist";
    private static final Logger LOGGER = LogUtils.getLogger();

    public TabList(IEventBus modEventBus) {
        Config.load();
        NeoForge.EVENT_BUS.addListener(TabListUpdater::onServerTick);
        LOGGER.info("TabList mod initialized");
    }
}
