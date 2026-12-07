package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u0003\u001a\u001d\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"", "", CmcdData.STREAMING_FORMAT_HLS, "(I)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)Ljava/lang/String;", "", "g", "(F)Ljava/lang/String;", "append", "d", "(ILjava/lang/String;)Ljava/lang/String;", "f", "min", "max", "c", "(II)Ljava/lang/String;", "b", "(FF)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c3d {
    @NotNull
    public static final String a(int i, int i2) {
        return "\u202a" + h(i) + "%-" + h(i2) + "%\u202c";
    }

    @NotNull
    public static final String b(float f, float f2) {
        return "\u202a" + g(f) + "-" + g(f2) + "\u202c";
    }

    @NotNull
    public static final String c(int i, int i2) {
        return "\u202a" + h(i) + "-" + h(i2) + "\u202c";
    }

    @NotNull
    public static final String d(int i, @NotNull String append) {
        Intrinsics.checkNotNullParameter(append, "append");
        if (i == Integer.MIN_VALUE || i == 0 || i == Integer.MAX_VALUE) {
            return "--";
        }
        return h(i) + append;
    }

    public static /* synthetic */ String e(int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return d(i, str);
    }

    @NotNull
    public static final String f(int i) {
        String strI = d3d.i(i);
        Intrinsics.checkNotNullExpressionValue(strI, "formatPercent(...)");
        return strI;
    }

    @NotNull
    public static final String g(float f) {
        String strG = d3d.g(f);
        Intrinsics.checkNotNullExpressionValue(strG, "formatNumber(...)");
        return strG;
    }

    @NotNull
    public static final String h(int i) {
        String strE = d3d.e(i);
        Intrinsics.checkNotNullExpressionValue(strE, "formatInteger(...)");
        return strE;
    }

    @NotNull
    public static final String i(long j) {
        String strF = d3d.f(j);
        Intrinsics.checkNotNullExpressionValue(strF, "formatInteger(...)");
        return strF;
    }
}
