package com.heytap.wearable.watch.weather;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.allawn.weather.common.vo.DailyForecastVO;
import com.allawn.weather.common.vo.ObserveVO;
import com.allawn.weather.common.vo.WeatherSummaryVO;
import com.heytap.health.interconnection.weather.HealthWeather;
import com.heytap.health.interconnection.weather.IWeatherRouterService;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/interconnection/syncAfterPermissionGrant")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u0005\u0010\u000eJ2\u0010\u0013\u001a\u00020\u00062!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherRouterService;", "Lcom/heytap/health/interconnection/weather/IWeatherRouterService;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "init", "(Landroid/content/Context;)V", "", "forceUpdate", "Lkotlin/Function1;", "Lcom/heytap/health/interconnection/weather/UltraVioleBean;", "data", "(ZLkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/interconnection/weather/HealthWeather;", "Lkotlin/ParameterName;", "name", "code", "c0", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/network/core/WeatherBaseResponse;", "response", "J2", "(Lcom/heytap/health/network/core/WeatherBaseResponse;)Lcom/heytap/health/interconnection/weather/HealthWeather;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeatherRouterService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherRouterService.kt\ncom/heytap/wearable/watch/weather/WeatherRouterService\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,89:1\n46#2,4:90\n*S KotlinDebug\n*F\n+ 1 WeatherRouterService.kt\ncom/heytap/wearable/watch/weather/WeatherRouterService\n*L\n37#1:90,4\n*E\n"})
/* loaded from: classes7.dex */
public final class WeatherRouterService implements IWeatherRouterService {

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 WeatherRouterService.kt\ncom/heytap/wearable/watch/weather/WeatherRouterService\n*L\n1#1,48:1\n38#2,3:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ Function1 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineExceptionHandler.Companion companion, Function1 function1) {
            super(companion);
            this.i = function1;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("WeatherRS", "getLocationWeather error: " + exception.getMessage());
            this.i.invoke(new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null));
        }
    }

    public final HealthWeather J2(WeatherBaseResponse response) {
        ObserveVO obw;
        DailyForecastVO dfw;
        List<DailyForecastVO.ForecastData> data;
        if (response == null) {
            return new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null);
        }
        WeatherSummaryVO weatherSummaryVO = response.getWeatherSummaryVO();
        if (weatherSummaryVO == null || (obw = weatherSummaryVO.getObw()) == null) {
            return new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null);
        }
        WeatherSummaryVO weatherSummaryVO2 = response.getWeatherSummaryVO();
        if (weatherSummaryVO2 == null || (dfw = weatherSummaryVO2.getDfw()) == null || (data = dfw.getData()) == null) {
            return new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null);
        }
        DailyForecastVO.ForecastData forecastData = (DailyForecastVO.ForecastData) CollectionsKt.firstOrNull((List) data);
        return forecastData == null ? new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null) : new HealthWeather(0, obw.getWeatherCode(), obw.getUvIndex(), forecastData.getTempMin(), forecastData.getTempMax(), obw.getHumidity());
    }

    @Override // com.heytap.health.interconnection.weather.IWeatherRouterService
    public void c0(@NotNull Function1<? super HealthWeather, Unit> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("WeatherRS")), new b(CoroutineExceptionHandler.INSTANCE, code), null, new WeatherRouterService$getLocationWeather$2(code, this, null), 2, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context p0) {
    }

    @Override // com.heytap.health.interconnection.weather.IWeatherRouterService
    public void p0(boolean forceUpdate, @NotNull Function1<? super UltraVioleBean, Unit> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WeatherTransportApi.INSTANCE.f(forceUpdate, data);
    }
}
