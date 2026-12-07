package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.xpk;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"", "sportType", "Lcom/oplus/aiunit/vision/xpk;", "b", "(I)Lcom/oplus/aiunit/vision/xpk;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ypk {
    @NotNull
    public static final xpk a(int i) {
        return bfk.j(i) ? xpk.g.b : i == 31 ? xpk.c.b : xpk.d.b;
    }

    @NotNull
    public static final xpk b(int i) {
        return i == -2 ? xpk.a.b : bfk.j(i) ? xpk.f.b : i == 31 ? xpk.b.b : SetsKt.setOf((Object[]) new Integer[]{501, 502, 503, 504}).contains(Integer.valueOf(i)) ? xpk.d.b : i == 905 ? xpk.e.b : (bfk.i(i) || bfk.h(i) || bfk.m(i)) ? xpk.e.b : bfk.l(i) ? xpk.h.b : xpk.d.b;
    }
}
