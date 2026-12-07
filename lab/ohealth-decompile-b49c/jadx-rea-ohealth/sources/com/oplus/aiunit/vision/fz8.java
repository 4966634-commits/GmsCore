package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001Js\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH'¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\t2\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0016\"\u00020\u000eH'¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fz8;", "", "", "ssoid", "", "planId", "owner", "docId", "category", "", "state", "ignoreState", "delete", "", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthReviewPlan;", "e", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "list", "b", "(Ljava/util/List;)Ljava/util/List;", "", "plan", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthReviewPlan;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface fz8 {
    static /* synthetic */ List d(fz8 fz8Var, String str, Long l, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryPlanByCondition");
        }
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        if ((i & 128) != 0) {
            num3 = null;
        }
        return fz8Var.e(str, l, str2, str3, str4, num, num2, num3);
    }

    @Update
    int a(@NotNull DBHealthReviewPlan... plan);

    @Insert(onConflict = 1)
    @Nullable
    List<Long> b(@NotNull List<DBHealthReviewPlan> list);

    @Query("select MAX(modified_timestamp) from DBHealthReviewPlan where ssoid = :ssoid ")
    long c(@NotNull String ssoid);

    @Query("\n        SELECT * FROM DBHealthReviewPlan\n    WHERE ssoid = :ssoid \n    AND (:planId IS NULL OR plan_id = :planId) \n    AND (:owner IS NULL OR owner = :owner) \n    AND (:docId IS NULL OR doc_id = :docId) \n    AND (:category IS NULL OR category = :category) \n    AND (:state IS NULL OR state = :state) \n    AND (:ignoreState IS NULL OR ignore_state = :ignoreState) \n    AND (:delete IS NULL OR deleted = :delete)\n    ORDER BY review_time  ASC, modified_timestamp DESC")
    @Nullable
    List<DBHealthReviewPlan> e(@NotNull String ssoid, @Nullable Long planId, @Nullable String owner, @Nullable String docId, @Nullable String category, @Nullable Integer state, @Nullable Integer ignoreState, @Nullable Integer delete);
}
