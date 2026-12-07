package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.healtharchive.HealthIndicatorFocus;
import com.heytap.databaseengine.model.healtharchive.IndicatorStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/kx8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorFocus;", "Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorFocus;", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "list", "", "c", "(Ljava/util/List;)I", "Lcom/oplus/aiunit/vision/ex8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/ex8;", "mHealthFocusDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kx8 extends e8k<DBHealthIndicatorFocus, HealthIndicatorFocus> {

    /* renamed from: d, reason: from kotlin metadata */
    public final ex8 mHealthFocusDao = this.c.S();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<HealthIndicatorFocus> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthIndicatorFocusStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        for (HealthIndicatorFocus healthIndicatorFocus : list) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthIndicatorFocus(strB, healthIndicatorFocus.getName(), nk8.g(healthIndicatorFocus.getIndicatorDetail()), healthIndicatorFocus.getOwner(), healthIndicatorFocus.getSummary(), healthIndicatorFocus.getDataCreatedTimestamp(), 1, 0, 0, 0L, 896, null));
        }
        List<Long> listA = this.mHealthFocusDao.a(arrayList);
        Intrinsics.checkNotNull(listA);
        boolean zIsEmpty = listA.isEmpty();
        if (!zIsEmpty) {
            z12.j(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<HealthIndicatorFocus> g(@NotNull List<DBHealthIndicatorFocus> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthIndicatorFocusStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthIndicatorFocus dBHealthIndicatorFocus : dbList) {
            if (dBHealthIndicatorFocus != null) {
                arrayList.add(new HealthIndicatorFocus(dBHealthIndicatorFocus.getSsoid(), dBHealthIndicatorFocus.getIndicatorName(), (IndicatorStat) nk8.a(dBHealthIndicatorFocus.getIndicatorDetail(), IndicatorStat.class), dBHealthIndicatorFocus.getOwner(), dBHealthIndicatorFocus.getSummary(), dBHealthIndicatorFocus.getDataCreatedTimestamp(), dBHealthIndicatorFocus.getModifiedTimestamp()));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBHealthIndicatorFocus> k(@NotNull DataReadOption option) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        String str3 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition.containsKey("fileName")) {
                String str4 = readCondition.get("fileName");
                Intrinsics.checkNotNull(str4, "null cannot be cast to non-null type kotlin.String");
                str2 = str4;
            } else {
                str2 = null;
            }
            if (readCondition.containsKey("owner")) {
                String str5 = readCondition.get("owner");
                Intrinsics.checkNotNull(str5, "null cannot be cast to non-null type kotlin.String");
                str3 = str5;
            }
            str = str3;
            str3 = str2;
        } else {
            str = null;
        }
        ex8 ex8Var = this.mHealthFocusDao;
        Intrinsics.checkNotNull(ssoid);
        return ex8Var.b(ssoid, str3, str);
    }
}
