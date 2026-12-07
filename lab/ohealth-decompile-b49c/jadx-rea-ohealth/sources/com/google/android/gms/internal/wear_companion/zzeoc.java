package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzeoc extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzeod zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeoc(zzeod zzeodVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeodVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzeoc(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeoc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzeod zzeodVar = this.zzb;
            a aVar = zzeodVar.zzc;
            SharedSetting SETTING_PROXY_DNS_SERVERS = com.google.android.clockwork.api.common.settings.zzau.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_PROXY_DNS_SERVERS, "SETTING_PROXY_DNS_SERVERS");
            List list = zzeodVar.zzh;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dnsServers");
                list = null;
            }
            SingleValueStream singleValueStreamZza = aVar.zza(SETTING_PROXY_DNS_SERVERS, CollectionsKt.joinToString$default(list, ";", null, null, 0, null, zzeob.zza, 30, null));
            this.zza = 1;
            obj = singleValueStreamZza.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((SuccessOrFailure) obj).isSuccess()) {
            String str = zzeof.zzb;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to write DNS state to Settings.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
