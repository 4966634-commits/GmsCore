package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.sunshine.Vitamin;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/w9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class w9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/w9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "b", "c", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateSunshineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateSunshineUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSunshineUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,147:1\n1869#2,2:148\n1869#2,2:150\n1869#2,2:152\n*S KotlinDebug\n*F\n+ 1 MigrateSunshineUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSunshineUtil$Companion\n*L\n47#1:148,2\n77#1:150,2\n115#1:152,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.w9c$a, reason: from kotlin metadata */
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
                List<DBSunshineDetail> listI = mDB.W0().i(str, 0L, jCurrentTimeMillis, 1, 5000);
                List<DBSunshineDetail> list = listI;
                int size = 0;
                if (!list.isEmpty()) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        ((DBSunshineDetail) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSunshineUtil", "save sunshine data detail:" + mDB.W0().a(listI));
                    uck.b(zzfjm.zzF).a(new ArrayList(list), false);
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.W0().d(str);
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
            int i = h55.i(System.currentTimeMillis());
            while (true) {
                String str = noAccountSsoid;
                List<DBSunshineStat> listP = mDB.X0().p(str, 0, i, 1, 5000);
                List<DBSunshineStat> list = listP;
                int size = 0;
                if (!list.isEmpty()) {
                    Iterator<T> it = listP.iterator();
                    while (it.hasNext()) {
                        ((DBSunshineStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSunshineUtil", "save pm data stat start");
                    uck.b(1081).a(new ArrayList(list), false);
                    size = listP.size();
                    i = listP.get(size - 1).getDate();
                }
                if (size < 5000) {
                    mDB.X0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            String ssoid2 = ssoid;
            Intrinsics.checkNotNullParameter(ssoid2, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                List<DBVitamin> listI = mDB.j1().i(noAccountSsoid, 0L, jCurrentTimeMillis, 1, 5000);
                ArrayList arrayList = new ArrayList();
                for (DBVitamin dBVitamin : listI) {
                    arrayList.add(new Vitamin(ssoid2, dBVitamin.getDataClient(), dBVitamin.getClientModel(), dBVitamin.getVitaminNameCode(), dBVitamin.getDosage(), dBVitamin.getSource(), dBVitamin.getDataCreatedTimestamp(), dBVitamin.getDisplay()));
                    ssoid2 = ssoid;
                }
                int size = 0;
                if (!arrayList.isEmpty()) {
                    wm4.c("MigrateSunshineUtil", "save vitamin data detail:" + (new yoo().c(arrayList) == 0));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 5000) {
                    mDB.j1().d(noAccountSsoid);
                    return;
                }
                ssoid2 = ssoid;
            }
        }

        public Companion() {
        }
    }
}
