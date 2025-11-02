package nodrag.modid;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NodragArrowClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("arrow-no-drag");

    @Override
    public void onInitializeClient() {
        LOGGER.info("NodragArrowClient initialized (client entrypoint)");
    }
}
