package com.oplus.aiunit.vision;

import com.heytap.health.owconnect.diagnosis.Events$OWConnection;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/l07;", "", "<init>", "()V", "Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "owConnection", "", "d", "(Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;)V", "Ljava/io/PrintWriter;", "writer", "", "", "args", "b", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "", "Ljava/util/List;", "recent10OWConnections", "Ljava/util/concurrent/ThreadPoolExecutor;", "kotlin.jvm.PlatformType", "c", "Ljava/util/concurrent/ThreadPoolExecutor;", "singleThread", "", "J", "()J", "startTime", "e", "Ljava/lang/String;", "transportCrashMsg", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventRepo.kt\ncom/heytap/health/owconnect/EventRepo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1878#2,2:82\n1869#2,2:84\n1880#2:86\n1869#2,2:87\n1878#2,2:89\n1869#2,2:91\n1880#2:93\n*S KotlinDebug\n*F\n+ 1 EventRepo.kt\ncom/heytap/health/owconnect/EventRepo\n*L\n72#1:82,2\n74#1:84,2\n72#1:86\n31#1:87,2\n57#1:89,2\n63#1:91,2\n57#1:93\n*E\n"})
/* loaded from: classes10.dex */
public final class l07 {

    @NotNull
    public static final l07 a = new l07();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Events$OWConnection> recent10OWConnections = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    public static final ThreadPoolExecutor singleThread = hw8.f();

    /* renamed from: d, reason: from kotlin metadata */
    public static final long startTime = System.currentTimeMillis();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static String transportCrashMsg = "";

    public static final void e(Events$OWConnection events$OWConnection) {
        try {
            s6p.d("OWDoctor", "owev-> ==========================================================");
            List<Events$WConnectEvent> eventsList = events$OWConnection.getEventsList();
            Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
            for (Events$WConnectEvent events$WConnectEvent : eventsList) {
                Intrinsics.checkNotNull(events$WConnectEvent);
                s6p.d("OWDoctor", "owev-> " + f9d.i(events$WConnectEvent) + "\n");
                if (events$WConnectEvent.getStep() == Events$OWStep.HFP) {
                    events$WConnectEvent.getConnect();
                }
            }
            List<Events$OWConnection> list = recent10OWConnections;
            if (list.size() > 9) {
                list.remove(0);
            }
            list.add(events$OWConnection);
            s6p.d("OWDoctor", "owev-> ========================================================== " + list.size());
            boolean zF = f9d.f(events$OWConnection);
            String strH = f9d.h(events$OWConnection);
            if (zF) {
                return;
            }
            if ((Intrinsics.areEqual(strH, "Auto retry") || Intrinsics.areEqual(strH, "screen on")) && !f9d.d(events$OWConnection)) {
                s6p.a("OWDoctor --> report ignore, " + f9d.a(events$OWConnection));
            }
        } catch (Exception e) {
            s6p.d("OWDoctor", "saveEvent-> " + e.getMessage());
        }
    }

    public final void b(@NotNull PrintWriter writer, @Nullable String[] args) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        int i = 0;
        for (Object obj : recent10OWConnections) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            writer.println("ow events -> ======= recent events " + i + "===================================================");
            List<Events$WConnectEvent> eventsList = ((Events$OWConnection) obj).getEventsList();
            Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
            for (Events$WConnectEvent events$WConnectEvent : eventsList) {
                Intrinsics.checkNotNull(events$WConnectEvent);
                writer.println("ow events-> " + f9d.i(events$WConnectEvent));
            }
            i = i2;
        }
        writer.println("ow events -> ======= recent events ===================================================");
    }

    public final long c() {
        return startTime;
    }

    public final void d(@NotNull final Events$OWConnection owConnection) {
        Intrinsics.checkNotNullParameter(owConnection, "owConnection");
        singleThread.submit(new Runnable() { // from class: com.oplus.aiunit.vision.k07
            @Override // java.lang.Runnable
            public final void run() {
                l07.e(owConnection);
            }
        });
    }
}
