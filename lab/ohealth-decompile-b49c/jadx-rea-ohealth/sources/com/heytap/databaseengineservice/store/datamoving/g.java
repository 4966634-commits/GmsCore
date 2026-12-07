package com.heytap.databaseengineservice.store.datamoving;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.g;
import com.oplus.aiunit.vision.mle;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.vke;
import com.oplus.aiunit.vision.wm4;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/g;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/g$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "k", "g", "Ljava/io/File;", "file", "uid", TtmlNode.TAG_P, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_MANIFEST, "data", "q", "(Ljava/lang/String;Ljava/lang/String;)V", "t", "n", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingPMUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingPMUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingPMUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1869#2,2:173\n1869#2,2:175\n1869#2,2:177\n*S KotlinDebug\n*F\n+ 1 MovingPMUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingPMUtil$Companion\n*L\n104#1:173,2\n133#1:175,2\n161#1:177,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final List h(AppDatabase appDatabase, String str, int i) {
            return appDatabase.l0().k(0, i, 5000, 1, str);
        }

        public static final List j(AppDatabase appDatabase, String str, long j) {
            return appDatabase.m0().l(0L, j, 5000, 1, str);
        }

        public static final List l(AppDatabase appDatabase, String str, int i) {
            return appDatabase.n0().k(0, i, 5000, 1, str);
        }

        public static final Unit o(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            g.INSTANCE.n(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit r(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            g.INSTANCE.q(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit u(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            g.INSTANCE.t(it, str);
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void g(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "physicalmentalachievement.txt", new Function1() { // from class: com.oplus.aiunit.vision.ugc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.h(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void i(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "physicalmental.txt", new Function1() { // from class: com.oplus.aiunit.vision.sgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.j(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void k(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "physicalmentalstat.txt", new Function1() { // from class: com.oplus.aiunit.vision.tgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.l(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void m(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.vgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.o(uid, (String) obj);
                }
            });
        }

        public final void n(String data, String uid) {
            List<PhysicalMentalAchievement> listD = nk8.d(data, PhysicalMentalAchievement.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (PhysicalMentalAchievement physicalMentalAchievement : listD) {
                        physicalMentalAchievement.setSsoid(uid);
                        physicalMentalAchievement.setSyncStatus(0);
                    }
                }
                new vke().c(listD);
                wm4.c("MovingPMUtil", "saveWarning size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void p(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.wgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.r(uid, (String) obj);
                }
            });
        }

        public final void q(String data, String uid) {
            List<DBPhysicalMentalStatus> listD = nk8.d(data, DBPhysicalMentalStatus.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBPhysicalMentalStatus) listD.get(0)).getSsoid(), uid)) {
                    for (DBPhysicalMentalStatus dBPhysicalMentalStatus : listD) {
                        dBPhysicalMentalStatus.setSsoid(uid);
                        dBPhysicalMentalStatus.setSyncStatus(0);
                    }
                }
                new mle().d(listD);
                wm4.c("MovingPMUtil", "saveDetail size: " + listD.size());
                uck.b(1073).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void s(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.xgc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.Companion.u(uid, (String) obj);
                }
            });
        }

        public final void t(String data, String uid) {
            List<DBPhysicalMentalStat> listD = nk8.d(data, DBPhysicalMentalStat.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBPhysicalMentalStat) listD.get(0)).getSsoid(), uid)) {
                    for (DBPhysicalMentalStat dBPhysicalMentalStat : listD) {
                        dBPhysicalMentalStat.setSsoid(uid);
                        dBPhysicalMentalStat.setSyncStatus(0);
                    }
                }
                wm4.c("MovingPMUtil", "saveStat size: " + listD.size());
                uck.b(1074).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        public Companion() {
        }
    }
}
