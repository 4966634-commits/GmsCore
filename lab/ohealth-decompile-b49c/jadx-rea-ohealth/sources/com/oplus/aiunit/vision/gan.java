package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/gan;", "", "", "ssoid", "", "Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", "d", "(Ljava/lang/String;)Ljava/util/List;", "", "startTime", "endTime", "f", "(Ljava/lang/String;JJ)Ljava/util/List;", "", "syncStatus", "limit", TypedValues.CycleType.S_WAVE_OFFSET, "g", "(Ljava/lang/String;III)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface gan {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBThirdSportImportRecord> list);

    @Update
    int b(@NotNull List<DBThirdSportImportRecord> list);

    @Query("SELECT * FROM DBThirdSportImportRecord WHERE ssoid = :ssoid ORDER BY operation_time DESC")
    @NotNull
    List<DBThirdSportImportRecord> d(@NotNull String ssoid);

    @Query("SELECT * FROM DBThirdSportImportRecord WHERE ssoid = :ssoid AND operation_time BETWEEN :startTime AND :endTime ORDER BY operation_time DESC")
    @NotNull
    List<DBThirdSportImportRecord> f(@NotNull String ssoid, long startTime, long endTime);

    @Query("SELECT * FROM DBThirdSportImportRecord WHERE ssoid = :ssoid AND sync_status = :syncStatus ORDER BY operation_time ASC LIMIT :limit OFFSET :offset")
    @NotNull
    List<DBThirdSportImportRecord> g(@NotNull String ssoid, int syncStatus, int limit, int offset);
}
