package com.heytap.health.video.depth;

import android.content.Context;
import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import kotlin.Metadata;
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
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor$prepareExportSession$2", f = "DepthCompositeTopOverlayExportCompositor.kt", i = {0, 0}, l = {128}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nDepthCompositeTopOverlayExportCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthCompositeTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor$prepareExportSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,122:1\n116#2,11:123\n*S KotlinDebug\n*F\n+ 1 DepthCompositeTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor$prepareExportSession$2\n*L\n40#1:123,11\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthCompositeTopOverlayExportCompositor$prepareExportSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TopOverlayExportSnapshot $snapshot;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DepthCompositeTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositeTopOverlayExportCompositor$prepareExportSession$2(DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor, TopOverlayExportSnapshot topOverlayExportSnapshot, Continuation<? super DepthCompositeTopOverlayExportCompositor$prepareExportSession$2> continuation) {
        super(2, continuation);
        this.this$0 = depthCompositeTopOverlayExportCompositor;
        this.$snapshot = topOverlayExportSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositeTopOverlayExportCompositor$prepareExportSession$2(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor;
        Mutex mutex;
        TopOverlayExportSnapshot topOverlayExportSnapshot;
        j jVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.offscreenCaptureMutex;
            depthCompositeTopOverlayExportCompositor = this.this$0;
            TopOverlayExportSnapshot topOverlayExportSnapshot2 = this.$snapshot;
            this.L$0 = mutex2;
            this.L$1 = depthCompositeTopOverlayExportCompositor;
            this.L$2 = topOverlayExportSnapshot2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            topOverlayExportSnapshot = topOverlayExportSnapshot2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            topOverlayExportSnapshot = (TopOverlayExportSnapshot) this.L$2;
            depthCompositeTopOverlayExportCompositor = (DepthCompositeTopOverlayExportCompositor) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            j jVar2 = depthCompositeTopOverlayExportCompositor.offscreenEngine;
            if (jVar2 != null) {
                jVar2.h();
            }
            if (topOverlayExportSnapshot != null) {
                Context context = depthCompositeTopOverlayExportCompositor.depthView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                jVar = new j(context, topOverlayExportSnapshot);
            } else {
                jVar = null;
            }
            depthCompositeTopOverlayExportCompositor.offscreenEngine = jVar;
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DepthCompositeTopOverlayExportCompositor$prepareExportSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
