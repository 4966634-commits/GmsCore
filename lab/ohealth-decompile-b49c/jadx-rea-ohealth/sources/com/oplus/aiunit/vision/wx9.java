package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.taphttp.core.HeyCenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/taphttp/core/HeyCenter;", "", "userAgent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/taphttp/core/HeyCenter;Ljava/lang/String;)V", "common_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class wx9 {

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/aiunit/vision/wx9$a", "Lcom/oplus/aiunit/vision/vx9;", "common_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements vx9 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }
    }

    public static final void a(@NotNull HeyCenter setDefaultUserAgent, @NotNull String userAgent) {
        Intrinsics.checkNotNullParameter(setDefaultUserAgent, "$this$setDefaultUserAgent");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        setDefaultUserAgent.l(vx9.class, new a(userAgent));
    }
}
