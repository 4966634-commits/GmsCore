package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/s9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class s9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/s9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "c", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateSpo2Util.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateSpo2Util.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSpo2Util$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1869#2,2:153\n1869#2,2:155\n1869#2,2:157\n1869#2,2:159\n*S KotlinDebug\n*F\n+ 1 MigrateSpo2Util.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSpo2Util$Companion\n*L\n41#1:153,2\n72#1:155,2\n101#1:157,2\n133#1:159,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.s9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBHealthOriginData> listI = mDB.U().i(0L, jCurrentTimeMillis, 200, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBHealthOriginData) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSpo2Util", "save health origin data:" + new yy8().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 200) {
                    mDB.U().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBBloodOxygenSaturation> listI = mDB.n().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                int size = 0;
                if (!listI.isEmpty()) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBBloodOxygenSaturation) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSpo2Util", "save spo2 data detail:" + new ms1().d(listI));
                    uck.b(1014).a(listI, false);
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.n().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            do {
                size = 0;
                List<DBBloodOxygenSaturationDataStat> listL = mDB.o().l(0, i, 5000, noAccountSsoid);
                Intrinsics.checkNotNull(listL);
                if (!listL.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBBloodOxygenSaturationDataStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSpo2Util", "save spo2 data stat start");
                    uck.b(1015).a(listL, false);
                    size = listL.size();
                    i = listL.get(size - 1).getDate();
                }
            } while (size >= 5000);
            mDB.o().d(noAccountSsoid);
        }

        @JvmStatic
        public final void d(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBSpo2Warning> listI = mDB.O0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSpo2Warning) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSpo2Util", "save spo2 data warning:" + new yxj().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.O0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
