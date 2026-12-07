package com.google.android.libraries.wear.companion.setup.steps.factory;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factory/SetupState;", "", "isPhoneSwitching", "", "()Z", "deviceSetupExperience", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "getDeviceSetupExperience", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "connectionUserType", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "getConnectionUserType$annotations", "()V", "getConnectionUserType", "()Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "java.com.google.android.libraries.wear.companion.setup.steps.factory_factory"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SetupState {
    static /* synthetic */ void getConnectionUserType$annotations() {
    }

    ConnectionUserType getConnectionUserType();

    SingleValueStream<DeviceExperience> getDeviceSetupExperience();

    boolean isPhoneSwitching();
}
