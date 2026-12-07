package com.heytap.health.watch.calendar.manager;

import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.calendar.manager.CalSyncDispatcher$onOOBEPermissionGranted$1", f = "CalSyncDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCalSyncDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalSyncDispatcher.kt\ncom/heytap/health/watch/calendar/manager/CalSyncDispatcher$onOOBEPermissionGranted$1\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,197:1\n371#2,6:198\n*S KotlinDebug\n*F\n+ 1 CalSyncDispatcher.kt\ncom/heytap/health/watch/calendar/manager/CalSyncDispatcher$onOOBEPermissionGranted$1\n*L\n163#1:198,6\n*E\n"})
/* loaded from: classes2.dex */
public final class CalSyncDispatcher$onOOBEPermissionGranted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public CalSyncDispatcher$onOOBEPermissionGranted$1(Continuation<? super CalSyncDispatcher$onOOBEPermissionGranted$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalSyncDispatcher$onOOBEPermissionGranted$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (el2.a.h()) {
            CalSyncDispatcher.a.g();
            CalSyncDispatcher.mCalSync.d();
        } else {
            f2b.o("CalHealth.CalSyncDispatcher", "onOOBEPermissionGranted noPermission");
            el2.l(false);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalSyncDispatcher$onOOBEPermissionGranted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
