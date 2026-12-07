package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.gymstrengthtraining.StrengthTrainingAction;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class t9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/t9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", "e", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "f", CmcdData.STREAMING_FORMAT_HLS, "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "g", "c", "d", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateSportRecordUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateSportRecordUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSportRecordUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1869#2,2:208\n1869#2,2:210\n1869#2,2:212\n*S KotlinDebug\n*F\n+ 1 MigrateSportRecordUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateSportRecordUtil$Companion\n*L\n53#1:208,2\n94#1:210,2\n132#1:212,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.t9c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateSportRecordUtil", "delete no account sport metadata data");
            mDB.R0().d(noAccountSsoid);
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            wm4.c("MigrateSportRecordUtil", "delete no account track metadata data");
            mDB.a1().d(noAccountSsoid);
        }

        @JvmStatic
        public final void c(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("MigrateSportRecordUtil", "update recovery data");
            mDB.H().d(noAccountSsoid, ssoid);
        }

        @JvmStatic
        public final void d(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("MigrateSportRecordUtil", "update recovery data");
            mDB.I().d(noAccountSsoid, ssoid);
        }

        @JvmStatic
        public final void e(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String str = noAccountSsoid;
                List<DBOneTimeSport> listJ = mDB.S0().j(0L, jCurrentTimeMillis, 20, str);
                Intrinsics.checkNotNull(listJ);
                int size = 0;
                if (!listJ.isEmpty()) {
                    for (DBOneTimeSport dBOneTimeSport : listJ) {
                        dBOneTimeSport.setSsoid(ssoid);
                        if (bfk.e(dBOneTimeSport.getSportMode())) {
                            Intrinsics.checkNotNull(dBOneTimeSport);
                            arrayList.add(dBOneTimeSport);
                        } else {
                            Intrinsics.checkNotNull(dBOneTimeSport);
                            arrayList2.add(dBOneTimeSport);
                        }
                    }
                    wm4.c("MigrateSportRecordUtil", "save one time sport fit:" + new ku7().d(arrayList) + ", sport:" + new x1i().d(arrayList2));
                    uck.b(1004).a(listJ, false);
                    size = listJ.size();
                    jCurrentTimeMillis = listJ.get(size + (-1)).getStartTimestamp();
                }
                if (size < 20) {
                    mDB.S0().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        @JvmStatic
        public final void f(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            int size;
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            int i = h55.i(System.currentTimeMillis());
            do {
                size = 0;
                List<DBOneTimeSportStat> listL = mDB.b1().l(0, i, 5000, noAccountSsoid);
                Intrinsics.checkNotNull(listL);
                if (!listL.isEmpty()) {
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        ((DBOneTimeSportStat) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateSportRecordUtil", "save one time sport data stat start");
                    uck.b(1005).a(listL, false);
                    size = listL.size();
                    i = listL.get(size - 1).getDate();
                }
            } while (size >= 5000);
            mDB.b1().d(noAccountSsoid);
        }

        @JvmStatic
        public final void g(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("MigrateSportRecordUtil", "update recovery data");
            mDB.r0().d(noAccountSsoid, ssoid);
        }

        @JvmStatic
        public final void h(@NotNull AppDatabase mDB, @NotNull String noAccountSsoid, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(noAccountSsoid, "noAccountSsoid");
            String ssoid2 = ssoid;
            Intrinsics.checkNotNullParameter(ssoid2, "ssoid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                List<DBStrengthTrainingAction> listI = mDB.T0().i(noAccountSsoid, 0L, jCurrentTimeMillis, 1, 200);
                ArrayList arrayList = new ArrayList();
                for (DBStrengthTrainingAction dBStrengthTrainingAction : listI) {
                    arrayList.add(new StrengthTrainingAction(ssoid2, dBStrengthTrainingAction.getDataClient(), dBStrengthTrainingAction.getWorkoutStartTime(), dBStrengthTrainingAction.getWorkoutType(), dBStrengthTrainingAction.getActionIndex(), dBStrengthTrainingAction.getActionId(), dBStrengthTrainingAction.getSetIndex(), dBStrengthTrainingAction.getValueUnitType(), dBStrengthTrainingAction.getValue(), dBStrengthTrainingAction.getWeightType(), dBStrengthTrainingAction.getWeightValue(), dBStrengthTrainingAction.getDuration(), dBStrengthTrainingAction.getRestDuration(), dBStrengthTrainingAction.getDisplay(), dBStrengthTrainingAction.getBreakthroughType()));
                    ssoid2 = ssoid;
                }
                int size = 0;
                if (!arrayList.isEmpty()) {
                    wm4.c("MigrateSportRecordUtil", "save strengthTrainingAction data:" + (new shl().c(arrayList) == 0));
                    size = listI.size();
                    jCurrentTimeMillis = listI.get(size + (-1)).getStartTimestamp();
                }
                if (size < 200) {
                    mDB.T0().d(noAccountSsoid);
                    return;
                }
                ssoid2 = ssoid;
            }
        }

        public Companion() {
        }
    }
}
