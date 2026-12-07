package com.heytap.health.cardiovascular.broadcastrecever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.broadcastrecever.CardiovascularDetailReceiver;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.uy2;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/cardiovascular/broadcastrecever/CardiovascularDetailReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "startTime", "endTime", "d", "(Landroid/content/Context;JJ)V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "assessmentRecord", "c", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "TAG", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularDetailReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CVDetailReceiver";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cardiovascular/broadcastrecever/CardiovascularDetailReceiver$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Context j;

        public a(Context context) {
            this.j = context;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Object obj = result != null ? result.getObj() : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.AssessmentRecord>");
            List list = (List) obj;
            if (list.isEmpty()) {
                f2b.g(CardiovascularDetailReceiver.this.getTAG(), "assessment record is null!");
            } else {
                CardiovascularDetailReceiver.this.c(this.j, (AssessmentRecord) list.get(0));
            }
        }
    }

    public static final void f(CardiovascularDetailReceiver cardiovascularDetailReceiver, Context context, Ref.LongRef longRef, Ref.LongRef longRef2) {
        cardiovascularDetailReceiver.d(context, longRef.element, longRef2.element);
    }

    public final void c(Context context, AssessmentRecord assessmentRecord) {
        f2b.o(this.TAG, "createNotify()");
        Integer version = assessmentRecord.getVersion();
        if ((version != null ? version.intValue() : 0) <= 1) {
            f2b.o(this.TAG, "createNotify() version <= 1, no support");
            return;
        }
        String string = jf8.a().getString(R$string.health_cardiovascular_60s_notification_title, yfn.b(assessmentRecord.getTimestamp(), "HH:mm"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jf8.a().getString(R$string.health_cardiovascular_notification_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Integer version2 = assessmentRecord.getVersion();
        if (version2 != null && version2.intValue() == 2) {
            uy2.a.c(string, string2, QuicklyCheckupDetailActivity.class, true, MapsKt.mapOf(TuplesKt.to("KEY_INTENT_60S_RECORD", assessmentRecord)));
        } else if (version2 != null && version2.intValue() == 3) {
            uy2.a.c(string, string2, QuicklyCheckupDetailV2Activity.class, true, MapsKt.mapOf(TuplesKt.to("KEY_INTENT_60S_RECORD", assessmentRecord)));
        }
    }

    public final void d(Context context, long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1051);
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setStartTime(startTime);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(context));
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable final Context context, @Nullable Intent intent) {
        ArrayList parcelableArrayListExtra = null;
        f2b.c(this.TAG, "onReceive, action = " + (intent != null ? intent.getAction() : null));
        if (!TextUtils.equals(intent != null ? intent.getAction() : null, DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT)) {
            f2b.g(this.TAG, "action is wrong!");
            return;
        }
        try {
            Intrinsics.checkNotNull(intent);
            parcelableArrayListExtra = intent.getParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT);
        } catch (Exception e) {
            f2b.h(this.TAG, "exception: ", e);
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        boolean z = false;
        if (!bwa.a(parcelableArrayListExtra)) {
            Intrinsics.checkNotNull(parcelableArrayListExtra);
            Iterator it = parcelableArrayListExtra.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                DeviceDataSyncResult deviceDataSyncResult = (DeviceDataSyncResult) it.next();
                f2b.o(this.TAG, "item:" + deviceDataSyncResult);
                Intrinsics.checkNotNull(deviceDataSyncResult);
                if (deviceDataSyncResult.getDataType() == 24) {
                    longRef.element = Math.max(longRef.element, deviceDataSyncResult.getNewDataStartTime() * 1000);
                    longRef2.element = Math.max(longRef2.element, deviceDataSyncResult.getNewDataEndTime() * 1000);
                    z = true;
                }
            }
        }
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(longRef2.element), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        if (z && longRef.element != 0 && localDate.compareTo((ChronoLocalDate) LocalDate.now()) == 0) {
            f2b.o(this.TAG, "handler.postDelayed");
            this.handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.py2
                @Override // java.lang.Runnable
                public final void run() {
                    CardiovascularDetailReceiver.f(this.i, context, longRef, longRef2);
                }
            }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }
}
