package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/y4i;", "", "<init>", "()V", "", "b", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "Ljava/lang/String;", "sessionId", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class y4i {

    /* renamed from: a, reason: from kotlin metadata */
    public static String sessionId;
    public static final y4i b = new y4i();

    @NotNull
    public final String a() {
        String str = sessionId;
        if (str != null) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        sessionId = string;
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toStri…pply { sessionId = this }");
        return string;
    }

    public final void b() {
        Logger.b(upn.b(), "SessionIdHelper", "updateSessionId", null, null, 12, null);
        sessionId = UUID.randomUUID().toString();
    }
}
