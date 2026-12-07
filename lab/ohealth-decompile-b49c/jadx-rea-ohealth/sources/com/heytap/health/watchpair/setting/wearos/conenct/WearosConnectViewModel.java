package com.heytap.health.watchpair.setting.wearos.conenct;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005R\u001a\u0010\u0011\u001a\u00020\f8\u0014X\u0094D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/conenct/WearosConnectViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "I", "(Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep;)Landroidx/lifecycle/LiveData;", "", "K", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosConnectViewModel extends BaseWearosViewModel<WatchConnectionSetupStep, WatchConnectionSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosConnectViewModel";

    public static final Unit L(WatchConnectionSetupStep it) {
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

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public LiveData<WatchConnectionSetupStep.Status> C(@NotNull WatchConnectionSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return setup.getStatus().toLiveData();
    }

    public final void K() {
        BaseWearosViewModel.y(this, "onSuccess", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.z7p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosConnectViewModel.L((WatchConnectionSetupStep) obj);
            }
        }, 4, null);
    }
}
