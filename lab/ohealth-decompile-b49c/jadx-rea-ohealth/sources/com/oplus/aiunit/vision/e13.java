package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/e13;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "", "value", "c", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e13 {

    @NotNull
    public static final e13 a = new e13();

    @NotNull
    public final String a(int value) throws Resources.NotFoundException {
        if (fwk.K()) {
            String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.sportcast.R$plurals.sport_cast_stat_kj_unit, value);
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        String string = jf8.a().getString(com.heytap.sports.sportcast.R$string.sport_cast_stat_cal_unit);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @NotNull
    public final String b() {
        if (fwk.L()) {
            String string = jf8.a().getString(com.heytap.sports.sportcast.R$string.sport_cast_distance_unit_mile);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = jf8.a().getString(com.heytap.sports.sportcast.R$string.sport_cast_distance_unit);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @NotNull
    public final String c(int value) {
        if (fwk.L()) {
            String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.sportcast.R$plurals.sport_cast_distance_unit_yard, value);
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        String string = jf8.a().getString(com.heytap.sports.sportcast.R$string.sport_cast_elevation_unit_meter);
        Intrinsics.checkNotNull(string);
        return string;
    }
}
