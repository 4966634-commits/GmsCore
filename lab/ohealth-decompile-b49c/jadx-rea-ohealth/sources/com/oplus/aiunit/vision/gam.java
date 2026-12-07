package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.physicalmental.PhysicalMentalAchievementPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/gam;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalAchievementPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;", "list", "", "h0", "(Ljava/util/List;)V", "", "startDate", "i0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "a0", "()J", "k0", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/uke;", "b0", "()Lcom/oplus/aiunit/vision/uke;", "", "pojoList", "data", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;)V", "mapValue", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;)Z", "Lcom/oplus/aiunit/vision/ike;", "o", "Lcom/oplus/aiunit/vision/ike;", "dao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncPhysicalMentalAchievement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncPhysicalMentalAchievement.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMentalAchievement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1869#2,2:322\n1869#2,2:324\n1869#2,2:326\n*S KotlinDebug\n*F\n+ 1 SyncPhysicalMentalAchievement.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMentalAchievement\n*L\n203#1:322,2\n267#1:324,2\n71#1:326,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gam extends v2m<ResponseVersionsData<PhysicalMentalAchievementPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ike dao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/gam$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBPhysicalMentalAchievement> j;

        public b(List<DBPhysicalMentalAchievement> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncPhysicalMentalAchievement", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncPhysicalMentalAchievement", "pushData success: " + result.getModifiedTime());
            gam.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gam(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        ike ikeVarL0 = this.d.l0();
        Intrinsics.checkNotNullExpressionValue(ikeVarL0, "physicalMentalAchievementDao(...)");
        this.dao = ikeVarL0;
    }

    private final long a0() {
        ike ikeVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(ikeVar.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(List<DBPhysicalMentalAchievement> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement : list) {
            concurrentHashMap.put(dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate(), dBPhysicalMentalAchievement);
            copyOnWriteArrayList.add(Integer.valueOf(dBPhysicalMentalAchievement.getDate()));
            if (dBPhysicalMentalAchievement.getDate() > date) {
                date = dBPhysicalMentalAchievement.getDate();
            }
        }
        ike ikeVar = this.dao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalAchievement> listL = ikeVar.l(listDistinct, ssoid);
        for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement2 : listL) {
            if (dBPhysicalMentalAchievement2.getDate() == date) {
                if (j0(dBPhysicalMentalAchievement2, (DBPhysicalMentalAchievement) concurrentHashMap.get(dBPhysicalMentalAchievement2.getDataClient() + "_" + dBPhysicalMentalAchievement2.getDate()))) {
                    dBPhysicalMentalAchievement2.setSyncStatus(1);
                }
            }
            dBPhysicalMentalAchievement2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBPhysicalMentalAchievement2.getModifiedTimestamp());
        }
        this.dao.b(listL);
    }

    public static final ocd d0(gam gamVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gamVar.b0().a(gamVar.getVirtualSsoid(), gamVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd e0(gam gamVar, long j, long j2) {
        return gamVar.b0().c(gamVar.getVirtualSsoid(), gamVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit f0(gam gamVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        gamVar.k0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((PhysicalMentalAchievementPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<DBPhysicalMentalAchievement> list) {
        wm4.c("SyncPhysicalMentalAchievement", "pushData start!");
        wm4.a("SyncPhysicalMentalAchievement", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBPhysicalMentalAchievement> it = list.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        b0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBPhysicalMentalAchievement> i0(int startDate) {
        ike ikeVar = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalAchievement> listF = ikeVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncPhysicalMentalAchievement", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void k0(List<PhysicalMentalAchievementPOJO> body) {
        if (body != null) {
            wm4.a("SyncPhysicalMentalAchievement", "saveDownloadData list: " + body);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayList = new ArrayList();
            for (PhysicalMentalAchievementPOJO physicalMentalAchievementPOJO : body) {
                String str = physicalMentalAchievementPOJO.getDataClient() + "_" + physicalMentalAchievementPOJO.getDate();
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                int date = physicalMentalAchievementPOJO.getDate();
                String dataClient = physicalMentalAchievementPOJO.getDataClient();
                String clientModel = physicalMentalAchievementPOJO.getClientModel();
                int level = physicalMentalAchievementPOJO.getLevel();
                int progress = physicalMentalAchievementPOJO.getProgress();
                int physicalMentalAvg = physicalMentalAchievementPOJO.getPhysicalMentalAvg();
                int statusLevel = physicalMentalAchievementPOJO.getStatusLevel();
                int vitalityAvg = physicalMentalAchievementPOJO.getVitalityAvg();
                int vitalityGoal = physicalMentalAchievementPOJO.getVitalityGoal();
                int step = physicalMentalAchievementPOJO.getStep();
                int stepGoal = physicalMentalAchievementPOJO.getStepGoal();
                int activityCount = physicalMentalAchievementPOJO.getActivityCount();
                int activityCountGoal = physicalMentalAchievementPOJO.getActivityCountGoal();
                int sleepDuration = physicalMentalAchievementPOJO.getSleepDuration();
                int sleepDurationGoalMin = physicalMentalAchievementPOJO.getSleepDurationGoalMin();
                int sleepDurationGoalMax = physicalMentalAchievementPOJO.getSleepDurationGoalMax();
                int relaxDuration = physicalMentalAchievementPOJO.getRelaxDuration();
                int relaxDurationGoal = physicalMentalAchievementPOJO.getRelaxDurationGoal();
                int display = physicalMentalAchievementPOJO.getDisplay();
                long modifiedTimestamp = physicalMentalAchievementPOJO.getModifiedTimestamp();
                Integer statsVersion = physicalMentalAchievementPOJO.getStatsVersion();
                int iIntValue = statsVersion != null ? statsVersion.intValue() : 0;
                Integer shouldSkipToday = physicalMentalAchievementPOJO.getShouldSkipToday();
                int iIntValue2 = shouldSkipToday != null ? shouldSkipToday.intValue() : 0;
                Integer todaySkipReason = physicalMentalAchievementPOJO.getTodaySkipReason();
                int iIntValue3 = todaySkipReason != null ? todaySkipReason.intValue() : 0;
                Integer sunshine = physicalMentalAchievementPOJO.getSunshine();
                int iIntValue4 = sunshine != null ? sunshine.intValue() : 0;
                Integer sunshineGoal = physicalMentalAchievementPOJO.getSunshineGoal();
                int iIntValue5 = sunshineGoal != null ? sunshineGoal.intValue() : 0;
                Integer regularBedtime = physicalMentalAchievementPOJO.getRegularBedtime();
                int iIntValue6 = regularBedtime != null ? regularBedtime.intValue() : 0;
                Integer regularBedtimeGoal = physicalMentalAchievementPOJO.getRegularBedtimeGoal();
                int iIntValue7 = regularBedtimeGoal != null ? regularBedtimeGoal.intValue() : 0;
                Integer exercise = physicalMentalAchievementPOJO.getExercise();
                int iIntValue8 = exercise != null ? exercise.intValue() : 0;
                Integer exerciseGoal = physicalMentalAchievementPOJO.getExerciseGoal();
                int iIntValue9 = exerciseGoal != null ? exerciseGoal.intValue() : 0;
                Integer calorie = physicalMentalAchievementPOJO.getCalorie();
                int iIntValue10 = calorie != null ? calorie.intValue() : 0;
                Integer calorieGoal = physicalMentalAchievementPOJO.getCalorieGoal();
                int iIntValue11 = calorieGoal != null ? calorieGoal.intValue() : 0;
                String targetItemDisplayConfig = physicalMentalAchievementPOJO.getTargetItemDisplayConfig();
                if (targetItemDisplayConfig == null) {
                    targetItemDisplayConfig = "";
                }
                concurrentHashMap.put(str, new DBPhysicalMentalAchievement(ssoid, date, dataClient, clientModel, level, progress, physicalMentalAvg, statusLevel, vitalityAvg, vitalityGoal, step, stepGoal, activityCount, activityCountGoal, sleepDuration, sleepDurationGoalMin, sleepDurationGoalMax, relaxDuration, relaxDurationGoal, display, 1, modifiedTimestamp, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8, iIntValue9, iIntValue10, iIntValue11, targetItemDisplayConfig));
                arrayList.add(Integer.valueOf(physicalMentalAchievementPOJO.getDate()));
            }
            ike ikeVar = this.dao;
            List<Integer> listDistinct = CollectionsKt.distinct(arrayList);
            String ssoid2 = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
            for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement : ikeVar.l(listDistinct, ssoid2)) {
                if (!j0(dBPhysicalMentalAchievement, (DBPhysicalMentalAchievement) concurrentHashMap.get(dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate())) && dBPhysicalMentalAchievement.getSyncStatus() == 0) {
                    wm4.c("SyncPhysicalMentalAchievement", "save download data, local has same client new data, k:" + dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate());
                    DBPhysicalMentalAchievement dBPhysicalMentalAchievement2 = (DBPhysicalMentalAchievement) concurrentHashMap.get(dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate());
                    dBPhysicalMentalAchievement.setModifiedTimestamp(dBPhysicalMentalAchievement2 != null ? dBPhysicalMentalAchievement2.getModifiedTimestamp() : dBPhysicalMentalAchievement.getModifiedTimestamp());
                    concurrentHashMap.put(dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate(), dBPhysicalMentalAchievement);
                }
            }
            this.dao.a(CollectionsKt.distinct(concurrentHashMap.values()));
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncPhysicalMentalAchievement", "pullDataByVersion begin!");
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.cam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gam.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.dam
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return gam.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.eam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gam.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gam.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    public final uke b0() {
        Object objB = k3h.b(uke.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (uke) objB;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBPhysicalMentalAchievement data, DBPhysicalMentalAchievement mapValue) {
        return mapValue != null && data.getPhysicalMentalAvg() == mapValue.getPhysicalMentalAvg() && data.getLevel() == mapValue.getLevel() && data.getProgress() == mapValue.getProgress() && data.getStatusLevel() == mapValue.getStatusLevel() && data.getVitalityAvg() == mapValue.getVitalityAvg() && data.getVitalityGoal() == mapValue.getVitalityGoal() && data.getStep() == mapValue.getStep() && data.getStepGoal() == mapValue.getStepGoal() && data.getActivityCount() == mapValue.getActivityCount() && data.getActivityCountGoal() == mapValue.getActivityCountGoal() && data.getSleepDuration() == mapValue.getSleepDuration() && data.getSleepDurationGoalMin() == mapValue.getSleepDurationGoalMin() && data.getSleepDurationGoalMax() == mapValue.getSleepDurationGoalMax() && data.getRelaxDuration() == mapValue.getRelaxDuration() && data.getRelaxDurationGoal() == mapValue.getRelaxDurationGoal() && data.getStatsVersion() == mapValue.getStatsVersion() && data.getShouldSkipToday() == mapValue.getShouldSkipToday() && data.getTodaySkipReason() == mapValue.getTodaySkipReason() && data.getSunshine() == mapValue.getSunshine() && data.getSunshineGoal() == mapValue.getSunshineGoal() && data.getRegularBedTime() == mapValue.getRegularBedTime() && data.getRegularBedTimeGoal() == mapValue.getRegularBedTimeGoal() && data.getExercise() == mapValue.getExercise() && data.getExerciseGoal() == mapValue.getExerciseGoal() && data.getCalorie() == mapValue.getCalorie() && data.getCalorieGoal() == mapValue.getCalorieGoal() && Intrinsics.areEqual(data.getTargetItemDisplay(), mapValue.getTargetItemDisplay());
    }

    public final void l0(List<PhysicalMentalAchievementPOJO> pojoList, DBPhysicalMentalAchievement data) {
        PhysicalMentalAchievementPOJO physicalMentalAchievementPOJO = new PhysicalMentalAchievementPOJO();
        physicalMentalAchievementPOJO.setDataClient(data.getDataClient());
        physicalMentalAchievementPOJO.setClientModel(data.getClientModel());
        physicalMentalAchievementPOJO.setDate(data.getDate());
        physicalMentalAchievementPOJO.setLevel(data.getLevel());
        physicalMentalAchievementPOJO.setProgress(data.getProgress());
        physicalMentalAchievementPOJO.setPhysicalMentalAvg(data.getPhysicalMentalAvg());
        physicalMentalAchievementPOJO.setStatusLevel(data.getStatusLevel());
        physicalMentalAchievementPOJO.setVitalityAvg(data.getVitalityAvg());
        physicalMentalAchievementPOJO.setVitalityGoal(data.getVitalityGoal());
        physicalMentalAchievementPOJO.setStep(data.getStep());
        physicalMentalAchievementPOJO.setStepGoal(data.getStepGoal());
        physicalMentalAchievementPOJO.setActivityCount(data.getActivityCount());
        physicalMentalAchievementPOJO.setActivityCountGoal(data.getActivityCountGoal());
        physicalMentalAchievementPOJO.setSleepDuration(data.getSleepDuration());
        physicalMentalAchievementPOJO.setSleepDurationGoalMin(data.getSleepDurationGoalMin());
        physicalMentalAchievementPOJO.setSleepDurationGoalMax(data.getSleepDurationGoalMax());
        physicalMentalAchievementPOJO.setRelaxDuration(data.getRelaxDuration());
        physicalMentalAchievementPOJO.setRelaxDurationGoal(data.getRelaxDurationGoal());
        physicalMentalAchievementPOJO.setDisplay(data.getDisplay());
        if (data.getStatsVersion() > 0) {
            physicalMentalAchievementPOJO.setStatsVersion(Integer.valueOf(data.getStatsVersion()));
        }
        if (data.getShouldSkipToday() > 0) {
            physicalMentalAchievementPOJO.setShouldSkipToday(Integer.valueOf(data.getShouldSkipToday()));
        }
        if (data.getTodaySkipReason() > 0) {
            physicalMentalAchievementPOJO.setTodaySkipReason(Integer.valueOf(data.getTodaySkipReason()));
        }
        if (data.getSunshine() > 0) {
            physicalMentalAchievementPOJO.setSunshine(Integer.valueOf(data.getSunshine()));
        }
        if (data.getSunshineGoal() > 0) {
            physicalMentalAchievementPOJO.setSunshineGoal(Integer.valueOf(data.getSunshineGoal()));
        }
        if (data.getRegularBedTime() > 0) {
            physicalMentalAchievementPOJO.setRegularBedtime(Integer.valueOf(data.getRegularBedTime()));
        }
        if (data.getRegularBedTimeGoal() > 0) {
            physicalMentalAchievementPOJO.setRegularBedtimeGoal(Integer.valueOf(data.getRegularBedTimeGoal()));
        }
        if (data.getExercise() > 0) {
            physicalMentalAchievementPOJO.setExercise(Integer.valueOf(data.getExercise()));
        }
        if (data.getExerciseGoal() > 0) {
            physicalMentalAchievementPOJO.setExerciseGoal(Integer.valueOf(data.getExerciseGoal()));
        }
        if (data.getCalorie() > 0) {
            physicalMentalAchievementPOJO.setCalorie(Integer.valueOf(data.getCalorie()));
        }
        if (data.getCalorieGoal() > 0) {
            physicalMentalAchievementPOJO.setCalorieGoal(Integer.valueOf(data.getCalorieGoal()));
        }
        if (data.getTargetItemDisplay().length() > 0) {
            physicalMentalAchievementPOJO.setTargetItemDisplayConfig(data.getTargetItemDisplay());
        }
        pojoList.add(physicalMentalAchievementPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "PHYSICAL_MENTAL_ACHIEVEMENT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncPhysicalMentalAchievement", "pushData() enter!");
        int i2 = 20230101;
        do {
            List<DBPhysicalMentalAchievement> listI0 = i0(i2);
            if (listI0.isEmpty()) {
                wm4.c("SyncPhysicalMentalAchievement", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listI0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    h0((List) it.next());
                }
                int size = listI0.size();
                int date = listI0.get(size - 1).getDate();
                wm4.c("SyncPhysicalMentalAchievement", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
