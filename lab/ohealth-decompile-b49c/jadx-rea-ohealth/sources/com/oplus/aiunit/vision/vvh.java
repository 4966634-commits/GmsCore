package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.Sedentary;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/vvh;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/DBSedentary;", "Lcom/heytap/databaseengine/model/Sedentary;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/evh;", "d", "Lcom/oplus/aiunit/vision/evh;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSedentaryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SedentaryStore.kt\ncom/heytap/databaseengineservice/store/business/SedentaryStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1869#2,2:94\n*S KotlinDebug\n*F\n+ 1 SedentaryStore.kt\ncom/heytap/databaseengineservice/store/business/SedentaryStore\n*L\n79#1:94,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vvh extends e8k<DBSedentary, Sedentary> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final evh dao;

    public vvh() {
        this.b = new pvh();
        evh evhVarU0 = this.c.u0();
        Intrinsics.checkNotNullExpressionValue(evhVarU0, "sedentaryDao(...)");
        this.dao = evhVarU0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<Sedentary> list) {
        List<Sedentary> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SedentaryStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SedentaryStore", "saveSportHealthData size is: " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<Sedentary> g(@Nullable List<DBSedentary> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBSedentary> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("SedentaryStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSedentary dBSedentary : dbList) {
            arrayList.add(new Sedentary(dBSedentary.getSsoid(), dBSedentary.getStartTimestamp(), dBSedentary.getEndTimestamp(), dBSedentary.getDataClient(), dBSedentary.getValue()));
        }
        wm4.c("SedentaryStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSedentary> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SedentaryStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SedentaryStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            evh evhVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return evhVar.i(ssoid, startTime, endTime, sortOrder, count);
        }
        evh evhVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return evhVar2.f(ssoid, startTime, endTime, sortOrder);
    }
}
