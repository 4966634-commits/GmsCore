package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzhli extends zzhle {
    public static final zzhlf zza = new zzhlf(null);
    private static final zzdbp zzl = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[TermsOfServiceSetupStepRestricted]");
    private final zzgzz zzb;
    private final zzgnx zzc;
    private final zzbmi zzd;
    private final PackageManager zze;
    private final zzfld zzf;
    private final zzbpg zzg;
    private StepCompletionProvider zzh;
    private Job zzi;
    private final Object zzj;
    private final ValueStream zzk;
    private final zzhtl zzm;
    private final zzdrl zzn;

    public zzhli(zzhtl termsApiInternal, zzgzz setupStateInternal, zzgnx setupLogger, zzbmi mainCoroutineDispatcher, PackageManager packageManager, zzdrl featureFlags, zzfld cloudSyncManager) {
        Intrinsics.checkNotNullParameter(termsApiInternal, "termsApiInternal");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        this.zzm = termsApiInternal;
        this.zzb = setupStateInternal;
        this.zzc = setupLogger;
        this.zzd = mainCoroutineDispatcher;
        this.zze = packageManager;
        this.zzn = featureFlags;
        this.zzf = cloudSyncManager;
        zzbpg zzbpgVar = new zzbpg(zzhlb.zza);
        this.zzg = zzbpgVar;
        this.zzj = new Object();
        this.zzk = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zzb.isPhoneSwitching();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzdbp zzdbpVar = zzl;
        zzdbpVar.zzj(zzhlh.zza);
        this.zzi = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        final zzhlb status = zzhlb.zza;
        Intrinsics.checkNotNullParameter(status, "status");
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhlg
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzhlf zzhlfVar = zzhli.zza;
                zzhld zzhldVar = status;
                new StringBuilder(zzhldVar.toString().length() + 16);
                zzhldVar.toString();
                return "Status updated: ".concat(zzhldVar.toString());
            }
        });
        synchronized (this.zzj) {
            try {
                zzhlc zzhlcVar = zzhlc.zza;
                if (Intrinsics.areEqual(status, zzhlcVar) && Intrinsics.areEqual(this.zzg.zza(), zzhlcVar)) {
                    throw new IllegalStateException("Operation already in progress");
                }
                this.zzg.zzb(status);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzh = stepCompletionProvider;
    }
}
