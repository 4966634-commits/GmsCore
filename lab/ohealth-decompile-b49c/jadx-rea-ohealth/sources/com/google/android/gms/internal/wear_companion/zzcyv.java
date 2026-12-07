package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
public final class zzcyv implements zzcyr {
    private static final zzcys zza = new zzcys(null);
    private static final String zzc;
    private static final long zzd;
    private final ConnectionClient zzb;

    static {
        String strZzb = zzbne.zzb("DataSyncCompletionMgr");
        zzbni.zzb(strZzb);
        zzc = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzd = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public zzcyv(ConnectionClient connectionClient) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        this.zzb = connectionClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:103:0x052b, B:109:0x0596], limit reached: 178 */
    /* JADX WARN: Path cross not found for [B:109:0x0596, B:103:0x052b], limit reached: 178 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0519 -> B:15:0x008e). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzcyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Continuation continuation) {
        zzcyt zzcytVar;
        String str2;
        long j;
        Ref.ObjectRef objectRef;
        CharSequence charSequence;
        String[] strArr;
        boolean z;
        Object objCreateFailure;
        Ref.ObjectRef objectRef2;
        double d;
        int i;
        String str3;
        String str4;
        CharSequence charSequence2;
        String str5;
        CharSequence charSequence3;
        Ref.LongRef longRef;
        String str6;
        String str7;
        String[] strArr2;
        double d2;
        int i2;
        Ref.ObjectRef objectRef3;
        int i3;
        zzcyq zzcyqVar;
        String str8;
        String str9;
        String str10;
        Ref.ObjectRef objectRef4;
        int i4;
        String str11;
        Object objZzb;
        Object objM4798errorOrNullimpl;
        CharSequence charSequence4;
        Object objM4798errorOrNullimpl2;
        Ref.LongRef longRef2;
        String str12;
        String str13;
        String str14;
        zzcyq zzcyqVar2;
        T tCreateFailure;
        zzcyv zzcyvVar = this;
        if (continuation instanceof zzcyt) {
            zzcytVar = (zzcyt) continuation;
            int i5 = zzcytVar.zzh;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzcytVar.zzh = i5 - Integer.MIN_VALUE;
            } else {
                zzcytVar = new zzcyt(zzcyvVar, continuation);
            }
        }
        Object obj = zzcytVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzcytVar.zzh;
        String str15 = "Awaiting data item sync attempt cancelled";
        String str16 = "Awaiting data item sync attempt failed with status ";
        String str17 = " (";
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            String str18 = zzc;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2);
            sb.append("[");
            sb.append(str);
            sb.append("]");
            String[] strArrZza = zzbni.zza(str18, sb.toString());
            if (Log.isLoggable(strArrZza[0], 4)) {
                Iterator<String> it = StringsKt.chunked("Awaiting data item sync completion", (4063 - strArrZza[1].length()) - strArrZza[0].length()).iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    String str19 = strArrZza[1];
                    Iterator<String> it2 = it;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(next).length());
                    sb2.append(str19);
                    sb2.append(" ");
                    sb2.append(next);
                    Log.i(strArrZza[0], sb2.toString());
                    it = it2;
                }
            }
            str2 = " ";
            j = zzd;
            objectRef = new Ref.ObjectRef();
            charSequence = "Awaiting data item sync attempt failed";
            nkm<Void> nkmVarAwaitDataSyncCompletion = zzcyvVar.zzb.awaitDataSyncCompletion(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarAwaitDataSyncCompletion, "awaitDataSyncCompletion(...)");
            zzcytVar.zzi = str;
            zzcytVar.zzj = strArrZza;
            zzcytVar.zzk = objectRef;
            zzcytVar.zza = objectRef;
            zzcytVar.zzb = 2;
            zzcytVar.zzd = j;
            strArr = strArrZza;
            zzcytVar.zze = 2.0d;
            z = true;
            zzcytVar.zzh = 1;
            Object objZzb2 = zzbiy.zzb(nkmVarAwaitDataSyncCompletion, zzcytVar);
            if (objZzb2 != coroutine_suspended) {
                objCreateFailure = objZzb2;
                objectRef2 = objectRef;
                d = 2.0d;
                i = 2;
                str3 = str;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                int i7 = zzcytVar.zzc;
                double d3 = zzcytVar.zze;
                i4 = zzcytVar.zzb;
                Ref.LongRef longRef3 = (Ref.LongRef) zzcytVar.zza;
                Ref.ObjectRef objectRef5 = zzcytVar.zzk;
                String[] strArr3 = zzcytVar.zzj;
                String str20 = zzcytVar.zzi;
                ResultKt.throwOnFailure(obj);
                str6 = str20;
                charSequence3 = "Awaiting data item sync attempt failed";
                str10 = "Awaiting data item sync attempt cancelled";
                str8 = "Awaiting data item sync attempt failed with status ";
                charSequence2 = "Awaiting data item sync complete";
                str5 = "awaitDataSyncCompletion(...)";
                str7 = ")";
                longRef = longRef3;
                i3 = i7;
                objectRef4 = objectRef5;
                strArr2 = strArr3;
                d2 = d3;
                str9 = " (";
                str2 = " ";
                longRef.element = Duration.m6243timesUwyO8pc(longRef.element, d2);
                nkm<Void> nkmVarAwaitDataSyncCompletion2 = zzcyvVar.zzb.awaitDataSyncCompletion(str6);
                str11 = str5;
                Intrinsics.checkNotNullExpressionValue(nkmVarAwaitDataSyncCompletion2, str11);
                zzcytVar.zzi = str6;
                zzcytVar.zzj = strArr2;
                zzcytVar.zzk = objectRef4;
                zzcytVar.zza = longRef;
                zzcytVar.zzl = objectRef4;
                zzcytVar.zzb = i4;
                zzcytVar.zze = d2;
                zzcytVar.zzc = i3;
                zzcytVar.zzh = 3;
                objZzb = zzbiy.zzb(nkmVarAwaitDataSyncCompletion2, zzcytVar);
                if (objZzb != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = zzcytVar.zzc;
            double d4 = zzcytVar.zze;
            i4 = zzcytVar.zzb;
            Ref.ObjectRef objectRef6 = zzcytVar.zzl;
            Ref.LongRef longRef4 = (Ref.LongRef) zzcytVar.zza;
            Ref.ObjectRef objectRef7 = zzcytVar.zzk;
            String[] strArr4 = zzcytVar.zzj;
            String str21 = zzcytVar.zzi;
            ResultKt.throwOnFailure(obj);
            str2 = " ";
            double d5 = d4;
            charSequence3 = "Awaiting data item sync attempt failed";
            str10 = "Awaiting data item sync attempt cancelled";
            str8 = "Awaiting data item sync attempt failed with status ";
            charSequence2 = "Awaiting data item sync complete";
            str11 = "awaitDataSyncCompletion(...)";
            String[] strArr5 = strArr4;
            i3 = i8;
            zzcyt zzcytVar2 = zzcytVar;
            str7 = ")";
            str9 = " (";
            Ref.ObjectRef objectRef8 = objectRef6;
            objectRef4 = objectRef7;
            String str22 = str21;
            longRef = longRef4;
            Object zza2 = ((Result) obj).getZza();
            int i9 = i4;
            if (Result.m4803isSuccessimpl(zza2)) {
                if (Log.isLoggable(strArr5[0], 4)) {
                    charSequence4 = charSequence2;
                    for (String str23 : StringsKt.chunked(charSequence4, (4063 - strArr5[1].length()) - strArr5[0].length())) {
                        String str24 = strArr5[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str24).length() + 1 + String.valueOf(str23).length());
                        sb3.append(str24);
                        sb3.append(str2);
                        sb3.append(str23);
                        Log.i(strArr5[0], sb3.toString());
                    }
                }
                objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(zza2);
                if (objM4798errorOrNullimpl2 != null) {
                    longRef2 = longRef;
                    str12 = str22;
                    str14 = str10;
                    str13 = str9;
                    tCreateFailure = zza2;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    Exception exc = (Exception) objM4798errorOrNullimpl2;
                    if (exc instanceof ApiException) {
                        int statusCode = ((ApiException) exc).getStatusCode();
                        if (Log.isLoggable(strArr5[0], 5)) {
                            int length = (4063 - strArr5[1].length()) - strArr5[0].length();
                            String statusCodeString = WearableStatusCodes.getStatusCodeString(statusCode);
                            longRef2 = longRef;
                            str12 = str22;
                            StringBuilder sb4 = new StringBuilder(String.valueOf(statusCodeString).length() + 53 + String.valueOf(statusCode).length() + 1);
                            sb4.append(str8);
                            sb4.append(statusCodeString);
                            String str25 = str9;
                            sb4.append(str25);
                            sb4.append(statusCode);
                            String str26 = str7;
                            sb4.append(str26);
                            for (Iterator<String> it3 = StringsKt.chunked(sb4.toString(), length).iterator(); it3.hasNext(); it3 = it3) {
                                String next2 = it3.next();
                                String str27 = str26;
                                String str28 = strArr5[1];
                                String str29 = str25;
                                StringBuilder sb5 = new StringBuilder(String.valueOf(str28).length() + 1 + String.valueOf(next2).length());
                                sb5.append(str28);
                                sb5.append(str2);
                                sb5.append(next2);
                                Log.w(strArr5[0], sb5.toString());
                                str26 = str27;
                                str25 = str29;
                            }
                            str7 = str26;
                            str13 = str25;
                        } else {
                            longRef2 = longRef;
                            str12 = str22;
                            str13 = str9;
                        }
                        if (statusCode == 15) {
                            zzcyqVar2 = zzcyq.zzb;
                        } else if (statusCode == 4000) {
                            zzcyqVar2 = zzcyq.zzd;
                        } else {
                            if (statusCode == 4004) {
                                return Result.INSTANCE.createFailure(zzcyq.zze);
                            }
                            zzcyqVar2 = zzcyq.zza;
                        }
                        str14 = str10;
                    } else {
                        longRef2 = longRef;
                        str12 = str22;
                        str13 = str9;
                        if (exc instanceof CancellationException) {
                            if (Log.isLoggable(strArr5[0], 5)) {
                                String str30 = str10;
                                Iterator<String> it4 = StringsKt.chunked(str30, (4063 - strArr5[1].length()) - strArr5[0].length()).iterator();
                                while (it4.hasNext()) {
                                    String next3 = it4.next();
                                    String str31 = strArr5[1];
                                    Iterator<String> it5 = it4;
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(str31).length() + 1 + String.valueOf(next3).length());
                                    sb6.append(str31);
                                    sb6.append(str2);
                                    sb6.append(next3);
                                    Log.w(strArr5[0], sb6.toString(), exc);
                                    it4 = it5;
                                    str30 = str30;
                                }
                                str14 = str30;
                            } else {
                                str14 = str10;
                            }
                            zzcyqVar2 = zzcyq.zzc;
                        } else {
                            str14 = str10;
                            if (Log.isLoggable(strArr5[0], 5)) {
                                CharSequence charSequence5 = charSequence3;
                                Iterator<String> it6 = StringsKt.chunked(charSequence5, (4063 - strArr5[1].length()) - strArr5[0].length()).iterator();
                                while (it6.hasNext()) {
                                    String next4 = it6.next();
                                    String str32 = strArr5[1];
                                    Iterator<String> it7 = it6;
                                    StringBuilder sb7 = new StringBuilder(String.valueOf(str32).length() + 1 + String.valueOf(next4).length());
                                    sb7.append(str32);
                                    sb7.append(str2);
                                    sb7.append(next4);
                                    Log.w(strArr5[0], sb7.toString(), exc);
                                    it6 = it7;
                                    charSequence5 = charSequence5;
                                }
                                charSequence3 = charSequence5;
                            }
                            zzcyqVar2 = zzcyq.zza;
                        }
                    }
                    tCreateFailure = companion.createFailure(zzcyqVar2);
                }
                objectRef8.element = tCreateFailure;
                i3++;
                zzcyvVar = this;
                zzcytVar = zzcytVar2;
                str5 = str11;
                i2 = i9;
                strArr2 = strArr5;
                d2 = d5;
                str6 = str12;
                str16 = str8;
                str17 = str13;
                longRef = longRef2;
                str15 = str14;
                charSequence2 = charSequence4;
                objectRef3 = objectRef4;
                if (Result.m4802isFailureimpl(objectRef3.element) || i3 > i2) {
                    T t = objectRef3.element;
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t);
                    if (objM4798errorOrNullimpl != null) {
                        zzcyq zzcyqVar3 = (zzcyq) objM4798errorOrNullimpl;
                        if (Log.isLoggable(strArr2[0], 6)) {
                            int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                            new StringBuilder(zzcyqVar3.toString().length() + 62);
                            zzcyqVar3.toString();
                            for (String str33 : StringsKt.chunked("Waiting for data item sync failed after 2 tries. Final error: ".concat(zzcyqVar3.toString()), length2)) {
                                String str34 = strArr2[1];
                                StringBuilder sb8 = new StringBuilder(String.valueOf(str34).length() + 1 + String.valueOf(str33).length());
                                sb8.append(str34);
                                sb8.append(str2);
                                sb8.append(str33);
                                Log.e(strArr2[0], sb8.toString());
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    return t;
                }
                zzcyu zzcyuVar = new zzcyu(objectRef3, longRef);
                int i10 = i2;
                if (Log.isLoggable(strArr2[0], 5)) {
                    i4 = i10;
                    str10 = str15;
                    Iterator<String> it8 = StringsKt.chunked((CharSequence) zzcyuVar.invoke(), (4063 - strArr2[1].length()) - strArr2[0].length()).iterator();
                    while (it8.hasNext()) {
                        String next5 = it8.next();
                        Iterator<String> it9 = it8;
                        String str35 = strArr2[1];
                        String str36 = str17;
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str35).length() + 1 + String.valueOf(next5).length());
                        sb9.append(str35);
                        sb9.append(str2);
                        sb9.append(next5);
                        Log.w(strArr2[0], sb9.toString());
                        it8 = it9;
                        str17 = str36;
                        str16 = str16;
                    }
                } else {
                    str10 = str15;
                    i4 = i10;
                }
                str8 = str16;
                str9 = str17;
                long j2 = longRef.element;
                zzcytVar.zzi = str6;
                zzcytVar.zzj = strArr2;
                zzcytVar.zzk = objectRef3;
                zzcytVar.zza = longRef;
                zzcytVar.zzl = null;
                zzcytVar.zzb = i4;
                zzcytVar.zze = d2;
                zzcytVar.zzc = i3;
                zzcytVar.zzh = 2;
                if (DelayKt.m6353delayVtjQ1oo(j2, zzcytVar) != coroutine_suspended) {
                    objectRef4 = objectRef3;
                    longRef.element = Duration.m6243timesUwyO8pc(longRef.element, d2);
                    nkm<Void> nkmVarAwaitDataSyncCompletion22 = zzcyvVar.zzb.awaitDataSyncCompletion(str6);
                    str11 = str5;
                    Intrinsics.checkNotNullExpressionValue(nkmVarAwaitDataSyncCompletion22, str11);
                    zzcytVar.zzi = str6;
                    zzcytVar.zzj = strArr2;
                    zzcytVar.zzk = objectRef4;
                    zzcytVar.zza = longRef;
                    zzcytVar.zzl = objectRef4;
                    zzcytVar.zzb = i4;
                    zzcytVar.zze = d2;
                    zzcytVar.zzc = i3;
                    zzcytVar.zzh = 3;
                    objZzb = zzbiy.zzb(nkmVarAwaitDataSyncCompletion22, zzcytVar);
                    if (objZzb != coroutine_suspended) {
                        zzcyt zzcytVar3 = zzcytVar;
                        str22 = str6;
                        zza2 = objZzb;
                        zzcytVar2 = zzcytVar3;
                        d5 = d2;
                        objectRef8 = objectRef4;
                        strArr5 = strArr2;
                        int i92 = i4;
                        if (Result.m4803isSuccessimpl(zza2)) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            charSequence4 = charSequence2;
            objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl2 != null) {
            }
            objectRef8.element = tCreateFailure;
            i3++;
            zzcyvVar = this;
            zzcytVar = zzcytVar2;
            str5 = str11;
            i2 = i92;
            strArr2 = strArr5;
            d2 = d5;
            str6 = str12;
            str16 = str8;
            str17 = str13;
            longRef = longRef2;
            str15 = str14;
            charSequence2 = charSequence4;
            objectRef3 = objectRef4;
            if (Result.m4802isFailureimpl(objectRef3.element)) {
            }
            T t2 = objectRef3.element;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t2);
            if (objM4798errorOrNullimpl != null) {
            }
            return t2;
        }
        double d6 = zzcytVar.zze;
        long j3 = zzcytVar.zzd;
        int i11 = zzcytVar.zzb;
        Ref.ObjectRef objectRef9 = (Ref.ObjectRef) zzcytVar.zza;
        Ref.ObjectRef objectRef10 = zzcytVar.zzk;
        String[] strArr6 = zzcytVar.zzj;
        String str37 = zzcytVar.zzi;
        ResultKt.throwOnFailure(obj);
        Object zza3 = ((Result) obj).getZza();
        i = i11;
        objectRef = objectRef9;
        str3 = str37;
        z = true;
        objCreateFailure = zza3;
        objectRef2 = objectRef10;
        str2 = " ";
        charSequence = "Awaiting data item sync attempt failed";
        j = j3;
        strArr = strArr6;
        d = d6;
        if (Result.m4803isSuccessimpl(objCreateFailure)) {
            boolean z2 = z;
            str4 = str3;
            if (Log.isLoggable(strArr[0], 4)) {
                Iterator<String> it10 = StringsKt.chunked("Awaiting data item sync complete", (4063 - strArr[z2 ? 1 : 0].length()) - strArr[0].length()).iterator();
                while (it10.hasNext()) {
                    String next6 = it10.next();
                    Iterator<String> it11 = it10;
                    String str38 = strArr[1];
                    zzcyt zzcytVar4 = zzcytVar;
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str38).length() + 1 + String.valueOf(next6).length());
                    sb10.append(str38);
                    sb10.append(str2);
                    sb10.append(next6);
                    Log.i(strArr[0], sb10.toString());
                    it10 = it11;
                    zzcytVar = zzcytVar4;
                    objectRef2 = objectRef2;
                }
            }
        } else {
            str4 = str3;
        }
        zzcyt zzcytVar5 = zzcytVar;
        Ref.ObjectRef objectRef11 = objectRef2;
        Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl3 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            Exception exc2 = (Exception) objM4798errorOrNullimpl3;
            if (exc2 instanceof ApiException) {
                int statusCode2 = ((ApiException) exc2).getStatusCode();
                if (Log.isLoggable(strArr[0], 5)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    String statusCodeString2 = WearableStatusCodes.getStatusCodeString(statusCode2);
                    charSequence2 = "Awaiting data item sync complete";
                    str5 = "awaitDataSyncCompletion(...)";
                    StringBuilder sb11 = new StringBuilder(String.valueOf(statusCodeString2).length() + 53 + String.valueOf(statusCode2).length() + 1);
                    sb11.append("Awaiting data item sync attempt failed with status ");
                    sb11.append(statusCodeString2);
                    sb11.append(" (");
                    sb11.append(statusCode2);
                    sb11.append(")");
                    Iterator<String> it12 = StringsKt.chunked(sb11.toString(), length3).iterator();
                    while (it12.hasNext()) {
                        String next7 = it12.next();
                        String str39 = strArr[1];
                        Iterator<String> it13 = it12;
                        StringBuilder sb12 = new StringBuilder(String.valueOf(str39).length() + 1 + String.valueOf(next7).length());
                        sb12.append(str39);
                        sb12.append(str2);
                        sb12.append(next7);
                        Log.w(strArr[0], sb12.toString());
                        it12 = it13;
                    }
                } else {
                    charSequence2 = "Awaiting data item sync complete";
                    str5 = "awaitDataSyncCompletion(...)";
                }
                if (statusCode2 == 15) {
                    zzcyqVar = zzcyq.zzb;
                } else if (statusCode2 == 4000) {
                    zzcyqVar = zzcyq.zzd;
                } else {
                    if (statusCode2 == 4004) {
                        return Result.INSTANCE.createFailure(zzcyq.zze);
                    }
                    zzcyqVar = zzcyq.zza;
                }
            } else {
                charSequence2 = "Awaiting data item sync complete";
                str5 = "awaitDataSyncCompletion(...)";
                if (exc2 instanceof CancellationException) {
                    if (Log.isLoggable(strArr[0], 5)) {
                        Iterator<String> it14 = StringsKt.chunked("Awaiting data item sync attempt cancelled", (4063 - strArr[1].length()) - strArr[0].length()).iterator();
                        while (it14.hasNext()) {
                            String next8 = it14.next();
                            String str40 = strArr[1];
                            Iterator<String> it15 = it14;
                            StringBuilder sb13 = new StringBuilder(String.valueOf(str40).length() + 1 + String.valueOf(next8).length());
                            sb13.append(str40);
                            sb13.append(str2);
                            sb13.append(next8);
                            Log.w(strArr[0], sb13.toString(), exc2);
                            it14 = it15;
                        }
                    }
                    zzcyqVar = zzcyq.zzc;
                } else {
                    if (Log.isLoggable(strArr[0], 5)) {
                        CharSequence charSequence6 = charSequence;
                        Iterator<String> it16 = StringsKt.chunked(charSequence6, (4063 - strArr[1].length()) - strArr[0].length()).iterator();
                        while (it16.hasNext()) {
                            String next9 = it16.next();
                            String str41 = strArr[1];
                            Iterator<String> it17 = it16;
                            StringBuilder sb14 = new StringBuilder(String.valueOf(str41).length() + 1 + String.valueOf(next9).length());
                            sb14.append(str41);
                            sb14.append(str2);
                            sb14.append(next9);
                            Log.w(strArr[0], sb14.toString(), exc2);
                            it16 = it17;
                            charSequence6 = charSequence6;
                        }
                        charSequence3 = charSequence6;
                    } else {
                        charSequence3 = charSequence;
                    }
                    zzcyqVar = zzcyq.zza;
                    objCreateFailure = companion2.createFailure(zzcyqVar);
                }
            }
            charSequence3 = charSequence;
            objCreateFailure = companion2.createFailure(zzcyqVar);
        } else {
            charSequence2 = "Awaiting data item sync complete";
            str5 = "awaitDataSyncCompletion(...)";
            charSequence3 = charSequence;
        }
        objectRef.element = objCreateFailure;
        longRef = new Ref.LongRef();
        longRef.element = j;
        str6 = str4;
        str7 = ")";
        strArr2 = strArr;
        d2 = d;
        i2 = i;
        zzcytVar = zzcytVar5;
        objectRef3 = objectRef11;
        i3 = 1;
        if (Result.m4802isFailureimpl(objectRef3.element)) {
        }
        T t22 = objectRef3.element;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t22);
        if (objM4798errorOrNullimpl != null) {
        }
        return t22;
    }
}
