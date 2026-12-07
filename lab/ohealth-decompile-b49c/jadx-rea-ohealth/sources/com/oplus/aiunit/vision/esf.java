package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.HealthStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "requestScope", "currentScope", "presentationScope", "", "isAuto", "", "healthTimestamp", "resultTimestamp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Integer;)Z", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "renderedHealthData", "latestHealthData", "b", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Lcom/heytap/sports/recommend/bean/HealthStatus;)Z", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class esf {
    public static final boolean a(@NotNull String requestScope, @NotNull String currentScope, @Nullable String str, boolean z, int i, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(requestScope, "requestScope");
        Intrinsics.checkNotNullParameter(currentScope, "currentScope");
        return Intrinsics.areEqual(requestScope, currentScope) && Intrinsics.areEqual(requestScope, str) && !z && i > 0 && num != null && num.intValue() == i;
    }

    public static final boolean b(@NotNull HealthStatus renderedHealthData, @NotNull HealthStatus latestHealthData) {
        Intrinsics.checkNotNullParameter(renderedHealthData, "renderedHealthData");
        Intrinsics.checkNotNullParameter(latestHealthData, "latestHealthData");
        return !Intrinsics.areEqual(renderedHealthData, latestHealthData);
    }
}
