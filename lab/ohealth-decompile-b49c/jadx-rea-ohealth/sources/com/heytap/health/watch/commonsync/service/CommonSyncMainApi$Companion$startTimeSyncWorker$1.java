package com.heytap.health.watch.commonsync.service;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.health.watch.commonsync.aidl.ICommonSyncMain;
import com.oplus.aiunit.vision.f2b;
import com.oplus.health.apiprovider.ClientManager;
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
@DebugMetadata(c = "com.heytap.health.watch.commonsync.service.CommonSyncMainApi$Companion$startTimeSyncWorker$1", f = "CommonSyncApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CommonSyncMainApi$Companion$startTimeSyncWorker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasDevices;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSyncMainApi$Companion$startTimeSyncWorker$1(boolean z, Continuation<? super CommonSyncMainApi$Companion$startTimeSyncWorker$1> continuation) {
        super(2, continuation);
        this.$hasDevices = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSyncMainApi$Companion$startTimeSyncWorker$1(this.$hasDevices, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            ICommonSyncMain iCommonSyncMain = (ICommonSyncMain) ClientManager.getInstance().getBuildService("api_provider_common_sync_main", new ClientManager.a() { // from class: com.heytap.health.watch.commonsync.service.b
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return ICommonSyncMain.Stub.asInterface(iBinder);
                }
            });
            if (iCommonSyncMain != null) {
                iCommonSyncMain.startTimeSyncWorker(this.$hasDevices);
            }
        } catch (RemoteException e) {
            f2b.g("CommonSyncMainApi", "startTimeSyncWorker  " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommonSyncMainApi$Companion$startTimeSyncWorker$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
