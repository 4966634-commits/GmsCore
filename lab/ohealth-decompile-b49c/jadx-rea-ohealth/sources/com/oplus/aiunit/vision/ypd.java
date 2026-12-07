package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.formula.SnoreHrvBeanV2;
import com.heytap.health.sleep.formula.SnoreOsaBean;
import com.heytap.health.sleep.formula.SnoreParameterUserBean;
import com.heytap.health.sleep.formula.SnoreSleepBean;
import com.heytap.health.sleep.formula.SnoreSpo2BeanV2;
import com.heytap.health.sleep.formula.formula.DeviceMsgBean;
import com.heytap.health.sleep.formula.formula.DevicePhoneBean;
import com.heytap.health.sleep.formula.formula.DevicePhoneInfoBean;
import com.heytap.health.sleep.formula.formula.OsaHistBean;
import com.heytap.health.sleep.formula.formula.OsaStatisticsBean;
import com.heytap.health.sleep.formula.formula.OsaUserBean;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J¥\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020'2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u0004\u0018\u0001022\u0006\u0010,\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J'\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002022\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020;2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\tH\u0002¢\u0006\u0004\b<\u0010=J_\u0010B\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\t2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010A\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/ypd;", "", "<init>", "()V", "", "sleepStartDayTime", "sleepEndDayTime", "Lcom/heytap/databaseengine/model/UserInfo;", "userInfo", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayList", "Lcom/heytap/databaseengine/model/HealthOriginData;", "healthOriginList", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "osaResultList", "Lcom/heytap/databaseengine/model/snore/HrvData;", "hrvList", "Lcom/heytap/databaseengine/model/snore/SensorOsaData;", "sensorOsaList", "Lcom/heytap/databaseengine/model/snore/SnoreFeature;", "snoreFeatureList", "Lcom/heytap/databaseengine/model/SleepIndex;", "sleepIndexList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaModel;", "snoreOsaModelList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", "snoreOsaSummarizeList", "Lcom/oplus/aiunit/vision/zpd;", "d", "(JJLcom/heytap/databaseengine/model/UserInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/zpd;", "", "date", "Lcom/heytap/health/sleep/formula/formula/OsaUserBean;", "osaUserBean", "deviceType", "generation", "j", "(ILcom/heytap/health/sleep/formula/formula/OsaUserBean;II)J", "Lcom/heytap/health/sleep/formula/formula/OsaHistBean;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Lcom/heytap/health/sleep/formula/formula/OsaHistBean;", "q", "(Lcom/heytap/databaseengine/model/UserInfo;)Lcom/heytap/health/sleep/formula/formula/OsaUserBean;", "sleepDayBean", "Lcom/heytap/health/sleep/formula/SnoreSleepBean;", "n", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)Lcom/heytap/health/sleep/formula/SnoreSleepBean;", "", "hasOsaData", "Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "g", "(Lcom/heytap/health/sleep/bean/SleepDayBean;Z)Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "", "deviceMac", "deviceMsgBean", "", "e", "(Ljava/lang/String;Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;Z)V", "Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;)Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;", "Lcom/heytap/databaseengine/model/Sleep;", "sleepList", "phoneSleepList", "osaParameterBean", "k", "(JJLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/zpd;)V", "Lcom/oplus/aiunit/vision/snj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/snj;", "snoreInputTransform", "Lcom/oplus/aiunit/vision/gkj;", "b", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/gkj;", "snoreDeviceUtil", "c", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOsaInputParameterTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OsaInputParameterTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/OsaInputParameterTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,527:1\n1869#2,2:528\n1869#2,2:530\n1869#2,2:532\n1869#2,2:534\n*S KotlinDebug\n*F\n+ 1 OsaInputParameterTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/OsaInputParameterTransform\n*L\n237#1:528,2\n434#1:530,2\n442#1:532,2\n498#1:534,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ypd {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreInputTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vpd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ypd.p();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreDeviceUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wpd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ypd.o();
        }
    });

    public static final Unit f(ypd ypdVar, DeviceMsgBean deviceMsgBean, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (applyInfo.R7()) {
            ypdVar.h().e(deviceMsgBean);
        } else if (applyInfo.T7()) {
            ypdVar.h().f(deviceMsgBean);
        } else if (applyInfo.getWatch3()) {
            ypdVar.h().g(deviceMsgBean);
        } else if (applyInfo.getWatch4()) {
            ypdVar.h().h(deviceMsgBean);
        } else if (applyInfo.F7()) {
            ypdVar.h().a(deviceMsgBean);
        } else if (applyInfo.I7()) {
            ypdVar.h().b(deviceMsgBean);
        } else if (applyInfo.J7()) {
            ypdVar.h().c(deviceMsgBean);
        } else if (applyInfo.j8()) {
            ypdVar.h().i(deviceMsgBean);
        } else if (applyInfo.getWatchSE()) {
            ypdVar.h().j(deviceMsgBean);
        } else {
            ypdVar.h().g(deviceMsgBean);
        }
        return Unit.INSTANCE;
    }

    public static final gkj o() {
        return new gkj();
    }

    public static final snj p() {
        return new snj();
    }

    @Nullable
    public final zpd d(long sleepStartDayTime, long sleepEndDayTime, @NotNull UserInfo userInfo, @NotNull List<SleepDayBean> sleepDayList, @NotNull List<HealthOriginData> healthOriginList, @NotNull List<OsaResultBean> osaResultList, @NotNull List<HrvData> hrvList, @NotNull List<SensorOsaData> sensorOsaList, @NotNull List<SnoreFeature> snoreFeatureList, @NotNull List<SleepIndex> sleepIndexList, @NotNull List<SnoreOsaModel> snoreOsaModelList, @NotNull List<SnoreOsaSummarize> snoreOsaSummarizeList) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(sleepDayList, "sleepDayList");
        Intrinsics.checkNotNullParameter(healthOriginList, "healthOriginList");
        Intrinsics.checkNotNullParameter(osaResultList, "osaResultList");
        Intrinsics.checkNotNullParameter(hrvList, "hrvList");
        Intrinsics.checkNotNullParameter(sensorOsaList, "sensorOsaList");
        Intrinsics.checkNotNullParameter(snoreFeatureList, "snoreFeatureList");
        Intrinsics.checkNotNullParameter(sleepIndexList, "sleepIndexList");
        Intrinsics.checkNotNullParameter(snoreOsaModelList, "snoreOsaModelList");
        Intrinsics.checkNotNullParameter(snoreOsaSummarizeList, "snoreOsaSummarizeList");
        if (sleepDayList.isEmpty()) {
            f2b.o("OsaInputTransform", "sleepDayList is empty");
            return null;
        }
        SleepDayBean sleepDayBean = sleepDayList.get(0);
        SnoreSleepBean snoreSleepBeanN = n(sleepDayBean);
        if (snoreSleepBeanN == null) {
            f2b.o("OsaInputTransform", "no sleep data");
            return null;
        }
        zpd zpdVar = new zpd(wv8.a.d(sleepEndDayTime));
        List<Sleep> sleepList = sleepDayBean.getSleepList();
        Intrinsics.checkNotNullExpressionValue(sleepList, "getSleepList(...)");
        List<Sleep> phoneSleepList = sleepDayBean.getPhoneSleepList();
        Intrinsics.checkNotNullExpressionValue(phoneSleepList, "getPhoneSleepList(...)");
        k(sleepStartDayTime, sleepEndDayTime, sleepList, phoneSleepList, sensorOsaList, healthOriginList, zpdVar);
        boolean z = zpdVar.getSnoreOsaBean() != null;
        DeviceMsgBean deviceMsgBeanG = g(sleepDayBean, z);
        if (deviceMsgBeanG == null) {
            f2b.o("OsaInputTransform", "no device msg");
            return null;
        }
        if (zpdVar.getFromType() == 1) {
            h().d(deviceMsgBeanG, z);
        }
        int i = deviceMsgBeanG.deviceType;
        if (i == 3 && deviceMsgBeanG.generation == 1) {
            f2b.o("OsaInputTransform", "is onePlus RSWatch");
            return null;
        }
        if (i == 1 && deviceMsgBeanG.generation == 1) {
            f2b.o("OsaInputTransform", "is Watch1");
            return null;
        }
        f2b.o("OsaInputTransform", "deviceMsgBean deviceType:" + i + " ,generation:" + deviceMsgBeanG.generation);
        if (!osaResultList.isEmpty()) {
            zpdVar.p(osaResultList.get(0));
            f2b.o("OsaInputTransform", "lastOsaResult:" + zpdVar.getLastOsaResultBean());
        }
        zpdVar.t(sleepDayBean);
        zpdVar.s(q(userInfo));
        zpdVar.n(deviceMsgBeanG);
        zpdVar.x(snoreSleepBeanN);
        if (!hrvList.isEmpty()) {
            zpdVar.u(new SnoreHrvBeanV2(hrvList));
        }
        if (!snoreFeatureList.isEmpty() || !snoreOsaModelList.isEmpty() || !snoreOsaSummarizeList.isEmpty()) {
            zpdVar.w(i().c(sleepStartDayTime, sleepEndDayTime, snoreFeatureList, snoreOsaModelList, snoreOsaSummarizeList));
        }
        zpdVar.r(m(sleepIndexList));
        return zpdVar;
    }

    public final void e(String deviceMac, final DeviceMsgBean deviceMsgBean, boolean hasOsaData) {
        if (deviceMac.length() == 0) {
            h().d(deviceMsgBean, hasOsaData);
        } else {
            ur5.d(deviceMac).a(new Function1() { // from class: com.oplus.aiunit.vision.xpd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ypd.f(this.i, deviceMsgBean, (uv5) obj);
                }
            });
        }
    }

    public final DeviceMsgBean g(SleepDayBean sleepDayBean, boolean hasOsaData) {
        Integer deviceType;
        Integer deviceType2;
        Sleep sleep = null;
        if (!sleepDayBean.hasRealSleepData()) {
            return null;
        }
        List<Sleep> sleepList = sleepDayBean.getSleepList();
        ArrayList arrayList = new ArrayList();
        int size = sleepList.size();
        String deviceUniqueId = "";
        for (int i = 0; i < size; i++) {
            Sleep sleep2 = sleepList.get(i);
            if (sleep2.getSleepState() != 0 && sleep2.getSleepState() != 5) {
                if (sleep2.getDeviceType() == null || (deviceType = sleep2.getDeviceType()) == null || deviceType.intValue() != 0) {
                    if (deviceUniqueId.length() == 0) {
                        deviceUniqueId = sleep2.getDeviceUniqueId();
                        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
                    }
                } else if (arrayList.size() > 0) {
                    Sleep sleep3 = (Sleep) arrayList.get(arrayList.size() - 1);
                    if (sleep3.getTimestamp() == sleep2.getStartTimestamp()) {
                        sleep3.setEndTimestamp(sleep2.getTimestamp());
                    } else if (sleep == null || (deviceType2 = sleep.getDeviceType()) == null || deviceType2.intValue() != 0 || sleep2.getStartTimestamp() - sleep.getTimestamp() >= 3600000) {
                        Intrinsics.checkNotNull(sleep2);
                        arrayList.add(sleep2);
                    } else {
                        sleep3.setEndTimestamp(sleep2.getTimestamp());
                    }
                } else {
                    Intrinsics.checkNotNull(sleep2);
                    arrayList.add(sleep2);
                }
                sleep = sleep2;
            }
        }
        DevicePhoneBean devicePhoneBean = new DevicePhoneBean();
        devicePhoneBean.phoneDataLen = arrayList.size();
        if (arrayList.isEmpty()) {
            devicePhoneBean.phoneDataBuf = new DevicePhoneInfoBean[0];
        } else {
            DevicePhoneInfoBean[] devicePhoneInfoBeanArr = new DevicePhoneInfoBean[arrayList.size()];
            f2b.o("OsaInputTransform", "devicePhone size:" + arrayList.size());
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Sleep sleep4 = (Sleep) arrayList.get(i2);
                DevicePhoneInfoBean devicePhoneInfoBean = new DevicePhoneInfoBean();
                long j = 1000;
                devicePhoneInfoBean.start = sleep4.getStartTimestamp() / j;
                long startTimestamp = sleep4.getTimestamp() / j;
                devicePhoneInfoBean.end = startTimestamp;
                devicePhoneInfoBeanArr[i2] = devicePhoneInfoBean;
                f2b.c("OsaInputTransform", "devicePhone start:" + devicePhoneInfoBean.start + "/end:" + startTimestamp);
            }
            devicePhoneBean.phoneDataBuf = devicePhoneInfoBeanArr;
        }
        DeviceMsgBean deviceMsgBean = new DeviceMsgBean();
        deviceMsgBean.phoneMsg = devicePhoneBean;
        e(deviceUniqueId, deviceMsgBean, hasOsaData);
        return deviceMsgBean;
    }

    public final gkj h() {
        return (gkj) this.snoreDeviceUtil.getValue();
    }

    public final snj i() {
        return (snj) this.snoreInputTransform.getValue();
    }

    public final long j(int date, @NotNull OsaUserBean osaUserBean, int deviceType, int generation) {
        Intrinsics.checkNotNullParameter(osaUserBean, "osaUserBean");
        String strT = hnh.m("health_sleep_share_preference").t("snore_calculate_study");
        SnoreParameterUserBean snoreParameterUserBean = new SnoreParameterUserBean(date, osaUserBean, deviceType, generation);
        f2b.c("OsaInputTransform", "getSnoreStudyTime cur bean:" + snoreParameterUserBean);
        if (TextUtils.isEmpty(strT)) {
            hnh.m("health_sleep_share_preference").B("snore_calculate_study", nk8.g(snoreParameterUserBean));
            return -1L;
        }
        SnoreParameterUserBean snoreParameterUserBean2 = (SnoreParameterUserBean) nk8.a(strT, SnoreParameterUserBean.class);
        f2b.c("OsaInputTransform", "getSnoreStudyTime old bean:" + snoreParameterUserBean2);
        if (!snoreParameterUserBean2.equals(snoreParameterUserBean) || snoreParameterUserBean2.getDate() == date) {
            hnh.m("health_sleep_share_preference").B("snore_calculate_study", nk8.g(snoreParameterUserBean));
            return -1L;
        }
        long jA = h55.a(snoreParameterUserBean2.getDate());
        long jA2 = h55.a(snoreParameterUserBean.getDate());
        long j = jA2 - 2592000000L;
        f2b.o("OsaInputTransform", "getSnoreStudyTime saveTime:" + h55.t(jA, "yyy-MMM-dd HH:mm") + "/curTime:" + h55.t(jA2, "yyy-MMM-dd HH:mm") + "/minTime:" + h55.t(j, "yyy-MMM-dd HH:mm"));
        return RangesKt.coerceAtLeast(j, jA);
    }

    public final void k(long sleepStartDayTime, long sleepEndDayTime, List<Sleep> sleepList, List<Sleep> phoneSleepList, List<SensorOsaData> sensorOsaList, List<HealthOriginData> healthOriginList, zpd osaParameterBean) {
        ArrayList arrayList = new ArrayList();
        for (Sleep sleep : sleepList) {
            String deviceUniqueId = sleep.getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
            if (StringsKt.contains$default((CharSequence) deviceUniqueId, (CharSequence) ":", false, 2, (Object) null)) {
                arrayList.add(sleep);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (SensorOsaData sensorOsaData : sensorOsaList) {
            String deviceUniqueId2 = sensorOsaData.getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId2, "getDeviceUniqueId(...)");
            if (StringsKt.contains$default((CharSequence) deviceUniqueId2, (CharSequence) ":", false, 2, (Object) null)) {
                arrayList3.add(sensorOsaData);
            } else {
                arrayList2.add(sensorOsaData);
            }
        }
        f2b.o("OsaInputTransform", "phoneSleepList:" + phoneSleepList.size() + " ,phoneSensorOsaList:" + arrayList2.size() + " ,watchSleepList:" + arrayList.size() + " ,watchSensorOsaList:" + arrayList3.size());
        boolean z = arrayList.size() >= 180 && arrayList3.size() >= 60;
        boolean z2 = phoneSleepList.size() >= 180 && arrayList2.size() >= 60;
        if (z || !z2) {
            osaParameterBean.o(0);
            if (!arrayList3.isEmpty()) {
                osaParameterBean.v(new SnoreOsaBean(arrayList3));
            }
            SnoreSpo2BeanV2 snoreSpo2BeanV2 = new SnoreSpo2BeanV2(sleepStartDayTime, sleepEndDayTime, healthOriginList);
            if (!snoreSpo2BeanV2.isEmpty()) {
                osaParameterBean.y(snoreSpo2BeanV2);
            }
        } else {
            osaParameterBean.o(1);
            if (!arrayList2.isEmpty()) {
                osaParameterBean.v(new SnoreOsaBean(arrayList2));
            }
        }
        f2b.o("OsaInputTransform", "fromType:" + osaParameterBean.getFromType());
    }

    @NotNull
    public final OsaHistBean l(@NotNull List<OsaResultBean> osaResultList) {
        Intrinsics.checkNotNullParameter(osaResultList, "osaResultList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (OsaResultBean osaResultBean : osaResultList) {
            short osaLevel = osaResultBean.getOsaLevel();
            float fA = rzn.a(osaResultBean.getAhi(), -1.0f);
            if (osaResultBean.getFromType() == 1) {
                if (osaLevel >= 0) {
                    arrayList3.add(Short.valueOf(osaLevel));
                    arrayList4.add(Float.valueOf(fA));
                }
            } else if (osaLevel >= 0) {
                arrayList.add(Short.valueOf(osaLevel));
                arrayList2.add(Float.valueOf(fA));
            }
        }
        OsaHistBean osaHistBean = new OsaHistBean();
        osaHistBean.watchHistBuffLen = (short) arrayList.size();
        osaHistBean.watchHistLevelBuffs = CollectionsKt.toShortArray(arrayList);
        osaHistBean.watchHistAhiBuffs = CollectionsKt.toFloatArray(arrayList2);
        osaHistBean.phoneHistBuffLen = (short) arrayList3.size();
        osaHistBean.phoneHistLevelBuffs = CollectionsKt.toShortArray(arrayList3);
        osaHistBean.phoneHistAhiBuffs = CollectionsKt.toFloatArray(arrayList4);
        return osaHistBean;
    }

    public final OsaStatisticsBean m(List<SleepIndex> sleepIndexList) {
        OsaStatisticsBean osaStatisticsBean = new OsaStatisticsBean();
        osaStatisticsBean.sleepStandardHr = sleepIndexList.isEmpty() ? 0 : rzn.b(sleepIndexList.get(0).getAvgSleepHeartRate());
        return osaStatisticsBean;
    }

    public final SnoreSleepBean n(SleepDayBean sleepDayBean) {
        if (!sleepDayBean.hasRealSleepData()) {
            return null;
        }
        long startSleepTime = sleepDayBean.getStartSleepTime();
        long endSleepTime = sleepDayBean.getEndSleepTime();
        long j = 60000;
        int i = (int) ((endSleepTime - startSleepTime) / j);
        short[] sArr = new short[i];
        List<SleepUnitData> sleepUnitDataList = sleepDayBean.getSleepUnitDataList();
        Intrinsics.checkNotNull(sleepUnitDataList);
        long j2 = 0;
        short s = 0;
        long j3 = 0;
        int i2 = 0;
        for (SleepUnitData sleepUnitData : sleepUnitDataList) {
            long timestamp = sleepUnitData.getTimestamp();
            long duration = timestamp + sleepUnitData.getDuration();
            long j4 = timestamp - j3;
            if (j3 > j2 && j4 > j2) {
                int i3 = (int) (j4 / j);
                for (int i4 = s; i4 < i3; i4++) {
                    sArr[i2] = s;
                    i2++;
                }
            }
            long j5 = j3;
            long j6 = timestamp + j;
            while (j6 <= duration) {
                int type = sleepUnitData.getType();
                short s2 = 2;
                if (type != 1) {
                    if (type != 2) {
                        s2 = 3;
                        if (type != 3) {
                            s2 = 0;
                        }
                    } else {
                        s2 = 1;
                    }
                }
                sArr[i2] = s2;
                i2++;
                long j7 = j6;
                j6 += j;
                j5 = j7;
                s = 0;
            }
            j3 = j5;
            j2 = 0;
        }
        SnoreSleepBean snoreSleepBean = new SnoreSleepBean();
        snoreSleepBean.sleepStartUnix = startSleepTime / 1000;
        snoreSleepBean.sleepDataLen = i;
        snoreSleepBean.sleepMinBuff = sArr;
        snoreSleepBean.setSleepInTime(startSleepTime);
        snoreSleepBean.setSleepOutTime(endSleepTime);
        wv8 wv8Var = wv8.a;
        f2b.o("OsaInputTransform", "sleepTransform:" + wv8Var.x(startSleepTime, "yyyy-MM-dd HH:mm:ss") + "sleepOutTime:" + wv8Var.x(endSleepTime, "yyyy-MM-dd HH:mm:ss") + "sleepDataLen:" + i);
        return snoreSleepBean;
    }

    public final OsaUserBean q(UserInfo userInfo) {
        OsaUserBean osaUserBean = new OsaUserBean();
        f2b.c("OsaInputTransform", "userInfo:" + userInfo);
        try {
            if (!TextUtils.isEmpty(userInfo.getHeight())) {
                String height = userInfo.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                osaUserBean.height = Integer.parseInt(height) / 10;
            }
            if (!TextUtils.isEmpty(userInfo.getWeight())) {
                String weight = userInfo.getWeight();
                Intrinsics.checkNotNullExpressionValue(weight, "getWeight(...)");
                osaUserBean.weight = Integer.parseInt(weight) / 1000;
            }
            if (!TextUtils.isEmpty(userInfo.getSex())) {
                osaUserBean.sex = Intrinsics.areEqual(userInfo.getSex(), "M") ? (byte) 1 : (byte) 0;
            }
            if (!TextUtils.isEmpty(userInfo.getBirthday())) {
                osaUserBean.age = (byte) LocalDateTime.ofInstant(Instant.ofEpochMilli(i55.h(userInfo.getBirthday(), "yyyy-MM-dd")), ZoneId.systemDefault()).toLocalDate().until((ChronoLocalDate) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate()).getYears();
            }
        } catch (Exception e) {
            f2b.g("OsaInputTransform", "init SnorePersonBean error:" + e.getMessage());
        }
        f2b.c("OsaInputTransform", "osaUserBean height= " + osaUserBean.height + "weight=" + osaUserBean.weight + "sex=" + ((int) osaUserBean.sex) + "age=" + ((int) osaUserBean.age));
        return osaUserBean;
    }
}
