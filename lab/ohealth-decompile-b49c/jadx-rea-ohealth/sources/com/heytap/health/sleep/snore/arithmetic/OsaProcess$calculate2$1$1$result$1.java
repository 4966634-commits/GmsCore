package com.heytap.health.sleep.snore.arithmetic;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.formula.SnoreHrvBeanV2;
import com.heytap.health.sleep.formula.SnoreOsaBean;
import com.heytap.health.sleep.formula.SnoreParameterBean;
import com.heytap.health.sleep.formula.SnoreSleepBean;
import com.heytap.health.sleep.formula.SnoreSpo2BeanV2;
import com.heytap.health.sleep.formula.formula.DeviceMsgBean;
import com.heytap.health.sleep.formula.formula.OsaUserBean;
import com.heytap.health.sleep.formula.formula.jni.OsaAlgorithm;
import com.heytap.health.sleep.snore.arithmetic.OsaTimeProcess;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.grd;
import com.oplus.aiunit.vision.jrd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.ypd;
import com.oplus.aiunit.vision.zpd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1", f = "OsaProcess.kt", i = {0, 0}, l = {257}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "timeList"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nOsaProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,270:1\n17#2:271\n19#2:275\n17#2:276\n19#2:280\n49#2:281\n51#2:285\n17#2:286\n19#2:290\n17#2:291\n19#2:295\n46#3:272\n51#3:274\n46#3:277\n51#3:279\n46#3:282\n51#3:284\n46#3:287\n51#3:289\n46#3:292\n51#3:294\n105#4:273\n105#4:278\n105#4:283\n105#4:288\n105#4:293\n*S KotlinDebug\n*F\n+ 1 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n174#1:271\n174#1:275\n212#1:276\n212#1:280\n214#1:281\n214#1:285\n234#1:286\n234#1:290\n236#1:291\n236#1:295\n174#1:272\n174#1:274\n212#1:277\n212#1:279\n214#1:282\n214#1:284\n234#1:287\n234#1:289\n236#1:292\n236#1:294\n174#1:273\n212#1:278\n214#1:283\n234#1:288\n236#1:293\n*E\n"})
/* loaded from: classes11.dex */
public final class OsaProcess$calculate2$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OsaProcess this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/heytap/health/sleep/snore/arithmetic/OsaTimeProcess$SleepNeedSyncTime;", "it", "Lkotlinx/coroutines/flow/Flow;", "Lcom/oplus/aiunit/vision/zpd;", "<anonymous>", "(Lcom/heytap/health/sleep/snore/arithmetic/OsaTimeProcess$SleepNeedSyncTime;)Lkotlinx/coroutines/flow/Flow;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<OsaTimeProcess.SleepNeedSyncTime, Continuation<? super Flow<? extends zpd>>, Object> {
        final /* synthetic */ CoroutineScope $$this$withTimeoutOrNull;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OsaProcess this$0;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/oplus/aiunit/vision/zpd;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1$1", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22}, l = {NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, 146, 146, 147, 147, Opcodes.LCMP, Opcodes.LCMP, Opcodes.FCMPL, Opcodes.FCMPL, 150, 150, 151, 151, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, 153, 153, Opcodes.IFNE, Opcodes.IFNE, 166, 169, 172}, m = "invokeSuspend", n = {"$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "osaParameterBean", "$this$invokeSuspend_u24lambda_u240", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$i$a$-apply-OsaProcess$calculate2$1$1$result$1$1$1$1", "studyTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "osaParameterBean", "$this$invokeSuspend_u24lambda_u240", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime", "$i$a$-apply-OsaProcess$calculate2$1$1$result$1$1$1$1", "studyTime", "$this$flow", "userInfo", "sleepDayList", "healthOriginList", "osaResultList", "hrvList", "sensorOsaList", "snoreFeatureList", "sleepIndexList", "snoreOsaModelList", "snoreOsaSummarizeList", "osaParameterBean", "sleepStartDayTime", "sleepEndDayTime", "dayMinTime", "dayMaxTime", "theDayBeforeSleepStartDayTime", "theDayAfterSleepEndDayTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$13", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "I$0", "J$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$13", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "I$0", "J$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5"})
        /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03881 extends SuspendLambda implements Function2<FlowCollector<? super zpd>, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$withTimeoutOrNull;
            final /* synthetic */ OsaTimeProcess.SleepNeedSyncTime $it;
            int I$0;
            long J$0;
            long J$1;
            long J$2;
            long J$3;
            long J$4;
            long J$5;
            long J$6;
            long J$7;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$10;
            Object L$11;
            Object L$12;
            Object L$13;
            Object L$14;
            Object L$15;
            Object L$16;
            Object L$17;
            Object L$18;
            Object L$19;
            Object L$2;
            Object L$20;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int label;
            final /* synthetic */ OsaProcess this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03881(OsaTimeProcess.SleepNeedSyncTime sleepNeedSyncTime, CoroutineScope coroutineScope, OsaProcess osaProcess, Continuation<? super C03881> continuation) {
                super(2, continuation);
                this.$it = sleepNeedSyncTime;
                this.$$this$withTimeoutOrNull = coroutineScope;
                this.this$0 = osaProcess;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03881 c03881 = new C03881(this.$it, this.$$this$withTimeoutOrNull, this.this$0, continuation);
                c03881.L$0 = obj;
                return c03881;
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x1957  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x1a01  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x1aae  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x1b60  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x1d0f  */
            /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x10ef  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x116a  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x11ec  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x126c  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x12ed  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x137f  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x1406  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x1409  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x1494  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x1523  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x15b4  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x1645  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x16dc  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x1773  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x1812  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x18b0  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Deferred deferredAsync$default;
                Deferred deferredAsync$default2;
                Deferred deferred;
                String str;
                Deferred deferredAsync$default3;
                Deferred deferredAsync$default4;
                Deferred deferred2;
                ypd ypdVar;
                FlowCollector flowCollector;
                Object objAwait;
                Object obj2;
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                Deferred deferred3;
                Deferred deferred4;
                long j8;
                Deferred deferred5;
                Deferred deferred6;
                String str2;
                String str3;
                Object objC;
                ypd ypdVar2;
                long j9;
                long j10;
                long j11;
                long j12;
                long j13;
                long j14;
                long j15;
                String str4;
                long j16;
                Deferred deferred7;
                Deferred deferred8;
                Deferred deferred9;
                Deferred deferred10;
                Deferred deferred11;
                String str5;
                ypd ypdVar3;
                long j17;
                Object objAwait2;
                Deferred deferred12;
                long j18;
                UserInfo userInfo;
                long j19;
                long j20;
                long j21;
                long j22;
                long j23;
                long j24;
                String str6;
                Deferred deferred13;
                FlowCollector flowCollector2;
                Deferred deferred14;
                Deferred deferred15;
                long j25;
                Object objC2;
                ypd ypdVar4;
                long j26;
                long j27;
                long j28;
                long j29;
                long j30;
                long j31;
                long j32;
                String str7;
                long j33;
                Object objAwait3;
                long j34;
                ypd ypdVar5;
                long j35;
                long j36;
                long j37;
                long j38;
                long j39;
                long j40;
                List<SleepDayBean> list;
                ypd ypdVar6;
                Object objC3;
                List<SleepDayBean> list2;
                long j41;
                long j42;
                long j43;
                long j44;
                long j45;
                long j46;
                Deferred deferred16;
                Deferred deferred17;
                Deferred deferred18;
                String str8;
                long j47;
                long j48;
                String str9;
                Object objAwait4;
                Deferred deferred19;
                List<SleepDayBean> list3;
                long j49;
                long j50;
                long j51;
                long j52;
                long j53;
                long j54;
                long j55;
                Object obj3;
                long j56;
                List<HealthOriginData> list4;
                String str10;
                String str11;
                long j57;
                Object objC4;
                Object obj4;
                long j58;
                long j59;
                Object obj5;
                long j60;
                long j61;
                long j62;
                long j63;
                String str12;
                long j64;
                List<OsaResultBean> list5;
                String str13;
                Object objAwait5;
                Object obj6;
                Deferred deferred20;
                Object obj7;
                Deferred deferred21;
                long j65;
                long j66;
                long j67;
                long j68;
                long j69;
                long j70;
                String str14;
                long j71;
                long j72;
                String str15;
                long j73;
                Object objC5;
                Object obj8;
                long j74;
                long j75;
                Object obj9;
                long j76;
                long j77;
                long j78;
                long j79;
                String str16;
                long j80;
                List<HrvData> list6;
                String str17;
                Object objAwait6;
                Object obj10;
                Object obj11;
                long j81;
                long j82;
                long j83;
                long j84;
                long j85;
                long j86;
                long j87;
                long j88;
                Deferred deferred22;
                String str18;
                String str19;
                Object objC6;
                long j89;
                long j90;
                Object obj12;
                long j91;
                long j92;
                long j93;
                long j94;
                long j95;
                String str20;
                long j96;
                List<SensorOsaData> list7;
                String str21;
                Object objAwait7;
                Object obj13;
                Object obj14;
                long j97;
                long j98;
                long j99;
                long j100;
                long j101;
                long j102;
                long j103;
                long j104;
                Deferred deferred23;
                String str22;
                String str23;
                Object objC7;
                long j105;
                long j106;
                Object obj15;
                long j107;
                long j108;
                long j109;
                long j110;
                String str24;
                long j111;
                long j112;
                Deferred deferred24;
                List<SnoreFeature> list8;
                String str25;
                Object objAwait8;
                Object obj16;
                Object obj17;
                Deferred deferred25;
                long j113;
                long j114;
                long j115;
                long j116;
                long j117;
                String str26;
                long j118;
                long j119;
                long j120;
                String str27;
                Object objC8;
                long j121;
                long j122;
                Object obj18;
                String str28;
                long j123;
                long j124;
                long j125;
                long j126;
                long j127;
                long j128;
                List<SleepIndex> list9;
                String str29;
                Object objAwait9;
                Object obj19;
                Object obj20;
                long j129;
                long j130;
                long j131;
                long j132;
                long j133;
                long j134;
                long j135;
                long j136;
                Deferred deferred26;
                String str30;
                String str31;
                Object objC9;
                Object obj21;
                String str32;
                long j137;
                long j138;
                long j139;
                long j140;
                long j141;
                long j142;
                long j143;
                long j144;
                List<SnoreOsaModel> list10;
                String str33;
                Object objAwait10;
                Object obj22;
                Deferred deferred27;
                String str34;
                Deferred deferred28;
                Object obj23;
                long j145;
                long j146;
                long j147;
                long j148;
                long j149;
                long j150;
                long j151;
                long j152;
                Object objC10;
                long j153;
                long j154;
                List<SensorOsaData> list11;
                List<SnoreFeature> list12;
                long j155;
                long j156;
                List<OsaResultBean> list13;
                List<SleepIndex> list14;
                List<SnoreOsaModel> list15;
                List<HrvData> list16;
                Deferred deferred29;
                String str35;
                UserInfo userInfo2;
                Deferred deferred30;
                Deferred deferred31;
                Deferred deferred32;
                long j157;
                Deferred deferred33;
                ypd ypdVar7;
                long j158;
                List<SleepDayBean> list17;
                List<HealthOriginData> list18;
                long j159;
                long j160;
                Deferred deferred34;
                zpd zpdVarD;
                Deferred deferred35;
                FlowCollector flowCollector3;
                Object obj24;
                long j161;
                long j162;
                long j163;
                long j164;
                long j165;
                Deferred deferred36;
                Deferred deferred37;
                DeviceMsgBean deviceMsgBean;
                String str36;
                Object obj25;
                Deferred deferred38;
                long j166;
                long j167;
                Deferred deferred39;
                FlowCollector flowCollector4;
                Object objWithContext;
                Deferred deferred40;
                Object obj26;
                ypd ypdVar8;
                DeviceMsgBean deviceMsgBean2;
                Deferred deferred41;
                Deferred deferred42;
                Deferred deferred43;
                Deferred deferred44;
                long j168;
                long j169;
                long j170;
                long j171;
                long j172;
                long j173;
                long j174;
                int i;
                zpd zpdVar;
                FlowCollector flowCollector5;
                Object objC11;
                zpd zpdVar2;
                ypd ypdVar9;
                Deferred deferred45;
                Deferred deferred46;
                long j175;
                long j176;
                zpd zpdVar3;
                Object objEmit;
                Object obj27;
                FlowCollector flowCollector6 = (FlowCollector) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                String str37 = "awaitOnce(...)";
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        long startDayTime = this.$it.getStartDayTime();
                        long endDayTime = this.$it.getEndDayTime() - 1;
                        wv8 wv8Var = wv8.a;
                        long jB = wv8Var.b(endDayTime);
                        long jA = wv8Var.a(endDayTime);
                        long jO = wv8Var.o(wv8Var.b(this.$it.getStartDayTime()));
                        long jN = wv8Var.n(jA);
                        Deferred deferredAsync$default5 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1(this.this$0, null), 3, null);
                        deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$sleepDayList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        Deferred deferredAsync$default6 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$healthOriginList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$osaResultList$1(this.this$0, jB, jA, null), 3, null);
                        deferred = deferredAsync$default6;
                        str = "awaitOnce(...)";
                        deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$hrvList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$sensorOsaList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        Deferred deferredAsync$default7 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$snoreFeatureList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        Deferred deferredAsync$default8 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$sleepIndexList$1(this.this$0, jB, jA, null), 3, null);
                        deferred2 = deferredAsync$default5;
                        Deferred deferredAsync$default9 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaModelList$1(this.this$0, startDayTime, endDayTime, null), 3, null);
                        Deferred deferredAsync$default10 = BuildersKt__Builders_commonKt.async$default(this.$$this$withTimeoutOrNull, null, null, new OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1(this.this$0, jO, jN, null), 3, null);
                        ypdVar = this.this$0.transform;
                        this.L$0 = flowCollector6;
                        flowCollector = flowCollector6;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$2 = deferredAsync$default;
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferredAsync$default4;
                        this.L$7 = deferredAsync$default7;
                        this.L$8 = deferredAsync$default8;
                        this.L$9 = deferredAsync$default9;
                        this.L$10 = deferredAsync$default10;
                        this.L$11 = ypdVar;
                        this.J$0 = startDayTime;
                        this.J$1 = endDayTime;
                        this.J$2 = jB;
                        this.J$3 = jA;
                        this.J$4 = jO;
                        this.J$5 = jN;
                        this.J$6 = startDayTime;
                        this.J$7 = endDayTime;
                        this.label = 1;
                        objAwait = deferred2.await(this);
                        obj2 = coroutine_suspended;
                        if (objAwait == obj2) {
                            return obj2;
                        }
                        j = startDayTime;
                        j2 = endDayTime;
                        j3 = j2;
                        j4 = jB;
                        j5 = jA;
                        j6 = jO;
                        j7 = jN;
                        deferred3 = deferredAsync$default9;
                        deferred4 = deferredAsync$default10;
                        j8 = j;
                        deferred5 = deferredAsync$default7;
                        deferred6 = deferredAsync$default8;
                        str2 = "await(...)";
                        Intrinsics.checkNotNullExpressionValue(objAwait, str2);
                        str3 = str2;
                        this.L$0 = flowCollector;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$2 = deferredAsync$default;
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferredAsync$default4;
                        this.L$7 = deferred5;
                        this.L$8 = deferred6;
                        this.L$9 = deferred3;
                        this.L$10 = deferred4;
                        this.L$11 = ypdVar;
                        this.J$0 = j8;
                        Deferred deferred47 = deferredAsync$default4;
                        long j177 = j2;
                        this.J$1 = j177;
                        long j178 = j4;
                        this.J$2 = j178;
                        long j179 = j5;
                        this.J$3 = j179;
                        long j180 = j6;
                        this.J$4 = j180;
                        long j181 = j7;
                        this.J$5 = j181;
                        long j182 = j;
                        this.J$6 = j182;
                        long j183 = j3;
                        this.J$7 = j183;
                        this.label = 2;
                        objC = qeh.c((udd) objAwait, this);
                        if (objC != obj2) {
                            return obj2;
                        }
                        ypdVar2 = ypdVar;
                        j9 = j177;
                        j10 = j178;
                        j11 = j179;
                        j12 = j180;
                        j13 = j181;
                        j14 = j182;
                        j15 = j183;
                        str4 = str;
                        j16 = j8;
                        deferred7 = deferred4;
                        deferred8 = deferred3;
                        deferred9 = deferred6;
                        deferred10 = deferred5;
                        deferred11 = deferred47;
                        Intrinsics.checkNotNullExpressionValue(objC, str4);
                        UserInfo userInfo3 = (UserInfo) objC;
                        str5 = str4;
                        this.L$0 = flowCollector;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar2;
                        this.L$12 = userInfo3;
                        this.J$0 = j16;
                        ypdVar3 = ypdVar2;
                        long j184 = j9;
                        this.J$1 = j184;
                        j17 = j184;
                        long j185 = j10;
                        this.J$2 = j185;
                        long j186 = j11;
                        this.J$3 = j186;
                        long j187 = j12;
                        this.J$4 = j187;
                        long j188 = j13;
                        this.J$5 = j188;
                        long j189 = j14;
                        this.J$6 = j189;
                        this.J$7 = j15;
                        this.label = 3;
                        objAwait2 = deferredAsync$default.await(this);
                        if (objAwait2 != obj2) {
                            return obj2;
                        }
                        deferred12 = deferred2;
                        j18 = j16;
                        userInfo = userInfo3;
                        j19 = j15;
                        j20 = j185;
                        j21 = j186;
                        j22 = j187;
                        j23 = j188;
                        j24 = j189;
                        str6 = str3;
                        long j190 = j17;
                        Intrinsics.checkNotNullExpressionValue(objAwait2, str6);
                        deferred13 = deferred12;
                        flowCollector2 = flowCollector;
                        this.L$0 = flowCollector2;
                        deferred14 = deferredAsync$default;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar3;
                        this.L$12 = userInfo;
                        ypd ypdVar10 = ypdVar3;
                        deferred15 = deferredAsync$default3;
                        long j191 = j18;
                        this.J$0 = j191;
                        this.J$1 = j190;
                        j25 = j190;
                        long j192 = j20;
                        this.J$2 = j192;
                        long j193 = j21;
                        this.J$3 = j193;
                        long j194 = j22;
                        this.J$4 = j194;
                        long j195 = j23;
                        this.J$5 = j195;
                        long j196 = j24;
                        this.J$6 = j196;
                        long j197 = j19;
                        this.J$7 = j197;
                        this.label = 4;
                        objC2 = qeh.c((udd) objAwait2, this);
                        if (objC2 != obj2) {
                            return obj2;
                        }
                        ypdVar4 = ypdVar10;
                        j26 = j191;
                        j27 = j192;
                        j28 = j193;
                        j29 = j194;
                        j30 = j195;
                        j31 = j196;
                        j32 = j197;
                        str37 = str5;
                        long j198 = j25;
                        Intrinsics.checkNotNullExpressionValue(objC2, str37);
                        List<SleepDayBean> list19 = (List) objC2;
                        this.L$0 = flowCollector2;
                        str7 = str37;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar4;
                        this.L$12 = userInfo;
                        this.L$13 = list19;
                        ypd ypdVar11 = ypdVar4;
                        long j199 = j26;
                        this.J$0 = j199;
                        this.J$1 = j198;
                        j33 = j198;
                        long j200 = j27;
                        this.J$2 = j200;
                        long j201 = j28;
                        this.J$3 = j201;
                        long j202 = j29;
                        this.J$4 = j202;
                        long j203 = j30;
                        this.J$5 = j203;
                        long j204 = j31;
                        this.J$6 = j204;
                        long j205 = j32;
                        this.J$7 = j205;
                        this.label = 5;
                        objAwait3 = deferred.await(this);
                        if (objAwait3 != obj2) {
                            return obj2;
                        }
                        j34 = j205;
                        ypdVar5 = ypdVar11;
                        j35 = j199;
                        j36 = j200;
                        j37 = j201;
                        j38 = j202;
                        j39 = j203;
                        j40 = j204;
                        list = list19;
                        long j206 = j33;
                        Intrinsics.checkNotNullExpressionValue(objAwait3, str6);
                        this.L$0 = flowCollector2;
                        Deferred deferred48 = deferred;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred48);
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar5;
                        this.L$12 = userInfo;
                        this.L$13 = list;
                        List<SleepDayBean> list20 = list;
                        ypdVar6 = ypdVar5;
                        long j207 = j35;
                        this.J$0 = j207;
                        this.J$1 = j206;
                        long j208 = j36;
                        this.J$2 = j208;
                        long j209 = j37;
                        this.J$3 = j209;
                        long j210 = j38;
                        this.J$4 = j210;
                        long j211 = j39;
                        this.J$5 = j211;
                        long j212 = j40;
                        this.J$6 = j212;
                        long j213 = j34;
                        this.J$7 = j213;
                        this.label = 6;
                        objC3 = qeh.c((udd) objAwait3, this);
                        if (objC3 != obj2) {
                            return obj2;
                        }
                        list2 = list20;
                        j41 = j206;
                        j42 = j208;
                        j43 = j209;
                        j44 = j210;
                        j45 = j211;
                        j46 = j212;
                        str37 = str7;
                        deferred16 = deferred48;
                        deferred17 = deferred13;
                        deferred18 = deferredAsync$default2;
                        str8 = str6;
                        j47 = j207;
                        j48 = j213;
                        Intrinsics.checkNotNullExpressionValue(objC3, str37);
                        List<HealthOriginData> list21 = (List) objC3;
                        this.L$0 = flowCollector2;
                        str9 = str37;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred18);
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list2;
                        this.L$14 = list21;
                        this.J$0 = j47;
                        List<SleepDayBean> list22 = list2;
                        long j214 = j41;
                        this.J$1 = j214;
                        long j215 = j42;
                        this.J$2 = j215;
                        long j216 = j43;
                        this.J$3 = j216;
                        long j217 = j44;
                        this.J$4 = j217;
                        long j218 = j45;
                        this.J$5 = j218;
                        long j219 = j46;
                        this.J$6 = j219;
                        long j220 = j48;
                        this.J$7 = j220;
                        this.label = 7;
                        Deferred deferred49 = deferred18;
                        objAwait4 = deferred49.await(this);
                        if (objAwait4 != obj2) {
                            return obj2;
                        }
                        deferred19 = deferred49;
                        list3 = list22;
                        j49 = j214;
                        j50 = j215;
                        j51 = j216;
                        j52 = j217;
                        j53 = j218;
                        j54 = j219;
                        j55 = j220;
                        obj3 = obj2;
                        j56 = j47;
                        list4 = list21;
                        str10 = str8;
                        Intrinsics.checkNotNullExpressionValue(objAwait4, str10);
                        this.L$0 = flowCollector2;
                        str11 = str10;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred19);
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.J$0 = j56;
                        long j221 = j56;
                        long j222 = j49;
                        this.J$1 = j222;
                        j57 = j222;
                        long j223 = j50;
                        this.J$2 = j223;
                        long j224 = j51;
                        this.J$3 = j224;
                        long j225 = j52;
                        this.J$4 = j225;
                        long j226 = j53;
                        this.J$5 = j226;
                        long j227 = j54;
                        this.J$6 = j227;
                        long j228 = j55;
                        this.J$7 = j228;
                        this.label = 8;
                        objC4 = qeh.c((udd) objAwait4, this);
                        obj4 = obj3;
                        if (objC4 != obj4) {
                            return obj4;
                        }
                        j58 = j228;
                        j59 = j221;
                        obj5 = obj4;
                        j60 = j223;
                        j61 = j224;
                        j62 = j225;
                        j63 = j226;
                        str12 = str9;
                        j64 = j227;
                        long j229 = j57;
                        Intrinsics.checkNotNullExpressionValue(objC4, str12);
                        list5 = (List) objC4;
                        this.L$0 = flowCollector2;
                        str13 = str12;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred19);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred15);
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.J$0 = j59;
                        long j230 = j59;
                        this.J$1 = j229;
                        long j231 = j60;
                        this.J$2 = j231;
                        long j232 = j61;
                        this.J$3 = j232;
                        long j233 = j62;
                        this.J$4 = j233;
                        long j234 = j63;
                        this.J$5 = j234;
                        long j235 = j64;
                        this.J$6 = j235;
                        this.J$7 = j58;
                        this.label = 9;
                        objAwait5 = deferred15.await(this);
                        obj6 = obj5;
                        if (objAwait5 != obj6) {
                            return obj6;
                        }
                        deferred20 = deferred19;
                        obj7 = obj6;
                        deferred21 = deferred15;
                        j65 = j58;
                        j66 = j230;
                        j67 = j229;
                        j68 = j231;
                        j69 = j232;
                        j70 = j233;
                        str14 = str11;
                        j71 = j234;
                        j72 = j235;
                        Intrinsics.checkNotNullExpressionValue(objAwait5, str14);
                        this.L$0 = flowCollector2;
                        str15 = str14;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.J$0 = j66;
                        long j236 = j66;
                        long j237 = j67;
                        this.J$1 = j237;
                        j73 = j237;
                        long j238 = j68;
                        this.J$2 = j238;
                        long j239 = j69;
                        this.J$3 = j239;
                        long j240 = j70;
                        this.J$4 = j240;
                        long j241 = j71;
                        this.J$5 = j241;
                        long j242 = j72;
                        this.J$6 = j242;
                        long j243 = j65;
                        this.J$7 = j243;
                        this.label = 10;
                        objC5 = qeh.c((udd) objAwait5, this);
                        obj8 = obj7;
                        if (objC5 != obj8) {
                            j74 = j243;
                            j75 = j236;
                            obj9 = obj8;
                            j76 = j238;
                            j77 = j239;
                            j78 = j240;
                            j79 = j241;
                            str16 = str13;
                            j80 = j242;
                            long j244 = j73;
                            Intrinsics.checkNotNullExpressionValue(objC5, str16);
                            list6 = (List) objC5;
                            this.L$0 = flowCollector2;
                            str17 = str16;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred11);
                            this.L$7 = deferred10;
                            this.L$8 = deferred9;
                            this.L$9 = deferred8;
                            this.L$10 = deferred7;
                            this.L$11 = ypdVar6;
                            this.L$12 = userInfo;
                            this.L$13 = list3;
                            this.L$14 = list4;
                            this.L$15 = list5;
                            this.L$16 = list6;
                            this.J$0 = j75;
                            long j245 = j75;
                            this.J$1 = j244;
                            long j246 = j76;
                            this.J$2 = j246;
                            long j247 = j77;
                            this.J$3 = j247;
                            long j248 = j78;
                            this.J$4 = j248;
                            long j249 = j79;
                            this.J$5 = j249;
                            long j250 = j80;
                            this.J$6 = j250;
                            this.J$7 = j74;
                            this.label = 11;
                            objAwait6 = deferred11.await(this);
                            obj10 = obj9;
                            if (objAwait6 != obj10) {
                                return obj10;
                            }
                            obj11 = obj10;
                            j81 = j74;
                            j82 = j245;
                            j83 = j244;
                            j84 = j246;
                            j85 = j247;
                            j86 = j248;
                            j87 = j249;
                            j88 = j250;
                            deferred22 = deferred11;
                            str18 = str15;
                            Intrinsics.checkNotNullExpressionValue(objAwait6, str18);
                            this.L$0 = flowCollector2;
                            str19 = str18;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                            this.L$7 = deferred10;
                            this.L$8 = deferred9;
                            this.L$9 = deferred8;
                            this.L$10 = deferred7;
                            this.L$11 = ypdVar6;
                            this.L$12 = userInfo;
                            this.L$13 = list3;
                            this.L$14 = list4;
                            this.L$15 = list5;
                            this.L$16 = list6;
                            this.J$0 = j82;
                            long j251 = j82;
                            long j252 = j83;
                            this.J$1 = j252;
                            long j253 = j84;
                            this.J$2 = j253;
                            long j254 = j85;
                            this.J$3 = j254;
                            long j255 = j86;
                            this.J$4 = j255;
                            long j256 = j87;
                            this.J$5 = j256;
                            long j257 = j88;
                            this.J$6 = j257;
                            long j258 = j81;
                            this.J$7 = j258;
                            this.label = 12;
                            objC6 = qeh.c((udd) objAwait6, this);
                            obj8 = obj11;
                            if (objC6 != obj8) {
                                j89 = j258;
                                j90 = j251;
                                obj12 = obj8;
                                j91 = j252;
                                j92 = j253;
                                j93 = j254;
                                j94 = j255;
                                j95 = j256;
                                str20 = str17;
                                j96 = j257;
                                Intrinsics.checkNotNullExpressionValue(objC6, str20);
                                list7 = (List) objC6;
                                this.L$0 = flowCollector2;
                                str21 = str20;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred10);
                                this.L$8 = deferred9;
                                this.L$9 = deferred8;
                                this.L$10 = deferred7;
                                this.L$11 = ypdVar6;
                                this.L$12 = userInfo;
                                this.L$13 = list3;
                                this.L$14 = list4;
                                this.L$15 = list5;
                                this.L$16 = list6;
                                this.L$17 = list7;
                                this.J$0 = j90;
                                long j259 = j90;
                                long j260 = j91;
                                this.J$1 = j260;
                                long j261 = j92;
                                this.J$2 = j261;
                                long j262 = j93;
                                this.J$3 = j262;
                                long j263 = j94;
                                this.J$4 = j263;
                                long j264 = j95;
                                this.J$5 = j264;
                                long j265 = j96;
                                this.J$6 = j265;
                                this.J$7 = j89;
                                this.label = 13;
                                objAwait7 = deferred10.await(this);
                                obj13 = obj12;
                                if (objAwait7 != obj13) {
                                    return obj13;
                                }
                                obj14 = obj13;
                                j97 = j89;
                                j98 = j259;
                                j99 = j260;
                                j100 = j261;
                                j101 = j262;
                                j102 = j263;
                                j103 = j264;
                                j104 = j265;
                                deferred23 = deferred10;
                                str22 = str19;
                                Intrinsics.checkNotNullExpressionValue(objAwait7, str22);
                                this.L$0 = flowCollector2;
                                str23 = str22;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                this.L$8 = deferred9;
                                this.L$9 = deferred8;
                                this.L$10 = deferred7;
                                this.L$11 = ypdVar6;
                                this.L$12 = userInfo;
                                this.L$13 = list3;
                                this.L$14 = list4;
                                this.L$15 = list5;
                                this.L$16 = list6;
                                this.L$17 = list7;
                                this.J$0 = j98;
                                long j266 = j98;
                                long j267 = j99;
                                this.J$1 = j267;
                                long j268 = j100;
                                this.J$2 = j268;
                                long j269 = j101;
                                this.J$3 = j269;
                                long j270 = j102;
                                this.J$4 = j270;
                                long j271 = j103;
                                this.J$5 = j271;
                                long j272 = j104;
                                this.J$6 = j272;
                                long j273 = j97;
                                this.J$7 = j273;
                                this.label = 14;
                                objC7 = qeh.c((udd) objAwait7, this);
                                obj8 = obj14;
                                if (objC7 != obj8) {
                                    j105 = j273;
                                    j106 = j266;
                                    obj15 = obj8;
                                    j107 = j267;
                                    j108 = j268;
                                    j109 = j269;
                                    j110 = j270;
                                    str24 = str21;
                                    j111 = j271;
                                    j112 = j272;
                                    deferred24 = deferred21;
                                    Intrinsics.checkNotNullExpressionValue(objC7, str24);
                                    list8 = (List) objC7;
                                    this.L$0 = flowCollector2;
                                    str25 = str24;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred9);
                                    this.L$9 = deferred8;
                                    this.L$10 = deferred7;
                                    this.L$11 = ypdVar6;
                                    this.L$12 = userInfo;
                                    this.L$13 = list3;
                                    this.L$14 = list4;
                                    this.L$15 = list5;
                                    this.L$16 = list6;
                                    this.L$17 = list7;
                                    this.L$18 = list8;
                                    this.J$0 = j106;
                                    long j274 = j106;
                                    long j275 = j107;
                                    this.J$1 = j275;
                                    long j276 = j108;
                                    this.J$2 = j276;
                                    long j277 = j109;
                                    this.J$3 = j277;
                                    long j278 = j110;
                                    this.J$4 = j278;
                                    long j279 = j111;
                                    this.J$5 = j279;
                                    long j280 = j112;
                                    this.J$6 = j280;
                                    this.J$7 = j105;
                                    this.label = 15;
                                    objAwait8 = deferred9.await(this);
                                    obj16 = obj15;
                                    if (objAwait8 != obj16) {
                                        return obj16;
                                    }
                                    obj17 = obj16;
                                    deferred25 = deferred9;
                                    j113 = j105;
                                    j114 = j274;
                                    j115 = j275;
                                    j116 = j276;
                                    j117 = j277;
                                    str26 = str23;
                                    j118 = j278;
                                    j119 = j279;
                                    j120 = j280;
                                    Intrinsics.checkNotNullExpressionValue(objAwait8, str26);
                                    this.L$0 = flowCollector2;
                                    str27 = str26;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                                    this.L$9 = deferred8;
                                    this.L$10 = deferred7;
                                    this.L$11 = ypdVar6;
                                    this.L$12 = userInfo;
                                    this.L$13 = list3;
                                    this.L$14 = list4;
                                    this.L$15 = list5;
                                    this.L$16 = list6;
                                    this.L$17 = list7;
                                    this.L$18 = list8;
                                    this.J$0 = j114;
                                    long j281 = j114;
                                    long j282 = j115;
                                    this.J$1 = j282;
                                    long j283 = j116;
                                    this.J$2 = j283;
                                    long j284 = j117;
                                    this.J$3 = j284;
                                    long j285 = j118;
                                    this.J$4 = j285;
                                    long j286 = j119;
                                    this.J$5 = j286;
                                    long j287 = j120;
                                    this.J$6 = j287;
                                    long j288 = j113;
                                    this.J$7 = j288;
                                    this.label = 16;
                                    objC8 = qeh.c((udd) objAwait8, this);
                                    obj8 = obj17;
                                    if (objC8 != obj8) {
                                        j121 = j288;
                                        j122 = j281;
                                        obj18 = obj8;
                                        str28 = str25;
                                        j123 = j282;
                                        j124 = j283;
                                        j125 = j284;
                                        j126 = j285;
                                        j127 = j286;
                                        j128 = j287;
                                        Intrinsics.checkNotNullExpressionValue(objC8, str28);
                                        list9 = (List) objC8;
                                        this.L$0 = flowCollector2;
                                        str29 = str28;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred8);
                                        this.L$10 = deferred7;
                                        this.L$11 = ypdVar6;
                                        this.L$12 = userInfo;
                                        this.L$13 = list3;
                                        this.L$14 = list4;
                                        this.L$15 = list5;
                                        this.L$16 = list6;
                                        this.L$17 = list7;
                                        this.L$18 = list8;
                                        this.L$19 = list9;
                                        this.J$0 = j122;
                                        long j289 = j122;
                                        long j290 = j123;
                                        this.J$1 = j290;
                                        long j291 = j124;
                                        this.J$2 = j291;
                                        long j292 = j125;
                                        this.J$3 = j292;
                                        long j293 = j126;
                                        this.J$4 = j293;
                                        long j294 = j127;
                                        this.J$5 = j294;
                                        long j295 = j128;
                                        this.J$6 = j295;
                                        this.J$7 = j121;
                                        this.label = 17;
                                        objAwait9 = deferred8.await(this);
                                        obj19 = obj18;
                                        if (objAwait9 != obj19) {
                                            return obj19;
                                        }
                                        obj20 = obj19;
                                        j129 = j121;
                                        j130 = j289;
                                        j131 = j290;
                                        j132 = j291;
                                        j133 = j292;
                                        j134 = j293;
                                        j135 = j294;
                                        j136 = j295;
                                        deferred26 = deferred8;
                                        str30 = str27;
                                        Intrinsics.checkNotNullExpressionValue(objAwait9, str30);
                                        this.L$0 = flowCollector2;
                                        str31 = str30;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                                        this.L$10 = deferred7;
                                        this.L$11 = ypdVar6;
                                        this.L$12 = userInfo;
                                        this.L$13 = list3;
                                        this.L$14 = list4;
                                        this.L$15 = list5;
                                        this.L$16 = list6;
                                        this.L$17 = list7;
                                        this.L$18 = list8;
                                        this.L$19 = list9;
                                        this.J$0 = j130;
                                        long j296 = j130;
                                        long j297 = j131;
                                        this.J$1 = j297;
                                        long j298 = j132;
                                        this.J$2 = j298;
                                        long j299 = j133;
                                        this.J$3 = j299;
                                        long j300 = j134;
                                        this.J$4 = j300;
                                        long j301 = j135;
                                        this.J$5 = j301;
                                        long j302 = j136;
                                        this.J$6 = j302;
                                        long j303 = j129;
                                        this.J$7 = j303;
                                        this.label = 18;
                                        objC9 = qeh.c((udd) objAwait9, this);
                                        obj8 = obj20;
                                        if (objC9 != obj8) {
                                            obj21 = obj8;
                                            str32 = str29;
                                            j137 = j297;
                                            j138 = j298;
                                            j139 = j299;
                                            j140 = j300;
                                            j141 = j301;
                                            j142 = j302;
                                            j143 = j303;
                                            j144 = j296;
                                            Intrinsics.checkNotNullExpressionValue(objC9, str32);
                                            list10 = (List) objC9;
                                            this.L$0 = flowCollector2;
                                            str33 = str32;
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(deferred7);
                                            this.L$11 = ypdVar6;
                                            this.L$12 = userInfo;
                                            this.L$13 = list3;
                                            this.L$14 = list4;
                                            this.L$15 = list5;
                                            this.L$16 = list6;
                                            this.L$17 = list7;
                                            this.L$18 = list8;
                                            this.L$19 = list9;
                                            this.L$20 = list10;
                                            this.J$0 = j144;
                                            long j304 = j144;
                                            long j305 = j137;
                                            this.J$1 = j305;
                                            long j306 = j138;
                                            this.J$2 = j306;
                                            long j307 = j139;
                                            this.J$3 = j307;
                                            long j308 = j140;
                                            this.J$4 = j308;
                                            long j309 = j141;
                                            this.J$5 = j309;
                                            long j310 = j142;
                                            this.J$6 = j310;
                                            this.J$7 = j143;
                                            this.label = 19;
                                            objAwait10 = deferred7.await(this);
                                            obj22 = obj21;
                                            if (objAwait10 != obj22) {
                                                return obj22;
                                            }
                                            Deferred deferred50 = deferred23;
                                            deferred27 = deferred7;
                                            str34 = str31;
                                            deferred28 = deferred50;
                                            obj23 = obj22;
                                            j145 = j143;
                                            j146 = j304;
                                            j147 = j305;
                                            j148 = j306;
                                            j149 = j307;
                                            j150 = j308;
                                            j151 = j309;
                                            j152 = j310;
                                            Intrinsics.checkNotNullExpressionValue(objAwait10, str34);
                                            this.L$0 = flowCollector2;
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(deferred28);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(deferred27);
                                            this.L$11 = ypdVar6;
                                            this.L$12 = userInfo;
                                            this.L$13 = list3;
                                            this.L$14 = list4;
                                            this.L$15 = list5;
                                            this.L$16 = list6;
                                            this.L$17 = list7;
                                            this.L$18 = list8;
                                            this.L$19 = list9;
                                            this.L$20 = list10;
                                            this.J$0 = j146;
                                            long j311 = j146;
                                            long j312 = j147;
                                            this.J$1 = j312;
                                            long j313 = j148;
                                            this.J$2 = j313;
                                            long j314 = j149;
                                            this.J$3 = j314;
                                            long j315 = j150;
                                            this.J$4 = j315;
                                            long j316 = j151;
                                            this.J$5 = j316;
                                            long j317 = j152;
                                            this.J$6 = j317;
                                            long j318 = j145;
                                            this.J$7 = j318;
                                            this.label = 20;
                                            objC10 = qeh.c((udd) objAwait10, this);
                                            obj8 = obj23;
                                            if (objC10 != obj8) {
                                                j153 = j318;
                                                j154 = j311;
                                                list11 = list7;
                                                list12 = list8;
                                                j155 = j313;
                                                j156 = j314;
                                                list13 = list5;
                                                list14 = list9;
                                                list15 = list10;
                                                list16 = list6;
                                                deferred29 = deferred27;
                                                str35 = str33;
                                                userInfo2 = userInfo;
                                                deferred30 = deferred25;
                                                deferred31 = deferred26;
                                                deferred32 = deferred28;
                                                j157 = j317;
                                                deferred33 = deferred22;
                                                ypdVar7 = ypdVar6;
                                                j158 = j315;
                                                list17 = list3;
                                                list18 = list4;
                                                j159 = j312;
                                                j160 = j316;
                                                deferred34 = deferred16;
                                                Intrinsics.checkNotNullExpressionValue(objC10, str35);
                                                zpdVarD = ypdVar7.d(j157, j153, userInfo2, list17, list18, list13, list16, list11, list12, list14, list15, (List) objC10);
                                                deferred35 = deferred29;
                                                if (zpdVarD != null || (deviceMsgBean = zpdVarD.getDeviceMsgBean()) == null) {
                                                    long j319 = j154;
                                                    flowCollector3 = flowCollector2;
                                                    long j320 = j160;
                                                    long j321 = j158;
                                                    obj24 = obj8;
                                                    j161 = j155;
                                                    j162 = j156;
                                                    j163 = j320;
                                                    j164 = j321;
                                                    j165 = j319;
                                                    deferred36 = deferred32;
                                                    deferred37 = deferred31;
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred36);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred37);
                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                    this.L$11 = SpillingKt.nullOutSpilledVariable(zpdVarD);
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.L$14 = null;
                                                    this.L$15 = null;
                                                    this.L$16 = null;
                                                    this.L$17 = null;
                                                    this.L$18 = null;
                                                    this.L$19 = null;
                                                    this.L$20 = null;
                                                    this.J$0 = j165;
                                                    this.J$1 = j159;
                                                    this.J$2 = j161;
                                                    this.J$3 = j162;
                                                    this.J$4 = j164;
                                                    this.J$5 = j163;
                                                    this.label = 23;
                                                    objEmit = flowCollector3.emit(zpdVarD, this);
                                                    obj27 = obj24;
                                                    if (objEmit == obj27) {
                                                        return obj27;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                                Object obj28 = obj8;
                                                OsaProcess osaProcess = this.this$0;
                                                ypd ypdVar12 = osaProcess.transform;
                                                str36 = str35;
                                                int iD = wv8.a.d(j159);
                                                long j322 = j160;
                                                OsaUserBean osaUserBean = zpdVarD.getOsaUserBean();
                                                Intrinsics.checkNotNull(osaUserBean);
                                                long j323 = j158;
                                                long j324 = ypdVar12.j(iD, osaUserBean, deviceMsgBean.deviceType, deviceMsgBean.generation);
                                                if (j324 <= 0) {
                                                    long j325 = j154;
                                                    flowCollector3 = flowCollector2;
                                                    obj25 = obj28;
                                                    j161 = j155;
                                                    deferred38 = deferred35;
                                                    j166 = j322;
                                                    j167 = j323;
                                                    j165 = j325;
                                                    deferred39 = deferred31;
                                                    deferred36 = deferred32;
                                                    obj24 = obj25;
                                                    deferred37 = deferred39;
                                                    j162 = j156;
                                                    long j326 = j166;
                                                    deferred35 = deferred38;
                                                    j164 = j167;
                                                    j163 = j326;
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred36);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred37);
                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                    this.L$11 = SpillingKt.nullOutSpilledVariable(zpdVarD);
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.L$14 = null;
                                                    this.L$15 = null;
                                                    this.L$16 = null;
                                                    this.L$17 = null;
                                                    this.L$18 = null;
                                                    this.L$19 = null;
                                                    this.L$20 = null;
                                                    this.J$0 = j165;
                                                    this.J$1 = j159;
                                                    this.J$2 = j161;
                                                    this.J$3 = j162;
                                                    this.J$4 = j164;
                                                    this.J$5 = j163;
                                                    this.label = 23;
                                                    objEmit = flowCollector3.emit(zpdVarD, this);
                                                    obj27 = obj24;
                                                    if (objEmit == obj27) {
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                                ypd ypdVar13 = osaProcess.transform;
                                                CoroutineContext coroutineContextD = fw8.a.d();
                                                OsaProcess$calculate2$1$1$result$1$1$1$1$1 osaProcess$calculate2$1$1$result$1$1$1$1$1 = new OsaProcess$calculate2$1$1$result$1$1$1$1$1(osaProcess, j324, j156, null);
                                                long j327 = j156;
                                                this.L$0 = flowCollector2;
                                                flowCollector4 = flowCollector2;
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred32);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                                                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred31);
                                                this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                this.L$11 = zpdVarD;
                                                this.L$12 = deviceMsgBean;
                                                this.L$13 = SpillingKt.nullOutSpilledVariable(deviceMsgBean);
                                                this.L$14 = ypdVar13;
                                                this.L$15 = zpdVarD;
                                                this.L$16 = null;
                                                this.L$17 = null;
                                                this.L$18 = null;
                                                this.L$19 = null;
                                                this.L$20 = null;
                                                obj25 = obj28;
                                                this.J$0 = j154;
                                                this.J$1 = j159;
                                                this.J$2 = j155;
                                                this.J$3 = j327;
                                                long j328 = j154;
                                                this.J$4 = j323;
                                                this.J$5 = j322;
                                                this.I$0 = 0;
                                                this.J$6 = j324;
                                                this.label = 21;
                                                objWithContext = BuildersKt.withContext(coroutineContextD, osaProcess$calculate2$1$1$result$1$1$1$1$1, this);
                                                if (objWithContext != obj25) {
                                                    deferred40 = deferred32;
                                                    obj26 = obj25;
                                                    ypdVar8 = ypdVar13;
                                                    deviceMsgBean2 = deviceMsgBean;
                                                    deferred41 = deferred20;
                                                    deferred42 = deferred24;
                                                    deferred43 = deferred33;
                                                    deferred44 = deferred34;
                                                    j168 = j323;
                                                    j169 = j322;
                                                    j170 = j324;
                                                    j171 = j155;
                                                    j172 = j159;
                                                    j173 = j327;
                                                    j174 = j328;
                                                    i = 0;
                                                    zpdVar = zpdVarD;
                                                    Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                                                    flowCollector5 = flowCollector4;
                                                    this.L$0 = flowCollector5;
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred44);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred41);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred42);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred40);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred31);
                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                    this.L$11 = zpdVarD;
                                                    this.L$12 = deviceMsgBean;
                                                    this.L$13 = SpillingKt.nullOutSpilledVariable(deviceMsgBean2);
                                                    this.L$14 = ypdVar8;
                                                    this.L$15 = zpdVar;
                                                    this.J$0 = j174;
                                                    this.J$1 = j172;
                                                    this.J$2 = j171;
                                                    this.J$3 = j173;
                                                    long j329 = j173;
                                                    this.J$4 = j168;
                                                    this.J$5 = j169;
                                                    this.I$0 = i;
                                                    this.J$6 = j170;
                                                    this.label = 22;
                                                    objC11 = qeh.c((udd) objWithContext, this);
                                                    obj25 = obj26;
                                                    if (objC11 != obj25) {
                                                        zpdVar2 = zpdVarD;
                                                        ypdVar9 = ypdVar8;
                                                        j161 = j171;
                                                        deferred45 = deferred35;
                                                        j166 = j169;
                                                        deferred36 = deferred40;
                                                        deferred46 = deferred31;
                                                        j175 = j329;
                                                        j176 = j172;
                                                        zpdVar3 = zpdVar;
                                                        j165 = j174;
                                                        str37 = str36;
                                                        Intrinsics.checkNotNullExpressionValue(objC11, str37);
                                                        zpdVar3.q(ypdVar9.l((List) objC11));
                                                        j156 = j175;
                                                        flowCollector3 = flowCollector5;
                                                        zpdVarD = zpdVar2;
                                                        deferred39 = deferred46;
                                                        deferred33 = deferred43;
                                                        deferred34 = deferred44;
                                                        j167 = j168;
                                                        deferred38 = deferred45;
                                                        j159 = j176;
                                                        deferred24 = deferred42;
                                                        deferred20 = deferred41;
                                                        obj24 = obj25;
                                                        deferred37 = deferred39;
                                                        j162 = j156;
                                                        long j3262 = j166;
                                                        deferred35 = deferred38;
                                                        j164 = j167;
                                                        j163 = j3262;
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                                                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                                                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                                                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                                                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred36);
                                                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                                                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred37);
                                                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                        this.L$11 = SpillingKt.nullOutSpilledVariable(zpdVarD);
                                                        this.L$12 = null;
                                                        this.L$13 = null;
                                                        this.L$14 = null;
                                                        this.L$15 = null;
                                                        this.L$16 = null;
                                                        this.L$17 = null;
                                                        this.L$18 = null;
                                                        this.L$19 = null;
                                                        this.L$20 = null;
                                                        this.J$0 = j165;
                                                        this.J$1 = j159;
                                                        this.J$2 = j161;
                                                        this.J$3 = j162;
                                                        this.J$4 = j164;
                                                        this.J$5 = j163;
                                                        this.label = 23;
                                                        objEmit = flowCollector3.emit(zpdVarD, this);
                                                        obj27 = obj24;
                                                        if (objEmit == obj27) {
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                return obj25;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return obj8;
                    case 1:
                        long j330 = this.J$7;
                        long j331 = this.J$6;
                        long j332 = this.J$5;
                        long j333 = this.J$4;
                        long j334 = this.J$3;
                        long j335 = this.J$2;
                        long j336 = this.J$1;
                        long j337 = this.J$0;
                        ypd ypdVar14 = (ypd) this.L$11;
                        Deferred deferred51 = (Deferred) this.L$10;
                        Deferred deferred52 = (Deferred) this.L$9;
                        Deferred deferred53 = (Deferred) this.L$8;
                        Deferred deferred54 = (Deferred) this.L$7;
                        Deferred deferred55 = (Deferred) this.L$6;
                        Deferred deferred56 = (Deferred) this.L$5;
                        Deferred deferred57 = (Deferred) this.L$4;
                        Deferred deferred58 = (Deferred) this.L$3;
                        Deferred deferred59 = (Deferred) this.L$2;
                        Deferred deferred60 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str = "awaitOnce(...)";
                        j = j331;
                        j7 = j332;
                        j6 = j333;
                        j5 = j334;
                        j3 = j330;
                        j4 = j335;
                        j2 = j336;
                        ypdVar = ypdVar14;
                        deferred4 = deferred51;
                        deferred3 = deferred52;
                        deferredAsync$default3 = deferred56;
                        deferredAsync$default2 = deferred57;
                        deferred = deferred58;
                        deferredAsync$default = deferred59;
                        flowCollector = flowCollector6;
                        obj2 = coroutine_suspended;
                        j8 = j337;
                        deferred6 = deferred53;
                        deferred5 = deferred54;
                        objAwait = obj;
                        deferred2 = deferred60;
                        str2 = "await(...)";
                        deferredAsync$default4 = deferred55;
                        Intrinsics.checkNotNullExpressionValue(objAwait, str2);
                        str3 = str2;
                        this.L$0 = flowCollector;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$2 = deferredAsync$default;
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferredAsync$default4;
                        this.L$7 = deferred5;
                        this.L$8 = deferred6;
                        this.L$9 = deferred3;
                        this.L$10 = deferred4;
                        this.L$11 = ypdVar;
                        this.J$0 = j8;
                        Deferred deferred472 = deferredAsync$default4;
                        long j1772 = j2;
                        this.J$1 = j1772;
                        long j1782 = j4;
                        this.J$2 = j1782;
                        long j1792 = j5;
                        this.J$3 = j1792;
                        long j1802 = j6;
                        this.J$4 = j1802;
                        long j1812 = j7;
                        this.J$5 = j1812;
                        long j1822 = j;
                        this.J$6 = j1822;
                        long j1832 = j3;
                        this.J$7 = j1832;
                        this.label = 2;
                        objC = qeh.c((udd) objAwait, this);
                        if (objC != obj2) {
                        }
                        break;
                    case 2:
                        long j338 = this.J$7;
                        long j339 = this.J$6;
                        long j340 = this.J$5;
                        long j341 = this.J$4;
                        long j342 = this.J$3;
                        long j343 = this.J$2;
                        long j344 = this.J$1;
                        long j345 = this.J$0;
                        ypd ypdVar15 = (ypd) this.L$11;
                        Deferred deferred61 = (Deferred) this.L$10;
                        Deferred deferred62 = (Deferred) this.L$9;
                        Deferred deferred63 = (Deferred) this.L$8;
                        Deferred deferred64 = (Deferred) this.L$7;
                        Deferred deferred65 = (Deferred) this.L$6;
                        Deferred deferred66 = (Deferred) this.L$5;
                        Deferred deferred67 = (Deferred) this.L$4;
                        Deferred deferred68 = (Deferred) this.L$3;
                        Deferred deferred69 = (Deferred) this.L$2;
                        Deferred deferred70 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str3 = "await(...)";
                        str4 = "awaitOnce(...)";
                        j14 = j339;
                        j13 = j340;
                        j12 = j341;
                        j11 = j342;
                        j10 = j343;
                        j9 = j344;
                        deferred7 = deferred61;
                        deferred8 = deferred62;
                        deferred9 = deferred63;
                        deferredAsync$default3 = deferred66;
                        deferredAsync$default2 = deferred67;
                        deferred = deferred68;
                        deferredAsync$default = deferred69;
                        j16 = j345;
                        j15 = j338;
                        deferred10 = deferred64;
                        deferred11 = deferred65;
                        flowCollector = flowCollector6;
                        obj2 = coroutine_suspended;
                        objC = obj;
                        deferred2 = deferred70;
                        ypdVar2 = ypdVar15;
                        Intrinsics.checkNotNullExpressionValue(objC, str4);
                        UserInfo userInfo32 = (UserInfo) objC;
                        str5 = str4;
                        this.L$0 = flowCollector;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar2;
                        this.L$12 = userInfo32;
                        this.J$0 = j16;
                        ypdVar3 = ypdVar2;
                        long j1842 = j9;
                        this.J$1 = j1842;
                        j17 = j1842;
                        long j1852 = j10;
                        this.J$2 = j1852;
                        long j1862 = j11;
                        this.J$3 = j1862;
                        long j1872 = j12;
                        this.J$4 = j1872;
                        long j1882 = j13;
                        this.J$5 = j1882;
                        long j1892 = j14;
                        this.J$6 = j1892;
                        this.J$7 = j15;
                        this.label = 3;
                        objAwait2 = deferredAsync$default.await(this);
                        if (objAwait2 != obj2) {
                        }
                        break;
                    case 3:
                        long j346 = this.J$7;
                        long j347 = this.J$6;
                        long j348 = this.J$5;
                        long j349 = this.J$4;
                        long j350 = this.J$3;
                        long j351 = this.J$2;
                        j17 = this.J$1;
                        long j352 = this.J$0;
                        UserInfo userInfo4 = (UserInfo) this.L$12;
                        ypd ypdVar16 = (ypd) this.L$11;
                        Deferred deferred71 = (Deferred) this.L$10;
                        Deferred deferred72 = (Deferred) this.L$9;
                        Deferred deferred73 = (Deferred) this.L$8;
                        Deferred deferred74 = (Deferred) this.L$7;
                        Deferred deferred75 = (Deferred) this.L$6;
                        Deferred deferred76 = (Deferred) this.L$5;
                        Deferred deferred77 = (Deferred) this.L$4;
                        Deferred deferred78 = (Deferred) this.L$3;
                        Deferred deferred79 = (Deferred) this.L$2;
                        deferred12 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str5 = "awaitOnce(...)";
                        j18 = j352;
                        j24 = j347;
                        j23 = j348;
                        j22 = j349;
                        j21 = j350;
                        j19 = j346;
                        j20 = j351;
                        userInfo = userInfo4;
                        deferred7 = deferred71;
                        deferred8 = deferred72;
                        deferred9 = deferred73;
                        deferred10 = deferred74;
                        deferred11 = deferred75;
                        deferredAsync$default3 = deferred76;
                        deferredAsync$default2 = deferred77;
                        deferred = deferred78;
                        deferredAsync$default = deferred79;
                        flowCollector = flowCollector6;
                        obj2 = coroutine_suspended;
                        str6 = "await(...)";
                        ypdVar3 = ypdVar16;
                        objAwait2 = obj;
                        long j1902 = j17;
                        Intrinsics.checkNotNullExpressionValue(objAwait2, str6);
                        deferred13 = deferred12;
                        flowCollector2 = flowCollector;
                        this.L$0 = flowCollector2;
                        deferred14 = deferredAsync$default;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = deferred;
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferredAsync$default3;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar3;
                        this.L$12 = userInfo;
                        ypd ypdVar102 = ypdVar3;
                        deferred15 = deferredAsync$default3;
                        long j1912 = j18;
                        this.J$0 = j1912;
                        this.J$1 = j1902;
                        j25 = j1902;
                        long j1922 = j20;
                        this.J$2 = j1922;
                        long j1932 = j21;
                        this.J$3 = j1932;
                        long j1942 = j22;
                        this.J$4 = j1942;
                        long j1952 = j23;
                        this.J$5 = j1952;
                        long j1962 = j24;
                        this.J$6 = j1962;
                        long j1972 = j19;
                        this.J$7 = j1972;
                        this.label = 4;
                        objC2 = qeh.c((udd) objAwait2, this);
                        if (objC2 != obj2) {
                        }
                        break;
                    case 4:
                        long j353 = this.J$7;
                        long j354 = this.J$6;
                        long j355 = this.J$5;
                        long j356 = this.J$4;
                        long j357 = this.J$3;
                        long j358 = this.J$2;
                        j25 = this.J$1;
                        long j359 = this.J$0;
                        UserInfo userInfo5 = (UserInfo) this.L$12;
                        ypd ypdVar17 = (ypd) this.L$11;
                        Deferred deferred80 = (Deferred) this.L$10;
                        Deferred deferred81 = (Deferred) this.L$9;
                        Deferred deferred82 = (Deferred) this.L$8;
                        Deferred deferred83 = (Deferred) this.L$7;
                        Deferred deferred84 = (Deferred) this.L$6;
                        Deferred deferred85 = (Deferred) this.L$5;
                        Deferred deferred86 = (Deferred) this.L$4;
                        Deferred deferred87 = (Deferred) this.L$3;
                        Deferred deferred88 = (Deferred) this.L$2;
                        Deferred deferred89 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objC2 = obj;
                        deferred13 = deferred89;
                        flowCollector2 = flowCollector6;
                        obj2 = coroutine_suspended;
                        j26 = j359;
                        j31 = j354;
                        j30 = j355;
                        j29 = j356;
                        j28 = j357;
                        j32 = j353;
                        j27 = j358;
                        userInfo = userInfo5;
                        deferred7 = deferred80;
                        deferred8 = deferred81;
                        deferred9 = deferred82;
                        deferred10 = deferred83;
                        deferred11 = deferred84;
                        deferred15 = deferred85;
                        deferredAsync$default2 = deferred86;
                        deferred = deferred87;
                        deferred14 = deferred88;
                        str6 = "await(...)";
                        ypdVar4 = ypdVar17;
                        long j1982 = j25;
                        Intrinsics.checkNotNullExpressionValue(objC2, str37);
                        List<SleepDayBean> list192 = (List) objC2;
                        this.L$0 = flowCollector2;
                        str7 = str37;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar4;
                        this.L$12 = userInfo;
                        this.L$13 = list192;
                        ypd ypdVar112 = ypdVar4;
                        long j1992 = j26;
                        this.J$0 = j1992;
                        this.J$1 = j1982;
                        j33 = j1982;
                        long j2002 = j27;
                        this.J$2 = j2002;
                        long j2012 = j28;
                        this.J$3 = j2012;
                        long j2022 = j29;
                        this.J$4 = j2022;
                        long j2032 = j30;
                        this.J$5 = j2032;
                        long j2042 = j31;
                        this.J$6 = j2042;
                        long j2052 = j32;
                        this.J$7 = j2052;
                        this.label = 5;
                        objAwait3 = deferred.await(this);
                        if (objAwait3 != obj2) {
                        }
                        break;
                    case 5:
                        long j360 = this.J$7;
                        long j361 = this.J$6;
                        long j362 = this.J$5;
                        long j363 = this.J$4;
                        long j364 = this.J$3;
                        long j365 = this.J$2;
                        j33 = this.J$1;
                        long j366 = this.J$0;
                        List<SleepDayBean> list23 = (List) this.L$13;
                        UserInfo userInfo6 = (UserInfo) this.L$12;
                        ypd ypdVar18 = (ypd) this.L$11;
                        Deferred deferred90 = (Deferred) this.L$10;
                        Deferred deferred91 = (Deferred) this.L$9;
                        Deferred deferred92 = (Deferred) this.L$8;
                        Deferred deferred93 = (Deferred) this.L$7;
                        Deferred deferred94 = (Deferred) this.L$6;
                        Deferred deferred95 = (Deferred) this.L$5;
                        Deferred deferred96 = (Deferred) this.L$4;
                        Deferred deferred97 = (Deferred) this.L$3;
                        Deferred deferred98 = (Deferred) this.L$2;
                        Deferred deferred99 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objAwait3 = obj;
                        deferred13 = deferred99;
                        flowCollector2 = flowCollector6;
                        obj2 = coroutine_suspended;
                        str7 = "awaitOnce(...)";
                        j35 = j366;
                        j40 = j361;
                        j39 = j362;
                        j38 = j363;
                        j37 = j364;
                        j34 = j360;
                        j36 = j365;
                        userInfo = userInfo6;
                        ypdVar5 = ypdVar18;
                        deferred7 = deferred90;
                        deferred8 = deferred91;
                        deferred9 = deferred92;
                        deferred10 = deferred93;
                        deferred11 = deferred94;
                        deferred15 = deferred95;
                        deferredAsync$default2 = deferred96;
                        deferred = deferred97;
                        deferred14 = deferred98;
                        str6 = "await(...)";
                        list = list23;
                        long j2062 = j33;
                        Intrinsics.checkNotNullExpressionValue(objAwait3, str6);
                        this.L$0 = flowCollector2;
                        Deferred deferred482 = deferred;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred13);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred482);
                        this.L$4 = deferredAsync$default2;
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar5;
                        this.L$12 = userInfo;
                        this.L$13 = list;
                        List<SleepDayBean> list202 = list;
                        ypdVar6 = ypdVar5;
                        long j2072 = j35;
                        this.J$0 = j2072;
                        this.J$1 = j2062;
                        long j2082 = j36;
                        this.J$2 = j2082;
                        long j2092 = j37;
                        this.J$3 = j2092;
                        long j2102 = j38;
                        this.J$4 = j2102;
                        long j2112 = j39;
                        this.J$5 = j2112;
                        long j2122 = j40;
                        this.J$6 = j2122;
                        long j2132 = j34;
                        this.J$7 = j2132;
                        this.label = 6;
                        objC3 = qeh.c((udd) objAwait3, this);
                        if (objC3 != obj2) {
                        }
                        break;
                    case 6:
                        long j367 = this.J$7;
                        long j368 = this.J$6;
                        long j369 = this.J$5;
                        long j370 = this.J$4;
                        long j371 = this.J$3;
                        long j372 = this.J$2;
                        long j373 = this.J$1;
                        long j374 = this.J$0;
                        List<SleepDayBean> list24 = (List) this.L$13;
                        UserInfo userInfo7 = (UserInfo) this.L$12;
                        ypd ypdVar19 = (ypd) this.L$11;
                        Deferred deferred100 = (Deferred) this.L$10;
                        Deferred deferred101 = (Deferred) this.L$9;
                        Deferred deferred102 = (Deferred) this.L$8;
                        Deferred deferred103 = (Deferred) this.L$7;
                        Deferred deferred104 = (Deferred) this.L$6;
                        Deferred deferred105 = (Deferred) this.L$5;
                        Deferred deferred106 = (Deferred) this.L$4;
                        deferred16 = (Deferred) this.L$3;
                        Deferred deferred107 = (Deferred) this.L$2;
                        Deferred deferred108 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str8 = "await(...)";
                        j46 = j368;
                        j45 = j369;
                        j44 = j370;
                        j43 = j371;
                        j42 = j372;
                        j41 = j373;
                        list2 = list24;
                        userInfo = userInfo7;
                        ypdVar6 = ypdVar19;
                        deferred7 = deferred100;
                        deferred8 = deferred101;
                        deferred9 = deferred102;
                        deferred15 = deferred105;
                        j47 = j374;
                        j48 = j367;
                        deferred10 = deferred103;
                        deferred11 = deferred104;
                        deferred14 = deferred107;
                        deferred17 = deferred108;
                        flowCollector2 = flowCollector6;
                        obj2 = coroutine_suspended;
                        objC3 = obj;
                        deferred18 = deferred106;
                        Intrinsics.checkNotNullExpressionValue(objC3, str37);
                        List<HealthOriginData> list212 = (List) objC3;
                        this.L$0 = flowCollector2;
                        str9 = str37;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred18);
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list2;
                        this.L$14 = list212;
                        this.J$0 = j47;
                        List<SleepDayBean> list222 = list2;
                        long j2142 = j41;
                        this.J$1 = j2142;
                        long j2152 = j42;
                        this.J$2 = j2152;
                        long j2162 = j43;
                        this.J$3 = j2162;
                        long j2172 = j44;
                        this.J$4 = j2172;
                        long j2182 = j45;
                        this.J$5 = j2182;
                        long j2192 = j46;
                        this.J$6 = j2192;
                        long j2202 = j48;
                        this.J$7 = j2202;
                        this.label = 7;
                        Deferred deferred492 = deferred18;
                        objAwait4 = deferred492.await(this);
                        if (objAwait4 != obj2) {
                        }
                        break;
                    case 7:
                        long j375 = this.J$7;
                        long j376 = this.J$6;
                        long j377 = this.J$5;
                        long j378 = this.J$4;
                        long j379 = this.J$3;
                        long j380 = this.J$2;
                        long j381 = this.J$1;
                        long j382 = this.J$0;
                        List<HealthOriginData> list25 = (List) this.L$14;
                        List<SleepDayBean> list26 = (List) this.L$13;
                        UserInfo userInfo8 = (UserInfo) this.L$12;
                        ypd ypdVar20 = (ypd) this.L$11;
                        Deferred deferred109 = (Deferred) this.L$10;
                        Deferred deferred110 = (Deferred) this.L$9;
                        Deferred deferred111 = (Deferred) this.L$8;
                        Deferred deferred112 = (Deferred) this.L$7;
                        Deferred deferred113 = (Deferred) this.L$6;
                        Deferred deferred114 = (Deferred) this.L$5;
                        Deferred deferred115 = (Deferred) this.L$4;
                        Deferred deferred116 = (Deferred) this.L$3;
                        Deferred deferred117 = (Deferred) this.L$2;
                        Deferred deferred118 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j54 = j376;
                        j53 = j377;
                        j52 = j378;
                        j51 = j379;
                        j55 = j375;
                        j50 = j380;
                        j49 = j381;
                        list4 = list25;
                        userInfo = userInfo8;
                        ypdVar6 = ypdVar20;
                        deferred7 = deferred109;
                        deferred8 = deferred110;
                        deferred9 = deferred111;
                        deferred15 = deferred114;
                        deferred14 = deferred117;
                        deferred17 = deferred118;
                        str10 = "await(...)";
                        str9 = "awaitOnce(...)";
                        list3 = list26;
                        objAwait4 = obj;
                        flowCollector2 = flowCollector6;
                        deferred19 = deferred115;
                        deferred16 = deferred116;
                        obj3 = coroutine_suspended;
                        j56 = j382;
                        deferred10 = deferred112;
                        deferred11 = deferred113;
                        Intrinsics.checkNotNullExpressionValue(objAwait4, str10);
                        this.L$0 = flowCollector2;
                        str11 = str10;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred19);
                        this.L$5 = deferred15;
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.J$0 = j56;
                        long j2212 = j56;
                        long j2222 = j49;
                        this.J$1 = j2222;
                        j57 = j2222;
                        long j2232 = j50;
                        this.J$2 = j2232;
                        long j2242 = j51;
                        this.J$3 = j2242;
                        long j2252 = j52;
                        this.J$4 = j2252;
                        long j2262 = j53;
                        this.J$5 = j2262;
                        long j2272 = j54;
                        this.J$6 = j2272;
                        long j2282 = j55;
                        this.J$7 = j2282;
                        this.label = 8;
                        objC4 = qeh.c((udd) objAwait4, this);
                        obj4 = obj3;
                        if (objC4 != obj4) {
                        }
                        break;
                    case 8:
                        long j383 = this.J$7;
                        long j384 = this.J$6;
                        long j385 = this.J$5;
                        long j386 = this.J$4;
                        long j387 = this.J$3;
                        long j388 = this.J$2;
                        j57 = this.J$1;
                        long j389 = this.J$0;
                        List<HealthOriginData> list27 = (List) this.L$14;
                        List<SleepDayBean> list28 = (List) this.L$13;
                        UserInfo userInfo9 = (UserInfo) this.L$12;
                        ypd ypdVar21 = (ypd) this.L$11;
                        Deferred deferred119 = (Deferred) this.L$10;
                        Deferred deferred120 = (Deferred) this.L$9;
                        Deferred deferred121 = (Deferred) this.L$8;
                        Deferred deferred122 = (Deferred) this.L$7;
                        Deferred deferred123 = (Deferred) this.L$6;
                        Deferred deferred124 = (Deferred) this.L$5;
                        Deferred deferred125 = (Deferred) this.L$4;
                        Deferred deferred126 = (Deferred) this.L$3;
                        Deferred deferred127 = (Deferred) this.L$2;
                        Deferred deferred128 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str11 = "await(...)";
                        j64 = j384;
                        j63 = j385;
                        j62 = j386;
                        j61 = j387;
                        j60 = j388;
                        list4 = list27;
                        userInfo = userInfo9;
                        ypdVar6 = ypdVar21;
                        deferred7 = deferred119;
                        deferred8 = deferred120;
                        deferred9 = deferred121;
                        deferred15 = deferred124;
                        objC4 = obj;
                        str12 = "awaitOnce(...)";
                        j58 = j383;
                        list3 = list28;
                        deferred19 = deferred125;
                        deferred16 = deferred126;
                        deferred14 = deferred127;
                        deferred17 = deferred128;
                        flowCollector2 = flowCollector6;
                        obj5 = coroutine_suspended;
                        j59 = j389;
                        deferred10 = deferred122;
                        deferred11 = deferred123;
                        long j2292 = j57;
                        Intrinsics.checkNotNullExpressionValue(objC4, str12);
                        list5 = (List) objC4;
                        this.L$0 = flowCollector2;
                        str13 = str12;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred19);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred15);
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.J$0 = j59;
                        long j2302 = j59;
                        this.J$1 = j2292;
                        long j2312 = j60;
                        this.J$2 = j2312;
                        long j2322 = j61;
                        this.J$3 = j2322;
                        long j2332 = j62;
                        this.J$4 = j2332;
                        long j2342 = j63;
                        this.J$5 = j2342;
                        long j2352 = j64;
                        this.J$6 = j2352;
                        this.J$7 = j58;
                        this.label = 9;
                        objAwait5 = deferred15.await(this);
                        obj6 = obj5;
                        if (objAwait5 != obj6) {
                        }
                        break;
                    case 9:
                        long j390 = this.J$7;
                        long j391 = this.J$6;
                        long j392 = this.J$5;
                        long j393 = this.J$4;
                        long j394 = this.J$3;
                        long j395 = this.J$2;
                        long j396 = this.J$1;
                        long j397 = this.J$0;
                        List<OsaResultBean> list29 = (List) this.L$15;
                        List<HealthOriginData> list30 = (List) this.L$14;
                        List<SleepDayBean> list31 = (List) this.L$13;
                        UserInfo userInfo10 = (UserInfo) this.L$12;
                        ypd ypdVar22 = (ypd) this.L$11;
                        Deferred deferred129 = (Deferred) this.L$10;
                        Deferred deferred130 = (Deferred) this.L$9;
                        Deferred deferred131 = (Deferred) this.L$8;
                        Deferred deferred132 = (Deferred) this.L$7;
                        Deferred deferred133 = (Deferred) this.L$6;
                        Deferred deferred134 = (Deferred) this.L$5;
                        deferred20 = (Deferred) this.L$4;
                        Deferred deferred135 = (Deferred) this.L$3;
                        Deferred deferred136 = (Deferred) this.L$2;
                        Deferred deferred137 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j72 = j391;
                        j71 = j392;
                        j70 = j393;
                        j69 = j394;
                        j65 = j390;
                        j68 = j395;
                        j67 = j396;
                        list4 = list30;
                        userInfo = userInfo10;
                        ypdVar6 = ypdVar22;
                        deferred7 = deferred129;
                        deferred8 = deferred130;
                        deferred9 = deferred131;
                        deferred14 = deferred136;
                        objAwait5 = obj;
                        obj7 = coroutine_suspended;
                        deferred17 = deferred137;
                        str14 = "await(...)";
                        list5 = list29;
                        deferred21 = deferred134;
                        deferred16 = deferred135;
                        flowCollector2 = flowCollector6;
                        str13 = "awaitOnce(...)";
                        j66 = j397;
                        list3 = list31;
                        deferred10 = deferred132;
                        deferred11 = deferred133;
                        Intrinsics.checkNotNullExpressionValue(objAwait5, str14);
                        this.L$0 = flowCollector2;
                        str15 = str14;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = deferred11;
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.J$0 = j66;
                        long j2362 = j66;
                        long j2372 = j67;
                        this.J$1 = j2372;
                        j73 = j2372;
                        long j2382 = j68;
                        this.J$2 = j2382;
                        long j2392 = j69;
                        this.J$3 = j2392;
                        long j2402 = j70;
                        this.J$4 = j2402;
                        long j2412 = j71;
                        this.J$5 = j2412;
                        long j2422 = j72;
                        this.J$6 = j2422;
                        long j2432 = j65;
                        this.J$7 = j2432;
                        this.label = 10;
                        objC5 = qeh.c((udd) objAwait5, this);
                        obj8 = obj7;
                        if (objC5 != obj8) {
                        }
                        return obj8;
                    case 10:
                        long j398 = this.J$7;
                        long j399 = this.J$6;
                        long j400 = this.J$5;
                        long j401 = this.J$4;
                        long j402 = this.J$3;
                        long j403 = this.J$2;
                        j73 = this.J$1;
                        long j404 = this.J$0;
                        List<OsaResultBean> list32 = (List) this.L$15;
                        List<HealthOriginData> list33 = (List) this.L$14;
                        List<SleepDayBean> list34 = (List) this.L$13;
                        UserInfo userInfo11 = (UserInfo) this.L$12;
                        ypd ypdVar23 = (ypd) this.L$11;
                        Deferred deferred138 = (Deferred) this.L$10;
                        Deferred deferred139 = (Deferred) this.L$9;
                        Deferred deferred140 = (Deferred) this.L$8;
                        Deferred deferred141 = (Deferred) this.L$7;
                        Deferred deferred142 = (Deferred) this.L$6;
                        Deferred deferred143 = (Deferred) this.L$5;
                        deferred20 = (Deferred) this.L$4;
                        Deferred deferred144 = (Deferred) this.L$3;
                        Deferred deferred145 = (Deferred) this.L$2;
                        Deferred deferred146 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j80 = j399;
                        j79 = j400;
                        j78 = j401;
                        j77 = j402;
                        j76 = j403;
                        list4 = list33;
                        userInfo = userInfo11;
                        ypdVar6 = ypdVar23;
                        deferred7 = deferred138;
                        deferred8 = deferred139;
                        deferred9 = deferred140;
                        objC5 = obj;
                        obj9 = coroutine_suspended;
                        str16 = "awaitOnce(...)";
                        j74 = j398;
                        list3 = list34;
                        deferred21 = deferred143;
                        deferred16 = deferred144;
                        deferred14 = deferred145;
                        deferred17 = deferred146;
                        str15 = "await(...)";
                        list5 = list32;
                        flowCollector2 = flowCollector6;
                        j75 = j404;
                        deferred10 = deferred141;
                        deferred11 = deferred142;
                        long j2442 = j73;
                        Intrinsics.checkNotNullExpressionValue(objC5, str16);
                        list6 = (List) objC5;
                        this.L$0 = flowCollector2;
                        str17 = str16;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred11);
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.J$0 = j75;
                        long j2452 = j75;
                        this.J$1 = j2442;
                        long j2462 = j76;
                        this.J$2 = j2462;
                        long j2472 = j77;
                        this.J$3 = j2472;
                        long j2482 = j78;
                        this.J$4 = j2482;
                        long j2492 = j79;
                        this.J$5 = j2492;
                        long j2502 = j80;
                        this.J$6 = j2502;
                        this.J$7 = j74;
                        this.label = 11;
                        objAwait6 = deferred11.await(this);
                        obj10 = obj9;
                        if (objAwait6 != obj10) {
                        }
                        break;
                    case 11:
                        long j405 = this.J$7;
                        long j406 = this.J$6;
                        long j407 = this.J$5;
                        long j408 = this.J$4;
                        long j409 = this.J$3;
                        long j410 = this.J$2;
                        long j411 = this.J$1;
                        long j412 = this.J$0;
                        List<HrvData> list35 = (List) this.L$16;
                        List<OsaResultBean> list36 = (List) this.L$15;
                        List<HealthOriginData> list37 = (List) this.L$14;
                        List<SleepDayBean> list38 = (List) this.L$13;
                        UserInfo userInfo12 = (UserInfo) this.L$12;
                        ypd ypdVar24 = (ypd) this.L$11;
                        Deferred deferred147 = (Deferred) this.L$10;
                        Deferred deferred148 = (Deferred) this.L$9;
                        Deferred deferred149 = (Deferred) this.L$8;
                        Deferred deferred150 = (Deferred) this.L$7;
                        Deferred deferred151 = (Deferred) this.L$6;
                        Deferred deferred152 = (Deferred) this.L$5;
                        Deferred deferred153 = (Deferred) this.L$4;
                        Deferred deferred154 = (Deferred) this.L$3;
                        Deferred deferred155 = (Deferred) this.L$2;
                        Deferred deferred156 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j88 = j406;
                        j87 = j407;
                        j86 = j408;
                        j85 = j409;
                        j81 = j405;
                        j84 = j410;
                        j83 = j411;
                        list6 = list35;
                        list4 = list37;
                        userInfo = userInfo12;
                        ypdVar6 = ypdVar24;
                        deferred7 = deferred147;
                        deferred8 = deferred148;
                        deferred9 = deferred149;
                        deferred22 = deferred151;
                        deferred16 = deferred154;
                        deferred14 = deferred155;
                        objAwait6 = obj;
                        obj11 = coroutine_suspended;
                        deferred17 = deferred156;
                        deferred21 = deferred152;
                        deferred20 = deferred153;
                        flowCollector2 = flowCollector6;
                        str17 = "awaitOnce(...)";
                        j82 = j412;
                        list3 = list38;
                        deferred10 = deferred150;
                        str18 = "await(...)";
                        list5 = list36;
                        Intrinsics.checkNotNullExpressionValue(objAwait6, str18);
                        this.L$0 = flowCollector2;
                        str19 = str18;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = deferred10;
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.J$0 = j82;
                        long j2512 = j82;
                        long j2522 = j83;
                        this.J$1 = j2522;
                        long j2532 = j84;
                        this.J$2 = j2532;
                        long j2542 = j85;
                        this.J$3 = j2542;
                        long j2552 = j86;
                        this.J$4 = j2552;
                        long j2562 = j87;
                        this.J$5 = j2562;
                        long j2572 = j88;
                        this.J$6 = j2572;
                        long j2582 = j81;
                        this.J$7 = j2582;
                        this.label = 12;
                        objC6 = qeh.c((udd) objAwait6, this);
                        obj8 = obj11;
                        if (objC6 != obj8) {
                        }
                        return obj8;
                    case 12:
                        long j413 = this.J$7;
                        long j414 = this.J$6;
                        long j415 = this.J$5;
                        long j416 = this.J$4;
                        long j417 = this.J$3;
                        long j418 = this.J$2;
                        long j419 = this.J$1;
                        long j420 = this.J$0;
                        List<HrvData> list39 = (List) this.L$16;
                        List<OsaResultBean> list40 = (List) this.L$15;
                        List<HealthOriginData> list41 = (List) this.L$14;
                        List<SleepDayBean> list42 = (List) this.L$13;
                        UserInfo userInfo13 = (UserInfo) this.L$12;
                        ypd ypdVar25 = (ypd) this.L$11;
                        Deferred deferred157 = (Deferred) this.L$10;
                        Deferred deferred158 = (Deferred) this.L$9;
                        Deferred deferred159 = (Deferred) this.L$8;
                        Deferred deferred160 = (Deferred) this.L$7;
                        Deferred deferred161 = (Deferred) this.L$6;
                        Deferred deferred162 = (Deferred) this.L$5;
                        Deferred deferred163 = (Deferred) this.L$4;
                        Deferred deferred164 = (Deferred) this.L$3;
                        Deferred deferred165 = (Deferred) this.L$2;
                        Deferred deferred166 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j96 = j414;
                        j95 = j415;
                        j94 = j416;
                        j93 = j417;
                        j92 = j418;
                        j91 = j419;
                        list6 = list39;
                        list4 = list41;
                        userInfo = userInfo13;
                        ypdVar6 = ypdVar25;
                        deferred7 = deferred157;
                        deferred8 = deferred158;
                        deferred9 = deferred159;
                        deferred22 = deferred161;
                        deferred16 = deferred164;
                        obj12 = coroutine_suspended;
                        str19 = "await(...)";
                        str20 = "awaitOnce(...)";
                        j89 = j413;
                        list5 = list40;
                        list3 = list42;
                        deferred14 = deferred165;
                        deferred17 = deferred166;
                        flowCollector2 = flowCollector6;
                        j90 = j420;
                        deferred10 = deferred160;
                        objC6 = obj;
                        deferred21 = deferred162;
                        deferred20 = deferred163;
                        Intrinsics.checkNotNullExpressionValue(objC6, str20);
                        list7 = (List) objC6;
                        this.L$0 = flowCollector2;
                        str21 = str20;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred10);
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.J$0 = j90;
                        long j2592 = j90;
                        long j2602 = j91;
                        this.J$1 = j2602;
                        long j2612 = j92;
                        this.J$2 = j2612;
                        long j2622 = j93;
                        this.J$3 = j2622;
                        long j2632 = j94;
                        this.J$4 = j2632;
                        long j2642 = j95;
                        this.J$5 = j2642;
                        long j2652 = j96;
                        this.J$6 = j2652;
                        this.J$7 = j89;
                        this.label = 13;
                        objAwait7 = deferred10.await(this);
                        obj13 = obj12;
                        if (objAwait7 != obj13) {
                        }
                        break;
                    case 13:
                        long j421 = this.J$7;
                        long j422 = this.J$6;
                        long j423 = this.J$5;
                        long j424 = this.J$4;
                        long j425 = this.J$3;
                        long j426 = this.J$2;
                        long j427 = this.J$1;
                        long j428 = this.J$0;
                        List<SensorOsaData> list43 = (List) this.L$17;
                        List<HrvData> list44 = (List) this.L$16;
                        List<OsaResultBean> list45 = (List) this.L$15;
                        List<HealthOriginData> list46 = (List) this.L$14;
                        List<SleepDayBean> list47 = (List) this.L$13;
                        UserInfo userInfo14 = (UserInfo) this.L$12;
                        ypd ypdVar26 = (ypd) this.L$11;
                        Deferred deferred167 = (Deferred) this.L$10;
                        Deferred deferred168 = (Deferred) this.L$9;
                        Deferred deferred169 = (Deferred) this.L$8;
                        Deferred deferred170 = (Deferred) this.L$7;
                        Deferred deferred171 = (Deferred) this.L$6;
                        Deferred deferred172 = (Deferred) this.L$5;
                        Deferred deferred173 = (Deferred) this.L$4;
                        Deferred deferred174 = (Deferred) this.L$3;
                        Deferred deferred175 = (Deferred) this.L$2;
                        Deferred deferred176 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j104 = j422;
                        j103 = j423;
                        j102 = j424;
                        j101 = j425;
                        j97 = j421;
                        j100 = j426;
                        j99 = j427;
                        list6 = list44;
                        list4 = list46;
                        userInfo = userInfo14;
                        ypdVar6 = ypdVar26;
                        deferred7 = deferred167;
                        deferred8 = deferred168;
                        deferred9 = deferred169;
                        deferred23 = deferred170;
                        deferred22 = deferred171;
                        deferred20 = deferred173;
                        deferred16 = deferred174;
                        deferred14 = deferred175;
                        objAwait7 = obj;
                        obj14 = coroutine_suspended;
                        deferred17 = deferred176;
                        deferred21 = deferred172;
                        flowCollector2 = flowCollector6;
                        str21 = "awaitOnce(...)";
                        j98 = j428;
                        list7 = list43;
                        list3 = list47;
                        str22 = "await(...)";
                        list5 = list45;
                        Intrinsics.checkNotNullExpressionValue(objAwait7, str22);
                        this.L$0 = flowCollector2;
                        str23 = str22;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = deferred9;
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.J$0 = j98;
                        long j2662 = j98;
                        long j2672 = j99;
                        this.J$1 = j2672;
                        long j2682 = j100;
                        this.J$2 = j2682;
                        long j2692 = j101;
                        this.J$3 = j2692;
                        long j2702 = j102;
                        this.J$4 = j2702;
                        long j2712 = j103;
                        this.J$5 = j2712;
                        long j2722 = j104;
                        this.J$6 = j2722;
                        long j2732 = j97;
                        this.J$7 = j2732;
                        this.label = 14;
                        objC7 = qeh.c((udd) objAwait7, this);
                        obj8 = obj14;
                        if (objC7 != obj8) {
                        }
                        return obj8;
                    case 14:
                        long j429 = this.J$7;
                        long j430 = this.J$6;
                        long j431 = this.J$5;
                        long j432 = this.J$4;
                        long j433 = this.J$3;
                        long j434 = this.J$2;
                        long j435 = this.J$1;
                        long j436 = this.J$0;
                        List<SensorOsaData> list48 = (List) this.L$17;
                        List<HrvData> list49 = (List) this.L$16;
                        List<OsaResultBean> list50 = (List) this.L$15;
                        List<HealthOriginData> list51 = (List) this.L$14;
                        List<SleepDayBean> list52 = (List) this.L$13;
                        UserInfo userInfo15 = (UserInfo) this.L$12;
                        ypd ypdVar27 = (ypd) this.L$11;
                        Deferred deferred177 = (Deferred) this.L$10;
                        Deferred deferred178 = (Deferred) this.L$9;
                        Deferred deferred179 = (Deferred) this.L$8;
                        Deferred deferred180 = (Deferred) this.L$7;
                        Deferred deferred181 = (Deferred) this.L$6;
                        deferred24 = (Deferred) this.L$5;
                        Deferred deferred182 = (Deferred) this.L$4;
                        Deferred deferred183 = (Deferred) this.L$3;
                        Deferred deferred184 = (Deferred) this.L$2;
                        Deferred deferred185 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j112 = j430;
                        j111 = j431;
                        j110 = j432;
                        j109 = j433;
                        j108 = j434;
                        j107 = j435;
                        list6 = list49;
                        list4 = list51;
                        userInfo = userInfo15;
                        ypdVar6 = ypdVar27;
                        deferred7 = deferred177;
                        deferred8 = deferred178;
                        deferred9 = deferred179;
                        deferred23 = deferred180;
                        deferred22 = deferred181;
                        deferred20 = deferred182;
                        deferred16 = deferred183;
                        obj15 = coroutine_suspended;
                        str23 = "await(...)";
                        str24 = "awaitOnce(...)";
                        j105 = j429;
                        list5 = list50;
                        list3 = list52;
                        deferred14 = deferred184;
                        deferred17 = deferred185;
                        flowCollector2 = flowCollector6;
                        j106 = j436;
                        list7 = list48;
                        objC7 = obj;
                        Intrinsics.checkNotNullExpressionValue(objC7, str24);
                        list8 = (List) objC7;
                        this.L$0 = flowCollector2;
                        str25 = str24;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred9);
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.J$0 = j106;
                        long j2742 = j106;
                        long j2752 = j107;
                        this.J$1 = j2752;
                        long j2762 = j108;
                        this.J$2 = j2762;
                        long j2772 = j109;
                        this.J$3 = j2772;
                        long j2782 = j110;
                        this.J$4 = j2782;
                        long j2792 = j111;
                        this.J$5 = j2792;
                        long j2802 = j112;
                        this.J$6 = j2802;
                        this.J$7 = j105;
                        this.label = 15;
                        objAwait8 = deferred9.await(this);
                        obj16 = obj15;
                        if (objAwait8 != obj16) {
                        }
                        break;
                    case 15:
                        long j437 = this.J$7;
                        long j438 = this.J$6;
                        long j439 = this.J$5;
                        long j440 = this.J$4;
                        long j441 = this.J$3;
                        long j442 = this.J$2;
                        long j443 = this.J$1;
                        long j444 = this.J$0;
                        List<SnoreFeature> list53 = (List) this.L$18;
                        List<SensorOsaData> list54 = (List) this.L$17;
                        List<HrvData> list55 = (List) this.L$16;
                        List<OsaResultBean> list56 = (List) this.L$15;
                        List<HealthOriginData> list57 = (List) this.L$14;
                        List<SleepDayBean> list58 = (List) this.L$13;
                        UserInfo userInfo16 = (UserInfo) this.L$12;
                        ypd ypdVar28 = (ypd) this.L$11;
                        Deferred deferred186 = (Deferred) this.L$10;
                        Deferred deferred187 = (Deferred) this.L$9;
                        Deferred deferred188 = (Deferred) this.L$8;
                        Deferred deferred189 = (Deferred) this.L$7;
                        Deferred deferred190 = (Deferred) this.L$6;
                        Deferred deferred191 = (Deferred) this.L$5;
                        Deferred deferred192 = (Deferred) this.L$4;
                        Deferred deferred193 = (Deferred) this.L$3;
                        Deferred deferred194 = (Deferred) this.L$2;
                        Deferred deferred195 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j120 = j438;
                        j119 = j439;
                        j118 = j440;
                        j117 = j441;
                        j113 = j437;
                        j116 = j442;
                        j115 = j443;
                        list6 = list55;
                        list4 = list57;
                        userInfo = userInfo16;
                        ypdVar6 = ypdVar28;
                        deferred7 = deferred186;
                        deferred8 = deferred187;
                        deferred23 = deferred189;
                        deferred22 = deferred190;
                        deferred24 = deferred191;
                        deferred20 = deferred192;
                        deferred14 = deferred194;
                        objAwait8 = obj;
                        obj17 = coroutine_suspended;
                        deferred17 = deferred195;
                        str26 = "await(...)";
                        list5 = list56;
                        deferred25 = deferred188;
                        deferred16 = deferred193;
                        flowCollector2 = flowCollector6;
                        j114 = j444;
                        list8 = list53;
                        list7 = list54;
                        str25 = "awaitOnce(...)";
                        list3 = list58;
                        Intrinsics.checkNotNullExpressionValue(objAwait8, str26);
                        this.L$0 = flowCollector2;
                        str27 = str26;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                        this.L$9 = deferred8;
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.J$0 = j114;
                        long j2812 = j114;
                        long j2822 = j115;
                        this.J$1 = j2822;
                        long j2832 = j116;
                        this.J$2 = j2832;
                        long j2842 = j117;
                        this.J$3 = j2842;
                        long j2852 = j118;
                        this.J$4 = j2852;
                        long j2862 = j119;
                        this.J$5 = j2862;
                        long j2872 = j120;
                        this.J$6 = j2872;
                        long j2882 = j113;
                        this.J$7 = j2882;
                        this.label = 16;
                        objC8 = qeh.c((udd) objAwait8, this);
                        obj8 = obj17;
                        if (objC8 != obj8) {
                        }
                        return obj8;
                    case 16:
                        long j445 = this.J$7;
                        long j446 = this.J$6;
                        long j447 = this.J$5;
                        long j448 = this.J$4;
                        long j449 = this.J$3;
                        long j450 = this.J$2;
                        long j451 = this.J$1;
                        long j452 = this.J$0;
                        List<SnoreFeature> list59 = (List) this.L$18;
                        List<SensorOsaData> list60 = (List) this.L$17;
                        List<HrvData> list61 = (List) this.L$16;
                        List<OsaResultBean> list62 = (List) this.L$15;
                        List<HealthOriginData> list63 = (List) this.L$14;
                        List<SleepDayBean> list64 = (List) this.L$13;
                        UserInfo userInfo17 = (UserInfo) this.L$12;
                        ypd ypdVar29 = (ypd) this.L$11;
                        Deferred deferred196 = (Deferred) this.L$10;
                        Deferred deferred197 = (Deferred) this.L$9;
                        Deferred deferred198 = (Deferred) this.L$8;
                        Deferred deferred199 = (Deferred) this.L$7;
                        Deferred deferred200 = (Deferred) this.L$6;
                        Deferred deferred201 = (Deferred) this.L$5;
                        Deferred deferred202 = (Deferred) this.L$4;
                        Deferred deferred203 = (Deferred) this.L$3;
                        Deferred deferred204 = (Deferred) this.L$2;
                        Deferred deferred205 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j128 = j446;
                        j127 = j447;
                        j126 = j448;
                        j125 = j449;
                        j124 = j450;
                        j123 = j451;
                        list6 = list61;
                        list4 = list63;
                        userInfo = userInfo17;
                        ypdVar6 = ypdVar29;
                        deferred7 = deferred196;
                        deferred8 = deferred197;
                        deferred23 = deferred199;
                        deferred22 = deferred200;
                        deferred24 = deferred201;
                        deferred20 = deferred202;
                        objC8 = obj;
                        obj18 = coroutine_suspended;
                        str27 = "await(...)";
                        str28 = "awaitOnce(...)";
                        j121 = j445;
                        list5 = list62;
                        list3 = list64;
                        deferred25 = deferred198;
                        deferred16 = deferred203;
                        deferred14 = deferred204;
                        deferred17 = deferred205;
                        flowCollector2 = flowCollector6;
                        j122 = j452;
                        list8 = list59;
                        list7 = list60;
                        Intrinsics.checkNotNullExpressionValue(objC8, str28);
                        list9 = (List) objC8;
                        this.L$0 = flowCollector2;
                        str29 = str28;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred8);
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.L$19 = list9;
                        this.J$0 = j122;
                        long j2892 = j122;
                        long j2902 = j123;
                        this.J$1 = j2902;
                        long j2912 = j124;
                        this.J$2 = j2912;
                        long j2922 = j125;
                        this.J$3 = j2922;
                        long j2932 = j126;
                        this.J$4 = j2932;
                        long j2942 = j127;
                        this.J$5 = j2942;
                        long j2952 = j128;
                        this.J$6 = j2952;
                        this.J$7 = j121;
                        this.label = 17;
                        objAwait9 = deferred8.await(this);
                        obj19 = obj18;
                        if (objAwait9 != obj19) {
                        }
                        break;
                    case 17:
                        long j453 = this.J$7;
                        long j454 = this.J$6;
                        long j455 = this.J$5;
                        long j456 = this.J$4;
                        long j457 = this.J$3;
                        long j458 = this.J$2;
                        long j459 = this.J$1;
                        long j460 = this.J$0;
                        List<SleepIndex> list65 = (List) this.L$19;
                        List<SnoreFeature> list66 = (List) this.L$18;
                        List<SensorOsaData> list67 = (List) this.L$17;
                        List<HrvData> list68 = (List) this.L$16;
                        List<OsaResultBean> list69 = (List) this.L$15;
                        List<HealthOriginData> list70 = (List) this.L$14;
                        List<SleepDayBean> list71 = (List) this.L$13;
                        UserInfo userInfo18 = (UserInfo) this.L$12;
                        ypd ypdVar30 = (ypd) this.L$11;
                        Deferred deferred206 = (Deferred) this.L$10;
                        Deferred deferred207 = (Deferred) this.L$9;
                        Deferred deferred208 = (Deferred) this.L$8;
                        Deferred deferred209 = (Deferred) this.L$7;
                        Deferred deferred210 = (Deferred) this.L$6;
                        Deferred deferred211 = (Deferred) this.L$5;
                        Deferred deferred212 = (Deferred) this.L$4;
                        Deferred deferred213 = (Deferred) this.L$3;
                        Deferred deferred214 = (Deferred) this.L$2;
                        Deferred deferred215 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j136 = j454;
                        j135 = j455;
                        j134 = j456;
                        j133 = j457;
                        j129 = j453;
                        j132 = j458;
                        j131 = j459;
                        list9 = list65;
                        list6 = list68;
                        list4 = list70;
                        userInfo = userInfo18;
                        ypdVar6 = ypdVar30;
                        deferred7 = deferred206;
                        deferred26 = deferred207;
                        deferred23 = deferred209;
                        deferred22 = deferred210;
                        deferred24 = deferred211;
                        deferred16 = deferred213;
                        deferred14 = deferred214;
                        objAwait9 = obj;
                        obj20 = coroutine_suspended;
                        deferred17 = deferred215;
                        str30 = "await(...)";
                        str29 = "awaitOnce(...)";
                        list5 = list69;
                        list3 = list71;
                        deferred25 = deferred208;
                        deferred20 = deferred212;
                        flowCollector2 = flowCollector6;
                        j130 = j460;
                        list8 = list66;
                        list7 = list67;
                        Intrinsics.checkNotNullExpressionValue(objAwait9, str30);
                        this.L$0 = flowCollector2;
                        str31 = str30;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                        this.L$10 = deferred7;
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.L$19 = list9;
                        this.J$0 = j130;
                        long j2962 = j130;
                        long j2972 = j131;
                        this.J$1 = j2972;
                        long j2982 = j132;
                        this.J$2 = j2982;
                        long j2992 = j133;
                        this.J$3 = j2992;
                        long j3002 = j134;
                        this.J$4 = j3002;
                        long j3012 = j135;
                        this.J$5 = j3012;
                        long j3022 = j136;
                        this.J$6 = j3022;
                        long j3032 = j129;
                        this.J$7 = j3032;
                        this.label = 18;
                        objC9 = qeh.c((udd) objAwait9, this);
                        obj8 = obj20;
                        if (objC9 != obj8) {
                        }
                        return obj8;
                    case 18:
                        long j461 = this.J$7;
                        long j462 = this.J$6;
                        long j463 = this.J$5;
                        long j464 = this.J$4;
                        long j465 = this.J$3;
                        long j466 = this.J$2;
                        long j467 = this.J$1;
                        long j468 = this.J$0;
                        List<SleepIndex> list72 = (List) this.L$19;
                        List<SnoreFeature> list73 = (List) this.L$18;
                        List<SensorOsaData> list74 = (List) this.L$17;
                        List<HrvData> list75 = (List) this.L$16;
                        List<OsaResultBean> list76 = (List) this.L$15;
                        List<HealthOriginData> list77 = (List) this.L$14;
                        List<SleepDayBean> list78 = (List) this.L$13;
                        UserInfo userInfo19 = (UserInfo) this.L$12;
                        ypd ypdVar31 = (ypd) this.L$11;
                        Deferred deferred216 = (Deferred) this.L$10;
                        Deferred deferred217 = (Deferred) this.L$9;
                        Deferred deferred218 = (Deferred) this.L$8;
                        Deferred deferred219 = (Deferred) this.L$7;
                        Deferred deferred220 = (Deferred) this.L$6;
                        Deferred deferred221 = (Deferred) this.L$5;
                        Deferred deferred222 = (Deferred) this.L$4;
                        Deferred deferred223 = (Deferred) this.L$3;
                        Deferred deferred224 = (Deferred) this.L$2;
                        Deferred deferred225 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j142 = j462;
                        j141 = j463;
                        j140 = j464;
                        j139 = j465;
                        j138 = j466;
                        j137 = j467;
                        list9 = list72;
                        list6 = list75;
                        list4 = list77;
                        userInfo = userInfo19;
                        ypdVar6 = ypdVar31;
                        deferred7 = deferred216;
                        deferred26 = deferred217;
                        deferred23 = deferred219;
                        deferred22 = deferred220;
                        deferred24 = deferred221;
                        deferred16 = deferred223;
                        objC9 = obj;
                        obj21 = coroutine_suspended;
                        str31 = "await(...)";
                        str32 = "awaitOnce(...)";
                        j143 = j461;
                        list5 = list76;
                        list3 = list78;
                        deferred25 = deferred218;
                        deferred20 = deferred222;
                        deferred14 = deferred224;
                        deferred17 = deferred225;
                        flowCollector2 = flowCollector6;
                        j144 = j468;
                        list8 = list73;
                        list7 = list74;
                        Intrinsics.checkNotNullExpressionValue(objC9, str32);
                        list10 = (List) objC9;
                        this.L$0 = flowCollector2;
                        str33 = str32;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred23);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred7);
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.L$19 = list9;
                        this.L$20 = list10;
                        this.J$0 = j144;
                        long j3042 = j144;
                        long j3052 = j137;
                        this.J$1 = j3052;
                        long j3062 = j138;
                        this.J$2 = j3062;
                        long j3072 = j139;
                        this.J$3 = j3072;
                        long j3082 = j140;
                        this.J$4 = j3082;
                        long j3092 = j141;
                        this.J$5 = j3092;
                        long j3102 = j142;
                        this.J$6 = j3102;
                        this.J$7 = j143;
                        this.label = 19;
                        objAwait10 = deferred7.await(this);
                        obj22 = obj21;
                        if (objAwait10 != obj22) {
                        }
                        break;
                    case 19:
                        long j469 = this.J$7;
                        long j470 = this.J$6;
                        long j471 = this.J$5;
                        long j472 = this.J$4;
                        long j473 = this.J$3;
                        long j474 = this.J$2;
                        long j475 = this.J$1;
                        long j476 = this.J$0;
                        List<SnoreOsaModel> list79 = (List) this.L$20;
                        List<SleepIndex> list80 = (List) this.L$19;
                        List<SnoreFeature> list81 = (List) this.L$18;
                        List<SensorOsaData> list82 = (List) this.L$17;
                        List<HrvData> list83 = (List) this.L$16;
                        List<OsaResultBean> list84 = (List) this.L$15;
                        List<HealthOriginData> list85 = (List) this.L$14;
                        List<SleepDayBean> list86 = (List) this.L$13;
                        UserInfo userInfo20 = (UserInfo) this.L$12;
                        ypd ypdVar32 = (ypd) this.L$11;
                        Deferred deferred226 = (Deferred) this.L$10;
                        Deferred deferred227 = (Deferred) this.L$9;
                        Deferred deferred228 = (Deferred) this.L$8;
                        deferred28 = (Deferred) this.L$7;
                        Deferred deferred229 = (Deferred) this.L$6;
                        Deferred deferred230 = (Deferred) this.L$5;
                        Deferred deferred231 = (Deferred) this.L$4;
                        Deferred deferred232 = (Deferred) this.L$3;
                        Deferred deferred233 = (Deferred) this.L$2;
                        Deferred deferred234 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j152 = j470;
                        j151 = j471;
                        j150 = j472;
                        j149 = j473;
                        j145 = j469;
                        j148 = j474;
                        j147 = j475;
                        list10 = list79;
                        list9 = list80;
                        list6 = list83;
                        list4 = list85;
                        userInfo = userInfo20;
                        ypdVar6 = ypdVar32;
                        deferred27 = deferred226;
                        deferred26 = deferred227;
                        deferred22 = deferred229;
                        deferred20 = deferred231;
                        deferred16 = deferred232;
                        deferred14 = deferred233;
                        objAwait10 = obj;
                        deferred17 = deferred234;
                        str34 = "await(...)";
                        str33 = "awaitOnce(...)";
                        list5 = list84;
                        list3 = list86;
                        deferred25 = deferred228;
                        deferred24 = deferred230;
                        flowCollector2 = flowCollector6;
                        obj23 = coroutine_suspended;
                        j146 = j476;
                        list8 = list81;
                        list7 = list82;
                        Intrinsics.checkNotNullExpressionValue(objAwait10, str34);
                        this.L$0 = flowCollector2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred16);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred22);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred28);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred26);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred27);
                        this.L$11 = ypdVar6;
                        this.L$12 = userInfo;
                        this.L$13 = list3;
                        this.L$14 = list4;
                        this.L$15 = list5;
                        this.L$16 = list6;
                        this.L$17 = list7;
                        this.L$18 = list8;
                        this.L$19 = list9;
                        this.L$20 = list10;
                        this.J$0 = j146;
                        long j3112 = j146;
                        long j3122 = j147;
                        this.J$1 = j3122;
                        long j3132 = j148;
                        this.J$2 = j3132;
                        long j3142 = j149;
                        this.J$3 = j3142;
                        long j3152 = j150;
                        this.J$4 = j3152;
                        long j3162 = j151;
                        this.J$5 = j3162;
                        long j3172 = j152;
                        this.J$6 = j3172;
                        long j3182 = j145;
                        this.J$7 = j3182;
                        this.label = 20;
                        objC10 = qeh.c((udd) objAwait10, this);
                        obj8 = obj23;
                        if (objC10 != obj8) {
                        }
                        return obj8;
                    case 20:
                        long j477 = this.J$7;
                        long j478 = this.J$6;
                        long j479 = this.J$5;
                        long j480 = this.J$4;
                        long j481 = this.J$3;
                        long j482 = this.J$2;
                        long j483 = this.J$1;
                        long j484 = this.J$0;
                        List<SnoreOsaModel> list87 = (List) this.L$20;
                        List<SleepIndex> list88 = (List) this.L$19;
                        List<SnoreFeature> list89 = (List) this.L$18;
                        List<SensorOsaData> list90 = (List) this.L$17;
                        List<HrvData> list91 = (List) this.L$16;
                        list13 = (List) this.L$15;
                        List<HealthOriginData> list92 = (List) this.L$14;
                        List<SleepDayBean> list93 = (List) this.L$13;
                        UserInfo userInfo21 = (UserInfo) this.L$12;
                        ypd ypdVar33 = (ypd) this.L$11;
                        Deferred deferred235 = (Deferred) this.L$10;
                        Deferred deferred236 = (Deferred) this.L$9;
                        Deferred deferred237 = (Deferred) this.L$8;
                        Deferred deferred238 = (Deferred) this.L$7;
                        deferred33 = (Deferred) this.L$6;
                        Deferred deferred239 = (Deferred) this.L$5;
                        Deferred deferred240 = (Deferred) this.L$4;
                        deferred34 = (Deferred) this.L$3;
                        Deferred deferred241 = (Deferred) this.L$2;
                        Deferred deferred242 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        list12 = list89;
                        userInfo2 = userInfo21;
                        list11 = list90;
                        list17 = list93;
                        list16 = list91;
                        list18 = list92;
                        j156 = j481;
                        objC10 = obj;
                        j160 = j479;
                        deferred29 = deferred235;
                        deferred32 = deferred238;
                        deferred24 = deferred239;
                        str35 = "awaitOnce(...)";
                        list15 = list87;
                        deferred30 = deferred237;
                        deferred20 = deferred240;
                        deferred31 = deferred236;
                        flowCollector2 = flowCollector6;
                        obj8 = coroutine_suspended;
                        j158 = j480;
                        j154 = j484;
                        j153 = j477;
                        deferred14 = deferred241;
                        deferred17 = deferred242;
                        list14 = list88;
                        j159 = j483;
                        ypdVar7 = ypdVar33;
                        j157 = j478;
                        j155 = j482;
                        Intrinsics.checkNotNullExpressionValue(objC10, str35);
                        zpdVarD = ypdVar7.d(j157, j153, userInfo2, list17, list18, list13, list16, list11, list12, list14, list15, (List) objC10);
                        deferred35 = deferred29;
                        if (zpdVarD != null) {
                            break;
                        }
                        long j3192 = j154;
                        flowCollector3 = flowCollector2;
                        long j3202 = j160;
                        long j3212 = j158;
                        obj24 = obj8;
                        j161 = j155;
                        j162 = j156;
                        j163 = j3202;
                        j164 = j3212;
                        j165 = j3192;
                        deferred36 = deferred32;
                        deferred37 = deferred31;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred36);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred37);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(zpdVarD);
                        this.L$12 = null;
                        this.L$13 = null;
                        this.L$14 = null;
                        this.L$15 = null;
                        this.L$16 = null;
                        this.L$17 = null;
                        this.L$18 = null;
                        this.L$19 = null;
                        this.L$20 = null;
                        this.J$0 = j165;
                        this.J$1 = j159;
                        this.J$2 = j161;
                        this.J$3 = j162;
                        this.J$4 = j164;
                        this.J$5 = j163;
                        this.label = 23;
                        objEmit = flowCollector3.emit(zpdVarD, this);
                        obj27 = obj24;
                        if (objEmit == obj27) {
                        }
                        return Unit.INSTANCE;
                    case 21:
                        long j485 = this.J$6;
                        int i2 = this.I$0;
                        long j486 = this.J$5;
                        long j487 = this.J$4;
                        long j488 = this.J$3;
                        long j489 = this.J$2;
                        long j490 = this.J$1;
                        long j491 = this.J$0;
                        zpd zpdVar4 = (zpd) this.L$15;
                        ypd ypdVar34 = (ypd) this.L$14;
                        DeviceMsgBean deviceMsgBean3 = (DeviceMsgBean) this.L$13;
                        DeviceMsgBean deviceMsgBean4 = (DeviceMsgBean) this.L$12;
                        zpd zpdVar5 = (zpd) this.L$11;
                        Deferred deferred243 = (Deferred) this.L$10;
                        Deferred deferred244 = (Deferred) this.L$9;
                        Deferred deferred245 = (Deferred) this.L$8;
                        deferred40 = (Deferred) this.L$7;
                        deferred43 = (Deferred) this.L$6;
                        deferred42 = (Deferred) this.L$5;
                        deferred41 = (Deferred) this.L$4;
                        deferred44 = (Deferred) this.L$3;
                        Deferred deferred246 = (Deferred) this.L$2;
                        Deferred deferred247 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        deferred31 = deferred244;
                        deferred30 = deferred245;
                        obj26 = coroutine_suspended;
                        objWithContext = obj;
                        deviceMsgBean2 = deviceMsgBean3;
                        str36 = "awaitOnce(...)";
                        flowCollector4 = flowCollector6;
                        zpdVar = zpdVar4;
                        deferred17 = deferred247;
                        ypdVar8 = ypdVar34;
                        j173 = j488;
                        j171 = j489;
                        i = i2;
                        j174 = j491;
                        deviceMsgBean = deviceMsgBean4;
                        zpdVarD = zpdVar5;
                        j169 = j486;
                        j172 = j490;
                        deferred35 = deferred243;
                        j170 = j485;
                        deferred14 = deferred246;
                        j168 = j487;
                        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                        flowCollector5 = flowCollector4;
                        this.L$0 = flowCollector5;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred44);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred41);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred42);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred40);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred31);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                        this.L$11 = zpdVarD;
                        this.L$12 = deviceMsgBean;
                        this.L$13 = SpillingKt.nullOutSpilledVariable(deviceMsgBean2);
                        this.L$14 = ypdVar8;
                        this.L$15 = zpdVar;
                        this.J$0 = j174;
                        this.J$1 = j172;
                        this.J$2 = j171;
                        this.J$3 = j173;
                        long j3292 = j173;
                        this.J$4 = j168;
                        this.J$5 = j169;
                        this.I$0 = i;
                        this.J$6 = j170;
                        this.label = 22;
                        objC11 = qeh.c((udd) objWithContext, this);
                        obj25 = obj26;
                        if (objC11 != obj25) {
                        }
                        return obj25;
                    case 22:
                        long j492 = this.J$5;
                        long j493 = this.J$4;
                        j175 = this.J$3;
                        j161 = this.J$2;
                        long j494 = this.J$1;
                        j165 = this.J$0;
                        zpdVar3 = (zpd) this.L$15;
                        ypdVar9 = (ypd) this.L$14;
                        j166 = j492;
                        zpd zpdVar6 = (zpd) this.L$11;
                        deferred45 = (Deferred) this.L$10;
                        zpdVar2 = zpdVar6;
                        deferred46 = (Deferred) this.L$9;
                        Deferred deferred248 = (Deferred) this.L$8;
                        deferred36 = (Deferred) this.L$7;
                        Deferred deferred249 = (Deferred) this.L$6;
                        Deferred deferred250 = (Deferred) this.L$5;
                        Deferred deferred251 = (Deferred) this.L$4;
                        Deferred deferred252 = (Deferred) this.L$3;
                        Deferred deferred253 = (Deferred) this.L$2;
                        Deferred deferred254 = (Deferred) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        j168 = j493;
                        deferred30 = deferred248;
                        deferred43 = deferred249;
                        deferred42 = deferred250;
                        deferred41 = deferred251;
                        deferred44 = deferred252;
                        deferred14 = deferred253;
                        deferred17 = deferred254;
                        j176 = j494;
                        flowCollector5 = flowCollector6;
                        obj25 = coroutine_suspended;
                        objC11 = obj;
                        Intrinsics.checkNotNullExpressionValue(objC11, str37);
                        zpdVar3.q(ypdVar9.l((List) objC11));
                        j156 = j175;
                        flowCollector3 = flowCollector5;
                        zpdVarD = zpdVar2;
                        deferred39 = deferred46;
                        deferred33 = deferred43;
                        deferred34 = deferred44;
                        j167 = j168;
                        deferred38 = deferred45;
                        j159 = j176;
                        deferred24 = deferred42;
                        deferred20 = deferred41;
                        obj24 = obj25;
                        deferred37 = deferred39;
                        j162 = j156;
                        long j32622 = j166;
                        deferred35 = deferred38;
                        j164 = j167;
                        j163 = j32622;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred17);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred14);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred34);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred20);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred36);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred30);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred37);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(deferred35);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(zpdVarD);
                        this.L$12 = null;
                        this.L$13 = null;
                        this.L$14 = null;
                        this.L$15 = null;
                        this.L$16 = null;
                        this.L$17 = null;
                        this.L$18 = null;
                        this.L$19 = null;
                        this.L$20 = null;
                        this.J$0 = j165;
                        this.J$1 = j159;
                        this.J$2 = j161;
                        this.J$3 = j162;
                        this.J$4 = j164;
                        this.J$5 = j163;
                        this.label = 23;
                        objEmit = flowCollector3.emit(zpdVarD, this);
                        obj27 = obj24;
                        if (objEmit == obj27) {
                        }
                        return Unit.INSTANCE;
                    case 23:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super zpd> flowCollector, Continuation<? super Unit> continuation) {
                return ((C03881) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineScope coroutineScope, OsaProcess osaProcess, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$withTimeoutOrNull = coroutineScope;
            this.this$0 = osaProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$withTimeoutOrNull, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(OsaTimeProcess.SleepNeedSyncTime sleepNeedSyncTime, Continuation<? super Flow<zpd>> continuation) {
            return ((AnonymousClass1) create(sleepNeedSyncTime, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OsaTimeProcess.SleepNeedSyncTime sleepNeedSyncTime = (OsaTimeProcess.SleepNeedSyncTime) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            wv8 wv8Var = wv8.a;
            f2b.o("OsaProcess", "calculate: ,startTime: " + wv8Var.x(sleepNeedSyncTime.getStartDayTime(), "yyyy/MM/dd HH:mm:ss") + ",endTime: " + wv8Var.x(sleepNeedSyncTime.getEndDayTime(), "yyyy/MM/dd HH:mm:ss"));
            return FlowKt.flow(new C03881(sleepNeedSyncTime, this.$$this$withTimeoutOrNull, this.this$0, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(OsaTimeProcess.SleepNeedSyncTime sleepNeedSyncTime, Continuation<? super Flow<? extends zpd>> continuation) {
            return invoke2(sleepNeedSyncTime, (Continuation<? super Flow<zpd>>) continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "e", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$10", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$10, reason: invalid class name */
    public static final class AnonymousClass10 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f2b.o("OsaProcess", "error:" + th.getMessage());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(continuation);
            anonymousClass10.L$0 = th;
            return anonymousClass10.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/zpd;", "it", "Lkotlinx/coroutines/flow/Flow;", "Lcom/oplus/aiunit/vision/jrd;", "<anonymous>", "(Lcom/oplus/aiunit/vision/zpd;)Lkotlinx/coroutines/flow/Flow;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$3", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<zpd, Continuation<? super Flow<? extends jrd>>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OsaProcess this$0;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/oplus/aiunit/vision/jrd;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$3$1", f = "OsaProcess.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {201, 205, 210}, m = "invokeSuspend", n = {"$this$flow", "algOsaResultBean", "$this$flow", "algOsaResultBean", "$this$flow", "algOsaResultBean", "osaSpo2ResultBean"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
        /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super jrd>, Continuation<? super Unit>, Object> {
            final /* synthetic */ zpd $it;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ OsaProcess this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(zpd zpdVar, OsaProcess osaProcess, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$it = zpdVar;
                this.this$0 = osaProcess;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x0134, code lost:
            
                if (r1.emit(r5, r18) != r2) goto L36;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                com.heytap.health.sleep.formula.formula.result.OsaResultBean osaResultBeanOsaAlgProcess;
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    zpd zpdVar = this.$it;
                    Intrinsics.checkNotNull(zpdVar);
                    if (zpdVar.getFromType() == 1) {
                        f2b.o("OsaProcess", "OsaResultFromType PHONE");
                        SnoreSleepBean snoreSleepBean = this.$it.getSnoreSleepBean();
                        SnoreOsaBean snoreOsaBean = this.$it.getSnoreOsaBean();
                        SnoreParameterBean snoreParameterBean = this.$it.getSnoreParameterBean();
                        osaResultBeanOsaAlgProcess = OsaAlgorithm.phoneOsaAlgProcess(snoreSleepBean, snoreOsaBean, snoreParameterBean != null ? snoreParameterBean.getFragBean() : null, this.$it.getOsaUserBean(), this.$it.getDeviceMsgBean(), this.$it.getOsaHistBean());
                    } else {
                        f2b.o("OsaProcess", "OsaResultFromType WATCH");
                        SnoreSpo2BeanV2 spo2Bean = this.$it.getSpo2Bean();
                        SnoreHrvBeanV2 snoreHrvBeanV2 = this.$it.getSnoreHrvBeanV2();
                        SnoreOsaBean snoreOsaBean2 = this.$it.getSnoreOsaBean();
                        SnoreParameterBean snoreParameterBean2 = this.$it.getSnoreParameterBean();
                        osaResultBeanOsaAlgProcess = OsaAlgorithm.osaAlgProcess(spo2Bean, snoreHrvBeanV2, snoreOsaBean2, snoreParameterBean2 != null ? snoreParameterBean2.getFragBean() : null, this.$it.getSnoreSleepBean(), this.$it.getOsaUserBean(), this.$it.getOsaStatisticsBean(), this.$it.getDeviceMsgBean(), this.$it.getOsaHistBean());
                    }
                    if (osaResultBeanOsaAlgProcess == null) {
                        f2b.c("OsaProcess", "osa result is null");
                        this.L$0 = flowCollector;
                        this.L$1 = osaResultBeanOsaAlgProcess;
                        this.label = 1;
                        if (flowCollector.emit(null, this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    osaResultBeanOsaAlgProcess = (com.heytap.health.sleep.formula.formula.result.OsaResultBean) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    osaResultBeanOsaAlgProcess = (com.heytap.health.sleep.formula.formula.result.OsaResultBean) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    f2b.o("OsaProcess", "snore result:" + osaResultBeanOsaAlgProcess);
                    grd grdVar = this.this$0.osaResultTransform;
                    zpd zpdVar2 = this.$it;
                    Intrinsics.checkNotNull(osaResultBeanOsaAlgProcess);
                    jrd jrdVarB = grdVar.b(zpdVar2, osaResultBeanOsaAlgProcess);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(osaResultBeanOsaAlgProcess);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(jrdVarB);
                    this.label = 3;
                }
                if (osaResultBeanOsaAlgProcess.osaLevel == -2) {
                    f2b.o("OsaProcess", "osa level is -2");
                    this.L$0 = flowCollector;
                    this.L$1 = osaResultBeanOsaAlgProcess;
                    this.label = 2;
                    if (flowCollector.emit(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                f2b.o("OsaProcess", "snore result:" + osaResultBeanOsaAlgProcess);
                grd grdVar2 = this.this$0.osaResultTransform;
                zpd zpdVar22 = this.$it;
                Intrinsics.checkNotNull(osaResultBeanOsaAlgProcess);
                jrd jrdVarB2 = grdVar2.b(zpdVar22, osaResultBeanOsaAlgProcess);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(osaResultBeanOsaAlgProcess);
                this.L$2 = SpillingKt.nullOutSpilledVariable(jrdVarB2);
                this.label = 3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super jrd> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OsaProcess osaProcess, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = osaProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(zpd zpdVar, Continuation<? super Flow<jrd>> continuation) {
            return ((AnonymousClass3) create(zpdVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            zpd zpdVar = (zpd) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FlowKt.flow(new AnonymousClass1(zpdVar, this.this$0, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(zpd zpdVar, Continuation<? super Flow<? extends jrd>> continuation) {
            return invoke2(zpdVar, (Continuation<? super Flow<jrd>>) continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/jrd;", "it", "Lkotlinx/coroutines/flow/Flow;", "", "<anonymous>", "(Lcom/oplus/aiunit/vision/jrd;)Lkotlinx/coroutines/flow/Flow;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$8", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$8, reason: invalid class name */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<jrd, Continuation<? super Flow<? extends Boolean>>, Object> {
        int label;
        final /* synthetic */ OsaProcess this$0;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$8$1", f = "OsaProcess.kt", i = {0, 1, 2, 2}, l = {Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER, 246, 250}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "partResult"}, s = {"L$0", "L$0", "L$0", "Z$0"})
        /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$8$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            boolean Z$0;
            int label;
            final /* synthetic */ OsaProcess this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OsaProcess osaProcess, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = osaProcess;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
            
                if (r0.emit(r2, r7) != r1) goto L21;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContextD = fw8.a.d();
                    OsaProcess$calculate2$1$1$result$1$8$1$partResult$1 osaProcess$calculate2$1$1$result$1$8$1$partResult$1 = new OsaProcess$calculate2$1$1$result$1$8$1$partResult$1(null);
                    this.L$0 = flowCollector;
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineContextD, osaProcess$calculate2$1$1$result$1$8$1$partResult$1, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    f2b.o("OsaProcess", "cropAudio");
                    this.this$0.observableResult.postValue(Boxing.boxBoolean(true));
                    Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.Z$0 = zBooleanValue;
                    this.label = 3;
                }
                Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
                this.L$0 = flowCollector;
                this.label = 2;
                obj = qeh.b((udd) obj, this);
                if (obj != coroutine_suspended) {
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    f2b.o("OsaProcess", "cropAudio");
                    this.this$0.observableResult.postValue(Boxing.boxBoolean(true));
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.Z$0 = zBooleanValue2;
                    this.label = 3;
                }
                return coroutine_suspended;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(OsaProcess osaProcess, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.this$0 = osaProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.this$0, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(jrd jrdVar, Continuation<? super Flow<Boolean>> continuation) {
            return ((AnonymousClass8) create(jrdVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FlowKt.flow(new AnonymousClass1(this.this$0, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(jrd jrdVar, Continuation<? super Flow<? extends Boolean>> continuation) {
            return invoke2(jrdVar, (Continuation<? super Flow<Boolean>>) continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$9", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$9, reason: invalid class name */
    public static final class AnonymousClass9 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OsaProcess this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(OsaProcess osaProcess, Continuation<? super AnonymousClass9> continuation) {
            super(3, continuation);
            this.this$0 = osaProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f2b.o("OsaProcess", "onCompletion");
            this.this$0.process.d(null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass9(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OsaProcess$calculate2$1$1$result$1(OsaProcess osaProcess, long j, long j2, Continuation<? super OsaProcess$calculate2$1$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = osaProcess;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OsaProcess$calculate2$1$1$result$1 osaProcess$calculate2$1$1$result$1 = new OsaProcess$calculate2$1$1$result$1(this.this$0, this.$startTime, this.$endTime, continuation);
        osaProcess$calculate2$1$1$result$1.L$0 = obj;
        return osaProcess$calculate2$1$1$result$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("OsaProcess", "launch");
            List<OsaTimeProcess.SleepNeedSyncTime> listC = this.this$0.process.c(this.$startTime, this.$endTime);
            if (listC.isEmpty()) {
                f2b.o("OsaProcess", "not time range");
                return Unit.INSTANCE;
            }
            final Flow flowFlatMapConcat = FlowKt.flatMapConcat(FlowKt.asFlow(listC), new AnonymousClass1(coroutineScope, this.this$0, null));
            final Flow flowFlatMapConcat2 = FlowKt.flatMapConcat(new Flow<zpd>() { // from class: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n175#3:51\n*E\n"})
                /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$1$2", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.i = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            if (((zpd) obj) != null) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super zpd> flowCollector, Continuation continuation) {
                    Object objCollect = flowFlatMapConcat.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, new AnonymousClass3(this.this$0, null));
            final Flow<jrd> flow = new Flow<jrd>() { // from class: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$2

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n213#3:51\n*E\n"})
                /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$2$2", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.i = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            jrd jrdVar = (jrd) obj;
                            if ((jrdVar != null ? jrdVar.getOsaResultBean() : null) != null) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super jrd> flowCollector, Continuation continuation) {
                    Object objCollect = flowFlatMapConcat2.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            final OsaProcess osaProcess = this.this$0;
            final Flow<jrd> flow2 = new Flow<jrd>() { // from class: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$map$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n1#1,49:1\n50#2:50\n215#3,19:51\n*E\n"})
                /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;
                    public final /* synthetic */ CoroutineScope j;
                    public final /* synthetic */ OsaProcess k;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$map$1$2", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6}, l = {59, 59, 60, 60, 65, 65, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "saveSpo2", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "saveSpo2", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "saveSpo2", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "saveResult", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "saveSpo2", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "saveResult", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "saveOsa", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-OsaProcess$calculate2$1$1$result$1$5", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        int I$1;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        Object L$8;
                        boolean Z$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, CoroutineScope coroutineScope, OsaProcess osaProcess) {
                        this.i = flowCollector;
                        this.j = coroutineScope;
                        this.k = osaProcess;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:57:0x0431, code lost:
                    
                        if (r11.emit(r7, r2) != r3) goto L59;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x027c  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x02ce  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x0325  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x03db  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        jrd jrdVar;
                        Deferred deferredAsync$default;
                        int i;
                        Object obj2;
                        FlowCollector flowCollector;
                        FlowCollector flowCollector2;
                        Object obj3;
                        Object obj4;
                        int i2;
                        Object obj5;
                        List<SportHealthData> listC;
                        Object objAwait;
                        Object obj6;
                        Deferred deferred;
                        FlowCollector flowCollector3;
                        FlowCollector flowCollector4;
                        Object obj7;
                        Object obj8;
                        jrd jrdVar2;
                        Deferred deferred2;
                        int i3;
                        int i4;
                        Object obj9;
                        Object objC;
                        FlowCollector flowCollector5;
                        jrd jrdVar3;
                        Deferred deferred3;
                        int i5;
                        Object obj10;
                        Object obj11;
                        Object objAwait2;
                        jrd jrdVar4;
                        FlowCollector flowCollector6;
                        Object obj12;
                        Deferred deferred4;
                        Object obj13;
                        Object obj14;
                        boolean z;
                        int i6;
                        Deferred deferred5;
                        FlowCollector flowCollector7;
                        Object obj15;
                        jrd jrdVar5;
                        Object obj16;
                        Object obj17;
                        FlowCollector flowCollector8;
                        FlowCollector flowCollector9;
                        Object obj18;
                        int i7;
                        Object obj19;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i8 = anonymousClass1.label;
                            if ((i8 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i8 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object objC2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (anonymousClass1.label) {
                            case 0:
                                ResultKt.throwOnFailure(objC2);
                                FlowCollector flowCollector10 = this.i;
                                jrdVar = (jrd) obj;
                                Intrinsics.checkNotNull(jrdVar);
                                f2b.o("OsaProcess", "conversion format osaResultBean:" + jrdVar.getOsaResultBean());
                                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.j, null, null, new OsaProcess$calculate2$1$1$result$1$5$saveOsa$1(this.k, jrdVar, null), 3, null);
                                if (jrdVar.c() == null || (listC = jrdVar.c()) == null || !(!listC.isEmpty())) {
                                    f2b.o("OsaProcess", "no spo2 excerpt,Only save snoring results");
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector10);
                                    anonymousClass1.L$4 = flowCollector10;
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$6 = jrdVar;
                                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                    i = 0;
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.I$1 = 0;
                                    anonymousClass1.label = 5;
                                    Object objAwait3 = deferredAsync$default.await(anonymousClass1);
                                    if (objAwait3 != coroutine_suspended) {
                                        obj2 = obj;
                                        flowCollector = flowCollector10;
                                        flowCollector2 = flowCollector;
                                        obj3 = anonymousClass1;
                                        obj4 = obj3;
                                        i2 = 0;
                                        objC2 = objAwait3;
                                        obj5 = obj2;
                                        Intrinsics.checkNotNullExpressionValue(objC2, "await(...)");
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj5);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj3);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                        anonymousClass1.L$4 = flowCollector;
                                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj4);
                                        anonymousClass1.L$6 = jrdVar;
                                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                        anonymousClass1.I$0 = i;
                                        anonymousClass1.I$1 = i2;
                                        anonymousClass1.label = 6;
                                        objC2 = qeh.c((udd) objC2, anonymousClass1);
                                        if (objC2 != coroutine_suspended) {
                                            flowCollector8 = flowCollector;
                                            flowCollector9 = flowCollector2;
                                            obj18 = obj5;
                                            i7 = i;
                                            obj19 = obj2;
                                            Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                                            boolean zBooleanValue = ((Boolean) objC2).booleanValue();
                                            f2b.o("OsaProcess", "saveResult:" + zBooleanValue);
                                            jrdVar.e(zBooleanValue);
                                            flowCollector6 = flowCollector8;
                                            obj16 = obj3;
                                            obj17 = obj18;
                                            jrdVar5 = jrdVar;
                                            flowCollector7 = flowCollector9;
                                            obj12 = obj19;
                                            i6 = i7;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj17);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj16);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.L$6 = null;
                                            anonymousClass1.L$7 = null;
                                            anonymousClass1.L$8 = null;
                                            anonymousClass1.I$0 = i6;
                                            anonymousClass1.label = 7;
                                            break;
                                        }
                                    }
                                } else {
                                    f2b.o("OsaProcess", "save spo2 and save snoring result");
                                    Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(this.j, null, null, new OsaProcess$calculate2$1$1$result$1$5$saveSpo2$1(this.k, jrdVar, null), 3, null);
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector10);
                                    anonymousClass1.L$4 = flowCollector10;
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$6 = jrdVar;
                                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                    anonymousClass1.L$8 = deferredAsync$default2;
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.I$1 = 0;
                                    anonymousClass1.label = 1;
                                    objAwait = deferredAsync$default.await(anonymousClass1);
                                    if (objAwait != coroutine_suspended) {
                                        obj6 = obj;
                                        deferred = deferredAsync$default2;
                                        flowCollector3 = flowCollector10;
                                        flowCollector4 = flowCollector3;
                                        obj7 = anonymousClass1;
                                        obj8 = obj7;
                                        jrdVar2 = jrdVar;
                                        deferred2 = deferredAsync$default;
                                        i3 = 0;
                                        i4 = 0;
                                        obj9 = obj6;
                                        Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
                                        Object obj20 = obj9;
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj20);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj7);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj6);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                        anonymousClass1.L$4 = flowCollector3;
                                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj8);
                                        anonymousClass1.L$6 = jrdVar2;
                                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred2);
                                        anonymousClass1.L$8 = deferred;
                                        anonymousClass1.I$0 = i4;
                                        anonymousClass1.I$1 = i3;
                                        anonymousClass1.label = 2;
                                        objC = qeh.c((udd) objAwait, anonymousClass1);
                                        if (objC != coroutine_suspended) {
                                            Deferred deferred6 = deferred2;
                                            flowCollector5 = flowCollector3;
                                            jrdVar3 = jrdVar2;
                                            deferred3 = deferred6;
                                            i5 = i3;
                                            obj10 = objC;
                                            obj11 = obj20;
                                            Intrinsics.checkNotNullExpressionValue(obj10, "awaitOnce(...)");
                                            boolean zBooleanValue2 = ((Boolean) obj10).booleanValue();
                                            Object obj21 = obj11;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj21);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj7);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj6);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                            anonymousClass1.L$4 = flowCollector5;
                                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj8);
                                            anonymousClass1.L$6 = jrdVar3;
                                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred3);
                                            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(deferred);
                                            anonymousClass1.I$0 = i4;
                                            anonymousClass1.I$1 = i5;
                                            anonymousClass1.Z$0 = zBooleanValue2;
                                            anonymousClass1.label = 3;
                                            objAwait2 = deferred.await(anonymousClass1);
                                            if (objAwait2 != coroutine_suspended) {
                                                Deferred deferred7 = deferred3;
                                                jrdVar4 = jrdVar3;
                                                flowCollector6 = flowCollector5;
                                                obj12 = obj6;
                                                deferred4 = deferred7;
                                                obj13 = obj8;
                                                obj14 = obj7;
                                                objC2 = objAwait2;
                                                z = zBooleanValue2;
                                                i6 = i4;
                                                deferred5 = deferred;
                                                flowCollector7 = flowCollector4;
                                                obj15 = obj21;
                                                Intrinsics.checkNotNullExpressionValue(objC2, "await(...)");
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj15);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj14);
                                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                                anonymousClass1.L$4 = flowCollector6;
                                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj13);
                                                anonymousClass1.L$6 = jrdVar4;
                                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(deferred5);
                                                anonymousClass1.I$0 = i6;
                                                anonymousClass1.I$1 = i5;
                                                anonymousClass1.Z$0 = z;
                                                anonymousClass1.label = 4;
                                                objC2 = qeh.c((udd) objC2, anonymousClass1);
                                                if (objC2 != coroutine_suspended) {
                                                    jrdVar5 = jrdVar4;
                                                    obj16 = obj14;
                                                    obj17 = obj15;
                                                    Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                                                    boolean zBooleanValue3 = ((Boolean) objC2).booleanValue();
                                                    f2b.o("OsaProcess", "saveResult:" + z + " saveResult2:" + zBooleanValue3);
                                                    jrdVar5.e(!z && zBooleanValue3);
                                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj17);
                                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj16);
                                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                                    anonymousClass1.L$4 = null;
                                                    anonymousClass1.L$5 = null;
                                                    anonymousClass1.L$6 = null;
                                                    anonymousClass1.L$7 = null;
                                                    anonymousClass1.L$8 = null;
                                                    anonymousClass1.I$0 = i6;
                                                    anonymousClass1.label = 7;
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            case 1:
                                int i9 = anonymousClass1.I$1;
                                int i10 = anonymousClass1.I$0;
                                Deferred deferred8 = (Deferred) anonymousClass1.L$8;
                                Deferred deferred9 = (Deferred) anonymousClass1.L$7;
                                jrd jrdVar6 = (jrd) anonymousClass1.L$6;
                                Object obj22 = (Continuation) anonymousClass1.L$5;
                                FlowCollector flowCollector11 = (FlowCollector) anonymousClass1.L$4;
                                FlowCollector flowCollector12 = (FlowCollector) anonymousClass1.L$3;
                                obj6 = anonymousClass1.L$2;
                                Object obj23 = (AnonymousClass1) anonymousClass1.L$1;
                                obj9 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                obj8 = obj22;
                                flowCollector4 = flowCollector12;
                                deferred = deferred8;
                                jrdVar2 = jrdVar6;
                                flowCollector3 = flowCollector11;
                                i4 = i10;
                                deferred2 = deferred9;
                                i3 = i9;
                                objAwait = objC2;
                                obj7 = obj23;
                                Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
                                Object obj202 = obj9;
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj202);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj7);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj6);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                anonymousClass1.L$4 = flowCollector3;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj8);
                                anonymousClass1.L$6 = jrdVar2;
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred2);
                                anonymousClass1.L$8 = deferred;
                                anonymousClass1.I$0 = i4;
                                anonymousClass1.I$1 = i3;
                                anonymousClass1.label = 2;
                                objC = qeh.c((udd) objAwait, anonymousClass1);
                                if (objC != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            case 2:
                                int i11 = anonymousClass1.I$1;
                                int i12 = anonymousClass1.I$0;
                                Deferred deferred10 = (Deferred) anonymousClass1.L$8;
                                Deferred deferred11 = (Deferred) anonymousClass1.L$7;
                                jrdVar3 = (jrd) anonymousClass1.L$6;
                                Object obj24 = (Continuation) anonymousClass1.L$5;
                                flowCollector5 = (FlowCollector) anonymousClass1.L$4;
                                FlowCollector flowCollector13 = (FlowCollector) anonymousClass1.L$3;
                                obj6 = anonymousClass1.L$2;
                                Object obj25 = (AnonymousClass1) anonymousClass1.L$1;
                                obj11 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                obj8 = obj24;
                                flowCollector4 = flowCollector13;
                                deferred = deferred10;
                                deferred3 = deferred11;
                                i5 = i11;
                                i4 = i12;
                                obj10 = objC2;
                                obj7 = obj25;
                                Intrinsics.checkNotNullExpressionValue(obj10, "awaitOnce(...)");
                                boolean zBooleanValue22 = ((Boolean) obj10).booleanValue();
                                Object obj212 = obj11;
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj212);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj7);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj6);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                anonymousClass1.L$4 = flowCollector5;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj8);
                                anonymousClass1.L$6 = jrdVar3;
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred3);
                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(deferred);
                                anonymousClass1.I$0 = i4;
                                anonymousClass1.I$1 = i5;
                                anonymousClass1.Z$0 = zBooleanValue22;
                                anonymousClass1.label = 3;
                                objAwait2 = deferred.await(anonymousClass1);
                                if (objAwait2 != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            case 3:
                                boolean z2 = anonymousClass1.Z$0;
                                int i13 = anonymousClass1.I$1;
                                int i14 = anonymousClass1.I$0;
                                Deferred deferred12 = (Deferred) anonymousClass1.L$8;
                                Deferred deferred13 = (Deferred) anonymousClass1.L$7;
                                jrdVar4 = (jrd) anonymousClass1.L$6;
                                Object obj26 = (Continuation) anonymousClass1.L$5;
                                FlowCollector flowCollector14 = (FlowCollector) anonymousClass1.L$4;
                                FlowCollector flowCollector15 = (FlowCollector) anonymousClass1.L$3;
                                Object obj27 = anonymousClass1.L$2;
                                Object obj28 = (AnonymousClass1) anonymousClass1.L$1;
                                Object obj29 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                i5 = i13;
                                i6 = i14;
                                flowCollector6 = flowCollector14;
                                deferred5 = deferred12;
                                flowCollector7 = flowCollector15;
                                obj15 = obj29;
                                obj13 = obj26;
                                obj14 = obj28;
                                z = z2;
                                deferred4 = deferred13;
                                obj12 = obj27;
                                Intrinsics.checkNotNullExpressionValue(objC2, "await(...)");
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj15);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj14);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                anonymousClass1.L$4 = flowCollector6;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj13);
                                anonymousClass1.L$6 = jrdVar4;
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferred4);
                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(deferred5);
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.I$1 = i5;
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.label = 4;
                                objC2 = qeh.c((udd) objC2, anonymousClass1);
                                if (objC2 != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            case 4:
                                z = anonymousClass1.Z$0;
                                i6 = anonymousClass1.I$0;
                                jrdVar5 = (jrd) anonymousClass1.L$6;
                                flowCollector6 = (FlowCollector) anonymousClass1.L$4;
                                flowCollector7 = (FlowCollector) anonymousClass1.L$3;
                                obj12 = anonymousClass1.L$2;
                                obj16 = (AnonymousClass1) anonymousClass1.L$1;
                                obj17 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                                boolean zBooleanValue32 = ((Boolean) objC2).booleanValue();
                                f2b.o("OsaProcess", "saveResult:" + z + " saveResult2:" + zBooleanValue32);
                                jrdVar5.e(!z && zBooleanValue32);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj17);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj16);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.L$7 = null;
                                anonymousClass1.L$8 = null;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.label = 7;
                                break;
                            case 5:
                                int i15 = anonymousClass1.I$1;
                                int i16 = anonymousClass1.I$0;
                                Deferred deferred14 = (Deferred) anonymousClass1.L$7;
                                jrd jrdVar7 = (jrd) anonymousClass1.L$6;
                                Object obj30 = (Continuation) anonymousClass1.L$5;
                                flowCollector = (FlowCollector) anonymousClass1.L$4;
                                flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                                obj2 = anonymousClass1.L$2;
                                Object obj31 = (AnonymousClass1) anonymousClass1.L$1;
                                obj5 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                obj4 = obj30;
                                obj3 = obj31;
                                i2 = i15;
                                deferredAsync$default = deferred14;
                                jrdVar = jrdVar7;
                                i = i16;
                                Intrinsics.checkNotNullExpressionValue(objC2, "await(...)");
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj5);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj3);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                anonymousClass1.L$4 = flowCollector;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj4);
                                anonymousClass1.L$6 = jrdVar;
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                anonymousClass1.I$0 = i;
                                anonymousClass1.I$1 = i2;
                                anonymousClass1.label = 6;
                                objC2 = qeh.c((udd) objC2, anonymousClass1);
                                if (objC2 != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            case 6:
                                i7 = anonymousClass1.I$0;
                                jrdVar = (jrd) anonymousClass1.L$6;
                                flowCollector8 = (FlowCollector) anonymousClass1.L$4;
                                flowCollector9 = (FlowCollector) anonymousClass1.L$3;
                                obj19 = anonymousClass1.L$2;
                                obj3 = (AnonymousClass1) anonymousClass1.L$1;
                                obj18 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objC2);
                                Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                                boolean zBooleanValue4 = ((Boolean) objC2).booleanValue();
                                f2b.o("OsaProcess", "saveResult:" + zBooleanValue4);
                                jrdVar.e(zBooleanValue4);
                                flowCollector6 = flowCollector8;
                                obj16 = obj3;
                                obj17 = obj18;
                                jrdVar5 = jrdVar;
                                flowCollector7 = flowCollector9;
                                obj12 = obj19;
                                i6 = i7;
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj17);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj16);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj12);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.L$7 = null;
                                anonymousClass1.L$8 = null;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.label = 7;
                                break;
                            case 7:
                                ResultKt.throwOnFailure(objC2);
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super jrd> flowCollector, Continuation continuation) {
                    Object objCollect = flow.collect(new AnonymousClass2(flowCollector, coroutineScope, osaProcess), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            final Flow<jrd> flow3 = new Flow<jrd>() { // from class: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$3

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n235#3:51\n*E\n"})
                /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$3$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$3$2", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$3$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.i = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            if (((jrd) obj).getSaveResult()) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super jrd> flowCollector, Continuation continuation) {
                    Object objCollect = flow2.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            Flow flowM6396catch = FlowKt.m6396catch(FlowKt.onCompletion(FlowKt.flatMapConcat(new Flow<jrd>() { // from class: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$4

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 OsaProcess.kt\ncom/heytap/health/sleep/snore/arithmetic/OsaProcess$calculate2$1$1$result$1\n*L\n1#1,49:1\n18#2:50\n19#2:53\n238#3,2:51\n*E\n"})
                /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$4$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$4$2", f = "OsaProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$invokeSuspend$$inlined$filter$4$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.i = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            OsaResultBean osaResultBean = ((jrd) obj).getOsaResultBean();
                            if ((osaResultBean != null ? osaResultBean.getDate() : 0) == wv8.a.d(System.currentTimeMillis())) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super jrd> flowCollector, Continuation continuation) {
                    Object objCollect = flow3.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, new AnonymousClass8(this.this$0, null)), new AnonymousClass9(this.this$0, null)), new AnonymousClass10(null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(listC);
            this.label = 1;
            if (FlowKt.collect(flowM6396catch, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OsaProcess$calculate2$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
