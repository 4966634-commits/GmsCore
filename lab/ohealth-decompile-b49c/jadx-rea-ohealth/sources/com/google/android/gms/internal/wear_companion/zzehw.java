package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.camera.video.AudioStats;
import com.oplus.aiunit.vision.xh6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzehw implements zzejq {
    private static final String zzA;
    private static final zzehw zzB;
    public static final zzehv zza = new zzehv(null);
    private final String zzb;
    private final String zzc;
    private final zztk zzd;
    private final String zze;
    private final zzedv zzf;
    private final zzedv zzg;
    private final zzub zzh;
    private final Boolean zzi;
    private final zzwr zzj;
    private final zzwo zzk;
    private final Float zzl;
    private final zzwu zzm;
    private final Integer zzn;
    private final zzehu zzo;
    private final List zzp;
    private final List zzq;
    private final zzehy zzr;
    private final Boolean zzs;
    private final Boolean zzt;
    private final Boolean zzu;
    private final zzvh zzv;
    private final List zzw;
    private final Boolean zzx;
    private final zzehs zzy;
    private final Boolean zzz;

    static {
        String strZzb = zzbne.zzb("MediaSessionStateHolder");
        zzbni.zzb(strZzb);
        zzA = strZzb;
        zzB = new zzehw(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public zzehw(String str, String str2, zztk zztkVar, String str3, zzedv zzedvVar, zzedv zzedvVar2, zzub zzubVar, Boolean bool, zzwr zzwrVar, zzwo zzwoVar, Float f, zzwu zzwuVar, Integer num, zzehu zzehuVar, List list, List list2, zzehy zzehyVar, Boolean bool2, Boolean bool3, Boolean bool4, zzvh zzvhVar, List list3, Boolean bool5, zzehs zzehsVar) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zztkVar;
        this.zze = str3;
        this.zzf = zzedvVar;
        this.zzg = zzedvVar2;
        this.zzh = zzubVar;
        this.zzi = bool;
        this.zzj = zzwrVar;
        this.zzk = zzwoVar;
        this.zzl = f;
        this.zzm = zzwuVar;
        this.zzn = num;
        this.zzo = zzehuVar;
        this.zzp = list;
        this.zzq = list2;
        this.zzr = zzehyVar;
        this.zzs = bool2;
        this.zzt = bool3;
        this.zzu = bool4;
        this.zzv = zzvhVar;
        this.zzw = list3;
        this.zzx = bool5;
        this.zzy = zzehsVar;
        if (bool5 != null) {
            bool = bool5;
        } else if (zzwrVar != zzwr.STATE_READY) {
            bool = (zzwrVar != null || Intrinsics.areEqual(bool, Boolean.FALSE)) ? Boolean.FALSE : null;
        }
        this.zzz = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzB(zzehw zzehwVar) {
        double dZzc;
        zzwo zzwoVar = this.zzk;
        zzwo zzwoVar2 = zzehwVar.zzk;
        if (Intrinsics.areEqual(zzwoVar, zzwoVar2)) {
            return true;
        }
        if (zzwoVar == null || zzwoVar2 == null) {
            return false;
        }
        Boolean bool = this.zzz;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Float f = this.zzl;
            Float f2 = null;
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (fFloatValue > 0.0f && Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                    f2 = f;
                }
            }
            if (f2 != null) {
                dZzc = (zzjnu.zzc(zzwoVar2.zzb()) - zzjnu.zzc(zzwoVar.zzb())) * f.floatValue();
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    String str = zzA;
                    if (Log.isLoggable(str, 6)) {
                        Float f3 = this.zzl;
                        StringBuilder sb = new StringBuilder(String.valueOf(bool).length() + 66 + String.valueOf(f3).length() + 1);
                        sb.append("Failed to interpolate position. combinedIsPlaying=");
                        sb.append(bool);
                        sb.append("; playbackSpeed=");
                        sb.append(f3);
                        sb.append(".");
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.e(str, it.next());
                        }
                    }
                    return true;
                }
                dZzc = AudioStats.AUDIO_AMPLITUDE_NONE;
            }
        }
        double dZzd = zzjns.zzd(zzwoVar.zza());
        long jZzd = zzjns.zzd(zzwoVar2.zza());
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m6212compareToLRDsOJo(Duration.m6219getAbsoluteValueUwyO8pc(DurationKt.toDuration((dZzd + dZzc) - ((double) jZzd), DurationUnit.NANOSECONDS)), DurationKt.toDuration(1, DurationUnit.SECONDS)) <= 0;
    }

    public static final /* synthetic */ zzehw zzs(zzehw zzehwVar) {
        zzwu zzwuVar = zzehwVar.zzm;
        Integer num = zzehwVar.zzn;
        zzehu zzehuVar = zzehwVar.zzo;
        List list = zzehwVar.zzp;
        String str = zzehwVar.zzb;
        List list2 = zzehwVar.zzq;
        String str2 = zzehwVar.zzc;
        zzehy zzehyVar = zzehwVar.zzr;
        zztk zztkVar = zzehwVar.zzd;
        Boolean bool = zzehwVar.zzs;
        String str3 = zzehwVar.zze;
        Boolean bool2 = zzehwVar.zzt;
        zzedv zzedvVar = zzehwVar.zzf;
        Boolean bool3 = zzehwVar.zzu;
        zzedv zzedvVar2 = zzehwVar.zzg;
        zzvh zzvhVar = zzehwVar.zzv;
        zzub zzubVar = zzehwVar.zzh;
        List list3 = zzehwVar.zzw;
        return new zzehw(str, str2, zztkVar, str3, zzedvVar, zzedvVar2, zzubVar, zzehwVar.zzi, zzehwVar.zzj, null, null, zzwuVar, num, zzehuVar, list, list2, zzehyVar, bool, bool2, bool3, zzvhVar, list3, zzehwVar.zzx, zzehwVar.zzy);
    }

    public static final /* synthetic */ boolean zzz(zzehw zzehwVar, zzehw zzehwVar2) {
        Float f = zzehwVar.zzl;
        Float f2 = zzehwVar2.zzl;
        if (Intrinsics.areEqual(f, f2)) {
            return true;
        }
        if (f == null || f2 == null) {
            return false;
        }
        return xh6.a(f.floatValue(), f2.floatValue(), 1.0E-5d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzehw)) {
            return false;
        }
        zzehw zzehwVar = (zzehw) obj;
        return Intrinsics.areEqual(this.zzb, zzehwVar.zzb) && Intrinsics.areEqual(this.zzc, zzehwVar.zzc) && Intrinsics.areEqual(this.zzd, zzehwVar.zzd) && Intrinsics.areEqual(this.zze, zzehwVar.zze) && Intrinsics.areEqual(this.zzf, zzehwVar.zzf) && Intrinsics.areEqual(this.zzg, zzehwVar.zzg) && Intrinsics.areEqual(this.zzh, zzehwVar.zzh) && Intrinsics.areEqual(this.zzi, zzehwVar.zzi) && this.zzj == zzehwVar.zzj && Intrinsics.areEqual(this.zzk, zzehwVar.zzk) && Intrinsics.areEqual((Object) this.zzl, (Object) zzehwVar.zzl) && this.zzm == zzehwVar.zzm && Intrinsics.areEqual(this.zzn, zzehwVar.zzn) && Intrinsics.areEqual(this.zzo, zzehwVar.zzo) && Intrinsics.areEqual(this.zzp, zzehwVar.zzp) && Intrinsics.areEqual(this.zzq, zzehwVar.zzq) && Intrinsics.areEqual(this.zzr, zzehwVar.zzr) && Intrinsics.areEqual(this.zzs, zzehwVar.zzs) && Intrinsics.areEqual(this.zzt, zzehwVar.zzt) && Intrinsics.areEqual(this.zzu, zzehwVar.zzu) && Intrinsics.areEqual(this.zzv, zzehwVar.zzv) && Intrinsics.areEqual(this.zzw, zzehwVar.zzw) && Intrinsics.areEqual(this.zzx, zzehwVar.zzx) && Intrinsics.areEqual(this.zzy, zzehwVar.zzy);
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzc;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode * 31;
        zztk zztkVar = this.zzd;
        int iHashCode3 = (((i + iHashCode2) * 31) + (zztkVar == null ? 0 : zztkVar.hashCode())) * 31;
        String str3 = this.zze;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        zzedv zzedvVar = this.zzf;
        int iHashCode5 = (iHashCode4 + (zzedvVar == null ? 0 : zzedvVar.hashCode())) * 31;
        zzedv zzedvVar2 = this.zzg;
        int iHashCode6 = (iHashCode5 + (zzedvVar2 == null ? 0 : zzedvVar2.hashCode())) * 31;
        zzub zzubVar = this.zzh;
        int iHashCode7 = (iHashCode6 + (zzubVar == null ? 0 : zzubVar.hashCode())) * 31;
        Boolean bool = this.zzi;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        zzwr zzwrVar = this.zzj;
        int iHashCode9 = (iHashCode8 + (zzwrVar == null ? 0 : zzwrVar.hashCode())) * 31;
        zzwo zzwoVar = this.zzk;
        int iHashCode10 = (iHashCode9 + (zzwoVar == null ? 0 : zzwoVar.hashCode())) * 31;
        Float f = this.zzl;
        int iHashCode11 = (iHashCode10 + (f == null ? 0 : f.hashCode())) * 31;
        zzwu zzwuVar = this.zzm;
        int iHashCode12 = (iHashCode11 + (zzwuVar == null ? 0 : zzwuVar.hashCode())) * 31;
        Integer num = this.zzn;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        zzehu zzehuVar = this.zzo;
        int iHashCode14 = (iHashCode13 + (zzehuVar == null ? 0 : zzehuVar.hashCode())) * 31;
        List list = this.zzp;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.zzq;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        zzehy zzehyVar = this.zzr;
        int iHashCode17 = (iHashCode16 + (zzehyVar == null ? 0 : zzehyVar.hashCode())) * 31;
        Boolean bool2 = this.zzs;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.zzt;
        int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.zzu;
        int iHashCode20 = (iHashCode19 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        zzvh zzvhVar = this.zzv;
        int iHashCode21 = (iHashCode20 + (zzvhVar == null ? 0 : zzvhVar.hashCode())) * 31;
        List list3 = this.zzw;
        int iHashCode22 = (iHashCode21 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool5 = this.zzx;
        int iHashCode23 = (iHashCode22 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        zzehs zzehsVar = this.zzy;
        return iHashCode23 + (zzehsVar != null ? zzehsVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        int length2 = String.valueOf(str2).length();
        zztk zztkVar = this.zzd;
        int length3 = String.valueOf(zztkVar).length();
        String str3 = this.zze;
        int length4 = String.valueOf(str3).length();
        zzedv zzedvVar = this.zzf;
        int length5 = String.valueOf(zzedvVar).length();
        zzedv zzedvVar2 = this.zzg;
        int length6 = String.valueOf(zzedvVar2).length();
        zzub zzubVar = this.zzh;
        int length7 = String.valueOf(zzubVar).length();
        Boolean bool = this.zzi;
        int length8 = String.valueOf(bool).length();
        zzwr zzwrVar = this.zzj;
        int length9 = String.valueOf(zzwrVar).length();
        zzwo zzwoVar = this.zzk;
        int length10 = String.valueOf(zzwoVar).length();
        Float f = this.zzl;
        int length11 = String.valueOf(f).length();
        zzwu zzwuVar = this.zzm;
        int length12 = String.valueOf(zzwuVar).length();
        Integer num = this.zzn;
        int length13 = String.valueOf(num).length();
        zzehu zzehuVar = this.zzo;
        int length14 = String.valueOf(zzehuVar).length();
        List list = this.zzp;
        int length15 = String.valueOf(list).length();
        List list2 = this.zzq;
        int length16 = String.valueOf(list2).length();
        zzehy zzehyVar = this.zzr;
        int length17 = String.valueOf(zzehyVar).length();
        int i = length + 48 + length2 + 21 + length3 + 19 + length4 + 18 + length5 + 17 + length6 + 15 + length7 + 16 + length8 + 16 + length9 + 19 + length10 + 16 + length11 + 15 + length12 + 24 + length13 + 16 + length14 + 13 + length15 + 16 + length16;
        Boolean bool2 = this.zzx;
        List list3 = this.zzw;
        zzvh zzvhVar = this.zzv;
        Boolean bool3 = this.zzu;
        Boolean bool4 = this.zzt;
        Boolean bool5 = this.zzs;
        zzehs zzehsVar = this.zzy;
        int length18 = i + 17 + length17 + 26 + String.valueOf(bool5).length();
        int length19 = length18 + 22 + String.valueOf(bool4).length() + 26 + String.valueOf(bool3).length() + 18 + String.valueOf(zzvhVar).length() + 17 + String.valueOf(list3).length();
        StringBuilder sb = new StringBuilder(length19 + 12 + String.valueOf(bool2).length() + 24 + String.valueOf(zzehsVar).length() + 1);
        sb.append("MediaSessionStateHolder(sessionId=");
        sb.append(str);
        sb.append(", packageName=");
        sb.append(str2);
        sb.append(", certificateHistory=");
        sb.append(zztkVar);
        sb.append(", applicationLabel=");
        sb.append(str3);
        sb.append(", applicationIcon=");
        sb.append(zzedvVar);
        sb.append(", monochromeIcon=");
        sb.append(zzedvVar2);
        sb.append(", deviceVolume=");
        sb.append(zzubVar);
        sb.append(", playWhenReady=");
        sb.append(bool);
        sb.append(", playbackState=");
        sb.append(zzwrVar);
        sb.append(", playbackPosition=");
        sb.append(zzwoVar);
        sb.append(", playbackSpeed=");
        sb.append(f);
        sb.append(", playbackType=");
        sb.append(zzwuVar);
        sb.append(", currentMediaItemIndex=");
        sb.append(num);
        sb.append(", mediaMetadata=");
        sb.append(zzehuVar);
        sb.append(", queueItems=");
        sb.append(list);
        sb.append(", customActions=");
        sb.append(list2);
        sb.append(", playerCommands=");
        sb.append(zzehyVar);
        sb.append(", reserveSpaceForPrevious=");
        sb.append(bool5);
        sb.append(", reserveSpaceForNext=");
        sb.append(bool4);
        sb.append(", mediaNotificationActive=");
        sb.append(bool3);
        sb.append(", wearMediaBundle=");
        sb.append(zzvhVar);
        sb.append(", selectedRoutes=");
        sb.append(list3);
        sb.append(", isPlaying=");
        sb.append(bool2);
        sb.append(", latestEventTimestamps=");
        sb.append(zzehsVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final /* synthetic */ zzehy zzK() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final /* synthetic */ zzehs zzL() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zzb() {
        return this.zzb;
    }

    public final Set zzc() {
        zzedv zzedvVarZzi;
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        zzedv zzedvVar = this.zzf;
        if (zzedvVar != null) {
            setCreateSetBuilder.add(zzedvVar);
        }
        zzedv zzedvVar2 = this.zzg;
        if (zzedvVar2 != null) {
            setCreateSetBuilder.add(zzedvVar2);
        }
        zzehu zzehuVar = this.zzo;
        if (zzehuVar != null && (zzedvVarZzi = zzehuVar.zzi()) != null) {
            setCreateSetBuilder.add(zzedvVarZzi);
        }
        List list = this.zzq;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzedv zzedvVarZze = ((zzehq) it.next()).zze();
                if (zzedvVarZze != null) {
                    arrayList.add(zzedvVarZze);
                }
            }
            setCreateSetBuilder.addAll(arrayList);
        }
        List list2 = this.zzp;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                zzehu zzehuVarZzd = ((zzeif) it2.next()).zzd();
                zzedv zzedvVarZzi2 = zzehuVarZzd != null ? zzehuVarZzd.zzi() : null;
                if (zzedvVarZzi2 != null) {
                    arrayList2.add(zzedvVarZzi2);
                }
            }
            setCreateSetBuilder.addAll(arrayList2);
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    public final zzsx zzd() {
        zzsw builder = zzsx.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        String value = this.zzb;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
        }
        String value2 = this.zzc;
        if (value2 != null) {
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzb(value2);
        }
        zztk value3 = this.zzd;
        if (value3 != null) {
            Intrinsics.checkNotNullParameter(value3, "value");
            builder.zzc(value3);
        }
        String value4 = this.zze;
        if (value4 != null) {
            Intrinsics.checkNotNullParameter(value4, "value");
            builder.zzd(value4);
        }
        zzedv zzedvVar = this.zzf;
        if (zzedvVar != null) {
            String value5 = zzedvVar.zza();
            Intrinsics.checkNotNullParameter(value5, "value");
            builder.zze(value5);
        }
        zzedv zzedvVar2 = this.zzg;
        if (zzedvVar2 != null) {
            String value6 = zzedvVar2.zza();
            Intrinsics.checkNotNullParameter(value6, "value");
            builder.zzf(value6);
        }
        zzub value7 = this.zzh;
        if (value7 != null) {
            Intrinsics.checkNotNullParameter(value7, "value");
            builder.zzg(value7);
        }
        Boolean bool = this.zzi;
        if (bool != null) {
            builder.zzh(bool.booleanValue());
        }
        zzwr value8 = this.zzj;
        if (value8 != null) {
            Intrinsics.checkNotNullParameter(value8, "value");
            builder.zzi(value8);
        }
        zzwo value9 = this.zzk;
        if (value9 != null) {
            Intrinsics.checkNotNullParameter(value9, "value");
            builder.zzj(value9);
        }
        Float f = this.zzl;
        if (f != null) {
            builder.zzk(f.floatValue());
        }
        Integer num = this.zzn;
        if (num != null) {
            builder.zzl(num.intValue());
        }
        zzehu zzehuVar = this.zzo;
        if (zzehuVar != null) {
            zzsl value10 = zzehuVar.zzj();
            Intrinsics.checkNotNullParameter(value10, "value");
            builder.zzm(value10);
        }
        List list = this.zzp;
        if (list != null) {
            zzsq builder2 = zzsr.zzb();
            Intrinsics.checkNotNullParameter(builder2, "builder");
            List listZza = builder2.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getQueueItemsList(...)");
            zzjnj zzjnjVar = new zzjnj(listZza);
            List list2 = list;
            ArrayList values = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                values.add(((zzeif) it.next()).zze());
            }
            Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            builder2.zzb(values);
            zzjjo zzjjoVarZzR = builder2.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzsr value11 = (zzsr) zzjjoVarZzR;
            Intrinsics.checkNotNullParameter(value11, "value");
            builder.zzn(value11);
        }
        List list3 = this.zzq;
        if (list3 != null) {
            zzsg builder3 = zzsh.zzb();
            Intrinsics.checkNotNullParameter(builder3, "builder");
            List listZza2 = builder3.zza();
            Intrinsics.checkNotNullExpressionValue(listZza2, "getCustomActionsList(...)");
            zzjnj zzjnjVar2 = new zzjnj(listZza2);
            List list4 = list3;
            ArrayList values2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                values2.add(((zzehq) it2.next()).zzf());
            }
            Intrinsics.checkNotNullParameter(zzjnjVar2, "<this>");
            Intrinsics.checkNotNullParameter(values2, "values");
            builder3.zzb(values2);
            zzjjo zzjjoVarZzR2 = builder3.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
            zzsh value12 = (zzsh) zzjjoVarZzR2;
            Intrinsics.checkNotNullParameter(value12, "value");
            builder.zzo(value12);
        }
        zzehy zzehyVar = this.zzr;
        if (zzehyVar != null) {
            zzso value13 = zzehyVar.zzk();
            Intrinsics.checkNotNullParameter(value13, "value");
            builder.zzp(value13);
        }
        Boolean bool2 = this.zzs;
        if (bool2 != null) {
            builder.zzq(bool2.booleanValue());
        }
        Boolean bool3 = this.zzt;
        if (bool3 != null) {
            builder.zzr(bool3.booleanValue());
        }
        Boolean bool4 = this.zzu;
        if (bool4 != null) {
            builder.zzs(bool4.booleanValue());
        }
        zzvh value14 = this.zzv;
        if (value14 != null) {
            Intrinsics.checkNotNullParameter(value14, "value");
            builder.zzt(value14);
        }
        List list5 = this.zzw;
        if (list5 != null) {
            zzvy builder4 = zzvz.zzb();
            Intrinsics.checkNotNullParameter(builder4, "builder");
            List listZza3 = builder4.zza();
            Intrinsics.checkNotNullExpressionValue(listZza3, "getRoutesList(...)");
            zzjnj zzjnjVar3 = new zzjnj(listZza3);
            List list6 = list5;
            ArrayList values3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                values3.add(((zzeih) it3.next()).zzd());
            }
            Intrinsics.checkNotNullParameter(zzjnjVar3, "<this>");
            Intrinsics.checkNotNullParameter(values3, "values");
            builder4.zzb(values3);
            zzjjo zzjjoVarZzR3 = builder4.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
            zzvz value15 = (zzvz) zzjjoVarZzR3;
            Intrinsics.checkNotNullParameter(value15, "value");
            builder.zzu(value15);
        }
        Boolean bool5 = this.zzx;
        if (bool5 != null) {
            builder.zzv(bool5.booleanValue());
        }
        zzehs zzehsVar = this.zzy;
        if (zzehsVar != null) {
            zzus value16 = zzehsVar.zzd();
            Intrinsics.checkNotNullParameter(value16, "value");
            builder.zzw(value16);
        }
        zzjjo zzjjoVarZzR4 = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR4, "build(...)");
        return (zzsx) zzjjoVarZzR4;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Object zzf(Continuation continuation) {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Object zzg(Continuation continuation) {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zztk zzh() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzub zzi() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzj() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwr zzk() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwo zzl() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Float zzm() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwu zzn() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Integer zzo() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final /* synthetic */ zzejp zzp() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzq() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzr() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzt() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzu() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzv() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzvh zzw() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzx() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzy() {
        return this.zzx;
    }
}
