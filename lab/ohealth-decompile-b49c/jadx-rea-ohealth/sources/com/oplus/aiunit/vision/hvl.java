package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.sunshine.SunshineDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0017\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/hvl;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineDetail;", "Lcom/heytap/databaseengine/model/sunshine/SunshineDetail;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "startTime", "endTime", "groupUnitType", "sortOrder", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;JJILjava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wul;", "d", "Lcom/oplus/aiunit/vision/wul;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineDetailStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineDetailStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/SunshineDetailStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1869#2,2:157\n*S KotlinDebug\n*F\n+ 1 SunshineDetailStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/SunshineDetailStore\n*L\n137#1:157,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hvl extends e8k<DBSunshineDetail, SunshineDetail> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final wul dao;

    public hvl() {
        wul wulVarW0 = this.c.W0();
        Intrinsics.checkNotNullExpressionValue(wulVarW0, "sunshineDetailDao(...)");
        this.dao = wulVarW0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SunshineDetail> list) {
        List<SunshineDetail> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SunshineDetailStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SunshineDetailStore", "saveSunshineDetailData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (SunshineDetail sunshineDetail : list) {
            arrayList.add(new DBSunshineDetail(sunshineDetail.getSsoid(), sunshineDetail.getDataCreatedTimestamp(), sunshineDetail.getDataClient(), sunshineDetail.getClientModel(), sunshineDetail.getSunBathing(), sunshineDetail.getLightIntensity(), sunshineDetail.getVitaminDIngestion(), sunshineDetail.getDisplay(), 0, jC));
        }
        if (this.dao.a(arrayList).isEmpty()) {
            return 101001;
        }
        uck.b(zzfjm.zzF).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SunshineDetail> g(@Nullable List<DBSunshineDetail> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBSunshineDetail> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("SunshineDetailStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSunshineDetail dBSunshineDetail : dbList) {
            arrayList.add(new SunshineDetail(dBSunshineDetail.getSsoid(), dBSunshineDetail.getDataCreatedTimestamp(), dBSunshineDetail.getDataClient(), dBSunshineDetail.getClientModel(), dBSunshineDetail.getSunBathing(), dBSunshineDetail.getLightIntensity(), dBSunshineDetail.getVitaminDIngestion(), dBSunshineDetail.getDisplay()));
        }
        wm4.c("SunshineDetailStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSunshineDetail> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int groupUnitType = option.getGroupUnitType();
        int sortOrder2 = option.getSortOrder();
        wm4.c("SunshineDetailStore", "readSunshineDetailData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", groupUnitType: " + groupUnitType);
        StringBuilder sb = new StringBuilder();
        sb.append("readSunshineDetailData: who is ");
        sb.append(ssoid);
        wm4.a("SunshineDetailStore", sb.toString());
        if (groupUnitType >= 1) {
            return this.dao.e(n(ssoid, startTime, endTime, groupUnitType, sortOrder2 == 0 ? " asc" : " desc"));
        }
        if (count > 0) {
            wul wulVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return wulVar.i(ssoid, startTime, endTime, sortOrder, count);
        }
        wul wulVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return wulVar2.f(ssoid, startTime, endTime, sortOrder);
    }

    @NotNull
    public final SupportSQLiteQuery n(@Nullable String ssoid, long startTime, long endTime, int groupUnitType, @Nullable String sortOrder) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBSunshineDetail.TABLE_NAME).columns(new String[]{"ssoid", "data_client", "client_model", "data_created_timestamp", "sum(sun_bathing) as sun_bathing"}).groupBy(e4l.b(groupUnitType, 60, DBSunshineDetail.TABLE_NAME)).orderBy("data_created_timestamp" + sortOrder).selection("ssoid = ? and data_created_timestamp between ? and ? ", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime)}).create();
    }
}
