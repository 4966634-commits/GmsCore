package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.DeferredContoursDocument;
import com.oplus.aiunit.livephotomatting.data.LivephotoMattingRspData;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/pho;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jql;", "artifacts", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", "document", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jql;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;)Ljava/io/File;", "Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;", "response", "", "fallbackFrameRate", "b", "(Lcom/oplus/aiunit/vision/jql;Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;I)Ljava/io/File;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class pho {

    @NotNull
    public static final pho a = new pho();

    @NotNull
    public final File a(@NotNull jql artifacts, @NotNull DeferredContoursDocument document) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
        Intrinsics.checkNotNullParameter(document, "document");
        File fileE = artifacts.e();
        File parentFile = fileE.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText$default(fileE, qho.a.d(document), null, 2, null);
        yr6.a.d("VideoGalleryContourWriter", "write ok path=" + fileE.getAbsolutePath() + " bytes=" + fileE.length());
        return fileE;
    }

    @NotNull
    public final File b(@NotNull jql artifacts, @NotNull LivephotoMattingRspData response, int fallbackFrameRate) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
        Intrinsics.checkNotNullParameter(response, "response");
        return a(artifacts, hi5.a.a(response, fallbackFrameRate));
    }
}
