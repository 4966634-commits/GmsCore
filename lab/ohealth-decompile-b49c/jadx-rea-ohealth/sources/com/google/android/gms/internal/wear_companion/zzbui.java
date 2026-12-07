package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbui implements zzgnw {
    private final PackageManager zza;
    private final zzgzz zzb;
    private final zzbla zzc;
    private final zzbmi zzd;
    private final zzdbp zze;
    private boolean zzf;
    private Boolean zzg;
    private Job zzh;
    private boolean zzi;

    public zzbui(PackageManager packageManager, zzgzz setupState, zzbla messageClientSender, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = packageManager;
        this.zzb = setupState;
        this.zzc = messageClientSender;
        this.zzd = mainCoroutineDispatcher;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 30);
        sb.append("[PreloadedAssistantsFetcher](");
        sb.append(iHashCode);
        sb.append(")");
        this.zze = zzdbpVarZza.zzb(sb.toString());
    }

    public static final /* synthetic */ void zze(zzbui zzbuiVar, byte[] bArr) {
        try {
            zzana zzanaVarZzb = zzana.zzb(bArr);
            Intrinsics.checkNotNullExpressionValue(zzanaVarZzb, "parseFrom(...)");
            final List listZza = zzanaVarZzb.zza();
            zzgzz zzgzzVar = zzbuiVar.zzb;
            Intrinsics.checkNotNull(listZza);
            zzgzzVar.zzac(zzipa.zza(listZza));
            zzbuiVar.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbtt
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    List list = listZza;
                    new StringBuilder(String.valueOf(list).length() + 22);
                    Objects.toString(list);
                    return "preloaded assistants: ".concat(String.valueOf(list));
                }
            });
        } catch (zzjkj e) {
            zzbuiVar.zze.zzd(e, zzbts.zza);
        }
    }

    public static /* synthetic */ String zzg(SetupEngine.SetupStepChange setupStepChange, zzbui zzbuiVar) {
        boolean z = zzbuiVar.zzf;
        StringBuilder sb = new StringBuilder(String.valueOf(setupStepChange).length() + 28 + String.valueOf(z).length() + 31);
        sb.append("OnStepChanged: ");
        sb.append(setupStepChange);
        sb.append(", isFetched: ");
        sb.append(z);
        sb.append(", reset because setup completed");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(final SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        if (change.getCurrentStep() == null) {
            this.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbue
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzbui.zzg(change, this);
                }
            });
            Job job = this.zzh;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.zzf = false;
            this.zzi = false;
            this.zzg = null;
            return;
        }
        if (this.zzf) {
            return;
        }
        zzdbp zzdbpVar = this.zze;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbtr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupEngine.SetupStepChange setupStepChange = change;
                new StringBuilder(String.valueOf(setupStepChange).length() + 15);
                Objects.toString(setupStepChange);
                return "onStepChanged: ".concat(String.valueOf(setupStepChange));
            }
        });
        zzgzz zzgzzVar = this.zzb;
        if (zzgzzVar.isPhoneSwitching()) {
            zzdbpVar.zzg(zzbtv.zza);
            this.zzf = true;
            return;
        }
        if (zzgzzVar.zzN()) {
            zzdbpVar.zzg(zzbtw.zza);
            this.zzf = true;
            return;
        }
        if (zzgzzVar.zzA()) {
            zzdbpVar.zzg(zzbtx.zza);
            this.zzf = true;
            return;
        }
        if (this.zzi && !zzbte.zzc(zzgzzVar)) {
            zzdbpVar.zzg(zzbty.zza);
            this.zzf = true;
            return;
        }
        if (!this.zzi) {
            if (!(change.getCurrentStep() instanceof WatchConnectionSetupStep)) {
                zzdbpVar.zzg(zzbtz.zza);
                return;
            } else {
                this.zzi = true;
                zzdbpVar.zzg(zzbua.zza);
                return;
            }
        }
        if (this.zzg == null) {
            this.zzg = Boolean.valueOf(zzbte.zza(this.zza));
        }
        if (Intrinsics.areEqual(this.zzg, Boolean.FALSE)) {
            zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbub
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "Stopped because agsa not available, version: ".concat(zzbte.zzb(this.zza.zza));
                }
            });
            this.zzf = true;
            return;
        }
        Job job2 = this.zzh;
        if (job2 != null && !job2.isCompleted()) {
            zzdbpVar.zzg(zzbud.zza);
            return;
        }
        zzdbpVar.zzg(zzbuc.zza);
        this.zzh = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd.zza()), null, null, new zzbuh(this, zzgzzVar.zzaq().getPeerId(), null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        final boolean zContains = setupSteps.contains(StepType.GOOGLE_ASSISTANT);
        this.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbtu
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z = zContains;
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 22);
                sb.append("applies to this flow: ");
                sb.append(z);
                return sb.toString();
            }
        });
        return zContains;
    }
}
