package com.oplus.aiunit.vision;

import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device_app_store.impl.appstore.bean.AppStoreInfoBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchScreenType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\nR\u001c\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u001c\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/zk0;", "", "<init>", "()V", "", "api", "Lcom/heytap/health/device_app_store/impl/appstore/bean/AppStoreInfoBean;", "e", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "TAG", "kotlin.jvm.PlatformType", "c", "APP_STORE_OAK", "d", "APP_STORE_SECRET", "APP_STORE_KEY", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppStoreService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreService.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreService\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,110:1\n351#2,9:111\n360#2,2:122\n216#3,2:120\n*S KotlinDebug\n*F\n+ 1 AppStoreService.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreService\n*L\n31#1:111,9\n31#1:122,2\n70#1:120,2\n*E\n"})
/* loaded from: classes10.dex */
public final class zk0 {

    @NotNull
    public static final zk0 a = new zk0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "AppStoreService";

    /* renamed from: c, reason: from kotlin metadata */
    public static final String APP_STORE_OAK = uy6.a(jf8.a(), tg0.Y);

    /* renamed from: d, reason: from kotlin metadata */
    public static final String APP_STORE_SECRET = uy6.a(jf8.a(), tg0.Z);

    /* renamed from: e, reason: from kotlin metadata */
    public static final String APP_STORE_KEY = uy6.a(jf8.a(), tg0.a0);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Throwable, Unit> {
        public final /* synthetic */ Call i;

        public a(Call call) {
            this.i = call;
        }

        public final void a(Throwable th) {
            this.i.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object e(@NotNull String str, @NotNull Continuation<? super AppStoreInfoBean> continuation) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        String guid;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            Result.Companion companion = Result.INSTANCE;
            WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfoF = gk0.d().f();
            if (watchAppProto$WatchDeviceInfoF == null) {
                cro.b(TAG, "getDownloadUrl info is null");
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("watchDeviceInfo is null"))));
            } else {
                Request requestBuild = new Request.Builder().url(str).build();
                HttpUrl httpUrlUrl = requestBuild.url();
                String strEncodedPath = httpUrlUrl.encodedPath();
                String strEncodedQuery = httpUrlUrl.encodedQuery();
                String str2 = "";
                if (strEncodedQuery == null) {
                    strEncodedQuery = "";
                }
                UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                if (userDeviceInfoH != null && (guid = userDeviceInfoH.getGuid()) != null) {
                    str2 = guid;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String str3 = APP_STORE_OAK + APP_STORE_SECRET + watchAppProto$WatchDeviceInfoF.getUa() + strValueOf + str2 + strEncodedPath + strEncodedQuery;
                String strB = o6b.b(str3 + str3.length() + APP_STORE_KEY);
                cro.a(TAG, "getDownloadUrl path:" + strEncodedPath + " time:" + strValueOf);
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(zzfjs.zzad, bm.a().a()), TuplesKt.to("id", str2), TuplesKt.to("oak", APP_STORE_OAK), TuplesKt.to("sign", strB), TuplesKt.to("t", strValueOf), TuplesKt.to("ch", watchAppProto$WatchDeviceInfoF.getChannel()), TuplesKt.to("accept", FileSyncModel.JsonMime), TuplesKt.to("support", "android-oppo"), TuplesKt.to("User-Agent", watchAppProto$WatchDeviceInfoF.getUa()), TuplesKt.to(CityBean.LOCALE, watchAppProto$WatchDeviceInfoF.getLocale()), TuplesKt.to("color-os-ver", watchAppProto$WatchDeviceInfoF.getColorOsVersion()), TuplesKt.to("sys-ver", watchAppProto$WatchDeviceInfoF.getFirmwareId()), TuplesKt.to(ImageElement.CONTENT_TYPE_LINKAGE, "1"), TuplesKt.to("platCode", String.valueOf(watchAppProto$WatchDeviceInfoF.getInstantVersion())), TuplesKt.to("instantSwClose", watchAppProto$WatchDeviceInfoF.getInstantSwClose() ? "1" : "0"), TuplesKt.to("watch-type", watchAppProto$WatchDeviceInfoF.getScreenType() == WatchAppProto$WatchScreenType.CIRCLE ? "2" : "1"));
                Request.Builder builderNewBuilder = requestBuild.newBuilder();
                for (Map.Entry entry : mapMapOf.entrySet()) {
                    builderNewBuilder.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
                Request requestBuild2 = builderNewBuilder.build();
                cro.a(TAG, "head:" + requestBuild2.headers().names());
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                Call callNewCall = builder.connectTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).readTimeout(20L, timeUnit).build().newCall(requestBuild2);
                cancellableContinuationImpl.invokeOnCancellation(new a(callNewCall));
                Response responseExecute = callNewCall.execute();
                try {
                    ResponseBody responseBodyBody = responseExecute.body();
                    String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                    cro.a(TAG, "getDownloadUrl code:" + responseExecute.code() + " result:" + strString);
                    if (strString == null || strString.length() == 0) {
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("response body is null"))));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            AppStoreInfoBean appStoreInfoBean = (AppStoreInfoBean) GsonUtil.a(strString, AppStoreInfoBean.class);
                            cro.a(TAG, "AppStoreInfoBean:" + appStoreInfoBean);
                            if (appStoreInfoBean.checkInvalid()) {
                                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("parse fail value is invalid"))));
                            } else {
                                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(appStoreInfoBean));
                            }
                            objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                        if (thM4892exceptionOrNullimpl != null) {
                            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("parse fail " + thM4892exceptionOrNullimpl.getMessage()))));
                        }
                        Result.m4888boximpl(objM4889constructorimpl2);
                    }
                    CloseableKt.closeFinally(responseExecute, null);
                } finally {
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl2 != null) {
            cro.b(TAG, "getDownloadUrl fail " + thM4892exceptionOrNullimpl2.getMessage());
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("get fail " + thM4892exceptionOrNullimpl2.getMessage()))));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
