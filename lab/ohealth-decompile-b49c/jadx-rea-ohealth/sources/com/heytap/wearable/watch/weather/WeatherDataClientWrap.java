package com.heytap.wearable.watch.weather;

import android.os.Build;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.international.BuildConfig;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.watch.weather.bean.CityInfoJson;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.bdp;
import com.oplus.aiunit.vision.cdp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ@\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018j\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019`\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001f\u001a\u00020\u001e2&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018j\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019`\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&¨\u0006("}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherDataClientWrap;", "", "<init>", "()V", "", "Lcom/oplus/weatherservicesdk/model/WatchAttendCity;", "cities", "Lcom/oplus/weatherservicesdk/BaseCallBack;", "", "callBack", "", "e", "(Ljava/util/List;Lcom/oplus/weatherservicesdk/BaseCallBack;)V", "", "lat", "lng", "Lkotlin/Function1;", "Lcom/heytap/wearable/watch/weather/bean/CityInfoJson;", "Lkotlin/ParameterName;", "name", "city", "code", "c", "(DDLkotlin/jvm/functions/Function1;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "f", "()Ljava/util/HashMap;", "headers", "Lcom/oplus/aiunit/vision/bdp;", "g", "(Ljava/util/HashMap;)Lcom/oplus/aiunit/vision/bdp;", "d", "(Ljava/util/List;)Ljava/lang/String;", "b", "Lcom/oplus/aiunit/vision/bdp;", "weatherDataClient", "Ljava/lang/String;", "lastRegion", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeatherDataClientWrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,186:1\n46#2,4:187\n46#2,4:191\n*S KotlinDebug\n*F\n+ 1 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap\n*L\n60#1:187,4\n165#1:191,4\n*E\n"})
/* loaded from: classes7.dex */
public final class WeatherDataClientWrap {

    @NotNull
    public static final WeatherDataClientWrap a = new WeatherDataClientWrap();

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static bdp weatherDataClient;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static String lastRegion;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap\n*L\n1#1,48:1\n166#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("HtWeather_WeatherDataClientWrap", "getCityWeather: " + exception.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap\n*L\n1#1,48:1\n61#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("HtWeather_WeatherDataClientWrap", "getCityWeather: " + exception.getMessage());
        }
    }

    public final void c(double lat, double lng, @NotNull Function1<? super CityInfoJson, Unit> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        f2b.c("HtWeather_WeatherDataClientWrap", "getCityInfoByLocation: " + lat + "  " + lng);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(new CoroutineName("HtWeather_WeatherDataClientWrap").plus(Dispatchers.getIO())), new a(CoroutineExceptionHandler.INSTANCE), null, new WeatherDataClientWrap$getCityInfoByLocation$1(code, lat, lng, null), 2, null);
    }

    public final String d(List<? extends WatchAttendCity> cities) {
        StringBuilder sb = new StringBuilder();
        int size = cities.size();
        for (int i = 0; i < size; i++) {
            sb.append(cities.get(i).cityCode);
            sb.append(Consistents.CONTACT_DOS);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void e(@NotNull List<? extends WatchAttendCity> cities, @NotNull BaseCallBack<List<WatchAttendCity>> callBack) {
        Intrinsics.checkNotNullParameter(cities, "cities");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        HashMap map = new HashMap();
        map.put("locationKey", a.d(cities));
        map.put(DBIndicatorStat.UNIT, cdp.x().b());
        map.put("language", afp.i());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(new CoroutineName("HtWeather_WeatherDataClientWrap").plus(Dispatchers.getIO())), new b(CoroutineExceptionHandler.INSTANCE), null, new WeatherDataClientWrap$getCityWeather$1(map, callBack, cities, null), 2, null);
    }

    public final HashMap<String, String> f() {
        HashMap<String, String> map = new HashMap<>();
        map.put("model", Build.MODEL);
        map.put("otaVersion", "1.0");
        map.put("osVersion", "1.0");
        map.put("romVersion", Build.DISPLAY);
        map.put("androidVersion", Build.VERSION.RELEASE);
        map.put("versionName", ml0.h());
        map.put("versionCode", String.valueOf(ml0.g()));
        return map;
    }

    public final bdp g(HashMap<String, String> headers) {
        bdp bdpVar = weatherDataClient;
        if (bdpVar != null) {
            if (Intrinsics.areEqual(lastRegion, nl0.b(jf8.a()).name())) {
                f2b.c("HtWeather_WeatherDataClientWrap", "getWeatherDataClient: same region");
                return bdpVar;
            }
        }
        RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
        bdp bdpVar2 = new bdp("health-app", "61ba4903", "-1", BuildConfig.APPLICATION_ID, accountRegionB.name(), Boolean.FALSE, headers);
        f2b.c("HtWeather_WeatherDataClientWrap", "getWeatherDataClient: new region");
        lastRegion = accountRegionB.name();
        weatherDataClient = bdpVar2;
        return bdpVar2;
    }
}
