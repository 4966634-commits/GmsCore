package com.oplus.aiunit.vision;

import android.location.Location;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.wearable.watch.weather.bean.UltraVioleBean;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import java.util.List;

/* loaded from: classes7.dex */
public interface gcp {
    void a(boolean z, BaseCallBack<List<WatchAttendCity>> baseCallBack);

    void b(String str, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2);

    void c(BaseCallBack<Long> baseCallBack);

    void d(rs9<Location> rs9Var);

    void e(List<WatchAttendCity> list, long j);

    void f(boolean z, BaseCallBack<UltraVioleBean> baseCallBack);

    void g(String str, String str2, String str3, String str4, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2);

    void h(String str, String str2, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2);
}
