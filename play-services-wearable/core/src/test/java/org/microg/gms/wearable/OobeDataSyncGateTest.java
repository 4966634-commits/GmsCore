/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class OobeDataSyncGateTest {

    @Test
    public void oemSetupUriForPeerUsesWearScheme() {
        assertEquals("wear://862f24bb/setup/oem_setup_info",
                OobeDataSyncGate.oemSetupUriForPeer("862f24bb"));
    }

    @Test
    public void markOemSetupReadyTracksPerPackage() {
        OobeDataSyncGate gate = new OobeDataSyncGate();
        assertFalse(gate.isOemSetupReady("com.heytap.health.international", "862f24bb"));
        gate.markOemSetupReady("com.heytap.health.international", "862f24bb");
        assertTrue(gate.isOemSetupReady("com.heytap.health.international", "862f24bb"));
        assertFalse(gate.isOemSetupReady("com.heytap.health", "862f24bb"));
    }
}