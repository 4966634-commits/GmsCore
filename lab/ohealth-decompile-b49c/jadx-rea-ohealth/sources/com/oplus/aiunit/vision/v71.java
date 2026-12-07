package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/v71;", "Lcom/oplus/aiunit/vision/xb1;", "<init>", "()V", "Lcom/oplus/aiunit/vision/x93;", "clinic", "", "b", "(Lcom/oplus/aiunit/vision/x93;)Z", "Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "c", "()Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "d", "()Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "setEvent", "(Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;)V", NotificationCompat.CATEGORY_EVENT, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOWDoctors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OWDoctors.kt\ncom/heytap/health/doctor/doctors/BaseEventDoctor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
/* loaded from: classes10.dex */
public abstract class v71 extends xb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Events$WConnectEvent event;

    @Override // com.oplus.aiunit.vision.g9d
    public boolean b(@NotNull x93 clinic) {
        Object next;
        Intrinsics.checkNotNullParameter(clinic, "clinic");
        List<Events$WConnectEvent> eventsList = clinic.m().a().getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Iterator<T> it = eventsList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Events$WConnectEvent) next).getStep() == c()) {
                break;
            }
        }
        Events$WConnectEvent events$WConnectEvent = (Events$WConnectEvent) next;
        this.event = events$WConnectEvent;
        r6p.d("OWDoctor", "BaseEventDoctor-> " + this + " event -> " + (events$WConnectEvent != null ? f9d.i(events$WConnectEvent) : null));
        Events$WConnectEvent events$WConnectEvent2 = this.event;
        boolean z = false;
        if (events$WConnectEvent2 != null && events$WConnectEvent2.getConnect()) {
            z = true;
        }
        return !z;
    }

    @NotNull
    public abstract Events$OWStep c();

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Events$WConnectEvent getEvent() {
        return this.event;
    }
}
