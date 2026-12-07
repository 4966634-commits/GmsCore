package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
final class zzijp extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zziju zzb;
    final /* synthetic */ CompletableDeferred zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijp(zziju zzijuVar, CompletableDeferred completableDeferred, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzijuVar;
        this.zzc = completableDeferred;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzijp zzijpVar = new zzijp(this.zzb, this.zzc, this.zzd, continuation);
        zzijpVar.zza = obj;
        return zzijpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzijp) create((zzijm) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzijm zzijmVar = (zzijm) this.zza;
        if (zzijmVar instanceof zziji) {
            zziju zzijuVar = this.zzb;
            int i = this.zzd;
            String[] strArr = zzijuVar.zze;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 43);
                sb.append("Request for favorite ");
                sb.append(i);
                sb.append(" is awaiting response.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.d(strArr[0], sb2.toString());
                }
            }
        } else if (zzijmVar instanceof zzijk) {
            zziju zzijuVar2 = this.zzb;
            int i2 = this.zzd;
            String[] strArr2 = zzijuVar2.zze;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 49);
                sb3.append("Photo sync request for favorite ");
                sb3.append(i2);
                sb3.append(" not yet started.");
                for (String str5 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str6 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.d(strArr2[0], sb4.toString());
                }
            }
        } else if (zzijmVar instanceof zzijj) {
            zziju zzijuVar3 = this.zzb;
            int i3 = this.zzd;
            String[] strArr3 = zzijuVar3.zze;
            if (Log.isLoggable(strArr3[0], 6)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                StringBuilder sb5 = new StringBuilder(String.valueOf(i3).length() + 32);
                sb5.append("Error trying to sync photos for ");
                sb5.append(i3);
                for (String str7 : StringsKt.chunked(sb5.toString(), length3)) {
                    String str8 = strArr3[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb6.append(str8);
                    sb6.append(" ");
                    sb6.append(str7);
                    Log.e(strArr3[0], sb6.toString());
                }
            }
            Boxing.boxBoolean(this.zzc.complete(null));
        } else {
            if (!(zzijmVar instanceof zzijl)) {
                throw new NoWhenBranchMatchedException();
            }
            zziju zzijuVar4 = this.zzb;
            int i4 = this.zzd;
            String[] strArr4 = zzijuVar4.zze;
            String str9 = strArr4[0];
            if (zzbne.zza() ? Log.isLoggable(str9, 3) : Log.isLoggable(str9, 4)) {
                int length4 = (4063 - strArr4[1].length()) - strArr4[0].length();
                StringBuilder sb7 = new StringBuilder(String.valueOf(i4).length() + 55);
                sb7.append("Obtained response for photo sync request with favorite ");
                sb7.append(i4);
                for (String str10 : StringsKt.chunked(sb7.toString(), length4)) {
                    String str11 = strArr4[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                    sb8.append(str11);
                    sb8.append(" ");
                    sb8.append(str10);
                    Log.d(strArr4[0], sb8.toString());
                }
            }
            Boxing.boxBoolean(this.zzc.complete(((zzijl) zzijmVar).zza()));
        }
        return Unit.INSTANCE;
    }
}
