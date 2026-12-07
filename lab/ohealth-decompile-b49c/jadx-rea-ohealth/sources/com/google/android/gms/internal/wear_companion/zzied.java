package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzied extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ zzbaq zzc;
    final /* synthetic */ List zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzied(zzieq zzieqVar, zzbaq zzbaqVar, List list, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = zzbaqVar;
        this.zzd = list;
        this.zze = i;
        this.zzf = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzied(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzied) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzc;
        char c;
        char c2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzc = ((Result) obj).getZza();
        } else {
            zzieq zzieqVar = this.zzb;
            zzbaq zzbaqVar = this.zzc;
            List list = this.zzd;
            this.zza = 1;
            objZzc = zzieqVar.zzf.zzc(zzbaqVar, list, zzibb.zzb, null, null, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzieq zzieqVar2 = this.zzb;
        int i2 = this.zze;
        zzbaq zzbaqVar2 = this.zzc;
        List list2 = this.zzd;
        String str = this.zzf;
        if (Result.m4803isSuccessimpl(objZzc)) {
            Bitmap bitmap = (Bitmap) objZzc;
            synchronized (zzieqVar2.zzK) {
                try {
                    zzidz zzidzVar = zzieqVar2.zzM;
                    c = 1;
                    if (zzidzVar != null) {
                        c2 = 0;
                        if (i2 <= zzidzVar.zza()) {
                            String[] strArr = zzieqVar2.zzl;
                            if (Log.isLoggable(strArr[0], 4)) {
                                int length = (4063 - strArr[1].length()) - strArr[0].length();
                                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 30 + str.length() + 18 + zzidzVar.toString().length());
                                sb.append("Edit: abandoned PendingEdit(");
                                sb.append(i2);
                                sb.append(Consistents.SPLIT_DOS);
                                sb.append(str);
                                sb.append(") - superseded by ");
                                sb.append(zzidzVar);
                                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                                    String str3 = strArr[1];
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                                    sb2.append(str3);
                                    sb2.append(" ");
                                    sb2.append(str2);
                                    Log.i(strArr[0], sb2.toString());
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } else {
                        c2 = 0;
                    }
                    zzidz zzidzVar2 = new zzidz(i2, zzbaqVar2, list2, bitmap, str);
                    zzieqVar2.zzM = zzidzVar2;
                    String[] strArr2 = zzieqVar2.zzl;
                    if (Log.isLoggable(strArr2[c2], 4)) {
                        int length2 = (4063 - strArr2[1].length()) - strArr2[c2].length();
                        StringBuilder sb3 = new StringBuilder(zzidzVar2.toString().length() + 16);
                        sb3.append("Edit: committed ");
                        sb3.append(zzidzVar2);
                        for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                            String str5 = strArr2[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                            sb4.append(str5);
                            sb4.append(" ");
                            sb4.append(str4);
                            Log.i(strArr2[c2], sb4.toString());
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzieqVar2.zzH.zzb(new BitmapDrawable(zzieqVar2.zzg, bitmap));
        } else {
            c = 1;
            c2 = 0;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            String str6 = (String) objM4798errorOrNullimpl;
            String[] strArr3 = zzieqVar2.zzl;
            if (Log.isLoggable(strArr3[c2], 5)) {
                int length3 = (4063 - strArr3[c].length()) - strArr3[c2].length();
                StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + 30 + str.length() + 22 + str6.length());
                sb5.append("Edit: abandoned PendingEdit(");
                sb5.append(i2);
                sb5.append(Consistents.SPLIT_DOS);
                sb5.append(str);
                sb5.append(") - preview failed -- ");
                sb5.append(str6);
                for (String str7 : StringsKt.chunked(sb5.toString(), length3)) {
                    String str8 = strArr3[c];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb6.append(str8);
                    sb6.append(" ");
                    sb6.append(str7);
                    Log.w(strArr3[c2], sb6.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
