package com.heytap.sports.recommend.service;

import android.app.Application;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.sports.recommend.bean.DisabledCountriesCache;
import com.heytap.sports.recommend.service.FeatureAvailabilityRuntime;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.aj7;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gj7;
import com.oplus.aiunit.vision.ha6;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.irg;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.s84;
import com.oplus.aiunit.vision.wrc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 52\u00020\u0001:\u0002+(B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", "", "Landroid/app/Application;", "context", "<init>", "(Landroid/app/Application;)V", "", "targetMac", "", "internetAuthorized", "debugDirectRequest", "Lcom/heytap/sports/recommend/service/FeatureAvailabilitySyncResult;", "w", "(Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "()Ljava/lang/String;", AcOpenGetTokenExecutor.COUNTRY_KEY, "Lcom/oplus/aiunit/vision/irg;", "refreshSession", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/irg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "r", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "()Z", "accountCountry", "Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;", "payload", "hasTarget", "", "u", "(Ljava/lang/String;Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;Z)V", "v", "(Ljava/lang/String;Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Application;", "Lcom/oplus/aiunit/vision/aj7;", "b", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/aj7;", "api", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator;", "c", "t", "()Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator;", "coordinator", "d", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @Nullable
    public static volatile FeatureAvailabilityRuntime f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Application context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy api;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy coordinator;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", "", "TAG", "Ljava/lang/String;", "CACHE_KEY_PREFIX", "instance", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFeatureAvailabilityRuntime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureAvailabilityRuntime.kt\ncom/heytap/sports/recommend/service/FeatureAvailabilityRuntime$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.service.FeatureAvailabilityRuntime$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final FeatureAvailabilityRuntime a(@NotNull Context context) {
            FeatureAvailabilityRuntime featureAvailabilityRuntime;
            Intrinsics.checkNotNullParameter(context, "context");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!c0f.h(context)) {
                f2b.v("FeatureAvailability", "region configuration unavailable outside transport");
                return null;
            }
            FeatureAvailabilityRuntime featureAvailabilityRuntime2 = FeatureAvailabilityRuntime.f;
            if (featureAvailabilityRuntime2 != null) {
                return featureAvailabilityRuntime2;
            }
            synchronized (this) {
                featureAvailabilityRuntime = FeatureAvailabilityRuntime.f;
                if (featureAvailabilityRuntime == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    featureAvailabilityRuntime = new FeatureAvailabilityRuntime((Application) applicationContext, defaultConstructorMarker);
                    FeatureAvailabilityRuntime.f = featureAvailabilityRuntime;
                }
            }
            return featureAvailabilityRuntime;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime$b;", "Lcom/oplus/aiunit/vision/ha6;", "<init>", "()V", "", "accountCountry", "Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", StravaActivity.READ_SCOPE, "(Ljava/lang/String;)Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", "cache", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;)V", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hnh;", "c", "()Lcom/oplus/aiunit/vision/hnh;", "sp", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ha6 {
        @Override // com.oplus.aiunit.vision.ha6
        public void a(@NotNull String accountCountry, @NotNull DisabledCountriesCache cache) {
            Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
            Intrinsics.checkNotNullParameter(cache, "cache");
            c().B(b(accountCountry), GsonUtil.e(cache));
        }

        public final String b(String accountCountry) {
            return "feature_availability_cache_" + accountCountry;
        }

        public final hnh c() {
            hnh hnhVarM = hnh.m("Recommend");
            Intrinsics.checkNotNullExpressionValue(hnhVarM, "getInstance(...)");
            return hnhVarM;
        }

        @Override // com.oplus.aiunit.vision.ha6
        @Nullable
        public DisabledCountriesCache read(@NotNull String accountCountry) {
            Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
            String strT = c().t(b(accountCountry));
            Intrinsics.checkNotNull(strT);
            if (strT.length() == 0) {
                return null;
            }
            return (DisabledCountriesCache) GsonUtil.a(strT, DisabledCountriesCache.class);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c implements gj7, FunctionAdapter {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.gj7
        public final void a(String p0, RecommendProto.feature_availability_info p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            FeatureAvailabilityRuntime.this.v(p0, p1);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof gj7) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, FeatureAvailabilityRuntime.this, FeatureAvailabilityRuntime.class, "sendToDevice", "sendToDevice(Ljava/lang/String;Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/recommend/service/FeatureAvailabilityRuntime$d", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o("FeatureAvailability", "feature availability sent successfully");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.v("FeatureAvailability", "feature availability send failed: " + throwable);
        }
    }

    public /* synthetic */ FeatureAvailabilityRuntime(Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(application);
    }

    public static final aj7 k() {
        return (aj7) k3h.a(aj7.class);
    }

    public static /* synthetic */ Object n(FeatureAvailabilityRuntime featureAvailabilityRuntime, String str, irg irgVar, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            irgVar = null;
        }
        return featureAvailabilityRuntime.m(str, irgVar, continuation);
    }

    public static final FeatureAvailabilityCoordinator o(FeatureAvailabilityRuntime featureAvailabilityRuntime) {
        return new FeatureAvailabilityCoordinator(new FeatureAvailabilityRuntime$coordinator$2$1(featureAvailabilityRuntime), new b(), featureAvailabilityRuntime.new c(), new s84() { // from class: com.oplus.aiunit.vision.fj7
            @Override // com.oplus.aiunit.vision.s84
            public final boolean a(String str, String str2) {
                return FeatureAvailabilityRuntime.p(str, str2);
            }
        }, null, new FeatureAvailabilityRuntime$coordinator$2$4(featureAvailabilityRuntime), new FeatureAvailabilityRuntime$coordinator$2$5(featureAvailabilityRuntime), 0L, new FeatureAvailabilityRuntime$coordinator$2$6(featureAvailabilityRuntime, null), NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, null);
    }

    public static final boolean p(String first, String second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return Intrinsics.areEqual(first, second) || RegionUtils.b(first, second);
    }

    @Nullable
    public final String j() {
        try {
            return nl0.a(this.context);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            f2b.g("FeatureAvailability", "read account country error: " + e3.getMessage());
            return null;
        }
    }

    public final boolean l() {
        return wrc.c() && euf.a.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0 A[Catch: Exception -> 0x00e7, CancellationException -> 0x0107, TryCatch #5 {CancellationException -> 0x0107, Exception -> 0x00e7, blocks: (B:42:0x00b8, B:44:0x00d0, B:47:0x00d9, B:49:0x00dd, B:52:0x00e4, B:55:0x00e9), top: B:67:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@NotNull String str, @Nullable irg irgVar, @NotNull Continuation<? super AiCoachRegionState> continuation) {
        FeatureAvailabilityRuntime$checkRegion$1 featureAvailabilityRuntime$checkRegion$1;
        String strE;
        String str2;
        AiCoachRegionState aiCoachRegionStateE;
        if (continuation instanceof FeatureAvailabilityRuntime$checkRegion$1) {
            featureAvailabilityRuntime$checkRegion$1 = (FeatureAvailabilityRuntime$checkRegion$1) continuation;
            int i = featureAvailabilityRuntime$checkRegion$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                featureAvailabilityRuntime$checkRegion$1.label = i - Integer.MIN_VALUE;
            } else {
                featureAvailabilityRuntime$checkRegion$1 = new FeatureAvailabilityRuntime$checkRegion$1(this, continuation);
            }
        }
        Object objF = featureAvailabilityRuntime$checkRegion$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = featureAvailabilityRuntime$checkRegion$1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objF);
                    FeatureAvailabilityPolicy featureAvailabilityPolicy = FeatureAvailabilityPolicy.a;
                    strE = featureAvailabilityPolicy.e(str);
                    if (strE.length() == 0) {
                        return AiCoachRegionState.UNKNOWN;
                    }
                    try {
                    } catch (Exception e2) {
                        e = e2;
                        str2 = strE;
                        f2b.v("FeatureAvailability", "region check failed, rechecking cached configuration: " + e.getMessage());
                        strE = str2;
                        aiCoachRegionStateE = t().e(strE);
                        if (Intrinsics.areEqual(FeatureAvailabilityPolicy.a.e(j()), strE)) {
                        }
                        return AiCoachRegionState.UNKNOWN;
                    }
                    if (euf.a.u() && Intrinsics.areEqual(featureAvailabilityPolicy.e(j()), strE)) {
                        if (l()) {
                            FeatureAvailabilityCoordinator featureAvailabilityCoordinatorT = t();
                            boolean zF = wrc.f(this.context);
                            featureAvailabilityRuntime$checkRegion$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            featureAvailabilityRuntime$checkRegion$1.L$1 = SpillingKt.nullOutSpilledVariable(irgVar);
                            featureAvailabilityRuntime$checkRegion$1.L$2 = strE;
                            featureAvailabilityRuntime$checkRegion$1.label = 1;
                            objF = featureAvailabilityCoordinatorT.f(strE, zF, irgVar, featureAvailabilityRuntime$checkRegion$1);
                            if (objF == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = strE;
                        }
                        aiCoachRegionStateE = t().e(strE);
                        if (Intrinsics.areEqual(FeatureAvailabilityPolicy.a.e(j()), strE) && euf.a.u()) {
                            if (aiCoachRegionStateE == AiCoachRegionState.DISABLED && !l()) {
                            }
                            return aiCoachRegionStateE;
                        }
                        return AiCoachRegionState.UNKNOWN;
                    }
                    return AiCoachRegionState.UNKNOWN;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) featureAvailabilityRuntime$checkRegion$1.L$2;
                try {
                    ResultKt.throwOnFailure(objF);
                } catch (Exception e3) {
                    e = e3;
                    f2b.v("FeatureAvailability", "region check failed, rechecking cached configuration: " + e.getMessage());
                    strE = str2;
                    aiCoachRegionStateE = t().e(strE);
                    if (Intrinsics.areEqual(FeatureAvailabilityPolicy.a.e(j()), strE)) {
                    }
                    return AiCoachRegionState.UNKNOWN;
                }
                aiCoachRegionStateE = t().e(strE);
                if (Intrinsics.areEqual(FeatureAvailabilityPolicy.a.e(j()), strE)) {
                    return aiCoachRegionStateE == AiCoachRegionState.DISABLED ? aiCoachRegionStateE : AiCoachRegionState.UNKNOWN;
                }
                return AiCoachRegionState.UNKNOWN;
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                f2b.v("FeatureAvailability", "cached region configuration unavailable: " + e5.getMessage());
                return AiCoachRegionState.UNKNOWN;
            }
            AiCoachRegionState aiCoachRegionState = AiCoachRegionState.UNKNOWN;
            if (objF == aiCoachRegionState) {
                return aiCoachRegionState;
            }
            strE = str2;
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    @Nullable
    public final String q() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            return null;
        }
        return r(userDeviceInfoH, userDeviceInfoH.getConnectionState());
    }

    @Nullable
    public final String r(@NotNull UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            return null;
        }
        boolean zIsSameDevice = UserDeviceInfo.isSameDevice(info, userDeviceInfoH);
        if (FeatureAvailabilityPolicy.a.c(zIsSameDevice, UserDeviceInfo.isConnected(state), zIsSameDevice && euf.a.u())) {
            return info.getMac();
        }
        return null;
    }

    public final aj7 s() {
        Object value = this.api.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (aj7) value;
    }

    public final FeatureAvailabilityCoordinator t() {
        return (FeatureAvailabilityCoordinator) this.coordinator.getValue();
    }

    public final void u(String accountCountry, RecommendProto.feature_availability_info payload, boolean hasTarget) {
        if (hasTarget) {
            return;
        }
        f2b.o("FeatureAvailability", "feature availability send skipped, reason=no_eligible_target");
    }

    public final void v(String targetMac, RecommendProto.feature_availability_info payload) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !UserDeviceInfo.isSameDevice(userDeviceInfoH, targetMac) || !Intrinsics.areEqual(q(), targetMac)) {
            f2b.v("FeatureAvailability", "feature availability send skipped because target is no longer eligible");
            return;
        }
        MessageEvent messageEvent = new MessageEvent(4, 92, payload.toByteArray());
        f2b.o("FeatureAvailability", "feature availability send requested, serviceId=4, commandId=92, payloadBytes=" + payload.getSerializedSize());
        nn4.m(lo4.devicePrimary.callApi, targetMac, messageEvent, new d(), null, 0L, 0, 56, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(@Nullable String str, boolean z, boolean z2, @NotNull Continuation<? super FeatureAvailabilitySyncResult> continuation) {
        FeatureAvailabilityRuntime$sync$1 featureAvailabilityRuntime$sync$1;
        boolean z3;
        int i;
        if (continuation instanceof FeatureAvailabilityRuntime$sync$1) {
            featureAvailabilityRuntime$sync$1 = (FeatureAvailabilityRuntime$sync$1) continuation;
            int i2 = featureAvailabilityRuntime$sync$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                featureAvailabilityRuntime$sync$1.label = i2 - Integer.MIN_VALUE;
            } else {
                featureAvailabilityRuntime$sync$1 = new FeatureAvailabilityRuntime$sync$1(this, continuation);
            }
        }
        FeatureAvailabilityRuntime$sync$1 featureAvailabilityRuntime$sync$12 = featureAvailabilityRuntime$sync$1;
        Object objK = featureAvailabilityRuntime$sync$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = featureAvailabilityRuntime$sync$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objK);
            String strJ = j();
            ?? r3 = (z && (z2 || euf.a.s())) ? 1 : 0;
            f2b.o("FeatureAvailability", "sync started, accountCountry=" + FeatureAvailabilityPolicy.a.e(strJ) + ", internetAuthorized=" + z + ", allowNetwork=" + ((boolean) r3) + ", debugDirectRequest=" + z2 + ", targetAvailable=" + (str != null));
            FeatureAvailabilityCoordinator featureAvailabilityCoordinatorT = t();
            featureAvailabilityRuntime$sync$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            featureAvailabilityRuntime$sync$12.L$1 = SpillingKt.nullOutSpilledVariable(strJ);
            featureAvailabilityRuntime$sync$12.Z$0 = z;
            featureAvailabilityRuntime$sync$12.Z$1 = z2;
            featureAvailabilityRuntime$sync$12.I$0 = r3;
            featureAvailabilityRuntime$sync$12.label = 1;
            objK = featureAvailabilityCoordinatorT.k(str, strJ, r3, z2, featureAvailabilityRuntime$sync$12);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
            z3 = z2;
            i = r3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = featureAvailabilityRuntime$sync$12.I$0;
            z3 = featureAvailabilityRuntime$sync$12.Z$1;
            ResultKt.throwOnFailure(objK);
        }
        FeatureAvailabilitySyncResult featureAvailabilitySyncResult = (FeatureAvailabilitySyncResult) objK;
        f2b.o("FeatureAvailability", "sync completed, result=" + featureAvailabilitySyncResult + ", allowNetwork=" + (i != 0) + ", debugDirectRequest=" + z3);
        return featureAvailabilitySyncResult;
    }

    public FeatureAvailabilityRuntime(Application application) {
        this.context = application;
        this.api = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dj7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeatureAvailabilityRuntime.k();
            }
        });
        this.coordinator = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ej7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeatureAvailabilityRuntime.o(this.i);
            }
        });
    }
}
