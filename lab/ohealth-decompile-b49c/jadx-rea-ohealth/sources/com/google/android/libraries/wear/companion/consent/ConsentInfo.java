package com.google.android.libraries.wear.companion.consent;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\u00078&X§\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/consent/ConsentInfo;", "", "peerId", "", "getPeerId", "()Ljava/lang/String;", "loggingAccepted", "", "getLoggingAccepted", "()Z", "locationAccepted", "getLocationAccepted", "cloudSyncAccepted", "getCloudSyncAccepted$annotations", "()V", "getCloudSyncAccepted", "java.com.google.android.libraries.wear.companion.consent_consent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ConsentInfo {
    @Deprecated(message = "Use CloudSyncApi.isEnabled instead to observe state of cloud sync. Will be removed in SDK 7.0")
    static /* synthetic */ void getCloudSyncAccepted$annotations() {
    }

    boolean getCloudSyncAccepted();

    boolean getLocationAccepted();

    boolean getLoggingAccepted();

    String getPeerId();
}
