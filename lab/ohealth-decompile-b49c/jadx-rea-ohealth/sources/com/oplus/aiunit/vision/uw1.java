package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.bloodsugar.BloodSugarWarning;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/uw1;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;", "Lcom/heytap/databaseengine/model/bloodsugar/BloodSugarWarning;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/jw1;", "d", "Lcom/oplus/aiunit/vision/jw1;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarWarningStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarWarningStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarWarningStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1869#2,2:111\n*S KotlinDebug\n*F\n+ 1 BloodSugarWarningStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarWarningStore\n*L\n94#1:111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uw1 extends e8k<DBBloodSugarWarning, BloodSugarWarning> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public jw1 dao;

    public uw1() {
        jw1 jw1VarT = this.c.t();
        Intrinsics.checkNotNullExpressionValue(jw1VarT, "bloodSugarWarningDao(...)");
        this.dao = jw1VarT;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<BloodSugarWarning> list) {
        List<BloodSugarWarning> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("BloodSugarWarningStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("BloodSugarWarningStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        for (BloodSugarWarning bloodSugarWarning : list) {
            if (cgl.d(bloodSugarWarning.getValue())) {
                wm4.c("BloodSugarWarningStore", "saveSportHealthData value is invalid!");
            } else {
                arrayList.add(new DBBloodSugarWarning(bloodSugarWarning.getSsoid(), bloodSugarWarning.getDataClient(), bloodSugarWarning.getClientModel(), bloodSugarWarning.getWarningType(), bloodSugarWarning.getTimestamp(), bloodSugarWarning.getValue(), bloodSugarWarning.getSyncStatus(), 0L));
            }
        }
        if (this.dao.a(arrayList).isEmpty()) {
            return 101001;
        }
        uck.b(1060).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<BloodSugarWarning> g(@Nullable List<DBBloodSugarWarning> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBBloodSugarWarning> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("BloodSugarWarningStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodSugarWarning dBBloodSugarWarning : dbList) {
            arrayList.add(new BloodSugarWarning(dBBloodSugarWarning.getSsoid(), dBBloodSugarWarning.getDataClient(), dBBloodSugarWarning.getClientModel(), dBBloodSugarWarning.getWarningType(), dBBloodSugarWarning.getTimestamp(), dBBloodSugarWarning.getValue(), dBBloodSugarWarning.getSyncStatus()));
        }
        wm4.c("BloodSugarWarningStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBBloodSugarWarning> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        wm4.c("BloodSugarWarningStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodSugarWarningStore", sb.toString());
        if (count > 0) {
            jw1 jw1Var = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return jw1Var.h(ssoid, startTime, endTime, sortOrder, count);
        }
        jw1 jw1Var2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return jw1Var2.f(ssoid, startTime, endTime, sortOrder);
    }
}
