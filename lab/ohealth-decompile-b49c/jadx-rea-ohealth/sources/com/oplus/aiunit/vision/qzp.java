package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/qzp;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "", "list", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wyp;", "d", "Lcom/oplus/aiunit/vision/wyp;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWristTemperatureStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WristTemperatureStatStore.kt\ncom/heytap/databaseengineservice/store/business/wristtemperature/WristTemperatureStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1869#2,2:179\n*S KotlinDebug\n*F\n+ 1 WristTemperatureStatStore.kt\ncom/heytap/databaseengineservice/store/business/wristtemperature/WristTemperatureStatStore\n*L\n153#1:179,2\n*E\n"})
/* loaded from: classes8.dex */
public final class qzp extends e8k<DBWristTemperatureStat, WristTemperatureStat> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final wyp dao;

    public qzp() {
        wyp wypVarN1 = this.c.n1();
        Intrinsics.checkNotNullExpressionValue(wypVarN1, "wristTemperatureStatDao(...)");
        this.dao = wypVarN1;
    }

    private final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBWristTemperatureStat.TABLE_NAME).columns(new String[]{"ssoid", "data_client", "client_model", "date", "timezone", "max(max_value) as max_value", "min(min_value) as min_value", "avg(value) as value", "confidence", "avg(day_baseline_value) as day_baseline_value", "symptoms", DBWristTemperatureStat.ACTIONS, "sync_status"}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and date between ? and ? and day_baseline_value > 0 and confidence > 0", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<WristTemperatureStat> list) {
        List<WristTemperatureStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("WristTemperatureStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("WristTemperatureStatStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        for (WristTemperatureStat wristTemperatureStat : list) {
            if (cgl.P(Integer.valueOf(wristTemperatureStat.getWristTemperature()))) {
                wm4.c("WristTemperatureStatStore", "saveSportHealthData value is invalid!");
            } else {
                arrayList.add(new DBWristTemperatureStat(wristTemperatureStat.getSsoid(), wristTemperatureStat.getDataClient(), wristTemperatureStat.getClientModel(), wristTemperatureStat.getDate(), wristTemperatureStat.getTimezone(), wristTemperatureStat.getDayBaseLineWristTemperature(), wristTemperatureStat.getConfidence(), wristTemperatureStat.getWristTemperature(), wristTemperatureStat.getMin(), wristTemperatureStat.getMax(), wristTemperatureStat.getSymptoms(), wristTemperatureStat.getActions(), wristTemperatureStat.getUpdateTimestamp(), wristTemperatureStat.getSyncStatus(), 0L));
            }
        }
        uck.b(1064).a(arrayList, false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<WristTemperatureStat> g(@Nullable List<DBWristTemperatureStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBWristTemperatureStat> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("WristTemperatureStatStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBWristTemperatureStat dBWristTemperatureStat : dbList) {
            arrayList.add(new WristTemperatureStat(dBWristTemperatureStat.getSsoid(), dBWristTemperatureStat.getDataClient(), dBWristTemperatureStat.getClientModel(), dBWristTemperatureStat.getDate(), dBWristTemperatureStat.getTimezone(), dBWristTemperatureStat.getDayBaseLineWristTemperature(), dBWristTemperatureStat.getConfidence(), dBWristTemperatureStat.getWristTemperature(), dBWristTemperatureStat.getMin(), dBWristTemperatureStat.getMax(), dBWristTemperatureStat.getSymptoms(), dBWristTemperatureStat.getActions(), dBWristTemperatureStat.getUpdateTimestamp(), dBWristTemperatureStat.getSyncStatus()));
        }
        wm4.c("WristTemperatureStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBWristTemperatureStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int groupUnitType = option.getGroupUnitType();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        String deviceUniqueId = option.getDeviceUniqueId();
        wm4.c("WristTemperatureStatStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("WristTemperatureStatStore", sb.toString());
        if (groupUnitType < 1) {
            return (deviceUniqueId == null || deviceUniqueId.length() == 0) ? option.getCount() <= 0 ? this.dao.n(ssoid, i, i2, option.getSortOrder()) : this.dao.p(ssoid, i, i2, option.getSortOrder(), option.getCount()) : this.dao.l(ssoid, i, i2, option.getSortOrder(), deviceUniqueId);
        }
        int anchor = option.getAnchor();
        int count = option.getCount();
        String strA = e4l.a(groupUnitType);
        String str = " date " + (option.getSortOrder() == 0 ? " asc" : " desc");
        if (count > anchor) {
            str = str + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str);
        wm4.a("WristTemperatureStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.dao.o(supportSQLiteQueryN);
    }
}
