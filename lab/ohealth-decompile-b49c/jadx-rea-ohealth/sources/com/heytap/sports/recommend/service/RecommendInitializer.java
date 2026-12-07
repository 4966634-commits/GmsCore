package com.heytap.sports.recommend.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.GeneratedMessageLite;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.Data2;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.Task1;
import com.heytap.sports.recommend.bean.Task2;
import com.heytap.sports.recommend.repo.RecommendRepo;
import com.heytap.sports.recommend.service.FeatureAvailabilityRuntime;
import com.heytap.sports.recommend.service.RecommendInitializer;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.heytap.sports.recommend.ui.UserAnswer;
import com.heytap.sportwatch.proto.RecommendProto;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.btf;
import com.oplus.aiunit.vision.dbe;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.si7;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.y6a;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0006*\u0002*-\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010)\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/heytap/sports/recommend/service/RecommendInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "registerFeatureAvailabilityTriggers", "", "reason", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "", "state", "triggerFeatureAvailabilitySync", "(Ljava/lang/String;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/Integer;)V", "receiveQuestionFromDevice", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "deviceCallReturn", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", "uploadSelectedData", "", "uploadQuestion2Cloud", "(Lcom/heytap/sports/recommend/ui/UploadSelectedData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveHealthData", "receiveAndAnalyzeData", "configProcess", "()I", "init", "initAfterInternetAgreed", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "internetAuthorized", "Z", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", "featureAvailabilityRuntime$delegate", "Lkotlin/Lazy;", "getFeatureAvailabilityRuntime", "()Lcom/heytap/sports/recommend/service/FeatureAvailabilityRuntime;", "featureAvailabilityRuntime", "com/heytap/sports/recommend/service/RecommendInitializer$c", "deviceConnectListener", "Lcom/heytap/sports/recommend/service/RecommendInitializer$c;", "com/heytap/sports/recommend/service/RecommendInitializer$accountLoginReceiver$1", "accountLoginReceiver", "Lcom/heytap/sports/recommend/service/RecommendInitializer$accountLoginReceiver$1;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecommendInitializer extends y6a {

    @NotNull
    private static final String TAG = "RecommendInitializer";
    private volatile boolean internetAuthorized;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final CoroutineScope mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.b("Recommend"));

    /* renamed from: featureAvailabilityRuntime$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy featureAvailabilityRuntime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tsf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendInitializer.featureAvailabilityRuntime_delegate$lambda$0(this.i);
        }
    });

    @NotNull
    private final c deviceConnectListener = new c();

    @NotNull
    private final RecommendInitializer$accountLoginReceiver$1 accountLoginReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.recommend.service.RecommendInitializer$accountLoginReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "health.action.account.login")) {
                RecommendInitializer.triggerFeatureAvailabilitySync$default(this.a, "account_login", null, null, 6, null);
            }
        }
    };

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/recommend/service/RecommendInitializer$a;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "analyzeResult", "", CmcdConfiguration.KEY_CONTENT_ID, "errorCode", "Lcom/heytap/sportwatch/proto/RecommendProto$REQUEST_TYPE;", "requestType", "", "targetMac", "", "b", "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;IILcom/heytap/sportwatch/proto/RecommendProto$REQUEST_TYPE;Ljava/lang/String;)V", "Lcom/heytap/sportwatch/proto/RecommendProto$ai_guidance_res;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;ILcom/heytap/sportwatch/proto/RecommendProto$REQUEST_TYPE;)Lcom/heytap/sportwatch/proto/RecommendProto$ai_guidance_res;", "TAG", "Ljava/lang/String;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecommendInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendInitializer.kt\ncom/heytap/sports/recommend/service/RecommendInitializer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1869#2,2:421\n*S KotlinDebug\n*F\n+ 1 RecommendInitializer.kt\ncom/heytap/sports/recommend/service/RecommendInitializer$Companion\n*L\n399#1:421,2\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.service.RecommendInitializer$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/recommend/service/RecommendInitializer$a$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.recommend.service.RecommendInitializer$a$a, reason: collision with other inner class name */
        public static final class C0489a implements kp4 {
            @Override // com.oplus.aiunit.vision.kp4
            public void a(String mac, MessageEvent response) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(response, "response");
                f2b.o(RecommendInitializer.TAG, "sendAnalyzeData() onResult success");
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(DMCallException throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                f2b.o(RecommendInitializer.TAG, "sendAnalyzeData() onResult error = " + throwable);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(Companion companion, AnalyzeResult analyzeResult, int i, int i2, RecommendProto.REQUEST_TYPE request_type, String str, int i3, Object obj) {
            if ((i3 & 16) != 0) {
                str = lo4.managerApi.getCurrActiveMac();
            }
            companion.b(analyzeResult, i, i2, request_type, str);
        }

        @NotNull
        public final RecommendProto.ai_guidance_res a(@Nullable AnalyzeResult analyzeResult, int errorCode, @NotNull RecommendProto.REQUEST_TYPE requestType) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            RecommendProto.ai_guidance_res.Builder builderNewBuilder = RecommendProto.ai_guidance_res.newBuilder();
            Task1 task1 = analyzeResult != null ? analyzeResult.getTask1() : null;
            Task2 task2 = analyzeResult != null ? analyzeResult.getTask2() : null;
            if (analyzeResult == null || task1 == null) {
                RecommendProto.GUIDANCE_RES guidance_resForNumber = RecommendProto.GUIDANCE_RES.forNumber(errorCode);
                if (guidance_resForNumber == null) {
                    guidance_resForNumber = RecommendProto.GUIDANCE_RES.GUIDE_CLOUD_FAIL;
                }
                builderNewBuilder.setStatus(guidance_resForNumber);
            } else {
                builderNewBuilder.setAnsTimestamp(analyzeResult.getDeviceUpdateTime());
                builderNewBuilder.setStatus(RecommendProto.GUIDANCE_RES.GUIDE_SUCCESS);
                builderNewBuilder.setAllRecommend(task1.getDescribe());
                builderNewBuilder.setResultResTimestamp(analyzeResult.getRetTimestamp());
                if (task2 != null) {
                    builderNewBuilder.setTodayRecommend(task2.getData1().getTips());
                    RecommendProto.base_motion_rec.Builder builderNewBuilder2 = RecommendProto.base_motion_rec.newBuilder();
                    RecommendProto.sport_strength.Builder builderNewBuilder3 = RecommendProto.sport_strength.newBuilder();
                    builderNewBuilder3.setMinHr(task2.getData1().getIntensityMin());
                    builderNewBuilder3.setMaxHr(task2.getData1().getIntensityMax());
                    RecommendProto.dur_section.Builder builderNewBuilder4 = RecommendProto.dur_section.newBuilder();
                    builderNewBuilder4.setMinDuration(task2.getData1().getDurationMin());
                    builderNewBuilder4.setMaxDuration(task2.getData1().getDurationMax());
                    builderNewBuilder2.setHr(builderNewBuilder3.build());
                    builderNewBuilder2.setDuration(builderNewBuilder4.build());
                    builderNewBuilder.setBaseRecommend(builderNewBuilder2.build());
                    ArrayList arrayList = new ArrayList();
                    btf btfVar = btf.a;
                    List<Data2> data2 = task2.getData2();
                    if (data2 == null) {
                        data2 = CollectionsKt.emptyList();
                    }
                    for (Data2 data22 : btfVar.a(data2)) {
                        RecommendProto.sports_rec.Builder builderNewBuilder5 = RecommendProto.sports_rec.newBuilder();
                        RecommendProto.sport_strength.Builder builderNewBuilder6 = RecommendProto.sport_strength.newBuilder();
                        builderNewBuilder6.setMinHr(data22.getIntensityMin());
                        builderNewBuilder6.setMaxHr(data22.getIntensityMax());
                        builderNewBuilder5.setHr(builderNewBuilder6.build());
                        builderNewBuilder5.setSportType(RangesKt.coerceAtLeast(task2.getType() - 1, 0));
                        builderNewBuilder5.setDuration(data22.getDuration());
                        builderNewBuilder5.setSportType(data22.getSportModeType());
                        builderNewBuilder5.setResultIsFatmax(data22.getSupportFatmax());
                        RecommendProto.sports_rec sports_recVarBuild = builderNewBuilder5.build();
                        Intrinsics.checkNotNullExpressionValue(sports_recVarBuild, "build(...)");
                        arrayList.add(sports_recVarBuild);
                    }
                    builderNewBuilder.addAllRecommendMotion(arrayList);
                }
            }
            builderNewBuilder.setRequest(requestType);
            GeneratedMessageLite generatedMessageLiteBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
            return (RecommendProto.ai_guidance_res) generatedMessageLiteBuild;
        }

        public final void b(@Nullable AnalyzeResult analyzeResult, int cid, int errorCode, @NotNull RecommendProto.REQUEST_TYPE requestType, @Nullable String targetMac) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            if (targetMac == null) {
                f2b.v(RecommendInitializer.TAG, "sendAnalyzeData() skipped because target MAC is unavailable");
                return;
            }
            RecommendProto.ai_guidance_res ai_guidance_resVarA = a(analyzeResult, errorCode, requestType);
            f2b.o(RecommendInitializer.TAG, "sendAnalyzeData() prepared status=" + ai_guidance_resVarA.getStatusValue() + ", recommendations=" + ai_guidance_resVarA.getRecommendMotionCount());
            nn4.m(lo4.devicePrimary.callApi, targetMac, new MessageEvent(4, cid, ai_guidance_resVarA.toByteArray()), new C0489a(), null, 0L, 0, 56, null);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/recommend/service/RecommendInitializer$b", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o(RecommendInitializer.TAG, "deviceCallReturn() onResult success");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o(RecommendInitializer.TAG, "deviceCallReturn() onResult error = " + throwable);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/recommend/service/RecommendInitializer$c", "Lcom/oplus/aiunit/vision/vr5;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements vr5 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.vr5
        public void M6(UserDeviceInfo info, int state) {
            Intrinsics.checkNotNullParameter(info, "info");
            RecommendInitializer.this.triggerFeatureAvailabilitySync("device_connection_changed", info, Integer.valueOf(state));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/recommend/service/RecommendInitializer$d", "Lcom/oplus/aiunit/vision/jp4$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements jp4.a {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.jp4.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            boolean z = false;
            try {
                euf eufVar = euf.a;
                if (eufVar.b()) {
                    RecommendProto.health_status from = RecommendProto.health_status.parseFrom(event.getData());
                    dbe dbeVar = dbe.a;
                    Intrinsics.checkNotNull(from);
                    euf.H(eufVar, dbeVar.j(from), false, 2, null);
                    z = true;
                } else {
                    f2b.v(RecommendInitializer.TAG, "Health data ignored because AI Trainer is not permitted");
                }
            } catch (Exception e) {
                f2b.g(RecommendInitializer.TAG, "receiveHealthData() error = " + e.getMessage());
            }
            RecommendProto.health_res.Builder builderNewBuilder = RecommendProto.health_res.newBuilder();
            builderNewBuilder.setResCode(z ? 100000 : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE);
            RecommendInitializer.this.deviceCallReturn(mac, new MessageEvent(4, 58, builderNewBuilder.build().toByteArray()));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendInitializer$triggerFeatureAvailabilitySync$1", f = "RecommendInitializer.kt", i = {0, 0, 0}, l = {134}, m = "invokeSuspend", n = {"runtime", "targetMac", "debugDirectRequest"}, s = {"L$0", "L$1", "I$0"})
    /* renamed from: com.heytap.sports.recommend.service.RecommendInitializer$triggerFeatureAvailabilitySync$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserDeviceInfo $deviceInfo;
        final /* synthetic */ String $reason;
        final /* synthetic */ Integer $state;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ RecommendInitializer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11491(String str, RecommendInitializer recommendInitializer, UserDeviceInfo userDeviceInfo, Integer num, Continuation<? super C11491> continuation) {
            super(2, continuation);
            this.$reason = str;
            this.this$0 = recommendInitializer;
            this.$deviceInfo = userDeviceInfo;
            this.$state = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11491(this.$reason, this.this$0, this.$deviceInfo, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!euf.a.u()) {
                        f2b.o(RecommendInitializer.TAG, "feature availability skipped, no supported primary device, reason=" + this.$reason);
                        return Unit.INSTANCE;
                    }
                    FeatureAvailabilityRuntime featureAvailabilityRuntime = this.this$0.getFeatureAvailabilityRuntime();
                    if (featureAvailabilityRuntime == null) {
                        return Unit.INSTANCE;
                    }
                    UserDeviceInfo userDeviceInfo = this.$deviceInfo;
                    String strQ = (userDeviceInfo == null || (num = this.$state) == null) ? featureAvailabilityRuntime.q() : featureAvailabilityRuntime.r(userDeviceInfo, num.intValue());
                    if (strQ == null) {
                        f2b.o(RecommendInitializer.TAG, "feature availability skipped, no eligible target, reason=" + this.$reason);
                        return Unit.INSTANCE;
                    }
                    f2b.o(RecommendInitializer.TAG, "feature availability triggered, reason=" + this.$reason + ", debugDirectRequest=false");
                    boolean z = this.this$0.internetAuthorized;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(featureAvailabilityRuntime);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(strQ);
                    this.I$0 = 0;
                    this.label = 1;
                    if (featureAvailabilityRuntime.w(strQ, z, false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                f2b.g(RecommendInitializer.TAG, "feature availability sync failed: " + e2.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendInitializer", f = "RecommendInitializer.kt", i = {0}, l = {220}, m = "uploadQuestion2Cloud", n = {"uploadSelectedData"}, s = {"L$0"})
    /* renamed from: com.heytap.sports.recommend.service.RecommendInitializer$uploadQuestion2Cloud$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11501(Continuation<? super C11501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommendInitializer.this.uploadQuestion2Cloud(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deviceCallReturn(String mac, MessageEvent event) {
        f2b.o(TAG, "deviceCallReturn() sendMessage to device");
        nn4.m(lo4.devicePrimary.callApi, mac, event, new b(), null, 0L, 0, 56, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeatureAvailabilityRuntime featureAvailabilityRuntime_delegate$lambda$0(RecommendInitializer recommendInitializer) {
        FeatureAvailabilityRuntime.Companion companion = FeatureAvailabilityRuntime.INSTANCE;
        Context applicationContext = recommendInitializer.mApplication.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.a(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeatureAvailabilityRuntime getFeatureAvailabilityRuntime() {
        return (FeatureAvailabilityRuntime) this.featureAvailabilityRuntime.getValue();
    }

    private final void receiveAndAnalyzeData() {
        lo4.devicePrimary.messageApi.e(4, 59, new jp4.a() { // from class: com.heytap.sports.recommend.service.RecommendInitializer.receiveAndAnalyzeData.1
            @Override // com.oplus.aiunit.vision.jp4.a
            public void onMessageReceived(String mac, MessageEvent event) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(event, "event");
                if (xye.f()) {
                    f2b.v(RecommendInitializer.TAG, "Sport recommendation blocked because cloud sync is closed");
                    RecommendInitializer.INSTANCE.b(null, 59, 4, RecommendProto.REQUEST_TYPE.REQUEST_NULL, mac);
                    return;
                }
                try {
                    RecommendProto.health_status from = RecommendProto.health_status.parseFrom(event.getData());
                    dbe dbeVar = dbe.a;
                    Intrinsics.checkNotNull(from);
                    HealthStatus healthStatusJ = dbeVar.j(from);
                    boolean z = from.getRequest() == RecommendProto.REQUEST_TYPE.REQUEST_BACK;
                    euf eufVar = euf.a;
                    eufVar.A(z);
                    euf.H(eufVar, healthStatusJ, false, 2, null);
                    BuildersKt__Builders_commonKt.launch$default(RecommendInitializer.this.mCoroutineScope, null, null, new RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1(healthStatusJ, mac, null), 3, null);
                } catch (Exception e) {
                    f2b.g(RecommendInitializer.TAG, "receiveAndAnalyzeData() error = " + e.getMessage());
                    RecommendInitializer.INSTANCE.b(null, 59, 6, RecommendProto.REQUEST_TYPE.REQUEST_NULL, mac);
                }
            }
        });
    }

    private final void receiveHealthData() {
        lo4.devicePrimary.messageApi.e(4, 58, new d());
    }

    private final void receiveQuestionFromDevice() {
        lo4.devicePrimary.messageApi.e(4, 57, new jp4.a() { // from class: com.heytap.sports.recommend.service.RecommendInitializer.receiveQuestionFromDevice.1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RecommendInitializer.kt\ncom/heytap/sports/recommend/service/RecommendInitializer$receiveQuestionFromDevice$1\n*L\n1#1,328:1\n179#2:329\n*E\n"})
            /* renamed from: com.heytap.sports.recommend.service.RecommendInitializer$receiveQuestionFromDevice$1$a */
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((UserAnswer) t).getQuestionId()), Integer.valueOf(((UserAnswer) t2).getQuestionId()));
                }
            }

            @Override // com.oplus.aiunit.vision.jp4.a
            public void onMessageReceived(String mac, MessageEvent event) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(event, "event");
                if (!euf.a.b()) {
                    f2b.v(RecommendInitializer.TAG, "Questionnaire ignored because upload is not permitted");
                    return;
                }
                try {
                    RecommendProto.base_info from = RecommendProto.base_info.parseFrom(event.getData());
                    List<RecommendProto.motion_question> ansList = from.getData().getAnsList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Intrinsics.checkNotNull(ansList);
                    for (RecommendProto.motion_question motion_questionVar : ansList) {
                        int number = motion_questionVar.getQuestionId().getNumber() + 1;
                        List<Integer> answerList = motion_questionVar.getAnswerList();
                        Integer numValueOf = Integer.valueOf(number);
                        Intrinsics.checkNotNull(answerList);
                        linkedHashMap.put(numValueOf, new UserAnswer(number, answerList));
                    }
                    linkedHashMap.put(1, new UserAnswer(1, CollectionsKt.mutableListOf(Integer.valueOf(from.getPInfo().getPurpose().getNumber()))));
                    List mutableList = CollectionsKt.toMutableList(linkedHashMap.values());
                    if (mutableList.size() > 1) {
                        CollectionsKt.sortWith(mutableList, new a());
                    }
                    Unit unit = Unit.INSTANCE;
                    BuildersKt__Builders_commonKt.launch$default(RecommendInitializer.this.mCoroutineScope, null, null, new RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2(RecommendInitializer.this, new UploadSelectedData(0, mutableList, 1, null), mac, event, null), 3, null);
                } catch (Exception e) {
                    f2b.g(RecommendInitializer.TAG, "receiveQuestionFromDevice: " + e.getMessage());
                }
            }
        });
    }

    private final void registerFeatureAvailabilityTriggers() {
        lo4.managerApi.q(this.deviceConnectListener);
        orf.a(this.mApplication.getApplicationContext(), this.accountLoginReceiver, new IntentFilter("health.action.account.login"), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerFeatureAvailabilitySync(String reason, UserDeviceInfo deviceInfo, Integer state) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new C11491(reason, this, deviceInfo, state, null), 3, null);
    }

    public static /* synthetic */ void triggerFeatureAvailabilitySync$default(RecommendInitializer recommendInitializer, String str, UserDeviceInfo userDeviceInfo, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            userDeviceInfo = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        recommendInitializer.triggerFeatureAvailabilitySync(str, userDeviceInfo, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadQuestion2Cloud(UploadSelectedData uploadSelectedData, Continuation<? super Boolean> continuation) {
        C11501 c11501;
        if (continuation instanceof C11501) {
            c11501 = (C11501) continuation;
            int i = c11501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11501.label = i - Integer.MIN_VALUE;
            } else {
                c11501 = new C11501(continuation);
            }
        }
        Object objC = c11501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11501.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            RecommendRepo recommendRepo = new RecommendRepo();
            c11501.L$0 = uploadSelectedData;
            c11501.label = 1;
            objC = recommendRepo.c(uploadSelectedData, c11501);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uploadSelectedData = (UploadSelectedData) c11501.L$0;
            ResultKt.throwOnFailure(objC);
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        f2b.o(TAG, "uploadQuestion2Cloud success=" + zBooleanValue);
        if (zBooleanValue) {
            euf.a.F(true, uploadSelectedData);
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        receiveQuestionFromDevice();
        receiveHealthData();
        receiveAndAnalyzeData();
        try {
            si7.a.g();
        } catch (Exception e) {
            f2b.g(TAG, "start FatMax sport sync failed: " + e.getMessage());
        }
        registerFeatureAvailabilityTriggers();
        triggerFeatureAvailabilitySync$default(this, "transport_init", null, null, 6, null);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterInternetAgreed() {
        this.internetAuthorized = true;
        triggerFeatureAvailabilitySync$default(this, "internet_authorized", null, null, 6, null);
    }
}
