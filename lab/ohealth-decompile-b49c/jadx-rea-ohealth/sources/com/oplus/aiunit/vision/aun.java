package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.s4c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/aun;", "Lcom/oplus/aiunit/vision/s4c$a;", "Lcom/oplus/aiunit/vision/huc$a;", "", "init", "()V", "Lcom/oplus/aiunit/vision/ao2;", NotificationCompat.CATEGORY_CALL, "", "d", "(Lcom/oplus/aiunit/vision/ao2;)Z", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface aun extends s4c.a, huc.a {
    default boolean d(@NotNull ao2 call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return yc9.MessageApi.d(call.getMac(), call.getMEvent(), call);
    }

    default void init() {
        r6p.b("CallCache", "init addListener");
        yc9.MessageApi.f(this);
        yc9.NodeApi.d(this);
    }
}
