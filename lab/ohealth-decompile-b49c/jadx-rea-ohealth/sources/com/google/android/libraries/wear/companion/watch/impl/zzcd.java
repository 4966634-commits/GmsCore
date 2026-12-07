package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbgz;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzbyy;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzcd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcp zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcd(zzcp zzcpVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcpVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcd(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0336, code lost:
    
        if (r9.zzI(r18) == r1) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v12 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        ?? r17;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zza;
        boolean z = false;
        int i3 = 1;
        ResultKt.throwOnFailure(obj);
        if (i2 != 0) {
            if (i2 == 1) {
                objZzb = ((Result) obj).getZza();
            }
            return Unit.INSTANCE;
        }
        zzcp zzcpVar = this.zzb;
        String[] strArr = zzcpVar.zzP;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZza = zzcpVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 31);
            sb.append("disable connection for ");
            sb.append(strZza);
            sb.append(" started");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        nkm<Void> nkmVarDisableConnection = zzcpVar.zzg.disableConnection(zzcpVar.zza());
        Intrinsics.checkNotNullExpressionValue(nkmVarDisableConnection, "disableConnection(...)");
        this.zza = 1;
        objZzb = zzbiy.zzb(nkmVarDisableConnection, this);
        if (objZzb != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzcp zzcpVar2 = this.zzb;
        zzbpe zzbpeVar = this.zzc;
        if (Result.m4803isSuccessimpl(objZzb)) {
            String[] strArr2 = zzcpVar2.zzP;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                String strZza2 = zzcpVar2.zza();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strZza2).length() + 33);
                sb3.append("disable connection for ");
                sb3.append(strZza2);
                sb3.append(" completed");
                for (String str5 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str6 = strArr2[1];
                    boolean z2 = z;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.d(strArr2[z2 ? 1 : 0], sb4.toString());
                    z = z2 ? 1 : 0;
                }
            }
            boolean z3 = z;
            if (zzcpVar2.zzd != null) {
                String[] strArr3 = zzcpVar2.zzP;
                String str7 = strArr3[z3 ? 1 : 0];
                if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                    int length3 = (4063 - strArr3[1].length()) - strArr3[z3 ? 1 : 0].length();
                    String str8 = zzcpVar2.zzd;
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 44);
                    sb5.append("Canceling BT bonding process with ");
                    sb5.append(str8);
                    sb5.append(" if active");
                    for (String str9 : StringsKt.chunked(sb5.toString(), length3)) {
                        String str10 = strArr3[i3];
                        int i4 = i3;
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str10).length() + i3 + String.valueOf(str9).length());
                        sb6.append(str10);
                        sb6.append(" ");
                        sb6.append(str9);
                        Log.d(strArr3[z3 ? 1 : 0], sb6.toString());
                        i3 = i4;
                    }
                }
                i = i3;
                zzbyy zzbyyVar = zzcpVar2.zzr;
                zzbgz zzbgzVarZze = zzbgz.zze(zzcpVar2.zzo.getRemoteDevice(zzcpVar2.zzd));
                Intrinsics.checkNotNullExpressionValue(zzbgzVarZze, "wrap(...)");
                boolean zZzb = zzbyyVar.zzb(zzbgzVarZze);
                String[] strArr4 = zzcpVar2.zzP;
                String str11 = strArr4[z3 ? 1 : 0];
                if (zzbne.zza() ? Log.isLoggable(str11, 3) : Log.isLoggable(str11, 4)) {
                    int length4 = (4063 - strArr4[i].length()) - strArr4[z3 ? 1 : 0].length();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(zZzb).length() + 20);
                    sb7.append("Cancel bond result: ");
                    sb7.append(zZzb);
                    for (String str12 : StringsKt.chunked(sb7.toString(), length4)) {
                        String str13 = strArr4[i];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                        sb8.append(str13);
                        sb8.append(" ");
                        sb8.append(str12);
                        Log.d(strArr4[z3 ? 1 : 0], sb8.toString());
                    }
                }
            } else {
                i = 1;
            }
            zzbpeVar.zzb(SuccessOrFailure.SUCCESS);
            r17 = z3;
        } else {
            r17 = 0;
            i = 1;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr5 = zzcpVar2.zzP;
            if (Log.isLoggable(strArr5[r17], 5)) {
                int length5 = (4063 - strArr5[i].length()) - strArr5[r17].length();
                String strZza3 = zzcpVar2.zza();
                StringBuilder sb9 = new StringBuilder(String.valueOf(strZza3).length() + 30);
                sb9.append("disable connection for ");
                sb9.append(strZza3);
                sb9.append(" failed");
                for (String str14 : StringsKt.chunked(sb9.toString(), length5)) {
                    String str15 = strArr5[i];
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb10.append(str15);
                    sb10.append(" ");
                    sb10.append(str14);
                    Log.w(strArr5[r17], sb10.toString(), exc);
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.FAILURE);
        }
        this.zza = 2;
    }
}
