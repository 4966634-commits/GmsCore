package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.healtharchive.HealthReviewPlan;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/mz8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthReviewPlan;", "Lcom/heytap/databaseengine/model/healtharchive/HealthReviewPlan;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "dataId", "", "n", "(Ljava/lang/String;Ljava/lang/Long;)Z", "Lcom/oplus/aiunit/vision/fz8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/fz8;", "mHealthReviewPlanDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class mz8 extends e8k<DBHealthReviewPlan, HealthReviewPlan> {

    /* renamed from: d, reason: from kotlin metadata */
    public final fz8 mHealthReviewPlanDao = this.c.V();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        String clientDataId = option.getClientDataId();
        Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        boolean zN = n(ssoid, StringsKt.toLongOrNull(clientDataId));
        if (zN) {
            z12.l(this.a);
        }
        return zN ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<HealthReviewPlan> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthReviewPlanStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        for (HealthReviewPlan healthReviewPlan : list) {
            fz8 fz8Var = this.mHealthReviewPlanDao;
            qm qmVar = qm.a;
            String strB = qmVar.b();
            Intrinsics.checkNotNull(strB);
            List listD = fz8.d(fz8Var, strB, Long.valueOf(healthReviewPlan.getDataId()), null, null, null, null, null, null, 252, null);
            if (l80.b(listD)) {
                String strB2 = qmVar.b();
                Intrinsics.checkNotNull(strB2);
                long dataId = healthReviewPlan.getDataId();
                String owner = healthReviewPlan.getOwner();
                arrayList.add(new DBHealthReviewPlan(strB2, dataId, owner == null ? "" : owner, healthReviewPlan.getDocId(), healthReviewPlan.getCategory(), healthReviewPlan.getTitle(), healthReviewPlan.getIndicatorName(), healthReviewPlan.getDepartment(), healthReviewPlan.getReviewTime(), healthReviewPlan.getDesc(), healthReviewPlan.getCalendarRemind(), healthReviewPlan.getState(), healthReviewPlan.getSource(), healthReviewPlan.getIgnoreState(), 0, 1, 0, 0L, 131072, null));
            } else {
                Intrinsics.checkNotNull(listD);
                DBHealthReviewPlan dBHealthReviewPlan = (DBHealthReviewPlan) listD.get(0);
                String owner2 = healthReviewPlan.getOwner();
                dBHealthReviewPlan.setOwner(owner2 != null ? owner2 : "");
                dBHealthReviewPlan.setReviewTime(healthReviewPlan.getReviewTime());
                dBHealthReviewPlan.setCalendarRemind(healthReviewPlan.getCalendarRemind());
                dBHealthReviewPlan.setState(healthReviewPlan.getState());
                dBHealthReviewPlan.setSource(healthReviewPlan.getSource());
                dBHealthReviewPlan.setIgnoreState(healthReviewPlan.getIgnoreState());
                dBHealthReviewPlan.setSyncStatus(0);
                dBHealthReviewPlan.setUpdated(1);
                dBHealthReviewPlan.setDeleted(0);
                arrayList.add(dBHealthReviewPlan);
            }
        }
        f2b.o("HealthReviewPlanStore", " insertPlanList : " + arrayList);
        List<Long> listB = this.mHealthReviewPlanDao.b(arrayList);
        Intrinsics.checkNotNull(listB);
        boolean zIsEmpty = listB.isEmpty();
        if (!zIsEmpty) {
            z12.l(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<HealthReviewPlan> g(@NotNull List<DBHealthReviewPlan> dbList, @Nullable DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        if (dbList.isEmpty()) {
            wm4.d("HealthReviewPlanStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthReviewPlan dBHealthReviewPlan : dbList) {
            if (dBHealthReviewPlan != null) {
                arrayList.add(new HealthReviewPlan(dBHealthReviewPlan.getPlanId(), dBHealthReviewPlan.getOwner(), dBHealthReviewPlan.getDocId(), dBHealthReviewPlan.getCategory(), dBHealthReviewPlan.getTitle(), dBHealthReviewPlan.getIndicatorName(), dBHealthReviewPlan.getDepartment(), dBHealthReviewPlan.getReviewTime(), dBHealthReviewPlan.getDesc(), dBHealthReviewPlan.getCalendarRemind(), dBHealthReviewPlan.getState(), dBHealthReviewPlan.getSource(), dBHealthReviewPlan.getIgnoreState()));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBHealthReviewPlan> k(@NotNull DataReadOption option) {
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        String str4;
        String str5;
        Integer numValueOf;
        String str6;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        Integer numValueOf2 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition.containsKey("indicator_category")) {
                String str7 = readCondition.get("indicator_category");
                Intrinsics.checkNotNull(str7, "null cannot be cast to non-null type kotlin.String");
                str4 = str7;
            } else {
                str4 = null;
            }
            if (readCondition.containsKey("owner")) {
                String str8 = readCondition.get("owner");
                Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                str5 = str8;
            } else {
                str5 = null;
            }
            if (readCondition.containsKey("review_plan_state")) {
                String str9 = readCondition.get("review_plan_state");
                Intrinsics.checkNotNull(str9, "null cannot be cast to non-null type kotlin.String");
                numValueOf = Integer.valueOf(Integer.parseInt(str9));
            } else {
                numValueOf = null;
            }
            if (readCondition.containsKey("docId")) {
                String str10 = readCondition.get("docId");
                Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                str6 = str10;
            } else {
                str6 = null;
            }
            if (readCondition.containsKey(DBHealthReviewPlan.IGNORE_STATE)) {
                String str11 = readCondition.get(DBHealthReviewPlan.IGNORE_STATE);
                Intrinsics.checkNotNull(str11, "null cannot be cast to non-null type kotlin.String");
                numValueOf2 = Integer.valueOf(Integer.parseInt(str11));
            }
            num2 = numValueOf2;
            str = str5;
            num = numValueOf;
            str2 = str6;
            str3 = str4;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            num = null;
            num2 = null;
        }
        fz8 fz8Var = this.mHealthReviewPlanDao;
        Intrinsics.checkNotNull(ssoid);
        return fz8.d(fz8Var, ssoid, null, str, str2, str3, num, num2, 0, 2, null);
    }

    public final boolean n(String ssoid, Long dataId) {
        List listD = fz8.d(this.mHealthReviewPlanDao, ssoid, dataId, null, null, null, null, null, null, 252, null);
        List list = listD;
        if (list == null || list.isEmpty()) {
            return true;
        }
        DBHealthReviewPlan dBHealthReviewPlan = (DBHealthReviewPlan) listD.get(0);
        dBHealthReviewPlan.setCalendarRemind(null);
        dBHealthReviewPlan.setDeleted(1);
        dBHealthReviewPlan.setUpdated(1);
        return this.mHealthReviewPlanDao.a(dBHealthReviewPlan) > 0;
    }
}
