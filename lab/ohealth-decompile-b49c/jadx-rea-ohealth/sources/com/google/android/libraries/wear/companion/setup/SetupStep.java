package com.google.android.libraries.wear.companion.setup;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "", "isAvailable", "", "onStepStarted", "", "stepCompletionProvider", "Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;", "onStepStopped", "cleanup", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SetupStep {
    default void cleanup() {
    }

    boolean isAvailable();

    void onStepStarted(StepCompletionProvider stepCompletionProvider);

    default void onStepStopped() {
    }
}
