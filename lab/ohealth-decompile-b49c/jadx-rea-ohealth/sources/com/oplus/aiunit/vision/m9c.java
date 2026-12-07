package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/m9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class m9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/m9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "b", "c", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateHeartRateUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateHeartRateUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateHeartRateUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1869#2,2:127\n1869#2,2:129\n1869#2,2:131\n*S KotlinDebug\n*F\n+ 1 MigrateHeartRateUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateHeartRateUtil$Companion\n*L\n44#1:127,2\n75#1:129,2\n108#1:131,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.m9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBHeartRate> listI = mDB.Y().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                List<DBHeartRate> list = listI;
                int size = 0;
                if (!list.isEmpty()) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBHeartRate) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateHeartRateUtil", "save hr data detail:" + new t79().d(listI));
                    uck.b(1008).a(new ArrayList(list), false);
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.Y().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            do {
                size = 0;
                List<DBHeartRateDataStat> listL = mDB.Z().l(0, i, 5000, noAccountSsoid);
                Intrinsics.checkNotNull(listL);
                List<DBHeartRateDataStat> list = listL;
                if (!list.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBHeartRateDataStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateHeartRateUtil", "save hr data stat start");
                    uck.b(1009).a(new ArrayList(list), false);
                    size = listL.size();
                    i = listL.get(size - 1).getDate();
                }
            } while (size >= 5000);
            mDB.Z().d(noAccountSsoid);
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBHeartRateWarning> listI = mDB.b0().i(0L, jCurrentTimeMillis, 5000, str);
                Intrinsics.checkNotNull(listI);
                if (listI.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBHeartRateWarning) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateHeartRateUtil", "save hr data warning:" + new ab9().d(listI));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.b0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
