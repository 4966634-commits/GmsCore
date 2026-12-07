package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/i9c;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "", "ssoid", "", "currentVersion", "newVersion", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;II)V", "Lcom/heytap/databaseengineservice/db/table/sportrecord/DBSportMetadata;", "meta", "Lcom/heytap/databaseengineservice/db/table/metric/DBMetricData;", "b", "(Lcom/heytap/databaseengineservice/db/table/sportrecord/DBSportMetadata;)Lcom/heytap/databaseengineservice/db/table/metric/DBMetricData;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMigrateFatMaxMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateFatMaxMetric.kt\ncom/heytap/databaseengineservice/store/business/restatuserolddata/MigrateFatMaxMetric\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
/* loaded from: classes8.dex */
public final class i9c {

    @NotNull
    public static final i9c a = new i9c();

    @JvmStatic
    public static final void a(@NotNull Context mContext, @NotNull String ssoid, int currentVersion, int newVersion) {
        int size;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        wm4.c("MigrateFatMaxMetric", "migrate FatMax metadata upgrade " + currentVersion + " start...");
        AppDatabase appDatabaseM = AppDatabase.M(mContext.getApplicationContext());
        pek pekVarR0 = appDatabaseM.R0();
        d8c d8cVarH0 = appDatabaseM.h0();
        String str = "";
        long j = 0;
        int size2 = 0;
        while (true) {
            String str2 = ssoid;
            List<DBSportMetadata> listE = pekVarR0.e(str2, 600054, j, str, 5000);
            List<DBSportMetadata> list = listE;
            if (list == null || list.isEmpty()) {
                size = 0;
            } else {
                size = listE.size();
                ArrayList arrayList = new ArrayList(size);
                for (DBSportMetadata dBSportMetadata : listE) {
                    i9c i9cVar = a;
                    Intrinsics.checkNotNull(dBSportMetadata);
                    DBMetricData dBMetricDataB = i9cVar.b(dBSportMetadata);
                    if (dBMetricDataB != null) {
                        arrayList.add(dBMetricDataB);
                    }
                }
                if (!arrayList.isEmpty()) {
                    d8cVarH0.a(arrayList);
                    size2 += arrayList.size();
                }
                DBSportMetadata dBSportMetadata2 = listE.get(size - 1);
                long startTimestamp = dBSportMetadata2.getStartTimestamp();
                String dataClient = dBSportMetadata2.getDataClient();
                wm4.c("MigrateFatMaxMetric", "migrate batch size=" + size + ", written=" + arrayList.size() + ", cursor=(" + startTimestamp + Consistents.CONTACT_DOS + dataClient + ")");
                j = startTimestamp;
                str = dataClient;
            }
            if (size < 5000) {
                oei.b(str2, newVersion);
                wm4.c("MigrateFatMaxMetric", "migrate FatMax metadata upgrade " + currentVersion + " end, total=" + size2);
                return;
            }
            ssoid = str2;
        }
    }

    public final DBMetricData b(DBSportMetadata meta) {
        int value;
        long startTimestamp = meta.getStartTimestamp();
        if (startTimestamp > 0 && 40 <= (value = (int) meta.getValue()) && value < 221) {
            return new DBMetricData(meta.getSsoid(), meta.getDataClient(), startTimestamp, 1, value, 0, 0L);
        }
        return null;
    }
}
