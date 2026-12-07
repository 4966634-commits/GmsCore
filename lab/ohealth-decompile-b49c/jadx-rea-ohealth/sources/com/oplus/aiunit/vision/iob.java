package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Binder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0007\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/iob;", "Landroid/os/Binder;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Bitmap;", "d", "()Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)V", "timeBitmap", "j", "c", "g", "textBitmap", "", "k", "Ljava/util/List;", "e", "()Ljava/util/List;", "(Ljava/util/List;)V", "topBitmaps", CmcdData.STREAM_TYPE_LIVE, "b", "f", "backgroundBitmap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class iob extends Binder {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public volatile Bitmap timeBitmap;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public volatile Bitmap textBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public volatile List<Bitmap> topBitmaps = CollectionsKt.emptyList();

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public volatile Bitmap backgroundBitmap;

    public final void a() {
        this.timeBitmap = null;
        this.textBitmap = null;
        this.topBitmaps = CollectionsKt.emptyList();
        this.backgroundBitmap = null;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getBackgroundBitmap() {
        return this.backgroundBitmap;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Bitmap getTextBitmap() {
        return this.textBitmap;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Bitmap getTimeBitmap() {
        return this.timeBitmap;
    }

    @NotNull
    public final List<Bitmap> e() {
        return this.topBitmaps;
    }

    public final void f(@Nullable Bitmap bitmap) {
        this.backgroundBitmap = bitmap;
    }

    public final void g(@Nullable Bitmap bitmap) {
        this.textBitmap = bitmap;
    }

    public final void h(@Nullable Bitmap bitmap) {
        this.timeBitmap = bitmap;
    }

    public final void i(@NotNull List<Bitmap> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.topBitmaps = list;
    }
}
