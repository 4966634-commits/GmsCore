package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportImageFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/video/model/ExportImageFormat;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/model/ExportImageFormat;)Ljava/lang/String;", "fileExtension", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ta7 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportImageFormat.values().length];
            try {
                iArr[ExportImageFormat.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportImageFormat.WEBP_LOSSY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportImageFormat.JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String a(@NotNull ExportImageFormat exportImageFormat) {
        Intrinsics.checkNotNullParameter(exportImageFormat, "<this>");
        int i = a.$EnumSwitchMapping$0[exportImageFormat.ordinal()];
        if (i == 1) {
            return "png";
        }
        if (i == 2) {
            return "webp";
        }
        if (i == 3) {
            return "jpg";
        }
        throw new NoWhenBranchMatchedException();
    }
}
