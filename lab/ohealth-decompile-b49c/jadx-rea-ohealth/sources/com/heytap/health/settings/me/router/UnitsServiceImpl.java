package com.heytap.health.settings.me.router;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.IUnitsService;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.router.UnitSystem;
import com.oplus.aiunit.vision.r1o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/settings/UnitsServiceImpl")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/me/router/UnitsServiceImpl;", "Lcom/heytap/health/base/router/IUnitsService;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/base/router/UnitSystem;", "r0", "(Landroid/content/Context;)Lcom/heytap/health/base/router/UnitSystem;", "Lcom/heytap/health/base/router/ConsumeUnit;", "c3", "()Lcom/heytap/health/base/router/ConsumeUnit;", "Lcom/heytap/health/base/router/TemperatureUnit;", "X1", "(Landroid/content/Context;)Lcom/heytap/health/base/router/TemperatureUnit;", "", "init", "(Landroid/content/Context;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class UnitsServiceImpl implements IUnitsService {
    @Override // com.heytap.health.base.router.IUnitsService
    @NotNull
    public TemperatureUnit X1(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r1o.a.f(context);
    }

    @Override // com.heytap.health.base.router.IUnitsService
    @NotNull
    public ConsumeUnit c3() {
        return r1o.a.a();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.base.router.IUnitsService
    @NotNull
    public UnitSystem r0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r1o.a.e(context);
    }
}
