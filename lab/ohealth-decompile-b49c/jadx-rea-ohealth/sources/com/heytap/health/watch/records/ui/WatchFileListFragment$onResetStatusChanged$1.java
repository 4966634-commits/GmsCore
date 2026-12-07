package com.heytap.health.watch.records.ui;

import com.heytap.health.watch.records.R$string;
import com.heytap.health.watch.records.bean.BtnStatus;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.y6a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.records.ui.WatchFileListFragment$onResetStatusChanged$1", f = "WatchFileListFragment.kt", i = {1}, l = {y6a.PRIORITY_HIGH_30, 332}, m = "invokeSuspend", n = {"currentPendingTask"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class WatchFileListFragment$onResetStatusChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ WatchFileListFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.records.ui.WatchFileListFragment$onResetStatusChanged$1$1", f = "WatchFileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatchFileListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFileListFragment.kt\ncom/heytap/health/watch/records/ui/WatchFileListFragment$onResetStatusChanged$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,537:1\n1878#2,3:538\n*S KotlinDebug\n*F\n+ 1 WatchFileListFragment.kt\ncom/heytap/health/watch/records/ui/WatchFileListFragment$onResetStatusChanged$1$1\n*L\n333#1:538,3\n*E\n"})
    /* renamed from: com.heytap.health.watch.records.ui.WatchFileListFragment$onResetStatusChanged$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean[] $currentPendingTask;
        int label;
        final /* synthetic */ WatchFileListFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WatchFileListFragment watchFileListFragment, boolean[] zArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = watchFileListFragment;
            this.$currentPendingTask = zArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$currentPendingTask, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<RecordFileInfoWrap> listJ;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RecordFileStatusAdapter adapter = this.this$0.getAdapter();
            if (adapter != null && (listJ = adapter.J()) != null) {
                WatchFileListFragment watchFileListFragment = this.this$0;
                boolean[] zArr = this.$currentPendingTask;
                int i = 0;
                for (Object obj2 : listJ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    RecordFileInfoWrap recordFileInfoWrap = (RecordFileInfoWrap) obj2;
                    Intrinsics.checkNotNull(recordFileInfoWrap);
                    WatchFileListFragment.s3(watchFileListFragment, i, recordFileInfoWrap, zArr[i] ? BtnStatus.PROCESS : BtnStatus.NORMAL, 0, watchFileListFragment.getString(R$string.record_manager_item_wait_download), "", null, 64, null);
                    i = i2;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFileListFragment$onResetStatusChanged$1(WatchFileListFragment watchFileListFragment, Continuation<? super WatchFileListFragment$onResetStatusChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFileListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFileListFragment$onResetStatusChanged$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WatchFileListFragment watchFileListFragment = this.this$0;
            this.label = 1;
            obj = watchFileListFragment.B2(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        boolean[] zArr = (boolean[]) obj;
        a4h.a("WatchFileListFragment", "onResetStatusChanged " + zArr);
        CoroutineContext coroutineContextF = fw8.a.f();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, zArr, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(zArr);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFileListFragment$onResetStatusChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
