package com.heytap.device.data;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.device.data.DeviceAccountServiceImpl;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.device_data_sync.IDeviceAccountService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.international.BuildConfig;
import com.heytap.health.protocol.dm.DMProto$AccountTicketInfo;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nm;
import com.oplus.aiunit.vision.orf;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oppo.sportwithwatch.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/device_data_sync/DeviceAccountServiceImpl")
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\u0007*\u0001\"\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J7\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/device/data/DeviceAccountServiceImpl;", "Lcom/heytap/health/device_data_sync/IDeviceAccountService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "v2", "(Landroid/content/Context;)V", "w0", "t2", "k4", CmcdData.STREAMING_FORMAT_SS, "", "g0", "()Z", "p0", "init", "l4", "q4", "g4", "r4", "n4", "o4", "", "errorCode", "", "ticket", "userCountry", "appId", "appKey", "p4", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h4", "com/heytap/device/data/DeviceAccountServiceImpl$accountTicketReceiver$1", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/device/data/DeviceAccountServiceImpl$accountTicketReceiver$1;", "accountTicketReceiver", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DeviceAccountServiceImpl implements IDeviceAccountService {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final DeviceAccountServiceImpl$accountTicketReceiver$1 accountTicketReceiver = new BroadcastReceiver() { // from class: com.heytap.device.data.DeviceAccountServiceImpl$accountTicketReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.o("DeviceAccountService", "registerDeviceBindReceiver receive intent=" + intent);
            this.a.t2();
        }
    };

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/device/data/DeviceAccountServiceImpl$a;", "", "<init>", "()V", "", "traceId", "", "e", "(Ljava/lang/String;)V", "d", "()Ljava/lang/String;", "c", "TAG", "Ljava/lang/String;", "SP_NAME_DEVICE_ACCOUNT", "SP_KEY_TRACE_ID", "SP_KEY_PENDING_WATCH_LOGIN_TICKET", "", "NOTIFICATION_ID_WATCH_LOGIN", "I", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.device.data.DeviceAccountServiceImpl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String c() {
            hnh hnhVarM = hnh.m("sp_name_device_account");
            String strT = hnhVarM.t("sp_key_trace_id");
            hnhVarM.H("sp_key_trace_id");
            Intrinsics.checkNotNull(strT);
            return strT;
        }

        public final String d() {
            String strT = hnh.m("sp_name_device_account").t("sp_key_trace_id");
            Intrinsics.checkNotNullExpressionValue(strT, "getString(...)");
            return strT;
        }

        public final void e(@NotNull String traceId) {
            Intrinsics.checkNotNullParameter(traceId, "traceId");
            f2b.o("DeviceAccountService", "updateWatchTraceId, traceId=" + traceId);
            hnh.m("sp_name_device_account").B("sp_key_trace_id", traceId);
        }

        public Companion() {
        }
    }

    public static final void i4(Activity activity, DeviceAccountServiceImpl deviceAccountServiceImpl, nm nmVar) {
        f2b.c("DeviceAccountService", "sendAccountTicketInfo ticketInfo=" + nmVar + ", traceId=" + INSTANCE.d());
        if (nmVar.a == 100000) {
            iin.e(activity.getString(R.string.device_account_login_verify_success));
        } else {
            iin.e(activity.getString(R.string.device_account_login_verify_failed));
        }
        int i = nmVar.a;
        String str = nmVar.b;
        String str2 = str == null ? "" : str;
        String str3 = nmVar.e;
        String str4 = str3 == null ? "" : str3;
        String appId = nmVar.c;
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        String appKey = nmVar.d;
        Intrinsics.checkNotNullExpressionValue(appKey, "appKey");
        deviceAccountServiceImpl.p4(i, str2, str4, appId, appKey);
    }

    public static final void j4(DeviceAccountServiceImpl deviceAccountServiceImpl, nm nmVar) {
        f2b.c("DeviceAccountService", "handleWatchTicketRequest ticketInfo=" + nmVar + ", traceId=" + INSTANCE.d());
        int i = nmVar.a;
        if (i != 100000) {
            deviceAccountServiceImpl.l4();
            return;
        }
        String str = nmVar.b;
        String str2 = str == null ? "" : str;
        String str3 = nmVar.e;
        String str4 = str3 == null ? "" : str3;
        String appId = nmVar.c;
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        String appKey = nmVar.d;
        Intrinsics.checkNotNullExpressionValue(appKey, "appKey");
        deviceAccountServiceImpl.p4(i, str2, str4, appId, appKey);
    }

    public static final void m4(DeviceAccountServiceImpl deviceAccountServiceImpl) {
        deviceAccountServiceImpl.r4();
    }

    public static final void s4(DeviceAccountServiceImpl deviceAccountServiceImpl, DialogInterface dialogInterface, int i) {
        deviceAccountServiceImpl.n4();
    }

    public static final void t4(DeviceAccountServiceImpl deviceAccountServiceImpl, DialogInterface dialogInterface, int i) {
        deviceAccountServiceImpl.h4();
    }

    @Override // com.heytap.health.device_data_sync.IDeviceAccountService
    public boolean g0() {
        boolean zH = hnh.m("sp_name_device_account").h("sp_key_pending_watch_login_ticket", false);
        f2b.o("DeviceAccountService", "should show watch login ticket, shouldShow=" + zH);
        if (zH) {
            hnh.m("sp_name_device_account").H("sp_key_pending_watch_login_ticket");
        }
        return zH;
    }

    public final void g4() {
        NotificationManager notificationManager = (NotificationManager) jf8.a().getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        notificationManager.cancel(11);
    }

    public final void h4() {
        final Activity activityN = bt.j().n();
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getCurrActiveMac());
        String deviceSn = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getDeviceSn() : null;
        if (activityN != null && deviceSn != null) {
            bm.a().z(activityN, deviceSn, new IAccount.a() { // from class: com.oplus.aiunit.vision.gq5
                @Override // com.heytap.health.account.IAccount.a
                public final void a(Object obj) {
                    DeviceAccountServiceImpl.i4(activityN, this, (nm) obj);
                }
            }, true);
            return;
        }
        f2b.g("DeviceAccountService", "sendAccountTicketInfo param is null. activity=" + activityN + ", guid=" + deviceSn);
        o4();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context p0) {
    }

    public void k4() {
        f2b.o("DeviceAccountService", "mark watch login ticket pending");
        hnh.m("sp_name_device_account").D("sp_key_pending_watch_login_ticket", true);
    }

    public final void l4() {
        if (k48.k().m()) {
            f2b.o("DeviceAccountService", "need verify, isForeground show dialog");
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dq5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceAccountServiceImpl.m4(this.i);
                }
            });
        } else {
            f2b.o("DeviceAccountService", "need verify, isBackground show notification");
            k4();
            q4();
        }
    }

    public final void n4() {
        f2b.o("DeviceAccountService", "sendCancelTicketToWatch, traceId=" + INSTANCE.d());
        p4(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, "", "", "", "");
    }

    public final void o4() {
        f2b.o("DeviceAccountService", "sendFailTicketToWatch, traceId=" + INSTANCE.d());
        p4(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", "", "");
    }

    public final void p4(int errorCode, String ticket, String userCountry, String appId, String appKey) {
        String strC = INSTANCE.c();
        DMProto$AccountTicketInfo dMProto$AccountTicketInfoBuild = DMProto$AccountTicketInfo.newBuilder().setErrorCode(errorCode).setIsOpOversea(false).setTicketNo(ticket).setAppId(appId).setAppKey(appKey).setAppPkg(BuildConfig.APPLICATION_ID).setUserCountry(userCountry).setTraceId(strC).build();
        f2b.o("DeviceAccountService", "sendTicketInfoToWatch, errorCode=" + errorCode + ", traceId=" + strC);
        g4();
        jz0.n().z(new MessageEvent(1, 167, dMProto$AccountTicketInfoBuild.toByteArray()));
    }

    public final void q4() {
        Context contextA = jf8.a();
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(contextA.getPackageName());
        intent.setClassName(contextA, "com.heytap.health.main.MainActivity");
        PendingIntent activity = PendingIntent.getActivity(contextA, 101, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        String string = contextA.getString(R.string.device_account_login_notification_message, userDeviceInfoH != null ? userDeviceInfoH.getName() : "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = R.string.device_account_login_notification_channel_name;
        NotificationChannel notificationChannel = new NotificationChannel("account_login_default", contextA.getString(i), 3);
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.setLockscreenVisibility(1);
        notificationChannel.setDescription(contextA.getString(i));
        notificationChannel.setVibrationPattern(new long[]{0, 500, 500});
        notificationChannel.setBypassDnd(true);
        notificationManager.createNotificationChannel(notificationChannel);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, "account_login_default");
        builder.setSmallIcon(R$mipmap.lib_base_ic_launcher).setAutoCancel(true).setContentTitle(contextA.getString(R.string.device_account_login_notification_title)).setContentText(string).setPriority(1).setContentIntent(activity);
        notificationManager.notify(11, builder.build());
    }

    public final void r4() {
        f2b.o("DeviceAccountService", "isForeground show dialog");
        Activity activityN = bt.j().n();
        if (activityN == null) {
            f2b.g("DeviceAccountService", "activity is null");
            o4();
            return;
        }
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        try {
            new HealthAlertDialogBuilder(activityN).setTitle(R.string.device_account_login_dialog_title).setMessage(activityN.getString(R.string.device_account_login_dialog_message, userDeviceInfoH != null ? userDeviceInfoH.getName() : "")).setCancelable(false).setNegativeButton(R.string.device_account_login_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.eq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DeviceAccountServiceImpl.s4(this.i, dialogInterface, i);
                }
            }).setPositiveButton(R.string.device_account_login_dialog_verify_now, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DeviceAccountServiceImpl.t4(this.i, dialogInterface, i);
                }
            }).show().setCanceledOnTouchOutside(false);
        } catch (Exception e) {
            f2b.h("DeviceAccountService", "showTicketDialog error.", e);
            o4();
        }
    }

    @Override // com.heytap.health.device_data_sync.IDeviceAccountService
    public void s() {
        f2b.o("DeviceAccountService", "showWatchLoginNotificationFallback");
        k4();
        q4();
    }

    @Override // com.heytap.health.device_data_sync.IDeviceAccountService
    public void t2() {
        f2b.o("DeviceAccountService", "handleWatchTicketRequest");
        Activity activityN = bt.j().n();
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getCurrActiveMac());
        String deviceSn = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getDeviceSn() : null;
        if (deviceSn == null) {
            f2b.g("DeviceAccountService", "handleWatchTicketRequest guid is null");
            o4();
        } else if (!bm.a().isLogin()) {
            f2b.o("DeviceAccountService", "handleWatchTicketRequest not login, show dialog/notification first");
            l4();
        } else {
            if (activityN != null) {
                bm.a().z(activityN, deviceSn, new IAccount.a() { // from class: com.oplus.aiunit.vision.cq5
                    @Override // com.heytap.health.account.IAccount.a
                    public final void a(Object obj) {
                        DeviceAccountServiceImpl.j4(this.a, (nm) obj);
                    }
                }, false);
                return;
            }
            f2b.g("DeviceAccountService", "handleWatchTicketRequest activity is null, fallback to notification");
            k4();
            q4();
        }
    }

    @Override // com.heytap.health.device_data_sync.IDeviceAccountService
    public void v2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("DeviceAccountService", "registerDeviceBindReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_device_account_generate_ticket");
        orf.a(context, this.accountTicketReceiver, intentFilter, 4);
    }

    @Override // com.heytap.health.device_data_sync.IDeviceAccountService
    public void w0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.unregisterReceiver(this.accountTicketReceiver);
    }
}
