package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ5\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\f\u0010\rJ=\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n57;", "", "", "ssoid", "", "startDay", "endDay", "", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "b", "(Ljava/lang/String;II)Ljava/util/List;", "sortOrder", "e", "(Ljava/lang/String;III)Ljava/util/List;", "limit", "g", "(Ljava/lang/String;IIII)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "f", "(Ljava/lang/String;)Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "noAccountSsoid", "d", "(Ljava/lang/String;Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface n57 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBExerciseLoad> list);

    @Query("select * from DBExerciseLoad where ssoid = :ssoid and date between :startDay and :endDay order by date desc")
    @NotNull
    List<DBExerciseLoad> b(@NotNull String ssoid, int startDay, int endDay);

    @Query("select MAX(modified_timestamp) from DBExerciseLoad where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("update DBExerciseLoad set ssoid = :ssoid where ssoid = :noAccountSsoid")
    int d(@NotNull String noAccountSsoid, @NotNull String ssoid);

    @Query("select * from DBExerciseLoad where ssoid = :ssoid and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBExerciseLoad> e(@NotNull String ssoid, int startDay, int endDay, int sortOrder);

    @Query("select * from DBExerciseLoad where ssoid = :ssoid order by date desc limit 1")
    @Nullable
    DBExerciseLoad f(@NotNull String ssoid);

    @Query("select * from DBExerciseLoad where ssoid = :ssoid and date between :startDay and :endDay order by  case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limit")
    @NotNull
    List<DBExerciseLoad> g(@NotNull String ssoid, int startDay, int endDay, int sortOrder, int limit);

    @RawQuery
    @NotNull
    List<DBExerciseLoad> h(@NotNull SupportSQLiteQuery query);

    @Insert(onConflict = 5)
    @NotNull
    List<Long> i(@NotNull List<DBExerciseLoad> list);

    @RawQuery
    @NotNull
    List<DBExerciseLoad> j(@NotNull SupportSQLiteQuery query);
}
