package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.newsleep.BreathRateStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.newsleep.DBBreathRateStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/n12;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBBreathRateStat;", "Lcom/heytap/databaseengine/model/newsleep/BreathRateStat;", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/h12;", "d", "Lcom/oplus/aiunit/vision/h12;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBreathRateStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BreathRateStatStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/BreathRateStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1869#2,2:116\n*S KotlinDebug\n*F\n+ 1 BreathRateStatStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/BreathRateStatStore\n*L\n99#1:116,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n12 extends e8k<DBBreathRateStat, BreathRateStat> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final h12 dao;

    public n12() {
        h12 h12VarV = this.c.v();
        Intrinsics.checkNotNullExpressionValue(h12VarV, "breathRateStatDao(...)");
        this.dao = h12VarV;
    }

    private final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBBreathRateStat.TABLE_NAME).columns(new String[]{"ssoid", "date", "data_client", "min(case when min > 0 then min end) as min", "max(max) as max", "min(case when reasonable_range_low > 0 then reasonable_range_low end) as reasonable_range_low", "max(reasonable_range_high) as reasonable_range_high", "sync_status", "modified_timestamp"}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and max > 0 and date between ? and ?", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<BreathRateStat> g(@NotNull List<DBBreathRateStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBBreathRateStat dBBreathRateStat : dbList) {
            arrayList.add(new BreathRateStat(dBBreathRateStat.getSsoid(), dBBreathRateStat.getDataClient(), dBBreathRateStat.getDate(), dBBreathRateStat.getMin(), dBBreathRateStat.getMax(), dBBreathRateStat.getReasonableRangeLow(), dBBreathRateStat.getReasonableRangeHigh()));
        }
        wm4.c("BreathRateStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBBreathRateStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("BreathRateStatStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BreathRateStatStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        int groupUnitType = option.getGroupUnitType();
        if (groupUnitType < 1) {
            if (count > 0) {
                h12 h12Var = this.dao;
                Intrinsics.checkNotNull(ssoid);
                return h12Var.g(ssoid, i, i2, sortOrder, count);
            }
            h12 h12Var2 = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return h12Var2.e(ssoid, i, i2, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        int anchor = option.getAnchor();
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
        }
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
        List<DBBreathRateStat> listJ = this.dao.j(supportSQLiteQueryN);
        wm4.a("BreathRateStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listJ);
        return listJ;
    }
}
