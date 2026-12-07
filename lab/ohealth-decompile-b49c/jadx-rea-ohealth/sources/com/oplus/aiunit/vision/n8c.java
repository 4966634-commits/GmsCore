package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.heytap.databaseengine.model.metric.MetricData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/n8c;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/metric/DBMetricData;", "Lcom/heytap/databaseengine/model/metric/MetricData;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "startTime", "endTime", "sortOrder", "anchor", DataCollection.COUNT, "type", TtmlNode.TAG_P, "(Ljava/lang/String;JJIIII)Ljava/util/List;", "", "o", "(Lcom/heytap/databaseengine/option/DataReadOption;)V", "n", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/lang/Integer;", "Lcom/oplus/aiunit/vision/d8c;", "d", "Lcom/oplus/aiunit/vision/d8c;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricDataStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricDataStore.kt\ncom/heytap/databaseengineservice/store/business/metric/MetricDataStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1563#2:182\n1634#2,3:183\n1563#2:186\n1634#2,3:187\n*S KotlinDebug\n*F\n+ 1 MetricDataStore.kt\ncom/heytap/databaseengineservice/store/business/metric/MetricDataStore\n*L\n29#1:182\n29#1:183,3\n170#1:186\n170#1:187,3\n*E\n"})
/* loaded from: classes8.dex */
public final class n8c extends e8k<DBMetricData, MetricData> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final d8c dao;

    public n8c() {
        d8c d8cVarH0 = this.c.h0();
        Intrinsics.checkNotNullExpressionValue(d8cVarH0, "metricDataDao(...)");
        this.dao = d8cVarH0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<MetricData> list) {
        List<MetricData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("MetricDataStore", "save data list is null or empty!");
            return 0;
        }
        List<MetricData> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (MetricData metricData : list3) {
            arrayList.add(new DBMetricData(metricData.getSsoid(), metricData.getDataClient(), metricData.getTimestamp(), metricData.getType(), metricData.getValue(), 0, 0L));
        }
        if (this.dao.a(arrayList).isEmpty()) {
            wm4.b("MetricDataStore", "save insert failed, size=" + list.size());
            return 101001;
        }
        wm4.c("MetricDataStore", "save success, size=" + list.size() + ", type=" + list.get(0).getType());
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<MetricData> g(@Nullable List<DBMetricData> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBMetricData> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("MetricDataStore", "convertList dbList is null or empty!");
            return null;
        }
        List<DBMetricData> list2 = dbList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DBMetricData dBMetricData : list2) {
            arrayList.add(new MetricData(dBMetricData.getSsoid(), dBMetricData.getDataClient(), dBMetricData.getTimestamp(), dBMetricData.getType(), dBMetricData.getValue()));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBMetricData> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        Integer numN = n(option);
        if (numN != null) {
            String ssoid = option.getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            return p(ssoid, option.getStartTime(), option.getEndTime(), option.getSortOrder(), option.getAnchor(), option.getCount(), numN.intValue());
        }
        o(option);
        if (option.getCount() > 0) {
            d8c d8cVar = this.dao;
            String ssoid2 = option.getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
            return d8cVar.i(ssoid2, option.getStartTime(), option.getEndTime(), option.getSortOrder(), option.getCount());
        }
        d8c d8cVar2 = this.dao;
        String ssoid3 = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid3, "getSsoid(...)");
        return d8cVar2.f(ssoid3, option.getStartTime(), option.getEndTime(), option.getSortOrder());
    }

    public final Integer n(DataReadOption option) {
        Map<Integer, Integer> readConfig;
        Integer numValueOf = null;
        DataReadOptionV2 dataReadOptionV2 = option instanceof DataReadOptionV2 ? (DataReadOptionV2) option : null;
        if (dataReadOptionV2 != null && (readConfig = dataReadOptionV2.getReadConfig()) != null) {
            if (readConfig.isEmpty()) {
                return null;
            }
            for (Map.Entry<Integer, Integer> entry : readConfig.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                if (entry.getValue().intValue() == 117) {
                    if (numValueOf != null) {
                        wm4.d("MetricDataStore", "METRIC_DAILY_LATEST only supports one type, ignore type:" + iIntValue);
                    } else {
                        numValueOf = Integer.valueOf(iIntValue);
                    }
                }
            }
        }
        return numValueOf;
    }

    public final void o(DataReadOption option) {
        Map<Integer, Integer> readConfig;
        DataReadOptionV2 dataReadOptionV2 = option instanceof DataReadOptionV2 ? (DataReadOptionV2) option : null;
        if (dataReadOptionV2 == null || (readConfig = dataReadOptionV2.getReadConfig()) == null || readConfig.isEmpty()) {
            return;
        }
        wm4.d("MetricDataStore", "ignore unsupported readConfig=" + readConfig + ", keep full-range query");
    }

    public final List<DBMetricData> p(String ssoid, long startTime, long endTime, int sortOrder, int anchor, int count, int type) {
        String str = sortOrder == 1 ? DBHealthReviewPlan.DESC : "asc";
        StringBuilder sb = new StringBuilder();
        sb.append("select t.ssoid, t.data_client, t.timestamp, t.type, t.value,");
        sb.append(" t.sync_status, t.modified_timestamp");
        sb.append(" from DBMetricData t ");
        sb.append("inner join (");
        sb.append("select strftime('%Y%m%d', datetime(m.timestamp/1000, 'unixepoch', 'localtime')) as day_key, m.timestamp as max_ts, max(m.data_client) as max_client ");
        sb.append("from DBMetricData m ");
        sb.append("inner join (");
        sb.append("select strftime('%Y%m%d', datetime(m2.timestamp/1000, 'unixepoch', 'localtime')) as day_key, max(m2.timestamp) as max_ts ");
        sb.append("from DBMetricData m2 ");
        sb.append("where m2.ssoid = ? and m2.timestamp between ? and ? and m2.type = ? ");
        sb.append("group by day_key order by max_ts ");
        sb.append(str);
        if (count > 0) {
            sb.append(" limit ");
            sb.append(anchor);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(count);
        }
        sb.append(") d0 on strftime('%Y%m%d', datetime(m.timestamp/1000, 'unixepoch', 'localtime')) = d0.day_key and m.timestamp = d0.max_ts ");
        sb.append("where m.ssoid = ? and m.timestamp between ? and ? and m.type = ? ");
        sb.append("group by day_key, m.timestamp");
        sb.append(") d on strftime('%Y%m%d', datetime(t.timestamp/1000, 'unixepoch', 'localtime')) = d.day_key and t.timestamp = d.max_ts ");
        sb.append("and t.data_client = d.max_client ");
        sb.append("where t.ssoid = ? and t.type = ? ");
        sb.append("order by t.timestamp ");
        sb.append(str);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery(string, new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(type), ssoid, Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(type), ssoid, Integer.valueOf(type)});
        wm4.a("MetricDataStore", "readDailyLatest sql:" + simpleSQLiteQuery.getQuery() + ", type:" + type + ", who:" + ssoid);
        try {
            List<DBMetricData> listE = this.dao.e(simpleSQLiteQuery);
            wm4.a("MetricDataStore", "readDailyLatest size=" + listE.size());
            return listE;
        } catch (Exception e) {
            wm4.b("MetricDataStore", "readDailyLatest e:" + e.getMessage());
            return CollectionsKt.emptyList();
        }
    }
}
