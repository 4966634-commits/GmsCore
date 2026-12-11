package org.microg.gms.wearable;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PhoneSwitchingSupportTest {

    @Test
    public void phoneSwitchingPathsRecognized() {
        assertTrue(PhoneSwitchingSupport.isPhoneSwitchingRpcPath(
                PhoneSwitchingSupport.PATH_ENABLE_PHONE_SWITCHING_REQUEST));
        assertTrue(PhoneSwitchingSupport.isPhoneSwitchingDataPath(
                "/enable_phone_switching/rpc/enable_phone_switching_response"));
        assertFalse(PhoneSwitchingSupport.isPhoneSwitchingDataPath("/setup/oem_setup_info"));
    }

    @Test
    public void setupExemptIncludesPhoneSwitching() {
        assertTrue(OobeSetupChannelGuard.isSetupExemptDataPath(
                PhoneSwitchingSupport.PATH_ENABLE_PHONE_SWITCHING_REQUEST));
    }
}