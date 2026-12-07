package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.b;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.ryd;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/video/internal/export/f;", "", "<init>", "()V", "Lcom/heytap/health/video/depth/h;", "renderer", "", "outWidth", "outHeight", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/rre;", "overlays", "", "staticMainWithGlVideoOverlays", "compositeMaskedThumbnail", "flatCompositeExport", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "Lcom/heytap/health/video/internal/export/b$a;", "d", "(Lcom/heytap/health/video/depth/h;IILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLcom/heytap/health/video/api/MainContentExportTrack;)Lcom/heytap/health/video/internal/export/b$a;", "c", "(Lcom/heytap/health/video/depth/h;II)Lcom/heytap/health/video/internal/export/b$a;", "f", "(Lcom/heytap/health/video/depth/h;IILcom/oplus/aiunit/vision/rre;)Lcom/heytap/health/video/internal/export/b$a;", "Landroid/graphics/Bitmap;", TtmlNode.RUBY_BASE, "overlay", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "b", "(IILcom/oplus/aiunit/vision/rre;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class f {

    @NotNull
    public static final f a = new f();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportDepthSplitLayout.values().length];
            try {
                iArr[ExportDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_MASKED_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_SPLIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ b.FrameBitmaps e(f fVar, com.heytap.health.video.depth.h hVar, int i, int i2, ExportDepthSplitLayout exportDepthSplitLayout, PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2, boolean z3, MainContentExportTrack mainContentExportTrack, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        if ((i3 & 64) != 0) {
            z2 = false;
        }
        if ((i3 & 128) != 0) {
            z3 = false;
        }
        if ((i3 & 256) != 0) {
            mainContentExportTrack = null;
        }
        return fVar.d(hVar, i, i2, exportDepthSplitLayout, portraitOverlayFrames, z, z2, z3, mainContentExportTrack);
    }

    public final Bitmap a(Bitmap base, Bitmap overlay) {
        if (overlay == null || overlay.isRecycled()) {
            return base;
        }
        Bitmap bitmapA = ryd.a.a(base, overlay);
        if (bitmapA != base) {
            base.recycle();
        }
        return bitmapA;
    }

    public final Bitmap b(int outWidth, int outHeight, PortraitOverlayFrames overlays) {
        return b.a.g(outWidth, outHeight, overlays);
    }

    public final b.FrameBitmaps c(com.heytap.health.video.depth.h renderer, int outWidth, int outHeight) {
        Bitmap bitmapQ = renderer.Q(outWidth, outHeight);
        if (bitmapQ == null) {
            return null;
        }
        return new b.FrameBitmaps(null, bitmapQ);
    }

    @Nullable
    public final b.FrameBitmaps d(@NotNull com.heytap.health.video.depth.h renderer, int outWidth, int outHeight, @NotNull ExportDepthSplitLayout layout, @Nullable PortraitOverlayFrames overlays, boolean staticMainWithGlVideoOverlays, boolean compositeMaskedThumbnail, boolean flatCompositeExport, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (flatCompositeExport) {
            return c(renderer, outWidth, outHeight);
        }
        if (staticMainWithGlVideoOverlays) {
            return f(renderer, outWidth, outHeight, overlays);
        }
        Bitmap backgroundTrack = overlays != null ? overlays.getBackgroundTrack() : null;
        Bitmap belowPortrait = overlays != null ? overlays.getBelowPortrait() : null;
        Bitmap abovePortrait = overlays != null ? overlays.getAbovePortrait() : null;
        int i = a.$EnumSwitchMapping$0[layout.ordinal()];
        if (i == 1) {
            Bitmap bitmapP = renderer.P(outWidth, outHeight);
            if (bitmapP == null) {
                return null;
            }
            return new b.FrameBitmaps(a(bitmapP, backgroundTrack), b(outWidth, outHeight, overlays));
        }
        if (i == 2) {
            Bitmap bitmapP2 = renderer.P(outWidth, outHeight);
            if (bitmapP2 == null) {
                return null;
            }
            if (p97.d(layout, mainContentExportTrack)) {
                b bVar = b.a;
                return new b.FrameBitmaps(bVar.b(bitmapP2, overlays), bVar.g(outWidth, outHeight, overlays));
            }
            Bitmap bitmapA = b.a.a(bitmapP2, overlays);
            if (bitmapP2 != bitmapA) {
                bitmapP2.recycle();
            }
            return new b.FrameBitmaps(null, bitmapA);
        }
        if (i == 3) {
            Bitmap bitmapT = compositeMaskedThumbnail ? renderer.T(outWidth, outHeight) : renderer.U(outWidth, outHeight);
            if (bitmapT == null) {
                return null;
            }
            Bitmap bitmapB = ryd.a.b(bitmapT, belowPortrait, abovePortrait);
            if (bitmapT != bitmapB && !bitmapT.isRecycled()) {
                bitmapT.recycle();
            }
            return new b.FrameBitmaps(null, bitmapB);
        }
        if (i == 4) {
            Bitmap bitmapP3 = renderer.P(outWidth, outHeight);
            if (bitmapP3 == null) {
                return null;
            }
            Bitmap bitmapA2 = a(bitmapP3, backgroundTrack);
            Bitmap bitmapU = renderer.U(outWidth, outHeight);
            if (bitmapU == null) {
                return null;
            }
            return new b.FrameBitmaps(bitmapA2, ryd.a.b(bitmapU, belowPortrait, abovePortrait));
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        Bitmap bitmapR = renderer.R(outWidth, outHeight);
        if (bitmapR == null) {
            return null;
        }
        b bVar2 = b.a;
        Bitmap bitmapD = bVar2.d(bitmapR, overlays);
        Bitmap bitmapS = renderer.S(outWidth, outHeight);
        if (bitmapS == null) {
            return null;
        }
        return new b.FrameBitmaps(bitmapD, bVar2.e(bitmapS));
    }

    public final b.FrameBitmaps f(com.heytap.health.video.depth.h renderer, int outWidth, int outHeight, PortraitOverlayFrames overlays) {
        Bitmap bitmapQ = renderer.Q(outWidth, outHeight);
        if (bitmapQ == null) {
            return null;
        }
        return new b.FrameBitmaps(bitmapQ, b(outWidth, outHeight, overlays));
    }
}
