package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J/\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yig;", "", "", "uniqueFlag", "", "pageSize", TypedValues.CycleType.S_WAVE_OFFSET, "", "Lcom/oplus/aiunit/vision/gjg;", "e", "(Ljava/lang/String;II)Ljava/util/List;", "", "fileId", "c", "(Ljava/lang/String;J)Lcom/oplus/aiunit/vision/gjg;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/gjg;)V", "delete", "(Ljava/lang/String;)V", "b", "(Ljava/lang/String;J)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface yig {
    @Insert(onConflict = 1)
    void a(@NotNull RecordFileDbBean record);

    @Query("DELETE FROM RecordFileDbBean WHERE unique_flag = :uniqueFlag AND file_Id =:fileId")
    void b(@NotNull String uniqueFlag, long fileId);

    @Query("SELECT * FROM RecordFileDbBean WHERE  unique_flag=:uniqueFlag AND file_Id =:fileId")
    @Nullable
    RecordFileDbBean c(@NotNull String uniqueFlag, long fileId);

    @Query("DELETE FROM RecordFileDbBean WHERE unique_flag = :uniqueFlag")
    void delete(@NotNull String uniqueFlag);

    @Query("SELECT * FROM RecordFileDbBean WHERE  unique_flag=:uniqueFlag ORDER BY rowid DESC LIMIT :pageSize OFFSET :offset ")
    @Nullable
    List<RecordFileDbBean> e(@NotNull String uniqueFlag, int pageSize, int offset);
}
