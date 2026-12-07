package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/kwl;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "readHealthType", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;I)Landroidx/sqlite/db/SupportSQLiteQuery;", "", "list", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "it", "sunshineTarget", "o", "(Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;I)I", "Lcom/oplus/aiunit/vision/uvl;", "d", "Lcom/oplus/aiunit/vision/uvl;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineStatStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/SunshineStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1869#2,2:208\n*S KotlinDebug\n*F\n+ 1 SunshineStatStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/SunshineStatStore\n*L\n175#1:208,2\n*E\n"})
/* loaded from: classes8.dex */
public final class kwl extends e8k<DBSunshineStat, SunshineStat> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final uvl dao;

    public kwl() {
        uvl uvlVarX0 = this.c.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.dao = uvlVarX0;
    }

    private final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit, int readHealthType) {
        int i;
        int i2;
        String string;
        String str = groupBy;
        String str2 = readHealthType == 1 ? "ssoid = ? and (total_duration > 0 or vitamin_d_ingestion <= 0) and date between ? and ?" : "ssoid = ? and (total_duration > 0 or target_duration > 0 or vitamin_d_ingestion > 0) and date between ? and ?";
        if (Intrinsics.areEqual(str, "date")) {
            string = "max(total_duration) as total_duration";
            i = startDay;
            i2 = endDay;
        } else {
            String strReplace$default = StringsKt.replace$default(str, "date", "t.date", false, 4, (Object) null);
            str = groupBy;
            String strReplace$default2 = StringsKt.replace$default(str, "date", "DBSunshineStat.date", false, 4, (Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append("(select avg(daily_max_total_duration) from (select max(t.total_duration) as daily_max_total_duration from DBSunshineStat t where t.ssoid = DBSunshineStat.ssoid and t.total_duration > 0 and t.date between ");
            i = startDay;
            sb.append(i);
            sb.append(" and ");
            i2 = endDay;
            sb.append(i2);
            sb.append(" and ");
            sb.append(strReplace$default);
            sb.append(" = ");
            sb.append(strReplace$default2);
            sb.append(" group by t.date)) as total_duration");
            string = sb.toString();
        }
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBSunshineStat.TABLE_NAME).columns(new String[]{"ssoid", "date", "data_client", "client_model", string, "avg(case when target_duration > 0 then target_duration end) as target_duration", "sum(vitamin_d) as vitamin_d", "sum(vitamin_d_ingestion) as vitamin_d_ingestion", "max(vitamin_d_ingestion_time) as vitamin_d_ingestion_time", "avg(case when avg_v_d > 0 then avg_v_d end) as avg_v_d", "max(goal_complete) as goal_complete", "max(favorite_time) as favorite_time", "max(sunshine_type) as sunshine_type", "sync_status", "modified_timestamp"}).groupBy(str).orderBy(sortOrderAndLimit).selection(str2, new Object[]{ssoid, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SunshineStat> list) {
        List<SunshineStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SunshineStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SunshineStatStore", "saveSunshineStatData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (SunshineStat sunshineStat : list) {
            arrayList.add(new DBSunshineStat(sunshineStat.getSsoid(), sunshineStat.getDataClient(), sunshineStat.getClientModel(), sunshineStat.getDate(), sunshineStat.getTotalDuration(), sunshineStat.getTargetDuration(), sunshineStat.getVitaminD(), sunshineStat.getVitaminDIngestion(), sunshineStat.getVitaminDIngestionTime(), sunshineStat.getAvgVD(), sunshineStat.getGoalComplete(), sunshineStat.getFavoriteTime(), sunshineStat.getSunshineType(), 0, jC));
        }
        uck.b(1081).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<SunshineStat> g(@NotNull List<DBSunshineStat> dbList, @NotNull DataReadOption option) {
        String value;
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.c("SunshineStatStore", "dbList is empty");
            return new ArrayList();
        }
        DBUserPreference dBUserPreferenceF = this.c.i1().f(dbList.get(0).getSsoid(), q42.a.f().b());
        int i = (dBUserPreferenceF == null || (value = dBUserPreferenceF.getValue()) == null) ? 20 : Integer.parseInt(value);
        ArrayList arrayList = new ArrayList();
        for (DBSunshineStat dBSunshineStat : dbList) {
            arrayList.add(new SunshineStat(dBSunshineStat.getSsoid(), dBSunshineStat.getDataClient(), dBSunshineStat.getClientModel(), dBSunshineStat.getDate(), dBSunshineStat.getTotalDuration(), o(dBSunshineStat, i), dBSunshineStat.getVitaminD(), dBSunshineStat.getVitaminDIngestion(), dBSunshineStat.getVitaminDIngestionTime(), dBSunshineStat.getAvgVD(), dBSunshineStat.getGoalComplete(), dBSunshineStat.getFavoriteTime(), dBSunshineStat.getSunshineType()));
        }
        wm4.c("SunshineStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBSunshineStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        int i = h55.i(option.getStartTime());
        int i2 = h55.i(option.getEndTime());
        String ssoid = option.getSsoid();
        int readHealthDataType = option.getReadHealthDataType();
        wm4.c("SunshineStatStore", "readSunshineStatData: type is " + readHealthDataType + ", interval: " + i + Consistents.SPLIT_DOS + i2);
        StringBuilder sb = new StringBuilder();
        sb.append("readSunshineStatData: who is ");
        sb.append(ssoid);
        wm4.a("SunshineStatStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int groupUnitType = option.getGroupUnitType();
        if (groupUnitType < 1) {
            if (count > 0) {
                uvl uvlVar = this.dao;
                Intrinsics.checkNotNull(ssoid);
                return uvlVar.p(ssoid, i, i2, sortOrder, count);
            }
            uvl uvlVar2 = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return uvlVar2.n(ssoid, i, i2, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        int anchor = option.getAnchor();
        String strA = e4l.a(groupUnitType);
        String str2 = "date" + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
        }
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2, readHealthDataType);
        List<DBSunshineStat> listJ = this.dao.j(supportSQLiteQueryN);
        wm4.a("SunshineStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listJ);
        return listJ;
    }

    public final int o(DBSunshineStat it, int sunshineTarget) {
        return (it.getDate() == h55.i(System.currentTimeMillis()) || it.getTargetDuration() == 0) ? sunshineTarget : it.getTargetDuration();
    }
}
