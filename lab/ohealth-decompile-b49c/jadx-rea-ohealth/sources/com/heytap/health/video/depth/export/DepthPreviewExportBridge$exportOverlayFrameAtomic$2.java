package com.heytap.health.video.depth.export;

import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import com.heytap.health.video.internal.export.b;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.ua7;
import com.oplus.aiunit.vision.vm5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/video/internal/export/b$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/video/internal/export/b$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.depth.export.DepthPreviewExportBridge$exportOverlayFrameAtomic$2", f = "DepthPreviewExportBridge.kt", i = {0, 1, 1, 2, 2, 3, 3, 3}, l = {106, 112, 127, 129}, m = "invokeSuspend", n = {"t0", "t0", "codecFeedActive", "t0", "codecFeedActive", "t0", "codecFeedActive", "timeoutMs"}, s = {"J$0", "J$0", "I$0", "J$0", "I$0", "J$0", "I$0", "J$1"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge$exportOverlayFrameAtomic$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super b.FrameBitmaps>, Object> {
    final /* synthetic */ boolean $flatCompositeExport;
    final /* synthetic */ int $frameIndex;
    final /* synthetic */ ExportDepthSplitLayout $layout;
    final /* synthetic */ boolean $markSeekStale;
    final /* synthetic */ int $outHeight;
    final /* synthetic */ int $outWidth;
    final /* synthetic */ PortraitOverlayFrames $overlays;
    final /* synthetic */ boolean $performSeek;
    final /* synthetic */ long $targetMs;
    int I$0;
    long J$0;
    long J$1;
    int label;
    final /* synthetic */ DepthPreviewExportBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewExportBridge$exportOverlayFrameAtomic$2(DepthPreviewExportBridge depthPreviewExportBridge, boolean z, long j, boolean z2, int i, int i2, int i3, ExportDepthSplitLayout exportDepthSplitLayout, PortraitOverlayFrames portraitOverlayFrames, boolean z3, Continuation<? super DepthPreviewExportBridge$exportOverlayFrameAtomic$2> continuation) {
        super(2, continuation);
        this.this$0 = depthPreviewExportBridge;
        this.$performSeek = z;
        this.$targetMs = j;
        this.$markSeekStale = z2;
        this.$frameIndex = i;
        this.$outWidth = i2;
        this.$outHeight = i3;
        this.$layout = exportDepthSplitLayout;
        this.$overlays = portraitOverlayFrames;
        this.$flatCompositeExport = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthPreviewExportBridge$exportOverlayFrameAtomic$2(this.this$0, this.$performSeek, this.$targetMs, this.$markSeekStale, this.$frameIndex, this.$outWidth, this.$outHeight, this.$layout, this.$overlays, this.$flatCompositeExport, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
    
        if (r4 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        long jCurrentTimeMillis;
        int i;
        Object obj2;
        Object objD;
        boolean zW;
        vm5 vm5Var;
        long j;
        Object objV1;
        int i2;
        long j2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.F()) {
                return null;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            this.this$0.host.b().S2();
            vm5 vm5Var2 = this.this$0.host;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            if (vm5Var2.F(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i = this.I$0;
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
                objD = obj;
                obj2 = null;
                zW = ((Boolean) objD).booleanValue();
                if (!zW) {
                    tho.e("DepthCompositePlayer", "exportFrameAtomic position failed frameIndex=" + this.$frameIndex + " exportMs=" + this.$targetMs + " codecFeed=" + (i != 0));
                    return obj2;
                }
                this.this$0.host.k();
                this.this$0.host.p();
                vm5Var = this.this$0.host;
                this.J$0 = jCurrentTimeMillis;
                this.I$0 = i;
                this.label = 3;
                if (vm5Var.F(this) != coroutine_suspended) {
                    j = jCurrentTimeMillis;
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(iho.a.d(), 50L) * 4;
                    SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.this$0.host.b();
                    this.J$0 = j;
                    this.I$0 = i;
                    this.J$1 = jCoerceAtLeast;
                    this.label = 4;
                    objV1 = singleVideoDepthCompositeViewB.v1(jCoerceAtLeast, this);
                    if (objV1 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i3 == 3) {
                i = this.I$0;
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
                obj2 = null;
                long jCoerceAtLeast2 = RangesKt.coerceAtLeast(iho.a.d(), 50L) * 4;
                SingleVideoDepthCompositeView singleVideoDepthCompositeViewB2 = this.this$0.host.b();
                this.J$0 = j;
                this.I$0 = i;
                this.J$1 = jCoerceAtLeast2;
                this.label = 4;
                objV1 = singleVideoDepthCompositeViewB2.v1(jCoerceAtLeast2, this);
                if (objV1 != coroutine_suspended) {
                    i2 = i;
                    j2 = j;
                    if (!((Boolean) objV1).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$0;
            j2 = this.J$0;
            ResultKt.throwOnFailure(obj);
            obj2 = null;
            objV1 = obj;
            if (!((Boolean) objV1).booleanValue()) {
                b.FrameBitmaps frameBitmapsA2 = this.this$0.host.b().a2(this.$outWidth, this.$outHeight, this.$layout, this.$overlays, true, this.$flatCompositeExport);
                int i4 = this.$frameIndex;
                if (i4 % 10 == 0) {
                    long j3 = this.$targetMs;
                    boolean z = i2 != 0;
                    tho.d("DepthCompositePlayer", "exportFrameAtomic frame=" + i4 + " exportMs=" + j3 + " codecFeed=" + z + " awaitMs=" + (System.currentTimeMillis() - j2));
                }
                return frameBitmapsA2;
            }
            tho.e("DepthCompositePlayer", "exportFrameAtomic oes timeout frameIndex=" + this.$frameIndex + " exportMs=" + this.$targetMs + " markStale=" + this.$markSeekStale + " performSeek=" + this.$performSeek + " codecFeed=" + (i2 != 0));
            return obj2;
        }
        jCurrentTimeMillis = this.J$0;
        ResultKt.throwOnFailure(obj);
        ua7 ua7Var = this.this$0.overlayCodecFeeder;
        i = (ua7Var == null || !ua7Var.c()) ? 0 : 1;
        if (!this.$performSeek) {
            obj2 = null;
            if (this.$markSeekStale) {
                this.this$0.host.b().r2();
            }
            this.this$0.host.k();
            this.this$0.host.p();
            vm5Var = this.this$0.host;
            this.J$0 = jCurrentTimeMillis;
            this.I$0 = i;
            this.label = 3;
            if (vm5Var.F(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 0) {
            obj2 = null;
            zW = this.this$0.w(this.$targetMs, this.$markSeekStale);
            if (!zW) {
            }
            this.this$0.host.k();
            this.this$0.host.p();
            vm5Var = this.this$0.host;
            this.J$0 = jCurrentTimeMillis;
            this.I$0 = i;
            this.label = 3;
            if (vm5Var.F(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        obj2 = null;
        DepthPreviewExportBridge depthPreviewExportBridge = this.this$0;
        long j4 = this.$targetMs;
        boolean z2 = this.$markSeekStale;
        this.J$0 = jCurrentTimeMillis;
        this.I$0 = i;
        this.label = 2;
        objD = depthPreviewExportBridge.D(j4, z2, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super b.FrameBitmaps> continuation) {
        return ((DepthPreviewExportBridge$exportOverlayFrameAtomic$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
