package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
final class zzevh extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzevi zzb;
    final /* synthetic */ SharedSetting zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzevh(zzevi zzeviVar, SharedSetting sharedSetting, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeviVar;
        this.zzc = sharedSetting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzevh zzevhVar = new zzevh(this.zzb, this.zzc, continuation);
        zzevhVar.zza = obj;
        return zzevhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzevh) create((SettingResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SettingResult settingResult = (SettingResult) this.zza;
        if (settingResult.getIsError() || settingResult.isAbsent()) {
            Boolean bool = (Boolean) this.zzc.getFallbackValue();
            zBooleanValue = bool != null ? bool.booleanValue() : true;
        } else {
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            zBooleanValue = ((Boolean) value).booleanValue();
        }
        zzevi zzeviVar = this.zzb;
        zzeviVar.zze = zBooleanValue;
        String str = zzevi.zzh;
        if (Log.isLoggable(str, 4)) {
            boolean z = zzeviVar.zze;
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 44);
            sb.append("Block silent notifications setting changed: ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        CompletableDeferred completableDeferred = zzeviVar.zzg;
        Unit unit = Unit.INSTANCE;
        completableDeferred.complete(unit);
        return unit;
    }
}
