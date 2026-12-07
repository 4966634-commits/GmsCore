package com.heytap.health.watch.commonsync.service;

import android.os.RemoteException;
import com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.commonsync.service.CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1", f = "CommonSyncApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isTimeZoneChange;
    final /* synthetic */ int $syncType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1(boolean z, int i, Continuation<? super CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1> continuation) {
        super(2, continuation);
        this.$isTimeZoneChange = z;
        this.$syncType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1(this.$isTimeZoneChange, this.$syncType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            ICommonSyncTransport iCommonSyncTransportB = CommonSyncTransportApi.INSTANCE.b();
            if (iCommonSyncTransportB != null) {
                iCommonSyncTransportB.onTimeChangedFromOOBE(this.$isTimeZoneChange, this.$syncType);
            }
        } catch (RemoteException e) {
            f2b.g("CommonSyncTransportApi", "onTimeChangedFromOOBE " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
