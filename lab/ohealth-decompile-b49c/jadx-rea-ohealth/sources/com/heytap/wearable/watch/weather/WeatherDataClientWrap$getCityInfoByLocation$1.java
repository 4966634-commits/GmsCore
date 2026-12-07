package com.heytap.wearable.watch.weather;

import com.google.gson.reflect.TypeToken;
import com.heytap.wearable.watch.weather.bean.CityInfoJson;
import com.heytap.weather.constant.BusinessConstants$RequestMethodEnum;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nk8;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.weather.WeatherDataClientWrap$getCityInfoByLocation$1", f = "WeatherDataClientWrap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WeatherDataClientWrap$getCityInfoByLocation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CityInfoJson, Unit> $code;
    final /* synthetic */ double $lat;
    final /* synthetic */ double $lng;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WeatherDataClientWrap$getCityInfoByLocation$1(Function1<? super CityInfoJson, Unit> function1, double d, double d2, Continuation<? super WeatherDataClientWrap$getCityInfoByLocation$1> continuation) {
        super(2, continuation);
        this.$code = function1;
        this.$lat = d;
        this.$lng = d2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WeatherDataClientWrap$getCityInfoByLocation$1(this.$code, this.$lat, this.$lng, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HashMap map = new HashMap();
        double d = this.$lat;
        double d2 = this.$lng;
        map.put("latitude", String.valueOf(d));
        map.put("longitude", String.valueOf(d2));
        map.put("language", afp.i());
        WeatherDataClientWrap weatherDataClientWrap = WeatherDataClientWrap.a;
        CityInfoJson cityInfoJson = (CityInfoJson) nk8.b(weatherDataClientWrap.g(weatherDataClientWrap.f()).q(BusinessConstants$RequestMethodEnum.LOCATION.getValue(), map).getObject().toString(), new TypeToken<CityInfoJson>() { // from class: com.heytap.wearable.watch.weather.WeatherDataClientWrap$getCityInfoByLocation$1$typeToken$1
        }.getType());
        f2b.c("HtWeather_WeatherDataClientWrap", "getCityInfoByLocation: " + cityInfoJson);
        Function1<CityInfoJson, Unit> function1 = this.$code;
        Intrinsics.checkNotNull(cityInfoJson);
        function1.invoke(cityInfoJson);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WeatherDataClientWrap$getCityInfoByLocation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
