package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b!\u0010 ¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xhp;", "", "", "ssoid", "", "Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "d", "(Ljava/lang/String;)Ljava/util/List;", "userTagId", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "createdAt", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;J)Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "startTime", "endTime", "f", "(Ljava/lang/String;JJ)Ljava/util/List;", "g", "(Ljava/lang/String;Ljava/lang/String;JJ)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "", "limitCount", "sortOrder", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "j", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface xhp {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBWeightGoal> list);

    @Update
    int b(@NotNull List<DBWeightGoal> list);

    @Query("select MAX(modified_timestamp) from DBWeightGoal where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("SELECT * FROM DBWeightGoal WHERE ssoid = :ssoid ORDER BY created_at DESC")
    @NotNull
    List<DBWeightGoal> d(@NotNull String ssoid);

    @Query("select '' as ssoid, user_tag_id, effective_date, initial_weight_g, target_weight_g, expected_achieve_date, created_at, modified_timestamp, goal_direction, sync_status, latest_weight_g, latest_weight_timestamp, state, actual_end_date from DBWeightGoal where ssoid = :ssoid and sync_status = 0 and created_at between :startTime and :endTime order by case when :sortOrder = 1 then created_at end desc, case when :sortOrder = 0 then created_at end asc limit :limitCount")
    @NotNull
    List<DBWeightGoal> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("SELECT * FROM DBWeightGoal WHERE ssoid = :ssoid AND created_at BETWEEN :startTime AND :endTime ORDER BY created_at DESC")
    @NotNull
    List<DBWeightGoal> f(@NotNull String ssoid, long startTime, long endTime);

    @Query("SELECT * FROM DBWeightGoal WHERE ssoid = :ssoid AND user_tag_id = :userTagId AND created_at BETWEEN :startTime AND :endTime ORDER BY created_at DESC")
    @NotNull
    List<DBWeightGoal> g(@NotNull String ssoid, @NotNull String userTagId, long startTime, long endTime);

    @Query("SELECT * FROM DBWeightGoal WHERE ssoid = :ssoid AND user_tag_id = :userTagId ORDER BY created_at DESC")
    @NotNull
    List<DBWeightGoal> h(@NotNull String ssoid, @NotNull String userTagId);

    @Query("SELECT * FROM DBWeightGoal WHERE ssoid = :ssoid AND created_at = :createdAt")
    @Nullable
    DBWeightGoal i(@NotNull String ssoid, long createdAt);

    @Delete
    int j(@NotNull List<DBWeightGoal> list);
}
