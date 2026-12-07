package com.google.android.libraries.wear.companion.optin.cloudsync;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.common.base.Optional;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003H'J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003H'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/optin/cloudsync/CloudSyncApi;", "", "hasOptedIn", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/common/base/Optional;", "", "isEnabled", "requestOptIn", "requestOptOut", "setCloudSyncEnabled", "value", "java.com.google.android.libraries.wear.companion.optin.cloudsync_cloudsync"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CloudSyncApi {
    @Deprecated(message = "Use ConsentsApi instead")
    SingleValueStream<Optional<Boolean>> hasOptedIn();

    SingleValueStream<Optional<Boolean>> isEnabled();

    @Deprecated(message = "Use ConsentsApi instead")
    SingleValueStream<Boolean> requestOptIn();

    @Deprecated(message = "Use ConsentsApi instead")
    SingleValueStream<Boolean> requestOptOut();

    SingleValueStream<Boolean> setCloudSyncEnabled(boolean value);
}
