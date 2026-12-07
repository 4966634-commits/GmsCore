package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhwo extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhwq zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhwo(zzhwq zzhwqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhwqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhwo zzhwoVar = new zzhwo(this.zzb, continuation);
        zzhwoVar.zza = obj;
        return zzhwoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhwo) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem != null) {
            this.zzb.zzj(dataItem);
        } else {
            String[] strArr = this.zzb.zzf;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Error parsing oem setup info data item.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
