package com.google.android.gms.internal.wear_companion;

import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzhri extends WatchOrientationSetupStep {
    public static final zzhre zza = new zzhre(null);
    private static final zzdbp zzl = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("WatchOrientationStep");
    private final CoroutineDispatcher zzb;
    private final zzbla zzc;
    private final zzgzz zzd;
    private final Object zze;

    @GuardedBy("canSetOrientationAndStepCompletionLock")
    private StepCompletionProvider zzf;

    @GuardedBy("canSetOrientationAndStepCompletionLock")
    private final AtomicBoolean zzg;
    private final zzbpg zzh;
    private final zzbpg zzi;
    private final ValueStream zzj;
    private final ValueStream zzk;

    public zzhri(CoroutineDispatcher mainDispatcher, zzbla messageClientSender, zzgzz setupState) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        this.zzb = mainDispatcher;
        this.zzc = messageClientSender;
        this.zzd = setupState;
        this.zze = new Object();
        this.zzg = new AtomicBoolean(false);
        zzbpg zzbpgVar = new zzbpg(WatchOrientationSetupStep.Status.NotStarted.INSTANCE);
        this.zzh = zzbpgVar;
        zzbpg zzbpgVar2 = new zzbpg(new WatchOrientationSetupStep.OrientationSetting(WatchOrientationSetupStep.Side.LEFT, WatchOrientationSetupStep.Side.RIGHT));
        this.zzi = zzbpgVar2;
        this.zzj = zzbpgVar.zzc();
        this.zzk = zzbpgVar2.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final void finish() {
        synchronized (this.zze) {
            try {
                if (!this.zzg.getAndSet(false)) {
                    throw new IllegalStateException("Set Orientation in progress or step already skipped/finished");
                }
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzalo zzaloVarZza = zzals.zza();
        zzaloVarZza.zza(zzalr.zzc);
        zzjjo zzjjoVarZzR = zzaloVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzhrf(this, (zzals) zzjjoVarZzR, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final ValueStream<WatchOrientationSetupStep.OrientationSetting> getCurrentSetting() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final ValueStream<WatchOrientationSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final boolean navigateBack() {
        boolean z;
        synchronized (this.zze) {
            try {
                z = false;
                if (this.zzg.get()) {
                    StepCompletionProvider stepCompletionProvider = this.zzf;
                    if (stepCompletionProvider == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        stepCompletionProvider = null;
                    }
                    if (stepCompletionProvider.navigateBack()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        synchronized (this.zze) {
            this.zzf = stepCompletionProvider;
            this.zzg.set(true);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final void setOrientation(WatchOrientationSetupStep.OrientationSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        synchronized (this.zze) {
            try {
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                if (!stepCompletionProvider.isValid()) {
                    throw new IllegalStateException("Attempted to set the orientation after the step has finished or skipped.");
                }
                if (!this.zzg.getAndSet(false)) {
                    throw new IllegalStateException("Attempted to set the orientation while already in progress.");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzhrh(this, setting, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep
    public final void skip() {
        synchronized (this.zze) {
            try {
                if (!this.zzg.getAndSet(false)) {
                    throw new IllegalStateException("Set Orientation in progress or step already skipped/finished");
                }
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object objZza = this.zzh.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 50);
        sb.append("WatchOrientationSetupStep(available=true, status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
