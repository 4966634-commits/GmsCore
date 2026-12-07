package com.heytap.health.watch.records.ipc;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.health.watch.records.IRecordFileSync;
import com.heytap.health.watch.records.ipc.RecordFileTransportApi;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.records.ipc.RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1", f = "RecordFileApiProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fileId;
    final /* synthetic */ String $nodeId;
    final /* synthetic */ String $taskId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1(String str, String str2, long j, Continuation<? super RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
        this.$taskId = str2;
        this.$fileId = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$lambda$1(String str, String str2, long j) throws RemoteException {
        IRecordFileSync iRecordFileSync = (IRecordFileSync) ClientManager.getInstance().getBuildService("api_record_file_transport_provider", new ClientManager.a() { // from class: com.heytap.health.watch.records.ipc.f
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IRecordFileSync.Stub.asInterface(iBinder);
            }
        });
        if (iRecordFileSync == null) {
            return null;
        }
        iRecordFileSync.cancelTaskAndContinueNext(str, str2, j, true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1(this.$nodeId, this.$taskId, this.$fileId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecordFileTransportApi.Companion companion = RecordFileTransportApi.INSTANCE;
        final String str = this.$nodeId;
        final String str2 = this.$taskId;
        final long j = this.$fileId;
        companion.i(new Function0() { // from class: com.heytap.health.watch.records.ipc.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1.invokeSuspend$lambda$1(str, str2, j);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
