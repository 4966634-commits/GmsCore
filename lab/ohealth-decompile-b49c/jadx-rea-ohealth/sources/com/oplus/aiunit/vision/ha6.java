package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sports.recommend.bean.DisabledCountriesCache;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ha6;", "", "", "accountCountry", "Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", StravaActivity.READ_SCOPE, "(Ljava/lang/String;)Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", "cache", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface ha6 {
    void a(@NotNull String accountCountry, @NotNull DisabledCountriesCache cache);

    @Nullable
    DisabledCountriesCache read(@NotNull String accountCountry);
}
