package com.google.android.libraries.wear.companion.remoteevent;

import androidx.core.app.NotificationCompat;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventRequest;", "", "sourceNodeId", "", "getSourceNodeId", "()Ljava/lang/String;", "eventId", "getEventId", NotificationCompat.CATEGORY_EVENT, "Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEvent;", "getEvent", "()Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEvent;", "handler", "Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventHandler;", "getHandler", "()Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventHandler;", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface RemoteEventRequest {
    /* renamed from: getEvent */
    RemoteEvent getZzc();

    /* renamed from: getEventId */
    String getZzb();

    /* renamed from: getHandler */
    RemoteEventHandler getZzd();

    /* renamed from: getSourceNodeId */
    String getZza();
}
