package com.heytap.wearable.watch.weather;

import android.location.Location;
import androidx.camera.video.AudioStats;
import com.heytap.health.interconnection.weather.HealthWeather;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.rs9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.weather.WeatherRouterService$getLocationWeather$2", f = "WeatherRouterService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WeatherRouterService$getLocationWeather$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<HealthWeather, Unit> $code;
    int label;
    final /* synthetic */ WeatherRouterService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WeatherRouterService$getLocationWeather$2(Function1<? super HealthWeather, Unit> function1, WeatherRouterService weatherRouterService, Continuation<? super WeatherRouterService$getLocationWeather$2> continuation) {
        super(2, continuation);
        this.$code = function1;
        this.this$0 = weatherRouterService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(final Function1 function1, WeatherApiImpl weatherApiImpl, final WeatherRouterService weatherRouterService, Location location) {
        if (location == null) {
            function1.invoke(new HealthWeather(-4, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null));
        } else {
            weatherApiImpl.g(afp.i(), String.valueOf(location.getLongitude()), String.valueOf(location.getLatitude()), "c", new a04() { // from class: com.heytap.wearable.watch.weather.a
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    WeatherRouterService$getLocationWeather$2.invokeSuspend$lambda$2$lambda$0(function1, weatherRouterService, (WeatherBaseResponse) obj);
                }
            }, new a04() { // from class: com.heytap.wearable.watch.weather.b
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    WeatherRouterService$getLocationWeather$2.invokeSuspend$lambda$2$lambda$1(function1, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$0(Function1 function1, WeatherRouterService weatherRouterService, WeatherBaseResponse weatherBaseResponse) {
        function1.invoke(weatherRouterService.J2(weatherBaseResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$1(Function1 function1, Throwable th) {
        function1.invoke(new HealthWeather(-3, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WeatherRouterService$getLocationWeather$2(this.$code, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!afp.a()) {
            this.$code.invoke(new HealthWeather(-2, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 62, null));
            return Unit.INSTANCE;
        }
        final WeatherApiImpl weatherApiImpl = new WeatherApiImpl();
        final Function1<HealthWeather, Unit> function1 = this.$code;
        final WeatherRouterService weatherRouterService = this.this$0;
        weatherApiImpl.d(new rs9() { // from class: com.heytap.wearable.watch.weather.c
            @Override // com.oplus.aiunit.vision.rs9
            public final void a(Object obj2) {
                WeatherRouterService$getLocationWeather$2.invokeSuspend$lambda$2(function1, weatherApiImpl, weatherRouterService, (Location) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WeatherRouterService$getLocationWeather$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
