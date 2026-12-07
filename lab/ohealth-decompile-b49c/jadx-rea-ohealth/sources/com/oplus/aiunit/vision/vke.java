package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/vke;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "", "list", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ike;", "d", "Lcom/oplus/aiunit/vision/ike;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalMentalAchievementStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalAchievementStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalAchievementStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,230:1\n1563#2:231\n1634#2,3:232\n1869#2,2:235\n1869#2,2:237\n1491#2:239\n1516#2,3:240\n1519#2,3:250\n1999#2,14:256\n1056#2:271\n1068#2:272\n1869#2,2:273\n382#3,7:243\n126#4:253\n153#4,2:254\n155#4:270\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalAchievementStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalAchievementStore\n*L\n93#1:231\n93#1:232,3\n93#1:235,2\n96#1:237,2\n136#1:239\n136#1:240,3\n136#1:250,3\n137#1:256,14\n138#1:271\n138#1:272\n188#1:273,2\n136#1:243,7\n137#1:253\n137#1:254,2\n137#1:270\n*E\n"})
/* loaded from: classes8.dex */
public final class vke extends e8k<DBPhysicalMentalAchievement, PhysicalMentalAchievement> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ike dao;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PhysicalMentalAchievementStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalAchievementStore\n*L\n1#1,328:1\n138#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((DBPhysicalMentalAchievement) t).getDate()), Integer.valueOf(((DBPhysicalMentalAchievement) t2).getDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 PhysicalMentalAchievementStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalAchievementStore\n*L\n1#1,328:1\n138#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((DBPhysicalMentalAchievement) t2).getDate()), Integer.valueOf(((DBPhysicalMentalAchievement) t).getDate()));
        }
    }

    public vke() {
        ike ikeVarL0 = this.c.l0();
        Intrinsics.checkNotNullExpressionValue(ikeVarL0, "physicalMentalAchievementDao(...)");
        this.dao = ikeVarL0;
    }

    private final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBPhysicalMentalAchievement.TABLE_NAME).columns(new String[]{"ssoid", "date", "data_client", "client_model", "max(level) as level", "max(physical_mental_avg) as physical_mental_avg", "max(status_level) as status_level", "max(progress) as progress", "max(vitality_avg) as vitality_avg", "avg(case when vitality_goal > 0 then vitality_goal end) as vitality_goal", "max(step) as step", "avg(case when step_goal > 0 then step_goal end) as step_goal", "max(activity_count) as activity_count", "avg(case when activity_count_goal > 0 then activity_count_goal end) as activity_count_goal", "max(sleep_duration) as sleep_duration", "avg(case when sleep_duration_goal_min > 0 then sleep_duration_goal_min end) as sleep_duration_goal_min", "avg(case when sleep_duration_goal_max > 0 then sleep_duration_goal_max end) as sleep_duration_goal_max", "max(relax_duration) as relax_duration", "avg(case when relax_duration_goal > 0 then relax_duration_goal end) as relax_duration_goal", "max(case when stats_version > 0 then stats_version end) as stats_version", "max(should_skip_today) as should_skip_today", "max(today_skip_reason) as today_skip_reason", "max(sunshine) as sunshine", "avg(case when sunshine_goal > 0 then sunshine_goal end) as sunshine_goal", "max(regular_bed_time) as regular_bed_time", "avg(case when regular_bed_time_goal > 0 then regular_bed_time_goal end) as regular_bed_time_goal", "max(exercise) as exercise", "avg(case when exercise_goal > 0 then exercise_goal end) as exercise_goal", "max(calorie) as calorie", "avg(case when calorie_goal > 0 then calorie_goal end) as calorie_goal", "display", "sync_status", "modified_timestamp", DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and (physical_mental_avg > 0 or status_level > 0 or step > 0 or sleep_duration > 0 or should_skip_today > 0 or sunshine > 0 or regular_bed_time > 0 or exercise > 0 or calorie > 0) and date between ? and ?", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<PhysicalMentalAchievement> list) {
        List<PhysicalMentalAchievement> list2 = list;
        int i = 0;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("PhysicalMentalAchievementStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("PhysicalMentalAchievementStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        String ssoid = list.get(0).getSsoid();
        long jC = this.dao.c(ssoid);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        Iterator<PhysicalMentalAchievement> it = list.iterator();
        while (it.hasNext()) {
            PhysicalMentalAchievement next = it.next();
            concurrentHashMap.put(next.getDataClient() + "_" + next.getDate(), new DBPhysicalMentalAchievement(next.getSsoid(), next.getDate(), next.getDataClient(), next.getClientModel(), next.getLevel(), next.getProgress(), next.getPhysicalMentalAvg(), next.getStatusLevel(), next.getVitalityAvg(), next.getVitalityGoal(), next.getStep(), next.getStepGoal(), next.getActivityCount(), next.getActivityCountGoal(), next.getSleepDuration(), next.getSleepDurationGoalMin(), next.getSleepDurationGoalMax(), next.getRelaxDuration(), next.getRelaxDurationGoal(), next.getDisplay(), next.getSyncStatus(), jC, next.getStatsVersion(), next.getShouldSkipToday(), next.getTodaySkipReason(), next.getSunshine(), next.getSunshineGoal(), next.getRegularBedTime(), next.getRegularBedTimeGoal(), next.getExercise(), next.getExerciseGoal(), next.getCalorie(), next.getCalorieGoal(), next.getTargetItemDisplay()));
            it = it;
            concurrentHashMap2 = concurrentHashMap2;
            i = i;
        }
        int i2 = i;
        ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
        ike ikeVar = this.dao;
        Collection collectionValues = concurrentHashMap.values();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((DBPhysicalMentalAchievement) it2.next()).getDate()));
        }
        for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement : ikeVar.m(CollectionsKt.distinct(arrayList2), ssoid)) {
            concurrentHashMap3.put(dBPhysicalMentalAchievement.getDataClient() + "_" + dBPhysicalMentalAchievement.getDate(), dBPhysicalMentalAchievement);
        }
        for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement2 : concurrentHashMap.values()) {
            if (!dBPhysicalMentalAchievement2.sameValue((DBPhysicalMentalAchievement) concurrentHashMap3.get(dBPhysicalMentalAchievement2.getDataClient() + "_" + dBPhysicalMentalAchievement2.getDate()))) {
                arrayList.add(dBPhysicalMentalAchievement2);
            }
        }
        if (arrayList.isEmpty()) {
            wm4.d("PhysicalMentalAchievementStore", "no data need to save!");
            return -1;
        }
        if (this.dao.a(arrayList).isEmpty()) {
            return 101001;
        }
        return i2;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<PhysicalMentalAchievement> g(@NotNull List<DBPhysicalMentalAchievement> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBPhysicalMentalAchievement dBPhysicalMentalAchievement : dbList) {
            arrayList.add(new PhysicalMentalAchievement(dBPhysicalMentalAchievement.getSsoid(), dBPhysicalMentalAchievement.getDate(), dBPhysicalMentalAchievement.getDataClient(), dBPhysicalMentalAchievement.getClientModel(), dBPhysicalMentalAchievement.getLevel(), dBPhysicalMentalAchievement.getProgress(), dBPhysicalMentalAchievement.getPhysicalMentalAvg(), dBPhysicalMentalAchievement.getStatusLevel(), dBPhysicalMentalAchievement.getVitalityAvg(), dBPhysicalMentalAchievement.getVitalityGoal(), dBPhysicalMentalAchievement.getStep(), dBPhysicalMentalAchievement.getStepGoal(), dBPhysicalMentalAchievement.getActivityCount(), dBPhysicalMentalAchievement.getActivityCountGoal(), dBPhysicalMentalAchievement.getSleepDuration(), dBPhysicalMentalAchievement.getSleepDurationGoalMin(), dBPhysicalMentalAchievement.getSleepDurationGoalMax(), dBPhysicalMentalAchievement.getRelaxDuration(), dBPhysicalMentalAchievement.getRelaxDurationGoal(), dBPhysicalMentalAchievement.getDisplay(), dBPhysicalMentalAchievement.getSyncStatus(), dBPhysicalMentalAchievement.getStatsVersion(), dBPhysicalMentalAchievement.getShouldSkipToday(), dBPhysicalMentalAchievement.getTodaySkipReason(), dBPhysicalMentalAchievement.getSunshine(), dBPhysicalMentalAchievement.getSunshineGoal(), dBPhysicalMentalAchievement.getRegularBedTime(), dBPhysicalMentalAchievement.getRegularBedTimeGoal(), dBPhysicalMentalAchievement.getExercise(), dBPhysicalMentalAchievement.getExerciseGoal(), dBPhysicalMentalAchievement.getCalorie(), dBPhysicalMentalAchievement.getCalorieGoal(), dBPhysicalMentalAchievement.getTargetItemDisplay()));
        }
        wm4.c("PhysicalMentalAchievementStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBPhysicalMentalAchievement> k(@NotNull DataReadOption option) {
        Object obj;
        Intrinsics.checkNotNullParameter(option, "option");
        int i = h55.i(option.getStartTime());
        int i2 = h55.i(option.getEndTime());
        String ssoid = option.getSsoid();
        wm4.c("PhysicalMentalAchievementStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + i + Consistents.SPLIT_DOS + i2);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("PhysicalMentalAchievementStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int groupUnitType = option.getGroupUnitType();
        if (groupUnitType >= 1) {
            String str = option.getSortOrder() == 0 ? " asc" : " desc";
            int anchor = option.getAnchor();
            String strA = e4l.a(groupUnitType);
            String str2 = " date " + str;
            if (count > anchor) {
                str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
            }
            Intrinsics.checkNotNull(ssoid);
            Intrinsics.checkNotNull(strA);
            SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
            List<DBPhysicalMentalAchievement> listJ = this.dao.j(supportSQLiteQueryN);
            wm4.a("PhysicalMentalAchievementStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listJ);
            return listJ;
        }
        ike ikeVar = this.dao;
        Intrinsics.checkNotNull(ssoid);
        List<DBPhysicalMentalAchievement> listE = ikeVar.e(ssoid, i, i2, sortOrder);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listE) {
            Integer numValueOf = Integer.valueOf(((DBPhysicalMentalAchievement) obj2).getDate());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    int physicalMentalAvg = ((DBPhysicalMentalAchievement) next).getPhysicalMentalAvg();
                    do {
                        Object next2 = it2.next();
                        int physicalMentalAvg2 = ((DBPhysicalMentalAchievement) next2).getPhysicalMentalAvg();
                        if (physicalMentalAvg < physicalMentalAvg2) {
                            next = next2;
                            physicalMentalAvg = physicalMentalAvg2;
                        }
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj);
            arrayList2.add((DBPhysicalMentalAchievement) obj);
        }
        List<DBPhysicalMentalAchievement> listSortedWith = sortOrder == 0 ? CollectionsKt.sortedWith(arrayList2, new b()) : CollectionsKt.sortedWith(arrayList2, new c());
        return count > 0 ? CollectionsKt.take(listSortedWith, count) : listSortedWith;
    }
}
