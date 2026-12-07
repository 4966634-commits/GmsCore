package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzciz {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("MessageUtils");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(1:124)|31|32|120|33|34|126|35|36|114|37|(4:39|112|40|(4:42|43|65|(8:67|(3:69|(2:72|70)|128)(1:73)|74|(1:76)(1:78)|77|(3:80|(2:83|81)|129)(1:84)|85|(4:87|21|88|(4:91|122|92|(3:94|95|(0)(0))(1:131))(0))(2:89|130))(2:90|132))(5:44|45|116|46|47))(2:53|100)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:124|31|32|120|33|34|126|35|36|114|37|(4:39|112|40|(4:42|43|65|(8:67|(3:69|(2:72|70)|128)(1:73)|74|(1:76)(1:78)|77|(3:80|(2:83|81)|129)(1:84)|85|(4:87|21|88|(4:91|122|92|(3:94|95|(0)(0))(1:131))(0))(2:89|130))(2:90|132))(5:44|45|116|46|47))(2:53|100)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013e, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0142, code lost:
    
        r18 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0145, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0146, code lost:
    
        r3 = r27;
        r6 = r28;
        r5 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014c, code lost:
    
        r18 = r1;
        r1 = r4;
        r4 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0159, code lost:
    
        r17 = r6;
        r25 = r15;
        r6 = r18;
        r18 = r4;
        r15 = r5;
        r5 = r25;
        r4 = r3;
        r11 = r7;
        r9 = r8;
        r7 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121 A[Catch: Exception -> 0x012d, TRY_LEAVE, TryCatch #1 {Exception -> 0x012d, blocks: (B:40:0x0114, B:44:0x0121), top: B:112:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ba A[Catch: Exception -> 0x0038, TryCatch #4 {Exception -> 0x0038, blocks: (B:14:0x0031, B:95:0x02b5, B:98:0x02ba, B:99:0x02c1), top: B:118:0x0031 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0266 -> B:21:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(zzbla zzblaVar, String str, String str2, byte[] bArr, int i, long j, double d, long j2, Continuation continuation) {
        zzcix zzcixVar;
        String str3;
        byte[] bArr2;
        int i2;
        long j3;
        double d2;
        long j4;
        zzcix zzcixVar2;
        int i3;
        String str4;
        int i4;
        zzbla zzblaVar2;
        int i5;
        zzbla zzblaVar3;
        String str5;
        byte[] bArr3;
        int i6;
        long j5;
        double d3;
        int i7;
        int i8;
        String str6;
        String str7;
        Exception e;
        int i9;
        Object objCreateFailure;
        String str8;
        String str9;
        long j6;
        double d4;
        String str10;
        byte[] bArr4;
        Object objM6362withTimeoutKLykuaI;
        zzcix zzcixVar3;
        byte[] bArr5;
        String str11;
        byte[] bArr6;
        String str12;
        int i10;
        Object objCreateFailure2;
        if (continuation instanceof zzcix) {
            zzcixVar = (zzcix) continuation;
            int i11 = zzcixVar.zzj;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcixVar.zzj = i11 - Integer.MIN_VALUE;
            } else {
                zzcixVar = new zzcix(continuation);
            }
        }
        Object objM6362withTimeoutKLykuaI2 = zzcixVar.zzi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = zzcixVar.zzj;
        String str13 = "Required value was null.";
        if (i12 == 0) {
            ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI2);
            if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
                throw new IllegalArgumentException("base cannot be negative");
            }
            str3 = str2;
            bArr2 = bArr;
            i2 = i;
            j3 = j;
            d2 = d;
            j4 = j2;
            zzcixVar2 = zzcixVar;
            i3 = 0;
            str4 = str;
            i4 = i - 1;
            zzblaVar2 = zzblaVar;
            if (i3 < i4) {
            }
        } else if (i12 == 1) {
            int i13 = zzcixVar.zzg;
            i8 = zzcixVar.zzf;
            i7 = zzcixVar.zze;
            d3 = zzcixVar.zzh;
            j5 = zzcixVar.zzc;
            i6 = zzcixVar.zzd;
            j4 = zzcixVar.zzb;
            bArr4 = zzcixVar.zzm;
            str10 = zzcixVar.zzl;
            i5 = i13;
            String str14 = zzcixVar.zzk;
            zzblaVar3 = (zzbla) zzcixVar.zza;
            try {
                ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI2);
                objM6362withTimeoutKLykuaI = objM6362withTimeoutKLykuaI2;
                str9 = "Required value was null.";
                str6 = str14;
                i9 = i5;
            } catch (Exception e2) {
                e = e2;
                str5 = str10;
                bArr3 = bArr4;
                zzcixVar2 = zzcixVar;
                str7 = "Required value was null.";
                str6 = str14;
                i9 = i5;
                objCreateFailure = Result.INSTANCE.createFailure(e);
                str8 = str5;
                str9 = str7;
                zzbla zzblaVar4 = zzblaVar3;
                if (Result.m4803isSuccessimpl(objCreateFailure)) {
                }
            }
            bArr5 = (byte[]) objM6362withTimeoutKLykuaI;
            if (bArr5 == null) {
            }
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = zzcixVar.zzd;
                try {
                    ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI2);
                    str12 = "Required value was null.";
                    objCreateFailure2 = (byte[]) objM6362withTimeoutKLykuaI2;
                } catch (Exception e3) {
                    e = e3;
                    objCreateFailure2 = Result.INSTANCE.createFailure(e);
                    Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure2);
                    if (objM4798errorOrNullimpl != null) {
                    }
                }
                if (objCreateFailure2 != null) {
                    throw new IllegalArgumentException(str12);
                }
                Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objCreateFailure2);
                return objM4798errorOrNullimpl2 != null ? Result.INSTANCE.createFailure(new zzcja(i10, (Exception) objM4798errorOrNullimpl2)) : objCreateFailure2;
            }
            int i14 = zzcixVar.zzf;
            int i15 = zzcixVar.zze;
            double d5 = zzcixVar.zzh;
            long j7 = zzcixVar.zzc;
            int i16 = zzcixVar.zzd;
            long j8 = zzcixVar.zzb;
            byte[] bArr7 = zzcixVar.zzm;
            String str15 = zzcixVar.zzl;
            String str16 = zzcixVar.zzk;
            zzbla zzblaVar5 = (zzbla) zzcixVar.zza;
            ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI2);
            str9 = "Required value was null.";
            str6 = str16;
            i2 = i16;
            zzcixVar2 = zzcixVar;
            bArr3 = bArr7;
            i4 = i15;
            int i17 = i14;
            Object obj = coroutine_suspended;
            d2 = d5;
            j3 = j7;
            j4 = j8;
            int i18 = i17 + 1;
            zzblaVar2 = zzblaVar5;
            str3 = str15;
            bArr2 = bArr3;
            i3 = i18;
            coroutine_suspended = obj;
            str4 = str6;
            str13 = str9;
            if (i3 < i4) {
                try {
                } catch (Exception e4) {
                    e = e4;
                    byte[] bArr8 = bArr2;
                    str11 = str3;
                    bArr6 = bArr8;
                }
                String str17 = str4;
                String str18 = str3;
                byte[] bArr9 = bArr2;
                zzciy zzciyVar = new zzciy(zzblaVar2, str17, str18, bArr9, null);
                str11 = str18;
                bArr6 = bArr9;
                str9 = str13;
                zzbla zzblaVar6 = zzblaVar2;
                zzcixVar2.zza = zzblaVar6;
                zzcixVar2.zzk = str4;
                zzcixVar2.zzl = str11;
                zzcixVar2.zzm = bArr6;
                zzcixVar2.zzb = j4;
                zzcixVar2.zzd = i2;
                zzcixVar2.zzc = j3;
                zzcixVar2.zzh = d2;
                zzcixVar2.zze = i4;
                zzcixVar2.zzf = i3;
                zzcixVar2.zzg = i3;
                int i19 = i4;
                zzcixVar2.zzj = 1;
                objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(j4, zzciyVar, zzcixVar2);
                if (objM6362withTimeoutKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzcixVar = zzcixVar2;
                bArr4 = bArr6;
                i8 = i3;
                str10 = str11;
                i7 = i19;
                zzblaVar3 = zzblaVar6;
                str6 = str4;
                i9 = i8;
                i6 = i2;
                j5 = j3;
                d3 = d2;
                try {
                } catch (Exception e5) {
                    e = e5;
                    zzcixVar3 = zzcixVar;
                    str7 = str9;
                }
                bArr5 = (byte[]) objM6362withTimeoutKLykuaI;
                if (bArr5 == null) {
                    objCreateFailure = bArr5;
                    str8 = str10;
                    bArr3 = bArr4;
                    zzcixVar2 = zzcixVar;
                    zzbla zzblaVar42 = zzblaVar3;
                    if (Result.m4803isSuccessimpl(objCreateFailure)) {
                        return objCreateFailure;
                    }
                    int i20 = i8;
                    int i21 = i7;
                    long jM6243timesUwyO8pc = Duration.m6243timesUwyO8pc(j5, Math.pow(d3, i9));
                    int i22 = i9;
                    String str19 = zza;
                    Object obj2 = coroutine_suspended;
                    if (Log.isLoggable(str19, 4)) {
                        int i23 = i22 + 1;
                        j6 = jM6243timesUwyO8pc;
                        StringBuilder sb = new StringBuilder(String.valueOf(i23).length() + 16);
                        sb.append("Attempt ");
                        sb.append(i23);
                        sb.append(" failed.");
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str19.length()).iterator();
                        while (it.hasNext()) {
                            Log.i(str19, it.next());
                        }
                    } else {
                        j6 = jM6243timesUwyO8pc;
                    }
                    Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(objCreateFailure);
                    Intrinsics.checkNotNull(objM4798errorOrNullimpl3);
                    Throwable th = (Throwable) objM4798errorOrNullimpl3;
                    if (Log.isLoggable(str19, zzbne.zza() ? 3 : 4)) {
                        String strM6253toStringimpl = Duration.m6253toStringimpl(j6);
                        d4 = d3;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM6253toStringimpl).length() + 13);
                        sb2.append("Retrying in ");
                        sb2.append(strM6253toStringimpl);
                        sb2.append(".");
                        Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str19.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str19, it2.next(), th);
                        }
                    } else {
                        d4 = d3;
                    }
                    zzcixVar2.zza = zzblaVar42;
                    zzcixVar2.zzk = str6;
                    zzcixVar2.zzl = str8;
                    zzcixVar2.zzm = bArr3;
                    zzcixVar2.zzb = j4;
                    zzcixVar2.zzd = i6;
                    zzcixVar2.zzc = j5;
                    double d6 = d4;
                    zzcixVar2.zzh = d6;
                    zzcixVar2.zze = i21;
                    i17 = i20;
                    zzcixVar2.zzf = i17;
                    zzcixVar2.zzj = 2;
                    obj = obj2;
                    if (DelayKt.m6353delayVtjQ1oo(j6, zzcixVar2) == obj) {
                        return obj;
                    }
                    str15 = str8;
                    zzblaVar5 = zzblaVar42;
                    i4 = i21;
                    i2 = i6;
                    j3 = j5;
                    d2 = d6;
                    int i182 = i17 + 1;
                    zzblaVar2 = zzblaVar5;
                    str3 = str15;
                    bArr2 = bArr3;
                    i3 = i182;
                    coroutine_suspended = obj;
                    str4 = str6;
                    str13 = str9;
                    if (i3 < i4) {
                        Object obj3 = coroutine_suspended;
                        str12 = str13;
                        try {
                            zzciy zzciyVar2 = new zzciy(zzblaVar2, str4, str3, bArr2, null);
                            zzcixVar2.zza = null;
                            zzcixVar2.zzk = null;
                            zzcixVar2.zzl = null;
                            zzcixVar2.zzm = null;
                            zzcixVar2.zzd = i2;
                            zzcixVar2.zzj = 3;
                            objM6362withTimeoutKLykuaI2 = TimeoutKt.m6362withTimeoutKLykuaI(j4, zzciyVar2, zzcixVar2);
                            if (objM6362withTimeoutKLykuaI2 == obj3) {
                                return obj3;
                            }
                            i10 = i2;
                            objCreateFailure2 = (byte[]) objM6362withTimeoutKLykuaI2;
                            if (objCreateFailure2 != null) {
                            }
                        } catch (Exception e6) {
                            e = e6;
                            i10 = i2;
                            objCreateFailure2 = Result.INSTANCE.createFailure(e);
                            Object objM4798errorOrNullimpl22 = Result.m4798errorOrNullimpl(objCreateFailure2);
                            if (objM4798errorOrNullimpl22 != null) {
                            }
                        }
                    }
                } else {
                    zzcixVar3 = zzcixVar;
                    str7 = str9;
                    try {
                    } catch (Exception e7) {
                        e = e7;
                        str5 = str10;
                        bArr3 = bArr4;
                        zzcixVar2 = zzcixVar3;
                        i5 = i9;
                        i9 = i5;
                        objCreateFailure = Result.INSTANCE.createFailure(e);
                        str8 = str5;
                        str9 = str7;
                        zzbla zzblaVar422 = zzblaVar3;
                        if (Result.m4803isSuccessimpl(objCreateFailure)) {
                        }
                    }
                    throw new IllegalArgumentException(str7);
                }
            }
        }
    }

    public static /* synthetic */ Object zzb(zzbla zzblaVar, String str, String str2, byte[] bArr, int i, long j, double d, long j2, Continuation continuation, int i2, Object obj) {
        long duration;
        long duration2;
        byte[] bArr2 = (i2 & 4) != 0 ? new byte[0] : bArr;
        int i3 = (i2 & 8) != 0 ? 3 : 0;
        if ((i2 & 16) != 0) {
            Duration.Companion companion = Duration.INSTANCE;
            duration = DurationKt.toDuration(0.5d, DurationUnit.SECONDS);
        } else {
            duration = 0;
        }
        long j3 = duration;
        double d2 = (i2 & 32) != 0 ? 2.0d : AudioStats.AUDIO_AMPLITUDE_NONE;
        if ((i2 & 64) != 0) {
            Duration.Companion companion2 = Duration.INSTANCE;
            duration2 = DurationKt.toDuration(1, DurationUnit.MINUTES);
        } else {
            duration2 = j2;
        }
        return zza(zzblaVar, str, str2, bArr2, i3, j3, d2, duration2, continuation);
    }
}
