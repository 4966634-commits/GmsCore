package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import java.time.Instant;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/s5l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", "e", "(Ljava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineDetail;", "dbData", "c", "(Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineDetail;Z)V", "", "favoriteTime", "b", "(I)I", "", "ssoid", "", "startTime", "endTime", "dataClient", "Landroidx/sqlite/db/SupportSQLiteQuery;", "d", "(Ljava/lang/String;JJLjava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/oplus/aiunit/vision/uvl;", "Lcom/oplus/aiunit/vision/uvl;", "dao", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatSunshine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatSunshine.kt\ncom/heytap/databaseengineservice/store/stat/StatSunshine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1869#2,2:141\n*S KotlinDebug\n*F\n+ 1 StatSunshine.kt\ncom/heytap/databaseengineservice/store/stat/StatSunshine\n*L\n73#1:141,2\n*E\n"})
/* loaded from: classes8.dex */
public final class s5l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public uvl dao;

    public s5l() {
        uvl uvlVarX0 = this.b.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.dao = uvlVarX0;
    }

    private final synchronized void e(List<? extends SportHealthData> dbList, boolean needUpdate) {
        try {
            wm4.c("StatSunshine", "stat start size:" + dbList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            for (SportHealthData sportHealthData : dbList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail");
                DBSunshineDetail dBSunshineDetail = (DBSunshineDetail) sportHealthData;
                map.put(Integer.valueOf(h55.i(dBSunshineDetail.getDataCreatedTimestamp())), dBSunshineDetail);
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                c((DBSunshineDetail) it.next(), needUpdate);
            }
            wm4.c("StatSunshine", "saveStat size:" + dbList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        e(dbList, needUpdate);
    }

    public final int b(int favoriteTime) {
        if (favoriteTime >= 0 && favoriteTime < 11) {
            return 1;
        }
        if (11 <= favoriteTime && favoriteTime < 14) {
            return 2;
        }
        if (14 > favoriteTime || favoriteTime >= 16) {
            return (16 > favoriteTime || favoriteTime >= 24) ? 0 : 4;
        }
        return 3;
    }

    public final void c(DBSunshineDetail dbData, boolean needUpdate) {
        String ssoid = dbData.getSsoid();
        long jR = h55.r(dbData.getStartTimestamp());
        long jL = h55.l(dbData.getEndTimestamp());
        int i = h55.i(jL);
        String dataClient = dbData.getDataClient();
        int totalDuration = 0;
        int vitaminD = 0;
        int avgVD = 0;
        int hour = 0;
        int totalDuration2 = 0;
        for (DBSunshineStat dBSunshineStat : this.dao.j(d(ssoid, jR, jL, dataClient))) {
            totalDuration += dBSunshineStat.getTotalDuration();
            vitaminD += dBSunshineStat.getVitaminD();
            avgVD += dBSunshineStat.getAvgVD();
            if (totalDuration2 < dBSunshineStat.getTotalDuration()) {
                totalDuration2 = dBSunshineStat.getTotalDuration();
                hour = Instant.ofEpochMilli(dBSunshineStat.getDate() * 1000).atZone(ZoneId.systemDefault()).getHour();
            }
        }
        DBSunshineStat dBSunshineStat2 = new DBSunshineStat();
        dBSunshineStat2.setSsoid(ssoid);
        dBSunshineStat2.setDataClient(dataClient);
        dBSunshineStat2.setClientModel(dbData.getClientModel());
        dBSunshineStat2.setDate(i);
        dBSunshineStat2.setTotalDuration(totalDuration);
        dBSunshineStat2.setVitaminD(vitaminD);
        dBSunshineStat2.setAvgVD(avgVD);
        dBSunshineStat2.setFavoriteTime(hour + 1);
        dBSunshineStat2.setSunshineType(b(hour));
        dBSunshineStat2.setSyncStatus(dbData.getSyncStatus());
        wm4.c("StatSunshine", "saveOneStat() stat data: " + dBSunshineStat2);
        uck.b(1081).a(CollectionsKt.listOf(dBSunshineStat2), needUpdate);
    }

    public final SupportSQLiteQuery d(String ssoid, long startTime, long endTime, String dataClient) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBSunshineDetail.TABLE_NAME).columns(new String[]{"ssoid", "data_client", "client_model", "data_created_timestamp/1000 as date", "sum(sun_bathing) as total_duration", "sum(sun_bathing * 5) as vitamin_d", "sum(sun_bathing * 5) as avg_v_d"}).groupBy(e4l.b(3, 30, DBSunshineDetail.TABLE_NAME)).orderBy("data_created_timestamp asc").selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and data_client = ?", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime), dataClient}).create();
    }
}
