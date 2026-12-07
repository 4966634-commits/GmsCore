package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J7\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ex8;", "", "", "ssoid", "name", "owner", "", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorFocus;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "limitCount", TypedValues.CycleType.S_WAVE_OFFSET, "d", "(Ljava/lang/String;II)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ex8 {
    @Insert(onConflict = 1)
    @Nullable
    List<Long> a(@NotNull List<DBHealthIndicatorFocus> list);

    @Query("\n    SELECT * FROM DBHealthIndicatorFocus\n    WHERE ssoid = :ssoid \n    AND (:name IS NULL OR indicator_name = :name) \n    AND (:owner IS NULL OR owner = :owner) \n    AND deleted=0\n    ORDER BY data_created_timestamp DESC,modified_timestamp DESC\n    ")
    @Nullable
    List<DBHealthIndicatorFocus> b(@NotNull String ssoid, @Nullable String name, @Nullable String owner);

    @Query("select MAX(modified_timestamp) from DBHealthIndicatorFocus where ssoid = :ssoid ")
    long c(@NotNull String ssoid);

    @Query("SELECT * FROM DBHealthIndicatorFocus WHERE ssoid= :ssoid AND (updated=1 OR sync_status=0) limit :limitCount OFFSET :offset")
    @Nullable
    List<DBHealthIndicatorFocus> d(@NotNull String ssoid, int limitCount, int offset);
}
