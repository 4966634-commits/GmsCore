package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/r67;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/oplus/aiunit/vision/n57;", "d", "Lcom/oplus/aiunit/vision/n57;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadStore.kt\ncom/heytap/databaseengineservice/store/business/exerciseload/ExerciseLoadStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1869#2,2:181\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadStore.kt\ncom/heytap/databaseengineservice/store/business/exerciseload/ExerciseLoadStore\n*L\n163#1:181,2\n*E\n"})
/* loaded from: classes8.dex */
public final class r67 extends e8k<DBExerciseLoad, ExerciseLoad> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final n57 dao;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/r67$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "newestData", "", "endDay", "Lcom/oplus/aiunit/vision/n57;", "dao", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;ILcom/oplus/aiunit/vision/n57;)V", "", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.r67$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull DBExerciseLoad newestData, int endDay, @NotNull n57 dao) {
            Intrinsics.checkNotNullParameter(newestData, "newestData");
            Intrinsics.checkNotNullParameter(dao, "dao");
            ArrayList arrayList = new ArrayList();
            double acuteFatigueLoad = newestData.getAcuteFatigueLoad();
            double chronicTrainingLoad = newestData.getChronicTrainingLoad();
            for (int iM = h55.m(h55.a(newestData.getDate())); iM <= endDay; iM = h55.m(h55.a(iM))) {
                DBExerciseLoad dBExerciseLoad = new DBExerciseLoad();
                dBExerciseLoad.setSsoid(newestData.getSsoid());
                dBExerciseLoad.setDate(iM);
                dBExerciseLoad.setTotalExerciseLoad(0);
                dBExerciseLoad.setAcuteFatigueLoad((int) (acuteFatigueLoad - (0.25d * acuteFatigueLoad)));
                dBExerciseLoad.setChronicTrainingLoad((int) (chronicTrainingLoad - (0.0689d * chronicTrainingLoad)));
                dBExerciseLoad.setReasonableRangeLow((int) (dBExerciseLoad.getChronicTrainingLoad() * 0.8d));
                dBExerciseLoad.setReasonableRangeHigh((int) (dBExerciseLoad.getChronicTrainingLoad() * 1.3d));
                dBExerciseLoad.setSyncStatus(newestData.getSyncStatus());
                dBExerciseLoad.setModifiedTimestamp(newestData.getModifiedTimestamp());
                if (dBExerciseLoad.getAcuteFatigueLoad() > AudioStats.AUDIO_AMPLITUDE_NONE && dBExerciseLoad.getChronicTrainingLoad() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    arrayList.add(dBExerciseLoad);
                }
                acuteFatigueLoad = dBExerciseLoad.getAcuteFatigueLoad();
                chronicTrainingLoad = dBExerciseLoad.getChronicTrainingLoad();
            }
            if (arrayList.isEmpty()) {
                return;
            }
            dao.i(arrayList);
        }

        public Companion() {
        }
    }

    public r67() {
        n57 n57VarI = this.c.I();
        Intrinsics.checkNotNullExpressionValue(n57VarI, "exerciseLoadDao(...)");
        this.dao = n57VarI;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<ExerciseLoad> list) {
        List<ExerciseLoad> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("ExerciseLoadStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("ExerciseLoadStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (ExerciseLoad exerciseLoad : list) {
            DBExerciseLoad dBExerciseLoad = new DBExerciseLoad(exerciseLoad.getSsoid(), exerciseLoad.getDate(), exerciseLoad.getTotalExerciseLoad(), exerciseLoad.getAcuteFatigueLoad(), exerciseLoad.getChronicTrainingLoad(), exerciseLoad.getReasonableRangeLow(), exerciseLoad.getReasonableRangeHigh(), exerciseLoad.getSyncStatus(), jC);
            if (dBExerciseLoad.getAcuteFatigueLoad() > AudioStats.AUDIO_AMPLITUDE_NONE && dBExerciseLoad.getChronicTrainingLoad() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(dBExerciseLoad);
            }
        }
        this.dao.a(arrayList);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<ExerciseLoad> g(@NotNull List<DBExerciseLoad> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBExerciseLoad dBExerciseLoad : dbList) {
            arrayList.add(new ExerciseLoad(dBExerciseLoad.getSsoid(), dBExerciseLoad.getDate(), dBExerciseLoad.getTotalExerciseLoad(), dBExerciseLoad.getAcuteFatigueLoad(), dBExerciseLoad.getChronicTrainingLoad(), dBExerciseLoad.getReasonableRangeLow(), dBExerciseLoad.getReasonableRangeHigh(), dBExerciseLoad.getSyncStatus()));
        }
        wm4.c("ExerciseLoadStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBExerciseLoad> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("ExerciseLoadStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", who is " + ssoid);
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        int iCoerceAtMost = RangesKt.coerceAtMost(i2, h55.i(System.currentTimeMillis()));
        int groupUnitType = option.getGroupUnitType();
        n57 n57Var = this.dao;
        Intrinsics.checkNotNull(ssoid);
        DBExerciseLoad dBExerciseLoadF = n57Var.f(ssoid);
        if (dBExerciseLoadF != null && dBExerciseLoadF.getDate() < iCoerceAtMost) {
            INSTANCE.a(dBExerciseLoadF, iCoerceAtMost, this.dao);
        }
        if (groupUnitType < 1) {
            return count > 0 ? this.dao.g(ssoid, i, i2, sortOrder, count) : this.dao.e(ssoid, i, i2, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        int anchor = option.getAnchor();
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
        }
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
        List<DBExerciseLoad> listJ = this.dao.j(supportSQLiteQueryN);
        wm4.a("ExerciseLoadStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listJ);
        return listJ;
    }

    public final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBExerciseLoad.TABLE_NAME).columns(new String[]{"ssoid", "date", DBExerciseLoad.TOTAL_EXERCISE_LOAD, DBExerciseLoad.ACUTE_FATIGUE_LOAD, DBExerciseLoad.CHRONIC_TRAINING_LOAD, "min(case when reasonable_range_low > 0 then reasonable_range_low end) as reasonable_range_low", "max(reasonable_range_high) as reasonable_range_high", "sync_status", "modified_timestamp"}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and chronic_training_load > 0 and date between ? and ?", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }
}
