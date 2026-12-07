package com.heytap.databaseengineservice.store.datamoving;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.b;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.wm4;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/b$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", "e", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "g", "Ljava/io/File;", "file", "uid", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "data", "j", "(Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingCSUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingCSUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingCSUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1869#2,2:117\n1869#2,2:119\n*S KotlinDebug\n*F\n+ 1 MovingCSUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingCSUtil$Companion\n*L\n79#1:117,2\n105#1:119,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final List f(AppDatabase appDatabase, String str, long j) {
            return appDatabase.z().i(str, 0L, j, 1, 5000);
        }

        public static final List h(AppDatabase appDatabase, String str, long j) {
            return appDatabase.y().h(str, 0L, j, 5000, 1);
        }

        public static final Unit k(AppDatabase appDatabase, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            b.INSTANCE.j(it, appDatabase, str);
            return Unit.INSTANCE;
        }

        public static final Unit n(AppDatabase appDatabase, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            b.INSTANCE.m(it, appDatabase, str);
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void e(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "cervicalspine.txt", new Function1() { // from class: com.oplus.aiunit.vision.lfc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b.Companion.f(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void g(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 5000, companion.g() + File.separator + "cervicalspineaction.txt", new Function1() { // from class: com.oplus.aiunit.vision.mfc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b.Companion.h(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void i(@NotNull final AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.nfc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b.Companion.k(mDB, uid, (String) obj);
                }
            });
        }

        public final void j(String data, AppDatabase mDB, String uid) {
            List<DBCervicalSpine> listD = nk8.d(data, DBCervicalSpine.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (DBCervicalSpine dBCervicalSpine : listD) {
                        dBCervicalSpine.setSsoid(uid);
                        dBCervicalSpine.setSyncStatus(0);
                    }
                }
                wm4.c("MovingCSUtil", "saveCS size: " + listD.size());
                mDB.z().a(listD);
                listD.clear();
            }
        }

        @JvmStatic
        public final void l(@NotNull final AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.ofc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b.Companion.n(mDB, uid, (String) obj);
                }
            });
        }

        public final void m(String data, AppDatabase mDB, String uid) {
            List<DBCervicalSpineAction> listD = nk8.d(data, DBCervicalSpineAction.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(listD.get(0).getSsoid(), uid)) {
                    for (DBCervicalSpineAction dBCervicalSpineAction : listD) {
                        dBCervicalSpineAction.setSsoid(uid);
                        dBCervicalSpineAction.setSyncStatus(0);
                    }
                }
                mDB.y().a(listD);
                wm4.c("MovingCSUtil", "saveCSAction size: " + listD.size());
                listD.clear();
            }
        }

        public Companion() {
        }
    }
}
