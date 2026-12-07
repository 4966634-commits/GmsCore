package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.DeferredContoursDocument;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.VideoCoverStrokeMeta;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/qho;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", "document", "", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;)Ljava/lang/String;", "json", "b", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "meta", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "Ljava/io/File;", "file", "e", "(Ljava/io/File;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "", "f", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class qho {

    @NotNull
    public static final qho a = new qho();

    @Nullable
    public final VideoCoverStrokeMeta a(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return (VideoCoverStrokeMeta) GsonUtil.a(json, VideoCoverStrokeMeta.class);
    }

    @Nullable
    public final DeferredContoursDocument b(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return (DeferredContoursDocument) GsonUtil.a(json, DeferredContoursDocument.class);
    }

    @NotNull
    public final String c(@NotNull VideoCoverStrokeMeta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        String strE = GsonUtil.e(meta);
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        return strE;
    }

    @NotNull
    public final String d(@NotNull DeferredContoursDocument document) {
        Intrinsics.checkNotNullParameter(document, "document");
        String strE = GsonUtil.e(document);
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        return strE;
    }

    @Nullable
    public final VideoCoverStrokeMeta e(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            return a(FilesKt.readText$default(file, null, 1, null));
        } catch (Exception e) {
            hnp.b("VideoGalleryJsonCodec", "readCoverStrokeMeta failed(" + e.getMessage() + " path=" + file.getAbsolutePath());
            return null;
        }
    }

    public final void f(@NotNull File file, @NotNull VideoCoverStrokeMeta meta) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(meta, "meta");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText$default(file, c(meta), null, 2, null);
    }
}
