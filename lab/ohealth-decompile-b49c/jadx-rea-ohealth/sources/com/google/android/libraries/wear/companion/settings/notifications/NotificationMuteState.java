package com.google.android.libraries.wear.companion.settings.notifications;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\r\u0082\u0001\u0002\u000f\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationMuteState;", "", "name", "", "getName", "()Ljava/lang/String;", "icon", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "getIcon", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "canMutate", "", "getCanMutate", "()Z", "isMuted", "Lcom/google/android/libraries/wear/companion/settings/notifications/CrossDeviceAppMuteState;", "Lcom/google/android/libraries/wear/companion/settings/notifications/LocalAppMuteState;", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationMuteState {
    boolean getCanMutate();

    RecyclableDrawable getIcon();

    String getName();

    boolean isMuted();
}
