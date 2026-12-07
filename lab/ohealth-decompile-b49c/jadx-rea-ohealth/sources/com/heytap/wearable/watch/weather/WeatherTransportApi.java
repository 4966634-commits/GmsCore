package com.heytap.wearable.watch.weather;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.heytap.wearable.watch.weather.IWeatherTransportApi;
import com.heytap.wearable.watch.weather.WeatherTransportApi;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.vo9;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherTransportApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/wearable/watch/weather/IWeatherTransportApi;", "<init>", "()V", "j", "()Lcom/heytap/wearable/watch/weather/IWeatherTransportApi;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/os/Handler;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/os/Handler;", "mainHandler", "Lcom/heytap/wearable/watch/weather/IWeatherTransportApi$Stub;", "Lkotlin/Lazy;", "()Lcom/heytap/wearable/watch/weather/IWeatherTransportApi$Stub;", "binder", "k", "Companion", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WeatherTransportApi implements vo9<IWeatherTransportApi> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<WeatherApiImpl> l = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vep
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherTransportApi.l();
        }
    });

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy binder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wep
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherTransportApi.h(this.i);
        }
    });

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherTransportApi$Companion;", "", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "", "forceUpdate", "Lkotlin/Function1;", "Lcom/heytap/health/interconnection/weather/UltraVioleBean;", "callback", "f", "(ZLkotlin/jvm/functions/Function1;)V", "Lcom/heytap/wearable/watch/weather/IWeatherTransportApi;", "d", "()Lcom/heytap/wearable/watch/weather/IWeatherTransportApi;", "Lcom/heytap/wearable/watch/weather/api/WeatherApiImpl;", "weatherApi$delegate", "Lkotlin/Lazy;", "g", "()Lcom/heytap/wearable/watch/weather/api/WeatherApiImpl;", "weatherApi", "", "TAG", "Ljava/lang/String;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final IWeatherTransportApi e(IBinder iBinder) {
            return IWeatherTransportApi.Stub.asInterface(iBinder);
        }

        public final IWeatherTransportApi d() {
            return (IWeatherTransportApi) ClientManager.getInstance().getBuildService("api_provider_weather_transport", new ClientManager.a() { // from class: com.oplus.aiunit.vision.xep
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return WeatherTransportApi.Companion.e(iBinder);
                }
            });
        }

        @JvmStatic
        public final void f(boolean forceUpdate, @NotNull Function1<? super UltraVioleBean, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("HtWeather_TA")), null, null, new WeatherTransportApi$Companion$getUltraVioleData$1(forceUpdate, callback, null), 3, null);
        }

        public final WeatherApiImpl g() {
            return (WeatherApiImpl) WeatherTransportApi.l.getValue();
        }

        @JvmStatic
        public final void h() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("HtWeather_TA")), null, null, new WeatherTransportApi$Companion$sendOobeSync$1(null), 3, null);
        }

        public Companion() {
        }
    }

    public static final WeatherTransportApi$binder$2$1 h(WeatherTransportApi weatherTransportApi) {
        return new WeatherTransportApi$binder$2$1(weatherTransportApi);
    }

    @JvmStatic
    public static final void k() {
        INSTANCE.h();
    }

    public static final WeatherApiImpl l() {
        return new WeatherApiImpl();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final IWeatherTransportApi.Stub i() {
        return (IWeatherTransportApi.Stub) this.binder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public IWeatherTransportApi c() {
        return i();
    }
}
