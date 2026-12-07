package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/nw4;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/datacollection/DBDataCollection;", "Lcom/heytap/databaseengine/model/datacollection/DataCollection;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "startTime", "endTime", DataCollection.FIELD, "Landroidx/sqlite/db/SupportSQLiteQuery;", "o", "(Ljava/lang/String;JJI)Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "Lcom/oplus/aiunit/vision/ew4;", "d", "Lcom/oplus/aiunit/vision/ew4;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataCollectionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataCollectionStore.kt\ncom/heytap/databaseengineservice/store/business/DataCollectionStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1869#2,2:164\n1869#2,2:166\n*S KotlinDebug\n*F\n+ 1 DataCollectionStore.kt\ncom/heytap/databaseengineservice/store/business/DataCollectionStore\n*L\n42#1:164,2\n94#1:166,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nw4 extends e8k<DataCollection, com.heytap.databaseengine.model.datacollection.DataCollection> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ew4 dao;

    public nw4() {
        ew4 ew4VarC = this.c.C();
        Intrinsics.checkNotNullExpressionValue(ew4VarC, "dataCollectionDao(...)");
        this.dao = ew4VarC;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<com.heytap.databaseengine.model.datacollection.DataCollection> list) {
        List<com.heytap.databaseengine.model.datacollection.DataCollection> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("DataCollectionStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("DataCollectionStore", "saveSportHealthData size is: " + list.size() + ", field:" + list.get(0).getField() + ", business:" + list.get(0).getBusiness());
        ArrayList arrayList = new ArrayList();
        for (com.heytap.databaseengine.model.datacollection.DataCollection dataCollection : list) {
            DataCollection dataCollection2 = new DataCollection();
            dataCollection2.setSsoid(dataCollection.getSsoid());
            dataCollection2.setClientId(dataCollection.getClientId());
            dataCollection2.setDate(dataCollection.getDate());
            dataCollection2.setField(dataCollection.getField());
            dataCollection2.setBusiness(dataCollection.getBusiness());
            dataCollection2.setStartTimestamp(dataCollection.getStartTimestamp());
            dataCollection2.setEndTimestamp(dataCollection.getEndTimestamp());
            dataCollection2.setCount(dataCollection.getCount() + this.dao.c(dataCollection.getDate(), dataCollection.getField(), dataCollection.getBusiness(), dataCollection.getSsoid(), dataCollection.getClientId()));
            dataCollection2.setContent(dataCollection.getContent());
            arrayList.add(dataCollection2);
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<com.heytap.databaseengine.model.datacollection.DataCollection> g(@Nullable List<DataCollection> dbList, @Nullable DataReadOption option) {
        List<DataCollection> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("DataCollectionStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DataCollection dataCollection : dbList) {
            com.heytap.databaseengine.model.datacollection.DataCollection dataCollection2 = new com.heytap.databaseengine.model.datacollection.DataCollection();
            dataCollection2.setSsoid(dataCollection.getSsoid());
            dataCollection2.setClientId(dataCollection.getClientId());
            dataCollection2.setDate(dataCollection.getDate());
            dataCollection2.setField(dataCollection.getField());
            dataCollection2.setBusiness(dataCollection.getBusiness());
            dataCollection2.setStartTimestamp(dataCollection.getStartTimestamp());
            dataCollection2.setEndTimestamp(dataCollection.getEndTimestamp());
            dataCollection2.setCount(dataCollection.getCount());
            dataCollection2.setContent(dataCollection.getContent());
            arrayList.add(dataCollection2);
        }
        wm4.c("DataCollectionStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DataCollection> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        int readSportMode = option.getReadSportMode();
        int readHealthDataType = option.getReadHealthDataType();
        wm4.c("DataCollectionStore", "field:" + readSportMode + ", returnType:" + readHealthDataType + ", interval: " + option.getStartTime() + Consistents.SPLIT_DOS + option.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("DataCollectionStore", sb.toString());
        long jR = h55.r(option.getStartTime());
        long jL = h55.l(option.getEndTime());
        if (1 != readHealthDataType) {
            ew4 ew4Var = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return ew4Var.j(n(ssoid, jR, jL, readSportMode));
        }
        ew4 ew4Var2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        List<DataCollection> listJ = ew4Var2.j(o(ssoid, jR, jL, readSportMode));
        if (listJ != null) {
            listJ.get(0).setContent(this.dao.b(jR, jL, readSportMode, ssoid));
        }
        return listJ;
    }

    public final SupportSQLiteQuery n(String ssoid, long startTime, long endTime, int field) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder("(select * from DBDataCollection where ssoid = '" + ssoid + "' and start_timestamp between " + startTime + " and " + endTime + " and field = " + field + " group by end_timestamp order by end_timestamp desc)").columns(new String[]{"ssoid", "client_id", "date", DataCollection.FIELD, DataCollection.BUSINESS, "start_timestamp", "end_timestamp", "sum(count) as count", DataCollection.CONTENT}).orderBy(" end_timestamp desc ").selection("ssoid = ? and start_timestamp between ? and ? and field = ?", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(field)}).create();
    }

    public final SupportSQLiteQuery o(String ssoid, long startTime, long endTime, int field) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder("(select * from DBDataCollection where ssoid = '" + ssoid + "' and start_timestamp between " + startTime + " and " + endTime + " and field = " + field + " group by date order by date desc)").columns(new String[]{"ssoid", "client_id", "date", DataCollection.FIELD, DataCollection.BUSINESS, "start_timestamp", "end_timestamp", "count(date) as count", DataCollection.CONTENT}).orderBy(" end_timestamp desc ").selection("ssoid = ? and start_timestamp between ? and ? and field = ?", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(field)}).create();
    }
}
