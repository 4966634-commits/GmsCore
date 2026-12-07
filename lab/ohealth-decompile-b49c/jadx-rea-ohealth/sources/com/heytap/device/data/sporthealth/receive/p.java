package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.receive.DisplayChangeReceiver;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/p;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p implements o {
    public p() {
        DisplayChangeReceiver.Companion companion = DisplayChangeReceiver.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        companion.a(contextA);
    }

    public static final void b() {
        DisplayChangeReceiver.INSTANCE.b();
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        o.a aVarA = o.a.a(1, 132);
        Intrinsics.checkNotNullExpressionValue(aVarA, "create(...)");
        return CollectionsKt.mutableListOf(aVarA);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("MsgProcessor", "On watch request phone display");
        ThreadUtils.doInBackground("PhoneDisplay", new Runnable() { // from class: com.oplus.aiunit.vision.vee
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.device.data.sporthealth.receive.p.b();
            }
        });
    }
}
