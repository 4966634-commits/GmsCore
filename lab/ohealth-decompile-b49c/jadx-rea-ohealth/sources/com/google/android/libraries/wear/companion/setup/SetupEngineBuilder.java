package com.google.android.libraries.wear.companion.setup;

import android.os.Bundle;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001$J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H'J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\rH'J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rH'J\b\u0010\u0012\u001a\u00020\u0000H'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0000H'J\b\u0010\u0018\u001a\u00020\u0000H'J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u0000H'J\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH'J\u0010\u0010!\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rH'J\b\u0010\"\u001a\u00020#H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngineBuilder;", "", "forCompanionDevice", "companionDeviceData", "Lcom/google/android/libraries/wear/companion/setup/model/CompanionDeviceData;", "setConnectionUserType", "connectionUserType", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "withFastPairExtras", "extras", "Landroid/os/Bundle;", "setPhoneSwitching", "phoneSwitching", "", "setResumedSetup", "isResumedSetup", "setDataItemSyncDelayEnabled", "enabled", "pairWithEmulator", "addAfter", "Lcom/google/android/libraries/wear/companion/setup/SetupEngineBuilder$StepsBuilder;", "stepType", "Lcom/google/android/libraries/wear/companion/setup/StepType;", "enableWear3GoogleAssistantStep", "useLegacyDiscoveryStep", "setConnectionParams", Constants.EXTRA_PARAMS, "Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams;", "moveTosStepAfterAccountTransfer", "configureHeartbeatTimeouts", "intervalMillis", "", "timeoutMillis", "setEnableDeviceProfile", "build", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "StepsBuilder", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SetupEngineBuilder {

    @PublicApi
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0000H&J\b\u0010\n\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngineBuilder$StepsBuilder;", "", "step", "setupStep", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "isPointOfNoReturn", "", "stepType", "Lcom/google/android/libraries/wear/companion/setup/StepType;", "requestEndCriticalPhase", "buildSteps", "Lcom/google/android/libraries/wear/companion/setup/SetupEngineBuilder;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface StepsBuilder {
        SetupEngineBuilder buildSteps();

        StepsBuilder requestEndCriticalPhase();

        StepsBuilder step(SetupStep setupStep);

        StepsBuilder step(SetupStep setupStep, boolean isPointOfNoReturn);

        StepsBuilder step(StepType stepType);
    }

    StepsBuilder addAfter(StepType stepType);

    SetupEngine build();

    SetupEngineBuilder configureHeartbeatTimeouts(long intervalMillis, long timeoutMillis);

    SetupEngineBuilder enableWear3GoogleAssistantStep();

    SetupEngineBuilder forCompanionDevice(CompanionDeviceData companionDeviceData);

    SetupEngineBuilder moveTosStepAfterAccountTransfer();

    SetupEngineBuilder pairWithEmulator();

    SetupEngineBuilder setConnectionParams(ConnectionParams params);

    SetupEngineBuilder setConnectionUserType(ConnectionUserType connectionUserType);

    SetupEngineBuilder setDataItemSyncDelayEnabled(boolean enabled);

    SetupEngineBuilder setEnableDeviceProfile(boolean enabled);

    SetupEngineBuilder setPhoneSwitching(boolean phoneSwitching);

    SetupEngineBuilder setResumedSetup(boolean isResumedSetup);

    SetupEngineBuilder useLegacyDiscoveryStep();

    SetupEngineBuilder withFastPairExtras(Bundle extras);
}
