package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ThumbnailDataSource;
import com.heytap.health.video.thumbnail.TimelineThumbnailBatchLoader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0082\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112H\u0010\u001a\u001aD\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0013H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/mq3;", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/vho;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Lcom/oplus/aiunit/vision/vho;", "", "timeUs", "", "targetWidth", "targetHeight", "Landroid/graphics/Bitmap;", "b", "(Landroid/net/Uri;JII)Landroid/graphics/Bitmap;", "", "timesUs", "", "precise", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "bitmap", "Lkotlin/coroutines/Continuation;", "", "onFrame", "", "c", "(Landroid/net/Uri;[JIIZLkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()V", "Lcom/oplus/aiunit/vision/re8;", "Lcom/oplus/aiunit/vision/re8;", "glSource", "Lcom/oplus/aiunit/vision/kac;", "Lcom/oplus/aiunit/vision/kac;", "mmrSource", "Lcom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader;", "Lcom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader;", "batchLoader", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mq3 implements ThumbnailDataSource {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final re8 glSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final kac mmrSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TimelineThumbnailBatchLoader batchLoader;

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @NotNull
    public VideoMetadata a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.mmrSource.a(uri);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Bitmap b(@NotNull Uri uri, long timeUs, int targetWidth, int targetHeight) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmapB = this.glSource.b(uri, timeUs, targetWidth, targetHeight);
        return bitmapB == null ? this.mmrSource.b(uri, timeUs, targetWidth, targetHeight) : bitmapB;
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Object c(@NotNull Uri uri, @NotNull long[] jArr, int i, int i2, boolean z, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objB = this.batchLoader.b(uri, jArr, i, i2, z, function3, continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final void e() {
        this.glSource.e();
    }
}
