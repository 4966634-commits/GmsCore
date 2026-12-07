package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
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
final class zziee extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ zzase zzc;
    final /* synthetic */ Integer zzd;
    final /* synthetic */ Integer zze;
    final /* synthetic */ zzbpe zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziee(zzieq zzieqVar, zzase zzaseVar, Integer num, Integer num2, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = zzaseVar;
        this.zzd = num;
        this.zze = num2;
        this.zzf = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziee(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziee) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zziee zzieeVar;
        Object objZzc;
        BitmapDrawable bitmapDrawable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzc = ((Result) obj).getZza();
            zzieeVar = this;
        } else {
            zzieq zzieqVar = this.zzb;
            zzibs zzibsVar = zzieqVar.zzf;
            zzbaq zzbaqVarZzd = zzieqVar.zzd();
            List listZze = zzieqVar.zze();
            zzase zzaseVar = this.zzc;
            Integer num = this.zzd;
            Integer num2 = this.zze;
            this.zza = 1;
            zzieeVar = this;
            objZzc = zzibsVar.zzc(zzbaqVarZzd, listZze, zzaseVar, num, num2, zzieeVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzieq zzieqVar2 = zzieeVar.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            bitmapDrawable = new BitmapDrawable(zzieqVar2.zzg, (Bitmap) objZzc);
        } else {
            String str = (String) objM4798errorOrNullimpl;
            String[] strArr = zzieqVar2.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str2 : StringsKt.chunked("Couldn't get highlight: ".concat(str), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.w(strArr[0], sb.toString());
                }
            }
            bitmapDrawable = null;
        }
        zzieeVar.zzf.zzb(zzioz.zza(bitmapDrawable));
        return Unit.INSTANCE;
    }
}
