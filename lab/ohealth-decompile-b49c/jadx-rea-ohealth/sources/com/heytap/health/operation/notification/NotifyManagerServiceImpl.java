package com.heytap.health.operation.notification;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.R$string;
import com.heytap.health.core.router.notification.NotificationItemData;
import com.heytap.health.core.router.notification.NotifyType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.operation.notification.NotifyManagerServiceImpl;
import com.heytap.health.operations.router.INotifyManagerService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/operation/NotifyManagerService")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00138\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00138\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\"\u0010#\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/health/operation/notification/NotifyManagerServiceImpl;", "Lcom/heytap/health/operations/router/INotifyManagerService;", "<init>", "()V", "", "f4", "()Z", "J2", "Lcom/heytap/health/core/router/notification/NotificationItemData;", "itemData", "", "D3", "(Lcom/heytap/health/core/router/notification/NotificationItemData;)V", "Landroid/content/Context;", "context", "Lcom/heytap/health/core/router/notification/NotifyType;", "notifyType", "e4", "(Landroid/content/Context;Lcom/heytap/health/core/router/notification/NotifyType;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getSYNC_STATUS_CLOSE", "()Ljava/lang/String;", "SYNC_STATUS_CLOSE", "j", "getSYNC_STATUS_OPEN", "SYNC_STATUS_OPEN", "k", "getSYNC_STATUS_ERROR", "SYNC_STATUS_ERROR", CmcdData.STREAM_TYPE_LIVE, "getChannelId", "setChannelId", "(Ljava/lang/String;)V", "channelId", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NotifyManagerServiceImpl implements INotifyManagerService {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String SYNC_STATUS_CLOSE = "0";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String SYNC_STATUS_OPEN = "1";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String SYNC_STATUS_ERROR = "-100";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String channelId = "new_record_channel_id";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotifyType.values().length];
            try {
                iArr[NotifyType.NOTIFY_ECG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean B3(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.m9();
    }

    @Override // com.heytap.health.operations.router.INotifyManagerService
    @SuppressLint({"MissingPermission"})
    public void D3(@NotNull NotificationItemData itemData) {
        int i;
        boolean zF4;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (b.$EnumSwitchMapping$0[itemData.getNotifyType().ordinal()] == 1) {
            zF4 = f4();
            i = 102908;
        } else {
            i = 102903;
            zF4 = false;
        }
        if (!zF4) {
            f2b.g("NotifyManagerServiceImpl", "There is no notification permission");
            return;
        }
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        e4(contextA, itemData.getNotifyType());
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(jf8.a(), this.channelId).setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(itemData.getTitle()).setContentText(itemData.getContent()).setContentIntent(itemData.getIntent()).setPriority(0).setAutoCancel(true);
        Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(jf8.a());
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        notificationManagerCompatFrom.notify(i, autoCancel.build());
        f2b.o("NotifyReportReceiver", "Notification show");
    }

    public boolean J2() {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        List<UserDeviceInfo> list = boundDeviceInfos;
        boolean z = false;
        if (list == null || list.isEmpty()) {
            f2b.g("NotifyManagerService", "bind devices is null!");
            return false;
        }
        Iterator<UserDeviceInfo> it = boundDeviceInfos.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((Boolean) ur5.d(it.next().getMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.r2d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(NotifyManagerServiceImpl.B3((uv5) obj));
                }
            })).booleanValue()) {
                z = true;
                break;
            }
        }
        f2b.o("NotifyManagerService", "isEcg = " + z);
        return z;
    }

    public final void e4(Context context, NotifyType notifyType) {
        String string = context.getString(R$string.lib_base_notify_channel_recv_data);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (b.$EnumSwitchMapping$0[notifyType.ordinal()] == 1) {
            string = context.getString(R$string.lib_base_notify_channel_recv_ecg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.channelId = "ecg_record_channel_id";
        }
        NotificationChannel notificationChannel = new NotificationChannel(this.channelId, string, 3);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public boolean f4() {
        return J2() && hnh.m("SPNotifyPermanent").h("SPEcgDetailNotify", true);
    }

    @Override // com.heytap.health.operations.router.INotifyManagerService, com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        super.init(context);
    }
}
