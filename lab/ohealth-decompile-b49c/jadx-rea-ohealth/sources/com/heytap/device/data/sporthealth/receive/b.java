package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.DeviceAccountServiceImpl;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.device_data_sync.IDeviceAccountService;
import com.heytap.health.protocol.dm.DMProto$TicketInfoRequest;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/b;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccountTicketProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountTicketProcessor.kt\ncom/heytap/device/data/sporthealth/receive/AccountTicketProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* loaded from: classes8.dex */
public final class b implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(1, 167));
    }

    public final void a() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        if (!c0f.c(contextA)) {
            f2b.o("AccountTicketProcessor", "main process not exist, fallback to notification");
            IDeviceAccountService iDeviceAccountService = (IDeviceAccountService) u1.c().g(IDeviceAccountService.class);
            if (iDeviceAccountService != null) {
                iDeviceAccountService.s();
                return;
            }
            return;
        }
        f2b.o("AccountTicketProcessor", "notifyMainProcessToGenerateTicket:action_device_account_generate_ticket");
        Intent intent = new Intent("action_device_account_generate_ticket");
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("AccountTicketProcessor", "Receive account ticket relative event=" + event);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(DMProto$TicketInfoRequest.parseFrom(event.getData()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        DMProto$TicketInfoRequest dMProto$TicketInfoRequest = (DMProto$TicketInfoRequest) objM4889constructorimpl;
        DeviceAccountServiceImpl.Companion companion3 = DeviceAccountServiceImpl.INSTANCE;
        String traceId = dMProto$TicketInfoRequest != null ? dMProto$TicketInfoRequest.getTraceId() : null;
        if (traceId == null) {
            traceId = "";
        }
        companion3.e(traceId);
        a();
    }
}
