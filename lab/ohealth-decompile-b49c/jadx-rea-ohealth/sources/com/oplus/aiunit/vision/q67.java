package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/q67;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "dbExerciseLoad", "b", "(Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;)V", "Lcom/oplus/aiunit/vision/n57;", "c", "Lcom/oplus/aiunit/vision/n57;", "dao", "d", "Z", "sendBroadcast", "", "e", "D", "yesterdayATL", "f", "yesterdayCTL", "", "g", "J", "modifiedTimestamp", CmcdData.STREAMING_FORMAT_HLS, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadStatProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/ExerciseLoadStatProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1011#2,2:150\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/ExerciseLoadStatProcess\n*L\n52#1:150,2\n*E\n"})
/* loaded from: classes8.dex */
public final class q67 extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public n57 dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    /* renamed from: e, reason: from kotlin metadata */
    public double yesterdayATL;

    /* renamed from: f, reason: from kotlin metadata */
    public double yesterdayCTL;

    /* renamed from: g, reason: from kotlin metadata */
    public long modifiedTimestamp;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ExerciseLoadStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/ExerciseLoadStatProcess\n*L\n1#1,328:1\n52#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            SportHealthData sportHealthData = (SportHealthData) t;
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            Long lValueOf = Long.valueOf(((DBExerciseIntensity) sportHealthData).getStartTimestamp());
            SportHealthData sportHealthData2 = (SportHealthData) t2;
            Intrinsics.checkNotNull(sportHealthData2, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            return ComparisonsKt.compareValues(lValueOf, Long.valueOf(((DBExerciseIntensity) sportHealthData2).getStartTimestamp()));
        }
    }

    public q67() {
        n57 n57VarI = this.b.I();
        Intrinsics.checkNotNullExpressionValue(n57VarI, "exerciseLoadDao(...)");
        this.dao = n57VarI;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.sendBroadcast = false;
        this.yesterdayATL = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.yesterdayCTL = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (dbList.get(0) instanceof DBExerciseIntensity) {
            if (dbList.size() > 1) {
                CollectionsKt.sortWith(dbList, new b());
            }
            SportHealthData sportHealthData = dbList.get(0);
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            long startTimestamp = ((DBExerciseIntensity) sportHealthData).getStartTimestamp();
            SportHealthData sportHealthData2 = dbList.get(dbList.size() - 1);
            Intrinsics.checkNotNull(sportHealthData2, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            long jCoerceAtMost = RangesKt.coerceAtMost(((DBExerciseIntensity) sportHealthData2).getStartTimestamp() + 2419200000L, System.currentTimeMillis());
            int i = h55.i(startTimestamp);
            int i2 = h55.i(jCoerceAtMost);
            SupportSQLiteQueryBuilder supportSQLiteQueryBuilderColumns = SupportSQLiteQueryBuilder.INSTANCE.builder(DBExerciseIntensity.TABLE_NAME).columns(new String[]{"ssoid", "strftime('%Y%m%d', datetime(start_timestamp/1000, 'unixepoch', 'localtime')) as date", "sum(duration/60000 * value) as total_exercise_load", "0 as acute_fatigue_load", "0 as chronic_training_load", "0 as reasonable_range_low", "0 as reasonable_range_high", "0 as sync_status", "0 as modified_timestamp"});
            SportHealthData sportHealthData3 = dbList.get(0);
            Intrinsics.checkNotNull(sportHealthData3, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            SupportSQLiteQuery supportSQLiteQueryCreate = supportSQLiteQueryBuilderColumns.selection("ssoid = ? and start_timestamp between ? and ? and display = 1", new Object[]{((DBExerciseIntensity) sportHealthData3).getSsoid(), Long.valueOf(h55.r(startTimestamp)), Long.valueOf(h55.l(jCoerceAtMost))}).groupBy("strftime('%Y%m%d', datetime(start_timestamp/1000, 'unixepoch', 'localtime'))").orderBy("date asc").create();
            wm4.c("ExerciseLoadStatProcess", "statQuery sql: " + supportSQLiteQueryCreate.getQuery());
            List<DBExerciseLoad> listH = this.dao.h(supportSQLiteQueryCreate);
            wm4.c("ExerciseLoadStatProcess", "statDBExerciseLoadList size: " + listH.size() + ", data: " + listH);
            ArrayList<DBExerciseLoad> arrayList = new ArrayList();
            for (int iM = i; iM <= i2; iM = h55.m(h55.a(iM))) {
                DBExerciseLoad dBExerciseLoad = new DBExerciseLoad();
                SportHealthData sportHealthData4 = dbList.get(0);
                Intrinsics.checkNotNull(sportHealthData4, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
                dBExerciseLoad.setSsoid(((DBExerciseIntensity) sportHealthData4).getSsoid());
                dBExerciseLoad.setDate(iM);
                arrayList.add(dBExerciseLoad);
            }
            for (DBExerciseLoad dBExerciseLoad2 : listH) {
                arrayList.set((int) ((h55.a(dBExerciseLoad2.getDate()) - h55.a(i)) / 86400000), dBExerciseLoad2);
            }
            int iN = h55.n(dbList.get(0).getStartTimestamp());
            n57 n57Var = this.dao;
            String ssoid = dbList.get(0).getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            DBExerciseLoad dBExerciseLoadF = n57Var.f(ssoid);
            if (dBExerciseLoadF != null && dBExerciseLoadF.getDate() < iN) {
                r67.INSTANCE.a(dBExerciseLoadF, iN, this.dao);
            }
            n57 n57Var2 = this.dao;
            String ssoid2 = dbList.get(0).getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
            List<DBExerciseLoad> listB = n57Var2.b(ssoid2, iN, iN);
            if (!listB.isEmpty()) {
                this.yesterdayATL = listB.get(0).getAcuteFatigueLoad();
                this.yesterdayCTL = listB.get(0).getChronicTrainingLoad();
                this.modifiedTimestamp = listB.get(0).getModifiedTimestamp();
            }
            ArrayList arrayList2 = new ArrayList();
            for (DBExerciseLoad dBExerciseLoad3 : arrayList) {
                b(dBExerciseLoad3);
                if (dBExerciseLoad3.getAcuteFatigueLoad() > AudioStats.AUDIO_AMPLITUDE_NONE || dBExerciseLoad3.getChronicTrainingLoad() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    arrayList2.add(dBExerciseLoad3);
                }
            }
            this.dao.a(arrayList2);
            if (i2 == h55.i(System.currentTimeMillis())) {
                wm4.c("ExerciseLoadStatProcess", "send exercise load change broadcast");
                z12.e(this.a, 28);
            }
        }
    }

    public final synchronized void b(DBExerciseLoad dbExerciseLoad) {
        wm4.c("ExerciseLoadStatProcess", "insertOrUpdate() data: " + dbExerciseLoad);
        dbExerciseLoad.setAcuteFatigueLoad((double) ((int) (this.yesterdayATL + ((((double) dbExerciseLoad.getTotalExerciseLoad()) - this.yesterdayATL) * 0.25d))));
        dbExerciseLoad.setChronicTrainingLoad((double) ((int) (this.yesterdayCTL + ((((double) dbExerciseLoad.getTotalExerciseLoad()) - this.yesterdayCTL) * 0.0689d))));
        dbExerciseLoad.setReasonableRangeLow((double) ((int) (dbExerciseLoad.getChronicTrainingLoad() * 0.8d)));
        dbExerciseLoad.setReasonableRangeHigh((int) (dbExerciseLoad.getChronicTrainingLoad() * 1.3d));
        dbExerciseLoad.setModifiedTimestamp(this.modifiedTimestamp);
        dbExerciseLoad.setSyncStatus(0);
        this.yesterdayATL = dbExerciseLoad.getAcuteFatigueLoad();
        this.yesterdayCTL = dbExerciseLoad.getChronicTrainingLoad();
    }
}
