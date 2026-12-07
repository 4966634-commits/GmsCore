package com.heytap.health.insight.device;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.health.insight.NotifyCategoryId;
import com.heytap.health.insight.device.InsightDeviceApi;
import com.heytap.health.insight.net.DataType;
import com.heytap.health.insight.net.InsightNetConstant;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.heytap.health.protocol.insight.Insight$InsightData;
import com.heytap.health.protocol.insight.Insight$MultipleSignsAnalysis;
import com.heytap.health.protocol.insight.Insight$ScoreAnalysis;
import com.heytap.health.protocol.insight.Insight$ScoreResult;
import com.heytap.health.protocol.insight.Insight$SignsData;
import com.heytap.health.protocol.insight.Insight$SnoreAnalysis;
import com.heytap.health.protocol.insight.Insight$SnoreResult;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fba;
import com.oplus.aiunit.vision.g8a;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.s8a;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.z45;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fJ?\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J5\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0+2\u0006\u0010*\u001a\u00020\u000e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100+2\b\b\u0002\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J7\u00100\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J7\u00102\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b2\u00103JE\u0010:\u001a\u00020\t2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206042\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t042\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b:\u0010;J7\u0010>\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0002¢\u0006\u0004\b@\u0010AJ\u0013\u0010C\u001a\u00020\u000e*\u00020BH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/heytap/health/insight/device/InsightDeviceApi;", "", "<init>", "()V", "", "showNotify", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lkotlin/Function0;", "", "onSuccess", UserInfo.SEX_OTHER, "(ZLcom/heytap/health/health/insight/DevSignsData;Lkotlin/jvm/functions/Function0;)V", "C", "", "category", "", "notifyCode", "notifyTitle", "notifyContent", "G", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "snoreTitle", "snoreContent", "Lcom/heytap/health/insight/signs/InsightRepository$e;", "devSnoreData", "S", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/heytap/health/insight/signs/InsightRepository$e;Lkotlin/jvm/functions/Function0;)V", "scoreTitle", "scoreContent", "Lcom/heytap/health/insight/signs/InsightRepository$b;", "devScoreData", "K", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/heytap/health/insight/signs/InsightRepository$b;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/protocol/insight/Insight$InsightData;", "t", "(IZLcom/heytap/health/health/insight/DevSignsData;)Lcom/heytap/health/protocol/insight/Insight$InsightData;", "totalDays", "x", "(I)I", "z", "(Lcom/heytap/health/health/insight/DevSignsData;)Z", "dataType", "", "valueList", "isBaseLine", "X", "(ILjava/util/List;Z)Ljava/util/List;", "u", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/heytap/health/insight/signs/InsightRepository$e;)Lcom/heytap/health/protocol/insight/Insight$InsightData;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/heytap/health/insight/signs/InsightRepository$b;)Lcom/heytap/health/protocol/insight/Insight$InsightData;", "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "buildMessageEvent", "onObtainResult", "onSendCommonNotify", "v", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "B", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "y", "()Z", "", ExifInterface.LONGITUDE_WEST, "(J)I", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/oplus/aiunit/vision/s8a;", "b", "Lcom/oplus/aiunit/vision/s8a;", "dataChecker", "Lcom/oplus/aiunit/vision/fba;", "c", "Lkotlin/Lazy;", "w", "()Lcom/oplus/aiunit/vision/fba;", "notifyLimit", "d", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightDeviceApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightDeviceApi.kt\ncom/heytap/health/insight/device/InsightDeviceApi\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,482:1\n46#2,4:483\n1563#3:487\n1634#3,2:488\n1563#3:490\n1634#3,3:491\n1636#3:494\n1563#3:495\n1634#3,3:496\n1563#3:499\n1634#3,3:500\n1563#3:503\n1634#3,3:504\n1563#3:507\n1634#3,3:508\n1563#3:511\n1634#3,3:512\n38#4,5:515\n*S KotlinDebug\n*F\n+ 1 InsightDeviceApi.kt\ncom/heytap/health/insight/device/InsightDeviceApi\n*L\n69#1:483,4\n147#1:487\n147#1:488,2\n171#1:490\n171#1:491,3\n147#1:494\n273#1:495\n273#1:496,3\n276#1:499\n276#1:500,3\n279#1:503\n279#1:504,3\n323#1:507\n323#1:508,3\n386#1:511\n386#1:512,3\n474#1:515,5\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightDeviceApi {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final s8a dataChecker = new s8a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy notifyLimit = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q9a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDeviceApi.A();
        }
    });

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 InsightDeviceApi.kt\ncom/heytap/health/insight/device/InsightDeviceApi\n*L\n1#1,48:1\n70#2,3:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("InsightDeviceApi", "exceptionHandler:" + exception.getMessage());
            f2b.c("InsightDeviceApi", "exceptionHandler:" + ExceptionsKt.stackTraceToString(exception));
        }
    }

    public static final fba A() {
        return new fba();
    }

    public static final MessageEvent D(InsightDeviceApi insightDeviceApi, boolean z, DevSignsData devSignsData, CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MessageEvent(5, 135, insightDeviceApi.t(NotifyCategoryId.CROSS_ANALYSIS.getCategory(), z, devSignsData).toByteArray());
    }

    public static final Unit E(boolean z, DevSignsData devSignsData, Function0 function0, int i) {
        f2b.o("InsightDeviceApi", "sendCrossAnalysis result:" + i);
        if (i == 100000) {
            if (z) {
                TrackUtil.a.d(TrackUtil.NotifySource.NET, devSignsData.getCode());
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(boolean z, InsightDeviceApi insightDeviceApi, DevSignsData devSignsData, Function0 function0) {
        f2b.o("InsightDeviceApi", "sendCrossAnalysis showNotify:" + z);
        if (z) {
            insightDeviceApi.B(devSignsData.getCode(), devSignsData.getDeviceTitle(), devSignsData.getDeviceContent(), function0);
        }
        return Unit.INSTANCE;
    }

    public static final MessageEvent H(String str, InsightDeviceApi insightDeviceApi, int i, String str2, String str3, CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MessageEvent(5, 135, Insight$InsightData.newBuilder().setCode(str).setTimestamp(insightDeviceApi.W(System.currentTimeMillis())).setCategory(i).setTitle(str2).setContent(str3).setShowNotify(true).setExtra("").build().toByteArray());
    }

    public static final Unit I(String str, Function0 function0, int i, int i2) {
        f2b.o("InsightDeviceApi", "sendNotify " + str + ", result:" + i2);
        if (i2 == 100000) {
            if (function0 != null) {
                function0.invoke();
            }
            if (i == NotifyCategoryId.SINGLE_DIMEN.getCategory()) {
                TrackUtil.a.d(TrackUtil.NotifySource.LOCAL, str);
            } else {
                TrackUtil.a.d(TrackUtil.NotifySource.NET, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit J(InsightDeviceApi insightDeviceApi, String str, String str2, String str3, Function0 function0) {
        f2b.o("InsightDeviceApi", "send Notify sendUnsupportDeviceNotify");
        insightDeviceApi.B(str, str2, str3, function0);
        return Unit.INSTANCE;
    }

    public static final MessageEvent L(InsightDeviceApi insightDeviceApi, String str, boolean z, String str2, String str3, InsightRepository.DevScoreData bVar, CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MessageEvent(5, 135, insightDeviceApi.s(str, z, str2, str3, bVar).toByteArray());
    }

    public static final Unit M(boolean z, String str, Function0 function0, int i) {
        f2b.o("InsightDeviceApi", "sendSnoreData result:" + i);
        if (i == 100000) {
            if (z) {
                TrackUtil.a.d(TrackUtil.NotifySource.LOCAL, str);
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit N(boolean z, InsightDeviceApi insightDeviceApi, String str, String str2, String str3, Function0 function0) {
        f2b.o("InsightDeviceApi", "sendScoreData showNotify:" + z);
        if (z) {
            insightDeviceApi.B(str, str2, str3, function0);
        }
        return Unit.INSTANCE;
    }

    public static final MessageEvent P(InsightDeviceApi insightDeviceApi, boolean z, DevSignsData devSignsData, CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Insight$InsightData insight$InsightDataT = insightDeviceApi.t(NotifyCategoryId.SIGNS.getCategory(), z, devSignsData);
        MessageEvent messageEvent = new MessageEvent(5, 135, insight$InsightDataT.toByteArray());
        f2b.o("InsightDeviceApi", "sendSignsData byteSize:" + insight$InsightDataT.toByteArray().length);
        return messageEvent;
    }

    public static final Unit Q(boolean z, DevSignsData devSignsData, Function0 function0, int i) {
        f2b.o("InsightDeviceApi", "sendSignsData result:" + i);
        if (i == 100000) {
            if (z) {
                TrackUtil.a.d(TrackUtil.NotifySource.NET, devSignsData.getCode());
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(boolean z, InsightDeviceApi insightDeviceApi, DevSignsData devSignsData, Function0 function0) {
        f2b.o("InsightDeviceApi", "sendSignsData showNotify:" + z);
        if (z) {
            insightDeviceApi.B(devSignsData.getCode(), devSignsData.getDeviceTitle(), devSignsData.getDeviceContent(), function0);
        }
        return Unit.INSTANCE;
    }

    public static final MessageEvent T(InsightDeviceApi insightDeviceApi, String str, boolean z, String str2, String str3, InsightRepository.DevSnoreData eVar, CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MessageEvent(5, 135, insightDeviceApi.u(str, z, str2, str3, eVar).toByteArray());
    }

    public static final Unit U(Function0 function0, int i) {
        f2b.o("InsightDeviceApi", "sendSnoreData result:" + i);
        if (i == 100000 && function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit V(boolean z, InsightDeviceApi insightDeviceApi, String str, String str2, String str3, Function0 function0) {
        f2b.o("InsightDeviceApi", "sendSnoreData showNotify:" + z);
        if (z) {
            insightDeviceApi.B(str, str2, str3, function0);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List Y(InsightDeviceApi insightDeviceApi, int i, List list, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return insightDeviceApi.X(i, list, z);
    }

    public final void B(String notifyCode, String title, String content, Function0<Unit> onSuccess) {
    }

    public final void C(final boolean showNotify, @NotNull final DevSignsData devSignsData, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.o("InsightDeviceApi", "sendCrossAnalysis " + devSignsData + ", showNotify:" + showNotify);
        if (lo4.managerApi.getCurrentConnectId() == null) {
            f2b.o("InsightDeviceApi", "sendCrossAnalysis device not connect");
        } else {
            v(new Function1() { // from class: com.oplus.aiunit.vision.f9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.D(this.i, showNotify, devSignsData, (CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.g9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.E(showNotify, devSignsData, onSuccess, ((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.h9a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InsightDeviceApi.F(showNotify, this, devSignsData, onSuccess);
                }
            });
        }
    }

    public final void G(final int category, @NotNull final String notifyCode, @NotNull final String notifyTitle, @NotNull final String notifyContent, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(notifyCode, "notifyCode");
        Intrinsics.checkNotNullParameter(notifyTitle, "notifyTitle");
        Intrinsics.checkNotNullParameter(notifyContent, "notifyContent");
        f2b.o("InsightDeviceApi", "sendNotify code:" + notifyCode);
        v(new Function1() { // from class: com.oplus.aiunit.vision.n9a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightDeviceApi.H(notifyCode, this, category, notifyTitle, notifyContent, (CoroutineScope) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.o9a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightDeviceApi.I(notifyCode, onSuccess, category, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.p9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightDeviceApi.J(this.i, notifyCode, notifyTitle, notifyContent, onSuccess);
            }
        });
    }

    public final void K(@NotNull final String notifyCode, final boolean showNotify, @NotNull final String scoreTitle, @NotNull final String scoreContent, @NotNull final InsightRepository.DevScoreData devScoreData, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(notifyCode, "notifyCode");
        Intrinsics.checkNotNullParameter(scoreTitle, "scoreTitle");
        Intrinsics.checkNotNullParameter(scoreContent, "scoreContent");
        Intrinsics.checkNotNullParameter(devScoreData, "devScoreData");
        f2b.o("InsightDeviceApi", "sendScoreData " + devScoreData);
        if (lo4.managerApi.getCurrentConnectId() == null) {
            f2b.o("InsightDeviceApi", "sendScoreData device not connect");
        } else {
            v(new Function1() { // from class: com.oplus.aiunit.vision.k9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.L(this.i, notifyCode, showNotify, scoreTitle, scoreContent, devScoreData, (CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.l9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.M(showNotify, notifyCode, onSuccess, ((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.m9a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InsightDeviceApi.N(showNotify, this, notifyCode, scoreTitle, scoreContent, onSuccess);
                }
            });
        }
    }

    public final void O(final boolean showNotify, @NotNull final DevSignsData devSignsData, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.o("InsightDeviceApi", "sendSignsData " + devSignsData + ",showNotify:" + showNotify);
        if (lo4.managerApi.getCurrentConnectId() == null) {
            f2b.o("InsightDeviceApi", "sendSignsData device not connect");
        } else {
            v(new Function1() { // from class: com.oplus.aiunit.vision.c9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.P(this.i, showNotify, devSignsData, (CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.d9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.Q(showNotify, devSignsData, onSuccess, ((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.e9a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InsightDeviceApi.R(showNotify, this, devSignsData, onSuccess);
                }
            });
        }
    }

    public final void S(@NotNull final String notifyCode, final boolean showNotify, @NotNull final String snoreTitle, @NotNull final String snoreContent, @NotNull final InsightRepository.DevSnoreData devSnoreData, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(notifyCode, "notifyCode");
        Intrinsics.checkNotNullParameter(snoreTitle, "snoreTitle");
        Intrinsics.checkNotNullParameter(snoreContent, "snoreContent");
        Intrinsics.checkNotNullParameter(devSnoreData, "devSnoreData");
        f2b.c("InsightDeviceApi", "sendSnoreData " + devSnoreData);
        if (lo4.managerApi.getCurrentConnectId() == null) {
            f2b.o("InsightDeviceApi", "sendSnoreData device not connect");
        } else {
            v(new Function1() { // from class: com.oplus.aiunit.vision.b9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.T(this.i, notifyCode, showNotify, snoreTitle, snoreContent, devSnoreData, (CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.i9a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightDeviceApi.U(onSuccess, ((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.j9a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InsightDeviceApi.V(showNotify, this, notifyCode, snoreTitle, snoreContent, onSuccess);
                }
            });
        }
    }

    public final int W(long j) {
        return (int) (j / 1000);
    }

    public final List<Integer> X(int dataType, List<String> valueList, boolean isBaseLine) {
        Object objE = this.dataChecker.e(dataType, isBaseLine);
        if (Intrinsics.areEqual(objE, IntCompanionObject.INSTANCE)) {
            List<String> list = valueList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            return arrayList;
        }
        if (Intrinsics.areEqual(objE, FloatCompanionObject.INSTANCE)) {
            List<String> list2 = valueList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf((int) (Float.parseFloat((String) it2.next()) * 100)));
            }
            return arrayList2;
        }
        if (Intrinsics.areEqual(objE, LongCompanionObject.INSTANCE)) {
            List<String> list3 = valueList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Integer.valueOf(W(Long.parseLong((String) it3.next()))));
            }
            return arrayList3;
        }
        f2b.g("InsightDeviceApi", "transferValueListToInt valueType error:" + dataType + Consistents.SPLIT_DOS + isBaseLine + Consistents.SPLIT_DOS + valueList);
        return CollectionsKt.emptyList();
    }

    public final Insight$InsightData s(String notifyCode, boolean showNotify, String scoreTitle, String scoreContent, InsightRepository.DevScoreData devScoreData) {
        List<InsightRepository.DevSingleScore> listC = devScoreData.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (InsightRepository.DevSingleScore cVar : listC) {
            arrayList.add(Insight$ScoreResult.newBuilder().setScore(cVar.getScore()).setTimestamp(W(cVar.getTime())).build());
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        Insight$InsightData insight$InsightDataBuild = Insight$InsightData.newBuilder().setCode(notifyCode).setTimestamp(W(System.currentTimeMillis())).setCategory(NotifyCategoryId.SINGLE_DIMEN.getCategory()).setTitle(scoreTitle).setContent(scoreContent).setShowNotify(showNotify).setExtra("").setScoreAnalysis(Insight$ScoreAnalysis.newBuilder().setTimestamp(W(z45.x(localDateNow))).setCurAvgScore(devScoreData.getAfterAvgScore()).setLastAvgScore(devScoreData.getBeforeAvgScore()).addAllDetails(arrayList).build()).build();
        Intrinsics.checkNotNullExpressionValue(insight$InsightDataBuild, "build(...)");
        return insight$InsightDataBuild;
    }

    public final Insight$InsightData t(int category, boolean showNotify, DevSignsData devSignsData) {
        List<DevSingleSigns> details = devSignsData.getSignsDataContent().getDetails();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(details, 10));
        for (DevSingleSigns devSingleSigns : details) {
            int iX = (Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.SIGNS_CODE_FEVER_UN_BASE.getKey()) && devSingleSigns.getSignsDataType() == DataType.WRIST_TEMPER.getType()) ? this.x(devSingleSigns.getTotalBaseLineDays()) : devSingleSigns.getCurBaseLineDays();
            f2b.o("InsightDeviceApi", "buildSignsData:" + devSignsData.getCode() + Consistents.SPLIT_DOS + devSingleSigns.getSignsDataType());
            InsightDeviceApi insightDeviceApi = this;
            Insight$SignsData.Builder builderAddAllBaselines = Insight$SignsData.newBuilder().setType(devSingleSigns.getSignsDataType()).setLegend(devSingleSigns.getDeviceLegend()).addAllValues(Y(insightDeviceApi, devSingleSigns.getSignsDataType(), devSingleSigns.getValueList(), false, 4, null)).addAllBaselines(insightDeviceApi.X(devSingleSigns.getSignsDataType(), devSingleSigns.getBaseLines(), true));
            List<String> timeList = devSignsData.getSignsDataContent().getTimeList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(timeList, 10));
            Iterator<T> it = timeList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(insightDeviceApi.W(Long.parseLong((String) it.next()))));
            }
            arrayList.add(builderAddAllBaselines.addAllTimeList(arrayList2).addAllSafeUpperLimit(Y(insightDeviceApi, devSingleSigns.getSignsDataType(), devSingleSigns.getSafeUpperLimits(), false, 4, null)).addAllSafeLowerLimit(Y(insightDeviceApi, devSingleSigns.getSignsDataType(), devSingleSigns.getSafeLowerLimit(), false, 4, null)).setTotalDays(devSingleSigns.getTotalBaseLineDays()).setCurrentDays(iX).build());
            this = insightDeviceApi;
        }
        InsightDeviceApi insightDeviceApi2 = this;
        Insight$InsightData insight$InsightDataBuild = Insight$InsightData.newBuilder().setCode(insightDeviceApi2.z(devSignsData) ? InsightNetConstant.SIGNS_CODE_FEVER_HEALTH.getKey() : devSignsData.getCode()).setTimestamp(insightDeviceApi2.W(System.currentTimeMillis())).setCategory(category).setTitle(devSignsData.getDeviceTitle()).setContent(devSignsData.getDeviceContent()).setShowNotify(showNotify).setExtra("").setTemperatureAnalysis(Insight$MultipleSignsAnalysis.newBuilder().setTimestamp(insightDeviceApi2.W(devSignsData.getUpdateTime())).setType(devSignsData.getSignsType()).setStatus(insightDeviceApi2.z(devSignsData) ? 5 : devSignsData.getStatus()).addAllDetails(arrayList).build()).build();
        Intrinsics.checkNotNullExpressionValue(insight$InsightDataBuild, "build(...)");
        return insight$InsightDataBuild;
    }

    public final Insight$InsightData u(String notifyCode, boolean showNotify, String snoreTitle, String snoreContent, InsightRepository.DevSnoreData devSnoreData) {
        List<InsightRepository.DevSingleSnore> listA = devSnoreData.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (InsightRepository.DevSingleSnore dVar : listA) {
            arrayList.add(Insight$SnoreResult.newBuilder().setTimestamp(W(dVar.getTime())).setLevel(dVar.getSnoreLevel()).build());
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        Insight$InsightData insight$InsightDataBuild = Insight$InsightData.newBuilder().setCode(notifyCode).setTimestamp(W(System.currentTimeMillis())).setCategory(NotifyCategoryId.SINGLE_DIMEN.getCategory()).setTitle(snoreTitle).setContent(snoreContent).setShowNotify(showNotify).setExtra("").setOsaAnalysis(Insight$SnoreAnalysis.newBuilder().setTimestamp(W(z45.x(localDateNow))).addAllDetails(arrayList).setTotalOsaResult(devSnoreData.getSnoreEvaResult()).build()).build();
        Intrinsics.checkNotNullExpressionValue(insight$InsightDataBuild, "build(...)");
        return insight$InsightDataBuild;
    }

    public final void v(Function1<? super CoroutineScope, ? extends MessageEvent> buildMessageEvent, Function1<? super Integer, Unit> onObtainResult, Function0<Unit> onSendCommonNotify) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new InsightDeviceApi$commonSendDeviceFun$1(this, buildMessageEvent, onObtainResult, onSendCommonNotify, null), 2, null);
    }

    public final fba w() {
        return (fba) this.notifyLimit.getValue();
    }

    public final int x(int totalDays) {
        int i = ((IDataSyncService) u1.c().g(IDataSyncService.class)).i(lo4.managerApi.getCurrActiveMac());
        f2b.o("InsightDeviceApi", "getWristCurDays:" + i);
        return totalDays - i;
    }

    public final boolean y() {
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        boolean zP = g8a.a(currActiveMac).p();
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(currActiveMac);
        boolean zIsConnectBLE = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.isConnectBLE() : false;
        Object objA = g8a.a(currActiveMac);
        if (objA instanceof uv5) {
            return zP && (!zIsConnectBLE || ((uv5) objA).N7());
        }
        throw new RuntimeException(objA + " not is " + uv5.class.getCanonicalName());
    }

    public final boolean z(DevSignsData devSignsData) {
        if (!g8a.a(lo4.managerApi.getCurrActiveMac()).y1()) {
            return false;
        }
        boolean zK = this.dataChecker.k(devSignsData);
        f2b.o("InsightDeviceApi", "needAdjustFeverEnd " + zK + ", signsType:" + devSignsData.getCode());
        return zK;
    }
}
