package com.heytap.databaseengineservice.store.datamoving;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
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
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.i;
import com.heytap.databaseengineservice.store.merge.SleepMerge;
import com.oplus.aiunit.vision.f12;
import com.oplus.aiunit.vision.f2j;
import com.oplus.aiunit.vision.jf6;
import com.oplus.aiunit.vision.m6j;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.wm4;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/i;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\tJ'\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\tJ#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010\u001cJ\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u001cJ\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u001cJ'\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010&J'\u0010(\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010&J'\u0010)\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010&J'\u0010*\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010&J'\u0010+\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b+\u0010&J'\u0010,\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010&R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/i$a;", "", "<init>", "()V", "", "data", "uid", "", "I", "(Ljava/lang/String;Ljava/lang/String;)V", "X", UserInfo.SEX_FEMALE, "U", "L", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", UserInfo.SEX_OTHER, "(Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "R", "ssoid", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayFrgData;", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "C", "q", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", "w", "y", "Ljava/io/File;", "file", "H", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", ExifInterface.LONGITUDE_WEST, ExifInterface.LONGITUDE_EAST, ExifInterface.GPS_DIRECTION_TRUE, "K", "N", "Q", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingSleepUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingSleepUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSleepUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,400:1\n1869#2,2:401\n1869#2,2:403\n1869#2,2:405\n1869#2,2:407\n1869#2,2:409\n1869#2,2:411\n1869#2,2:413\n1869#2,2:415\n1869#2:417\n1869#2,2:418\n1870#2:420\n*S KotlinDebug\n*F\n+ 1 MovingSleepUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSleepUtil$Companion\n*L\n181#1:401,2\n207#1:403,2\n234#1:405,2\n261#1:407,2\n288#1:409,2\n315#1:411,2\n341#1:413,2\n379#1:415,2\n389#1:417\n391#1:418,2\n389#1:420\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final List B(AppDatabase appDatabase, String str, long j) {
            return appDatabase.C0().j(str, 0L, j, 5000);
        }

        public static final List D(AppDatabase appDatabase, String str, int i) {
            return appDatabase.F0().l(0, i, 5000, str);
        }

        public static final Unit G(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.F(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit J(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.I(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit M(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.L(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit P(AppDatabase appDatabase, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.O(it, appDatabase, str);
            return Unit.INSTANCE;
        }

        public static final Unit S(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.R(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit V(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.U(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit Y(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            i.INSTANCE.X(it, str);
            return Unit.INSTANCE;
        }

        public static final List r(AppDatabase appDatabase, String str, long j) {
            return appDatabase.u().i(0L, j, 5000, str);
        }

        public static final List t(AppDatabase appDatabase, String str, long j) {
            return appDatabase.x0().i(0L, j, 5000, str);
        }

        public static final List v(AppDatabase appDatabase, String str, long j) {
            return appDatabase.E().c(0L, j, 5000, str);
        }

        public static final List x(AppDatabase appDatabase, String str, int i) {
            return appDatabase.F().l(0, i, 5000, str);
        }

        public static final List z(AppDatabase appDatabase, String str, int i) {
            return appDatabase.A0().p(str, 0, i, 1, 200);
        }

        @JvmStatic
        public final void A(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "sleepindex.txt", new Function1() { // from class: com.oplus.aiunit.vision.qhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.B(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void C(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "sleepstat.txt", new Function1() { // from class: com.oplus.aiunit.vision.shc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.D(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void E(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.khc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.G(uid, (String) obj);
                }
            });
        }

        public final void F(String data, String uid) {
            List<DBBreathRate> listD = nk8.d(data, DBBreathRate.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBBreathRate) listD.get(0)).getSsoid(), uid)) {
                    for (DBBreathRate dBBreathRate : listD) {
                        dBBreathRate.setSsoid(uid);
                        dBBreathRate.setSyncStatus(0);
                    }
                }
                new f12().d(listD);
                wm4.c("MovingSleepUtil", "saveBreathRate size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void H(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.nhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.J(uid, (String) obj);
                }
            });
        }

        public final void I(String data, String uid) {
            List<DBSleep> listD = nk8.d(data, DBSleep.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSleep) listD.get(0)).getSsoid(), uid)) {
                    for (DBSleep dBSleep : listD) {
                        dBSleep.setSsoid(uid);
                        dBSleep.setSyncStatus(0);
                    }
                }
                new SleepMerge().d(listD);
                wm4.c("MovingSleepUtil", "saveDetail size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void K(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.whc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.M(uid, (String) obj);
                }
            });
        }

        public final void L(String data, String uid) {
            List<DBDisturbSleep> listD = nk8.d(data, DBDisturbSleep.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (DBDisturbSleep dBDisturbSleep : listD) {
                        dBDisturbSleep.setSsoid(uid);
                        dBDisturbSleep.setSyncStatus(0);
                    }
                }
                new jf6().p(listD);
                wm4.c("MovingSleepUtil", "saveDisturbSleep size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void N(@NotNull final AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.mhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.P(mDB, uid, (String) obj);
                }
            });
        }

        public final void O(String data, AppDatabase mDB, String uid) {
            List<DBDisturbSleepStat> listD = nk8.d(data, DBDisturbSleepStat.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (DBDisturbSleepStat dBDisturbSleepStat : listD) {
                        dBDisturbSleepStat.setSsoid(uid);
                        dBDisturbSleepStat.setSyncStatus(0);
                    }
                }
                mDB.F().a(listD);
                wm4.c("MovingSleepUtil", "saveDisturbSleepStat size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void Q(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.uhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.S(uid, (String) obj);
                }
            });
        }

        public final void R(String data, String uid) {
            String str = uid;
            List<DBSleepDayStat> listD = nk8.d(data, DBSleepDayStat.class);
            if (listD != null) {
                ArrayList arrayList = new ArrayList();
                for (DBSleepDayStat dBSleepDayStat : listD) {
                    ArrayList arrayList2 = arrayList;
                    String deviceUniqueId = dBSleepDayStat.getDeviceUniqueId();
                    int date = dBSleepDayStat.getDate();
                    long sleepInTime = dBSleepDayStat.getSleepInTime();
                    long sleepOutTime = dBSleepDayStat.getSleepOutTime();
                    int totalSleepTime = dBSleepDayStat.getTotalSleepTime();
                    int totalDeepSleepTime = dBSleepDayStat.getTotalDeepSleepTime();
                    int totalLightlySleepTime = dBSleepDayStat.getTotalLightlySleepTime();
                    int totalREMSleepTime = dBSleepDayStat.getTotalREMSleepTime();
                    int totalWakeTime = dBSleepDayStat.getTotalWakeTime();
                    int wakeCount = dBSleepDayStat.getWakeCount();
                    boolean calibrated = dBSleepDayStat.getCalibrated();
                    int score = dBSleepDayStat.getScore();
                    Companion companion = i.INSTANCE;
                    arrayList2.add(new SleepDayStat(str, deviceUniqueId, date, sleepInTime, sleepOutTime, totalSleepTime, totalDeepSleepTime, totalLightlySleepTime, totalREMSleepTime, totalWakeTime, wakeCount, calibrated, score, companion.p(dBSleepDayStat.getSleepMainData(), str), companion.o(dBSleepDayStat.getSleepDayFrgDataList(), str), dBSleepDayStat.getDataVersion(), dBSleepDayStat.getSource(), dBSleepDayStat.getStandardTime(), dBSleepDayStat.getRestInTime(), dBSleepDayStat.getRestOutTime()));
                    str = uid;
                    arrayList = arrayList2;
                }
                ArrayList arrayList3 = arrayList;
                new f2j().c(arrayList3);
                wm4.c("MovingSleepUtil", "saveSleepDayStat size: " + arrayList3.size());
                listD.clear();
                arrayList3.clear();
            }
        }

        @JvmStatic
        public final void T(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.lhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.V(uid, (String) obj);
                }
            });
        }

        public final void U(String data, String uid) {
            List<DBSleepIndex> listD = nk8.d(data, DBSleepIndex.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSleepIndex) listD.get(0)).getSsoid(), uid)) {
                    for (DBSleepIndex dBSleepIndex : listD) {
                        dBSleepIndex.setSsoid(uid);
                        dBSleepIndex.setSyncStatus(0);
                    }
                }
                new m6j().d(listD);
                wm4.c("MovingSleepUtil", "saveSleepIndex size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void W(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.vhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.Y(uid, (String) obj);
                }
            });
        }

        public final void X(String data, String uid) {
            List<DBSleepDataStat> listD = nk8.d(data, DBSleepDataStat.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSleepDataStat) listD.get(0)).getSsoid(), uid)) {
                    for (DBSleepDataStat dBSleepDataStat : listD) {
                        dBSleepDataStat.setSsoid(uid);
                        dBSleepDataStat.setSyncStatus(0);
                    }
                }
                wm4.c("MovingSleepUtil", "saveStat size: " + listD.size());
                uck.b(1011).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        public final List<SleepDayFrgData> o(String data, String ssoid) {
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

        public final SleepMainData p(String data, String ssoid) {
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
        public final void q(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "breathrate.txt", new Function1() { // from class: com.oplus.aiunit.vision.rhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.r(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void s(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "sleep.txt", new Function1() { // from class: com.oplus.aiunit.vision.thc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.t(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void u(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "disturbsleep.txt", new Function1() { // from class: com.oplus.aiunit.vision.jhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.v(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void w(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "disturbsleepstat.txt", new Function1() { // from class: com.oplus.aiunit.vision.phc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.x(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void y(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 200, companion.g() + File.separator + "sleepdaystat.txt", new Function1() { // from class: com.oplus.aiunit.vision.ohc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.Companion.z(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        public Companion() {
        }
    }
}
