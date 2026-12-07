package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.router.UnitSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/r1o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/base/router/UnitSystem;", "c", "(Landroid/content/Context;)Lcom/heytap/health/base/router/UnitSystem;", "Lcom/heytap/health/base/router/TemperatureUnit;", "b", "(Landroid/content/Context;)Lcom/heytap/health/base/router/TemperatureUnit;", "d", "g", "e", "Lcom/heytap/health/base/router/ConsumeUnit;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/router/ConsumeUnit;", "f", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class r1o {

    @NotNull
    public static final r1o a = new r1o();

    @NotNull
    public final ConsumeUnit a() {
        return t1o.c(t1o.a, null, 1, null);
    }

    @NotNull
    public final TemperatureUnit b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nl0.b(context) == RegionUtils.AccountRegion.US ? TemperatureUnit.FAHRENHEIT : TemperatureUnit.CELSIUS;
    }

    @NotNull
    public final UnitSystem c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual("US", nl0.a(context)) ? UnitSystem.BRITISH_SYSTEM : UnitSystem.METRIC_SYSTEM;
    }

    @NotNull
    public final UnitSystem d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return t1o.a.d(c(context));
    }

    @NotNull
    public final UnitSystem e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return t1o.a.e(c(context));
    }

    @NotNull
    public final TemperatureUnit f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return t1o.a.g(b(context));
    }

    @NotNull
    public final UnitSystem g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return t1o.a.h(c(context));
    }
}
