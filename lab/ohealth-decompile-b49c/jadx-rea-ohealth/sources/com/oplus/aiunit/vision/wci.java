package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.Ac3Util;
import com.heytap.accessory.BaseMessage;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareApiException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"", StravaActivity.ERROR, "", "fallback", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/String;", "", "", "Ljava/util/Set;", "GLOBAL_INTERCEPT_ERROR_CODES", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wci {

    @NotNull
    public static final Set<Integer> a;

    static {
        Integer numValueOf = Integer.valueOf(BaseMessage.ERROR_PEER_AGENT_UNREACHABLE);
        Integer numValueOf2 = Integer.valueOf(BaseMessage.ERROR_PEER_AGENT_NO_RESPONSE);
        Integer numValueOf3 = Integer.valueOf(BaseMessage.ERROR_LOCAL_PEER_AGENT_NOT_SUPPORTED);
        a = SetsKt.setOf((Object[]) new Integer[]{10000, 10101, numValueOf, numValueOf2, numValueOf3, Integer.valueOf(BaseMessage.ERROR_PEER_AGENT_NOT_SUPPORTED), numValueOf3, 22300, Integer.valueOf(Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND), 80001, 80002});
    }

    @NotNull
    public static final String a(@NotNull Throwable error, @NotNull String fallback) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ShareApiException shareApiException = error instanceof ShareApiException ? (ShareApiException) error : null;
        if (shareApiException != null && shareApiException.getErrorCode() != 0 && !a.contains(Integer.valueOf(shareApiException.getErrorCode()))) {
            String serverMessage = shareApiException.getServerMessage();
            String string = serverMessage != null ? StringsKt.trim((CharSequence) serverMessage).toString() : null;
            if (string != null && string.length() != 0) {
                return string;
            }
        }
        return fallback;
    }
}
