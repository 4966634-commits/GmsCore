package com.heytap.health.watchpair.setting.wearos.singlepermission;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.PermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionViewModel;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.aiunit.vision.z64;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\f\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0005R\u001a\u0010\u0013\u001a\u00020\u000e8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionViewModel;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep$Status;", "<init>", "()V", "setup", "Landroidx/lifecycle/LiveData;", "I", "(Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep;)Landroidx/lifecycle/LiveData;", "", "K", "M", "N", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "B", "()Ljava/lang/String;", "TAG", "", "n", "Z", "skiped", "o", "Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep;", "setUp", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", TtmlNode.TAG_P, "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "streamDisposable", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosSinglePermissionViewModel extends BaseWearosViewModel<PermissionSetupStep, PermissionSetupStep.Status> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosSinglePermissionViewModel";

    /* renamed from: n, reason: from kotlin metadata */
    public boolean skiped;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public PermissionSetupStep setUp;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public StreamDisposable streamDisposable;

    public static final Unit L(WearosSinglePermissionViewModel wearosSinglePermissionViewModel, PermissionSetupStep.Status value) {
        PermissionSetupStep permissionSetupStep;
        Intrinsics.checkNotNullParameter(value, "value");
        if (((value instanceof PermissionSetupStep.Status.Success) || (value instanceof PermissionSetupStep.Status.Failed)) && (permissionSetupStep = wearosSinglePermissionViewModel.setUp) != null) {
            permissionSetupStep.finish();
        }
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
    public LiveData<PermissionSetupStep.Status> C(@NotNull PermissionSetupStep setup) {
        Intrinsics.checkNotNullParameter(setup, "setup");
        return new MutableLiveData();
    }

    public final void K() {
        ValueStream<PermissionSetupStep.Status> status;
        StreamDisposable streamDisposable;
        SetupStep setupStepH = SetupNavigator.INSTANCE.a(z64.a.a()).h();
        StreamDisposable streamDisposableSubscribe = null;
        this.setUp = setupStepH != null ? (PermissionSetupStep) setupStepH : null;
        StreamDisposable streamDisposable2 = this.streamDisposable;
        if (streamDisposable2 != null && !streamDisposable2.isDisposed() && (streamDisposable = this.streamDisposable) != null) {
            streamDisposable.dispose();
        }
        PermissionSetupStep permissionSetupStep = this.setUp;
        if (permissionSetupStep != null && (status = permissionSetupStep.getStatus()) != null) {
            streamDisposableSubscribe = status.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.abp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearosSinglePermissionViewModel.L(this.i, (PermissionSetupStep.Status) obj);
                }
            });
        }
        this.streamDisposable = streamDisposableSubscribe;
    }

    public final void M() {
        if (this.skiped) {
            N();
            return;
        }
        PermissionSetupStep permissionSetupStep = this.setUp;
        if (permissionSetupStep != null) {
            permissionSetupStep.requestPermission();
        }
    }

    public final void N() {
        StreamDisposable streamDisposable;
        this.skiped = true;
        PermissionSetupStep permissionSetupStep = this.setUp;
        if (permissionSetupStep != null) {
            permissionSetupStep.skip();
        }
        StreamDisposable streamDisposable2 = this.streamDisposable;
        if (streamDisposable2 == null || streamDisposable2.isDisposed() || (streamDisposable = this.streamDisposable) == null) {
            return;
        }
        streamDisposable.dispose();
    }
}
