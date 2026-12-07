package com.oppo.bluetooth.btnet.bluetoothproxyserver;

import android.os.Handler;
import androidx.core.os.HandlerCompat;
import androidx.work.Data;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.protobuf.ByteString;
import com.heytap.wearable.btnet.proto.HttpPackageData;
import com.heytap.wearable.btnet.proto.HttpRequest;
import com.heytap.wearable.btnet.proto.HttpResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxyConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxyTask;", "", "requestId", "", "request", "Lcom/heytap/wearable/btnet/proto/HttpRequest;", "timeOutHandler", "Landroid/os/Handler;", "<init>", "(JLcom/heytap/wearable/btnet/proto/HttpRequest;Landroid/os/Handler;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "isTimeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasResponded", "execute", "", "addTimeTimeoutCheck", "timeout", "", "removeTimeoutCheck", "sendTimeoutResponse", "sendHttpResponse", "response", "Lcom/heytap/wearable/btnet/proto/HttpResponse;", "device_btnet_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuHttpProxyTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuHttpProxyTask.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxyTask\n+ 2 Handler.kt\nandroidx/core/os/HandlerKt\n*L\n1#1,112:1\n38#2,7:113\n*S KotlinDebug\n*F\n+ 1 McuHttpProxyTask.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxyTask\n*L\n62#1:113,7\n*E\n"})
/* loaded from: classes12.dex */
public final class McuHttpProxyTask {

    @NotNull
    private final String TAG;

    @NotNull
    private final AtomicBoolean hasResponded;

    @NotNull
    private final AtomicBoolean isTimeout;

    @NotNull
    private final HttpRequest request;
    private final long requestId;

    @NotNull
    private final Handler timeOutHandler;

    public McuHttpProxyTask(long j, @NotNull HttpRequest request, @NotNull Handler timeOutHandler) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(timeOutHandler, "timeOutHandler");
        this.requestId = j;
        this.request = request;
        this.timeOutHandler = timeOutHandler;
        this.TAG = "McuHttpTask";
        this.isTimeout = new AtomicBoolean(false);
        this.hasResponded = new AtomicBoolean(false);
    }

    private final void addTimeTimeoutCheck(int timeout) {
        this.timeOutHandler.removeCallbacksAndMessages(this.request);
        Handler handler = this.timeOutHandler;
        long j = timeout * 1000;
        HttpRequest httpRequest = this.request;
        Runnable runnable = new Runnable() { // from class: com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxyTask$addTimeTimeoutCheck$$inlined$postDelayed$1
            @Override // java.lang.Runnable
            public final void run() {
                f2b.o(this.this$0.getTAG(), "Http request timeout, requestId=" + this.this$0.requestId);
                this.this$0.isTimeout.set(true);
                if (this.this$0.hasResponded.compareAndSet(false, true)) {
                    this.this$0.sendTimeoutResponse();
                    return;
                }
                f2b.o(this.this$0.getTAG(), "Skip timeout response because request already responded, requestId=" + this.this$0.requestId);
            }
        };
        if (httpRequest == null) {
            handler.postDelayed(runnable, j);
        } else {
            HandlerCompat.postDelayed(handler, runnable, httpRequest, j);
        }
    }

    private final void removeTimeoutCheck() {
        f2b.o(this.TAG, "Http task remove request timeout, requestId=" + this.requestId);
        this.timeOutHandler.removeCallbacksAndMessages(this.request);
    }

    private final void sendHttpResponse(HttpResponse response) {
        byte[] byteArray = response.toByteArray();
        int length = byteArray.length;
        int i = length / Data.MAX_DATA_BYTES;
        if (length % Data.MAX_DATA_BYTES > 0) {
            i++;
        }
        f2b.o(this.TAG, "Send http resp, total packet count=" + i);
        int i2 = 0;
        while (i2 < i) {
            HttpPackageData.Builder builderNewBuilder = HttpPackageData.newBuilder();
            builderNewBuilder.setReqId(this.requestId);
            builderNewBuilder.setPackageTotalCount(i);
            int i3 = i2 + 1;
            builderNewBuilder.setCurrentPackageNum(i3);
            int i4 = i2 * Data.MAX_DATA_BYTES;
            int iMin = Math.min(i4 + Data.MAX_DATA_BYTES, length);
            Intrinsics.checkNotNull(byteArray);
            builderNewBuilder.setPackageData(ByteString.copyFrom(ArraysKt.copyOfRange(byteArray, i4, iMin)));
            f2b.o(this.TAG, "Http resp send packet " + i3 + " of " + i);
            McuHttpProxyConstant.Companion companion = McuHttpProxyConstant.INSTANCE;
            lo4.devicePrimary.messageApi.b(new MessageEvent(companion.getSERVICE_ID_MCU_NETWORK(), companion.getCMD_MCU_HTTP_PROXY(), builderNewBuilder.build().toByteArray()));
            i2 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendTimeoutResponse() {
        f2b.o(this.TAG, "Send http request timeout msg, timeout=" + this.request.getTimeout());
        McuHttpProxy.INSTANCE.sendErrorResponse(this.requestId, 4);
    }

    public final void execute() {
        RequestBody requestBodyCreate$default;
        if (this.request.getTimeout() > 0) {
            addTimeTimeoutCheck(this.request.getTimeout());
        }
        String str = this.request.getReqHeadersMap().get(FileSyncModel.ContentTypeHeader);
        if (str != null) {
            RequestBody.Companion companion = RequestBody.INSTANCE;
            byte[] byteArray = this.request.getReqBody().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            requestBodyCreate$default = RequestBody.Companion.create$default(companion, byteArray, MediaType.INSTANCE.get(str), 0, 0, 6, (Object) null);
        } else {
            RequestBody.Companion companion2 = RequestBody.INSTANCE;
            byte[] byteArray2 = this.request.getReqBody().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
            requestBodyCreate$default = RequestBody.Companion.create$default(companion2, byteArray2, (MediaType) null, 0, 0, 7, (Object) null);
        }
        String reqUrl = this.request.getReqUrl();
        Intrinsics.checkNotNullExpressionValue(reqUrl, "getReqUrl(...)");
        HttpResponse httpResponseExecute = new HttpRequestJob(reqUrl, this.request.getReqMethod(), this.request.getReqHeadersMap(), requestBodyCreate$default).execute();
        removeTimeoutCheck();
        if (this.hasResponded.compareAndSet(false, true)) {
            sendHttpResponse(httpResponseExecute);
            return;
        }
        if (this.isTimeout.get()) {
            f2b.o(this.TAG, "Request finish, but timeout, requestId=" + this.requestId);
            return;
        }
        f2b.o(this.TAG, "Request finish, but response already sent, requestId=" + this.requestId);
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }
}
