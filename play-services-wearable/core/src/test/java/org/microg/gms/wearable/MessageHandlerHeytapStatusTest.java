package org.microg.gms.wearable;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MessageHandlerHeytapStatusTest {

    @Test
    public void decode_singleByte34() {
        assertEquals(34, MessageHandler.decodeHeytapSetupStatusPayload(new byte[]{(byte) 34}));
    }

    @Test
    public void decode_le32() {
        assertEquals(34, MessageHandler.decodeHeytapSetupStatusPayload(new byte[]{34, 0, 0, 0}));
    }

    @Test
    public void decode_empty() {
        assertEquals(-1, MessageHandler.decodeHeytapSetupStatusPayload(null));
        assertEquals(-1, MessageHandler.decodeHeytapSetupStatusPayload(new byte[0]));
    }
}