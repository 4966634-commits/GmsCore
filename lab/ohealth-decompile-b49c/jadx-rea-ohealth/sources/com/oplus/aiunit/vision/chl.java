package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0007H'¢\u0006\u0004\b\u0011\u0010\fJ=\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\tH'¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010#J=\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H'¢\u0006\u0004\b&\u0010\u0014J=\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010\u0014J#\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b-\u0010.¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/chl;", "", "", "ssoid", "", "startTimestamp", "endTimestamp", "", "workoutType", "", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JJI)Ljava/util/List;", "workoutStartTime", "k", "(Ljava/lang/String;Ljava/util/List;I)Ljava/util/List;", "sortOrder", "f", DataCollection.COUNT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "workoutStartTimes", "j", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "actionId", "beforeTime", "valueUnitType", "weightType", "display", "g", "(Ljava/lang/String;IJIII)Ljava/util/List;", "minActionId", "Lcom/oplus/aiunit/vision/el3;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface chl {
    static /* synthetic */ List h(chl chlVar, String str, int i, long j, int i2, int i3, int i4, int i5, Object obj) {
        if (obj == null) {
            return chlVar.g(str, i, j, i2, i3, (i5 & 32) != 0 ? 1 : i4);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryHistoryBaseline");
    }

    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBStrengthTrainingAction> list);

    @Update
    int b(@NotNull List<DBStrengthTrainingAction> list);

    @Query("select MAX(modified_timestamp) from DBStrengthTrainingAction where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBStrengthTrainingAction where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and sync_status = 0 and workout_start_time between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then workout_start_time end desc, case when :sortOrder = 0 then workout_start_time end asc limit :limitCount")
    @NotNull
    List<DBStrengthTrainingAction> e(long startTimestamp, long endTimestamp, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and workout_start_time between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then workout_start_time end desc, case when :sortOrder = 0 then workout_start_time end asc")
    @NotNull
    List<DBStrengthTrainingAction> f(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and action_id = :actionId and workout_start_time < :beforeTime and display = :display and value_unit_type = :valueUnitType and weight_type = :weightType")
    @NotNull
    List<DBStrengthTrainingAction> g(@NotNull String ssoid, int actionId, long beforeTime, int valueUnitType, int weightType, int display);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and workout_start_time between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then workout_start_time end desc, case when :sortOrder = 0 then workout_start_time end asc limit :count")
    @NotNull
    List<DBStrengthTrainingAction> i(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder, int count);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and workout_start_time in (:workoutStartTimes)")
    @NotNull
    List<DBStrengthTrainingAction> j(@NotNull String ssoid, @NotNull List<Long> workoutStartTimes);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and workout_start_time in (:workoutStartTime) and workout_type = :workoutType")
    @NotNull
    List<DBStrengthTrainingAction> k(@NotNull String ssoid, @NotNull List<Long> workoutStartTime, int workoutType);

    @Query("select * from DBStrengthTrainingAction where ssoid = :ssoid and workout_type = :workoutType and workout_start_time = (select max(workout_start_time) from DBStrengthTrainingAction where ssoid = :ssoid and workout_type = :workoutType and workout_start_time between :startTimestamp and :endTimestamp) order by action_index asc, set_index asc")
    @NotNull
    List<DBStrengthTrainingAction> l(@NotNull String ssoid, long startTimestamp, long endTimestamp, int workoutType);

    @Query("SELECT action_id AS actionId, COUNT(*) AS setCount FROM DBStrengthTrainingAction WHERE ssoid = :ssoid AND workout_start_time BETWEEN :startTimestamp AND :endTimestamp AND display = :display AND action_id >= :minActionId GROUP BY action_id ORDER BY setCount DESC")
    @NotNull
    List<CompletedActionSetCountRow> m(@NotNull String ssoid, long startTimestamp, long endTimestamp, int display, int minActionId);

    @Query("SELECT * FROM DBStrengthTrainingAction WHERE ssoid = :ssoid AND workout_start_time BETWEEN :startTimestamp AND :endTimestamp AND display = :display AND action_id >= :minActionId AND breakthrough_type > 0 ORDER BY action_id ASC, workout_start_time DESC, weight_value DESC, value DESC, duration DESC")
    @NotNull
    List<DBStrengthTrainingAction> n(@NotNull String ssoid, long startTimestamp, long endTimestamp, int display, int minActionId);
}
