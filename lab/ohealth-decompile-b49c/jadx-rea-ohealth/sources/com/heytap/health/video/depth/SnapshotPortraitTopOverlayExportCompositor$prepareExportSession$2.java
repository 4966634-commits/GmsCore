package com.heytap.health.video.depth;

import android.content.Context;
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
@DebugMetadata(c = "com.heytap.health.video.depth.SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2", f = "SnapshotPortraitTopOverlayExportCompositor.kt", i = {0, 0}, l = {119}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nSnapshotPortraitTopOverlayExportCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotPortraitTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,113:1\n116#2,11:114\n*S KotlinDebug\n*F\n+ 1 SnapshotPortraitTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2\n*L\n34#1:114,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SnapshotPortraitTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2(SnapshotPortraitTopOverlayExportCompositor snapshotPortraitTopOverlayExportCompositor, Continuation<? super SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2> continuation) {
        super(2, continuation);
        this.this$0 = snapshotPortraitTopOverlayExportCompositor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        SnapshotPortraitTopOverlayExportCompositor snapshotPortraitTopOverlayExportCompositor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.mutex;
            SnapshotPortraitTopOverlayExportCompositor snapshotPortraitTopOverlayExportCompositor2 = this.this$0;
            this.L$0 = mutex2;
            this.L$1 = snapshotPortraitTopOverlayExportCompositor2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            snapshotPortraitTopOverlayExportCompositor = snapshotPortraitTopOverlayExportCompositor2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            snapshotPortraitTopOverlayExportCompositor = (SnapshotPortraitTopOverlayExportCompositor) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            j jVar = snapshotPortraitTopOverlayExportCompositor.offscreenEngine;
            if (jVar != null) {
                jVar.h();
            }
            Context context = snapshotPortraitTopOverlayExportCompositor.appContext;
            Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            snapshotPortraitTopOverlayExportCompositor.offscreenEngine = new j(context, snapshotPortraitTopOverlayExportCompositor.snapshot);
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
        return ((SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
