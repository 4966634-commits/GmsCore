package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.oplus.aiunit.vision.dzd;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/dm5;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/zgo;", "editor", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dzd;", "spec", "", "previewHostWidthPx", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zgo;Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd;I)J", "Lcom/oplus/aiunit/vision/dzd$c;", "", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd$c;)V", "overlayId", "", "b", "(Lcom/oplus/aiunit/vision/zgo;JLcom/oplus/aiunit/vision/dzd$c;Landroid/content/Context;)Z", "Landroid/net/Uri;", "uri", "Lkotlin/Pair;", "c", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class dm5 {

    @NotNull
    public static final dm5 a = new dm5();

    public final long a(@NotNull zgo editor, @NotNull Context context, @NotNull dzd spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        DepthOverlayExportTrack depthOverlayExportTrackA = ezd.a(spec);
        if (spec instanceof dzd.Image) {
            dzd.Image image = (dzd.Image) spec;
            return bm5.a.b(editor, context, image.getUri(), previewHostWidthPx, image.getLayerZ(), image.getAlpha(), image.getIncludeInExport(), depthOverlayExportTrackA, image.getLayout());
        }
        if (spec instanceof dzd.PlainVideo) {
            dzd.PlainVideo plainVideo = (dzd.PlainVideo) spec;
            return bm5.a.c(editor, context, plainVideo.getUri(), previewHostWidthPx, plainVideo.getLayerZ(), plainVideo.getAlpha(), plainVideo.getIncludeInExport(), depthOverlayExportTrackA);
        }
        if (spec instanceof dzd.SplitPortraitVideo) {
            dzd.SplitPortraitVideo splitPortraitVideo = (dzd.SplitPortraitVideo) spec;
            return bm5.a.d(editor, context, splitPortraitVideo.getUri(), previewHostWidthPx, splitPortraitVideo.getMaskThreshold(), splitPortraitVideo.getMaskSoftness(), splitPortraitVideo.getLayerZ(), splitPortraitVideo.getAlpha(), splitPortraitVideo.getIncludeInExport(), depthOverlayExportTrackA);
        }
        if (spec instanceof dzd.MaskedSlotVideo) {
            dzd.MaskedSlotVideo maskedSlotVideo = (dzd.MaskedSlotVideo) spec;
            return bm5.a.e(editor, context, maskedSlotVideo, maskedSlotVideo.getLayerZ(), maskedSlotVideo.getAlpha(), maskedSlotVideo.getIncludeInExport(), depthOverlayExportTrackA);
        }
        if (!(spec instanceof dzd.CustomView)) {
            throw new NoWhenBranchMatchedException();
        }
        dzd.CustomView customView = (dzd.CustomView) spec;
        if (!customView.getReplaceAll()) {
            return editor.k0(customView.getView(), customView.getLayerZ(), customView.getAlpha(), customView.getIncludeInExport(), depthOverlayExportTrackA);
        }
        editor.I(customView.getView(), customView.getLayerZ(), customView.getAlpha(), customView.getIncludeInExport(), depthOverlayExportTrackA);
        return -1L;
    }

    public final boolean b(@NotNull zgo editor, long overlayId, @NotNull dzd.MaskedSlotVideo spec, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(context, "context");
        return bm5.a.l(editor, overlayId, spec, context);
    }

    @Nullable
    public final Pair<Integer, Integer> c(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return bm5.a.m(context, uri);
    }

    public final void d(@NotNull Context context, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        bm5.a.n(context, spec);
    }
}
