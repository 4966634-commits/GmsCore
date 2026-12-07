package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/f2j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/s1j;", "d", "Lcom/oplus/aiunit/vision/s1j;", "sleepDayStatDao", "Lcom/oplus/aiunit/vision/z6j;", "e", "Lcom/oplus/aiunit/vision/z6j;", "mainDataStore", "Lcom/oplus/aiunit/vision/s3j;", "f", "Lcom/oplus/aiunit/vision/s3j;", "frgDataStore", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class f2j extends e8k<DBSleepDayStat, SleepDayStat> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final s1j sleepDayStatDao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final z6j mainDataStore;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final s3j frgDataStore;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005`\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/f2j$a;", "", "<init>", "()V", "", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", "dayStat", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/HashMap;", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.f2j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HashMap<String, DBSleepDayStat> a(@NotNull List<DBSleepDayStat> dayStat) {
            Intrinsics.checkNotNullParameter(dayStat, "dayStat");
            HashMap<String, DBSleepDayStat> map = new HashMap<>();
            for (DBSleepDayStat dBSleepDayStat : dayStat) {
                map.put(dBSleepDayStat.getSsoid() + "_" + dBSleepDayStat.getDate(), dBSleepDayStat);
            }
            return map;
        }

        public Companion() {
        }
    }

    public f2j() {
        s1j s1jVarA0 = this.c.A0();
        Intrinsics.checkNotNullExpressionValue(s1jVarA0, "sleepDayStatDao(...)");
        this.sleepDayStatDao = s1jVarA0;
        this.mainDataStore = new z6j();
        this.frgDataStore = new s3j();
    }

    @JvmStatic
    @NotNull
    public static final HashMap<String, DBSleepDayStat> n(@NotNull List<DBSleepDayStat> list) {
        return INSTANCE.a(list);
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<SleepDayStat> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("SleepDayStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SleepDayStatStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String ssoid = list.get(0).getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        long jC = this.sleepDayStatDao.c(ssoid);
        for (SleepDayStat sleepDayStat : list) {
            arrayList2.add(sleepDayStat.getSleepMainData());
            arrayList3.addAll(sleepDayStat.getSleepDayFrgDataList());
            String ssoid2 = sleepDayStat.getSsoid();
            String str = ssoid2 == null ? "" : ssoid2;
            String deviceUniqueId = sleepDayStat.getDeviceUniqueId();
            arrayList.add(new DBSleepDayStat(str, deviceUniqueId == null ? "" : deviceUniqueId, sleepDayStat.getDate(), sleepDayStat.getSleepInTime(), sleepDayStat.getSleepOutTime(), sleepDayStat.getTotalSleepTime(), sleepDayStat.getTotalDeepSleepTime(), sleepDayStat.getTotalLightlySleepTime(), sleepDayStat.getTotalREMSleepTime(), sleepDayStat.getTotalWakeTime(), sleepDayStat.getWakeCount(), sleepDayStat.getCalibration(), sleepDayStat.getScore(), nk8.g(sleepDayStat.getSleepMainData()), nk8.g(sleepDayStat.getSleepDayFrgDataList()), sleepDayStat.getDataVersion(), sleepDayStat.getSource(), sleepDayStat.getStandardTime(), sleepDayStat.getRestInTime(), sleepDayStat.getRestOutTime(), 0, jC, 0));
        }
        this.mainDataStore.c(arrayList2);
        this.frgDataStore.c(arrayList3);
        return !this.sleepDayStatDao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SleepDayStat> g(@NotNull List<DBSleepDayStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("SleepDayStatStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepDayStat> it = dbList.iterator();
        while (it.hasNext()) {
            DBSleepDayStat next = it.next();
            if (next != null) {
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
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSleepDayStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("SleepDayStatStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepDayStatStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        return count > 0 ? this.sleepDayStatDao.p(ssoid, i, i2, sortOrder, count) : this.sleepDayStatDao.n(ssoid, i, i2, sortOrder);
    }
}
