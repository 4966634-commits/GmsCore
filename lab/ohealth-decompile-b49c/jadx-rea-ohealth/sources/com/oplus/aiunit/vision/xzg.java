package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xzg;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class xzg {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/xzg$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "", "ssoid", "", "currentVersion", "newVersion", "", "c", "(Landroid/content/Context;Ljava/lang/String;II)V", "b", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "data", "", "saveList", "e", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;Ljava/util/List;)V", "", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", "dbList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "d", "(Lcom/heytap/databaseengine/model/snore/OsaResultBean;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResaveMigrateData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResaveMigrateData.kt\ncom/heytap/databaseengineservice/store/business/restatuserolddata/ResaveMigrateData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1869#2,2:241\n1869#2,2:243\n1869#2,2:245\n1869#2,2:247\n*S KotlinDebug\n*F\n+ 1 ResaveMigrateData.kt\ncom/heytap/databaseengineservice/store/business/restatuserolddata/ResaveMigrateData$Companion\n*L\n89#1:241,2\n157#1:243,2\n220#1:245,2\n228#1:247,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.xzg$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<SleepDayStat> a(List<DBSleepDayStat> dbList) {
            ArrayList arrayList = new ArrayList();
            Iterator<DBSleepDayStat> it = dbList.iterator();
            while (it.hasNext()) {
                DBSleepDayStat next = it.next();
                String ssoid = next.getSsoid();
                String deviceUniqueId = next.getDeviceUniqueId();
                int date = next.getDate();
                long sleepInTime = next.getSleepInTime();
                long sleepOutTime = next.getSleepOutTime();
                int totalSleepTime = next.getTotalSleepTime();
                int totalDeepSleepTime = next.getTotalDeepSleepTime();
                int totalLightlySleepTime = next.getTotalLightlySleepTime();
                int totalREMSleepTime = next.getTotalREMSleepTime();
                int totalWakeTime = next.getTotalWakeTime();
                int wakeCount = next.getWakeCount();
                boolean calibrated = next.getCalibrated();
                int score = next.getScore();
                Iterator<DBSleepDayStat> it2 = it;
                SleepMainData sleepMainData = (SleepMainData) nk8.a(next.getSleepMainData(), SleepMainData.class);
                List listD = nk8.d(next.getSleepDayFrgDataList(), SleepDayFrgData.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                arrayList.add(new SleepDayStat(ssoid, deviceUniqueId, date, sleepInTime, sleepOutTime, totalSleepTime, totalDeepSleepTime, totalLightlySleepTime, totalREMSleepTime, totalWakeTime, wakeCount, calibrated, score, sleepMainData, listD, next.getDataVersion(), next.getSource(), next.getStandardTime(), next.getRestInTime(), next.getRestOutTime()));
                it = it2;
            }
            return arrayList;
        }

        public final void b(@NotNull Context mContext, @NotNull String ssoid, int currentVersion, int newVersion) {
            int i;
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("ReStatUserOldData", "resaveMigrateOsaData upgrade " + currentVersion + " start...");
            AppDatabase appDatabaseM = AppDatabase.M(mContext.getApplicationContext());
            int i2 = h55.i(System.currentTimeMillis());
            while (true) {
                String str = ssoid;
                List<DBOsaResult> listI = appDatabaseM.i0().i(str, 0, i2, 1, 50);
                if (listI.isEmpty()) {
                    i = 0;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(listI);
                    for (DBOsaResult dBOsaResult : listI) {
                        OsaResultBean osaResultBean = new OsaResultBean();
                        osaResultBean.setSsoid(str);
                        osaResultBean.setDate(dBOsaResult.getDate());
                        osaResultBean.setTimezone(dBOsaResult.getTimezone());
                        osaResultBean.setFirstSleepTime(dBOsaResult.getFirstSleepTime());
                        osaResultBean.setLastSleepTime(dBOsaResult.getLastSleepTime());
                        osaResultBean.setFirstSpo2Time(dBOsaResult.getFirstSpo2Time());
                        osaResultBean.setLastSpo2Time(dBOsaResult.getLastSpo2Time());
                        osaResultBean.setFirstHrvTime(dBOsaResult.getFirstHrvTime());
                        osaResultBean.setLastHrvTime(dBOsaResult.getLastHrvTime());
                        osaResultBean.setFirstSnoreInfoTime(dBOsaResult.getFirstSnoreInfoTime());
                        osaResultBean.setLastSnoreInfoTime(dBOsaResult.getLastSnoreInfoTime());
                        osaResultBean.setRecordTimeInterval(nk8.d(dBOsaResult.getRecordTimeInterval(), SnoreRecordTimeInterval.class));
                        osaResultBean.setOsaLevel(dBOsaResult.getOsaLevel());
                        osaResultBean.setSnoreResultBean((SnoreResultBean) nk8.a(cgl.N(dBOsaResult.getSnoreResultBean()), SnoreResultBean.class));
                        osaResultBean.setTypicalFragmentBeanList(nk8.d(cgl.N(dBOsaResult.getTypicalFragmentBeanList()), TypicalFragmentBean.class));
                        osaResultBean.setTypicalFragmentNum(dBOsaResult.getTypicalFragmentNum());
                        osaResultBean.setOsaFeature(nk8.d(dBOsaResult.getOsaFeature(), Float.class));
                        osaResultBean.setSleepBreathType(dBOsaResult.getSleepBreathType());
                        osaResultBean.setInvalidSpo2Ratio(dBOsaResult.getInvalidSpo2Ratio());
                        osaResultBean.setSnoreRatio(dBOsaResult.getSnoreRatio());
                        osaResultBean.setExtension(dBOsaResult.getExtension());
                        osaResultBean.setSyncStatus(dBOsaResult.getSyncStatus());
                        osaResultBean.setVersion(dBOsaResult.getVersion());
                        osaResultBean.setSnoreFileDataIdList(nk8.d(dBOsaResult.getSnoreFileDataIdList(), String.class));
                        arrayList.add(osaResultBean);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        d((OsaResultBean) it.next());
                    }
                    wm4.c("ReStatUserOldData", "save osa result start");
                    int size = listI.size();
                    int date = listI.get(size - 1).getDate();
                    wm4.c("ReStatUserOldData", "resaveMigrateOsaData endDate:" + date);
                    i2 = date;
                    i = size;
                }
                if (i < 50) {
                    oei.b(str, newVersion);
                    wm4.c("ReStatUserOldData", "resaveMigrateOsaData upgrade " + currentVersion + " end!");
                    return;
                }
                ssoid = str;
            }
        }

        public final void c(@NotNull Context mContext, @NotNull String ssoid, int currentVersion, int newVersion) {
            int i;
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("ReStatUserOldData", "resaveMigrateSleepDayStatData upgrade " + currentVersion + " start...");
            AppDatabase appDatabaseM = AppDatabase.M(mContext.getApplicationContext());
            int i2 = h55.i(System.currentTimeMillis());
            while (true) {
                String str = ssoid;
                List<DBSleepDayStat> listP = appDatabaseM.A0().p(str, 0, i2, 1, 10000);
                if (l80.b(listP)) {
                    i = 0;
                } else {
                    List<SleepDayStat> listA = a(listP);
                    ArrayList arrayList = new ArrayList();
                    Iterator<SleepDayStat> it = listA.iterator();
                    while (it.hasNext()) {
                        e(it.next(), arrayList);
                    }
                    wm4.c("ReStatUserOldData", "save sleep day stat start");
                    new f2j().c(arrayList);
                    int size = listP.size();
                    int date = listP.get(size - 1).getDate();
                    wm4.c("ReStatUserOldData", "resaveMigrateSleepDayStatData endDate:" + date);
                    i2 = date;
                    i = size;
                }
                if (i < 10000) {
                    oei.b(str, newVersion);
                    wm4.c("ReStatUserOldData", "resaveMigrateSleepDayStatData upgrade " + currentVersion + " end!");
                    return;
                }
                ssoid = str;
            }
        }

        public final void d(OsaResultBean data) {
            SnoreResultBean snoreResultBean = data.getSnoreResultBean();
            if (snoreResultBean != null && !Intrinsics.areEqual(data.getSsoid(), snoreResultBean.getSsoid())) {
                snoreResultBean.setSsoid(data.getSsoid());
                List<SnoreDbBuff> snoreDbBuff = snoreResultBean.getSnoreDbBuff();
                Intrinsics.checkNotNullExpressionValue(snoreDbBuff, "getSnoreDbBuff(...)");
                Iterator<T> it = snoreDbBuff.iterator();
                while (it.hasNext()) {
                    ((SnoreDbBuff) it.next()).setSsoid(data.getSsoid());
                }
                new ypj().c(CollectionsKt.listOf(snoreResultBean));
            }
            List<TypicalFragmentBean> typicalFragmentBeanList = data.getTypicalFragmentBeanList();
            Intrinsics.checkNotNull(typicalFragmentBeanList);
            boolean z = false;
            for (TypicalFragmentBean typicalFragmentBean : typicalFragmentBeanList) {
                if (!Intrinsics.areEqual(data.getSsoid(), typicalFragmentBean.getSsoid())) {
                    typicalFragmentBean.setSsoid(data.getSsoid());
                    z = true;
                }
            }
            if (z) {
                new hxn().c(typicalFragmentBeanList);
            }
        }

        public final void e(SleepDayStat data, List<SleepDayStat> saveList) {
            SleepMainData sleepMainData = data.getSleepMainData();
            boolean z = false;
            if (sleepMainData != null && !Intrinsics.areEqual(data.getSsoid(), sleepMainData.getSsoid())) {
                String ssoid = data.getSsoid();
                if (ssoid == null) {
                    ssoid = "";
                }
                sleepMainData.setSsoid(ssoid);
                for (SleepPiece sleepPiece : sleepMainData.getSleepUnitDataList()) {
                    String ssoid2 = data.getSsoid();
                    if (ssoid2 == null) {
                        ssoid2 = "";
                    }
                    sleepPiece.setSsoid(ssoid2);
                }
                z = true;
            }
            for (SleepDayFrgData sleepDayFrgData : data.getSleepDayFrgDataList()) {
                if (!Intrinsics.areEqual(data.getSsoid(), sleepDayFrgData.getSsoid())) {
                    String ssoid3 = data.getSsoid();
                    if (ssoid3 == null) {
                        ssoid3 = "";
                    }
                    sleepDayFrgData.setSsoid(ssoid3);
                    for (SleepPiece sleepPiece2 : sleepDayFrgData.getSleepUnitDataList()) {
                        String ssoid4 = data.getSsoid();
                        if (ssoid4 == null) {
                            ssoid4 = "";
                        }
                        sleepPiece2.setSsoid(ssoid4);
                    }
                    z = true;
                }
            }
            if (z) {
                saveList.add(data);
            }
        }

        public Companion() {
        }
    }
}
