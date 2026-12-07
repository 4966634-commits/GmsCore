package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpine;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/k33;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpine;", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpine;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "startTime", "endTime", "sortOrderType", "groupBy", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/oplus/aiunit/vision/o23;", "d", "Lcom/oplus/aiunit/vision/o23;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalSpineStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineStore.kt\ncom/heytap/databaseengineservice/store/business/cervicalspine/CervicalSpineStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1869#2,2:220\n1869#2,2:222\n*S KotlinDebug\n*F\n+ 1 CervicalSpineStore.kt\ncom/heytap/databaseengineservice/store/business/cervicalspine/CervicalSpineStore\n*L\n119#1:220,2\n156#1:222,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k33 extends e8k<DBCervicalSpine, CervicalSpine> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final o23 dao;

    public k33() {
        o23 o23VarZ = this.c.z();
        Intrinsics.checkNotNullExpressionValue(o23VarZ, "cervicalSpineDao(...)");
        this.dao = o23VarZ;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<CervicalSpine> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("CervicalSpineStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("CervicalSpineStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        o23 o23Var = this.dao;
        String ssoid = list.get(0).getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        long jC = o23Var.c(ssoid);
        for (CervicalSpine cervicalSpine : list) {
            String ssoid2 = cervicalSpine.getSsoid();
            String str = ssoid2 == null ? "" : ssoid2;
            long startTimestamp = cervicalSpine.getStartTimestamp();
            long endTimestamp = cervicalSpine.getEndTimestamp();
            String dataClient = cervicalSpine.getDataClient();
            if (dataClient == null) {
                dataClient = "unknown";
            }
            arrayList.add(new DBCervicalSpine(str, startTimestamp, endTimestamp, dataClient, cervicalSpine.getClientModel(), cervicalSpine.getLowHeadSeconds(), cervicalSpine.getWearSeconds(), cervicalSpine.getGoodSeconds(), cervicalSpine.getMildSeconds(), cervicalSpine.getHeavySeconds(), cervicalSpine.getLowHeadPercent(), 0, jC));
        }
        List<Long> listA = this.dao.a(arrayList);
        Intrinsics.checkNotNull(listA);
        if (listA.isEmpty()) {
            return 101001;
        }
        z12.e(this.a, 17);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<CervicalSpine> g(@NotNull List<DBCervicalSpine> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("CervicalSpineStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBCervicalSpine dBCervicalSpine : dbList) {
            if (dBCervicalSpine != null) {
                arrayList.add(new CervicalSpine(dBCervicalSpine.getSsoid(), dBCervicalSpine.getStartTimestamp(), dBCervicalSpine.getEndTimestamp(), dBCervicalSpine.getDataClient(), dBCervicalSpine.getClientModel(), dBCervicalSpine.getLowHeadSeconds(), dBCervicalSpine.getWearSeconds(), dBCervicalSpine.getGoodSeconds(), dBCervicalSpine.getMildSeconds(), dBCervicalSpine.getHeavySeconds(), dBCervicalSpine.getLowHeadPercent()));
            }
        }
        wm4.c("CervicalSpineStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBCervicalSpine> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int groupUnitType = option.getGroupUnitType();
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("CervicalSpineStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("CervicalSpineStore", sb.toString());
        if (groupUnitType < 1) {
            return count > 0 ? this.dao.i(ssoid, startTime, endTime, sortOrder, count) : this.dao.f(ssoid, startTime, endTime, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        String strB = e4l.b(groupUnitType, 0, DBCervicalSpine.TABLE_NAME);
        Intrinsics.checkNotNull(strB);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, startTime, endTime, str, strB);
        wm4.a("CervicalSpineStore", "readCervicalSpineData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        HashMap map = new HashMap();
        if (groupUnitType == 6) {
            List<Long> listP = this.dao.p(ssoid, startTime, endTime);
            wm4.c("CervicalSpineStore", "validDays:" + listP);
            Iterator<Long> it = listP.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                Collection collection = (Collection) map.get(Integer.valueOf(h55.i(jLongValue) / 100));
                if (collection == null || collection.isEmpty()) {
                    map.put(Integer.valueOf(h55.i(jLongValue) / 100), new ArrayList(CollectionsKt.listOf(Long.valueOf(jLongValue))));
                } else {
                    List list = (List) map.get(Integer.valueOf(h55.i(jLongValue) / 100));
                    if (list != null) {
                        list.add(Long.valueOf(jLongValue));
                    }
                }
            }
        }
        List<DBCervicalSpine> listO = this.dao.o(supportSQLiteQueryN);
        if (listO != null) {
            for (DBCervicalSpine dBCervicalSpine : listO) {
                if (dBCervicalSpine != null) {
                    if (groupUnitType == 6) {
                        dBCervicalSpine.setEndTimestamp(((List) map.get(Integer.valueOf(h55.i(dBCervicalSpine.getStartTimestamp()) / 100))) != null ? r2.size() : dBCervicalSpine.getEndTimestamp());
                    }
                    dBCervicalSpine.setLowHeadSeconds(dBCervicalSpine.getMildSeconds() + dBCervicalSpine.getHeavySeconds());
                    dBCervicalSpine.setWearSeconds(dBCervicalSpine.getGoodSeconds() + dBCervicalSpine.getMildSeconds() + dBCervicalSpine.getHeavySeconds());
                    dBCervicalSpine.setLowHeadPercent((dBCervicalSpine.getLowHeadSeconds() * 100) / (dBCervicalSpine.getWearSeconds() == 0 ? 1 : dBCervicalSpine.getWearSeconds()));
                }
            }
        }
        wm4.a("CervicalSpineStore", "result:" + listO);
        return listO;
    }

    public final SupportSQLiteQuery n(String ssoid, long startTime, long endTime, String sortOrderType, String groupBy) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBCervicalSpine.TABLE_NAME).columns(new String[]{"ssoid", "start_timestamp", "end_timestamp", "data_client", "client_model", "sum(good_seconds) as good_seconds", "sum(mild_seconds) as mild_seconds", "sum(heavy_seconds) as heavy_seconds", "sync_status", "0 as modified_timestamp"}).groupBy(groupBy).orderBy("start_timestamp" + sortOrderType).selection("ssoid = ? and start_timestamp between ? and ? ", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime)}).create();
    }
}
