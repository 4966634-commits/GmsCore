package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.render.VideoOrientation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#JE\u0010(\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020 2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020*¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020*¢\u0006\u0004\b.\u0010,J\r\u0010/\u001a\u00020*¢\u0006\u0004\b/\u0010,J\r\u00100\u001a\u00020*¢\u0006\u0004\b0\u0010,J\r\u00101\u001a\u00020*¢\u0006\u0004\b1\u0010,J\r\u00102\u001a\u00020*¢\u0006\u0004\b2\u0010,¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/il5;", "", "<init>", "()V", "", "videoWidth", "videoHeight", "unappliedRotationDegrees", "containerRotationDegrees", "Lkotlin/Pair;", CmcdData.STREAM_TYPE_LIVE, "(IIII)Lkotlin/Pair;", "", "n", "(I)Z", "degrees", CmcdData.STREAMING_FORMAT_HLS, "(I)I", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "o", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "k", "j", "(Landroid/content/Context;Landroid/net/Uri;)I", "", TtmlNode.TAG_P, "(Landroid/content/Context;Landroid/net/Uri;)V", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "out", "b", "(Landroid/graphics/SurfaceTexture;[F)V", "surfaceTransform", "", "viewWidthPx", "viewHeightPx", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([FFFIII[F)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "d", "c", "g", "e", "f", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class il5 {

    @NotNull
    public static final il5 a = new il5();

    public final void a(@NotNull float[] surfaceTransform, float viewWidthPx, float viewHeightPx, int videoWidth, int videoHeight, int unappliedRotationDegrees, @NotNull float[] out) {
        Intrinsics.checkNotNullParameter(surfaceTransform, "surfaceTransform");
        Intrinsics.checkNotNullParameter(out, "out");
        VideoOrientation.a.b(surfaceTransform, viewWidthPx, viewHeightPx, videoWidth, videoHeight, unappliedRotationDegrees, out);
    }

    public final void b(@NotNull SurfaceTexture surfaceTexture, @NotNull float[] out) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Intrinsics.checkNotNullParameter(out, "out");
        VideoOrientation.a.c(surfaceTexture, out);
    }

    @NotNull
    public final String c() {
        return pl5.a.l();
    }

    @NotNull
    public final String d() {
        return pl5.a.m();
    }

    @NotNull
    public final String e() {
        return pl5.a.n();
    }

    @NotNull
    public final String f() {
        return pl5.a.o();
    }

    @NotNull
    public final String g() {
        return pl5.a.p();
    }

    public final int h(int degrees) {
        return VideoOrientation.a.f(degrees);
    }

    @NotNull
    public final String i() {
        return pl5.a.q();
    }

    public final int j(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return VideoOrientation.a.j(context, uri);
    }

    @Nullable
    public final Pair<Integer, Integer> k(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return VideoOrientation.a.k(context, uri);
    }

    @NotNull
    public final Pair<Integer, Integer> l(int videoWidth, int videoHeight, int unappliedRotationDegrees, int containerRotationDegrees) {
        return VideoOrientation.a.l(videoWidth, videoHeight, unappliedRotationDegrees, containerRotationDegrees);
    }

    @NotNull
    public final String m() {
        return pl5.a.r();
    }

    public final boolean n(int containerRotationDegrees) {
        return VideoOrientation.a.m(containerRotationDegrees);
    }

    @Nullable
    public final Pair<Integer, Integer> o(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return VideoOrientation.a.o(context, uri);
    }

    public final void p(@NotNull Context context, @NotNull Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        VideoOrientation.a.p(context, uri);
    }
}
