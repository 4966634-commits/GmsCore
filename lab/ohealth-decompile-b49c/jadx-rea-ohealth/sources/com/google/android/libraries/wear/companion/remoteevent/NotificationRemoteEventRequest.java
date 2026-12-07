package com.google.android.libraries.wear.companion.remoteevent;

import androidx.core.app.NotificationCompat;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/NotificationRemoteEventRequest;", "Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventRequest;", "sourceNodeId", "", "eventId", NotificationCompat.CATEGORY_EVENT, "Lcom/google/android/libraries/wear/companion/remoteevent/NotificationRemoteEvent;", "handler", "Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventHandler;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/wear/companion/remoteevent/NotificationRemoteEvent;Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventHandler;)V", "getSourceNodeId", "()Ljava/lang/String;", "getEventId", "getEvent", "()Lcom/google/android/libraries/wear/companion/remoteevent/NotificationRemoteEvent;", "getHandler", "()Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventHandler;", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NotificationRemoteEventRequest implements RemoteEventRequest {
    private final String zza;
    private final String zzb;
    private final NotificationRemoteEvent zzc;
    private final RemoteEventHandler zzd;

    public NotificationRemoteEventRequest(String sourceNodeId, String eventId, NotificationRemoteEvent event, RemoteEventHandler remoteEventHandler) {
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(event, "event");
        this.zza = sourceNodeId;
        this.zzb = eventId;
        this.zzc = event;
        this.zzd = remoteEventHandler;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventRequest
    /* renamed from: getEvent, reason: from getter */
    public NotificationRemoteEvent getZzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventRequest
    /* renamed from: getEventId, reason: from getter */
    public String getZzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventRequest
    /* renamed from: getHandler, reason: from getter */
    public RemoteEventHandler getZzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventRequest
    /* renamed from: getSourceNodeId, reason: from getter */
    public String getZza() {
        return this.zza;
    }
}
