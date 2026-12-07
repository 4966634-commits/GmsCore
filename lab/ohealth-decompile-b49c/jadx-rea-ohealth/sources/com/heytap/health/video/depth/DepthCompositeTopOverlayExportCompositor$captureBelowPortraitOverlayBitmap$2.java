package com.heytap.health.video.depth;

import android.graphics.Bitmap;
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
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2", f = "DepthCompositeTopOverlayExportCompositor.kt", i = {0, 0}, l = {128}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$2"})
@SourceDebugExtension({"SMAP\nDepthCompositeTopOverlayExportCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthCompositeTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,122:1\n116#2,11:123\n*S KotlinDebug\n*F\n+ 1 DepthCompositeTopOverlayExportCompositor.kt\ncom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2\n*L\n88#1:123,11\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $exportHeight;
    final /* synthetic */ int $exportWidth;
    final /* synthetic */ long $presentationTimeUs;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DepthCompositeTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2(DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor, int i, int i2, long j, Continuation<? super DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = depthCompositeTopOverlayExportCompositor;
        this.$exportWidth = i;
        this.$exportHeight = i2;
        this.$presentationTimeUs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2(this.this$0, this.$exportWidth, this.$exportHeight, this.$presentationTimeUs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor;
        int i;
        Mutex mutex;
        int i2;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.offscreenCaptureMutex;
            depthCompositeTopOverlayExportCompositor = this.this$0;
            i = this.$exportWidth;
            int i4 = this.$exportHeight;
            long j2 = this.$presentationTimeUs;
            this.L$0 = mutex2;
            this.L$1 = depthCompositeTopOverlayExportCompositor;
            this.I$0 = i;
            this.I$1 = i4;
            this.J$0 = j2;
            this.I$2 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            i2 = i4;
            j = j2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            i2 = this.I$1;
            i = this.I$0;
            depthCompositeTopOverlayExportCompositor = (DepthCompositeTopOverlayExportCompositor) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            j jVar = depthCompositeTopOverlayExportCompositor.offscreenEngine;
            return jVar != null ? jVar.m(i, i2, j) : null;
        } finally {
            mutex.unlock(null);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
