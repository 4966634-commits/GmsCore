package com.heytap.health.watch.records.ui;

import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a4h;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.records.ui.DownloadedFileListFragment$onRecordDeleted$1", f = "DownloadedFileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDownloadedFileListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadedFileListFragment.kt\ncom/heytap/health/watch/records/ui/DownloadedFileListFragment$onRecordDeleted$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
/* loaded from: classes2.dex */
public final class DownloadedFileListFragment$onRecordDeleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fileId;
    int label;
    final /* synthetic */ DownloadedFileListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedFileListFragment$onRecordDeleted$1(DownloadedFileListFragment downloadedFileListFragment, long j, Continuation<? super DownloadedFileListFragment$onRecordDeleted$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedFileListFragment;
        this.$fileId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadedFileListFragment$onRecordDeleted$1(this.this$0, this.$fileId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecordFileInfoWrap recordFileInfoWrap;
        List<RecordFileInfoWrap> listJ;
        List<RecordFileInfoWrap> listJ2;
        Object next;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecordFileStatusAdapter adapter = this.this$0.getAdapter();
        Integer numBoxInt = null;
        if (adapter == null || (listJ2 = adapter.J()) == null) {
            recordFileInfoWrap = null;
        } else {
            long j = this.$fileId;
            Iterator<T> it = listJ2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((RecordFileInfoWrap) next).getRecordFileInfo().getFileId() == j) {
                    break;
                }
            }
            recordFileInfoWrap = (RecordFileInfoWrap) next;
        }
        RecordFileStatusAdapter adapter2 = this.this$0.getAdapter();
        if (adapter2 != null && (listJ = adapter2.J()) != null) {
            numBoxInt = Boxing.boxInt(listJ.indexOf(recordFileInfoWrap));
        }
        a4h.a("DownloadedFileListFragment", "onRecordDeleted target " + recordFileInfoWrap + " index " + numBoxInt);
        this.this$0.r1(numBoxInt);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DownloadedFileListFragment$onRecordDeleted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
