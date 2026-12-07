package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/krg;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class krg {
    public static final krg b = new krg();

    /* renamed from: a, reason: from kotlin metadata */
    public static String TAG = "Track.RegionUtil";

    @NotNull
    public final String a() {
        nim nimVar = nim.b;
        iz3 iz3Var = iz3.p;
        String strC = nimVar.c(iz3Var.i(), "");
        return strC.length() == 0 ? nimVar.c(iz3Var.j(), "") : strC;
    }

    @NotNull
    public final String b() {
        nim nimVar = nim.b;
        iz3 iz3Var = iz3.p;
        String strC = nimVar.c(iz3Var.e(), "");
        if (strC.length() > 0) {
            return strC;
        }
        String strC2 = nimVar.c(iz3Var.g(), "");
        if (strC2.length() > 0) {
            return strC2;
        }
        String strC3 = nimVar.c(iz3Var.f(), "");
        return strC3.length() > 0 ? strC3 : nimVar.c(iz3Var.h(), "");
    }
}
