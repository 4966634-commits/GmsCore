package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.s1n;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010\tJ\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\tJ'\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u0006¢\u0006\u0004\b'\u0010%J-\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\b\b\u0002\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103R\u0017\u00108\u001a\u0002048\u0006¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/b;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "isVideo", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "singleFrameExport", "previewCoverExport", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", TtmlNode.TAG_LAYOUT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$PackLayer;", "packLayer", "Ljava/io/File;", "bgDir", "portraitDir", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$PackLayer;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$PackLayer;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "q", "isLinkage", "n", "dofEnabled", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZ)Z", "isMulti", "o", "hasSticker", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "depth", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;)Z", "depthEffectEnabled", "slotMaskExportEnabled", "sxjkShadeVideoSlot", CmcdData.STREAMING_FORMAT_HLS, "(ZZZ)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "Lcom/heytap/health/video/model/ExportImageFormat;", "Lcom/heytap/health/video/model/ExportImageFormat;", "c", "()Lcom/heytap/health/video/model/ExportImageFormat;", "VIDEO_PACK_BG_IMAGE_FORMAT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ExportImageFormat VIDEO_PACK_BG_IMAGE_FORMAT = ExportImageFormat.JPEG;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PackDepthSplitLayout.values().length];
            try {
                iArr[PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackDepthSplitLayout.DEPTH_ON_SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PackDepthSplitLayout.DEPTH_ON_MASKED_SINGLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TemplateVideoPackExporter.PackLayer.values().length];
            try {
                iArr2[TemplateVideoPackExporter.PackLayer.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TemplateVideoPackExporter.PackLayer.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ PackDepthSplitLayout i(b bVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z3 = false;
        }
        return bVar.h(z, z2, z3);
    }

    public static /* synthetic */ boolean m(b bVar, TemplateImageItem templateImageItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = templateImageItem.getDofEnabled();
        }
        return bVar.l(templateImageItem, z, z2);
    }

    public static /* synthetic */ boolean p(b bVar, TemplateImageItem templateImageItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return bVar.o(templateImageItem, z, z2);
    }

    public static /* synthetic */ boolean r(b bVar, TemplateImageItem templateImageItem, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = templateImageItem.isVideoSlot();
        }
        return bVar.q(templateImageItem, z);
    }

    public static /* synthetic */ boolean t(b bVar, TemplateImageItem templateImageItem, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = templateImageItem.isVideoSlot();
        }
        return bVar.s(templateImageItem, z);
    }

    public final boolean a(@NotNull PackDepthSplitLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        int i = a.$EnumSwitchMapping$0[layout.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String b(@NotNull TemplateVideoPackExporter.PackLayer packLayer, @NotNull PackDepthSplitLayout layout, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(packLayer, "packLayer");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(item, "item");
        return g(packLayer, layout, item, new File("bg"), new File("portrait")) == null ? "tint" : (a(layout) && packLayer == TemplateVideoPackExporter.PackLayer.BACKGROUND) ? "bg" : "portrait";
    }

    @NotNull
    public final ExportImageFormat c() {
        return VIDEO_PACK_BG_IMAGE_FORMAT;
    }

    @NotNull
    public final PackDepthSplitLayout d(@NotNull TemplateImageItem item, boolean isVideo, boolean singleFrameExport, boolean previewCoverExport) {
        Intrinsics.checkNotNullParameter(item, "item");
        return (previewCoverExport && isVideo) ? item.getDofEnabled() ? PackDepthSplitLayout.DEPTH_ON_MASKED_SINGLE : PackDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE : (!singleFrameExport || previewCoverExport || !isVideo || item.getDofEnabled() || s(item, isVideo)) ? (isVideo && item.getDofEnabled()) ? q(item, isVideo) ? PackDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT : (!singleFrameExport || previewCoverExport) ? PackDepthSplitLayout.DEPTH_ON_SPLIT : f(item, isVideo) : isVideo ? f(item, isVideo) : e(item) : PackDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE;
    }

    @NotNull
    public final PackDepthSplitLayout e(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return i(this, item.getDofEnabled(), false, false, 4, null);
    }

    @NotNull
    public final PackDepthSplitLayout f(@NotNull TemplateImageItem item, boolean isVideo) {
        Intrinsics.checkNotNullParameter(item, "item");
        return h(item.getDofEnabled(), s(item, isVideo), stm.a.g(item));
    }

    @Nullable
    public final File g(@NotNull TemplateVideoPackExporter.PackLayer packLayer, @NotNull PackDepthSplitLayout layout, @NotNull TemplateImageItem item, @NotNull File bgDir, @NotNull File portraitDir) {
        Intrinsics.checkNotNullParameter(packLayer, "packLayer");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(bgDir, "bgDir");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        int i = a.$EnumSwitchMapping$1[packLayer.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (a(layout)) {
                return bgDir;
            }
            if (item.getDofEnabled()) {
                return null;
            }
        }
        return portraitDir;
    }

    public final PackDepthSplitLayout h(boolean depthEffectEnabled, boolean slotMaskExportEnabled, boolean sxjkShadeVideoSlot) {
        return (depthEffectEnabled && sxjkShadeVideoSlot && slotMaskExportEnabled) ? PackDepthSplitLayout.DEPTH_ON_SXJK_SHADE_SPLIT : (depthEffectEnabled || slotMaskExportEnabled) ? !depthEffectEnabled ? PackDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE : slotMaskExportEnabled ? PackDepthSplitLayout.DEPTH_ON_MASKED_SINGLE : PackDepthSplitLayout.DEPTH_ON_SPLIT : PackDepthSplitLayout.DEPTH_OFF_OVERLAY_SPLIT;
    }

    public final boolean j(@NotNull TemplateImageItem item, boolean hasSticker, boolean isLinkage, boolean isMulti) {
        Intrinsics.checkNotNullParameter(item, "item");
        return (!hasSticker || isMulti || isLinkage || item.isVideoSlot()) ? false : true;
    }

    public final boolean k(@NotNull TemplateImageItem item, @NotNull TemplateVideoPackExporter.SlotDepthExport depth) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(depth, "depth");
        return item.getFrameSplit() && item.isVideoSlot() && !depth.getDofEnabled() && depth.getIsVideo();
    }

    public final boolean l(@NotNull TemplateImageItem item, boolean isLinkage, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        return n(item, isLinkage);
    }

    public final boolean n(@NotNull TemplateImageItem item, boolean isLinkage) {
        Intrinsics.checkNotNullParameter(item, "item");
        return isLinkage && item.getFrameSplit() && !item.isVideoSlot();
    }

    public final boolean o(@NotNull TemplateImageItem item, boolean isMulti, boolean isLinkage) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isMulti) {
            return true;
        }
        if (n(item, isLinkage)) {
            return false;
        }
        if (!isLinkage && !item.isVideoSlot() && stm.a.i(item) != null) {
            return false;
        }
        stm stmVar = stm.a;
        if (stmVar.e(item)) {
            return true;
        }
        return (item.getDofEnabled() || stmVar.f(item) || s(item, item.isVideoSlot())) ? false : true;
    }

    public final boolean q(@NotNull TemplateImageItem item, boolean isVideo) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!isVideo || !item.getDofEnabled() || !s(item, isVideo)) {
            return false;
        }
        if (stm.a.g(item)) {
            return true;
        }
        String bgShadeMask = item.getBgShadeMask();
        return (bgShadeMask == null || StringsKt.isBlank(bgShadeMask)) ? false : true;
    }

    public final boolean s(@NotNull TemplateImageItem item, boolean isVideo) {
        Intrinsics.checkNotNullParameter(item, "item");
        return isVideo ? g3n.a.j(item) : s1n.a.b(item);
    }
}
