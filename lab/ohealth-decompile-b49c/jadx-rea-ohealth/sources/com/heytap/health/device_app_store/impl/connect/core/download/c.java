package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/c;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusInfo;", "activeAppStatusInfo", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusInfo;)Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    @JvmStatic
    @NotNull
    public static final b a(@NotNull WatchAppProto$ActiveAppStatusInfo activeAppStatusInfo) {
        Intrinsics.checkNotNullParameter(activeAppStatusInfo, "activeAppStatusInfo");
        int activeStatus = activeAppStatusInfo.getActiveStatus();
        switch (activeStatus) {
            case 20:
            case 22:
                return new b.Downloading(0.0f);
            case 21:
                return b.c.a;
            case 23:
                return new b.a("");
            default:
                switch (activeStatus) {
                    case 30:
                        return b.g.a;
                    case 31:
                        int reason = activeAppStatusInfo.getReason();
                        if (reason == 207 || reason == 208) {
                            return b.c.a;
                        }
                        return new b.InstallFail("install fail " + reason);
                    case 32:
                        return b.e.a;
                    default:
                        return b.h.a;
                }
        }
    }
}
