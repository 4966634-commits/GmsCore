package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/vfa;", "Lcom/oplus/aiunit/vision/v71;", "<init>", "()V", "Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "c", "()Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "Lcom/oplus/aiunit/vision/x93;", "clinic", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x93;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vfa extends v71 {
    @Override // com.oplus.aiunit.vision.g9d
    public void a(@NotNull x93 clinic) {
        Intrinsics.checkNotNullParameter(clinic, "clinic");
        Events$WConnectEvent event = getEvent();
        if (event == null) {
            clinic.next();
            return;
        }
        String message = event.getMessage();
        Intrinsics.checkNotNull(message);
        if (StringsKt.startsWith$default(message, "lowLevel dis", false, 2, (Object) null)) {
            clinic.next();
            return;
        }
        if (StringsKt.startsWith$default(message, "be disconnected", false, 2, (Object) null)) {
            clinic.i("Y.-1.-1", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_keep_near));
            return;
        }
        if (StringsKt.startsWith$default(message, "bt cancel", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) message, (CharSequence) "not bond", false, 2, (Object) null)) {
            clinic.i("CANCEL.-1.-1", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_submit_bugreport));
            return;
        }
        e9d e9dVar = e9d.a;
        List<ServiceProfile> listEmptyList = e9dVar.B().get(1);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<ServiceProfile> listEmptyList2 = e9dVar.B().get(0);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        r6p.d("OWDoctor", "BB15 Profiles: " + listEmptyList.size());
        r6p.d("OWDoctor", "AA15 Profiles: " + listEmptyList.size());
        int size = listEmptyList.size();
        if (1 <= size && size < 4) {
            clinic.i("OAF." + listEmptyList.size() + "." + listEmptyList2.size(), w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_phone));
            return;
        }
        if (StringsKt.startsWith$default(message, "Get Runmode Time Out", false, 2, (Object) null)) {
            clinic.i("Y.01.35", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_watch));
            return;
        }
        String REASON_DEVICEINFO = j07.e;
        Intrinsics.checkNotNullExpressionValue(REASON_DEVICEINFO, "REASON_DEVICEINFO");
        if (StringsKt.startsWith$default(message, REASON_DEVICEINFO, false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) message, (CharSequence) "ssoid or userInfo error", false, 2, (Object) null)) {
                clinic.i("Y.01.07", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_re_login));
                return;
            } else {
                clinic.i("Y.01.07", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_restart_watch));
                return;
            }
        }
        if (StringsKt.contains$default((CharSequence) message, (CharSequence) "ssoid not equals", false, 2, (Object) null)) {
            clinic.i(message, w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_reset_watch));
            return;
        }
        if (!StringsKt.startsWith$default(message, "pairmanager pair faile", false, 2, (Object) null)) {
            clinic.i(message, w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_submit_bugreport));
        } else if (StringsKt.contains$default((CharSequence) message, (CharSequence) "getSignByDevice error", false, 2, (Object) null)) {
            clinic.i("Y.01.99", w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_sugg_reset_watch));
        } else {
            clinic.i(message, w0h.j(com.heytap.health.device_settings.impl.R$string.device_settings_doctor_submit_bugreport));
        }
    }

    @Override // com.oplus.aiunit.vision.v71
    @NotNull
    public Events$OWStep c() {
        return Events$OWStep.INTERRUPTED;
    }
}
