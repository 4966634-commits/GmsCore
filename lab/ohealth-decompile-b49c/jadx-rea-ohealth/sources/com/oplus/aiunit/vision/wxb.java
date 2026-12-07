package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/wxb;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycleSymptom;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/fxb;", "d", "Lcom/oplus/aiunit/vision/fxb;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleSymptomStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleSymptomStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleSymptomStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n774#2:109\n865#2,2:110\n1869#2,2:112\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleSymptomStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleSymptomStore\n*L\n45#1:109\n45#1:110,2\n91#1:112,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wxb extends e8k<DBMenstrualCycleSymptom, MenstrualCycleSymptom> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final fxb dao;

    public wxb() {
        this.b = new vxb();
        fxb fxbVarG0 = this.c.g0();
        Intrinsics.checkNotNullExpressionValue(fxbVarG0, "menstrualCycleSymptomDao(...)");
        this.dao = fxbVarG0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<MenstrualCycleSymptom> list) {
        List<MenstrualCycleSymptom> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("MenstrualCycleSymptomStore", "save data list is null or empty!");
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MenstrualCycleSymptom menstrualCycleSymptom = (MenstrualCycleSymptom) obj;
            if (MenstrualCycleDeleteHelper.r(menstrualCycleSymptom.getSsoid(), menstrualCycleSymptom.getUpdateTimestamp())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            wm4.d("MenstrualCycleSymptomStore", "save data filtered by delete watermark, origin size:" + list.size());
            return 0;
        }
        wm4.c("MenstrualCycleSymptomStore", "saveSportHealthData size is: " + arrayList.size());
        if (!this.b.a(arrayList)) {
            return 101001;
        }
        z12.e(this.a, 21);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<MenstrualCycleSymptom> g(@Nullable List<DBMenstrualCycleSymptom> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBMenstrualCycleSymptom> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("MenstrualCycleSymptomStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBMenstrualCycleSymptom dBMenstrualCycleSymptom : dbList) {
            arrayList.add(new MenstrualCycleSymptom(dBMenstrualCycleSymptom.getSsoid(), dBMenstrualCycleSymptom.getDataClient(), dBMenstrualCycleSymptom.getClientModel(), dBMenstrualCycleSymptom.getDataCreatedTimestamp(), dBMenstrualCycleSymptom.getType(), dBMenstrualCycleSymptom.getValue(), dBMenstrualCycleSymptom.getUpdateTimestamp(), dBMenstrualCycleSymptom.getSyncStatus()));
        }
        wm4.c("MenstrualCycleSymptomStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBMenstrualCycleSymptom> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("MenstrualCycleSymptomStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("MenstrualCycleSymptomStore", sb.toString());
        return count > 0 ? this.dao.m(ssoid, startTime, endTime, 1, sortOrder, count) : this.dao.g(ssoid, startTime, endTime, 1, sortOrder);
    }
}
