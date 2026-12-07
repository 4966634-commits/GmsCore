package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/qm1;", "", "Lcom/oplus/aiunit/vision/tm1;", "context", "Lcom/oplus/aiunit/vision/mlf;", "b", "(Lcom/oplus/aiunit/vision/tm1;)Lcom/oplus/aiunit/vision/mlf;", "Lcom/oplus/aiunit/vision/um1;", "request", "Lcom/oplus/aiunit/vision/nlf;", "c", "(Lcom/oplus/aiunit/vision/um1;)Lcom/oplus/aiunit/vision/nlf;", "Lcom/oplus/aiunit/vision/rm1;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/rm1;)I", "", "d", "()V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface qm1 {
    int a(@NotNull BitmapFontKerningRequest request);

    @NotNull
    RasterizedFontMetrics b(@NotNull BitmapFontRenderContext context);

    @NotNull
    RasterizedGlyph c(@NotNull BitmapGlyphRasterizeRequest request);

    void d();
}
