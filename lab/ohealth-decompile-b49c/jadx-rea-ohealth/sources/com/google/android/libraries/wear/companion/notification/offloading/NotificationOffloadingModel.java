package com.google.android.libraries.wear.companion.notification.offloading;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.common.base.Optional;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\tH'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H'J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/offloading/NotificationOffloadingModel;", "", "isOffloading", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "attachHandler", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/common/base/Optional;", "Lcom/google/android/libraries/wear/companion/notification/offloading/NotificationOffloadingHandler;", "handler", "detachHandler", "refreshActiveNotifications", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "java.com.google.android.libraries.wear.companion.notification.offloading_offloading"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationOffloadingModel {
    SingleValueStream<Optional<NotificationOffloadingHandler>> attachHandler(NotificationOffloadingHandler handler);

    SingleValueStream<Optional<NotificationOffloadingHandler>> detachHandler();

    ValueStream<Boolean> isOffloading();

    SingleValueStream<SuccessOrFailure> refreshActiveNotifications();
}
