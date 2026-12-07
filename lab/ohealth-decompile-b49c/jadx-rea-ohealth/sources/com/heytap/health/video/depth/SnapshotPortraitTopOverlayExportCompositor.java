package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import com.oplus.aiunit.vision.sre;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0015J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u000eJ*\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/video/depth/SnapshotPortraitTopOverlayExportCompositor;", "Lcom/oplus/aiunit/vision/sre;", "", "wasMainPlaying", "", "f", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exportWidth", "exportHeight", "", "presentationTimeUs", "Landroid/graphics/Bitmap;", "d", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/zin;", "Lcom/oplus/aiunit/vision/zin;", "snapshot", "Lcom/heytap/health/video/depth/j;", "c", "Lcom/heytap/health/video/depth/j;", "offscreenEngine", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "overlayGlDispatcher", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SnapshotPortraitTopOverlayExportCompositor implements sre {

    /* renamed from: a, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TopOverlayExportSnapshot snapshot;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public j offscreenEngine;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ExecutorCoroutineDispatcher overlayGlDispatcher;

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object b(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new SnapshotPortraitTopOverlayExportCompositor$captureBelowPortraitOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object d(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new SnapshotPortraitTopOverlayExportCompositor$captureTopOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object e(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(this.overlayGlDispatcher, new SnapshotPortraitTopOverlayExportCompositor$captureBackgroundOverlayBitmap$2(this, i, i2, j, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    public Object f(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.overlayGlDispatcher, new SnapshotPortraitTopOverlayExportCompositor$prepareExportSession$2(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // com.oplus.aiunit.vision.sre
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(@NotNull Continuation<? super Unit> continuation) {
        SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1 snapshotPortraitTopOverlayExportCompositor$finishExportSession$1;
        if (continuation instanceof SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1) {
            snapshotPortraitTopOverlayExportCompositor$finishExportSession$1 = (SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1) continuation;
            int i = snapshotPortraitTopOverlayExportCompositor$finishExportSession$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapshotPortraitTopOverlayExportCompositor$finishExportSession$1.label = i - Integer.MIN_VALUE;
            } else {
                snapshotPortraitTopOverlayExportCompositor$finishExportSession$1 = new SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1(this, continuation);
            }
        }
        Object obj = snapshotPortraitTopOverlayExportCompositor$finishExportSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snapshotPortraitTopOverlayExportCompositor$finishExportSession$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ExecutorCoroutineDispatcher executorCoroutineDispatcher = this.overlayGlDispatcher;
                SnapshotPortraitTopOverlayExportCompositor$finishExportSession$2 snapshotPortraitTopOverlayExportCompositor$finishExportSession$2 = new SnapshotPortraitTopOverlayExportCompositor$finishExportSession$2(this, null);
                snapshotPortraitTopOverlayExportCompositor$finishExportSession$1.label = 1;
                if (BuildersKt.withContext(executorCoroutineDispatcher, snapshotPortraitTopOverlayExportCompositor$finishExportSession$2, snapshotPortraitTopOverlayExportCompositor$finishExportSession$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.overlayGlDispatcher.close();
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.overlayGlDispatcher.close();
            throw th;
        }
    }
}
