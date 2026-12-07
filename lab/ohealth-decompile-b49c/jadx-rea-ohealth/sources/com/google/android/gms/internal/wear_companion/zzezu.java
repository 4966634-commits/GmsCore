package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzezu {
    public static final zzezt zza = new zzezt(null);
    private final Integer zzA;
    private final Integer zzB;
    private final String zzb;
    private final CharSequence zzc;
    private final int zzd;
    private final long zze;
    private final boolean zzf;
    private final Integer zzg;
    private final Integer zzh;
    private final List zzi;
    private final List zzj;
    private final boolean zzk;
    private final boolean zzl;
    private final CharSequence zzm;
    private final boolean zzn;
    private final zzixb zzo;
    private final CharSequence zzp;
    private final CharSequence zzq;
    private final CharSequence zzr;
    private final CharSequence zzs;
    private final Boolean zzt;
    private final List zzu;
    private final List zzv;
    private final Integer zzw;
    private final Integer zzx;
    private final Boolean zzy;
    private final Integer zzz;

    public zzezu(String key, CharSequence charSequence, int i, long j, boolean z, Integer num, Integer num2, List actionIntentIds, List wearableActionIntentIds, boolean z2, boolean z3, CharSequence charSequence2, boolean z4, zzixb styleDimension, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, Boolean bool, List list, List list2, Integer num3, Integer num4, Boolean bool2, Integer num5, Integer num6, Integer num7) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(actionIntentIds, "actionIntentIds");
        Intrinsics.checkNotNullParameter(wearableActionIntentIds, "wearableActionIntentIds");
        Intrinsics.checkNotNullParameter(styleDimension, "styleDimension");
        this.zzb = key;
        this.zzc = charSequence;
        this.zzd = i;
        this.zze = j;
        this.zzf = z;
        this.zzg = num;
        this.zzh = num2;
        this.zzi = actionIntentIds;
        this.zzj = wearableActionIntentIds;
        this.zzk = z2;
        this.zzl = z3;
        this.zzm = charSequence2;
        this.zzn = z4;
        this.zzo = styleDimension;
        this.zzp = charSequence3;
        this.zzq = charSequence4;
        this.zzr = charSequence5;
        this.zzs = charSequence6;
        this.zzt = bool;
        this.zzu = list;
        this.zzv = list2;
        this.zzw = num3;
        this.zzx = num4;
        this.zzy = bool2;
        this.zzz = num5;
        this.zzA = num6;
        this.zzB = num7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzezu)) {
            return false;
        }
        zzezu zzezuVar = (zzezu) obj;
        return Intrinsics.areEqual(this.zzb, zzezuVar.zzb) && Intrinsics.areEqual(this.zzc, zzezuVar.zzc) && this.zzd == zzezuVar.zzd && this.zze == zzezuVar.zze && this.zzf == zzezuVar.zzf && Intrinsics.areEqual(this.zzg, zzezuVar.zzg) && Intrinsics.areEqual(this.zzh, zzezuVar.zzh) && Intrinsics.areEqual(this.zzi, zzezuVar.zzi) && Intrinsics.areEqual(this.zzj, zzezuVar.zzj) && this.zzk == zzezuVar.zzk && this.zzl == zzezuVar.zzl && Intrinsics.areEqual(this.zzm, zzezuVar.zzm) && this.zzn == zzezuVar.zzn && this.zzo == zzezuVar.zzo && Intrinsics.areEqual(this.zzp, zzezuVar.zzp) && Intrinsics.areEqual(this.zzq, zzezuVar.zzq) && Intrinsics.areEqual(this.zzr, zzezuVar.zzr) && Intrinsics.areEqual(this.zzs, zzezuVar.zzs) && Intrinsics.areEqual(this.zzt, zzezuVar.zzt) && Intrinsics.areEqual(this.zzu, zzezuVar.zzu) && Intrinsics.areEqual(this.zzv, zzezuVar.zzv) && Intrinsics.areEqual(this.zzw, zzezuVar.zzw) && Intrinsics.areEqual(this.zzx, zzezuVar.zzx) && Intrinsics.areEqual(this.zzy, zzezuVar.zzy) && Intrinsics.areEqual(this.zzz, zzezuVar.zzz) && Intrinsics.areEqual(this.zzA, zzezuVar.zzA) && Intrinsics.areEqual(this.zzB, zzezuVar.zzB);
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() * 31;
        CharSequence charSequence = this.zzc;
        int iHashCode2 = (((((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.zzd)) * 31) + Long.hashCode(this.zze)) * 31) + Boolean.hashCode(this.zzf)) * 31;
        Integer num = this.zzg;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.zzh;
        int iHashCode4 = (((((((((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.zzi.hashCode()) * 31) + this.zzj.hashCode()) * 31) + Boolean.hashCode(this.zzk)) * 31) + Boolean.hashCode(this.zzl)) * 31;
        CharSequence charSequence2 = this.zzm;
        int iHashCode5 = (((((iHashCode4 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + Boolean.hashCode(this.zzn)) * 31) + this.zzo.hashCode()) * 31;
        CharSequence charSequence3 = this.zzp;
        int iHashCode6 = (iHashCode5 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.zzq;
        int iHashCode7 = (iHashCode6 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
        CharSequence charSequence5 = this.zzr;
        int iHashCode8 = (iHashCode7 + (charSequence5 == null ? 0 : charSequence5.hashCode())) * 31;
        CharSequence charSequence6 = this.zzs;
        int iHashCode9 = (iHashCode8 + (charSequence6 == null ? 0 : charSequence6.hashCode())) * 31;
        Boolean bool = this.zzt;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        List list = this.zzu;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.zzv;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.zzw;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.zzx;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool2 = this.zzy;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num5 = this.zzz;
        int iHashCode16 = (iHashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.zzA;
        int iHashCode17 = (iHashCode16 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.zzB;
        return iHashCode17 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        CharSequence charSequence = this.zzc;
        int length2 = String.valueOf(charSequence).length();
        int i = this.zzd;
        int length3 = String.valueOf(i).length();
        long j = this.zze;
        int length4 = String.valueOf(j).length();
        boolean z = this.zzf;
        int length5 = String.valueOf(z).length();
        Integer num = this.zzg;
        int length6 = String.valueOf(num).length();
        Integer num2 = this.zzh;
        int length7 = String.valueOf(num2).length();
        List list = this.zzi;
        int length8 = list.toString().length();
        List list2 = this.zzj;
        int length9 = list2.toString().length();
        boolean z2 = this.zzk;
        int length10 = String.valueOf(z2).length();
        boolean z3 = this.zzl;
        int length11 = String.valueOf(z3).length();
        CharSequence charSequence2 = this.zzm;
        int length12 = String.valueOf(charSequence2).length();
        boolean z4 = this.zzn;
        int length13 = String.valueOf(z4).length();
        zzixb zzixbVar = this.zzo;
        int length14 = String.valueOf(zzixbVar).length();
        CharSequence charSequence3 = this.zzp;
        int length15 = String.valueOf(charSequence3).length();
        int i2 = length + 25 + length2 + 8 + length3 + 17 + length4 + 11 + length5 + 26 + length6 + 26 + length7 + 18 + length8 + 26 + length9 + 18 + length10 + 23 + length11 + 20 + length12 + 31 + length13 + 17 + length14;
        Integer num3 = this.zzA;
        Integer num4 = this.zzz;
        Boolean bool = this.zzy;
        Integer num5 = this.zzx;
        Integer num6 = this.zzw;
        List list3 = this.zzv;
        List list4 = this.zzu;
        Boolean bool2 = this.zzt;
        CharSequence charSequence4 = this.zzs;
        CharSequence charSequence5 = this.zzr;
        CharSequence charSequence6 = this.zzq;
        Integer num7 = this.zzB;
        StringBuilder sb = new StringBuilder(i2 + 7 + length15 + 10 + String.valueOf(charSequence6).length() + 11 + String.valueOf(charSequence5).length() + 10 + String.valueOf(charSequence4).length() + 26 + String.valueOf(bool2).length() + 19 + String.valueOf(list4).length() + 17 + String.valueOf(list3).length() + 11 + String.valueOf(num6).length() + 14 + String.valueOf(num5).length() + 21 + String.valueOf(bool).length() + 36 + String.valueOf(num4).length() + 34 + String.valueOf(num3).length() + 32 + String.valueOf(num7).length() + 1);
        sb.append("CachedItem(key=");
        sb.append(str);
        sb.append(", subText=");
        sb.append((Object) charSequence);
        sb.append(", color=");
        sb.append(i);
        sb.append(", whenTimeMillis=");
        sb.append(j);
        sb.append(", showWhen=");
        sb.append(z);
        sb.append(", smallIconBitmapHashCode=");
        sb.append(num);
        sb.append(", largeIconBitmapHashCode=");
        sb.append(num2);
        sb.append(", actionIntentIds=");
        sb.append(list);
        sb.append(", wearableActionIntentIds=");
        sb.append(list2);
        sb.append(", showChronometer=");
        sb.append(z2);
        sb.append(", chronometerCountDown=");
        sb.append(z3);
        sb.append(", shortCriticalText=");
        sb.append((Object) charSequence2);
        sb.append(", hasPromotableCharacteristics=");
        sb.append(z4);
        sb.append(", styleDimension=");
        sb.append(zzixbVar);
        sb.append(", body=");
        sb.append((Object) charSequence3);
        sb.append(", bigText=");
        sb.append((Object) charSequence6);
        sb.append(", bigTitle=");
        sb.append((Object) charSequence5);
        sb.append(", summary=");
        sb.append((Object) charSequence4);
        sb.append(", isProgressIndeterminate=");
        sb.append(bool2);
        sb.append(", progressSegments=");
        sb.append(list4);
        sb.append(", progressPoints=");
        sb.append(list3);
        sb.append(", progress=");
        sb.append(num6);
        sb.append(", progressMax=");
        sb.append(num5);
        sb.append(", isStyledByProgress=");
        sb.append(bool);
        sb.append(", progressTrackerIconBitmapHashCode=");
        sb.append(num4);
        sb.append(", progressStartIconBitmapHashCode=");
        sb.append(num3);
        sb.append(", progressEndIconBitmapHashCode=");
        sb.append(num7);
        sb.append(")");
        return sb.toString();
    }

    public final CharSequence zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final long zzc() {
        return this.zze;
    }

    public final boolean zzd() {
        return this.zzf;
    }

    public final Integer zze() {
        return this.zzg;
    }

    public final Integer zzf() {
        return this.zzh;
    }

    public final List zzg() {
        return this.zzi;
    }

    public final List zzh() {
        return this.zzj;
    }

    public final boolean zzi() {
        return this.zzk;
    }

    public final boolean zzj() {
        return this.zzl;
    }

    public final CharSequence zzk() {
        return this.zzm;
    }

    public final boolean zzl() {
        return this.zzn;
    }

    public final zzixb zzm() {
        return this.zzo;
    }

    public final CharSequence zzn() {
        return this.zzp;
    }

    public final CharSequence zzo() {
        return this.zzq;
    }

    public final CharSequence zzp() {
        return this.zzr;
    }

    public final CharSequence zzq() {
        return this.zzs;
    }

    public final Boolean zzr() {
        return this.zzt;
    }

    public final List zzs() {
        return this.zzu;
    }

    public final List zzt() {
        return this.zzv;
    }

    public final Integer zzu() {
        return this.zzw;
    }

    public final Integer zzv() {
        return this.zzz;
    }

    public final Integer zzw() {
        return this.zzA;
    }

    public final Integer zzx() {
        return this.zzB;
    }
}
