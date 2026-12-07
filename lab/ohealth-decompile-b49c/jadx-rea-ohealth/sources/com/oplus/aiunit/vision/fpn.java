package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/fpn;", "", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "appConfig", "", "c", "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;)V", "d", "", "appId", "e", "(J)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;", "appIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;)V", "", "b", "()[Ljava/lang/Long;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface fpn {
    void a(@NotNull AppIds appIds);

    @Nullable
    Long[] b();

    void c(@NotNull AppConfig appConfig);

    void d(@NotNull AppConfig appConfig);

    @Nullable
    AppConfig e(long appId);
}
