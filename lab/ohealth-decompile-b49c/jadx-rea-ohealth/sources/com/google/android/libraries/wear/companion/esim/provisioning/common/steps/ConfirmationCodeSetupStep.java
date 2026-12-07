package com.google.android.libraries.wear.companion.esim.provisioning.common.steps;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmationCodeSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "carrierName", "", "getCarrierName", "()Ljava/lang/String;", "setConfirmationCode", "", "confirmationCode", "java.com.google.android.libraries.wear.companion.esim.provisioning.common.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ConfirmationCodeSetupStep implements SetupStep {
    public abstract String getCarrierName();

    public abstract void setConfirmationCode(String confirmationCode);
}
