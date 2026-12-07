package com.heytap.health.watch.notification.impl.module;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.base.constant.LaunchConstant;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.orf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/NotificationModule")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/notification/impl/module/NotificationTransportInitializer;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "B3", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "tag", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationTransportInitializer implements IProvider {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_NotificationInitializer";

    public final void B3() {
        if (hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false)) {
            NotificationModule.s();
        } else {
            f2b.v(this.tag, "notAgreeProtocol, wait receiver");
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        orf.a(jf8.a(), new BroadcastReceiver() { // from class: com.heytap.health.watch.notification.impl.module.NotificationTransportInitializer$init$receiver$1
            @Override // android.content.BroadcastReceiver
            @SuppressLint({"CheckResult"})
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                f2b.o(this.a.tag, "onReceive: action.isAgreeProtocol");
                this.a.B3();
            }
        }, new IntentFilter("health.action.isAgreeProtocol"), 2);
        B3();
    }
}
