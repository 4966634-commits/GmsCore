package org.microg.gms.wearable;

import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OobeCompanionPairingCoordinatorTest {

    @After
    public void tearDown() {
        OobeCompanionPairingCoordinator.get().resetForTests();
    }

    @Test
    public void defersBridgerDeletesDuringSetup() {
        OobeCompanionPairingCoordinator coord = OobeCompanionPairingCoordinator.get();
        coord.noteSetupTelemetry("companion-sdk-android:proxy-service-created");
        assertTrue(coord.shouldDeferDeletePath("wear://local/bridger/stream_item:test",
                OobeCompanionPairingCoordinator.HEYTAP_HEALTH_INTL));
        assertFalse(coord.shouldDeferDeletePath("wear:///setup/oem",
                OobeCompanionPairingCoordinator.HEYTAP_HEALTH_INTL));
    }

    @Test
    public void postInstallWarmupMarksSetup() {
        OobeCompanionPairingCoordinator coord = OobeCompanionPairingCoordinator.get();
        coord.notePackageWarmup("MY_PACKAGE_REPLACED");
        coord.noteCompanionWearBind(OobeCompanionPairingCoordinator.HEYTAP_HEALTH_INTL);
        assertTrue(coord.isSetupPairingPhase());
    }
}