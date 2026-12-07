package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/ija;", "Lcom/oplus/aiunit/vision/v71;", "<init>", "()V", "Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "c", "()Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "Lcom/oplus/aiunit/vision/x93;", "clinic", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x93;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ija extends v71 {
    @Override // com.oplus.aiunit.vision.g9d
    public void a(@NotNull x93 clinic) {
        Intrinsics.checkNotNullParameter(clinic, "clinic");
        if (ml0.n()) {
            Events$WConnectEvent event = getEvent();
            Intrinsics.checkNotNull(event);
            clinic.i("K." + event.getMessage(), w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_watch));
            return;
        }
        Events$WConnectEvent event2 = getEvent();
        Intrinsics.checkNotNull(event2);
        clinic.i("K." + event2.getCode(), w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_watch));
    }

    @Override // com.oplus.aiunit.vision.v71
    @NotNull
    public Events$OWStep c() {
        return Events$OWStep.KSC;
    }
}
