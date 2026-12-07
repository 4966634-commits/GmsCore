package com.heytap.health.watchpair.setting.wearos.lock;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.lock.WearosLockViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\f\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0005J\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u0005R\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "M", "(Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep;)Landroidx/lifecycle/LiveData;", "", "R", "P", ExifInterface.GPS_DIRECTION_TRUE, "N", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosLockViewModel extends BaseWearosViewModel<LockScreenSetupStep, LockScreenSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosLockViewModel";

    public static final Unit O(LockScreenSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.finish();
        return Unit.INSTANCE;
    }

    public static final Unit Q(LockScreenSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setUpLockScreen(LockScreenType.GESTURE);
        return Unit.INSTANCE;
    }

    public static final Unit S(LockScreenSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setUpLockScreen(LockScreenType.PIN);
        return Unit.INSTANCE;
    }

    public static final Unit U(LockScreenSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.skip();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: B, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public LiveData<LockScreenSetupStep.Status> C(@NotNull LockScreenSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return setup.getStatus().toLiveData();
    }

    public final void N() {
        BaseWearosViewModel.y(this, "onSuccess", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.k9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockViewModel.O((LockScreenSetupStep) obj);
            }
        }, 4, null);
    }

    public final void P() {
        BaseWearosViewModel.y(this, "setupPattern", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.n9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockViewModel.Q((LockScreenSetupStep) obj);
            }
        }, 4, null);
    }

    public final void R() {
        BaseWearosViewModel.y(this, "setupPin", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.m9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockViewModel.S((LockScreenSetupStep) obj);
            }
        }, 4, null);
    }

    public final void T() {
        BaseWearosViewModel.y(this, "skip", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.l9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockViewModel.U((LockScreenSetupStep) obj);
            }
        }, 4, null);
    }
}
