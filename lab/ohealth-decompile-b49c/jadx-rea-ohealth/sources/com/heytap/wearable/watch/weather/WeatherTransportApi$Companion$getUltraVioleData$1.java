package com.heytap.wearable.watch.weather;

import android.os.RemoteException;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.heytap.wearable.watch.weather.callback.IWeatherCallBack;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nk8;
import kotlin.Metadata;
import kotlin.Result;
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
@DebugMetadata(c = "com.heytap.wearable.watch.weather.WeatherTransportApi$Companion$getUltraVioleData$1", f = "WeatherTransportApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WeatherTransportApi$Companion$getUltraVioleData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<UltraVioleBean, Unit> $callback;
    final /* synthetic */ boolean $forceUpdate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WeatherTransportApi$Companion$getUltraVioleData$1(boolean z, Function1<? super UltraVioleBean, Unit> function1, Continuation<? super WeatherTransportApi$Companion$getUltraVioleData$1> continuation) {
        super(2, continuation);
        this.$forceUpdate = z;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WeatherTransportApi$Companion$getUltraVioleData$1(this.$forceUpdate, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            IWeatherTransportApi iWeatherTransportApiD = WeatherTransportApi.INSTANCE.d();
            if (iWeatherTransportApiD != null) {
                boolean z = this.$forceUpdate;
                final Function1<UltraVioleBean, Unit> function1 = this.$callback;
                iWeatherTransportApiD.getUltraVioleData(z, new IWeatherCallBack.Stub() { // from class: com.heytap.wearable.watch.weather.WeatherTransportApi$Companion$getUltraVioleData$1.1
                    @Override // com.heytap.wearable.watch.weather.callback.IWeatherCallBack
                    public void onCallBack(int errCode, String data) {
                        Object objM4889constructorimpl;
                        f2b.o("HtWeather_TA", "getUltraVioleData errCode=" + errCode);
                        if (errCode != 0 || data == null || data.length() == 0) {
                            function1.invoke(new UltraVioleBean(0L, 0L, null, 0L, 0L, 31, null));
                            return;
                        }
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl((UltraVioleBean) nk8.a(data, UltraVioleBean.class));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        Function1<UltraVioleBean, Unit> function12 = function1;
                        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                            UltraVioleBean ultraVioleBean = (UltraVioleBean) objM4889constructorimpl;
                            if (ultraVioleBean == null) {
                                ultraVioleBean = new UltraVioleBean(0L, 0L, null, 0L, 0L, 31, null);
                            }
                            function12.invoke(ultraVioleBean);
                        }
                        Function1<UltraVioleBean, Unit> function13 = function1;
                        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                            function13.invoke(new UltraVioleBean(0L, 0L, null, 0L, 0L, 31, null));
                        }
                        Result.m4888boximpl(objM4889constructorimpl);
                    }
                });
            }
        } catch (RemoteException e) {
            f2b.g("HtWeather_TA", "getUltraVioleData remote error " + e.getMessage());
            this.$callback.invoke(new UltraVioleBean(0L, 0L, null, 0L, 0L, 31, null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WeatherTransportApi$Companion$getUltraVioleData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
