package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.a;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ea7;
import com.oplus.aiunit.vision.ta7;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aS\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/video/internal/export/b$a;", TypedValues.AttributesType.S_FRAME, "Ljava/io/File;", "bgDir", "portraitDir", "", "fileNameStem", "Lcom/heytap/health/video/model/ExportImageFormat;", "bgImageFormat", "portraitImageFormat", "", "maxImageBytes", "Lcom/heytap/health/video/internal/export/a$a;", "pngSizeLock", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/internal/export/b$a;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Lcom/heytap/health/video/model/ExportImageFormat;Lcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/internal/export/a$a;)V", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class g {
    public static final void a(@NotNull b.FrameBitmaps frame, @NotNull File bgDir, @NotNull File portraitDir, @NotNull String fileNameStem, @NotNull ExportImageFormat bgImageFormat, @NotNull ExportImageFormat portraitImageFormat, int i, @Nullable a.C0408a c0408a) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(bgDir, "bgDir");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        Intrinsics.checkNotNullParameter(fileNameStem, "fileNameStem");
        Intrinsics.checkNotNullParameter(bgImageFormat, "bgImageFormat");
        Intrinsics.checkNotNullParameter(portraitImageFormat, "portraitImageFormat");
        String strA = ta7.a(bgImageFormat);
        String strA2 = ta7.a(portraitImageFormat);
        Bitmap bg = frame.getBg();
        if (bg != null) {
            if (ea7.a.a(bg)) {
                bg.recycle();
            } else if (bgImageFormat != ExportImageFormat.PNG || c0408a == null) {
                a.a.e(bg, new File(bgDir, fileNameStem + "." + strA), bgImageFormat, i);
                bg.recycle();
            } else {
                c0408a.b(bg, new File(bgDir, fileNameStem + "." + strA));
                bg.recycle();
            }
        }
        Bitmap portrait = frame.getPortrait();
        if (portrait == null || portrait.isRecycled()) {
            return;
        }
        if (ea7.a.a(portrait)) {
            portrait.recycle();
            return;
        }
        if (portraitImageFormat != ExportImageFormat.PNG || c0408a == null) {
            a.a.e(portrait, new File(portraitDir, fileNameStem + "." + strA2), portraitImageFormat, i);
        } else {
            c0408a.b(portrait, new File(portraitDir, fileNameStem + "." + strA2));
        }
        portrait.recycle();
    }
}
