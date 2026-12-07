package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/oq8;", "", "<init>", "()V", "Landroid/media/MediaFormat;", "format", "Lcom/oplus/aiunit/vision/nq8;", "c", "(Landroid/media/MediaFormat;)Lcom/oplus/aiunit/vision/nq8;", "info", "b", "(Lcom/oplus/aiunit/vision/nq8;)Lcom/oplus/aiunit/vision/nq8;", "", "colorTransfer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/media/MediaFormat;I)I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class oq8 {

    @NotNull
    public static final oq8 a = new oq8();

    public final int a(MediaFormat format, int colorTransfer) {
        int integer = format.containsKey("profile") ? format.getInteger("profile") : -1;
        return (integer == 2 || integer == 4 || colorTransfer == 6 || colorTransfer == 7) ? 10 : 8;
    }

    @NotNull
    public final HdrSdrPreviewColorInfo b(@NotNull HdrSdrPreviewColorInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (info.getColorStandard() == 6 && (info.getColorTransfer() == 6 || info.getColorTransfer() == 7)) ? info : HdrSdrPreviewColorInfo.b(info, 0, 3, 0, 0, 0.0f, 29, null);
    }

    @NotNull
    public final HdrSdrPreviewColorInfo c(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int integer = format.containsKey("color-standard") ? format.getInteger("color-standard") : 1;
        int integer2 = format.containsKey("color-transfer") ? format.getInteger("color-transfer") : 3;
        return new HdrSdrPreviewColorInfo(integer, integer2, format.containsKey("color-range") ? format.getInteger("color-range") : 2, a(format, integer2), gp8.a.e(format));
    }
}
