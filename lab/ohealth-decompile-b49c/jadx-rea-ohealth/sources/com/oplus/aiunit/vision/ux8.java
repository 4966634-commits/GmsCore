package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.IndicatorStatExtends;
import com.heytap.databaseengine.model.healtharchive.IndicatorStat;
import com.heytap.databaseengine.model.healtharchive.IndicatorTrend;
import com.heytap.databaseengine.model.healtharchive.IndicatorTrendTag;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ux8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;", "Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorStat;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/lx8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/lx8;", "mHealthIndicatorStatDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthIndicatorStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthIndicatorStatStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorStatStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1#2:224\n1740#3,3:225\n*S KotlinDebug\n*F\n+ 1 HealthIndicatorStatStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorStatStore\n*L\n107#1:225,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ux8 extends e8k<DBHealthIndicatorStat, IndicatorStat> {

    /* renamed from: d, reason: from kotlin metadata */
    public final lx8 mHealthIndicatorStatDao = this.c.T();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<IndicatorStat> list) {
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthIndicatorStatStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<IndicatorStat> it = list.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            IndicatorStat next = it.next();
            f2b.o("HealthIndicatorStatStore", "data.indicatorName:" + next.getIndicatorName());
            lx8 lx8Var = this.mHealthIndicatorStatDao;
            String ssoid = next.getSsoid();
            if (ssoid.length() == 0) {
                ssoid = qm.a.b();
                Intrinsics.checkNotNull(ssoid);
            }
            List listG = lx8.g(lx8Var, ssoid, next.getIndicatorName(), next.getOwner(), null, null, null, 56, null);
            f2b.c("HealthIndicatorStatStore", "oldDataList:" + nk8.g(listG));
            if (l80.b(listG)) {
                String ssoid2 = next.getSsoid();
                if (ssoid2.length() == 0) {
                    ssoid2 = qm.a.b();
                    Intrinsics.checkNotNull(ssoid2);
                }
                String indicatorName = next.getIndicatorName();
                String type = next.getType();
                String bodySystem = next.getBodySystem();
                String category = next.getCategory();
                String strG = nk8.g(next.getTrendList());
                Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
                String owner = next.getOwner();
                String str = owner != null ? owner : "";
                int tag = next.getTag();
                String strG2 = nk8.g(next.getTrendTag());
                Intrinsics.checkNotNullExpressionValue(strG2, "toJson(...)");
                DBHealthIndicatorStat dBHealthIndicatorStat = new DBHealthIndicatorStat(ssoid2, indicatorName, type, bodySystem, category, strG, str, next.getState(), next.getUniformValueType(), tag, strG2, next.getAnalysis(), next.getAnalysisTimestamp(), next.getSuggestion(), next.getGuessQuestions(), next.getExplain(), jCurrentTimeMillis, nk8.g(next.getDataExtends()), 0, 0, 0, 0L, 3932160, null);
                j = jCurrentTimeMillis;
                arrayList.add(dBHealthIndicatorStat);
            } else {
                j = jCurrentTimeMillis;
                Intrinsics.checkNotNull(listG);
                DBHealthIndicatorStat dBHealthIndicatorStat2 = (DBHealthIndicatorStat) listG.get(0);
                dBHealthIndicatorStat2.setBodySystem(next.getBodySystem());
                dBHealthIndicatorStat2.setCategory(next.getCategory());
                String strG3 = nk8.g(next.getTrendList());
                Intrinsics.checkNotNullExpressionValue(strG3, "toJson(...)");
                dBHealthIndicatorStat2.setTrendList(strG3);
                String owner2 = next.getOwner();
                if (owner2 == null) {
                    owner2 = "";
                }
                dBHealthIndicatorStat2.setOwner(owner2);
                dBHealthIndicatorStat2.setTag(next.getTag());
                dBHealthIndicatorStat2.setUniformValueType(next.getUniformValueType());
                dBHealthIndicatorStat2.setState(next.getState());
                if (next.getAnalysisTimestamp() > dBHealthIndicatorStat2.getAnalysisTimestamp()) {
                    dBHealthIndicatorStat2.setAnalysisTimestamp(next.getAnalysisTimestamp());
                    dBHealthIndicatorStat2.setAnalysis(next.getAnalysis());
                    dBHealthIndicatorStat2.setGuessQuestions(next.getGuessQuestions());
                    dBHealthIndicatorStat2.setSuggestion(next.getSuggestion());
                }
                if (next.getDataExtends() != null) {
                    dBHealthIndicatorStat2.setDataExtends(nk8.g(next.getDataExtends()));
                }
                String explain = next.getExplain();
                if (explain == null) {
                    explain = dBHealthIndicatorStat2.getExplain();
                }
                dBHealthIndicatorStat2.setExplain(explain);
                dBHealthIndicatorStat2.setDataUpdateTime(j);
                dBHealthIndicatorStat2.setSyncStatus(0);
                dBHealthIndicatorStat2.setUpdated(1);
                arrayList.add(dBHealthIndicatorStat2);
            }
            jCurrentTimeMillis = j;
        }
        List<IndicatorStat> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!((IndicatorStat) it2.next()).getNeedBroadcast()) {
                    z = false;
                    break;
                }
            }
        }
        f2b.c("HealthIndicatorStatStore", "needBroadcast:" + z);
        List<Long> listF = this.mHealthIndicatorStatDao.f(arrayList);
        Intrinsics.checkNotNull(listF);
        boolean zIsEmpty = listF.isEmpty();
        if (!zIsEmpty && z) {
            z12.k(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<IndicatorStat> g(@NotNull List<DBHealthIndicatorStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthIndicatorStatStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthIndicatorStat dBHealthIndicatorStat : dbList) {
            if (dBHealthIndicatorStat != null) {
                String ssoid = dBHealthIndicatorStat.getSsoid();
                String indicatorName = dBHealthIndicatorStat.getIndicatorName();
                String type = dBHealthIndicatorStat.getType();
                String bodySystem = dBHealthIndicatorStat.getBodySystem();
                String category = dBHealthIndicatorStat.getCategory();
                List listD = nk8.d(dBHealthIndicatorStat.getTrendList(), IndicatorTrend.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                String owner = dBHealthIndicatorStat.getOwner();
                int state = dBHealthIndicatorStat.getState();
                String uniformValueType = dBHealthIndicatorStat.getUniformValueType();
                int tag = dBHealthIndicatorStat.getTag();
                String trendTag = dBHealthIndicatorStat.getTrendTag();
                List arrayList2 = (trendTag == null || trendTag.length() == 0) ? new ArrayList() : nk8.d(dBHealthIndicatorStat.getTrendTag(), IndicatorTrendTag.class);
                Intrinsics.checkNotNull(arrayList2);
                arrayList.add(new IndicatorStat(ssoid, indicatorName, category, type, bodySystem, listD, owner, state, uniformValueType, tag, arrayList2, dBHealthIndicatorStat.getAnalysis(), dBHealthIndicatorStat.getAnalysisTimestamp(), dBHealthIndicatorStat.getSuggestion(), dBHealthIndicatorStat.getGuessQuestions(), dBHealthIndicatorStat.getExplain(), dBHealthIndicatorStat.getDataUpdateTime(), (IndicatorStatExtends) nk8.a(dBHealthIndicatorStat.getDataExtends(), IndicatorStatExtends.class), false, 262144, null));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBHealthIndicatorStat> k(@NotNull DataReadOption option) {
        String str;
        String str2;
        Integer num;
        Integer num2;
        String str3;
        String str4;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        int count = option.getCount();
        f2b.c("HealthIndicatorStatStore", "readActual option " + nk8.g(option));
        if (option.getGroupUnitType() >= 1) {
            String str5 = "";
            if (option instanceof DataReadOptionV2) {
                Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
                if (readCondition.containsKey("match_query")) {
                    String str6 = readCondition.get("match_query");
                    Intrinsics.checkNotNull(str6, "null cannot be cast to non-null type kotlin.String");
                    str5 = str6;
                }
            }
            String str7 = "%" + str5 + "%";
            return this.mHealthIndicatorStatDao.d(SupportSQLiteQueryBuilder.INSTANCE.builder("DBHealthIndicatorStat").orderBy("tag DESC, modified_timestamp DESC").limit(String.valueOf(count)).selection("(indicator_name LIKE ?) AND deleted = 0 AND ssoid = " + ssoid + " ", new String[]{str7}).create());
        }
        Integer numValueOf2 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition2 = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition2.containsKey("indicatorName")) {
                String str8 = readCondition2.get("indicatorName");
                Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                str3 = str8;
            } else {
                str3 = null;
            }
            if (readCondition2.containsKey("owner")) {
                String str9 = readCondition2.get("owner");
                Intrinsics.checkNotNull(str9, "null cannot be cast to non-null type kotlin.String");
                str4 = str9;
            } else {
                str4 = null;
            }
            if (readCondition2.containsKey("indicatorState")) {
                String str10 = readCondition2.get("indicatorState");
                Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                numValueOf = Integer.valueOf(Integer.parseInt(str10));
            } else {
                numValueOf = null;
            }
            if (readCondition2.containsKey("markTag")) {
                String str11 = readCondition2.get("markTag");
                Intrinsics.checkNotNull(str11, "null cannot be cast to non-null type kotlin.String");
                numValueOf2 = Integer.valueOf(Integer.parseInt(str11));
            }
            str2 = str4;
            num2 = numValueOf;
            str = str3;
            num = numValueOf2;
        } else {
            str = null;
            str2 = null;
            num = null;
            num2 = null;
        }
        lx8 lx8Var = this.mHealthIndicatorStatDao;
        Intrinsics.checkNotNull(ssoid);
        return lx8Var.a(ssoid, str, str2, num, num2, 0);
    }
}
