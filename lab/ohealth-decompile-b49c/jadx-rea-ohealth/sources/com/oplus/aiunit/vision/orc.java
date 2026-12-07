package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.upload.net.control.HttpsURLConnectionNetworkControl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/orc;", "", "<init>", "()V", "", "appId", "Lcom/oplus/aiunit/vision/drn;", "trackRequest", "Lcom/oplus/aiunit/vision/sx9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLcom/oplus/aiunit/vision/drn;)Lcom/oplus/aiunit/vision/sx9;", "", "Z", "isSupportOkhttp", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class orc {
    public static final orc b = new orc();

    /* renamed from: a, reason: from kotlin metadata */
    public static boolean isSupportOkhttp = true;

    @NotNull
    public final sx9 a(long appId, @NotNull TrackRequest trackRequest) {
        Intrinsics.checkParameterIsNotNull(trackRequest, "trackRequest");
        return isSupportOkhttp ? new ted(appId, trackRequest) : new HttpsURLConnectionNetworkControl(appId, trackRequest);
    }
}
