package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.data.AIConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/cp5;", "", "", "onStart", "()V", "Lcom/oplus/aiunit/core/data/AIConfig;", DBTableConstants.BreathRateTable.CONFIG, "e", "(Lcom/oplus/aiunit/core/data/AIConfig;)V", "", NotificationCompat.CATEGORY_ERROR, "", NotificationCompat.CATEGORY_MESSAGE, "f", "(Lcom/oplus/aiunit/core/data/AIConfig;ILjava/lang/String;)V", "detectName", "c", "(Ljava/lang/String;ILjava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "d", "(Ljava/lang/String;)V", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface cp5 {
    void c(@NotNull String detectName, int err, @Nullable String msg);

    void d(@NotNull String detectName);

    void e(@NotNull AIConfig config);

    void f(@NotNull AIConfig config, int err, @Nullable String msg);

    void h(@NotNull AIConfig config);

    void onStart();
}
