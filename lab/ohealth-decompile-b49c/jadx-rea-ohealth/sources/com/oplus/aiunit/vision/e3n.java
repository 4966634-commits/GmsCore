package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\f\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\t\u001a\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\t\u001a\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\t\u001a\u0011\u0010\u001d\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u0006\u001a!\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0001¢\u0006\u0004\b \u0010!\u001a\u0019\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$\u001a1\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/s98;", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/oplus/aiunit/vision/s98;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "dofEnabled", "strokeEnabled", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZ)Ljava/lang/String;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZ)Lcom/oplus/aiunit/vision/s98;", "uri", "f", "(Ljava/lang/String;)Ljava/lang/String;", "path", "d", "(Ljava/lang/String;)Z", "c", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "fusedPath", "mode", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "maskPath", TtmlNode.TAG_P, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "strokeMaskPath", "coverPath", "blackSourcePath", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoArtifactResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoArtifactResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoArtifactResolverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
/* loaded from: classes2.dex */
public final class e3n {
    @NotNull
    public static final TemplateImageItem a(@NotNull TemplateImageItem templateImageItem) {
        s98 s98VarD;
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        String strB = null;
        String videoStrokeMaskUri = k(templateImageItem) != null ? templateImageItem.getVideoStrokeMaskUri() : null;
        String videoFusedUri = h(templateImageItem) != null ? templateImageItem.getVideoFusedUri() : null;
        if (videoFusedUri != null && (s98VarD = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.d(templateImageItem.getDofEnabled(), false, templateImageItem.getCutoutEnabled())) != null) {
            strB = j3n.a.b(s98VarD);
        }
        return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, videoStrokeMaskUri, videoFusedUri, strB, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(templateImageItem.getStrokeParams(), false, 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -1, 266600447, 2, null);
    }

    public static final boolean b(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return i(templateImageItem) != null;
    }

    public static final boolean c(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        s98 s98VarL = l(templateImageItem);
        if (Intrinsics.areEqual(s98VarL, s98.c.c) || Intrinsics.areEqual(s98VarL, s98.b.c) || Intrinsics.areEqual(s98VarL, s98.e.c)) {
            return h(templateImageItem) != null;
        }
        if (Intrinsics.areEqual(s98VarL, s98.d.c) || s98VarL == null) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean d(String str) {
        File file = new File(str);
        return file.isFile() && file.length() >= 512;
    }

    @Nullable
    public static final s98 e(@NotNull TemplateImageItem templateImageItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        if (h(templateImageItem) == null || n(templateImageItem) == null) {
            return null;
        }
        return com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.d(z, z2, templateImageItem.getCutoutEnabled());
    }

    public static final String f(String str) {
        if (str == null || StringsKt.isBlank(str) || !d(str)) {
            return null;
        }
        return str;
    }

    @Nullable
    public static final String g(@NotNull TemplateImageItem templateImageItem, boolean z, boolean z2) {
        s98 s98VarN;
        s98 s98VarD;
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        String strH = h(templateImageItem);
        if (strH == null || (s98VarN = n(templateImageItem)) == null || (s98VarD = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.d(z, z2, templateImageItem.getCutoutEnabled())) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(s98VarN, s98VarD)) {
            if (!Intrinsics.areEqual(s98VarD, s98.c.c) && !Intrinsics.areEqual(s98VarD, s98.d.c)) {
                Intrinsics.areEqual(s98VarD, s98.b.c);
                return null;
            }
            if (!Intrinsics.areEqual(s98VarN, s98.b.c)) {
                return null;
            }
        }
        return strH;
    }

    @Nullable
    public static final String h(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        String videoFusedUri = templateImageItem.getVideoFusedUri();
        if (videoFusedUri == null || !k3n.a.a(videoFusedUri)) {
            return null;
        }
        return videoFusedUri;
    }

    @Nullable
    public static final String i(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return f(templateImageItem.getVideoMaskUri());
    }

    @Nullable
    public static final String j(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        String strH = h(templateImageItem);
        if (strH == null || !c(templateImageItem)) {
            return null;
        }
        return strH;
    }

    @Nullable
    public static final String k(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return f(templateImageItem.getVideoStrokeMaskUri());
    }

    @Nullable
    public static final s98 l(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return n(templateImageItem);
    }

    @NotNull
    public static final TemplateImageItem m(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        String videoFusedUri = templateImageItem.getVideoFusedUri();
        return (videoFusedUri == null || StringsKt.isBlank(videoFusedUri) || n(templateImageItem) != null) ? templateImageItem : TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(templateImageItem.getStrokeParams(), false, 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -268435457, -270401537, 3, null);
    }

    @Nullable
    public static final s98 n(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return j3n.a.a(templateImageItem.getVideoFusionModeName());
    }

    @NotNull
    public static final TemplateImageItem o(@NotNull TemplateImageItem templateImageItem, @NotNull String fusedPath, @NotNull s98 mode) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        Intrinsics.checkNotNullParameter(fusedPath, "fusedPath");
        Intrinsics.checkNotNullParameter(mode, "mode");
        String strB = j3n.a.b(mode);
        if (strB != null) {
            if (StringsKt.isBlank(fusedPath)) {
                throw new IllegalArgumentException("withVideoFusion: fusedPath is blank");
            }
            return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, fusedPath, strB, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1572865, 3, null);
        }
        throw new IllegalStateException("withVideoFusion: FusionMode.encode returned null for " + mode);
    }

    @NotNull
    public static final TemplateImageItem p(@NotNull TemplateImageItem templateImageItem, @NotNull String maskPath) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, maskPath, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -131073, 3, null);
    }

    @NotNull
    public static final TemplateImageItem q(@NotNull TemplateImageItem templateImageItem, @NotNull String strokeMaskPath, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        Intrinsics.checkNotNullParameter(strokeMaskPath, "strokeMaskPath");
        return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, strokeMaskPath, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, str, str2, null, null, -1, 1073479679, 3, null);
    }
}
