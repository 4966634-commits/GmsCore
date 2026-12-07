package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$InstallCheckRequest;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$InstallCheckResult;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/ica;", "Lcom/oplus/aiunit/vision/i7;", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$InstallCheckResult;", "", "size", "Lcom/oplus/aiunit/vision/ft9;", "response", "<init>", "(ILcom/oplus/aiunit/vision/ft9;)V", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$AppCommandMsg;", "message", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$AppCommandMsg;)Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$InstallCheckResult;", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$MsgBody;", "getMsgRequestBody", "()Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$MsgBody;", "I", "b", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ica extends i7<WatchAppProto$InstallCheckResult> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ica(int i, @NotNull ft9<WatchAppProto$InstallCheckResult> response) {
        super(10, response);
        Intrinsics.checkNotNullParameter(response, "response");
        this.size = i;
    }

    @Override // com.oplus.aiunit.vision.i7
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WatchAppProto$InstallCheckResult getWatchAppProtoType(@NotNull WatchAppProto$AppCommandMsg message) {
        Intrinsics.checkNotNullParameter(message, "message");
        WatchAppProto$InstallCheckResult checkResult = message.getBody().getCheckResult();
        Intrinsics.checkNotNullExpressionValue(checkResult, "getCheckResult(...)");
        return checkResult;
    }

    @Override // com.oplus.aiunit.vision.i7
    @NotNull
    public WatchAppProto$MsgBody getMsgRequestBody() {
        WatchAppProto$MsgBody watchAppProto$MsgBodyBuild = WatchAppProto$MsgBody.newBuilder().setCheckRequest(WatchAppProto$InstallCheckRequest.newBuilder().setFileSize(this.size).build()).build();
        Intrinsics.checkNotNullExpressionValue(watchAppProto$MsgBodyBuild, "build(...)");
        return watchAppProto$MsgBodyBuild;
    }
}
