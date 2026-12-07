package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/j0j;", "", "", "ssoid", "", "startDate", "endDate", "", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayFrgData;", "e", "(Ljava/lang/String;II)Ljava/util/List;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface j0j {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSleepDayFrgData> list);

    @Query("delete from DBSleepDayFrgStat where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select * from DBSleepDayFrgStat where ssoid = :ssoid and date between :startDate and :endDate")
    @NotNull
    List<DBSleepDayFrgData> e(@NotNull String ssoid, int startDate, int endDate);
}
