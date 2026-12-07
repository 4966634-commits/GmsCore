package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ms9;", "", "Landroid/os/Bundle;", "", "L", "(Landroid/os/Bundle;)J", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface ms9 {
    default long L(@Nullable Bundle bundle) {
        if (bundle == null || !bundle.containsKey("location_Time")) {
            return 0L;
        }
        return RangesKt.coerceAtMost(bundle.getLong("location_Time"), System.currentTimeMillis());
    }
}
