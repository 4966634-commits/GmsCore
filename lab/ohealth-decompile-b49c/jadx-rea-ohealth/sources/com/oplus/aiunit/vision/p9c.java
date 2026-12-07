package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/p9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/p9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigratePhysicalMentalUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigratePhysicalMentalUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigratePhysicalMentalUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1869#2,2:129\n1869#2,2:131\n1869#2,2:133\n*S KotlinDebug\n*F\n+ 1 MigratePhysicalMentalUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigratePhysicalMentalUtil$Companion\n*L\n45#1:129,2\n76#1:131,2\n110#1:133,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.p9c$a, reason: from kotlin metadata */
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
            int i = h55.i(System.currentTimeMillis());
            while (true) {
                String str = noAccountSsoid;
                List<DBPhysicalMentalAchievement> listK = mDB.l0().k(0, i, 5000, 1, str);
                if (listK.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listK.iterator();
                    while (it.hasNext()) {
                        ((DBPhysicalMentalAchievement) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigratePhysicalMentalUtil", "save pm data achievement:" + mDB.l0().a(listK));
                    size = listK.size();
                    i = listK.get(size + (-1)).getDate();
                }
                if (size < 5000) {
                    mDB.l0().d(str);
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
                List<DBPhysicalMentalStatus> listL = mDB.m0().l(0L, jCurrentTimeMillis, 5000, 1, str);
                List<DBPhysicalMentalStatus> list = listL;
                int size = 0;
                if (!list.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBPhysicalMentalStatus) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigratePhysicalMentalUtil", "save pm data detail:" + new mle().d(listL));
                    uck.b(1073).a(new ArrayList(list), false);
                    size = listL.size();
                    jCurrentTimeMillis = listL.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.m0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            while (true) {
                String str = noAccountSsoid;
                List<DBPhysicalMentalStat> listK = mDB.n0().k(0, i, 5000, 1, str);
                List<DBPhysicalMentalStat> list = listK;
                int size = 0;
                if (!list.isEmpty()) {
                    Iterator<T> it = listK.iterator();
                    while (it.hasNext()) {
                        ((DBPhysicalMentalStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigratePhysicalMentalUtil", "save pm data stat start");
                    uck.b(1074).a(new ArrayList(list), false);
                    size = listK.size();
                    i = listK.get(size - 1).getDate();
                }
                if (size < 5000) {
                    mDB.n0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
