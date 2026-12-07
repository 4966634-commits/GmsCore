package com.oppo.bluetooth.btnet.bluetoothproxyserver;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.os.HandlerCompat;
import com.google.protobuf.ByteString;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.wearable.btnet.proto.HttpPackageData;
import com.heytap.wearable.btnet.proto.HttpRequest;
import com.heytap.wearable.btnet.proto.HttpResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.wrc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxy;
import com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxyConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R&\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020'0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxy;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "processMsg", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "requestId", "updateRequestPacketTimeoutCheck", "(J)V", "removeRequestPacketTimeoutCheck", "onRequestPacketTimeout", "", "data", "forwardRequest", "(J[B)V", "Lcom/heytap/wearable/btnet/proto/HttpRequest;", "request", "printHttpDetail", "(JLcom/heytap/wearable/btnet/proto/HttpRequest;)V", "initSelf", "", IDeviceEvent.FLAG_MAC, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "errorCode", "sendErrorResponse", "(JI)V", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/heytap/wearable/btnet/proto/HttpPackageData;", "packetCacheMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "timeoutTokenMap", "Landroid/os/Handler;", "timeOutHandler", "Landroid/os/Handler;", "device_btnet_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuHttpProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuHttpProxy.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Handler.kt\nandroidx/core/os/HandlerKt\n*L\n1#1,204:1\n1056#2:205\n1869#2,2:206\n1869#2,2:208\n38#3,7:210\n*S KotlinDebug\n*F\n+ 1 McuHttpProxy.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxy\n*L\n96#1:205\n110#1:206,2\n115#1:208,2\n140#1:210,7\n*E\n"})
/* loaded from: classes12.dex */
public final class McuHttpProxy implements jp4.a {

    @NotNull
    public static final McuHttpProxy INSTANCE;

    @NotNull
    private static final String TAG;

    @NotNull
    private static final ConcurrentHashMap<Long, List<HttpPackageData>> packetCacheMap;

    @NotNull
    private static final Handler timeOutHandler;

    @NotNull
    private static final ConcurrentHashMap<Long, Object> timeoutTokenMap;

    static {
        McuHttpProxy mcuHttpProxy = new McuHttpProxy();
        INSTANCE = mcuHttpProxy;
        TAG = "McuHttpProxy";
        packetCacheMap = new ConcurrentHashMap<>();
        timeoutTokenMap = new ConcurrentHashMap<>();
        jp4 jp4Var = lo4.devicePrimary.messageApi;
        McuHttpProxyConstant.Companion companion = McuHttpProxyConstant.INSTANCE;
        jp4Var.e(companion.getSERVICE_ID_MCU_NETWORK(), companion.getCMD_MCU_HTTP_PROXY(), mcuHttpProxy);
        HandlerThread handlerThread = new HandlerThread("McuHttpProxy");
        handlerThread.start();
        timeOutHandler = new Handler(handlerThread.getLooper());
    }

    private McuHttpProxy() {
    }

    private final void forwardRequest(long requestId, byte[] data) {
        HttpRequest from;
        if (!wrc.e()) {
            f2b.o(TAG, "Forward http request, but phone no network");
            sendErrorResponse(requestId, 1);
            return;
        }
        f2b.o(TAG, "Forward http request, requestId=" + requestId);
        try {
            from = HttpRequest.parseFrom(data);
        } catch (Throwable th) {
            f2b.g(TAG, "Parse http request fail=" + th);
            from = null;
        }
        if (from != null) {
            printHttpDetail(requestId, from);
            new McuHttpProxyTask(requestId, from, timeOutHandler).execute();
        } else {
            f2b.g(TAG, "Parse http request is null");
            sendErrorResponse(requestId, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageReceived$lambda$0(MessageEvent messageEvent) {
        INSTANCE.processMsg(messageEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequestPacketTimeout(long requestId) {
        String str = TAG;
        f2b.o(str, "On request packet timeout, requestId=" + requestId);
        if (packetCacheMap.remove(Long.valueOf(requestId)) != null) {
            sendErrorResponse(requestId, 3);
            return;
        }
        f2b.o(str, "Skip timeout response, request already handled, requestId=" + requestId);
    }

    private final void printHttpDetail(long requestId, HttpRequest request) {
        String str = TAG;
        f2b.c(str, "Forward http requestId=" + requestId + ", url=" + request.getReqUrl() + ", method=" + request.getReqMethod() + ", bodySize=" + request.getReqBody().size() + ", timeout=" + request.getTimeout());
        String strC = o1e.c(request.getReqHeadersMap());
        StringBuilder sb = new StringBuilder();
        sb.append("Forward http requestId=");
        sb.append(requestId);
        sb.append(", Headers=");
        sb.append(strC);
        f2b.c(str, sb.toString());
    }

    private final void processMsg(MessageEvent event) {
        List listSortedWith;
        try {
            HttpPackageData from = HttpPackageData.parseFrom(event.getData());
            String str = TAG;
            f2b.o(str, "Receive http packet, requestId=" + from.getReqId() + " totalSize=" + from.getPackageTotalCount() + ", currentNum=" + from.getCurrentPackageNum());
            long reqId = from.getReqId();
            if (from.getCurrentPackageNum() > from.getPackageTotalCount()) {
                f2b.g(str, "Http packet currentPackageNum > packageTotalCount");
                sendErrorResponse(reqId, 3);
                packetCacheMap.remove(Long.valueOf(reqId));
                return;
            }
            if (from.getPackageTotalCount() == 1) {
                byte[] byteArray = from.getPackageData().toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                forwardRequest(reqId, byteArray);
                return;
            }
            ConcurrentHashMap<Long, List<HttpPackageData>> concurrentHashMap = packetCacheMap;
            Long lValueOf = Long.valueOf(reqId);
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.ekb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McuHttpProxy.processMsg$lambda$1((Long) obj);
                }
            };
            List<HttpPackageData> listComputeIfAbsent = concurrentHashMap.computeIfAbsent(lValueOf, new Function() { // from class: com.oplus.aiunit.vision.fkb
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return McuHttpProxy.processMsg$lambda$2(function1, obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(listComputeIfAbsent, "computeIfAbsent(...)");
            List<HttpPackageData> list = listComputeIfAbsent;
            list.add(from);
            if (from.getCurrentPackageNum() < from.getPackageTotalCount()) {
                updateRequestPacketTimeoutCheck(reqId);
                return;
            }
            synchronized (list) {
                listSortedWith = list.size() == from.getPackageTotalCount() ? CollectionsKt.sortedWith(CollectionsKt.toList(list), new Comparator() { // from class: com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxy$processMsg$lambda$4$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((HttpPackageData) t).getCurrentPackageNum()), Integer.valueOf(((HttpPackageData) t2).getCurrentPackageNum()));
                    }
                }) : null;
            }
            if (from.getCurrentPackageNum() != from.getPackageTotalCount() || listSortedWith == null) {
                f2b.g(str, "Http packet error ???");
                return;
            }
            f2b.o(str, "Request packet is OK, remove packet timeout check, requestId=" + reqId);
            removeRequestPacketTimeoutCheck(reqId);
            if (!concurrentHashMap.remove(Long.valueOf(reqId), list)) {
                f2b.g(str, "Request packet cache remove failed, requestId=" + reqId);
                return;
            }
            List<HttpPackageData> list2 = listSortedWith;
            Iterator it = list2.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((HttpPackageData) it.next()).getPackageData().size();
            }
            byte[] bArr = new byte[size];
            int i = 0;
            for (HttpPackageData httpPackageData : list2) {
                int size2 = httpPackageData.getPackageData().size();
                System.arraycopy(httpPackageData.getPackageData(), 0, bArr, i, size2);
                i += size2;
            }
            forwardRequest(reqId, bArr);
        } catch (Throwable th) {
            f2b.g(TAG, "Parse http packet error=" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List processMsg$lambda$1(Long it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Collections.synchronizedList(new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List processMsg$lambda$2(Function1 function1, Object obj) {
        return (List) function1.invoke(obj);
    }

    private final void removeRequestPacketTimeoutCheck(long requestId) {
        Object objRemove = timeoutTokenMap.remove(Long.valueOf(requestId));
        if (objRemove != null) {
            timeOutHandler.removeCallbacksAndMessages(objRemove);
        }
    }

    private final void updateRequestPacketTimeoutCheck(final long requestId) {
        f2b.o(TAG, "Update request packet timeout, requestId=" + requestId);
        ConcurrentHashMap<Long, Object> concurrentHashMap = timeoutTokenMap;
        Object obj = concurrentHashMap.get(Long.valueOf(requestId));
        if (obj == null) {
            obj = new Object();
            concurrentHashMap.put(Long.valueOf(requestId), obj);
        }
        Handler handler = timeOutHandler;
        handler.removeCallbacksAndMessages(obj);
        HandlerCompat.postDelayed(handler, new Runnable() { // from class: com.oppo.bluetooth.btnet.bluetoothproxyserver.McuHttpProxy$updateRequestPacketTimeoutCheck$$inlined$postDelayed$1
            @Override // java.lang.Runnable
            public final void run() {
                McuHttpProxy.INSTANCE.onRequestPacketTimeout(requestId);
            }
        }, obj, 10000L);
    }

    public final void initSelf() {
        f2b.o(TAG, "McuHttpProxy init");
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull final MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.dkb
            @Override // java.lang.Runnable
            public final void run() {
                McuHttpProxy.onMessageReceived$lambda$0(event);
            }
        });
    }

    public final void sendErrorResponse(long requestId, int errorCode) {
        byte[] byteArray = HttpPackageData.newBuilder().setReqId(requestId).setPackageTotalCount(1).setCurrentPackageNum(1).setPackageData(ByteString.copyFrom(HttpResponse.newBuilder().setRspCode(errorCode).build().toByteArray())).build().toByteArray();
        McuHttpProxyConstant.Companion companion = McuHttpProxyConstant.INSTANCE;
        lo4.devicePrimary.messageApi.b(new MessageEvent(companion.getSERVICE_ID_MCU_NETWORK(), companion.getCMD_MCU_HTTP_PROXY(), byteArray));
    }
}
