package com.heytap.health.watch.notification.impl.apiprovider;

import android.os.RemoteException;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.INotificationMainAidl;
import com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"com/heytap/health/watch/notification/impl/apiprovider/NotificationMainApisImpl$iBinder$1", "Lcom/heytap/health/watch/notification/INotificationMainAidl$Stub;", "setAlarm", "", "cancelAlarm", "toggleWearOSNotificationListener", "status", "", "getWearOSNotificationListenerStatus", "callback", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback;", "requestWearOSNotificationListener", "syncWearOSSwitchesStatusToStub", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationMainApisImpl$iBinder$1 extends INotificationMainAidl.Stub {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestWearOSNotificationListener$lambda$1(INotificationBooleanCallback iNotificationBooleanCallback, boolean z) throws RemoteException {
        f2b.o("NTF_MainApisImpl", "[requestOptIn] --> result=" + z);
        if (iNotificationBooleanCallback != null) {
            iNotificationBooleanCallback.onResult(z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toggleWearOSNotificationListener$lambda$0(boolean z, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("NTF_MainApisImpl", "toggleWearOSNotificationListener: target =" + z + ", result=" + it.isSuccess());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void cancelAlarm() {
        f2b.o("NTF_MainApisImpl", "cancelAlarm: main application");
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void getWearOSNotificationListenerStatus(INotificationBooleanCallback callback) throws RemoteException {
        boolean zHasOptedIn = CompanionSdk.INSTANCE.getApiProvider().getNotificationAccessApi().hasOptedIn();
        f2b.o("NTF_MainApisImpl", "getWearOSNotificationListenerStatus: " + zHasOptedIn);
        if (callback != null) {
            callback.onResult(zHasOptedIn);
        }
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void requestWearOSNotificationListener(final INotificationBooleanCallback callback) {
        CompanionSdk.INSTANCE.getApiProvider().getNotificationAccessApi().requestOptIn().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.uyc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationMainApisImpl$iBinder$1.requestWearOSNotificationListener$lambda$1(callback, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void setAlarm() {
        f2b.o("NTF_MainApisImpl", "setAlarm: main application");
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void syncWearOSSwitchesStatusToStub() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(new CoroutineName("NTF_MainApisImpl").plus(Dispatchers.getIO())), null, null, new NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1(null), 3, null);
    }

    @Override // com.heytap.health.watch.notification.INotificationMainAidl
    public void toggleWearOSNotificationListener(final boolean status) {
        CompanionSdk.INSTANCE.getApiProvider().getNotificationSettingsApi().getNotificationListenerModel().toggleNotificationListener(status).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.vyc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationMainApisImpl$iBinder$1.toggleWearOSNotificationListener$lambda$0(status, (SuccessOrFailure) obj);
            }
        });
    }
}
