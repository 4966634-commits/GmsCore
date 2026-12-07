package com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/qrcode/steps/ActivationCodeSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "isQrScannerAvailable", "", "setActivationCode", "activationCode", "", "switchToQrScanner", "java.com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ActivationCodeSetupStep implements SetupStep {
    public abstract boolean isQrScannerAvailable();

    public abstract boolean setActivationCode(String activationCode);

    public abstract boolean switchToQrScanner();
}
