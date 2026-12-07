package com.google.android.libraries.wear.companion.setup;

import android.bluetooth.BluetoothDevice;
import android.os.Bundle;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupApi;", "", "getCurrentEngine", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "lastCreatedEngine", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "getLastCreatedEngine", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "createSetupEngineBuilder", "Lcom/google/android/libraries/wear/companion/setup/SetupEngineBuilder;", "extras", "Landroid/os/Bundle;", "watch", "Landroid/bluetooth/BluetoothDevice;", "isPhoneSwitching", "", "createWatchEmulatorSetupEngine", "emulatorData", "Lcom/google/android/libraries/wear/companion/setup/EmulatorData;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SetupApi {
    SetupEngineBuilder createSetupEngineBuilder();

    SetupEngineBuilder createSetupEngineBuilder(BluetoothDevice watch);

    SetupEngineBuilder createSetupEngineBuilder(BluetoothDevice watch, boolean isPhoneSwitching);

    SetupEngineBuilder createSetupEngineBuilder(Bundle extras);

    SetupEngine createWatchEmulatorSetupEngine();

    SetupEngine createWatchEmulatorSetupEngine(EmulatorData emulatorData);

    @Deprecated(message = "use [lastCreatedEngine] instead")
    SetupEngine getCurrentEngine();

    ValueStream<SetupEngine> getLastCreatedEngine();
}
