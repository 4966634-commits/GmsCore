package com.heytap.health.interconnection.weather;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J2\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/health/interconnection/weather/IWeatherRouterService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Lkotlin/Function1;", "Lcom/heytap/health/interconnection/weather/HealthWeather;", "Lkotlin/ParameterName;", "name", "data", "", "code", "c0", "(Lkotlin/jvm/functions/Function1;)V", "", "forceUpdate", "Lcom/heytap/health/interconnection/weather/UltraVioleBean;", "p0", "(ZLkotlin/jvm/functions/Function1;)V", "device_interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface IWeatherRouterService extends IProvider {
    void c0(@NotNull Function1<? super HealthWeather, Unit> code);

    void p0(boolean forceUpdate, @NotNull Function1<? super UltraVioleBean, Unit> data);
}
