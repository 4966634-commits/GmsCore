package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfpu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfpv zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfpu(zzfpv zzfpvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfpvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfpu(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfpu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            a aVar = this.zzb.zza;
            SharedSetting SETTING_PHONE_VERSION_INFO = com.google.android.clockwork.api.common.settings.zzbw.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_PHONE_VERSION_INFO, "SETTING_PHONE_VERSION_INFO");
            SingleValueStream singleValueStreamZza = aVar.zza(SETTING_PHONE_VERSION_INFO, Boxing.boxInt(Build.VERSION.SDK_INT));
            this.zza = 1;
            if (singleValueStreamZza.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = zzfpw.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            int i2 = Build.VERSION.SDK_INT;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 28);
            sb.append("sending phone build version ");
            sb.append(i2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
