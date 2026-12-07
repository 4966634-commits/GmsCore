package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.protocol.iwatch.IWatch$UnBindReq;
import com.oplus.aiunit.vision.az9;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/az9;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", "c", "f", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class az9 implements jp4.a {

    @NotNull
    public static final az9 i = new az9();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/az9$a", "Lcom/oplus/aiunit/vision/qyn;", "", "onSuccess", "()V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements qyn {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public static final void b() {
            lo4.businessApi.q(false);
        }

        @Override // com.oplus.aiunit.vision.qyn
        public void onSuccess() {
            ryn.a.c(this.a, this.b).c();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.zy9
                @Override // java.lang.Runnable
                public final void run() {
                    az9.a.b();
                }
            });
        }
    }

    public static final void d(MessageEvent messageEvent, String str) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (IWatch$UnBindReq.parseFrom(messageEvent.getData()).getCode() == 2) {
                jp4 jp4Var = lo4.devicePrimary.messageApi;
                MessageEvent messageEventG = d5c.G();
                Intrinsics.checkNotNullExpressionValue(messageEventG, "getIWatchUnBindRsp(...)");
                jp4Var.a(str, messageEventG);
                String str2 = (String) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.yy9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return az9.e((uv5) obj);
                    }
                });
                ryn rynVar = ryn.a;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                rynVar.e(contextA, str, str2, new a(str, str2));
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("IWatchUnBinManager", "1.146 Received fail " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public static final String e(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        String model = applyInfo.getModel();
        return model == null ? "" : model;
    }

    public final void c() {
        lo4.devicePrimary.messageApi.e(1, 146, this);
    }

    public final void f() {
        lo4.devicePrimary.messageApi.r(1, 146, this);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull final String mac, @NotNull final MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getServiceId() == 1 && event.getCommandId() == 146) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.xy9
                @Override // java.lang.Runnable
                public final void run() {
                    az9.d(event, mac);
                }
            });
        }
    }
}
