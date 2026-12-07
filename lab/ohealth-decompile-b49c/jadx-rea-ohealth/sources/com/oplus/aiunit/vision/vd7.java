package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.facekit.api.logging.FaceKitLogLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/vd7;", "", "Lcom/heytap/facekit/api/logging/FaceKitLogLevel;", DBPhysicalMentalAchievement.LEVEL, "", "tag", "message", "throwable", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/api/logging/FaceKitLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface vd7 {
    void a(@NotNull FaceKitLogLevel level, @NotNull String tag, @NotNull String message, @Nullable String throwable);
}
