package adlabs.nexus.client.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class MusashiNetworkTest {
    @Test
    void usesTheDedicatedNexusRoute() {
        assertEquals("cardano-musashi", Network.MUSASHI.queryValue());
        assertNotEquals(Network.PREPROD.queryValue(), Network.MUSASHI.queryValue());
        assertNotEquals(Network.PREVIEW.queryValue(), Network.MUSASHI.queryValue());
    }
}
