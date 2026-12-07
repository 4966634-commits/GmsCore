package com.google.android.libraries.wear.companion.settings.lockscreen;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005R.\u0010\u000b\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\n`\u000e0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/lockscreen/LockScreenModel;", "", "isLockScreenConfigurationSupported", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "setLockScreen", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/lockscreen/LockScreenConfigurationState;", "type", "Lcom/google/android/libraries/wear/companion/lockscreen/LockScreenType;", "currentlyActiveLockScreen", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/common/result/FailureOr;", "getCurrentlyActiveLockScreen", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "java.com.google.android.libraries.wear.companion.settings.lockscreen_lockscreen"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface LockScreenModel {
    ValueStream<Result<LockScreenType, Unit>> getCurrentlyActiveLockScreen();

    SingleValueStream<Boolean> isLockScreenConfigurationSupported();

    ValueStream<LockScreenConfigurationState> setLockScreen(LockScreenType type);
}
