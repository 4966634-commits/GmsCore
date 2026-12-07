package com.google.android.libraries.wear.companion.setup.steps.parentalcontrols;

import android.content.Intent;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/parentalcontrols/ParentalControlsSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "getParentalControlIntent", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Landroid/content/Intent;", "accountSelectionToken", "", "parentAccountName", "childWearAndroidId", "", "finish", "", "java.com.google.android.libraries.wear.companion.setup.steps.parentalcontrols_parentalcontrols"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ParentalControlsSetupStep implements SetupStep {
    public abstract void finish();

    public abstract SingleValueStream<Intent> getParentalControlIntent(String accountSelectionToken, String parentAccountName, long childWearAndroidId);
}
