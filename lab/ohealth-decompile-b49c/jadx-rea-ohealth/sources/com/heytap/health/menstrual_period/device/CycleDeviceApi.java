package com.heytap.health.menstrual_period.device;

import android.util.Base64;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual.data.SentCycleDataInfo;
import com.heytap.health.menstrual.inter.MenstrualAlarmService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.datahandler.PeriodDataHandler;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.device.a;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.heytap.health.menstrual_period.viewmodel.SymptomRepository;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodDataResponse;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Cycle;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleSetting;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$DelCycle;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$OvulationDataV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Period;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PeriodV2;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.ak4;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.tn4;
import com.oplus.aiunit.vision.ttb;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zzd;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000e\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00042\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b'\u0010(J$\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0082@¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b0\u0010(J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u001e\u00107\u001a\u00020)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0082@¢\u0006\u0004\b7\u00108J\u001e\u0010:\u001a\u00020)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020904H\u0082@¢\u0006\u0004\b:\u00108J\u001e\u0010<\u001a\u00020\u00042\f\u00106\u001a\b\u0012\u0004\u0012\u00020;04H\u0082@¢\u0006\u0004\b<\u00108J\u001e\u0010>\u001a\u00020\u00042\f\u00106\u001a\b\u0012\u0004\u0012\u00020=04H\u0082@¢\u0006\u0004\b>\u00108J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020504H\u0082@¢\u0006\u0004\b?\u0010(J\u001f\u0010E\u001a\u00020D2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bI\u0010\u001cJ\u000f\u0010J\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010\u001cR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010M\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010M\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010M\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010M\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "", "<init>", "()V", "", "g0", "i0", "m0", "U", "l0", "e0", "Lkotlin/Function1;", "", "onStatusBack", "L", "(Lkotlin/jvm/functions/Function1;)V", "status", "Landroidx/compose/runtime/MutableState;", "state", "onSuccess", "a0", "(ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;)V", "onComplete", "X", "sendToDevice", "n0", "(Z)V", "R", "()Z", "c0", "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", ExifInterface.LONGITUDE_EAST, "()Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "J", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "I", "()Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdConfiguration.KEY_CONTENT_ID, "", "data", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "h0", "(I[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f0", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleSetting;", "w", "()Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleSetting;", "", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Cycle;", "deviceCycleList", "P", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleV2;", "Q", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$DelCycle;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$PeriodV2;", "B", ExifInterface.LONGITUDE_WEST, "Lcom/oplus/aiunit/vision/xh4;", "cycle", "Lcom/oplus/aiunit/vision/rbe;", TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Period;", "C", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/rbe;)Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Period;", "D", "(Lcom/oplus/aiunit/vision/rbe;)Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$PeriodV2;", ExifInterface.GPS_DIRECTION_TRUE, "S", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "G", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "cycleRepository", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "b", UserInfo.SEX_OTHER, "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "symptomRepository", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "c", "H", "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "cycleSettingRepository", "Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "d", "K", "()Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "periodDataHandler", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "e", UserInfo.SEX_FEMALE, "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "Lcom/heytap/health/menstrual_period/device/SymptomDeviceApi;", "f", "N", "()Lcom/heytap/health/menstrual_period/device/SymptomDeviceApi;", "symptomDeviceApi", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "g", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", CmcdData.STREAMING_FORMAT_HLS, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleDeviceApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleDeviceApi.kt\ncom/heytap/health/menstrual_period/device/CycleDeviceApi\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,658:1\n46#2,4:659\n1869#3,2:663\n1563#3:665\n1634#3,2:666\n774#3:668\n865#3,2:669\n1869#3,2:671\n1636#3:673\n1869#3:674\n1869#3,2:675\n1870#3:677\n1869#3:678\n1869#3,2:679\n1870#3:681\n1999#3,14:682\n1563#3:696\n1634#3,2:697\n774#3:699\n865#3,2:700\n1869#3,2:702\n1636#3:704\n*S KotlinDebug\n*F\n+ 1 CycleDeviceApi.kt\ncom/heytap/health/menstrual_period/device/CycleDeviceApi\n*L\n127#1:659,4\n195#1:663,2\n315#1:665\n315#1:666,2\n331#1:668\n331#1:669,2\n332#1:671,2\n315#1:673\n442#1:674\n443#1:675,2\n442#1:677\n464#1:678\n465#1:679,2\n464#1:681\n478#1:682,14\n515#1:696\n515#1:697,2\n519#1:699\n519#1:700,2\n520#1:702,2\n515#1:704\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @NotNull
    public static final MutableLiveData<Boolean> j = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<Boolean> k = new MutableLiveData<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.y();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.k0();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleSettingRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.z();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy periodDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.V();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.x();
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDeviceApi.j0(this.i);
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/menstrual_period/device/CycleDeviceApi$a;", "", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "cycleChangeLiveData", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/lifecycle/MutableLiveData;", "symptomChangeLiveData", "b", "", "TAG", "Ljava/lang/String;", "", "SEND_SUCCESS", "I", "SERVICE_ID", "CMD_SETTING_SEND", "CMD_CYCLE_ASK", "CMD_CYCLE_SEND", "REQUEST_SUCCESS", "REQUEST_FAIL", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.device.CycleDeviceApi$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MutableLiveData<Boolean> a() {
            return CycleDeviceApi.j;
        }

        @NotNull
        public final MutableLiveData<Boolean> b() {
            return CycleDeviceApi.k;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 CycleDeviceApi.kt\ncom/heytap/health/menstrual_period/device/CycleDeviceApi\n*L\n1#1,48:1\n128#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("CycleDeviceApi", "exceptionHandler:" + exception.getMessage());
        }
    }

    public static final void M(Function1 function1, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
    }

    public static final PeriodDataHandler V() {
        return new PeriodDataHandler();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Y(CycleDeviceApi cycleDeviceApi, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = null;
        }
        cycleDeviceApi.X(function1);
    }

    public static final void Z(Function1 function1, Boolean bool) {
        f2b.o("CycleDeviceApi", "resetRemindSwitchToDefault success:" + bool);
        if (function1 != null) {
            Intrinsics.checkNotNull(bool);
            function1.invoke(bool);
        }
    }

    public static final void b0(Function1 function1, MutableState mutableState, boolean z, Boolean bool) {
        f2b.o("CycleDeviceApi", "saveRemindSwitchStatus success:" + bool);
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
        if (!bool.booleanValue()) {
            z = !z;
        }
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final void d0(String str, kjc.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice result :" + result.b());
        if (!result.d()) {
            f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice fail, codeDesc=" + result.b());
            return;
        }
        try {
            MessageEvent messageEventC = result.c();
            if (messageEventC == null) {
                f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice respMsg is null");
                return;
            }
            MenstrualCycle$ClearCyclePeriodDataResponse from = MenstrualCycle$ClearCyclePeriodDataResponse.parseFrom(messageEventC.getData());
            f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice response code=" + from.getCode());
            if (from.getCode() == 100000) {
                r0c.Z(str, true);
                f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice success, save sent success=true");
            }
        } catch (Exception e) {
            f2b.o("CycleDeviceApi", "parseFrom ClearPeriodDataToDevice error :" + e.getMessage());
        }
    }

    public static final SymptomDeviceApi j0(CycleDeviceApi cycleDeviceApi) {
        return new SymptomDeviceApi(cycleDeviceApi.O(), cycleDeviceApi.G(), cycleDeviceApi.F());
    }

    public static final SymptomRepository k0() {
        return new SymptomRepository();
    }

    public static /* synthetic */ void o0(CycleDeviceApi cycleDeviceApi, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        cycleDeviceApi.n0(z);
    }

    public static final Unit v() {
        f2b.g("CycleDeviceApi", "askDeviceCycleData result null");
        return Unit.INSTANCE;
    }

    public static final CycleDataHandler x() {
        return new CycleDataHandler();
    }

    public static final CycleRepository y() {
        return new CycleRepository();
    }

    public static final CycleNetRepository z() {
        return new CycleNetRepository();
    }

    public final Object A(List<MenstrualCycle$DelCycle> list, Continuation<? super Unit> continuation) {
        f2b.o("CycleDeviceApi", "deleteDevicePeriods");
        Object objQ = G().q(list, lo4.managerApi.getCurrActiveMac(), continuation);
        return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
    }

    public final Object B(List<MenstrualCycle$PeriodV2> list, Continuation<? super Unit> continuation) {
        f2b.o("CycleDeviceApi", "deleteDevicePeriods");
        Object objR = G().r(list, lo4.managerApi.getCurrActiveMac(), continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    public final MenstrualCycle$Period C(Cycle cycle, Period period) {
        MenstrualCycle$Period menstrualCycle$PeriodBuild = MenstrualCycle$Period.newBuilder().setStartDayOffset(y45.e(cycle.getStartDate(), period.getStartDate()) - 1).setDurationDays(y45.e(period.getStartDate(), period.getEndDate())).setPeriodModifiedTime(ak4.a(period.getModifiedTime())).setPeriodCloseType(K().j(period.getCloseStatus())).build();
        Intrinsics.checkNotNullExpressionValue(menstrualCycle$PeriodBuild, "build(...)");
        return menstrualCycle$PeriodBuild;
    }

    public final MenstrualCycle$PeriodV2 D(Period period) {
        MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2Build = MenstrualCycle$PeriodV2.newBuilder().setPeriodStartDay(ak4.a(period.getStartDate())).setPeriodEndDay(ak4.a(period.getEndDate())).setPeriodModifiedTime(ak4.a(period.getModifiedTime())).setPeriodCloseType(K().j(period.getCloseStatus())).build();
        Intrinsics.checkNotNullExpressionValue(menstrualCycle$PeriodV2Build, "build(...)");
        return menstrualCycle$PeriodV2Build;
    }

    public final MenstrualAlarmService E() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualAlarmService").navigation();
        MenstrualAlarmService menstrualAlarmService = objNavigation instanceof MenstrualAlarmService ? (MenstrualAlarmService) objNavigation : null;
        if (menstrualAlarmService == null) {
            f2b.g("CycleDeviceApi", "getAlarmService navigation returned null");
        }
        return menstrualAlarmService;
    }

    public final CycleDataHandler F() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    public final CycleRepository G() {
        return (CycleRepository) this.cycleRepository.getValue();
    }

    public final CycleNetRepository H() {
        return (CycleNetRepository) this.cycleSettingRepository.getValue();
    }

    public final IDeviceSettingService I() {
        Object objG = u1.c().g(IDeviceSettingService.class);
        IDeviceSettingService iDeviceSettingService = objG instanceof IDeviceSettingService ? (IDeviceSettingService) objG : null;
        if (iDeviceSettingService == null) {
            f2b.g("CycleDeviceApi", "getDeviceSettingService navigation returned null");
        }
        return iDeviceSettingService;
    }

    public final MenstrualService J() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        MenstrualService menstrualService = objNavigation instanceof MenstrualService ? (MenstrualService) objNavigation : null;
        if (menstrualService == null) {
            f2b.g("CycleDeviceApi", "getMenstrualService navigation returned null");
        }
        return menstrualService;
    }

    public final PeriodDataHandler K() {
        return (PeriodDataHandler) this.periodDataHandler.getValue();
    }

    public final void L(@NotNull final Function1<? super Boolean, Unit> onStatusBack) {
        Intrinsics.checkNotNullParameter(onStatusBack, "onStatusBack");
        IDeviceSettingService iDeviceSettingServiceI = I();
        if (iDeviceSettingServiceI != null) {
            iDeviceSettingServiceI.B2(new ci3() { // from class: com.oplus.aiunit.vision.zj4
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    CycleDeviceApi.M(onStatusBack, (Boolean) obj);
                }
            });
        } else {
            f2b.g("CycleDeviceApi", "getRemindSwitchStatus skip, deviceSettingService is null");
            onStatusBack.invoke(Boolean.FALSE);
        }
    }

    public final SymptomDeviceApi N() {
        return (SymptomDeviceApi) this.symptomDeviceApi.getValue();
    }

    public final SymptomRepository O() {
        return (SymptomRepository) this.symptomRepository.getValue();
    }

    public final Object P(List<MenstrualCycle$Cycle> list, Continuation<? super Integer> continuation) {
        ArrayList arrayList = new ArrayList();
        for (MenstrualCycle$Cycle menstrualCycle$Cycle : list) {
            List<MenstrualCycle$Period> cyclePeriodList = menstrualCycle$Cycle.getCyclePeriodList();
            Intrinsics.checkNotNullExpressionValue(cyclePeriodList, "getCyclePeriodList(...)");
            for (MenstrualCycle$Period menstrualCycle$Period : cyclePeriodList) {
                LocalDate localDateT = y45.t(ak4.b(menstrualCycle$Cycle.getCycleStartDate()), menstrualCycle$Period.getStartDayOffset());
                Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
                long jE = y45.E(localDateT, null, 1, null);
                LocalDate localDateT2 = y45.t(jE, menstrualCycle$Period.getDurationDays() - 1);
                Intrinsics.checkNotNullExpressionValue(localDateT2, "plusDays(...)");
                arrayList.add(new Period(jE, y45.E(localDateT2, null, 1, null), ak4.b(menstrualCycle$Period.getPeriodModifiedTime()), K().k(menstrualCycle$Period.getPeriodCloseType()), null, 16, null));
            }
        }
        return G().z(arrayList, lo4.managerApi.getCurrActiveMac(), continuation);
    }

    public final Object Q(List<MenstrualCycle$CycleV2> list, Continuation<? super Integer> continuation) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        List<MenstrualCycle$CycleV2> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<MenstrualCycle$PeriodV2> cyclePeriodList = ((MenstrualCycle$CycleV2) it.next()).getCyclePeriodList();
            Intrinsics.checkNotNullExpressionValue(cyclePeriodList, "getCyclePeriodList(...)");
            for (MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2 : cyclePeriodList) {
                arrayList.add(new Period(ak4.b(menstrualCycle$PeriodV2.getPeriodStartDay()), ak4.b(menstrualCycle$PeriodV2.getPeriodEndDay()), ak4.b(menstrualCycle$PeriodV2.getPeriodModifiedTime()), K().k(menstrualCycle$PeriodV2.getPeriodCloseType()), null, 16, null));
            }
        }
        if (!list.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    int cycleStartDate = ((MenstrualCycle$CycleV2) next).getCycleStartDate();
                    do {
                        Object next2 = it2.next();
                        int cycleStartDate2 = ((MenstrualCycle$CycleV2) next2).getCycleStartDate();
                        if (cycleStartDate < cycleStartDate2) {
                            next = next2;
                            cycleStartDate = cycleStartDate2;
                        }
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            MenstrualCycle$CycleV2 menstrualCycle$CycleV2 = (MenstrualCycle$CycleV2) obj;
            boolean z = false;
            if (menstrualCycle$CycleV2 != null && (!menstrualCycle$CycleV2.hasOvulation() || menstrualCycle$CycleV2.getOvulation().getOvulationDay() == 0)) {
                z = true;
            }
            MenstrualService menstrualServiceJ = J();
            if (menstrualServiceJ == null) {
                f2b.g("CycleDeviceApi", "insertDevicePeriodListV2 skip updateLatestCycleNoOvulation, menstrualService is null");
            } else {
                menstrualServiceJ.U3(z);
                f2b.o("CycleDeviceApi", "insertDevicePeriodListV2 latestCycleNoOvulation=" + z);
            }
        }
        return G().z(arrayList, lo4.managerApi.getCurrActiveMac(), continuation);
    }

    public final boolean R() {
        if (!T()) {
            return false;
        }
        boolean zT = jz0.n().t();
        f2b.o("CycleDeviceApi", "isClearPeriodDataBlockedByDeviceDisconnect isConnected=" + zT);
        return !zT;
    }

    public final boolean S() {
        boolean zF3 = ttb.a(lo4.managerApi.getCurrActiveMac()).f3();
        f2b.o("CycleDeviceApi", " isSupportMenstrualAlgor =" + zF3);
        return zF3;
    }

    public final boolean T() {
        return ttb.a(lo4.managerApi.getCurrActiveMac()).X0();
    }

    public final void U() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.f()), null, null, new CycleDeviceApi$notifyCycleChange$1(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W(Continuation<? super List<MenstrualCycle$Cycle>> continuation) {
        CycleDeviceApi$queryAllCycle$1 cycleDeviceApi$queryAllCycle$1;
        if (continuation instanceof CycleDeviceApi$queryAllCycle$1) {
            cycleDeviceApi$queryAllCycle$1 = (CycleDeviceApi$queryAllCycle$1) continuation;
            int i2 = cycleDeviceApi$queryAllCycle$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cycleDeviceApi$queryAllCycle$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cycleDeviceApi$queryAllCycle$1 = new CycleDeviceApi$queryAllCycle$1(this, continuation);
            }
        }
        Object objD = cycleDeviceApi$queryAllCycle$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cycleDeviceApi$queryAllCycle$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            CycleRepository cycleRepositoryG = G();
            cycleDeviceApi$queryAllCycle$1.I$0 = iR;
            cycleDeviceApi$queryAllCycle$1.I$1 = iS;
            cycleDeviceApi$queryAllCycle$1.label = 1;
            objD = cycleRepositoryG.D(iR, iS, cycleDeviceApi$queryAllCycle$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        List<Cycle> listTakeLast = CollectionsKt.takeLast(F().b0((List) objD), 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
        for (Cycle cycle : listTakeLast) {
            MenstrualCycle$Cycle.Builder cycleDurationDays = MenstrualCycle$Cycle.newBuilder().setCycleStartDate(ak4.a(cycle.getStartDate())).setCycleDurationDays(y45.e(cycle.getStartDate(), cycle.getEndDate()));
            List<Period> listE = cycle.e();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listE) {
                if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                cycleDurationDays.addCyclePeriod(C(cycle, (Period) it.next()));
            }
            arrayList.add(cycleDurationDays.build());
        }
        return arrayList;
    }

    public final void X(@Nullable final Function1<? super Boolean, Unit> onComplete) {
        f2b.o("CycleDeviceApi", "resetRemindSwitchToDefault");
        IDeviceSettingService iDeviceSettingServiceI = I();
        if (iDeviceSettingServiceI != null) {
            iDeviceSettingServiceI.L(Boolean.TRUE, new ci3() { // from class: com.oplus.aiunit.vision.yj4
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    CycleDeviceApi.Z(onComplete, (Boolean) obj);
                }
            });
            return;
        }
        f2b.g("CycleDeviceApi", "resetRemindSwitchToDefault skip, deviceSettingService is null");
        if (onComplete != null) {
            onComplete.invoke(Boolean.FALSE);
        }
    }

    public final void a0(final boolean status, @NotNull final MutableState<Boolean> state, @NotNull final Function1<? super Boolean, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        f2b.o("CycleDeviceApi", "saveRemindSwitchStatus");
        IDeviceSettingService iDeviceSettingServiceI = I();
        if (iDeviceSettingServiceI != null) {
            iDeviceSettingServiceI.L(Boolean.valueOf(status), new ci3() { // from class: com.oplus.aiunit.vision.qj4
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    CycleDeviceApi.b0(onSuccess, state, status, (Boolean) obj);
                }
            });
            return;
        }
        f2b.g("CycleDeviceApi", "saveRemindSwitchStatus skip, deviceSettingService is null");
        onSuccess.invoke(Boolean.FALSE);
        state.setValue(Boolean.valueOf(!status));
    }

    public final void c0() {
        if (!jz0.n().t()) {
            f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice fail bt no connect");
            return;
        }
        MenstrualService menstrualServiceJ = J();
        if (menstrualServiceJ == null) {
            f2b.g("CycleDeviceApi", "sendClearPeriodDataToDevice skip, menstrualService is null");
            return;
        }
        long jR = menstrualServiceJ.r();
        if (jR <= 0) {
            f2b.g("CycleDeviceApi", "sendClearPeriodDataToDevice invalid clearDataTimestamp=" + jR);
            return;
        }
        final String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (r0c.g(currActiveMac)) {
            f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice already sent success, skip clearDataTimestamp=" + jR);
            return;
        }
        f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice clearDataTimestamp=" + jR);
        if (!T()) {
            f2b.o("CycleDeviceApi", "sendClearPeriodDataToDevice device not support menstrual func");
        } else {
            jz0.n().A(new MessageEvent(5, 270, MenstrualCycle$ClearCyclePeriodData.newBuilder().setClearDataTimestamps(ak4.a(jR)).build().toByteArray()), 5000, new kjc() { // from class: com.oplus.aiunit.vision.pj4
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    CycleDeviceApi.d0(currActiveMac, aVar);
                }
            });
        }
    }

    public final void e0() {
        f2b.o("CycleDeviceApi", "sendDeviceCycleData");
        if (T()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleDeviceApi$sendDeviceCycleData$1(this, null), 2, null);
        } else {
            f2b.o("CycleDeviceApi", "send device cycle data error device not support");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f0(Continuation<? super Unit> continuation) {
        CycleDeviceApi$sendDeviceCycleDataV2$1 cycleDeviceApi$sendDeviceCycleDataV2$1;
        int i2;
        int i3;
        byte[] byteArray;
        int i4;
        int i5;
        String str;
        MessageEvent messageEvent;
        if (continuation instanceof CycleDeviceApi$sendDeviceCycleDataV2$1) {
            cycleDeviceApi$sendDeviceCycleDataV2$1 = (CycleDeviceApi$sendDeviceCycleDataV2$1) continuation;
            int i6 = cycleDeviceApi$sendDeviceCycleDataV2$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cycleDeviceApi$sendDeviceCycleDataV2$1.label = i6 - Integer.MIN_VALUE;
            } else {
                cycleDeviceApi$sendDeviceCycleDataV2$1 = new CycleDeviceApi$sendDeviceCycleDataV2$1(this, continuation);
            }
        }
        Object objH0 = cycleDeviceApi$sendDeviceCycleDataV2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cycleDeviceApi$sendDeviceCycleDataV2$1.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objH0);
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            CycleRepository cycleRepositoryG = G();
            cycleDeviceApi$sendDeviceCycleDataV2$1.I$0 = iR;
            cycleDeviceApi$sendDeviceCycleDataV2$1.I$1 = iS;
            cycleDeviceApi$sendDeviceCycleDataV2$1.label = 1;
            Object objD = cycleRepositoryG.D(iR, iS, cycleDeviceApi$sendDeviceCycleDataV2$1);
            if (objD != coroutine_suspended) {
                i2 = iS;
                objH0 = objD;
                i3 = iR;
            }
            return coroutine_suspended;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = cycleDeviceApi$sendDeviceCycleDataV2$1.I$1;
            i5 = cycleDeviceApi$sendDeviceCycleDataV2$1.I$0;
            str = (String) cycleDeviceApi$sendDeviceCycleDataV2$1.L$5;
            byteArray = (byte[]) cycleDeviceApi$sendDeviceCycleDataV2$1.L$4;
            ResultKt.throwOnFailure(objH0);
            messageEvent = (MessageEvent) objH0;
            if (messageEvent != null) {
                f2b.o("CycleDeviceApi", "sendDeviceCycleData :" + messageEvent);
                String strEncodeToString = Base64.encodeToString(byteArray, 0);
                Intrinsics.checkNotNull(strEncodeToString);
                r0c.c0(GsonUtil.e(new SentCycleDataInfo(strEncodeToString, str, i5, i4)));
            }
            return Unit.INSTANCE;
        }
        i2 = cycleDeviceApi$sendDeviceCycleDataV2$1.I$1;
        i3 = cycleDeviceApi$sendDeviceCycleDataV2$1.I$0;
        ResultKt.throwOnFailure(objH0);
        List<Cycle> list = (List) objH0;
        List listTakeLast = CollectionsKt.takeLast(F().b0(list), 6);
        ArrayList arrayList = new ArrayList();
        List list2 = listTakeLast;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Cycle cycle = (Cycle) it.next();
            MenstrualCycle$CycleV2.Builder builderNewBuilder = MenstrualCycle$CycleV2.newBuilder();
            if (cycle.getOvulation() != null) {
                zzd ovulation = cycle.getOvulation();
                Intrinsics.checkNotNull(ovulation);
                MenstrualCycle$OvulationDataV2.Builder builderNewBuilder2 = MenstrualCycle$OvulationDataV2.newBuilder();
                builderNewBuilder2.setOvulationStartDay(ak4.a(ovulation.getStartDate()));
                builderNewBuilder2.setOvulationEndDay(ak4.a(ovulation.getEndDate()));
                if (ovulation.getOvulationDay() != null) {
                    Long ovulationDay = ovulation.getOvulationDay();
                    Intrinsics.checkNotNull(ovulationDay);
                    builderNewBuilder2.setOvulationDay(ak4.a(ovulationDay.longValue()));
                    Long ovulationDay2 = ovulation.getOvulationDay();
                    Intrinsics.checkNotNull(ovulationDay2);
                    builderNewBuilder2.setModifiedTime(ak4.a(ovulationDay2.longValue()));
                }
                builderNewBuilder.setOvulation(builderNewBuilder2.build());
            }
            builderNewBuilder.setCycleStartDate(ak4.a(cycle.getStartDate()));
            builderNewBuilder.setCycleEndDate(ak4.a(cycle.getEndDate()));
            List<Period> listE = cycle.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listE) {
                Iterator it2 = it;
                if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                    arrayList3.add(obj);
                }
                it = it2;
            }
            Iterator it3 = it;
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                builderNewBuilder.addCyclePeriod(D((Period) it4.next()));
            }
            MenstrualCycle$CycleV2 menstrualCycle$CycleV2Build = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(menstrualCycle$CycleV2Build, "build(...)");
            arrayList.add(menstrualCycle$CycleV2Build);
            a.Companion c0362a = a.INSTANCE;
            MenstrualCycle$CycleV2 menstrualCycle$CycleV2Build2 = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(menstrualCycle$CycleV2Build2, "build(...)");
            f2b.o("CycleDeviceApi", "sendDeviceCycleData send cycle:" + c0362a.f(menstrualCycle$CycleV2Build2));
            arrayList2.add(Unit.INSTANCE);
            it = it3;
        }
        MenstrualCycle$CycleDataV2 menstrualCycle$CycleDataV2Build = MenstrualCycle$CycleDataV2.newBuilder().addAllCycleList(arrayList).build();
        byteArray = menstrualCycle$CycleDataV2Build.toByteArray();
        String activeNodeId = lo4.managerApi.getActiveNodeId();
        if (activeNodeId == null) {
            activeNodeId = "";
        }
        String str2 = activeNodeId;
        String strK = r0c.k();
        Intrinsics.checkNotNull(strK);
        if (strK.length() > 0) {
            try {
                SentCycleDataInfo sentCycleDataInfo = (SentCycleDataInfo) GsonUtil.a(strK, SentCycleDataInfo.class);
                if (sentCycleDataInfo != null && Arrays.equals(Base64.decode(sentCycleDataInfo.getCycleDataBase64(), 0), byteArray) && Intrinsics.areEqual(sentCycleDataInfo.getMacAddress(), str2) && sentCycleDataInfo.getCycleDays() == i3 && sentCycleDataInfo.getPeriodDays() == i2) {
                    f2b.o("CycleDeviceApi", "sendDeviceCycleDataV2: data is the same as last sent (including mac, cycleDays, periodDays), skip send");
                    return Unit.INSTANCE;
                }
            } catch (Exception e) {
                f2b.g("CycleDeviceApi", "sendDeviceCycleDataV2: decode last sent data error: " + e.getMessage());
            }
        }
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$1 = SpillingKt.nullOutSpilledVariable(listTakeLast);
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$3 = SpillingKt.nullOutSpilledVariable(menstrualCycle$CycleDataV2Build);
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$4 = byteArray;
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$5 = str2;
        cycleDeviceApi$sendDeviceCycleDataV2$1.L$6 = SpillingKt.nullOutSpilledVariable(strK);
        cycleDeviceApi$sendDeviceCycleDataV2$1.I$0 = i3;
        cycleDeviceApi$sendDeviceCycleDataV2$1.I$1 = i2;
        cycleDeviceApi$sendDeviceCycleDataV2$1.label = 2;
        objH0 = h0(130, byteArray, cycleDeviceApi$sendDeviceCycleDataV2$1);
        if (objH0 != coroutine_suspended) {
            i4 = i2;
            i5 = i3;
            str = str2;
            messageEvent = (MessageEvent) objH0;
            if (messageEvent != null) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void g0() {
        f2b.o("CycleDeviceApi", "sendDeviceSettingData， caller:" + jln.a());
        if (T()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleDeviceApi$sendDeviceSettingData$1(this, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h0(int i2, byte[] bArr, Continuation<? super MessageEvent> continuation) {
        CycleDeviceApi$sendMessageEvent$1 cycleDeviceApi$sendMessageEvent$1;
        CycleDeviceApi cycleDeviceApi;
        if (continuation instanceof CycleDeviceApi$sendMessageEvent$1) {
            cycleDeviceApi$sendMessageEvent$1 = (CycleDeviceApi$sendMessageEvent$1) continuation;
            int i3 = cycleDeviceApi$sendMessageEvent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cycleDeviceApi$sendMessageEvent$1.label = i3 - Integer.MIN_VALUE;
                cycleDeviceApi = this;
            } else {
                cycleDeviceApi = this;
                cycleDeviceApi$sendMessageEvent$1 = new CycleDeviceApi$sendMessageEvent$1(cycleDeviceApi, continuation);
            }
        }
        CycleDeviceApi$sendMessageEvent$1 cycleDeviceApi$sendMessageEvent$12 = cycleDeviceApi$sendMessageEvent$1;
        Object objB = cycleDeviceApi$sendMessageEvent$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cycleDeviceApi$sendMessageEvent$12.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objB);
                f2b.o("CycleDeviceApi", "sendMessageEvent " + i2);
                if (!cycleDeviceApi.T()) {
                    f2b.g("CycleDeviceApi", "sendMessageEvent menstrual not support");
                    return null;
                }
                String currActiveMac = lo4.managerApi.getCurrActiveMac();
                MessageEvent messageEvent = new MessageEvent(5, i2, bArr);
                nn4 nn4Var = lo4.devicePrimary.callApi;
                cycleDeviceApi$sendMessageEvent$12.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                cycleDeviceApi$sendMessageEvent$12.L$1 = SpillingKt.nullOutSpilledVariable(currActiveMac);
                cycleDeviceApi$sendMessageEvent$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEvent);
                cycleDeviceApi$sendMessageEvent$12.I$0 = i2;
                cycleDeviceApi$sendMessageEvent$12.label = 1;
                objB = nn4.b(nn4Var, currActiveMac, messageEvent, null, 0L, 0, cycleDeviceApi$sendMessageEvent$12, 28, null);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            return (MessageEvent) objB;
        } catch (DMCallException e) {
            if (Intrinsics.areEqual(e.getErrorCode(), tn4.c.b)) {
                f2b.o("CycleDeviceApi", "send to device get reply time out");
            } else {
                f2b.o("CycleDeviceApi", "send to device BT error");
            }
            return null;
        } catch (Exception unused) {
            f2b.o("CycleDeviceApi", "send to device BT error");
            return null;
        }
    }

    public final void i0() {
        N().E();
    }

    public final void l0() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleDeviceApi$syncAllData$1(this, null), 2, null);
    }

    public final void m0() {
        f2b.o("CycleDeviceApi", "syncCycle , curTimeZone:" + y45.c() + " ,caller:" + jln.a());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleDeviceApi$syncCycle$1(this, null), 2, null);
    }

    public final void n0(boolean sendToDevice) {
        N().F(sendToDevice);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133 A[LOOP:0: B:38:0x012d->B:40:0x0133, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Continuation<? super Unit> continuation) throws InvalidProtocolBufferException {
        CycleDeviceApi$askDeviceCycleData$1 cycleDeviceApi$askDeviceCycleData$1;
        int i2;
        MenstrualCycle$CycleData from;
        MessageEvent messageEvent;
        int i3;
        MenstrualCycle$CycleDataV2 from2;
        MessageEvent messageEvent2;
        List<MenstrualCycle$PeriodV2> delPeriodList;
        int i4;
        List<MenstrualCycle$DelCycle> delCycleList;
        MenstrualAlarmService menstrualAlarmServiceE;
        if (continuation instanceof CycleDeviceApi$askDeviceCycleData$1) {
            cycleDeviceApi$askDeviceCycleData$1 = (CycleDeviceApi$askDeviceCycleData$1) continuation;
            int i5 = cycleDeviceApi$askDeviceCycleData$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cycleDeviceApi$askDeviceCycleData$1.label = i5 - Integer.MIN_VALUE;
            } else {
                cycleDeviceApi$askDeviceCycleData$1 = new CycleDeviceApi$askDeviceCycleData$1(this, continuation);
            }
        }
        Object objH0 = cycleDeviceApi$askDeviceCycleData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = cycleDeviceApi$askDeviceCycleData$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objH0);
            f2b.o("CycleDeviceApi", "askDeviceCycleData");
            cycleDeviceApi$askDeviceCycleData$1.label = 1;
            objH0 = h0(129, null, cycleDeviceApi$askDeviceCycleData$1);
            if (objH0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                int i7 = cycleDeviceApi$askDeviceCycleData$1.I$0;
                MenstrualCycle$CycleDataV2 menstrualCycle$CycleDataV2 = (MenstrualCycle$CycleDataV2) cycleDeviceApi$askDeviceCycleData$1.L$1;
                messageEvent2 = (MessageEvent) cycleDeviceApi$askDeviceCycleData$1.L$0;
                ResultKt.throwOnFailure(objH0);
                i2 = i7;
                from2 = menstrualCycle$CycleDataV2;
                int iIntValue = ((Number) objH0).intValue();
                delPeriodList = from2.getDelPeriodList();
                Intrinsics.checkNotNullExpressionValue(delPeriodList, "getDelPeriodList(...)");
                cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                cycleDeviceApi$askDeviceCycleData$1.L$1 = from2;
                cycleDeviceApi$askDeviceCycleData$1.I$0 = i2;
                cycleDeviceApi$askDeviceCycleData$1.I$1 = iIntValue;
                cycleDeviceApi$askDeviceCycleData$1.label = 3;
                if (B(delPeriodList, cycleDeviceApi$askDeviceCycleData$1) != coroutine_suspended) {
                    i4 = iIntValue;
                    f2b.o("CycleDeviceApi", "CycleData cycleListList from device size = " + from2.getCycleListList().size());
                    List<MenstrualCycle$CycleV2> cycleListList = from2.getCycleListList();
                    Intrinsics.checkNotNullExpressionValue(cycleListList, "getCycleListList(...)");
                    while (r14.hasNext()) {
                    }
                    f2b.o("CycleDeviceApi", "CycleData delCycleList from device size = " + from2.getDelPeriodList().size());
                    int size = from2.getDelPeriodList().size();
                    a.Companion c0362a = a.INSTANCE;
                    List<MenstrualCycle$PeriodV2> delPeriodList2 = from2.getDelPeriodList();
                    Intrinsics.checkNotNullExpressionValue(delPeriodList2, "getDelPeriodList(...)");
                    f2b.c("CycleDeviceApi", "CycleData delCycleList from device size = " + size + "; = " + c0362a.d(delPeriodList2));
                    f2b.o("CycleDeviceApi", "askDeviceCycleData insertResult:" + i4);
                    if (i4 == 1) {
                    }
                    U();
                    menstrualAlarmServiceE = E();
                    if (menstrualAlarmServiceE != null) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = cycleDeviceApi$askDeviceCycleData$1.I$1;
                    ResultKt.throwOnFailure(objH0);
                    f2b.o("CycleDeviceApi", "askDeviceCycleData insertResult:" + i4);
                    if (i4 == 1) {
                        e0();
                    }
                    U();
                    menstrualAlarmServiceE = E();
                    if (menstrualAlarmServiceE != null) {
                        f2b.g("CycleDeviceApi", "askDeviceCycleData skip createAlarm, alarmService is null");
                    } else {
                        menstrualAlarmServiceE.T();
                    }
                    return Unit.INSTANCE;
                }
                i3 = cycleDeviceApi$askDeviceCycleData$1.I$0;
                from = (MenstrualCycle$CycleData) cycleDeviceApi$askDeviceCycleData$1.L$1;
                messageEvent = (MessageEvent) cycleDeviceApi$askDeviceCycleData$1.L$0;
                ResultKt.throwOnFailure(objH0);
                int iIntValue2 = ((Number) objH0).intValue();
                delCycleList = from.getDelCycleList();
                Intrinsics.checkNotNullExpressionValue(delCycleList, "getDelCycleList(...)");
                cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent);
                cycleDeviceApi$askDeviceCycleData$1.L$1 = SpillingKt.nullOutSpilledVariable(from);
                cycleDeviceApi$askDeviceCycleData$1.I$0 = i3;
                cycleDeviceApi$askDeviceCycleData$1.I$1 = iIntValue2;
                cycleDeviceApi$askDeviceCycleData$1.label = 5;
                if (A(delCycleList, cycleDeviceApi$askDeviceCycleData$1) != coroutine_suspended) {
                    i4 = iIntValue2;
                    f2b.o("CycleDeviceApi", "askDeviceCycleData insertResult:" + i4);
                    if (i4 == 1) {
                    }
                    U();
                    menstrualAlarmServiceE = E();
                    if (menstrualAlarmServiceE != null) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            i4 = cycleDeviceApi$askDeviceCycleData$1.I$1;
            from2 = (MenstrualCycle$CycleDataV2) cycleDeviceApi$askDeviceCycleData$1.L$1;
            ResultKt.throwOnFailure(objH0);
            f2b.o("CycleDeviceApi", "CycleData cycleListList from device size = " + from2.getCycleListList().size());
            List<MenstrualCycle$CycleV2> cycleListList2 = from2.getCycleListList();
            Intrinsics.checkNotNullExpressionValue(cycleListList2, "getCycleListList(...)");
            for (MenstrualCycle$CycleV2 menstrualCycle$CycleV2 : cycleListList2) {
                a.Companion c0362a2 = a.INSTANCE;
                Intrinsics.checkNotNull(menstrualCycle$CycleV2);
                f2b.c("CycleDeviceApi", "CycleData cycleListList from device item = " + c0362a2.f(menstrualCycle$CycleV2));
            }
            f2b.o("CycleDeviceApi", "CycleData delCycleList from device size = " + from2.getDelPeriodList().size());
            int size2 = from2.getDelPeriodList().size();
            a.Companion c0362a3 = a.INSTANCE;
            List<MenstrualCycle$PeriodV2> delPeriodList22 = from2.getDelPeriodList();
            Intrinsics.checkNotNullExpressionValue(delPeriodList22, "getDelPeriodList(...)");
            f2b.c("CycleDeviceApi", "CycleData delCycleList from device size = " + size2 + "; = " + c0362a3.d(delPeriodList22));
            f2b.o("CycleDeviceApi", "askDeviceCycleData insertResult:" + i4);
            if (i4 == 1) {
            }
            U();
            menstrualAlarmServiceE = E();
            if (menstrualAlarmServiceE != null) {
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objH0);
        MessageEvent messageEvent3 = (MessageEvent) objH0;
        if (messageEvent3 == null) {
            new Function0() { // from class: com.oplus.aiunit.vision.xj4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CycleDeviceApi.v();
                }
            };
            return Unit.INSTANCE;
        }
        i2 = 0;
        if (S()) {
            from2 = MenstrualCycle$CycleDataV2.parseFrom(messageEvent3.getData());
            f2b.o("CycleDeviceApi", "obtain byteSize:" + messageEvent3.getData().length);
            List<MenstrualCycle$CycleV2> cycleListList3 = from2.getCycleListList();
            Intrinsics.checkNotNullExpressionValue(cycleListList3, "getCycleListList(...)");
            cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent3);
            cycleDeviceApi$askDeviceCycleData$1.L$1 = from2;
            cycleDeviceApi$askDeviceCycleData$1.I$0 = 0;
            cycleDeviceApi$askDeviceCycleData$1.I$1 = 0;
            cycleDeviceApi$askDeviceCycleData$1.label = 2;
            Object objQ = Q(cycleListList3, cycleDeviceApi$askDeviceCycleData$1);
            if (objQ != coroutine_suspended) {
                messageEvent2 = messageEvent3;
                objH0 = objQ;
                int iIntValue3 = ((Number) objH0).intValue();
                delPeriodList = from2.getDelPeriodList();
                Intrinsics.checkNotNullExpressionValue(delPeriodList, "getDelPeriodList(...)");
                cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                cycleDeviceApi$askDeviceCycleData$1.L$1 = from2;
                cycleDeviceApi$askDeviceCycleData$1.I$0 = i2;
                cycleDeviceApi$askDeviceCycleData$1.I$1 = iIntValue3;
                cycleDeviceApi$askDeviceCycleData$1.label = 3;
                if (B(delPeriodList, cycleDeviceApi$askDeviceCycleData$1) != coroutine_suspended) {
                }
            }
        } else {
            from = MenstrualCycle$CycleData.parseFrom(messageEvent3.getData());
            f2b.o("CycleDeviceApi", "obtain byteSize:" + messageEvent3.getData().length);
            f2b.o("CycleDeviceApi", "CycleData cycleListList from device = " + o1e.c(from.getCycleListList()));
            f2b.o("CycleDeviceApi", "CycleData delCycleList from device = " + o1e.c(from.getDelCycleList()));
            List<MenstrualCycle$Cycle> cycleListList4 = from.getCycleListList();
            Intrinsics.checkNotNullExpressionValue(cycleListList4, "getCycleListList(...)");
            cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent3);
            cycleDeviceApi$askDeviceCycleData$1.L$1 = from;
            cycleDeviceApi$askDeviceCycleData$1.I$0 = 0;
            cycleDeviceApi$askDeviceCycleData$1.I$1 = 0;
            cycleDeviceApi$askDeviceCycleData$1.label = 4;
            Object objP = P(cycleListList4, cycleDeviceApi$askDeviceCycleData$1);
            if (objP != coroutine_suspended) {
                messageEvent = messageEvent3;
                objH0 = objP;
                i3 = 0;
                int iIntValue22 = ((Number) objH0).intValue();
                delCycleList = from.getDelCycleList();
                Intrinsics.checkNotNullExpressionValue(delCycleList, "getDelCycleList(...)");
                cycleDeviceApi$askDeviceCycleData$1.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent);
                cycleDeviceApi$askDeviceCycleData$1.L$1 = SpillingKt.nullOutSpilledVariable(from);
                cycleDeviceApi$askDeviceCycleData$1.I$0 = i3;
                cycleDeviceApi$askDeviceCycleData$1.I$1 = iIntValue22;
                cycleDeviceApi$askDeviceCycleData$1.label = 5;
                if (A(delCycleList, cycleDeviceApi$askDeviceCycleData$1) != coroutine_suspended) {
                }
            }
        }
        return coroutine_suspended;
    }

    public final MenstrualCycle$CycleSetting w() {
        fl4.Companion companion = fl4.INSTANCE;
        if (companion.w()) {
            MenstrualCycle$CycleSetting menstrualCycle$CycleSettingBuild = MenstrualCycle$CycleSetting.newBuilder().build();
            Intrinsics.checkNotNullExpressionValue(menstrualCycle$CycleSettingBuild, "build(...)");
            return menstrualCycle$CycleSettingBuild;
        }
        MenstrualCycle$CycleSetting menstrualCycle$CycleSettingBuild2 = MenstrualCycle$CycleSetting.newBuilder().setUserCycleDur(RangesKt.coerceAtLeast(companion.l(), 0)).setUserPeriodDur(RangesKt.coerceAtLeast(companion.m(), 0)).setUserLastPeriod(ak4.a(RangesKt.coerceAtLeast(companion.i(), 0L))).setModifiedTime(ak4.a(RangesKt.coerceAtLeast(companion.p(), 0L))).build();
        Intrinsics.checkNotNull(menstrualCycle$CycleSettingBuild2);
        return menstrualCycle$CycleSettingBuild2;
    }
}
