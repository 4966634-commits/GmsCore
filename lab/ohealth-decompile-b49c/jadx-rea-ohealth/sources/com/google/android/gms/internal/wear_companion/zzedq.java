package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzedq {
    public static final zzedp zza = new zzedp(null);
    private final int zzb;
    private final zzzs zzc;
    private final List zzd;
    private final String zze;
    private final Set zzf;
    private final long zzg;

    public zzedq(int i, zzzs subscriptionRequest, List stateHolders, String str, Set usedSubscriptionNames) {
        Duration duration;
        Intrinsics.checkNotNullParameter(subscriptionRequest, "subscriptionRequest");
        Intrinsics.checkNotNullParameter(stateHolders, "stateHolders");
        Intrinsics.checkNotNullParameter(usedSubscriptionNames, "usedSubscriptionNames");
        this.zzb = i;
        this.zzc = subscriptionRequest;
        this.zzd = stateHolders;
        this.zze = str;
        this.zzf = usedSubscriptionNames;
        List listZzd = subscriptionRequest.zzd();
        Intrinsics.checkNotNullExpressionValue(listZzd, "getSubscriptionsList(...)");
        Iterator it = listZzd.iterator();
        if (it.hasNext()) {
            zzzm zzzmVar = (zzzm) it.next();
            zzedp zzedpVar = zza;
            zzjiq zzjiqVarZze = zzzmVar.zzd().zze();
            Intrinsics.checkNotNullExpressionValue(zzjiqVarZze, "getDebounceDurationThreshold(...)");
            Duration durationM6211boximpl = Duration.m6211boximpl(zzedp.zzb(zzedpVar, zzjiqVarZze));
            while (it.hasNext()) {
                zzjiq zzjiqVarZze2 = ((zzzm) it.next()).zzd().zze();
                Intrinsics.checkNotNullExpressionValue(zzjiqVarZze2, "getDebounceDurationThreshold(...)");
                Duration durationM6211boximpl2 = Duration.m6211boximpl(zzedp.zzb(zzedpVar, zzjiqVarZze2));
                if (durationM6211boximpl.compareTo(durationM6211boximpl2) > 0) {
                    durationM6211boximpl = durationM6211boximpl2;
                }
            }
            duration = durationM6211boximpl;
        } else {
            duration = null;
        }
        this.zzg = duration != null ? duration.getRawValue() : Duration.INSTANCE.m6304getZEROUwyO8pc();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzedq)) {
            return false;
        }
        zzedq zzedqVar = (zzedq) obj;
        return this.zzb == zzedqVar.zzb && Intrinsics.areEqual(this.zzc, zzedqVar.zzc) && Intrinsics.areEqual(this.zzd, zzedqVar.zzd) && Intrinsics.areEqual(this.zze, zzedqVar.zze) && Intrinsics.areEqual(this.zzf, zzedqVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = (((Integer.hashCode(this.zzb) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
        String str = this.zze;
        return (((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + this.zzf.hashCode();
    }

    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        zzzs zzzsVar = this.zzc;
        int length2 = String.valueOf(zzzsVar).length();
        List list = this.zzd;
        int length3 = list.toString().length();
        String str = this.zze;
        int length4 = String.valueOf(str).length();
        Set set = this.zzf;
        StringBuilder sb = new StringBuilder(length + 61 + length2 + 15 + length3 + 26 + length4 + 24 + String.valueOf(set).length() + 1);
        sb.append("SubscriptionRequestUpdate(requestIndex=");
        sb.append(i);
        sb.append(", subscriptionRequest=");
        sb.append(zzzsVar);
        sb.append(", stateHolders=");
        sb.append(list);
        sb.append(", lastCommandRequestToken=");
        sb.append(str);
        sb.append(", usedSubscriptionNames=");
        sb.append(set);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzzs zzb() {
        return this.zzc;
    }

    public final List zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zze;
    }

    public final Set zze() {
        return this.zzf;
    }

    public final long zzf() {
        return this.zzg;
    }
}
