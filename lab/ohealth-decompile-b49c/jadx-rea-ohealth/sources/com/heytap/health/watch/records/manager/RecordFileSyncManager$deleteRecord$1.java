package com.heytap.health.watch.records.manager;

import android.net.Uri;
import com.heytap.health.watch.records.db.a;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.cvg;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.jhm;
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
@DebugMetadata(c = "com.heytap.health.watch.records.manager.RecordFileSyncManager$deleteRecord$1", f = "RecordFileSyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRecordFileSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordFileSyncManager.kt\ncom/heytap/health/watch/records/manager/RecordFileSyncManager$deleteRecord$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,323:1\n29#2:324\n*S KotlinDebug\n*F\n+ 1 RecordFileSyncManager.kt\ncom/heytap/health/watch/records/manager/RecordFileSyncManager$deleteRecord$1\n*L\n268#1:324\n*E\n"})
/* loaded from: classes2.dex */
public final class RecordFileSyncManager$deleteRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fileId;
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $nodeId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFileSyncManager$deleteRecord$1(String str, long j, String str2, Continuation<? super RecordFileSyncManager$deleteRecord$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
        this.$fileId = j;
        this.$fileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFileSyncManager$deleteRecord$1(this.$nodeId, this.$fileId, this.$fileName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecordFileDbBean recordFileDbBeanC;
        String uri;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        a aVar = a.a;
        if (aVar.c(this.$nodeId, this.$fileId) != null) {
            String str = this.$nodeId;
            long j = this.$fileId;
            if (jhm.a.b() && (recordFileDbBeanC = aVar.c(str, j)) != null && (uri = recordFileDbBeanC.getUri()) != null) {
                Boxing.boxBoolean(emg.a.c(Uri.parse(uri)));
            }
            aVar.b(str, j);
        }
        cvg.a.e(RecordFileSyncManager.mOnStatusListeners, this.$nodeId, this.$fileName, this.$fileId);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecordFileSyncManager$deleteRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
