package com.heytap.health.watch.calendar.manager;

import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kl2;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml2;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ol2;
import com.oplus.aiunit.vision.oy4;
import com.oplus.aiunit.vision.pp9;
import com.oplus.aiunit.vision.xmh;
import com.oplus.aiunit.vision.xv6;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.calendar.manager.CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1", f = "CalSyncDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCalSyncDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalSyncDispatcher.kt\ncom/heytap/health/watch/calendar/manager/CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n+ 3 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils$ensureReadPermission$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n362#2,13:198\n376#2:218\n366#3,2:211\n365#3,5:213\n1#4:219\n*S KotlinDebug\n*F\n+ 1 CalSyncDispatcher.kt\ncom/heytap/health/watch/calendar/manager/CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1\n*L\n76#1:198,13\n76#1:218\n76#1:211,2\n76#1:213,5\n*E\n"})
/* loaded from: classes2.dex */
public final class CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Node $node;
    final /* synthetic */ mvc $nodeStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1(Node node, mvc mvcVar, Continuation<? super CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1> continuation) {
        super(2, continuation);
        this.$node = node;
        this.$nodeStatus = mvcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1(this.$node, this.$nodeStatus, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        pp9 kl2Var;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ml2 ml2VarA = ol2.a(this.$node.getNodeId());
        f2b.o("CalHealth.CalSyncDispatcher", "onNodeStatusChanged nodeStatus " + this.$nodeStatus);
        mvc mvcVar = this.$nodeStatus;
        if (mvcVar == mvc.a.e) {
            if (el2.a.h()) {
                Result.m4888boximpl(CalSyncDispatcher.a.g());
            } else {
                f2b.g("CalHealth.CalUtils", "ensureReadPermission noPermission");
            }
            CalSyncDispatcher.mCalSync.onDestroy();
            CalSyncDispatcher.mLastConnectMac = this.$node.getNodeId();
            if (lo4.managerApi.isStubModule()) {
                el2.l(false);
                kl2Var = xv6.j;
            } else if (ml2VarA.p6()) {
                kl2Var = new kl2();
            } else {
                f2b.g("CalHealth.CalSyncDispatcher", "BondConn not support calendar");
                kl2Var = xv6.j;
            }
            CalSyncDispatcher.mCalSync = kl2Var;
            pp9 pp9Var = CalSyncDispatcher.mCalSync;
            String nodeId = this.$node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            pp9Var.b(nodeId);
        } else if (mvcVar == mvc.f.e) {
            CalSyncDispatcher.mCalSync.c();
            CalSyncDispatcher.mCalSync.onDestroy();
            CalSyncDispatcher.mCalSync = xv6.j;
        } else if (mvcVar == mvc.d.e) {
            oy4 oy4Var = new oy4();
            oy4Var.h(jf8.a());
            oy4Var.a();
        } else if (Intrinsics.areEqual(mvcVar, mvc.j.e)) {
            xmh.d(this.$node.getNodeId(), 0L);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
