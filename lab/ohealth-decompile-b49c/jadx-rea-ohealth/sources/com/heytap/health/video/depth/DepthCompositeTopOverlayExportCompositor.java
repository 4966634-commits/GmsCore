package com.heytap.health.video.depth;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import com.oplus.aiunit.vision.ned;
import com.oplus.aiunit.vision.ryd;
import com.oplus.aiunit.vision.sre;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ*\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0012J*\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor;", "Lcom/oplus/aiunit/vision/sre;", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "depthView", "<init>", "(Lcom/heytap/health/video/depth/DepthCompositePlayerView;)V", "", "wasMainPlaying", "", "f", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exportWidth", "exportHeight", "", "presentationTimeUs", "Landroid/graphics/Bitmap;", "e", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "Lcom/heytap/health/video/depth/j;", "Lcom/heytap/health/video/depth/j;", "offscreenEngine", "Lkotlinx/coroutines/sync/Mutex;", "c", "Lkotlinx/coroutines/sync/Mutex;", "offscreenCaptureMutex", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "overlayGlDispatcher", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DepthCompositeTopOverlayExportCompositor implements sre {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DepthCompositePlayerView depthView;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public j offscreenEngine;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Mutex offscreenCaptureMutex;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ExecutorCoroutineDispatcher overlayGlDispatcher;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositeTopOverlayExportCompositor$a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "portrait", "topOverlay", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bitmap a(@NotNull Bitmap portrait, @Nullable Bitmap topOverlay) {
            Intrinsics.checkNotNullParameter(portrait, "portrait");
            return ryd.a.a(portrait, topOverlay);
        }

        public Companion() {
        }
    }

    public DepthCompositeTopOverlayExportCompositor(@NotNull DepthCompositePlayerView depthView) {
        Intrinsics.checkNotNullParameter(depthView, "depthView");
        this.depthView = depthView;
        this.offscreenCaptureMutex = MutexKt.Mutex$default(false, 1, null);
        this.overlayGlDispatcher = ned.c(ned.a, null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object b(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new DepthCompositeTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object d(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new DepthCompositeTopOverlayExportCompositor$captureTopOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object e(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new DepthCompositeTopOverlayExportCompositor$captureBackgroundOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(boolean z, @NotNull Continuation<? super Unit> continuation) {
        DepthCompositeTopOverlayExportCompositor$prepareExportSession$1 depthCompositeTopOverlayExportCompositor$prepareExportSession$1;
        if (continuation instanceof DepthCompositeTopOverlayExportCompositor$prepareExportSession$1) {
            depthCompositeTopOverlayExportCompositor$prepareExportSession$1 = (DepthCompositeTopOverlayExportCompositor$prepareExportSession$1) continuation;
            int i = depthCompositeTopOverlayExportCompositor$prepareExportSession$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositeTopOverlayExportCompositor$prepareExportSession$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositeTopOverlayExportCompositor$prepareExportSession$1 = new DepthCompositeTopOverlayExportCompositor$prepareExportSession$1(this, continuation);
            }
        }
        Object objWithContext = depthCompositeTopOverlayExportCompositor$prepareExportSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositeTopOverlayExportCompositor$prepareExportSession$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1 depthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1 = new DepthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1(this, z, null);
            depthCompositeTopOverlayExportCompositor$prepareExportSession$1.Z$0 = z;
            depthCompositeTopOverlayExportCompositor$prepareExportSession$1.label = 1;
            objWithContext = BuildersKt.withContext(main, depthCompositeTopOverlayExportCompositor$prepareExportSession$snapshot$1, depthCompositeTopOverlayExportCompositor$prepareExportSession$1);
            if (objWithContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
            return Unit.INSTANCE;
        }
        z = depthCompositeTopOverlayExportCompositor$prepareExportSession$1.Z$0;
        ResultKt.throwOnFailure(objWithContext);
        TopOverlayExportSnapshot topOverlayExportSnapshot = (TopOverlayExportSnapshot) objWithContext;
        ExecutorCoroutineDispatcher executorCoroutineDispatcher = this.overlayGlDispatcher;
        DepthCompositeTopOverlayExportCompositor$prepareExportSession$2 depthCompositeTopOverlayExportCompositor$prepareExportSession$2 = new DepthCompositeTopOverlayExportCompositor$prepareExportSession$2(this, topOverlayExportSnapshot, null);
        depthCompositeTopOverlayExportCompositor$prepareExportSession$1.L$0 = SpillingKt.nullOutSpilledVariable(topOverlayExportSnapshot);
        depthCompositeTopOverlayExportCompositor$prepareExportSession$1.Z$0 = z;
        depthCompositeTopOverlayExportCompositor$prepareExportSession$1.label = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(@NotNull Continuation<? super Unit> continuation) {
        DepthCompositeTopOverlayExportCompositor$finishExportSession$1 depthCompositeTopOverlayExportCompositor$finishExportSession$1;
        if (continuation instanceof DepthCompositeTopOverlayExportCompositor$finishExportSession$1) {
            depthCompositeTopOverlayExportCompositor$finishExportSession$1 = (DepthCompositeTopOverlayExportCompositor$finishExportSession$1) continuation;
            int i = depthCompositeTopOverlayExportCompositor$finishExportSession$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositeTopOverlayExportCompositor$finishExportSession$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositeTopOverlayExportCompositor$finishExportSession$1 = new DepthCompositeTopOverlayExportCompositor$finishExportSession$1(this, continuation);
            }
        }
        Object obj = depthCompositeTopOverlayExportCompositor$finishExportSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositeTopOverlayExportCompositor$finishExportSession$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ExecutorCoroutineDispatcher executorCoroutineDispatcher = this.overlayGlDispatcher;
                DepthCompositeTopOverlayExportCompositor$finishExportSession$2 depthCompositeTopOverlayExportCompositor$finishExportSession$2 = new DepthCompositeTopOverlayExportCompositor$finishExportSession$2(this, null);
                depthCompositeTopOverlayExportCompositor$finishExportSession$1.label = 1;
                if (BuildersKt.withContext(executorCoroutineDispatcher, depthCompositeTopOverlayExportCompositor$finishExportSession$2, depthCompositeTopOverlayExportCompositor$finishExportSession$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.overlayGlDispatcher.close();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            DepthCompositeTopOverlayExportCompositor$finishExportSession$3 depthCompositeTopOverlayExportCompositor$finishExportSession$3 = new DepthCompositeTopOverlayExportCompositor$finishExportSession$3(this, null);
            depthCompositeTopOverlayExportCompositor$finishExportSession$1.label = 2;
            this = BuildersKt.withContext(main, depthCompositeTopOverlayExportCompositor$finishExportSession$3, depthCompositeTopOverlayExportCompositor$finishExportSession$1);
        } catch (Throwable th) {
            this.overlayGlDispatcher.close();
            throw th;
        }
    }
}
