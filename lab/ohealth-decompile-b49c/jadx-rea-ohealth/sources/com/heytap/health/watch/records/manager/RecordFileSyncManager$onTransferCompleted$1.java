package com.heytap.health.watch.records.manager;

import android.net.Uri;
import com.oplus.aiunit.vision.yn7;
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
@DebugMetadata(c = "com.heytap.health.watch.records.manager.RecordFileSyncManager$onTransferCompleted$1", f = "RecordFileSyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecordFileSyncManager$onTransferCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fileId;
    final /* synthetic */ yn7 $fileTaskInfo;
    final /* synthetic */ Uri $fileUri;
    final /* synthetic */ String $macAddress;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFileSyncManager$onTransferCompleted$1(Uri uri, long j, yn7 yn7Var, String str, Continuation<? super RecordFileSyncManager$onTransferCompleted$1> continuation) {
        super(2, continuation);
        this.$fileUri = uri;
        this.$fileId = j;
        this.$fileTaskInfo = yn7Var;
        this.$macAddress = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFileSyncManager$onTransferCompleted$1(this.$fileUri, this.$fileId, this.$fileTaskInfo, this.$macAddress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Uri uri = this.$fileUri;
        if (uri != null) {
            RecordFileSyncManager.i.C(this.$macAddress, this.$fileId, this.$fileTaskInfo, uri, true);
        }
        RecordFileSyncManager recordFileSyncManager = RecordFileSyncManager.i;
        recordFileSyncManager.A(this.$fileId, this.$fileTaskInfo);
        recordFileSyncManager.M(this.$macAddress);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecordFileSyncManager$onTransferCompleted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
