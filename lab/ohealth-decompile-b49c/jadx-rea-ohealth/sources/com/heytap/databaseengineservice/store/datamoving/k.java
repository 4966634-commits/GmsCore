package com.heytap.databaseengineservice.store.datamoving;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.k;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.ku7;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.x1i;
import com.oplus.aiunit.vision.zek;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/k;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0013J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/k$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", "k", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_SS, "q", CmcdData.OBJECT_TYPE_MANIFEST, "o", "Ljava/io/File;", "file", "uid", "u", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", "G", "D", "x", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "data", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "H", ExifInterface.LONGITUDE_EAST, "y", "B", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingSportRecordUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingSportRecordUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSportRecordUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n1869#2,2:270\n1869#2,2:272\n1869#2,2:274\n1869#2,2:276\n1869#2,2:278\n1869#2,2:280\n*S KotlinDebug\n*F\n+ 1 MovingSportRecordUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingSportRecordUtil$Companion\n*L\n138#1:270,2\n149#1:272,2\n180#1:274,2\n206#1:276,2\n230#1:278,2\n257#1:280,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit C(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            k.INSTANCE.B(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit F(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            k.INSTANCE.E(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit I(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            k.INSTANCE.H(it, str);
            return Unit.INSTANCE;
        }

        public static final List l(AppDatabase appDatabase, String str, long j) {
            return appDatabase.S0().j(0L, j, 20, str);
        }

        public static final List n(AppDatabase appDatabase, String str, long j) {
            return appDatabase.H().g(0L, j, 20, 1, str);
        }

        public static final List p(AppDatabase appDatabase, String str, int i) {
            return appDatabase.I().g(str, 0, i, 1, 20);
        }

        public static final List r(AppDatabase appDatabase, String str, long j) {
            return appDatabase.R0().i(0L, j, 5000, str);
        }

        public static final List t(AppDatabase appDatabase, String str, int i) {
            return appDatabase.b1().l(0, i, 5000, str);
        }

        public static final Unit w(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            k.INSTANCE.v(it, str);
            return Unit.INSTANCE;
        }

        public static final Unit z(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            k.INSTANCE.y(it, str);
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void A(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.mic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.C(uid, (String) obj);
                }
            });
        }

        public final void B(String data, String uid) {
            List<DBExerciseLoad> listD = nk8.d(data, DBExerciseLoad.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBExerciseLoad) listD.get(0)).getSsoid(), uid)) {
                    for (DBExerciseLoad dBExerciseLoad : listD) {
                        dBExerciseLoad.setSsoid(uid);
                        dBExerciseLoad.setSyncStatus(0);
                    }
                }
                wm4.c("MovingSportRecordUtil", "saveExerciseLoad size: " + listD.size());
                uck.b(1078).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void D(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.kic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.F(uid, (String) obj);
                }
            });
        }

        public final void E(String data, String uid) {
            List listD = nk8.d(data, DBSportMetadata.class);
            if (listD != null) {
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    ((DBSportMetadata) it.next()).setSsoid(uid);
                }
                new zek().d(listD);
                wm4.c("MovingSportRecordUtil", "saveMetadata size: " + listD.size());
                listD.clear();
            }
        }

        @JvmStatic
        public final void G(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.oic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.I(uid, (String) obj);
                }
            });
        }

        public final void H(String data, String uid) {
            List<DBOneTimeSportStat> listD = nk8.d(data, DBOneTimeSportStat.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBOneTimeSportStat) listD.get(0)).getSsoid(), uid)) {
                    for (DBOneTimeSportStat dBOneTimeSportStat : listD) {
                        dBOneTimeSportStat.setSsoid(uid);
                        dBOneTimeSportStat.setSyncStatus(0);
                    }
                }
                wm4.c("MovingSportRecordUtil", "saveStat size: " + listD.size());
                uck.b(1005).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void k(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 20, companion.g() + File.separator + "onetimesport.txt", new Function1() { // from class: com.oplus.aiunit.vision.gic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.l(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void m(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 20, companion.g() + File.separator + "exerciseintensity.txt", new Function1() { // from class: com.oplus.aiunit.vision.fic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.n(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void o(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 20, companion.g() + File.separator + "exerciseload.txt", new Function1() { // from class: com.oplus.aiunit.vision.jic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.p(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void q(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "onetimesportmetadata.txt", new Function1() { // from class: com.oplus.aiunit.vision.iic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.r(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void s(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.n(mDB, 5000, companion.g() + File.separator + "onetimesportstat.txt", new Function1() { // from class: com.oplus.aiunit.vision.hic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.t(mDB, ssoid, ((Integer) obj).intValue());
                }
            });
        }

        @JvmStatic
        public final void u(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.lic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.w(uid, (String) obj);
                }
            });
        }

        public final void v(String data, String uid) {
            List<DBOneTimeSport> listD = nk8.d(data, DBOneTimeSport.class);
            if (listD != null) {
                if (Intrinsics.areEqual(((DBOneTimeSport) listD.get(0)).getSsoid(), uid)) {
                    for (DBOneTimeSport dBOneTimeSport : listD) {
                        List listListOf = CollectionsKt.listOf(dBOneTimeSport);
                        if (bfk.e(dBOneTimeSport.getSportMode())) {
                            new ku7().d(listListOf);
                        } else {
                            new x1i().d(listListOf);
                        }
                    }
                } else {
                    for (DBOneTimeSport dBOneTimeSport2 : listD) {
                        dBOneTimeSport2.setSsoid(uid);
                        dBOneTimeSport2.setSyncStatus(0);
                        List listListOf2 = CollectionsKt.listOf(dBOneTimeSport2);
                        if (bfk.e(dBOneTimeSport2.getSportMode())) {
                            new ku7().d(listListOf2);
                        } else {
                            new x1i().d(listListOf2);
                        }
                    }
                }
                wm4.c("MovingSportRecordUtil", "saveDetail size: " + listD.size());
                uck.b(1004).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        @JvmStatic
        public final void x(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.nic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.Companion.z(uid, (String) obj);
                }
            });
        }

        public final void y(String data, String uid) {
            List<DBExerciseIntensity> listD = nk8.d(data, DBExerciseIntensity.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBExerciseIntensity) listD.get(0)).getSsoid(), uid)) {
                    for (DBExerciseIntensity dBExerciseIntensity : listD) {
                        dBExerciseIntensity.setSsoid(uid);
                        dBExerciseIntensity.setSyncStatus(0);
                    }
                }
                wm4.c("MovingSportRecordUtil", "saveExerciseIntensity size: " + listD.size());
                uck.b(1079).a(new ArrayList(listD), false);
                listD.clear();
            }
        }

        public Companion() {
        }
    }
}
