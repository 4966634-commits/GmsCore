package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0000*\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0011\u001a\u00020\u0000*\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u00020\u0000*\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"", "depthEffectEnabled", "slotMaskExportEnabled", "staticBgPortraitVideoHybrid", "forceSplitForVideoSequence", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", "e", "(ZZZZ)Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;)Z", "Landroid/graphics/Bitmap;", "bg", "portrait", "c", "(Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContent", "b", "(Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/heytap/health/video/api/MainContentExportTrack;)Z", "d", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class p97 {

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
                iArr[ExportDepthSplitLayout.DEPTH_ON_SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExportDepthSplitLayout.DEPTH_ON_MASKED_SINGLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean a(@NotNull ExportDepthSplitLayout exportDepthSplitLayout) {
        Intrinsics.checkNotNullParameter(exportDepthSplitLayout, "<this>");
        int i = a.$EnumSwitchMapping$0[exportDepthSplitLayout.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean b(@NotNull ExportDepthSplitLayout exportDepthSplitLayout, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(exportDepthSplitLayout, "<this>");
        if (exportDepthSplitLayout == ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE && mainContentExportTrack == MainContentExportTrack.BACKGROUND) {
            return true;
        }
        return a(exportDepthSplitLayout);
    }

    @Nullable
    public static final Bitmap c(@NotNull ExportDepthSplitLayout exportDepthSplitLayout, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(exportDepthSplitLayout, "<this>");
        int i = a.$EnumSwitchMapping$0[exportDepthSplitLayout.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return bitmap == null ? bitmap2 : bitmap;
        }
        if (i == 4 || i == 5) {
            return bitmap2 == null ? bitmap : bitmap2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean d(@NotNull ExportDepthSplitLayout exportDepthSplitLayout, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(exportDepthSplitLayout, "<this>");
        return exportDepthSplitLayout == ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE && mainContentExportTrack == MainContentExportTrack.BACKGROUND;
    }

    @NotNull
    public static final ExportDepthSplitLayout e(boolean z, boolean z2, boolean z3, boolean z4) {
        return (z && z2 && z3) ? ExportDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT : (z4 && z) ? (z2 && z3) ? ExportDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT : ExportDepthSplitLayout.DEPTH_ON_SPLIT : (z || z2) ? !z ? ExportDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE : z2 ? ExportDepthSplitLayout.DEPTH_ON_MASKED_SINGLE : (z && z3) ? ExportDepthSplitLayout.DEPTH_ON_SPLIT : ExportDepthSplitLayout.DEPTH_ON_SPLIT : ExportDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
    }

    public static /* synthetic */ ExportDepthSplitLayout f(boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        return e(z, z2, z3, z4);
    }
}
