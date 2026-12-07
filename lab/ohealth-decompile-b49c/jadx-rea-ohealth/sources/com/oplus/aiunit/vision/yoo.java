package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sunshine.Vitamin;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/yoo;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBVitamin;", "Lcom/heytap/databaseengine/model/sunshine/Vitamin;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/cno;", "d", "Lcom/oplus/aiunit/vision/cno;", "dao", "Lcom/oplus/aiunit/vision/uvl;", "e", "Lcom/oplus/aiunit/vision/uvl;", "statDao", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitaminStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitaminStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/VitaminStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1869#2,2:136\n*S KotlinDebug\n*F\n+ 1 VitaminStore.kt\ncom/heytap/databaseengineservice/store/business/sunshine/VitaminStore\n*L\n118#1:136,2\n*E\n"})
/* loaded from: classes8.dex */
public final class yoo extends e8k<DBVitamin, Vitamin> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final cno dao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final uvl statDao;

    public yoo() {
        cno cnoVarJ1 = this.c.j1();
        Intrinsics.checkNotNullExpressionValue(cnoVarJ1, "vitaminDao(...)");
        this.dao = cnoVarJ1;
        uvl uvlVarX0 = this.c.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.statDao = uvlVarX0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<Vitamin> list) {
        List<Vitamin> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("VitaminStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("VitaminStore", "saveVitaminData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String ssoid = list.get(0).getSsoid();
        long jC = this.dao.c(ssoid);
        long jC2 = this.statDao.c(ssoid);
        for (Vitamin vitamin : list) {
            arrayList.add(new DBVitamin(vitamin.getSsoid(), vitamin.getDataClient(), vitamin.getClientModel(), vitamin.getVitaminNameCode(), vitamin.getDosage(), vitamin.getSource(), vitamin.getDataCreatedTimestamp(), vitamin.getDisplay(), 0, jC));
            DBSunshineStat dBSunshineStat = new DBSunshineStat();
            dBSunshineStat.setSsoid(vitamin.getSsoid());
            dBSunshineStat.setDataClient(vitamin.getDataClient());
            dBSunshineStat.setClientModel(vitamin.getClientModel());
            dBSunshineStat.setDate(h55.i(vitamin.getDataCreatedTimestamp()));
            dBSunshineStat.setVitaminDIngestion(vitamin.getDosage());
            dBSunshineStat.setVitaminDIngestionTime(vitamin.getDataCreatedTimestamp());
            dBSunshineStat.setSyncStatus(0);
            dBSunshineStat.setModifiedTimestamp(jC2);
            arrayList2.add(dBSunshineStat);
        }
        if (this.dao.a(arrayList).isEmpty()) {
            return 101001;
        }
        if (!arrayList2.isEmpty()) {
            this.statDao.a(arrayList2).isEmpty();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<Vitamin> g(@Nullable List<DBVitamin> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBVitamin> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("VitaminStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBVitamin dBVitamin : dbList) {
            arrayList.add(new Vitamin(dBVitamin.getSsoid(), dBVitamin.getDataClient(), dBVitamin.getClientModel(), dBVitamin.getVitaminNameCode(), dBVitamin.getDosage(), dBVitamin.getSource(), dBVitamin.getDataCreatedTimestamp(), dBVitamin.getDisplay()));
        }
        wm4.c("VitaminStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBVitamin> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int groupUnitType = option.getGroupUnitType();
        wm4.c("VitaminStore", "readVitaminData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", groupUnitType: " + groupUnitType);
        StringBuilder sb = new StringBuilder();
        sb.append("readVitaminData: who is ");
        sb.append(ssoid);
        wm4.a("VitaminStore", sb.toString());
        if (count > 0) {
            cno cnoVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return cnoVar.i(ssoid, startTime, endTime, sortOrder, count);
        }
        cno cnoVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return cnoVar2.f(ssoid, startTime, endTime, sortOrder);
    }
}
