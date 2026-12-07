package com.google.android.gms.smartdevice.quickstart;

import androidx.annotation.Nullable;
import com.google.android.gms.smartdevice.d2d.VerificationInfo;
import com.oplus.aiunit.vision.ise;
import java.util.ArrayList;

/* loaded from: classes3.dex */
final class zze {
    private int zza;

    @Nullable
    private String zzb;

    @Nullable
    private VerificationInfo zzc;
    private int zzd;
    private boolean zze;

    @Nullable
    private ArrayList zzf;
    private int zzg;

    @Nullable
    private String zzh;
    private boolean zzi;

    public final zze zza(ArrayList arrayList) {
        ise.m(arrayList, "Accounts cannot be null");
        this.zzf = arrayList;
        return this;
    }

    public final zze zzb(String str) {
        ise.m(str, "Deeplink URL cannot be null");
        this.zzb = str;
        return this;
    }

    public final zze zzc(int i) {
        this.zza = i;
        return this;
    }

    public final zze zzd(boolean z) {
        this.zze = z;
        return this;
    }

    public final zze zze(String str) {
        ise.m(str, "Restore account cannot be null");
        this.zzh = str;
        return this;
    }

    public final zze zzf(@SourceRestoreAnytimeEligibility int i) {
        this.zzd = i;
        return this;
    }

    public final zze zzg(int i) {
        this.zzg = i;
        return this;
    }

    public final zze zzh(VerificationInfo verificationInfo) {
        ise.m(verificationInfo, "VerificationInfo cannot be null");
        this.zzc = verificationInfo;
        return this;
    }

    public final zze zzi(boolean z) {
        this.zzi = z;
        return this;
    }

    public final QuickStartTargetEventData zzj() {
        return new QuickStartTargetEventData(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }
}
