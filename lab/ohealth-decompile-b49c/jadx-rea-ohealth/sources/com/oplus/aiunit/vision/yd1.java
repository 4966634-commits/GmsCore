package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.heytap.health.base.BaseOobeActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0015¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b#\u0010\bR\u001a\u0010%\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b$\u0010\bR\"\u0010*\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b \u0010\u0018¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/yd1;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "", "deviceMac", "deviceModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "", "finish", "()V", CmcdData.STREAMING_FORMAT_HLS, "", "isAvailable", "()Z", "k", "Landroid/content/Intent;", "intent", "b", "(Landroid/content/Intent;)V", "Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;", "stepCompletionProvider", "onStepStarted", "(Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;)V", "j", "onStepStopped", "cleanup", "Ljava/lang/Class;", "Lcom/heytap/health/base/BaseOobeActivity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Class;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "d", "e", "g", "TAG", CmcdData.STREAM_TYPE_LIVE, "Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;", "f", "()Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;", "mStepCompletionProvider", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseSetup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSetup.kt\ncom/heytap/health/wearos/customsetup/BaseSetup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes2.dex */
public abstract class yd1 implements SetupStep {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String deviceMac;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String deviceModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: l, reason: from kotlin metadata */
    public StepCompletionProvider mStepCompletionProvider;

    public yd1(@NotNull String deviceMac, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        this.deviceMac = deviceMac;
        this.deviceModel = deviceModel;
        this.TAG = "oobe#" + c();
    }

    @NotNull
    public abstract Class<? extends BaseOobeActivity> a();

    @CallSuper
    public void b(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @NotNull
    public abstract String c();

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public void cleanup() {
        gp4.d(this.TAG, "cleanup");
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final StepCompletionProvider f() {
        StepCompletionProvider stepCompletionProvider = this.mStepCompletionProvider;
        if (stepCompletionProvider != null) {
            return stepCompletionProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStepCompletionProvider");
        return null;
    }

    public final void finish() {
        gp4.d(this.TAG, "finish");
        f().finish();
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public final void h() {
        gp4.d(this.TAG, "navigateBack");
        f().navigateBack();
    }

    public final void i(@NotNull StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "<set-?>");
        this.mStepCompletionProvider = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public boolean isAvailable() {
        return true;
    }

    public void j() {
        k();
    }

    public final void k() {
        gp4.d(this.TAG, "startActivity to " + a());
        Context contextL = bt.j().l();
        if (contextL == null) {
            contextL = jf8.a();
        }
        if (bt.j().l() == null) {
            jf8.a();
        }
        Intent intent = new Intent(contextL, a());
        b(intent);
        intent.addFlags(335544320);
        contextL.startActivity(intent);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    @CallSuper
    public void onStepStarted(@NotNull StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        gp4.d(this.TAG, "onStepStarted");
        i(stepCompletionProvider);
        j();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public void onStepStopped() {
        bt.j().g(a());
        gp4.d(this.TAG, "onStepStopped");
    }
}
