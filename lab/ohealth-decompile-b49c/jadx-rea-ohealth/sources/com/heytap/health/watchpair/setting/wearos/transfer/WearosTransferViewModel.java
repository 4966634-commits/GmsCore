package com.heytap.health.watchpair.setting.wearos.transfer;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.transfer.WearosTransferViewModel;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\n8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/transfer/WearosTransferViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "P", "(Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep;)Landroidx/lifecycle/LiveData;", "", IDeviceEvent.FLAG_MAC, "", "Q", "(Ljava/lang/String;)V", "", "L", "()Z", "N", "()Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosTransferViewModel extends BaseWearosViewModel<PhoneSwitchingSetupStep, PhoneSwitchingSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosTransferViewModel";

    public static final boolean M(WearosTransferViewModel wearosTransferViewModel, PhoneSwitchingSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsAvailable = it.isAvailable();
        gp4.d(wearosTransferViewModel.getTAG(), "checkSetupIsAvailable:" + zIsAvailable);
        return zIsAvailable;
    }

    public static final PhoneSwitchingSetupStep.Status O(PhoneSwitchingSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getStatus().getCurrentValue();
    }

    public static final Unit R(String str, PhoneSwitchingSetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        g5d.k(jf8.a(), str, 18);
        it.finish();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: B, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    public final boolean L() {
        return ((Boolean) BaseWearosViewModel.y(this, "checkSetupAvailable", Boolean.FALSE, false, new Function1() { // from class: com.oplus.aiunit.vision.ybp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WearosTransferViewModel.M(this.i, (PhoneSwitchingSetupStep) obj));
            }
        }, 4, null)).booleanValue();
    }

    @Nullable
    public final PhoneSwitchingSetupStep.Status N() {
        return (PhoneSwitchingSetupStep.Status) BaseWearosViewModel.y(this, "getTransferStatus", null, false, new Function1() { // from class: com.oplus.aiunit.vision.xbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferViewModel.O((PhoneSwitchingSetupStep) obj);
            }
        }, 4, null);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public LiveData<PhoneSwitchingSetupStep.Status> C(@NotNull PhoneSwitchingSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return setup.getStatus().toLiveData();
    }

    public final void Q(@NotNull final String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BaseWearosViewModel.y(this, getTAG() + "-onSuccess", Unit.INSTANCE, false, new Function1() { // from class: com.oplus.aiunit.vision.zbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferViewModel.R(mac, (PhoneSwitchingSetupStep) obj);
            }
        }, 4, null);
    }
}
