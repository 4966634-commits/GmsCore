package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.dm.DMProto$ActionData;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\u0007\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"", "", "c", "(I)Z", "g", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "f", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "b", "e", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.STREAMING_FORMAT_HLS, "device_manager_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class f5c {
    public static final boolean a(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        return c(messageEvent.getServiceId()) && messageEvent.getCommandId() == 35;
    }

    public static final boolean b(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        if (c(messageEvent.getServiceId())) {
            return messageEvent.getCommandId() == 8 || messageEvent.getCommandId() == 147;
        }
        return false;
    }

    public static final boolean c(int i) {
        return i == 1;
    }

    public static final boolean d(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        return c(messageEvent.getServiceId()) && messageEvent.getCommandId() == 104;
    }

    public static final boolean e(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        return c(messageEvent.getServiceId()) && messageEvent.getCommandId() == 126 && DMProto$ActionData.parseFrom(messageEvent.getData()).getAction() == 0;
    }

    public static final boolean f(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        if (g(messageEvent.getServiceId())) {
            return 12 == messageEvent.getCommandId() || 11 == messageEvent.getCommandId();
        }
        return false;
    }

    public static final boolean g(int i) {
        return i == 11;
    }

    public static final boolean h(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        return c(messageEvent.getServiceId()) && messageEvent.getCommandId() == 138;
    }

    public static final boolean i(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        return c(messageEvent.getServiceId()) && messageEvent.getCommandId() == 133;
    }
}
