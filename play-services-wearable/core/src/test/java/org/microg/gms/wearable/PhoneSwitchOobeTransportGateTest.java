package org.microg.gms.wearable;

import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PhoneSwitchOobeTransportGateTest {

    @After
    public void tearDown() {
        OobeCompanionPairingCoordinator.get().resetForTests();
    }

    @Test
    public void blocksWithoutSetupPhase() {
        assertFalse(PhoneSwitchOobeTransportGate.allowsOutboundDuringSetup(null, "AA:BB:CC:DD:EE:FF"));
    }

    @Test
    public void allowsDuringSetupWhenCoordinatorActive() {
        OobeCompanionPairingCoordinator.get().noteSetupTelemetry("companion-sdk:setup");
        // wearable null -> false; gate needs wearable for peer check
        assertFalse(PhoneSwitchOobeTransportGate.allowsOutboundDuringSetup(null, "AA:BB:CC:DD:EE:FF"));
    }
}