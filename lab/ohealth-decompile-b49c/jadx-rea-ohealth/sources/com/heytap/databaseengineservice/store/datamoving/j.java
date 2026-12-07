package com.heytap.databaseengineservice.store.datamoving;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.j;
import com.oplus.aiunit.vision.ms1;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.yxj;
import com.oplus.aiunit.vision.yy8;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/j;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/j$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "o", "k", "Ljava/io/File;", "file", "uid", "q", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", "w", "z", "t", "data", "r", "(Ljava/lang/String;Ljava/lang/String;)V", "x", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingSpo2Util.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingSpo2Util.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSpo2Util$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n1869#2,2:217\n1869#2,2:219\n1869#2,2:221\n1869#2,2:223\n*S KotlinDebug\n*F\n+ 1 MovingSpo2Util.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSpo2Util$Companion\n*L\n121#1:217,2\n150#1:219,2\n177#1:221,2\n204#1:223,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit B(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            j.INSTANCE.A(it, str);
            return Unit.INSTANCE;
        }

        public static final List j(AppDatabase appDatabase, String str, long j) {
            return appDatabase.n().i(0L, j, 5000, str);
        }

        public static final List l(AppDatabase appDatabase, String str, long j) {
            return appDatabase.U().i(0L, j, 200, str);
        }

        public static final List n(AppDatabase appDatabase, String str, int i) {
            return appDatabase.o().l(0, i, 5000, str);
        }

        public static final List p(AppDatabase appDatabase, String str, long j) {
            return appDatabase.O0().i(0L, j, 5000, str);
        }

        public static final Unit s(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            j.INSTANCE.r(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit v(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            j.INSTANCE.u(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit y(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            j.INSTANCE.x(it, str);
            return Unit.INSTANCE;
        }

        public final void A(String data, String uid) {
            List<DBSpo2Warning> listD = nk8.d(data, DBSpo2Warning.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBSpo2Warning) listD.get(0)).getSsoid(), uid)) {
                    for (DBSpo2Warning dBSpo2Warning : listD) {
                        dBSpo2Warning.setSsoid(uid);
                        dBSpo2Warning.setSyncStatus(0);
                    }
                }
                new yxj().d(listD);
                wm4.c("MovingSpo2Util", "saveWarning size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void i(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "spo2.txt", new Function1() { // from class: com.oplus.aiunit.vision.xhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.j(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void k(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 200, companion.g() + File.separator + "healthorigindata.txt", new Function1() { // from class: com.oplus.aiunit.vision.zhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.l(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void m(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "spo2stat.txt", new Function1() { // from class: com.oplus.aiunit.vision.yhc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.n(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void o(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "spo2warning.txt", new Function1() { // from class: com.oplus.aiunit.vision.aic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.p(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void q(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.cic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.s(uid, (String) obj);
                }
            });
        }

        public final void r(String data, String uid) {
            List<DBBloodOxygenSaturation> listD = nk8.d(data, DBBloodOxygenSaturation.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBBloodOxygenSaturation) listD.get(0)).getSsoid(), uid)) {
                    for (DBBloodOxygenSaturation dBBloodOxygenSaturation : listD) {
                        dBBloodOxygenSaturation.setSsoid(uid);
                        dBBloodOxygenSaturation.setSyncStatus(0);
                    }
                }
                new ms1().d(listD);
                wm4.c("MovingSpo2Util", "saveDetail size: " + listD.size());
                uck.b(1014).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void t(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.eic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.v(uid, (String) obj);
                }
            });
        }

        public final void u(String data, String uid) {
            List<DBHealthOriginData> listD = nk8.d(data, DBHealthOriginData.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBHealthOriginData) listD.get(0)).getSsoid(), uid)) {
                    for (DBHealthOriginData dBHealthOriginData : listD) {
                        dBHealthOriginData.setSsoid(uid);
                        dBHealthOriginData.setSyncStatus(0);
                    }
                }
                new yy8().d(listD);
                wm4.c("MovingSpo2Util", "saveOrigin size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void w(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.bic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.y(uid, (String) obj);
                }
            });
        }

        public final void x(String data, String uid) {
            List<DBBloodOxygenSaturationDataStat> listD = nk8.d(data, DBBloodOxygenSaturationDataStat.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBBloodOxygenSaturationDataStat) listD.get(0)).getSsoid(), uid)) {
                    for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat : listD) {
                        dBBloodOxygenSaturationDataStat.setSsoid(uid);
                        dBBloodOxygenSaturationDataStat.setSyncStatus(0);
                    }
                }
                wm4.c("MovingSpo2Util", "saveStat size: " + listD.size());
                uck.b(1015).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void z(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.dic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.Companion.B(uid, (String) obj);
                }
            });
        }

        public Companion() {
        }
    }
}
