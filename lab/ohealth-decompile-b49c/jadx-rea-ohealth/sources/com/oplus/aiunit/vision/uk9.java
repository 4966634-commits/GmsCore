package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "value", "b", "(Ljava/lang/Integer;)I", DBPhysicalMentalAchievement.LEVEL, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class uk9 {
    @NotNull
    public static final String a(int i) {
        Context contextA = jf8.a();
        if (i == 1) {
            String string = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_stress_over_v1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_normal_v1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 3) {
            String string3 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_good);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i != 4) {
            String string4 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_no_data);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String string5 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_excellent);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public static final int b(@Nullable Integer num) {
        if (num == null) {
            return 0;
        }
        if (new IntRange(1, 25).contains(num.intValue())) {
            return 1;
        }
        if (new IntRange(26, 50).contains(num.intValue())) {
            return 2;
        }
        if (new IntRange(51, 75).contains(num.intValue())) {
            return 3;
        }
        return new IntRange(76, 100).contains(num.intValue()) ? 4 : 0;
    }
}
