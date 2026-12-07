package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/w4l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbDataList", "", "needUpdate", "", "d", "(Ljava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;", "dbBloodSugar", "b", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;Z)V", "", "ssoid", "", "startTime", "endTime", "", "date", "timezone", "lowThreshold", "highThreshold", "groupBy", "Landroidx/sqlite/db/SupportSQLiteQuery;", "c", "(Ljava/lang/String;JJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/oplus/aiunit/vision/pv1;", "Lcom/oplus/aiunit/vision/pv1;", "dao", "Z", "sendBroadcast", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatBloodSugar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatBloodSugar.kt\ncom/heytap/databaseengineservice/store/stat/StatBloodSugar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1869#2,2:182\n*S KotlinDebug\n*F\n+ 1 StatBloodSugar.kt\ncom/heytap/databaseengineservice/store/stat/StatBloodSugar\n*L\n108#1:182,2\n*E\n"})
/* loaded from: classes8.dex */
public final class w4l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public pv1 dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public w4l() {
        pv1 pv1VarS = this.b.s();
        Intrinsics.checkNotNullExpressionValue(pv1VarS, "bloodSugarStatDao(...)");
        this.dao = pv1VarS;
    }

    private final synchronized void d(List<? extends SportHealthData> dbDataList, boolean needUpdate) {
        try {
            wm4.c("StatBloodSugar", "stat start size:" + dbDataList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            for (SportHealthData sportHealthData : dbDataList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar");
                DBBloodSugar dBBloodSugar = (DBBloodSugar) sportHealthData;
                map.put(Integer.valueOf(h55.i(dBBloodSugar.getDataCreatedTimestamp())), dBBloodSugar);
            }
            this.sendBroadcast = false;
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                b((DBBloodSugar) it.next(), needUpdate);
            }
            if (this.sendBroadcast) {
                wm4.c("StatBloodSugar", "statDay today data stat changed!");
                z12.e(this.a, 18);
            }
            wm4.c("StatBloodSugar", "Stat saveStat size:" + dbDataList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbDataList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbDataList, "dbDataList");
        d(dbDataList, needUpdate);
    }

    public final void b(DBBloodSugar dbBloodSugar, boolean needUpdate) {
        String strValueOf;
        String ssoid = dbBloodSugar.getSsoid();
        long jR = h55.r(dbBloodSugar.getDataCreatedTimestamp());
        long jL = h55.l(dbBloodSugar.getDataCreatedTimestamp());
        int i = h55.i(jL);
        String strS = h55.s(null);
        String strB = e4l.b(4, 0, DBBloodSugar.TABLE_NAME);
        DBBloodSugarStat dBBloodSugarStatO = this.dao.o(ssoid, i);
        Double dValueOf = Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
        String strValueOf2 = "7.8";
        strValueOf = "3.9";
        if (dBBloodSugarStatO != null) {
            strValueOf = dBBloodSugarStatO.getLowThreshold() > AudioStats.AUDIO_AMPLITUDE_NONE ? String.valueOf(dBBloodSugarStatO.getLowThreshold()) : "3.9";
            if (dBBloodSugarStatO.getHighThreshold() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                strValueOf2 = String.valueOf(dBBloodSugarStatO.getHighThreshold());
            }
        }
        Intrinsics.checkNotNull(strS);
        Intrinsics.checkNotNull(strB);
        List<DBBloodSugarStat> listJ = this.dao.j(c(ssoid, jR, jL, i, strS, strValueOf, strValueOf2, strB));
        for (DBBloodSugarStat dBBloodSugarStat : listJ) {
            if (dBBloodSugarStat.getAverage() != null) {
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                decimalFormat.setRoundingMode(RoundingMode.DOWN);
                String str = decimalFormat.format(dBBloodSugarStat.getAverage());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dBBloodSugarStat.setAverage(Double.valueOf(Double.parseDouble(str)));
            }
            if (dBBloodSugarStat.getNormalCounts() > 0) {
                dBBloodSugarStat.setNormalPercent((dBBloodSugarStat.getNormalCounts() * 100) / RangesKt.coerceAtLeast((dBBloodSugarStat.getNormalCounts() + dBBloodSugarStat.getHighCounts()) + dBBloodSugarStat.getLowCounts(), 1));
                if (dBBloodSugarStat.getNormalPercent() > 70) {
                    dBBloodSugarStat.setGoalAchieved(1);
                }
            }
            dBBloodSugarStat.setSyncStatus(dbBloodSugar.getSyncStatus());
        }
        if (listJ.isEmpty()) {
            DBBloodSugarStat dBBloodSugarStat2 = new DBBloodSugarStat(null, null, null, 0, null, null, null, null, 0, 0, 0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0L, 0, 0L, 524287, null);
            dBBloodSugarStat2.setSsoid(ssoid);
            dBBloodSugarStat2.setDate(i);
            dBBloodSugarStat2.setAverage(dValueOf);
            dBBloodSugarStat2.setMin(dValueOf);
            dBBloodSugarStat2.setMax(dValueOf);
            dBBloodSugarStat2.setSyncStatus(dbBloodSugar.getSyncStatus());
            listJ.add(dBBloodSugarStat2);
        }
        uck.b(1059).a(new ArrayList(listJ), needUpdate);
        if (i == h55.i(System.currentTimeMillis())) {
            this.sendBroadcast = true;
        }
    }

    public final SupportSQLiteQuery c(String ssoid, long startTime, long endTime, int date, String timezone, String lowThreshold, String highThreshold, String groupBy) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBBloodSugar.TABLE_NAME).columns(new String[]{"ssoid", "data_client", "client_model", date + " as date", timezone + " as timezone", "0 as normal_percent", "avg(value) as avg_value", "min(value) as min_value", "max(value) as max_value", "sum(case when value >= " + highThreshold + " then 1 else 0 end) as high_counts", "sum(case when value > " + lowThreshold + " and value < " + highThreshold + " then 1 else 0 end) as normal_counts", "sum(case when value <= " + lowThreshold + " then 1 else 0 end) as low_counts", lowThreshold + " as low_threshold", highThreshold + " as high_threshold", "sync_status", "0 as modified_timestamp"}).distinct().groupBy(groupBy).orderBy("data_created_timestamp asc ").selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime)}).create();
    }
}
