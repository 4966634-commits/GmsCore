package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/a18;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()F", ResourcesUtil.ResourceType.RAW, "b", "(F)F", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a18 {

    @NotNull
    public static final a18 a = new a18();

    public final float a() {
        hnh hnhVarM = hnh.m("sp_float_window");
        if (hnhVarM.e("pref_float_window_content_opacity")) {
            return x08.a.c(hnhVarM.k("pref_float_window_content_opacity", 1.0f));
        }
        return 1.0f;
    }

    public final float b(float raw) {
        float fA = x08.a.a(raw);
        hnh.m("sp_float_window").y("pref_float_window_content_opacity", fA);
        return fA;
    }
}
