package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.router.IUnitsService;
import com.heytap.health.base.router.TemperatureUnit;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/a1o;", "", "<init>", "()V", "", "originalData", "c", "(F)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "()Z", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a1o {

    @NotNull
    public static final a1o a = new a1o();

    public final float a(float originalData) {
        return new BigDecimal(String.valueOf(originalData)).setScale(1, RoundingMode.HALF_UP).floatValue();
    }

    public final boolean b() {
        Object objNavigation = u1.c().a("/settings/UnitsServiceImpl").navigation();
        TemperatureUnit temperatureUnitX1 = null;
        IUnitsService iUnitsService = objNavigation instanceof IUnitsService ? (IUnitsService) objNavigation : null;
        if (iUnitsService != null) {
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            temperatureUnitX1 = iUnitsService.X1(contextA);
        }
        return temperatureUnitX1 == TemperatureUnit.FAHRENHEIT;
    }

    public final float c(float originalData) {
        float f;
        float f2;
        if (b()) {
            originalData *= 1.8f;
            f = 14.4f;
            f2 = -14.4f;
        } else {
            f = 8.0f;
            f2 = -8.0f;
        }
        if (originalData <= f) {
            f = originalData;
        }
        if (f >= f2) {
            f2 = f;
        }
        return new BigDecimal(String.valueOf(f2)).setScale(1, RoundingMode.HALF_UP).floatValue();
    }
}
