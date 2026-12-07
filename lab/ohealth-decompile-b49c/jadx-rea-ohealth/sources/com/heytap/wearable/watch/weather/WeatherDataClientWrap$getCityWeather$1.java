package com.heytap.wearable.watch.weather;

import com.allawn.weather.common.vo.CityVO;
import com.allawn.weather.common.vo.ObserveVO;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.weather.constant.BusinessConstants$RequestMethodEnum;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nk8;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.weather.WeatherDataClientWrap$getCityWeather$1", f = "WeatherDataClientWrap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWeatherDataClientWrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap$getCityWeather$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1878#2,3:187\n*S KotlinDebug\n*F\n+ 1 WeatherDataClientWrap.kt\ncom/heytap/wearable/watch/weather/WeatherDataClientWrap$getCityWeather$1\n*L\n75#1:187,3\n*E\n"})
/* loaded from: classes7.dex */
public final class WeatherDataClientWrap$getCityWeather$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseCallBack<List<WatchAttendCity>> $callBack;
    final /* synthetic */ List<WatchAttendCity> $cities;
    final /* synthetic */ HashMap<String, Object> $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WeatherDataClientWrap$getCityWeather$1(HashMap<String, Object> map, BaseCallBack<List<WatchAttendCity>> baseCallBack, List<? extends WatchAttendCity> list, Continuation<? super WeatherDataClientWrap$getCityWeather$1> continuation) {
        super(2, continuation);
        this.$params = map;
        this.$callBack = baseCallBack;
        this.$cities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WeatherDataClientWrap$getCityWeather$1(this.$params, this.$callBack, this.$cities, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WeatherDataClientWrap weatherDataClientWrap = WeatherDataClientWrap.a;
        List list = (List) nk8.b(weatherDataClientWrap.g(weatherDataClientWrap.f()).q(BusinessConstants$RequestMethodEnum.WEATHERDATA.getValue(), this.$params).getObject().toString(), new TypeToken<List<? extends WeatherBaseResponse>>() { // from class: com.heytap.wearable.watch.weather.WeatherDataClientWrap$getCityWeather$1$detailsTypeToken$1
        }.getType());
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        List<WatchAttendCity> list2 = this.$cities;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WeatherBaseResponse weatherBaseResponse = (WeatherBaseResponse) obj2;
            WatchAttendCity watchAttendCity = new WatchAttendCity();
            WatchAttendCity watchAttendCity2 = list2.get(i);
            watchAttendCity.isLocalCity = watchAttendCity2.isLocalCity;
            watchAttendCity.local = watchAttendCity2.local;
            watchAttendCity.cityCode = watchAttendCity2.cityCode;
            watchAttendCity.unit = watchAttendCity2.unit;
            watchAttendCity.aqiLevelStr = watchAttendCity2.aqiLevelStr;
            watchAttendCity.currentWeather = watchAttendCity2.currentWeather;
            watchAttendCity.timeZone = watchAttendCity2.timeZone;
            CityVO cityVO = weatherBaseResponse.getCityVO();
            watchAttendCity.cityName = cityVO.getCityName();
            watchAttendCity.cityNameEn = cityVO.getEnName();
            watchAttendCity.countryEn = cityVO.getCountryEnName();
            ObserveVO obw = weatherBaseResponse.getWeatherSummaryVO().getObw();
            watchAttendCity.weatherId = String.valueOf(obw.getWeatherCode());
            String string = new BigDecimal(obw.getTemp()).setScale(0, RoundingMode.HALF_UP).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            watchAttendCity.currentTemp = StringsKt.replace$default(string, ".0", "", false, 4, (Object) null);
            arrayList.add(watchAttendCity);
            i = i2;
        }
        this.$callBack.onSuccess(arrayList);
        f2b.c("HtWeather_WeatherDataClientWrap", "getCityWeather: " + list);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WeatherDataClientWrap$getCityWeather$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
