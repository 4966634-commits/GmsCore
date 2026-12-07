package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzfzr extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzfzu zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzr(zzfzu zzfzuVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfzuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfzr zzfzrVar = new zzfzr(this.zzb, continuation);
        zzfzrVar.zza = obj;
        return zzfzrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzr) create((SettingResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SettingResult settingResult = (SettingResult) this.zza;
        if (settingResult.isAbsent()) {
            String[] strArrZza = this.zzb.zza();
            if (Log.isLoggable(strArrZza[0], 6)) {
                for (String str : StringsKt.chunked("Current lock screen state not available.", (4063 - strArrZza[1].length()) - strArrZza[0].length())) {
                    String str2 = strArrZza[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArrZza[0], sb.toString());
                }
            }
            objCreateFailure = Result.INSTANCE.createFailure(Unit.INSTANCE);
        } else {
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            com.google.android.clockwork.api.common.settings.zzad zzadVar = (com.google.android.clockwork.api.common.settings.zzad) value;
            Intrinsics.checkNotNullParameter(zzadVar, "<this>");
            int i = zzdtt.zzb[zzadVar.zza().ordinal()];
            if (i == 1) {
                objCreateFailure = null;
            } else if (i == 2) {
                objCreateFailure = LockScreenType.NONE;
            } else if (i == 3) {
                objCreateFailure = LockScreenType.PIN;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                objCreateFailure = LockScreenType.GESTURE;
            }
            if (objCreateFailure == null) {
                String[] strArrZza2 = this.zzb.zza();
                if (Log.isLoggable(strArrZza2[0], 6)) {
                    for (String str3 : StringsKt.chunked("Failed to resolve lock screen type.", (4063 - strArrZza2[1].length()) - strArrZza2[0].length())) {
                        String str4 = strArrZza2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArrZza2[0], sb2.toString());
                    }
                }
                objCreateFailure = Result.INSTANCE.createFailure(Unit.INSTANCE);
            }
        }
        this.zzb.zzh.zzb(Result.m4794boximpl(objCreateFailure));
        return Unit.INSTANCE;
    }
}
