package com.heytap.sporthealth.blib.weiget;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;", "", "", "viewW", "viewH", "", "imageW", "imageH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIFF)V", "c", "()F", "b", "scale", "tx", "ty", "Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "e", "(FFF)Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "proposedScale", "focusX", "focusY", "Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "d", "(FFFFFF)Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface TransformClampStrategy {
    void a(int viewW, int viewH, float imageW, float imageH);

    float b();

    float c();

    @NotNull
    ScaleClampResult d(float scale, float tx, float ty, float proposedScale, float focusX, float focusY);

    @NotNull
    TranslateClampResult e(float scale, float tx, float ty);
}
