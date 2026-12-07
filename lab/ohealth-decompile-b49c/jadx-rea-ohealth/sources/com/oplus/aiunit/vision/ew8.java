package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.healtharchive.HealthDiseaseRisk;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ew8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthDiseaseRisk;", "Lcom/heytap/databaseengine/model/healtharchive/HealthDiseaseRisk;", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "list", "", "c", "(Ljava/util/List;)I", "Lcom/oplus/aiunit/vision/xv8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/xv8;", "mHealthRiskDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ew8 extends e8k<DBHealthDiseaseRisk, HealthDiseaseRisk> {

    /* renamed from: d, reason: from kotlin metadata */
    public final xv8 mHealthRiskDao = this.c.Q();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<HealthDiseaseRisk> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthDiseaseRiskStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        for (HealthDiseaseRisk healthDiseaseRisk : list) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthDiseaseRisk(0L, strB, healthDiseaseRisk.getDiseaseType(), healthDiseaseRisk.getRiskRank(), healthDiseaseRisk.getAiSuggestions(), healthDiseaseRisk.getReferences(), healthDiseaseRisk.getDataCreatedTimestamp(), 0, 1, 0, healthDiseaseRisk.getModifiedTimestamp(), 513, null));
        }
        List<Long> listD = this.mHealthRiskDao.d(arrayList);
        Intrinsics.checkNotNull(listD);
        boolean zIsEmpty = listD.isEmpty();
        if (!zIsEmpty) {
            z12.h(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<HealthDiseaseRisk> g(@NotNull List<DBHealthDiseaseRisk> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthDiseaseRiskStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthDiseaseRisk dBHealthDiseaseRisk : dbList) {
            if (dBHealthDiseaseRisk != null) {
                arrayList.add(new HealthDiseaseRisk(dBHealthDiseaseRisk.getSsoid(), dBHealthDiseaseRisk.getDiseaseType(), dBHealthDiseaseRisk.getRiskRank(), dBHealthDiseaseRisk.getAiSuggestions(), dBHealthDiseaseRisk.getReferences(), dBHealthDiseaseRisk.getDataCreatedTimestamp(), dBHealthDiseaseRisk.getModifiedTimestamp()));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBHealthDiseaseRisk> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        String str = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition.containsKey("type")) {
                String str2 = readCondition.get("type");
                Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                str = str2;
            }
        }
        xv8 xv8Var = this.mHealthRiskDao;
        Intrinsics.checkNotNull(ssoid);
        return xv8Var.a(ssoid, str);
    }
}
