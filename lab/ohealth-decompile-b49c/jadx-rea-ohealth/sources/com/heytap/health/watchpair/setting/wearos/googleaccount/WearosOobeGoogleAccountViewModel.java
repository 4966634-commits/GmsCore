package com.heytap.health.watchpair.setting.wearos.googleaccount;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.googleaccount.WearosOobeGoogleAccountViewModel;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u0005J\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0015\u001a\u00020\u00108\u0014X\u0094D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/googleaccount/WearosOobeGoogleAccountViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "M", "(Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep;)Landroidx/lifecycle/LiveData;", "", "N", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep$Status;", "P", "R", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosOobeGoogleAccountViewModel extends BaseWearosViewModel<GoogleAccountsSetupStep, GoogleAccountsSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosOobeGoogleAccountViewModel";

    public static final Unit O(GoogleAccountsSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.finish();
        return Unit.INSTANCE;
    }

    public static final Unit Q(GoogleAccountsSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.transferGoogleAccounts();
        return Unit.INSTANCE;
    }

    public static final Unit S(GoogleAccountsSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.skip();
        return Unit.INSTANCE;
    }

    public static final GoogleAccountsSetupStep.Status U(WearosOobeGoogleAccountViewModel wearosOobeGoogleAccountViewModel, GoogleAccountsSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GoogleAccountsSetupStep.Status currentValue = it.getStatus().getCurrentValue();
        gp4.d(wearosOobeGoogleAccountViewModel.getTAG(), "startSyncGoogleAccount state:" + currentValue);
        if (Intrinsics.areEqual(GoogleAccountsSetupStep.Status.NotStarted.INSTANCE, currentValue)) {
            it.transferGoogleAccounts();
        }
        return currentValue;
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
    public LiveData<GoogleAccountsSetupStep.Status> C(@NotNull GoogleAccountsSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return setup.getStatus().toLiveData();
    }

    public final void N() {
        BaseWearosViewModel.y(this, "onSuccess", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.map
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountViewModel.O((GoogleAccountsSetupStep) obj);
            }
        }, 4, null);
    }

    public final void P() {
        BaseWearosViewModel.y(this, "reStartSyncGoogleAccount", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.kap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountViewModel.Q((GoogleAccountsSetupStep) obj);
            }
        }, 4, null);
    }

    public final void R() {
        BaseWearosViewModel.y(this, "skip", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.lap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountViewModel.S((GoogleAccountsSetupStep) obj);
            }
        }, 4, null);
    }

    @Nullable
    public final GoogleAccountsSetupStep.Status T() {
        return (GoogleAccountsSetupStep.Status) BaseWearosViewModel.y(this, "startSyncGoogleAccount", null, false, new Function1() { // from class: com.oplus.aiunit.vision.nap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountViewModel.U(this.i, (GoogleAccountsSetupStep) obj);
            }
        }, 4, null);
    }
}
