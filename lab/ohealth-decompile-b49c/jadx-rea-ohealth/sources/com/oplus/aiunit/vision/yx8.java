package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.healthbase.util.HealthFrgType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u000e\u001a\u00020\t*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/os/Bundle;", "", "frgPosition", "", "sourceLocationTime", "", "isNatural", "", "wisdomCardType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Bundle;IJZLjava/lang/String;)V", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "b", "(Landroid/os/Bundle;Lcom/heytap/health/healthbase/util/HealthFrgType;JZLjava/lang/String;)V", "health_base_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class yx8 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HealthFrgType.values().length];
            try {
                iArr[HealthFrgType.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HealthFrgType.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HealthFrgType.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HealthFrgType.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a(@NotNull Bundle bundle, int i, long j, boolean z, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        b(bundle, i != 0 ? i != 1 ? i != 2 ? i != 3 ? HealthFrgType.DAY : HealthFrgType.YEAR : HealthFrgType.MONTH : HealthFrgType.WEEK : HealthFrgType.DAY, j, z, str);
    }

    public static final void b(@NotNull Bundle bundle, @NotNull HealthFrgType healthFrgType, long j, boolean z, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        if (j <= 0) {
            return;
        }
        int i = a.$EnumSwitchMapping$0[healthFrgType.ordinal()];
        if (i == 1) {
            bundle.putLong("location_Time", wv8.a.b(j));
            return;
        }
        if (i == 2) {
            if ((str == null || !Intrinsics.areEqual(str, "wisdom_card_week")) && z) {
                bundle.putLong("location_Time", wv8.a.s(j));
                return;
            }
            wv8 wv8Var = wv8.a;
            long jB = wv8Var.b(wv8Var.y(j, 6L));
            f2b.c("HealthJumpBundleExt", "WEEK source=" + j + " shifted=" + jB);
            bundle.putLong("location_Time", jB);
            return;
        }
        if (i == 3) {
            if ((str == null || !Intrinsics.areEqual(str, "wisdom_card_month")) && z) {
                bundle.putLong("location_Time", wv8.a.l(j));
                return;
            } else {
                wv8 wv8Var2 = wv8.a;
                bundle.putLong("location_Time", wv8Var2.b(wv8Var2.y(j, 30L)));
                return;
            }
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if ((str == null || !Intrinsics.areEqual(str, "wisdom_card_year")) && z) {
            bundle.putLong("location_Time", wv8.a.u(j));
        } else {
            wv8 wv8Var3 = wv8.a;
            bundle.putLong("location_Time", wv8Var3.l(wv8Var3.z(j, 11L)));
        }
    }
}
