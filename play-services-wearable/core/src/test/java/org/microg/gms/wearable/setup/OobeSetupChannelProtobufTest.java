package org.microg.gms.wearable.setup;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class OobeSetupChannelProtobufTest {

    @Test
    public void connectionInfoMessageStartsWithTypeSeven() throws Exception {
        byte[] msg = OobeSetupChannelProtobuf.encodeConnectionInfoMessage(26, 260, "Play");
        assertTrue(msg.length > 4);
        assertEquals(0x08, msg[0]);
        assertEquals(0x07, msg[1]);
    }

    @Test
    public void detectsGetConnectionInfoCommand() {
        byte[] cmd = new byte[] {0x08, 0x01, 0x12, 0x03, 0x08, 0x05, 0x10, 0x01};
        assertTrue(OobeSetupChannelProtobuf.payloadLooksLikeGetConnectionInfo(cmd));
    }
}