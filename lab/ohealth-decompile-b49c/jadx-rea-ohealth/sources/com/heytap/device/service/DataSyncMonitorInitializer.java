package com.heytap.device.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.device.data.sporthealth.ActionPrSender;
import com.heytap.device.data.sporthealth.ExerciseLoadRatioSender;
import com.heytap.device.service.DataSyncMonitorInitializer;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.os5;
import com.oplus.aiunit.vision.u6k;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/heytap/device/service/DataSyncMonitorInitializer;", "", "<init>", "()V", "", "e", CmcdData.STREAMING_FORMAT_HLS, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DataSyncMonitorInitializer {

    @NotNull
    public static final DataSyncMonitorInitializer a;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    static {
        DataSyncMonitorInitializer dataSyncMonitorInitializer = new DataSyncMonitorInitializer();
        a = dataSyncMonitorInitializer;
        dataSyncMonitorInitializer.h();
        u6k.i();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.b35
            @Override // java.lang.Runnable
            public final void run() {
                DataSyncMonitorInitializer.d();
            }
        });
    }

    public static final void d() {
        a.e();
    }

    public static final Unit f(final OobeStatusBean statusBean) {
        Intrinsics.checkNotNullParameter(statusBean, "statusBean");
        f2b.o("Data-Sync", "On device connect state changed=" + statusBean);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.d35
            @Override // java.lang.Runnable
            public final void run() {
                DataSyncMonitorInitializer.g(statusBean);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void g(OobeStatusBean oobeStatusBean) {
        if (!oobeStatusBean.isConnect()) {
            os5.e(oobeStatusBean.getMac());
        } else if (oobeStatusBean.isOobeFinish()) {
            os5.d(oobeStatusBean.getMac());
        }
    }

    public final void e() {
        f2b.o("Data-Sync", "Add device connect state listener");
        lo4.devicePrimary.nodeApi.c().observeForever(new a(new Function1() { // from class: com.oplus.aiunit.vision.c35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DataSyncMonitorInitializer.f((OobeStatusBean) obj);
            }
        }));
    }

    public final void h() {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.heytap.device.service.DataSyncMonitorInitializer$registerSportDataChangeEvent$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                int intExtra = intent.getIntExtra("refresh_type", 0);
                if (intExtra == 28) {
                    f2b.o("Data-Sync", "Exercise load changed, try push ratio to device");
                    ExerciseLoadRatioSender.a.j(lo4.managerApi.getCurrentConnectId());
                }
                if (intExtra == 29) {
                    f2b.o("Data-Sync", "Strength action PR changed, try push snapshot to device");
                    ActionPrSender.a.h(lo4.managerApi.getCurrentConnectId());
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.action_data_refresh");
        orf.a(jf8.a(), broadcastReceiver, intentFilter, 4);
    }
}
