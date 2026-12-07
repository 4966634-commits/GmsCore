package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
public final class zzdzu implements zzeaf {
    private final Lazy zzA;
    private final zzdxd zzb;
    private final Bitmap zzc;
    private final boolean zzd;
    private final long zze;
    private final long zzf;
    private final zzead zzg;
    private final List zzh;
    private final zzdxh zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final boolean zzl;
    private final zzdzw zzm;
    private final boolean zzn;
    private final boolean zzo;
    private final String zzp;
    private final zzeld zzq;
    private final Bundle zzr;
    private final long zzs;
    private final long zzt;
    private final float zzu;
    private final long zzv;
    private final long zzw;
    private final Integer zzx;
    private final Deferred zzy;
    private final boolean zzz;
    public static final zzdzr zza = new zzdzr(null);
    private static final Lazy zzB = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) zzdzs.zza);

    public zzdzu(zzdxd metadata, Bitmap bitmap, boolean z, long j, long j2, zzead zzeadVar, List customActions, zzdxh mediaQueue, boolean z2, boolean z3, boolean z4, zzdzw volume, boolean z5, boolean z6, String watchAppAutoLaunchExtra, zzeld zzeldVar, Bundle wearMediaBundle, long j3, long j4, float f, long j5, long j6, Integer num, Deferred deferred, boolean z7) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(customActions, "customActions");
        Intrinsics.checkNotNullParameter(mediaQueue, "mediaQueue");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(watchAppAutoLaunchExtra, "watchAppAutoLaunchExtra");
        Intrinsics.checkNotNullParameter(wearMediaBundle, "wearMediaBundle");
        this.zzb = metadata;
        this.zzc = bitmap;
        this.zzd = z;
        this.zze = j;
        this.zzf = j2;
        this.zzg = zzeadVar;
        this.zzh = customActions;
        this.zzi = mediaQueue;
        this.zzj = z2;
        this.zzk = z3;
        this.zzl = z4;
        this.zzm = volume;
        this.zzn = false;
        this.zzo = z6;
        this.zzp = watchAppAutoLaunchExtra;
        this.zzq = zzeldVar;
        this.zzr = wearMediaBundle;
        this.zzs = j3;
        this.zzt = j4;
        this.zzu = f;
        this.zzv = j5;
        this.zzw = j6;
        this.zzx = num;
        this.zzy = deferred;
        this.zzz = z7;
        this.zzA = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdzt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return "MediaValue@".concat(String.valueOf(zzbna.zza(this.zza)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List zzC() {
        return CollectionsKt.listOf((Object[]) new KProperty1[]{new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzc
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zza();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzj
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzb();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzk
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzc());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzl
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zzd());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzm
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zze());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzn
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzf();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzo
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzg();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzp
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzi();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzq
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzj());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdys
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzk());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyt
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzl());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyu
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzm();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyv
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.FALSE;
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyw
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzn());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyx
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzo();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyy
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzp();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdyz
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzq();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdza
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zzr());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzb
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zzs());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzd
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Float.valueOf(((zzdzu) obj).zzt());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdze
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zzu());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzf
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((zzdzu) obj).zzv());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzg
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((zzdzu) obj).zzy());
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzh
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzw();
            }
        }, new PropertyReference1Impl() { // from class: com.google.android.gms.internal.wear_companion.zzdzi
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return ((zzdzu) obj).zzx();
            }
        }});
    }

    public static /* synthetic */ zzdzu zzz(zzdzu zzdzuVar, zzdxd zzdxdVar, Bitmap bitmap, boolean z, long j, long j2, zzead zzeadVar, List list, zzdxh zzdxhVar, boolean z2, boolean z3, boolean z4, zzdzw zzdzwVar, boolean z5, boolean z6, String str, zzeld zzeldVar, Bundle bundle, long j3, long j4, float f, long j5, long j6, Integer num, Deferred deferred, boolean z7, int i, Object obj) {
        boolean z8;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        zzdxd metadata = (i & 1) != 0 ? zzdzuVar.zzb : zzdxdVar;
        Bitmap bitmap2 = (i & 2) != 0 ? zzdzuVar.zzc : bitmap;
        boolean z9 = (i & 4) != 0 ? zzdzuVar.zzd : z;
        long j15 = (i & 8) != 0 ? zzdzuVar.zze : j;
        long j16 = (i & 16) != 0 ? zzdzuVar.zzf : j2;
        zzead zzeadVar2 = (i & 32) != 0 ? zzdzuVar.zzg : null;
        List customActions = (i & 64) != 0 ? zzdzuVar.zzh : list;
        zzdxh mediaQueue = (i & 128) != 0 ? zzdzuVar.zzi : zzdxhVar;
        boolean z10 = (i & 256) != 0 ? zzdzuVar.zzj : z2;
        boolean z11 = (i & 512) != 0 ? zzdzuVar.zzk : z3;
        boolean z12 = (i & 1024) != 0 ? zzdzuVar.zzl : z4;
        zzdzw volume = (i & 2048) != 0 ? zzdzuVar.zzm : zzdzwVar;
        Bitmap bitmap3 = bitmap2;
        if ((i & 4096) != 0) {
            boolean z13 = zzdzuVar.zzn;
        }
        boolean z14 = (i & 8192) != 0 ? zzdzuVar.zzo : z6;
        String watchAppAutoLaunchExtra = (i & 16384) != 0 ? zzdzuVar.zzp : str;
        zzeld zzeldVar2 = (i & 32768) != 0 ? zzdzuVar.zzq : null;
        Bundle wearMediaBundle = (i & 65536) != 0 ? zzdzuVar.zzr : bundle;
        if ((i & 131072) != 0) {
            z8 = z9;
            j7 = j15;
            j8 = zzdzuVar.zzs;
        } else {
            z8 = z9;
            j7 = j15;
            j8 = j3;
        }
        if ((i & 262144) != 0) {
            j9 = j8;
            j10 = zzdzuVar.zzt;
        } else {
            j9 = j8;
            j10 = j4;
        }
        float f2 = (i & 524288) != 0 ? zzdzuVar.zzu : f;
        if ((i & 1048576) != 0) {
            j11 = j10;
            j12 = zzdzuVar.zzv;
        } else {
            j11 = j10;
            j12 = j5;
        }
        if ((i & 2097152) != 0) {
            j13 = j12;
            j14 = zzdzuVar.zzw;
        } else {
            j13 = j12;
            j14 = j6;
        }
        long j17 = j14;
        Integer num2 = (i & 4194304) != 0 ? zzdzuVar.zzx : num;
        Deferred deferred2 = (i & 8388608) != 0 ? zzdzuVar.zzy : deferred;
        if ((i & 16777216) != 0) {
            z7 = zzdzuVar.zzz;
        }
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(customActions, "customActions");
        Intrinsics.checkNotNullParameter(mediaQueue, "mediaQueue");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(watchAppAutoLaunchExtra, "watchAppAutoLaunchExtra");
        Intrinsics.checkNotNullParameter(wearMediaBundle, "wearMediaBundle");
        return new zzdzu(metadata, bitmap3, z8, j7, j16, zzeadVar2, customActions, mediaQueue, z10, z11, z12, volume, false, z14, watchAppAutoLaunchExtra, zzeldVar2, wearMediaBundle, j9, j11, f2, j13, j17, num2, deferred2, z7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdzu)) {
            return false;
        }
        zzdzu zzdzuVar = (zzdzu) obj;
        return Intrinsics.areEqual(this.zzb, zzdzuVar.zzb) && Intrinsics.areEqual(this.zzc, zzdzuVar.zzc) && this.zzd == zzdzuVar.zzd && this.zze == zzdzuVar.zze && this.zzf == zzdzuVar.zzf && Intrinsics.areEqual(this.zzg, zzdzuVar.zzg) && Intrinsics.areEqual(this.zzh, zzdzuVar.zzh) && Intrinsics.areEqual(this.zzi, zzdzuVar.zzi) && this.zzj == zzdzuVar.zzj && this.zzk == zzdzuVar.zzk && this.zzl == zzdzuVar.zzl && Intrinsics.areEqual(this.zzm, zzdzuVar.zzm) && this.zzo == zzdzuVar.zzo && Intrinsics.areEqual(this.zzp, zzdzuVar.zzp) && Intrinsics.areEqual(this.zzq, zzdzuVar.zzq) && Intrinsics.areEqual(this.zzr, zzdzuVar.zzr) && this.zzs == zzdzuVar.zzs && this.zzt == zzdzuVar.zzt && Float.compare(this.zzu, zzdzuVar.zzu) == 0 && this.zzv == zzdzuVar.zzv && this.zzw == zzdzuVar.zzw && Intrinsics.areEqual(this.zzx, zzdzuVar.zzx) && Intrinsics.areEqual(this.zzy, zzdzuVar.zzy) && this.zzz == zzdzuVar.zzz;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() * 31;
        Bitmap bitmap = this.zzc;
        int iHashCode2 = (((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.zzd)) * 31) + Long.hashCode(this.zze)) * 31) + Long.hashCode(this.zzf)) * 31;
        zzead zzeadVar = this.zzg;
        int iHashCode3 = (((((((((((((((((((iHashCode2 + (zzeadVar == null ? 0 : zzeadVar.hashCode())) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode()) * 31) + Boolean.hashCode(this.zzj)) * 31) + Boolean.hashCode(this.zzk)) * 31) + Boolean.hashCode(this.zzl)) * 31) + this.zzm.hashCode()) * 31) + Boolean.hashCode(false)) * 31) + Boolean.hashCode(this.zzo)) * 31) + this.zzp.hashCode()) * 31;
        zzeld zzeldVar = this.zzq;
        int iHashCode4 = (((((((((((((iHashCode3 + (zzeldVar == null ? 0 : zzeldVar.hashCode())) * 31) + this.zzr.hashCode()) * 31) + Long.hashCode(this.zzs)) * 31) + Long.hashCode(this.zzt)) * 31) + Float.hashCode(this.zzu)) * 31) + Long.hashCode(this.zzv)) * 31) + Long.hashCode(this.zzw)) * 31;
        Integer num = this.zzx;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Deferred deferred = this.zzy;
        return ((iHashCode5 + (deferred != null ? deferred.hashCode() : 0)) * 31) + Boolean.hashCode(this.zzz);
    }

    public final String toString() {
        zzdxd zzdxdVar = this.zzb;
        int length = String.valueOf(zzdxdVar).length();
        Bitmap bitmap = this.zzc;
        int length2 = String.valueOf(bitmap).length();
        boolean z = this.zzd;
        int length3 = String.valueOf(z).length();
        long j = this.zze;
        int length4 = String.valueOf(j).length();
        long j2 = this.zzf;
        int length5 = String.valueOf(j2).length();
        zzead zzeadVar = this.zzg;
        int length6 = String.valueOf(zzeadVar).length();
        List list = this.zzh;
        int length7 = String.valueOf(list).length();
        zzdxh zzdxhVar = this.zzi;
        int length8 = String.valueOf(zzdxhVar).length();
        boolean z2 = this.zzj;
        int length9 = String.valueOf(z2).length();
        boolean z3 = this.zzk;
        int length10 = String.valueOf(z3).length();
        boolean z4 = this.zzl;
        int length11 = String.valueOf(z4).length();
        zzdzw zzdzwVar = this.zzm;
        int length12 = String.valueOf(zzdzwVar).length();
        boolean z5 = this.zzo;
        int length13 = String.valueOf(z5).length();
        String str = this.zzp;
        int length14 = String.valueOf(str).length();
        zzeld zzeldVar = this.zzq;
        int length15 = String.valueOf(zzeldVar).length();
        Bundle bundle = this.zzr;
        int length16 = String.valueOf(bundle).length();
        long j3 = this.zzs;
        String strValueOf = String.valueOf(j3);
        int i = length + 30 + length2 + 10 + length3 + 10 + length4 + 10 + length5 + 14 + length6 + 16 + length7 + 13 + length8 + 25 + length9 + 28 + length10 + 24 + length11 + 9 + length12 + 58 + length13 + 26 + length14 + 19 + length15 + 18 + length16;
        long j4 = this.zzw;
        long j5 = this.zzv;
        float f = this.zzu;
        long j6 = this.zzt;
        Integer num = this.zzx;
        Deferred deferred = this.zzy;
        boolean z6 = this.zzz;
        int length17 = i + 11 + strValueOf.length() + 25 + String.valueOf(j6).length() + 16 + String.valueOf(f).length() + 19 + String.valueOf(j5).length() + 30 + String.valueOf(j4).length();
        StringBuilder sb = new StringBuilder(length17 + 29 + String.valueOf(num).length() + 24 + String.valueOf(deferred).length() + 26 + String.valueOf(z6).length() + 1);
        sb.append("MediaValue(metadata=");
        sb.append(zzdxdVar);
        sb.append(", artwork=");
        sb.append(bitmap);
        sb.append(", playing=");
        sb.append(z);
        sb.append(", queueId=");
        sb.append(j);
        sb.append(", actions=");
        sb.append(j2);
        sb.append(", packageInfo=");
        sb.append(zzeadVar);
        sb.append(", customActions=");
        sb.append(list);
        sb.append(", mediaQueue=");
        sb.append(zzdxhVar);
        sb.append(", controlsColorFromTheme=");
        sb.append(z2);
        sb.append(", reserveSkipToPreviousSlot=");
        sb.append(z3);
        sb.append(", reserveSkipToNextSlot=");
        sb.append(z4);
        sb.append(", volume=");
        sb.append(zzdzwVar);
        sb.append(", supportsAbsoluteVolume=false, watchAppAutoLaunchEnabled=");
        sb.append(z5);
        sb.append(", watchAppAutoLaunchExtra=");
        sb.append(str);
        sb.append(", sessionTokenHash=");
        sb.append(zzeldVar);
        sb.append(", wearMediaBundle=");
        sb.append(bundle);
        sb.append(", position=");
        sb.append(j3);
        sb.append(", lastPositionUpdateTime=");
        sb.append(j6);
        sb.append(", playbackSpeed=");
        sb.append(f);
        sb.append(", contentTimestamp=");
        sb.append(j5);
        sb.append(", timestampForDataItemToReuse=");
        sb.append(j4);
        sb.append(", mediaNotificationIconResId=");
        sb.append(num);
        sb.append(", mediaNotificationIcon=");
        sb.append(deferred);
        sb.append(", mediaNotificationActive=");
        sb.append(z6);
        sb.append(")");
        return sb.toString();
    }

    public final zzdxd zza() {
        return this.zzb;
    }

    public final Bitmap zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzd;
    }

    public final long zzd() {
        return this.zze;
    }

    public final long zze() {
        return this.zzf;
    }

    public final zzead zzf() {
        return this.zzg;
    }

    public final List zzg() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeaf
    public final String zzh() {
        return (String) this.zzA.getValue();
    }

    public final zzdxh zzi() {
        return this.zzi;
    }

    public final boolean zzj() {
        return this.zzj;
    }

    public final boolean zzk() {
        return this.zzk;
    }

    public final boolean zzl() {
        return this.zzl;
    }

    public final zzdzw zzm() {
        return this.zzm;
    }

    public final boolean zzn() {
        return this.zzo;
    }

    public final String zzo() {
        return this.zzp;
    }

    public final zzeld zzp() {
        return this.zzq;
    }

    public final Bundle zzq() {
        return this.zzr;
    }

    public final long zzr() {
        return this.zzs;
    }

    public final long zzs() {
        return this.zzt;
    }

    public final float zzt() {
        return this.zzu;
    }

    public final long zzu() {
        return this.zzv;
    }

    public final long zzv() {
        return this.zzw;
    }

    public final Integer zzw() {
        return this.zzx;
    }

    public final Deferred zzx() {
        return this.zzy;
    }

    public final boolean zzy() {
        return this.zzz;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzdzu(zzdxd zzdxdVar, Bitmap bitmap, boolean z, long j, long j2, zzead zzeadVar, List list, zzdxh zzdxhVar, boolean z2, boolean z3, boolean z4, zzdzw zzdzwVar, boolean z5, boolean z6, String str, zzeld zzeldVar, Bundle bundle, long j3, long j4, float f, long j5, long j6, Integer num, Deferred deferred, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j7;
        List list2 = null;
        Object[] objArr = 0;
        List listEmptyList = (i & 64) != 0 ? CollectionsKt.emptyList() : null;
        zzdxh zzdxhVar2 = (i & 128) != 0 ? new zzdxh(list2, 1, objArr == true ? 1 : 0) : zzdxhVar;
        zzdzw zzdzwVar2 = (i & 2048) != 0 ? zzdzw.zzg : zzdzwVar;
        int i2 = i & 8;
        zzead zzeadVar2 = (i & 32) != 0 ? null : zzeadVar;
        long j8 = -1;
        if (i2 != 0) {
            j7 = -1;
        } else {
            j7 = -1;
            j8 = 0;
        }
        this(zzdxdVar, null, false, j8, 0L, zzeadVar2, listEmptyList, zzdxhVar2, false, false, false, zzdzwVar2, false, false, (i & 16384) != 0 ? "" : null, (32768 & i) != 0 ? null : zzeldVar, bundle, (131072 & i) != 0 ? j7 : 0L, (262144 & i) != 0 ? j7 : 0L, (524288 & i) != 0 ? 1.0f : 0.0f, -1L, -1L, null, null, ((i & 16777216) != 0 ? 0 : 1) & (z7 ? 1 : 0));
    }
}
