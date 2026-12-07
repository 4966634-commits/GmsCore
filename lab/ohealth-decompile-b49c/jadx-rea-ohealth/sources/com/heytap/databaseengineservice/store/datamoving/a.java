package com.heytap.databaseengineservice.store.datamoving;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.a;
import com.oplus.aiunit.vision.lo0;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/a$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", "c", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "Ljava/io/File;", "file", "uid", "e", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Ljava/lang/String;)V", "data", "f", "(Ljava/lang/String;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMovingAssessmentRecordUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovingAssessmentRecordUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingAssessmentRecordUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1869#2,2:75\n*S KotlinDebug\n*F\n+ 1 MovingAssessmentRecordUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/MovingAssessmentRecordUtil$Companion\n*L\n63#1:75,2\n*E\n"})
    /* renamed from: com.heytap.databaseengineservice.store.datamoving.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final List d(AppDatabase appDatabase, String str, long j) {
            return appDatabase.k().h(str, 0L, j, 1, 200);
        }

        public static final Unit g(String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            a.INSTANCE.f(it, str);
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void c(@NotNull final AppDatabase mDB, @NotNull final String ssoid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            DataMovingUtil.Companion companion = DataMovingUtil.INSTANCE;
            companion.l(mDB, 200, companion.g() + File.separator + "assessmentrecord.txt", new Function1() { // from class: com.oplus.aiunit.vision.jfc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return a.Companion.d(mDB, ssoid, ((Long) obj).longValue());
                }
            });
        }

        @JvmStatic
        public final void e(@NotNull AppDatabase mDB, @NotNull File file, @NotNull final String uid) throws IOException {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(uid, "uid");
            DataMovingUtil.INSTANCE.r(mDB, file, new Function1() { // from class: com.oplus.aiunit.vision.kfc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return a.Companion.g(uid, (String) obj);
                }
            });
        }

        public final void f(String data, String uid) {
            List<DBAssessmentRecord> listD = nk8.d(data, DBAssessmentRecord.class);
            if (listD != null) {
                if (!Intrinsics.areEqual(((DBAssessmentRecord) listD.get(0)).getSsoid(), uid)) {
                    for (DBAssessmentRecord dBAssessmentRecord : listD) {
                        dBAssessmentRecord.setSsoid(uid);
                        dBAssessmentRecord.setSyncStatus(0);
                    }
                }
                new lo0().d(listD);
                wm4.c("MovingAssessmentRecordUtil", "saveDetail size: " + listD.size());
                listD.clear();
            }
        }

        public Companion() {
        }
    }
}
