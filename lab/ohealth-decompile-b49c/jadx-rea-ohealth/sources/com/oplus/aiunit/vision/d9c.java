package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/d9c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class d9c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/d9c$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "noAccountSsoid", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMigrateAssessmentRecordUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateAssessmentRecordUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateAssessmentRecordUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1869#2,2:60\n*S KotlinDebug\n*F\n+ 1 MigrateAssessmentRecordUtil.kt\ncom/heytap/databaseengineservice/store/migration/MigrateAssessmentRecordUtil$Companion\n*L\n41#1:60,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.d9c$a, reason: from kotlin metadata */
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
                List<DBAssessmentRecord> listH = mDB.k().h(str, 0L, jCurrentTimeMillis, 1, 200);
                Intrinsics.checkNotNull(listH);
                if (listH.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = listH.iterator();
                    while (it.hasNext()) {
                        ((DBAssessmentRecord) it.next()).setSsoid(ssoid);
                    }
                    wm4.c("MigrateAssessmentRecordUtil", "save pm data detail:" + new lo0().d(listH));
                    size = listH.size();
                    jCurrentTimeMillis = listH.get(size + (-1)).getStartTimestamp();
                }
                if (size < 200) {
                    mDB.k().d(str);
                    return;
                }
                noAccountSsoid = str;
            }
        }

        public Companion() {
        }
    }
}
