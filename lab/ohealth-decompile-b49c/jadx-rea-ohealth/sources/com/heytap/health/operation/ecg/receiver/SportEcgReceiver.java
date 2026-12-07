package com.heytap.health.operation.ecg.receiver;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.router.notification.NotificationItemData;
import com.heytap.health.core.router.notification.NotifyType;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.heytap.health.operation.R$string;
import com.heytap.health.operation.ecg.receiver.SportEcgReceiver;
import com.heytap.health.operation.notification.NotifyDispatcherActivity;
import com.heytap.health.operations.router.INotifyManagerService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.d3b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yfn;
import com.oplus.aiunit.vision.yv0;
import com.platform.account.webview.constant.Constants;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/operation/ecg/receiver/SportEcgReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "startTime", "endTime", "d", "(Landroid/content/Context;JJ)V", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgRecord", "c", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/ECGRecord;)V", "Landroid/os/Handler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/os/Handler;", "handler", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SportEcgReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/operation/ecg/receiver/SportEcgReceiver$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Context j;

        public a(Context context) {
            this.j = context;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Object obj = result != null ? result.getObj() : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.ECGRecord>");
            List list = (List) obj;
            if (list.isEmpty()) {
                f2b.g("SportEcgReceiver", "ecg record is null!");
            } else {
                SportEcgReceiver.this.c(this.j, (ECGRecord) list.get(0));
            }
        }
    }

    public static final void e(SportEcgReceiver sportEcgReceiver, Context context, Ref.LongRef longRef, Ref.LongRef longRef2) {
        sportEcgReceiver.d(context, longRef.element, longRef2.element);
    }

    public final void c(Context context, ECGRecord ecgRecord) {
        f2b.g("SportEcgReceiver", "createNotify()");
        String strB = yfn.b(ecgRecord.getStartTimestamp(), "HH:mm");
        Object objNavigation = u1.c().a("/operation/NotifyManagerService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.operations.router.INotifyManagerService");
        INotifyManagerService iNotifyManagerService = (INotifyManagerService) objNavigation;
        String string = jf8.a().getString(R$string.sports_ecg_record_notify_title, strB);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jf8.a().getString(R$string.sports_ecg_record_notify_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Intent intent = new Intent();
        intent.putExtra("jumpUrl", "ecg/index.html");
        Postcard postcardA = u1.c().a("/operation/report/OperationWebViewActivity");
        d3b.c(u1.c().a("/operation/NotifyDispatcherActivity"));
        d3b.c(postcardA);
        Intrinsics.checkNotNull(context);
        intent.setClassName(context, NotifyDispatcherActivity.class.getName());
        intent.putExtra("pushTitle", string);
        intent.putExtra("intentClass", postcardA.getDestination().getName());
        intent.setFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(jf8.a(), 10010, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        NotifyType notifyType = NotifyType.NOTIFY_ECG;
        Intrinsics.checkNotNull(activity);
        iNotifyManagerService.D3(new NotificationItemData(notifyType, string, string2, activity));
    }

    public final void d(Context context, long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1012);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setStartTime(startTime);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable final Context context, @Nullable Intent intent) {
        boolean z;
        ArrayList parcelableArrayListExtra = null;
        f2b.o("SportEcgReceiver", "onReceive, action = " + (intent != null ? intent.getAction() : null));
        if (!TextUtils.equals(intent != null ? intent.getAction() : null, DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT)) {
            f2b.g("SportEcgReceiver", "action is wrong!");
            return;
        }
        try {
            Intrinsics.checkNotNull(intent);
            parcelableArrayListExtra = intent.getParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT);
        } catch (Exception e) {
            f2b.h("SportEcgReceiver", "exception: ", e);
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        if (bwa.a(parcelableArrayListExtra)) {
            z = false;
        } else {
            Intrinsics.checkNotNull(parcelableArrayListExtra);
            Iterator it = parcelableArrayListExtra.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                DeviceDataSyncResult deviceDataSyncResult = (DeviceDataSyncResult) it.next();
                f2b.o("SportEcgReceiver", "item:" + deviceDataSyncResult);
                Intrinsics.checkNotNull(deviceDataSyncResult);
                if (deviceDataSyncResult.getDataType() == 12) {
                    longRef.element = deviceDataSyncResult.getNewDataStartTime() * 1000;
                    longRef2.element = deviceDataSyncResult.getNewDataEndTime() * 1000;
                    z = true;
                    break;
                }
            }
            z = false;
        }
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(longRef2.element), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        if (z && longRef.element != 0 && localDate.compareTo((ChronoLocalDate) LocalDate.now()) == 0) {
            f2b.o("SportEcgReceiver", "handler.postDelayed");
            this.handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.l8k
                @Override // java.lang.Runnable
                public final void run() {
                    SportEcgReceiver.e(this.i, context, longRef, longRef2);
                }
            }, 60000L);
        }
    }
}
