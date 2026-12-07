package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/r6k;", "", "<init>", "()V", "", "seconds", "", "c", "(J)Ljava/lang/String;", "", "distanceMeters", "", "metricBritish", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(DLjava/lang/Boolean;)Ljava/lang/String;", "", "hundredthsOfGrams", "d", "(I)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class r6k {

    @NotNull
    public static final r6k a = new r6k();

    public static /* synthetic */ String b(r6k r6kVar, double d, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return r6kVar.a(d, bool);
    }

    @NotNull
    public final String a(double distanceMeters, @Nullable Boolean metricBritish) {
        Double dValueOf;
        double d = distanceMeters / 1000.0d;
        if (metricBritish == null) {
            dValueOf = fwk.c(Double.valueOf(d));
        } else if (Intrinsics.areEqual(metricBritish, Boolean.TRUE)) {
            dValueOf = fwk.q(Double.valueOf(d));
        } else {
            if (!Intrinsics.areEqual(metricBritish, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            dValueOf = Double.valueOf(d);
        }
        BigDecimal scale = new BigDecimal(dValueOf.toString()).setScale(2, RoundingMode.DOWN);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(scale.doubleValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String c(long seconds) {
        long j = 3600;
        int i = (int) (seconds / j);
        long j2 = 60;
        int i2 = (int) ((seconds % j) / j2);
        int i3 = (int) (seconds % j2);
        if (i > 0) {
            String strD = d3d.d(i, i2, i3);
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        String strC = d3d.c(i2, i3);
        Intrinsics.checkNotNull(strC);
        return strC;
    }

    @NotNull
    public final String d(int hundredthsOfGrams) {
        String strB = d3d.b(hundredthsOfGrams / 100.0d, 1);
        Intrinsics.checkNotNullExpressionValue(strB, "formatDecimal(...)");
        return strB;
    }
}
