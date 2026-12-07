package com.heytap.health.base.router;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/base/router/IUnitsService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/content/Context;", "context", "Lcom/heytap/health/base/router/UnitSystem;", "r0", "(Landroid/content/Context;)Lcom/heytap/health/base/router/UnitSystem;", "Lcom/heytap/health/base/router/ConsumeUnit;", "c3", "()Lcom/heytap/health/base/router/ConsumeUnit;", "Lcom/heytap/health/base/router/TemperatureUnit;", "X1", "(Landroid/content/Context;)Lcom/heytap/health/base/router/TemperatureUnit;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface IUnitsService extends IProvider {
    @NotNull
    TemperatureUnit X1(@NotNull Context context);

    @NotNull
    ConsumeUnit c3();

    @NotNull
    UnitSystem r0(@NotNull Context context);
}
