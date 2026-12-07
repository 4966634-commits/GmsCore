package com.heytap.health.watch.records.ui;

import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.records.ui.DownloadedFileListFragment$onRecordStatusChanged$1$1", f = "DownloadedFileListFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "invokeSuspend", n = {"id", "it", "$i$a$-let-DownloadedFileListFragment$onRecordStatusChanged$1$1$1", "it", "$i$a$-let-DownloadedFileListFragment$onRecordStatusChanged$1$1$1$1", "$i$a$-let-DownloadedFileListFragment$onRecordStatusChanged$1$1$1$1$1"}, s = {"L$0", "L$1", "I$0", "J$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class DownloadedFileListFragment$onRecordStatusChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecordFileTaskInfo $it;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadedFileListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedFileListFragment$onRecordStatusChanged$1$1(DownloadedFileListFragment downloadedFileListFragment, RecordFileTaskInfo recordFileTaskInfo, Continuation<? super DownloadedFileListFragment$onRecordStatusChanged$1$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedFileListFragment;
        this.$it = recordFileTaskInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadedFileListFragment$onRecordStatusChanged$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String currentNodeId = this.this$0.getCurrentNodeId();
            if (currentNodeId != null) {
                RecordFileTaskInfo recordFileTaskInfo = this.$it;
                DownloadedFileListFragment downloadedFileListFragment = this.this$0;
                long fileId = recordFileTaskInfo.getFileId();
                RecordFileDbBean recordFileDbBeanC = com.heytap.health.watch.records.db.a.a.c(currentNodeId, fileId);
                if (recordFileDbBeanC != null) {
                    CoroutineContext coroutineContextF = fw8.a.f();
                    DownloadedFileListFragment$onRecordStatusChanged$1$1$1$1$1$1 downloadedFileListFragment$onRecordStatusChanged$1$1$1$1$1$1 = new DownloadedFileListFragment$onRecordStatusChanged$1$1$1$1$1$1(downloadedFileListFragment, recordFileDbBeanC, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(currentNodeId);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(recordFileDbBeanC);
                    this.I$0 = 0;
                    this.J$0 = fileId;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineContextF, downloadedFileListFragment$onRecordStatusChanged$1$1$1$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DownloadedFileListFragment$onRecordStatusChanged$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
