package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J[\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0015H'¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/lx8;", "", "", "ssoid", "name", "owner", "", "tag", "state", "delete", "", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/util/List;", "limitCount", TypedValues.CycleType.S_WAVE_OFFSET, "e", "(Ljava/lang/String;II)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "d", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "list", "f", "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface lx8 {
    static /* synthetic */ List g(lx8 lx8Var, String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryStatByCondition");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            num3 = null;
        }
        return lx8Var.a(str, str2, str3, num, num2, num3);
    }

    @Query("\n        SELECT * FROM DBHealthIndicatorStat\n    WHERE ssoid = :ssoid \n    AND (:name IS NULL OR indicator_name = :name) \n    AND (:owner IS NULL OR owner = :owner) \n    AND (:state IS NULL OR state = :state) \n    AND (:tag IS NULL OR tag = :tag) \n    AND (:delete IS NULL OR deleted = :delete)\n    ORDER BY tag DESC, state DESC, data_update_time DESC, modified_timestamp DESC")
    @Nullable
    List<DBHealthIndicatorStat> a(@NotNull String ssoid, @Nullable String name, @Nullable String owner, @Nullable Integer tag, @Nullable Integer state, @Nullable Integer delete);

    @Update
    int b(@NotNull List<DBHealthIndicatorStat> list);

    @Query("select MAX(modified_timestamp) from DBHealthIndicatorStat where ssoid = :ssoid ")
    long c(@NotNull String ssoid);

    @RawQuery
    @Nullable
    List<DBHealthIndicatorStat> d(@NotNull SupportSQLiteQuery query);

    @Query("SELECT * FROM DBHealthIndicatorStat WHERE ssoid= :ssoid AND (updated=1 OR sync_status=0) limit :limitCount OFFSET :offset")
    @Nullable
    List<DBHealthIndicatorStat> e(@NotNull String ssoid, int limitCount, int offset);

    @Insert(onConflict = 1)
    @Nullable
    List<Long> f(@NotNull List<DBHealthIndicatorStat> list);
}
