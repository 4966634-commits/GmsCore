package com.heytap.wearable.watch.weather;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.watch.weather.IWeatherTransportApi;
import com.heytap.wearable.watch.weather.WeatherTransportApi$binder$2$1;
import com.heytap.wearable.watch.weather.bean.UltraVioleBean;
import com.heytap.wearable.watch.weather.callback.IWeatherCallBack;
import com.oplus.aiunit.vision.bcp;
import com.oplus.aiunit.vision.ecp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hep;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.weatherservicesdk.BaseCallBack;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/heytap/wearable/watch/weather/WeatherTransportApi$binder$2$1", "Lcom/heytap/wearable/watch/weather/IWeatherTransportApi$Stub;", "sendOobeSync", "", "syncAfterPermissionGrant", "getUltraVioleData", "forceUpdate", "", "callBack", "Lcom/heytap/wearable/watch/weather/callback/IWeatherCallBack;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WeatherTransportApi$binder$2$1 extends IWeatherTransportApi.Stub {
    final /* synthetic */ WeatherTransportApi this$0;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/wearable/watch/weather/WeatherTransportApi$binder$2$1$a", "Lcom/oplus/weatherservicesdk/BaseCallBack;", "Lcom/heytap/wearable/watch/weather/bean/UltraVioleBean;", "data", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/wearable/watch/weather/bean/UltraVioleBean;)V", "", CmcdData.STREAMING_FORMAT_SS, "onFail", "(Ljava/lang/String;)V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements BaseCallBack<UltraVioleBean> {
        public final /* synthetic */ IWeatherCallBack a;

        public a(IWeatherCallBack iWeatherCallBack) {
            this.a = iWeatherCallBack;
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UltraVioleBean data) {
            Object objM4889constructorimpl;
            Unit unit;
            IWeatherCallBack iWeatherCallBack = this.a;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (iWeatherCallBack != null) {
                    if (data == null) {
                        data = new UltraVioleBean();
                    }
                    iWeatherCallBack.onCallBack(0, nk8.g(data));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM4889constructorimpl = Result.m4889constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.g("HtWeather_TA", "getUltraVioleData callback success error " + thM4892exceptionOrNullimpl.getMessage());
            }
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String s) {
            Object objM4889constructorimpl;
            IWeatherCallBack iWeatherCallBack = this.a;
            try {
                Result.Companion companion = Result.INSTANCE;
                Unit unit = null;
                if (iWeatherCallBack != null) {
                    iWeatherCallBack.onCallBack(-1, null);
                    unit = Unit.INSTANCE;
                }
                objM4889constructorimpl = Result.m4889constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.g("HtWeather_TA", "getUltraVioleData callback fail error " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public WeatherTransportApi$binder$2$1(WeatherTransportApi weatherTransportApi) {
        this.this$0 = weatherTransportApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendOobeSync$lambda$0() {
        int iR0 = ecp.a(lo4.managerApi.getCurrentConnectId()).R0();
        bcp.Companion companion = bcp.INSTANCE;
        if (companion.c() == iR0) {
            hep.C().w();
        } else if (companion.b() == iR0) {
            hep.C().U();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncAfterPermissionGrant$lambda$1() {
        hep.C().b0();
    }

    @Override // com.heytap.wearable.watch.weather.IWeatherTransportApi
    public void getUltraVioleData(boolean forceUpdate, IWeatherCallBack callBack) {
        WeatherTransportApi.INSTANCE.g().f(forceUpdate, new a(callBack));
    }

    @Override // com.heytap.wearable.watch.weather.IWeatherTransportApi
    public void sendOobeSync() {
        this.this$0.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.yep
            @Override // java.lang.Runnable
            public final void run() {
                WeatherTransportApi$binder$2$1.sendOobeSync$lambda$0();
            }
        });
    }

    @Override // com.heytap.wearable.watch.weather.IWeatherTransportApi
    public void syncAfterPermissionGrant() {
        this.this$0.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.zep
            @Override // java.lang.Runnable
            public final void run() {
                WeatherTransportApi$binder$2$1.syncAfterPermissionGrant$lambda$1();
            }
        });
    }
}
