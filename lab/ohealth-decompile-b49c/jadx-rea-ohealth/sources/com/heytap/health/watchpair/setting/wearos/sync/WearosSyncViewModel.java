package com.heytap.health.watchpair.setting.wearos.sync;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncViewModel;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/sync/WearosSyncViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "M", "(Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep;)Landroidx/lifecycle/LiveData;", "", "N", "", "K", "()Z", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosSyncViewModel extends BaseWearosViewModel<ExitSetupStep, ExitSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosSyncViewModel";

    public static final boolean L(WearosSyncViewModel wearosSyncViewModel, ExitSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ExitSetupStep.Status currentValue = it.getStatus().getCurrentValue();
        gp4.d(wearosSyncViewModel.getTAG(), "checkIsSuccess currentValue:" + currentValue + " available:" + it.isAvailable());
        return Intrinsics.areEqual(ExitSetupStep.Status.Success.INSTANCE, currentValue);
    }

    public static final Unit O(ExitSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.finish();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: B, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    public final boolean K() {
        return ((Boolean) BaseWearosViewModel.y(this, "checkIsSuccess", Boolean.FALSE, false, new Function1() { // from class: com.oplus.aiunit.vision.dbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WearosSyncViewModel.L(this.i, (ExitSetupStep) obj));
            }
        }, 4, null)).booleanValue();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public LiveData<ExitSetupStep.Status> C(@NotNull ExitSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return setup.getStatus().toLiveData();
    }

    public final void N() {
        BaseWearosViewModel.y(this, "onSyncDone", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.ebp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosSyncViewModel.O((ExitSetupStep) obj);
            }
        }, 4, null);
    }
}
