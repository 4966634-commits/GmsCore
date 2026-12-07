package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", NotificationCompat.CATEGORY_EVENT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;)Ljava/lang/String;", "device_settings_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class h9d {
    @NotNull
    public static final String a(@NotNull Events$WConnectEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event.getCode() == -2106 ? w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_5_restart_phone) : w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_watch);
    }
}
