package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.WeightGoalPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/thm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/WeightGoalPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "list", "", "g0", "(Ljava/util/List;)V", "uploadedList", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "b0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "startCreatedAt", "h0", "(J)Ljava/util/List;", "a0", "()J", "dataList", "j0", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "newData", "oldData", "", "i0", "(Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;)Z", "Lcom/oplus/aiunit/vision/xhp;", "o", "Lcom/oplus/aiunit/vision/xhp;", "dao", "Lcom/oplus/aiunit/vision/jip;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/jip;", NotificationCompat.CATEGORY_SERVICE, "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncWeightGoal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWeightGoal.kt\ncom/heytap/databaseengineservice/sync/weight/SyncWeightGoal\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1563#2:201\n1634#2,3:202\n1869#2,2:205\n1869#2,2:207\n1869#2,2:209\n*S KotlinDebug\n*F\n+ 1 SyncWeightGoal.kt\ncom/heytap/databaseengineservice/sync/weight/SyncWeightGoal\n*L\n88#1:201\n88#1:202,3\n123#1:205,2\n169#1:207,2\n55#1:209,2\n*E\n"})
/* loaded from: classes8.dex */
public final class thm extends v2m<ResponseVersionsData<WeightGoalPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final xhp dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final jip service;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/thm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBWeightGoal> j;

        public b(List<DBWeightGoal> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncWeightGoal", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncWeightGoal", "pushData success: " + result.getModifiedTime());
            thm.this.b0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        xhp xhpVarL1 = this.d.l1();
        Intrinsics.checkNotNullExpressionValue(xhpVarL1, "weightGoalDao(...)");
        this.dao = xhpVarL1;
        this.service = (jip) q42.a.j().o(jip.class);
    }

    private final long a0() {
        xhp xhpVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(xhpVar.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(List<DBWeightGoal> uploadedList, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        for (DBWeightGoal dBWeightGoal : uploadedList) {
            xhp xhpVar = this.dao;
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            DBWeightGoal dBWeightGoalI = xhpVar.i(ssoid, dBWeightGoal.getCreatedAt());
            if (dBWeightGoalI != null) {
                if (i0(dBWeightGoalI, dBWeightGoal)) {
                    dBWeightGoalI.setSyncStatus(1);
                }
                dBWeightGoalI.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBWeightGoalI);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.dao.b(arrayList);
    }

    public static final ocd c0(thm thmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((jip) q42.a.j().T(jip.class)).a(thmVar.getVirtualSsoid(), thmVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd d0(thm thmVar, long j, long j2) {
        return thmVar.service.c(thmVar.getVirtualSsoid(), thmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit e0(thm thmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        thmVar.j0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((WeightGoalPOJO) it2.next()).getModifiedTime()));
        }
        return arrayList;
    }

    private final void g0(List<DBWeightGoal> list) {
        List<DBWeightGoal> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DBWeightGoal dBWeightGoal : list2) {
            WeightGoalPOJO weightGoalPOJO = new WeightGoalPOJO();
            weightGoalPOJO.setUserTagId(dBWeightGoal.getUserTagId());
            weightGoalPOJO.setEffectiveDate(dBWeightGoal.getEffectiveDate());
            weightGoalPOJO.setInitialWeight(dBWeightGoal.getInitialWeightG());
            weightGoalPOJO.setTargetWeight(dBWeightGoal.getTargetWeightG());
            weightGoalPOJO.setExpectedAchieveDate(dBWeightGoal.getExpectedAchieveDate());
            weightGoalPOJO.setCreatedAt(dBWeightGoal.getCreatedAt());
            weightGoalPOJO.setModifiedTime(dBWeightGoal.getCreatedAt());
            weightGoalPOJO.setGoalDirection(dBWeightGoal.getGoalDirection());
            weightGoalPOJO.setLatestWeight(dBWeightGoal.getLatestWeightG());
            weightGoalPOJO.setLatestWeightTimestamp(dBWeightGoal.getLatestWeightTimestamp());
            weightGoalPOJO.setTargetState(dBWeightGoal.getState());
            weightGoalPOJO.setActualEndDate(dBWeightGoal.getActualEndDate());
            arrayList.add(weightGoalPOJO);
        }
        this.service.b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBWeightGoal> h0(long startCreatedAt) {
        xhp xhpVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBWeightGoal> listE = xhpVar.e(startCreatedAt, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncWeightGoal", "getUploadData ssoid: " + this.b);
        return listE;
    }

    private final void j0(List<WeightGoalPOJO> dataList) {
        if (dataList.isEmpty()) {
            wm4.d("SyncWeightGoal", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncWeightGoal", "saveDownloadData list: " + dataList);
        ArrayList arrayList = new ArrayList();
        for (WeightGoalPOJO weightGoalPOJO : dataList) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            arrayList.add(new DBWeightGoal(ssoid, weightGoalPOJO.getUserTagId(), weightGoalPOJO.getEffectiveDate(), weightGoalPOJO.getInitialWeight(), weightGoalPOJO.getTargetWeight(), weightGoalPOJO.getExpectedAchieveDate(), weightGoalPOJO.getCreatedAt(), weightGoalPOJO.getGoalDirection(), weightGoalPOJO.getLatestWeight(), weightGoalPOJO.getLatestWeightTimestamp(), weightGoalPOJO.getTargetState(), weightGoalPOJO.getActualEndDate(), 0, weightGoalPOJO.getModifiedTime(), 4096, null));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.dao.a(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncWeightGoal", "pullDataByVersion begin!");
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.phm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return thm.c0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.qhm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return thm.d0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return thm.e0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.shm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return thm.f0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean i0(DBWeightGoal newData, DBWeightGoal oldData) {
        return Intrinsics.areEqual(newData.getUserTagId(), oldData.getUserTagId()) && newData.getEffectiveDate() == oldData.getEffectiveDate() && newData.getInitialWeightG() == oldData.getInitialWeightG() && newData.getTargetWeightG() == oldData.getTargetWeightG() && newData.getExpectedAchieveDate() == oldData.getExpectedAchieveDate() && newData.getGoalDirection() == oldData.getGoalDirection() && newData.getLatestWeightG() == oldData.getLatestWeightG() && newData.getLatestWeightTimestamp() == oldData.getLatestWeightTimestamp() && newData.getState() == oldData.getState() && newData.getActualEndDate() == oldData.getActualEndDate();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "WEIGHT_GOAL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncWeightGoal", "pushData() enter!");
        long j = 1767196800000L;
        do {
            List<DBWeightGoal> listH0 = h0(j);
            if (listH0.isEmpty()) {
                wm4.c("SyncWeightGoal", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listH0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    g0((List) it.next());
                }
                int size = listH0.size();
                long createdAt = listH0.get(size - 1).getCreatedAt();
                i = size;
                j = createdAt;
            }
        } while (i >= 5000);
    }
}
