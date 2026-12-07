package com.oplus.aiunit.vision;

import android.content.Context;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0082\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042H\u0010\u001e\u001aD\b\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017H\u0096@¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u001c\u0010'\u001a\n %*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00100¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/ihj;", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "Landroid/content/Context;", "context", "", "precise", "<init>", "(Landroid/content/Context;Z)V", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/vho;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Lcom/oplus/aiunit/vision/vho;", "", "timeUs", "", "targetWidth", "targetHeight", "Landroid/graphics/Bitmap;", "b", "(Landroid/net/Uri;JII)Landroid/graphics/Bitmap;", "", "timesUs", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "bitmap", "Lkotlin/coroutines/Continuation;", "", "onFrame", "", "c", "(Landroid/net/Uri;[JIIZLkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()V", "Z", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/kac;", "Lcom/oplus/aiunit/vision/kac;", "mmr", "Lcom/oplus/aiunit/vision/re8;", "d", "Lcom/oplus/aiunit/vision/re8;", "gl", "Lcom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader;", "Lcom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader;", "batchLoader", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ihj implements ThumbnailDataSource {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean precise;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final kac mmr;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final re8 gl;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TimelineThumbnailBatchLoader batchLoader;

    public ihj(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.precise = z;
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.mmr = new kac(appContext, z);
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.gl = new re8(appContext, z);
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.batchLoader = new TimelineThumbnailBatchLoader(appContext, z);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @NotNull
    public VideoMetadata a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.mmr.a(uri);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Bitmap b(@NotNull Uri uri, long timeUs, int targetWidth, int targetHeight) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ncn ncnVar = ncn.a;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        return ncnVar.a(appContext, uri) ? this.gl.b(uri, timeUs, targetWidth, targetHeight) : this.mmr.b(uri, timeUs, targetWidth, targetHeight);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Object c(@NotNull Uri uri, @NotNull long[] jArr, int i, int i2, boolean z, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objB = this.batchLoader.b(uri, jArr, i, i2, z, function3, continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final void e() {
        this.gl.e();
    }

    public /* synthetic */ ihj(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }
}
