package com.heytap.health.watch.notification.impl.apiprovider;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watch.notification.INotificationAidl;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.INotificationDataCallback;
import com.heytap.health.watch.notification.INotificationECDHCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.impl.apiprovider.NotificationTransportApisImpl$iBinder$1;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.heytap.health.watch.notification.impl.whitelist.a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mwc;
import com.oplus.aiunit.vision.mxc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000M\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006 "}, d2 = {"com/heytap/health/watch/notification/impl/apiprovider/NotificationTransportApisImpl$iBinder$1", "Lcom/heytap/health/watch/notification/INotificationAidl$Stub;", "setSwitchStatusWithSync", "", "packageName", "", "status", "", "callback", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback;", "setSwitchStatus", "getSwitch", "Lcom/heytap/health/watch/notification/INotificationDataCallback;", "getAllSwitches", "pushFakeNotification", "pushData", "skipUnzip", "pushNotification", "notification", "Landroid/service/notification/StatusBarNotification;", "negotiate", CmcdConfiguration.KEY_SESSION_ID, "", CmcdConfiguration.KEY_CONTENT_ID, Constants.EXTRA_UUID, "Lcom/heytap/health/watch/notification/INotificationECDHCallback;", "saveCloudSecret", "key", "syncData", "data", "Landroid/os/Bundle;", "dismissFluidByPackage", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationTransportApisImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationTransportApisImpl.kt\ncom/heytap/health/watch/notification/impl/apiprovider/NotificationTransportApisImpl$iBinder$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1634#2,3:162\n774#2:165\n865#2,2:166\n*S KotlinDebug\n*F\n+ 1 NotificationTransportApisImpl.kt\ncom/heytap/health/watch/notification/impl/apiprovider/NotificationTransportApisImpl$iBinder$1\n*L\n92#1:162,3\n99#1:165\n99#1:166,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationTransportApisImpl$iBinder$1 extends INotificationAidl.Stub {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissFluidByPackage$lambda$11(String str) {
        NotificationModule.a.k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAllSwitches$lambda$7(INotificationDataCallback iNotificationDataCallback) throws RemoteException {
        HashSet hashSet;
        List<NotificationRoomBean> listS = a.a.s();
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = jf8.a().getApplicationContext().getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            hashSet = new HashSet();
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                hashSet.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
        } catch (Exception unused) {
            hashSet = null;
        }
        if (hashSet != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listS) {
                NotificationRoomBean notificationRoomBean = (NotificationRoomBean) obj;
                if (notificationRoomBean.getViewType() == 0 && !Intrinsics.areEqual(notificationRoomBean.getPackageName(), "com.android.mms") && !hashSet.contains(notificationRoomBean.getPackageName())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                a.a.c(arrayList);
                listS.removeAll(arrayList);
                f2b.c("NTF_TransportApisImpl", "removed : " + arrayList);
                f2b.o("NTF_TransportApisImpl", "getAllSwitches: removed " + arrayList.size() + " uninstalled apps");
            }
        }
        iNotificationDataCallback.onResult(listS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSwitch$lambda$3(String str, INotificationDataCallback iNotificationDataCallback) throws RemoteException {
        NotificationRoomBean notificationRoomBeanR = a.a.r(str);
        if (notificationRoomBeanR == null) {
            iNotificationDataCallback.onResult(new ArrayList<>());
            Unit unit = Unit.INSTANCE;
        }
        if (notificationRoomBeanR != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(notificationRoomBeanR);
            iNotificationDataCallback.onResult(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSwitchStatus$lambda$1(String str, boolean z, INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
        int iX = a.a.x(str, z);
        if (iX > 0 && !z) {
            mxc.a.E(str);
        }
        if (iNotificationBooleanCallback != null) {
            iNotificationBooleanCallback.onResult(iX > 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSwitchStatusWithSync$lambda$0(String str, boolean z, INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
        int iA = a.a.A(str, z);
        if (iA > 0 && !z) {
            mxc.a.E(str);
        }
        iNotificationBooleanCallback.onResult(iA > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncData$lambda$10(Bundle bundle) {
        if (bundle != null) {
            if (bundle.getBoolean("SYNC_PERMISSION", false)) {
                f2b.o("NTF_TransportApisImpl", "syncData: SYNC_PERMISSION");
                if (mwc.a(lo4.managerApi.getCurrActiveMac()).O0()) {
                    a.a.w();
                }
            }
            if (bundle.getBoolean("RE_SYNC", false)) {
                f2b.o("NTF_TransportApisImpl", "syncData: RE_SYNC");
                a.a.t();
            }
        }
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void dismissFluidByPackage(final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.y0d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationTransportApisImpl$iBinder$1.dismissFluidByPackage$lambda$11(packageName);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void getAllSwitches(final INotificationDataCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.w0d
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                NotificationTransportApisImpl$iBinder$1.getAllSwitches$lambda$7(callback);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void getSwitch(final String packageName, final INotificationDataCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.t0d
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                NotificationTransportApisImpl$iBinder$1.getSwitch$lambda$3(packageName, callback);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void negotiate(final int sid, final int cid, final String uuid, final INotificationECDHCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.v0d
            @Override // java.lang.Runnable
            public final void run() {
                hn6.a(sid, cid, uuid, callback);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void pushFakeNotification(String pushData, boolean skipUnzip) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void pushNotification(StatusBarNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void saveCloudSecret(String uuid, String key) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void setSwitchStatus(final String packageName, final boolean status, final INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.x0d
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                NotificationTransportApisImpl$iBinder$1.setSwitchStatus$lambda$1(packageName, status, callback);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void setSwitchStatusWithSync(final String packageName, final boolean status, final INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.z0d
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                NotificationTransportApisImpl$iBinder$1.setSwitchStatusWithSync$lambda$0(packageName, status, callback);
            }
        });
    }

    @Override // com.heytap.health.watch.notification.INotificationAidl
    public void syncData(final Bundle data) {
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.u0d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationTransportApisImpl$iBinder$1.syncData$lambda$10(data);
            }
        });
    }
}
