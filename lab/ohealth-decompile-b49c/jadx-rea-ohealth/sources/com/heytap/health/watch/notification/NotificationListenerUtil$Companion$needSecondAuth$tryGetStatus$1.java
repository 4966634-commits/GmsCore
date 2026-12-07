package com.heytap.health.watch.notification;

import android.content.Context;
import android.os.Handler;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback$Stub;", "onResult", "", "result", "", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1 extends INotificationBooleanCallback.Stub {
    final /* synthetic */ Function1<Boolean, Unit> $code;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ int $retryCount;
    final /* synthetic */ long $retryDelayMs;

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1(Function1<? super Boolean, Unit> function1, int i, int i2, Handler handler, long j) {
        this.$code = function1;
        this.$retryCount = i;
        this.$maxRetries = i2;
        this.$handler = handler;
        this.$retryDelayMs = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResult$lambda$1(int i, Function1 function1, int i2, Handler handler, long j) {
        int i3 = i + 1;
        f2b.o("NTF_NotificationListenerUtil", "needSecondAuth: retry=" + i3);
        Unit unit = Unit.INSTANCE;
        NotificationListenerUtil.Companion.j(function1, i2, handler, j, i3);
    }

    @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
    public void onResult(boolean result) {
        if (result) {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            if (companion.f(contextA, "com.heytap.health.watch.commonnotification.HeytapNotificationListenerService")) {
                this.$code.invoke(Boolean.FALSE);
                return;
            } else {
                this.$code.invoke(Boolean.TRUE);
                return;
            }
        }
        final int i = this.$retryCount;
        final int i2 = this.$maxRetries;
        if (i >= i2) {
            this.$code.invoke(Boolean.FALSE);
            return;
        }
        final Handler handler = this.$handler;
        final Function1<Boolean, Unit> function1 = this.$code;
        final long j = this.$retryDelayMs;
        handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.syc
            @Override // java.lang.Runnable
            public final void run() {
                NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1.onResult$lambda$1(i, function1, i2, handler, j);
            }
        }, this.$retryDelayMs);
    }
}
