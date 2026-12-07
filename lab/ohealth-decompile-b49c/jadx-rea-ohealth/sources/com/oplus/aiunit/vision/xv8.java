package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xv8;", "", "", "ssoid", "diseaseType", "", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthDiseaseRisk;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "limitCount", TypedValues.CycleType.S_WAVE_OFFSET, "b", "(Ljava/lang/String;II)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "list", "d", "(Ljava/util/List;)Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface xv8 {
    @Query("\n    SELECT * FROM DBHealthDiseaseRisk\n    WHERE ssoid = :ssoid \n    AND (:diseaseType IS NULL OR disease_type = :diseaseType) \n    AND deleted=0\n    ORDER BY data_created_timestamp DESC\n    ")
    @Nullable
    List<DBHealthDiseaseRisk> a(@NotNull String ssoid, @Nullable String diseaseType);

    @Query("SELECT * FROM DBHealthDiseaseRisk WHERE ssoid= :ssoid AND (updated=1 OR sync_status=0) limit :limitCount OFFSET :offset")
    @Nullable
    List<DBHealthDiseaseRisk> b(@NotNull String ssoid, int limitCount, int offset);

    @Query("select MAX(modified_timestamp) from DBHealthDiseaseRisk where ssoid = :ssoid ")
    long c(@NotNull String ssoid);

    @Insert(onConflict = 1)
    @Nullable
    List<Long> d(@NotNull List<DBHealthDiseaseRisk> list);
}
