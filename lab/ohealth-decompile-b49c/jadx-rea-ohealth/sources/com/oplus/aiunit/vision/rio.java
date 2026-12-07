package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.internal.editor.DefaultDepthPreviewEditor;
import com.heytap.health.video.internal.editor.DefaultVideoEditor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/rio;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/ygo;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/xgo;", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/ygo;)Lcom/oplus/aiunit/vision/xgo;", "Lcom/oplus/aiunit/vision/tm5;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/oplus/aiunit/vision/tm5;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class rio {

    @NotNull
    public static final rio a = new rio();

    @NotNull
    public final tm5 a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DefaultDepthPreviewEditor(context);
    }

    @NotNull
    public final xgo b(@NotNull Context context, @NotNull VideoEditorConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new DefaultVideoEditor(context, config);
    }
}
