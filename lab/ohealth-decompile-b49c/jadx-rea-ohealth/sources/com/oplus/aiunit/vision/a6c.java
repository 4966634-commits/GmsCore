package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListRequest;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordSwitchAutoSyncRequest;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordSyncResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordTransferRequest;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJM\u0010$\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\"2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/a6c;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", TtmlNode.START, "pageSize", "Lkotlin/Function1;", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordListResponse;", "", "responseCallback", "", "errorCallback", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "fileName", "", "fileId", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordResponse;", "f", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "c", "", "isExist", "d", "(Z)V", CmcdConfiguration.KEY_CONTENT_ID, "code", "k", "(IIJ)V", "", "request", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "e", "(Ljava/lang/String;I[BLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "messageEvent", "Lcom/oplus/aiunit/vision/jp4$b;", "result", "j", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a6c {

    @NotNull
    public static final a6c a = new a6c();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/a6c$a", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "reqCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements jp4.b {
        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int reqCode) {
            a4h.d("MessageSendClient", "sendAutoSyncSwitchRequestMsg success=" + success + " reqCode=" + reqCode);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/a6c$b", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "reqCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements jp4.b {
        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int reqCode) {
            a4h.d("MessageSendClient", "sendFileCheckMsg success=" + success + " reqCode=" + reqCode);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/a6c$c", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements kp4 {
        public final /* synthetic */ Function1<MessageEvent, Unit> a;
        public final /* synthetic */ Function1<DMCallException, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super MessageEvent, Unit> function1, Function1<? super DMCallException, Unit> function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            this.a.invoke(response);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.b.invoke(throwable);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/a6c$d", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "reqCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements jp4.b {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        public d(int i, int i2, long j) {
            this.a = i;
            this.b = i2;
            this.c = j;
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int reqCode) {
            a4h.d("MessageSendClient", "sendWatchResponseMsg cid=" + this.a + " code=" + this.b + " fileId=" + this.c + " success=" + success + " reqCode=" + reqCode);
        }
    }

    public static final Unit g(Function1 function1, Function1 function12, MessageEvent msgEvent) {
        Intrinsics.checkNotNullParameter(msgEvent, "msgEvent");
        try {
            SoundRecord$RecordResponse from = SoundRecord$RecordResponse.parseFrom(msgEvent.getData());
            a4h.d("MessageSendClient", "sendRecordFileDownloadRequestMsg response=" + from);
            Intrinsics.checkNotNull(from);
            function1.invoke(from);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new Throwable("unknown " + e);
            }
            function12.invoke(cause);
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(Function1 function1, Function1 function12, MessageEvent msgEvent) {
        Intrinsics.checkNotNullParameter(msgEvent, "msgEvent");
        try {
            SoundRecord$RecordListResponse from = SoundRecord$RecordListResponse.parseFrom(msgEvent.getData());
            a4h.d("MessageSendClient", "sendRecordListRequestMsg response=" + from);
            Intrinsics.checkNotNull(from);
            function1.invoke(from);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new Throwable("unknown " + e);
            }
            function12.invoke(cause);
        }
        return Unit.INSTANCE;
    }

    public final void c() {
        a4h.d("MessageSendClient", "sendAutoSyncSwitchMsg ");
        j(new MessageEvent(43, 6, SoundRecord$RecordSwitchAutoSyncRequest.newBuilder().build().toByteArray()), new a());
    }

    public final void d(boolean isExist) {
        a4h.d("MessageSendClient", "sendFileCheckMsg " + isExist);
        j(new MessageEvent(43, 7, SoundRecord$RecordCheckResponse.newBuilder().setStatus(isExist ? 1 : 2).build().toByteArray()), new b());
    }

    public final void e(@NotNull String mac, int cid, @NotNull byte[] request, @NotNull Function1<? super MessageEvent, Unit> responseCallback, @NotNull Function1<? super DMCallException, Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        lo4.devicePrimary.callApi.h(mac, new MessageEvent(43, cid, request), new c(responseCallback, errorCallback), new kq4.b(43, cid), 10000L, 0);
    }

    public final void f(@NotNull String mac, @NotNull String fileName, long fileId, @NotNull final Function1<? super SoundRecord$RecordResponse, Unit> responseCallback, @NotNull final Function1<? super Throwable, Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        a4h.d("MessageSendClient", "sendRecordFileDownloadRequestMsg fileName=" + fileName + " fileId=" + fileId);
        byte[] byteArray = SoundRecord$RecordTransferRequest.newBuilder().setFileId(fileId).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        e(mac, 2, byteArray, new Function1() { // from class: com.oplus.aiunit.vision.v5c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a6c.g(responseCallback, errorCallback, (MessageEvent) obj);
            }
        }, errorCallback);
    }

    public final void h(@NotNull String mac, int start, int pageSize, @NotNull final Function1<? super SoundRecord$RecordListResponse, Unit> responseCallback, @NotNull final Function1<? super Throwable, Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        a4h.d("MessageSendClient", "sendRecordListRequestMsg start=" + start + " pageSize=" + pageSize);
        byte[] byteArray = SoundRecord$RecordListRequest.newBuilder().setPageNo(start).setPageSize(pageSize).setTimeStamp(0L).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        e(mac, 1, byteArray, new Function1() { // from class: com.oplus.aiunit.vision.y5c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a6c.i(responseCallback, errorCallback, (MessageEvent) obj);
            }
        }, errorCallback);
    }

    public final void j(MessageEvent messageEvent, jp4.b result) {
        lo4.devicePrimary.messageApi.d(messageEvent, result);
    }

    public final void k(int cid, int code, long fileId) {
        j(new MessageEvent(43, cid, SoundRecord$RecordSyncResponse.newBuilder().setCode(code).setFileId(fileId).build().toByteArray()), new d(cid, code, fileId));
    }
}
