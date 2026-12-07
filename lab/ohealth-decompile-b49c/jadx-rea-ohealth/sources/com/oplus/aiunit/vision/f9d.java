package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.owconnect.diagnosis.Events$OWConnection;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\u0011\u0010\n\u001a\u00020\u0004*\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0004*\u00020\t¢\u0006\u0004\b\f\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\u0004*\u00020\t¢\u0006\u0004\b\r\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\t¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\t¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;)Ljava/lang/String;", "", "c", "(Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;)Z", "g", "e", "Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "b", "(Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;)Z", "d", "f", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "oafhost_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOWData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OWData.kt\ncom/heytap/health/owconnect/OWDataKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* loaded from: classes10.dex */
public final class f9d {
    @NotNull
    public static final String a(@NotNull Events$OWConnection events$OWConnection) {
        Intrinsics.checkNotNullParameter(events$OWConnection, "<this>");
        if (events$OWConnection.getEventsList().isEmpty()) {
            return "no data";
        }
        List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Events$WConnectEvent events$WConnectEvent = (Events$WConnectEvent) CollectionsKt.last((List) eventsList);
        if (events$WConnectEvent.getStep() == Events$OWStep.INTERRUPTED) {
            return StringsKt.take(events$WConnectEvent.getStep() + "->" + events$WConnectEvent.getMessage(), 60);
        }
        return StringsKt.take(events$WConnectEvent.getStep() + "->" + events$WConnectEvent.getCode(), 60);
    }

    public static final boolean b(@NotNull Events$OWConnection events$OWConnection) {
        Intrinsics.checkNotNullParameter(events$OWConnection, "<this>");
        if (events$OWConnection.getEventsList().isEmpty()) {
            return false;
        }
        List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Object objLast = CollectionsKt.last((List<? extends Object>) eventsList);
        Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
        return c((Events$WConnectEvent) objLast);
    }

    public static final boolean c(@NotNull Events$WConnectEvent events$WConnectEvent) {
        Intrinsics.checkNotNullParameter(events$WConnectEvent, "<this>");
        return (g(events$WConnectEvent) || e(events$WConnectEvent)) ? false : true;
    }

    public static final boolean d(@NotNull Events$OWConnection events$OWConnection) {
        Object next;
        Intrinsics.checkNotNullParameter(events$OWConnection, "<this>");
        List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Iterator<T> it = eventsList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Events$WConnectEvent) next).getStep() == Events$OWStep.HFP) {
                break;
            }
        }
        Events$WConnectEvent events$WConnectEvent = (Events$WConnectEvent) next;
        return events$WConnectEvent != null && events$WConnectEvent.getConnect();
    }

    public static final boolean e(@NotNull Events$WConnectEvent events$WConnectEvent) {
        Intrinsics.checkNotNullParameter(events$WConnectEvent, "<this>");
        if (events$WConnectEvent.getStep() != Events$OWStep.INTERRUPTED) {
            return (events$WConnectEvent.getStep() == Events$OWStep.BB15 || events$WConnectEvent.getStep() == Events$OWStep.AA15 || events$WConnectEvent.getStep() == Events$OWStep.KSC) && !events$WConnectEvent.getConnect();
        }
        return true;
    }

    public static final boolean f(@NotNull Events$OWConnection events$OWConnection) {
        Intrinsics.checkNotNullParameter(events$OWConnection, "<this>");
        if (events$OWConnection.getEventsList().isEmpty()) {
            return false;
        }
        List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Object objLast = CollectionsKt.last((List<? extends Object>) eventsList);
        Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
        return g((Events$WConnectEvent) objLast);
    }

    public static final boolean g(@NotNull Events$WConnectEvent events$WConnectEvent) {
        Intrinsics.checkNotNullParameter(events$WConnectEvent, "<this>");
        return events$WConnectEvent.getStep() == Events$OWStep.OWCONNECTED;
    }

    @NotNull
    public static final String h(@NotNull Events$OWConnection events$OWConnection) {
        Intrinsics.checkNotNullParameter(events$OWConnection, "<this>");
        if (events$OWConnection.getEventsList().isEmpty()) {
            return "no data";
        }
        List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        String message = ((Events$WConnectEvent) CollectionsKt.first((List) eventsList)).getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        return StringsKt.take(message, 100);
    }

    @NotNull
    public static final String i(@NotNull Events$WConnectEvent events$WConnectEvent) {
        Intrinsics.checkNotNullParameter(events$WConnectEvent, "<this>");
        String strR = i55.r(Long.valueOf(events$WConnectEvent.getTime() * 1000));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(events$WConnectEvent.getTime() % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return strR + ":" + str + " " + d7b.a(events$WConnectEvent.getMac()) + " -> " + events$WConnectEvent.getStep().name() + " -> code:" + events$WConnectEvent.getCode() + " msg:" + events$WConnectEvent.getMessage();
    }
}
