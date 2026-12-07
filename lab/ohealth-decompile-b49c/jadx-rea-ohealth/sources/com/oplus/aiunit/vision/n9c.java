package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class n9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/n9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "b", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateMenstrualCycleUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateMenstrualCycleUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateMenstrualCycleUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1869#2,2:98\n1869#2,2:100\n*S KotlinDebug\n*F\n+ 1 MigrateMenstrualCycleUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateMenstrualCycleUtil$Companion\n*L\n46#1:98,2\n79#1:100,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.n9c$a, reason: from kotlin metadata */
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
                List<DBMenstrualCycle> listM = mDB.f0().m(0L, jCurrentTimeMillis, 5000, 1, str);
                if (listM.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listM.iterator();
                    while (it.hasNext()) {
                        ((DBMenstrualCycle) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateMenstrualCycleUtil", "save menstrual cycle:" + new xwb().d(listM));
                    size = listM.size();
                    jCurrentTimeMillis = listM.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.f0().d(str);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                String str = noAccountSsoid;
                List<DBMenstrualCycleSymptom> listL = mDB.g0().l(0L, jCurrentTimeMillis, 5000, 1, str);
                if (listL.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBMenstrualCycleSymptom) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateMenstrualCycleUtil", "save menstrual cycle symptom:" + new vxb().d(listL));
                    size = listL.size();
                    jCurrentTimeMillis = listL.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.g0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
