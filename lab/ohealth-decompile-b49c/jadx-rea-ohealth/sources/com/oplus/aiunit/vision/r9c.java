package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.store.merge.SleepMerge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/r9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class r9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0013J#\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/r9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "f", "k", "g", CmcdData.STREAMING_FORMAT_HLS, "j", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "data", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayFrgData;", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateSleepUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateSleepUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSleepUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,327:1\n1869#2,2:328\n1869#2,2:330\n1869#2,2:332\n1869#2,2:334\n1869#2,2:336\n1869#2,2:338\n1869#2,2:340\n1869#2,2:342\n1869#2:344\n1869#2,2:345\n1870#2:347\n*S KotlinDebug\n*F\n+ 1 MigrateSleepUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSleepUtil$Companion\n*L\n54#1:328,2\n89#1:330,2\n118#1:332,2\n146#1:334,2\n178#1:336,2\n206#1:338,2\n240#1:340,2\n285#1:342,2\n295#1:344\n297#1:345,2\n295#1:347\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.r9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateSleepUtil", "delete no account sleep frag data");
            mDB.y0().d(noAccountSsoid);
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateSleepUtil", "delete no account sleep main data");
            mDB.z0().d(noAccountSsoid);
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateSleepUtil", "delete no account sleep piece data");
            mDB.D0().d(noAccountSsoid);
        }

        public final List<SleepDayFrgData> d(String data, String ssoid) {
            List<SleepDayFrgData> listD = nk8.d(data, SleepDayFrgData.class);
            List<SleepDayFrgData> list = listD;
            if (list != null && !list.isEmpty()) {
                for (SleepDayFrgData sleepDayFrgData : listD) {
                    sleepDayFrgData.setSsoid(ssoid);
                    Iterator<T> it = sleepDayFrgData.getSleepUnitDataList().iterator();
                    while (it.hasNext()) {
                        ((SleepPiece) it.next()).setSsoid(ssoid);
                    }
                }
            }
            return listD == null ? new ArrayList() : listD;
        }

        public final SleepMainData e(String data, String ssoid) {
            SleepMainData sleepMainData = (SleepMainData) nk8.a(data, SleepMainData.class);
            if (sleepMainData != null) {
                sleepMainData.setSsoid(ssoid);
                Iterator<T> it = sleepMainData.getSleepUnitDataList().iterator();
                while (it.hasNext()) {
                    ((SleepPiece) it.next()).setSsoid(ssoid);
                }
            }
            return sleepMainData;
        }

        @JvmStatic
        public final void f(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBBreathRate> listI = mDB.u().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBBreathRate) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save breath rate:" + new f12().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.u().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void g(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBDisturbSleep> listC = mDB.E().c(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listC);
                if (listC.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listC.iterator();
                    while (it.hasNext()) {
                        ((DBDisturbSleep) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save disturb sleep data:" + new jf6().p(listC));
                    size = listC.size();
                    jCurrentTimeMillis = listC.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.E().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void h(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            do {
                size = 0;
                List<DBDisturbSleepStat> listL = mDB.F().l(0, i, 5000, noAccountSsoid);
                Intrinsics.checkNotNull(listL);
                if (!listL.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBDisturbSleepStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save disturb sleep stat:" + mDB.F().a(listL));
                    size = listL.size();
                    i = listL.get(size + (-1)).getDate();
                }
            } while (size >= 5000);
            mDB.F().d(noAccountSsoid);
        }

        @JvmStatic
        public final void i(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSleep> listI = mDB.x0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                int size = 0;
                if (!listI.isEmpty()) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSleep) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save sleep data detail:" + new SleepMerge().d(listI));
                    n80.b(1).a(listI.get(0).getDeviceUniqueId(), h55.q(System.currentTimeMillis()), h55.p(System.currentTimeMillis()), false);
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.x0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void j(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            String noAccountSsoid2 = noAccountSsoid;
            String ssoid2 = ssoid;
            AppDatabase mDB2 = mDB;
            Intrinsics.checkNotNullParameter(mDB2, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid2, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid2, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            while (true) {
                ArrayList arrayList = new ArrayList();
                List<DBSleepDayStat> listP = mDB2.A0().p(noAccountSsoid2, 0, i, 1, 200);
                if (listP.isEmpty()) {
                    size = 0;
                } else {
                    for (DBSleepDayStat dBSleepDayStat : listP) {
                        List<DBSleepDayStat> list = listP;
                        String deviceUniqueId = dBSleepDayStat.getDeviceUniqueId();
                        int date = dBSleepDayStat.getDate();
                        long sleepInTime = dBSleepDayStat.getSleepInTime();
                        long sleepOutTime = dBSleepDayStat.getSleepOutTime();
                        ArrayList arrayList2 = arrayList;
                        int totalSleepTime = dBSleepDayStat.getTotalSleepTime();
                        int totalDeepSleepTime = dBSleepDayStat.getTotalDeepSleepTime();
                        int totalLightlySleepTime = dBSleepDayStat.getTotalLightlySleepTime();
                        int totalREMSleepTime = dBSleepDayStat.getTotalREMSleepTime();
                        int totalWakeTime = dBSleepDayStat.getTotalWakeTime();
                        int wakeCount = dBSleepDayStat.getWakeCount();
                        boolean calibrated = dBSleepDayStat.getCalibrated();
                        int score = dBSleepDayStat.getScore();
                        Companion companion = r9c.INSTANCE;
                        arrayList2.add(new SleepDayStat(ssoid, deviceUniqueId, date, sleepInTime, sleepOutTime, totalSleepTime, totalDeepSleepTime, totalLightlySleepTime, totalREMSleepTime, totalWakeTime, wakeCount, calibrated, score, companion.e(dBSleepDayStat.getSleepMainData(), ssoid2), companion.d(dBSleepDayStat.getSleepDayFrgDataList(), ssoid2), dBSleepDayStat.getDataVersion(), dBSleepDayStat.getSource(), dBSleepDayStat.getStandardTime(), dBSleepDayStat.getRestInTime(), dBSleepDayStat.getRestOutTime()));
                        listP = list;
                        ssoid2 = ssoid;
                        arrayList = arrayList2;
                    }
                    List<DBSleepDayStat> list2 = listP;
                    wm4.c("MigrateSleepUtil", "save sleep day stat start");
                    new f2j().c(arrayList);
                    size = list2.size();
                    i = list2.get(size - 1).getDate();
                }
                if (size < 200) {
                    mDB.A0().d(noAccountSsoid);
                    return;
                } else {
                    mDB2 = mDB;
                    noAccountSsoid2 = noAccountSsoid;
                    ssoid2 = ssoid;
                }
            }
        }

        @JvmStatic
        public final void k(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSleepIndex> listJ = mDB.C0().j(str, 0L, jCurrentTimeMillis, 5000);
                Intrinsics.checkNotNull(listJ);
                if (listJ.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listJ.iterator();
                    while (it.hasNext()) {
                        ((DBSleepIndex) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save sleep index data:" + new m6j().d(listJ));
                    size = listJ.size();
                    jCurrentTimeMillis = listJ.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.C0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void l(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            do {
                size = 0;
                List<DBSleepDataStat> listL = mDB.F0().l(0, i, 5000, noAccountSsoid);
                Intrinsics.checkNotNull(listL);
                List<DBSleepDataStat> list = listL;
                if (!list.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBSleepDataStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSleepUtil", "save sleep data stat start");
                    uck.b(1011).a(new ArrayList(list), false);
                    size = listL.size();
                    i = listL.get(size - 1).getDate();
                }
            } while (size >= 5000);
            mDB.F0().d(noAccountSsoid);
        }

        public Companion() {
        }
    }
}
