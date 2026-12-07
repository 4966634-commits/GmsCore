package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.h2h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/h2h;", "rspType", "Lcom/oplus/aiunit/vision/j5c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Ljava/lang/String;Lcom/oplus/aiunit/vision/h2h;)Lcom/oplus/aiunit/vision/j5c;", "b", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Ljava/lang/String;)Lcom/oplus/aiunit/vision/j5c;", "lib_heytapconnect_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class k5c {
    @NotNull
    public static final j5c a(@NotNull MessageEvent messageEvent, @NotNull String mac, @NotNull h2h rspType) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        if (rspType instanceof h2h.c) {
            return new j5c(mac, messageEvent.getServiceId(), messageEvent.getCommandId());
        }
        if (rspType instanceof h2h.a) {
            return new j5c(mac, messageEvent.getServiceId(), ((h2h.a) rspType).getRspCid());
        }
        if (!(rspType instanceof h2h.b)) {
            throw new NoWhenBranchMatchedException();
        }
        h2h.b bVar = (h2h.b) rspType;
        return new j5c(mac, bVar.getRspSid(), bVar.getRspCid());
    }

    @NotNull
    public static final j5c b(@NotNull MessageEvent messageEvent, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(messageEvent, "<this>");
        Intrinsics.checkNotNullParameter(mac, "mac");
        return new j5c(mac, messageEvent.getServiceId(), messageEvent.getCommandId());
    }
}
