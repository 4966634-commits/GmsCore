package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.router.UnitSystem;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR#\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/t1o;", "", "<init>", "()V", "Lcom/heytap/health/base/router/UnitSystem;", "defaultUnit", "d", "(Lcom/heytap/health/base/router/UnitSystem;)Lcom/heytap/health/base/router/UnitSystem;", DBIndicatorStat.UNIT, "", "j", "(Lcom/heytap/health/base/router/UnitSystem;)V", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_MANIFEST, "e", "k", "Lcom/heytap/health/base/router/ConsumeUnit;", "b", "(Lcom/heytap/health/base/router/ConsumeUnit;)Lcom/heytap/health/base/router/ConsumeUnit;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/base/router/ConsumeUnit;)V", "Lcom/heytap/health/base/router/TemperatureUnit;", "g", "(Lcom/heytap/health/base/router/TemperatureUnit;)Lcom/heytap/health/base/router/TemperatureUnit;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/base/router/TemperatureUnit;)V", "", "Ljava/lang/String;", "SP_NAME_UNITS", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", "c", "Lkotlin/Lazy;", "f", "()Lcom/oplus/aiunit/vision/hnh;", "spInstance", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class t1o {

    @NotNull
    public static final t1o a = new t1o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String SP_NAME_UNITS = "unit_sp_" + nei.c(bm.a().getSsoid());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy spInstance = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s1o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return t1o.n();
        }
    });
    public static final int d = 8;

    public static /* synthetic */ ConsumeUnit c(t1o t1oVar, ConsumeUnit consumeUnit, int i, Object obj) {
        if ((i & 1) != 0) {
            consumeUnit = ConsumeUnit.K_CALORIE;
        }
        return t1oVar.b(consumeUnit);
    }

    public static final hnh n() {
        return hnh.m(SP_NAME_UNITS);
    }

    @NotNull
    public final ConsumeUnit b(@NotNull ConsumeUnit defaultUnit) {
        Intrinsics.checkNotNullParameter(defaultUnit, "defaultUnit");
        String strU = f().u("unit_consume", defaultUnit.toString());
        ConsumeUnit consumeUnit = ConsumeUnit.K_CALORIE;
        if (Intrinsics.areEqual(strU, consumeUnit.toString())) {
            return consumeUnit;
        }
        ConsumeUnit consumeUnit2 = ConsumeUnit.K_JOULES;
        return Intrinsics.areEqual(strU, consumeUnit2.toString()) ? consumeUnit2 : defaultUnit;
    }

    @NotNull
    public final UnitSystem d(@NotNull UnitSystem defaultUnit) {
        Intrinsics.checkNotNullParameter(defaultUnit, "defaultUnit");
        String strU = f().u("unit_height", defaultUnit.getKey());
        UnitSystem unitSystem = UnitSystem.METRIC_SYSTEM;
        if (Intrinsics.areEqual(strU, unitSystem.getKey())) {
            return unitSystem;
        }
        UnitSystem unitSystem2 = UnitSystem.BRITISH_SYSTEM;
        return Intrinsics.areEqual(strU, unitSystem2.getKey()) ? unitSystem2 : defaultUnit;
    }

    @NotNull
    public final UnitSystem e(@NotNull UnitSystem defaultUnit) {
        Intrinsics.checkNotNullParameter(defaultUnit, "defaultUnit");
        String strU = f().u("unit_length", defaultUnit.getKey());
        UnitSystem unitSystem = UnitSystem.METRIC_SYSTEM;
        if (Intrinsics.areEqual(strU, unitSystem.getKey())) {
            return unitSystem;
        }
        UnitSystem unitSystem2 = UnitSystem.BRITISH_SYSTEM;
        return Intrinsics.areEqual(strU, unitSystem2.getKey()) ? unitSystem2 : defaultUnit;
    }

    public final hnh f() {
        return (hnh) spInstance.getValue();
    }

    @NotNull
    public final TemperatureUnit g(@NotNull TemperatureUnit defaultUnit) {
        Intrinsics.checkNotNullParameter(defaultUnit, "defaultUnit");
        f2b.o("UnitsSp", "getTemperatureUnit " + f().u("unit_temperature", defaultUnit.toString()));
        String strU = f().u("unit_temperature", defaultUnit.toString());
        TemperatureUnit temperatureUnit = TemperatureUnit.CELSIUS;
        if (Intrinsics.areEqual(strU, temperatureUnit.toString())) {
            return temperatureUnit;
        }
        TemperatureUnit temperatureUnit2 = TemperatureUnit.FAHRENHEIT;
        return Intrinsics.areEqual(strU, temperatureUnit2.toString()) ? temperatureUnit2 : defaultUnit;
    }

    @NotNull
    public final UnitSystem h(@NotNull UnitSystem defaultUnit) {
        Intrinsics.checkNotNullParameter(defaultUnit, "defaultUnit");
        String strU = f().u("unit_weight", defaultUnit.getKey());
        UnitSystem unitSystem = UnitSystem.METRIC_SYSTEM;
        if (Intrinsics.areEqual(strU, unitSystem.getKey())) {
            return unitSystem;
        }
        UnitSystem unitSystem2 = UnitSystem.BRITISH_SYSTEM;
        return Intrinsics.areEqual(strU, unitSystem2.getKey()) ? unitSystem2 : defaultUnit;
    }

    public final void i(@NotNull ConsumeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        f().B("unit_consume", unit.toString());
    }

    public final void j(@NotNull UnitSystem unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        f().B("unit_height", unit.getKey());
    }

    public final void k(@NotNull UnitSystem unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        f().B("unit_length", unit.getKey());
    }

    public final void l(@NotNull TemperatureUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        f().B("unit_temperature", unit.toString());
    }

    public final void m(@NotNull UnitSystem unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        f().B("unit_weight", unit.getKey());
    }
}
