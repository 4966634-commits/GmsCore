package com.heytap.health.device.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.device.log.DeviceFileRepo;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.file.FileProto$FileListRequest;
import com.heytap.health.protocol.file.FileProto$FileListResponse;
import com.heytap.health.protocol.file.FileProto$FileRequest;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.helper.DisconnectException;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001P\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J \u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\bH\u0082@¢\u0006\u0004\b+\u0010,R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R&\u0010?\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010>R\u0016\u0010A\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010@R\u0016\u0010C\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010JR$\u0010O\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00140L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/heytap/health/device/log/DeviceFileRepo;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/un4$a;", "Lcom/oplus/aiunit/vision/up4$a;", "<init>", "()V", "", "fileType", "", "fileUri", "", "fileNameList", "Lcom/heytap/health/device/log/DeviceFileRepo$a;", "listener", "Ljava/io/File;", CmcdData.STREAM_TYPE_LIVE, "(ILjava/lang/String;Ljava/util/List;Lcom/heytap/health/device/log/DeviceFileRepo$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "r", "n", "(Ljava/lang/String;)V", "reason", "", "generation", TtmlNode.TAG_P, "(Ljava/lang/String;J)V", "fileName", "index", "", "o", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "j", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "k", "Ljava/lang/String;", "DEVICE_FILE_DIR", "reqFileUri", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "filesGeted", "Lcom/heytap/health/device/log/DeviceFileRepo$a;", "logRequestListener", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableDeferred;", "inFlightResult", "J", "requestGeneration", "q", "lastActivityTime", "I", "logFileSize", "", CmcdData.STREAMING_FORMAT_SS, UserInfo.SEX_FEMALE, "progress", "Lcom/oplus/aiunit/vision/yn7;", "transforIngTask", "Lkotlin/Function1;", "u", "Lkotlin/jvm/functions/Function1;", "transferCompleted", "com/heytap/health/device/log/DeviceFileRepo$b", "v", "Lcom/heytap/health/device/log/DeviceFileRepo$b;", "timeoutChecker", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceFileRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFileRepo.kt\ncom/heytap/health/device/log/DeviceFileRepo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1878#2,3:300\n1#3:303\n*S KotlinDebug\n*F\n+ 1 DeviceFileRepo.kt\ncom/heytap/health/device/log/DeviceFileRepo\n*L\n125#1:300,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceFileRepo implements CoroutineScope, un4.a, up4.a {

    @NotNull
    public static final DeviceFileRepo i;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineContext coroutineContext;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final String DEVICE_FILE_DIR;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static String reqFileUri;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<File> filesGeted;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public static a logRequestListener;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public static CompletableDeferred<List<File>> inFlightResult;

    /* renamed from: p, reason: from kotlin metadata */
    public static volatile long requestGeneration;

    /* renamed from: q, reason: from kotlin metadata */
    public static long lastActivityTime;

    /* renamed from: r, reason: from kotlin metadata */
    public static int logFileSize;

    /* renamed from: s, reason: from kotlin metadata */
    public static float progress;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public static yn7 transforIngTask;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super yn7, Unit> transferCompleted;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final b timeoutChecker;
    public static final int w;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/device/log/DeviceFileRepo$a;", "", "", "progress", "", "parentDir", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FLjava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(float progress, @Nullable String parentDir);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/device/log/DeviceFileRepo$b", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            f2b.g("DLF.DeviceLogRepo", "requestLogs timeout");
            DeviceFileRepo.transferCompleted.invoke(null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<yn7, Unit> {
        public final /* synthetic */ Continuation<yn7> i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Continuation<? super yn7> continuation) {
            this.i = continuation;
        }

        public final void a(yn7 yn7Var) {
            this.i.resumeWith(Result.m4889constructorimpl(yn7Var));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(yn7 yn7Var) {
            a(yn7Var);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/device/log/DeviceFileRepo$d", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            FileProto$FileRequest from = FileProto$FileRequest.parseFrom(response.getData());
            if (from.getState() == 0) {
                f2b.o("DLF.DeviceLogRepo", "requestLogs requestFile waitTransferFileComplete");
                return;
            }
            f2b.o("DLF.DeviceLogRepo", "requestLogs requestFile failed: " + from.getState());
            DeviceFileRepo.timeoutChecker.removeMessages(0);
            DeviceFileRepo.transferCompleted.invoke(null);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("DLF.DeviceLogRepo", "requestLogs requestFile onError：" + throwable.getMessage());
            if (DeviceFileRepo.transforIngTask == null) {
                f2b.o("DLF.DeviceLogRepo", "requestLogs requestFile onError：transferCompleted");
                DeviceFileRepo.timeoutChecker.removeMessages(0);
                DeviceFileRepo.transferCompleted.invoke(null);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device.log.DeviceFileRepo$onPeerDisconnected$1", f = "DeviceFileRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.log.DeviceFileRepo$onPeerDisconnected$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $gen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$gen = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$gen, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CompletableDeferred completableDeferred = DeviceFileRepo.inFlightResult;
            if (completableDeferred != null && !completableDeferred.isCompleted()) {
                DeviceFileRepo.i.p("disconnected", this.$gen);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        DeviceFileRepo deviceFileRepo = new DeviceFileRepo();
        i = deviceFileRepo;
        coroutineContext = fw8.a.b("DeviceLog");
        DEVICE_FILE_DIR = jf8.a().getCacheDir() + "/device_files/";
        reqFileUri = "device_log";
        filesGeted = new ArrayList();
        transferCompleted = new Function1() { // from class: com.oplus.aiunit.vision.lv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFileRepo.s((yn7) obj);
            }
        };
        timeoutChecker = new b(Looper.getMainLooper());
        lo4.devicePrimary.nodeApi.h(deviceFileRepo);
        w = 8;
    }

    public static /* synthetic */ Object m(DeviceFileRepo deviceFileRepo, int i2, String str, List list, a aVar, Continuation continuation, int i3, Object obj) {
        a aVar2;
        Continuation continuation2;
        String str2;
        List list2;
        DeviceFileRepo deviceFileRepo2;
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            str = "device_log";
        }
        if ((i3 & 4) != 0) {
            list = null;
        }
        if ((i3 & 8) != 0) {
            aVar2 = null;
            str2 = str;
            continuation2 = continuation;
            deviceFileRepo2 = deviceFileRepo;
            list2 = list;
        } else {
            aVar2 = aVar;
            continuation2 = continuation;
            str2 = str;
            list2 = list;
            deviceFileRepo2 = deviceFileRepo;
        }
        return deviceFileRepo2.l(i2, str2, list2, aVar2, continuation2);
    }

    public static final Unit q(yn7 yn7Var) {
        return Unit.INSTANCE;
    }

    public static final Unit s(yn7 yn7Var) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        if (logFileSize <= 0 || fileTaskInfo.f() >= 100) {
            return;
        }
        yn7 yn7Var = transforIngTask;
        if ((yn7Var != null ? yn7Var.f() : 0) != fileTaskInfo.f()) {
            f2b.o("DLF.DeviceLogRepo", "transferFile onProgressChanged：" + fileTaskInfo.b() + " " + fileTaskInfo.f());
            r();
            a aVar = logRequestListener;
            if (aVar != null) {
                aVar.a(progress + ((fileTaskInfo.f() / 100.0f) / logFileSize), null);
            }
            transforIngTask = fileTaskInfo;
        }
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        f2b.o("DLF.DeviceLogRepo", "transferFile onTransferCompleted：" + fileTaskInfo.a() + " " + fileTaskInfo.b() + " " + fileTaskInfo.c());
        r();
        transforIngTask = null;
        if (fileTaskInfo.a() == 0) {
            transferCompleted.invoke(fileTaskInfo);
            return;
        }
        List<File> list = filesGeted;
        list.remove(CollectionsKt.getLastIndex(list));
        transferCompleted.invoke(null);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        String str = DEVICE_FILE_DIR + reqFileUri + "/" + fileTaskInfo.b();
        filesGeted.add(new File(str));
        f2b.o("DLF.DeviceLogRepo", "transferFile onTransferRequested：" + fileTaskInfo.b() + " " + str);
        timeoutChecker.removeMessages(0);
        r();
        transforIngTask = fileTaskInfo;
        un4 un4Var = lo4.devicePrimary.fileApi;
        String strH = fileTaskInfo.h();
        Intrinsics.checkNotNullExpressionValue(strH, "getTaskId(...)");
        un4Var.receiveFile(strH, str);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return coroutineContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00f6, B:31:0x00cf], limit reached: 185 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0302 A[Catch: all -> 0x021d, TRY_ENTER, TryCatch #8 {all -> 0x021d, blocks: (B:93:0x0260, B:95:0x0266, B:97:0x0270, B:98:0x0273, B:100:0x0280, B:101:0x028e, B:110:0x0302, B:112:0x030a, B:115:0x0315, B:135:0x0347, B:136:0x0355, B:67:0x01d2, B:69:0x01e9, B:91:0x0220, B:92:0x0224), top: B:187:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0372 A[Catch: all -> 0x0376, TryCatch #5 {all -> 0x0376, blocks: (B:144:0x036c, B:146:0x0372, B:149:0x0378), top: B:181:0x036c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e9 A[Catch: all -> 0x021d, TRY_LEAVE, TryCatch #8 {all -> 0x021d, blocks: (B:93:0x0260, B:95:0x0266, B:97:0x0270, B:98:0x0273, B:100:0x0280, B:101:0x028e, B:110:0x0302, B:112:0x030a, B:115:0x0315, B:135:0x0347, B:136:0x0355, B:67:0x01d2, B:69:0x01e9, B:91:0x0220, B:92:0x0224), top: B:187:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0220 A[Catch: all -> 0x021d, TRY_ENTER, TryCatch #8 {all -> 0x021d, blocks: (B:93:0x0260, B:95:0x0266, B:97:0x0270, B:98:0x0273, B:100:0x0280, B:101:0x028e, B:110:0x0302, B:112:0x030a, B:115:0x0315, B:135:0x0347, B:136:0x0355, B:67:0x01d2, B:69:0x01e9, B:91:0x0220, B:92:0x0224), top: B:187:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0266 A[Catch: all -> 0x021d, TryCatch #8 {all -> 0x021d, blocks: (B:93:0x0260, B:95:0x0266, B:97:0x0270, B:98:0x0273, B:100:0x0280, B:101:0x028e, B:110:0x0302, B:112:0x030a, B:115:0x0315, B:135:0x0347, B:136:0x0355, B:67:0x01d2, B:69:0x01e9, B:91:0x0220, B:92:0x0224), top: B:187:0x01d2 }] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10, types: [kotlinx.coroutines.CompletableDeferred<java.util.List<java.io.File>>] */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7, types: [java.lang.Object, kotlinx.coroutines.CompletableDeferred<java.util.List<java.io.File>>] */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9, types: [kotlinx.coroutines.CompletableDeferred<java.util.List<java.io.File>>] */
    /* JADX WARN: Type inference failed for: r9v24, types: [java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0280 -> B:107:0x02f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02dc -> B:190:0x02ea). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(int i2, @NotNull String str, @Nullable List<String> list, @Nullable a aVar, @NotNull Continuation<? super List<? extends File>> continuation) {
        DeviceFileRepo$doRequestLogs$1 deviceFileRepo$doRequestLogs$1;
        CompletableDeferred<List<File>> completableDeferredCompletableDeferred$default;
        ?? r18;
        CompletableDeferred<List<File>> completableDeferred;
        List<String> fileNameList;
        Object obj;
        int i3;
        CompletableDeferred<List<File>> completableDeferred2;
        a aVar2;
        List<String> list2;
        Object obj2;
        List<String> list3;
        int i4;
        List<String> list4;
        CompletableDeferred<List<File>> completableDeferred3;
        List<String> list5;
        Iterator it;
        a aVar3;
        int i5;
        int i6;
        FileProto$FileListResponse from;
        ?? r182;
        int i7;
        boolean z;
        Object obj3;
        int i8;
        List<String> list6;
        CompletableDeferred<List<File>> completableDeferred4;
        CompletableDeferred<List<File>> completableDeferred5;
        DeviceFileRepo$doRequestLogs$1 deviceFileRepo$doRequestLogs$12;
        List<String> list7;
        List<String> list8;
        boolean z2;
        int i9 = i2;
        String str2 = str;
        if (continuation instanceof DeviceFileRepo$doRequestLogs$1) {
            deviceFileRepo$doRequestLogs$1 = (DeviceFileRepo$doRequestLogs$1) continuation;
            int i10 = deviceFileRepo$doRequestLogs$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                deviceFileRepo$doRequestLogs$1.label = i10 - Integer.MIN_VALUE;
            } else {
                deviceFileRepo$doRequestLogs$1 = new DeviceFileRepo$doRequestLogs$1(this, continuation);
            }
        }
        DeviceFileRepo$doRequestLogs$1 deviceFileRepo$doRequestLogs$13 = deviceFileRepo$doRequestLogs$1;
        Object obj4 = deviceFileRepo$doRequestLogs$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = deviceFileRepo$doRequestLogs$13.label;
        if (i11 != 0) {
            if (i11 == 1) {
                ResultKt.throwOnFailure(obj4);
                return obj4;
            }
            if (i11 == 2) {
                i9 = deviceFileRepo$doRequestLogs$13.I$0;
                completableDeferred = (CompletableDeferred) deviceFileRepo$doRequestLogs$13.L$4;
                CompletableDeferred<List<File>> completableDeferred6 = (CompletableDeferred) deviceFileRepo$doRequestLogs$13.L$3;
                a aVar4 = (a) deviceFileRepo$doRequestLogs$13.L$2;
                List<String> list9 = (List) deviceFileRepo$doRequestLogs$13.L$1;
                String str3 = (String) deviceFileRepo$doRequestLogs$13.L$0;
                try {
                    ResultKt.throwOnFailure(obj4);
                    completableDeferred2 = completableDeferred6;
                    str2 = str3;
                    obj2 = obj4;
                    r18 = 0;
                    aVar2 = aVar4;
                    list2 = list9;
                    i3 = 0;
                    try {
                        Intrinsics.checkNotNull(obj2);
                        from = FileProto$FileListResponse.parseFrom(((MessageEvent) obj2).getData());
                        if (!from.getFileNameList().isEmpty()) {
                            f2b.o("DLF.DeviceLogRepo", "requestLogs fileList: empty");
                            if (!completableDeferred.isCompleted()) {
                                List<File> list10 = filesGeted;
                                completableDeferred.complete(list10.isEmpty() ? r18 : CollectionsKt.toList(list10));
                            }
                            n(str2);
                            synchronized (this) {
                                try {
                                    if (inFlightResult == completableDeferred) {
                                        inFlightResult = r18;
                                    }
                                    Unit unit = Unit.INSTANCE;
                                } finally {
                                }
                            }
                            return r18;
                        }
                        fileNameList = from.getFileNameList();
                        obj = r18;
                        filesGeted.clear();
                        int size = fileNameList.size();
                        logFileSize = size;
                        f2b.o("DLF.DeviceLogRepo", "requestLogs fileList: " + size + Consistents.SPLIT_DOS + fileNameList);
                        Intrinsics.checkNotNull(fileNameList);
                        list3 = fileNameList;
                        List<String> list11 = list2;
                        i4 = i9;
                        list4 = list11;
                        completableDeferred3 = completableDeferred2;
                        list5 = fileNameList;
                        it = list3.iterator();
                        aVar3 = aVar2;
                        i5 = i3;
                        i6 = i5;
                        r182 = obj;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = str3;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = deviceFileRepo$doRequestLogs$13.I$2;
                int i12 = deviceFileRepo$doRequestLogs$13.I$1;
                i4 = deviceFileRepo$doRequestLogs$13.I$0;
                it = (Iterator) deviceFileRepo$doRequestLogs$13.L$7;
                ?? r9 = (Iterable) deviceFileRepo$doRequestLogs$13.L$6;
                List<String> list12 = (List) deviceFileRepo$doRequestLogs$13.L$5;
                completableDeferred = (CompletableDeferred) deviceFileRepo$doRequestLogs$13.L$4;
                CompletableDeferred<List<File>> completableDeferred7 = (CompletableDeferred) deviceFileRepo$doRequestLogs$13.L$3;
                aVar3 = (a) deviceFileRepo$doRequestLogs$13.L$2;
                List<String> list13 = (List) deviceFileRepo$doRequestLogs$13.L$1;
                String str4 = (String) deviceFileRepo$doRequestLogs$13.L$0;
                try {
                    ResultKt.throwOnFailure(obj4);
                    i5 = i12;
                    str2 = str4;
                    obj3 = obj4;
                    r18 = 0;
                    completableDeferred4 = completableDeferred7;
                    completableDeferred5 = completableDeferred;
                    deviceFileRepo$doRequestLogs$12 = deviceFileRepo$doRequestLogs$13;
                    list7 = list12;
                    list8 = list13;
                    list6 = r9;
                    z = false;
                    try {
                        ((Boolean) obj3).booleanValue();
                        i7 = i8;
                        list4 = list8;
                        list5 = list7;
                        deviceFileRepo$doRequestLogs$13 = deviceFileRepo$doRequestLogs$12;
                        completableDeferred = completableDeferred5;
                        completableDeferred3 = completableDeferred4;
                        z2 = r18;
                        List<String> list14 = list6;
                        i6 = i7;
                        list3 = list14;
                        r182 = z2;
                    } catch (Throwable th3) {
                        th = th3;
                        completableDeferred = completableDeferred5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str2 = str4;
                }
            }
            r18 = 0;
            try {
                if (!completableDeferred.isCompleted()) {
                    completableDeferred.completeExceptionally(th);
                }
                throw th;
            } catch (Throwable th5) {
                if (!completableDeferred.isCompleted()) {
                    List<File> list15 = filesGeted;
                    completableDeferred.complete(list15.isEmpty() ? r18 : CollectionsKt.toList(list15));
                }
                n(str2);
                synchronized (this) {
                    try {
                        if (inFlightResult == completableDeferred) {
                            inFlightResult = r18;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        throw th5;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
        }
        ResultKt.throwOnFailure(obj4);
        CompletableDeferred<List<File>> completableDeferred8 = inFlightResult;
        try {
            try {
                if (completableDeferred8 != null) {
                    int i13 = (completableDeferred8.isCompleted() || SystemClock.elapsedRealtime() - lastActivityTime <= 3600000) ? 0 : 1;
                    if (i13 == 0) {
                        f2b.o("DLF.DeviceLogRepo", "requestLogs on requesting, update listener");
                        if (aVar != null) {
                            logRequestListener = aVar;
                            aVar.a(progress, null);
                        }
                        deviceFileRepo$doRequestLogs$13.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        deviceFileRepo$doRequestLogs$13.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        deviceFileRepo$doRequestLogs$13.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                        deviceFileRepo$doRequestLogs$13.L$3 = SpillingKt.nullOutSpilledVariable(completableDeferred8);
                        deviceFileRepo$doRequestLogs$13.I$0 = i9;
                        deviceFileRepo$doRequestLogs$13.I$1 = i13;
                        deviceFileRepo$doRequestLogs$13.label = 1;
                        Object objAwait = completableDeferred8.await(deviceFileRepo$doRequestLogs$13);
                        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                    }
                    f2b.v("DLF.DeviceLogRepo", "requestLogs stale in-flight, idle>3600000ms");
                    p("stale in-flight request", requestGeneration);
                }
                if (lo4.managerApi.getCurrentConnectId() == null) {
                    throw new DisconnectException("disconnected");
                }
                reqFileUri = str2;
                logRequestListener = aVar;
                d26 d26Var = lo4.devicePrimary;
                d26Var.fileApi.l(str2, this);
                List<String> list16 = list;
                if (list16 != null) {
                    try {
                        if (!list16.isEmpty()) {
                            fileNameList = list;
                            completableDeferred = completableDeferredCompletableDeferred$default;
                            obj = null;
                            i3 = 0;
                            completableDeferred2 = completableDeferred8;
                            aVar2 = aVar;
                            list2 = fileNameList;
                            filesGeted.clear();
                            int size2 = fileNameList.size();
                            logFileSize = size2;
                            f2b.o("DLF.DeviceLogRepo", "requestLogs fileList: " + size2 + Consistents.SPLIT_DOS + fileNameList);
                            Intrinsics.checkNotNull(fileNameList);
                            list3 = fileNameList;
                            List<String> list112 = list2;
                            i4 = i9;
                            list4 = list112;
                            completableDeferred3 = completableDeferred2;
                            list5 = fileNameList;
                            it = list3.iterator();
                            aVar3 = aVar2;
                            i5 = i3;
                            i6 = i5;
                            r182 = obj;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        completableDeferred = completableDeferredCompletableDeferred$default;
                    }
                }
                byte[] byteArray = FileProto$FileListRequest.newBuilder().setFileType(i9).build().toByteArray();
                nn4 nn4Var = d26Var.callApi;
                MessageEvent messageEvent = new MessageEvent(26, 2, byteArray);
                deviceFileRepo$doRequestLogs$13.L$0 = str2;
                deviceFileRepo$doRequestLogs$13.L$1 = SpillingKt.nullOutSpilledVariable(list);
                deviceFileRepo$doRequestLogs$13.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                deviceFileRepo$doRequestLogs$13.L$3 = SpillingKt.nullOutSpilledVariable(completableDeferred8);
                deviceFileRepo$doRequestLogs$13.L$4 = completableDeferredCompletableDeferred$default;
                deviceFileRepo$doRequestLogs$13.L$5 = SpillingKt.nullOutSpilledVariable(byteArray);
                deviceFileRepo$doRequestLogs$13.I$0 = i9;
                deviceFileRepo$doRequestLogs$13.label = 2;
                r18 = 0;
                i3 = 0;
                Object objF = nn4.f(nn4Var, messageEvent, null, 0L, 0, deviceFileRepo$doRequestLogs$13, 14, null);
                if (objF != coroutine_suspended) {
                    obj2 = objF;
                    completableDeferred = completableDeferredCompletableDeferred$default;
                    completableDeferred2 = completableDeferred8;
                    aVar2 = aVar;
                    list2 = list;
                    Intrinsics.checkNotNull(obj2);
                    from = FileProto$FileListResponse.parseFrom(((MessageEvent) obj2).getData());
                    if (!from.getFileNameList().isEmpty()) {
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                completableDeferred = completableDeferredCompletableDeferred$default;
                if (!completableDeferred.isCompleted()) {
                }
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            r18 = 0;
        }
        completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        synchronized (this) {
            r18 = 1;
            requestGeneration++;
            i.r();
            inFlightResult = completableDeferredCompletableDeferred$default;
            Unit unit3 = Unit.INSTANCE;
        }
        if (it.hasNext()) {
            Object next = it.next();
            i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<String> list17 = list4;
            String str5 = (String) next;
            if (lo4.managerApi.isCurrentConnected()) {
                a aVar5 = aVar3;
                DeviceFileRepo deviceFileRepo = i;
                Intrinsics.checkNotNull(str5);
                deviceFileRepo$doRequestLogs$13.L$0 = str2;
                List<String> list18 = list3;
                deviceFileRepo$doRequestLogs$13.L$1 = SpillingKt.nullOutSpilledVariable(list17);
                deviceFileRepo$doRequestLogs$13.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                deviceFileRepo$doRequestLogs$13.L$3 = SpillingKt.nullOutSpilledVariable(completableDeferred3);
                deviceFileRepo$doRequestLogs$13.L$4 = completableDeferred;
                deviceFileRepo$doRequestLogs$13.L$5 = SpillingKt.nullOutSpilledVariable(list5);
                deviceFileRepo$doRequestLogs$13.L$6 = SpillingKt.nullOutSpilledVariable(list18);
                deviceFileRepo$doRequestLogs$13.L$7 = it;
                deviceFileRepo$doRequestLogs$13.L$8 = SpillingKt.nullOutSpilledVariable(next);
                deviceFileRepo$doRequestLogs$13.L$9 = SpillingKt.nullOutSpilledVariable(str5);
                deviceFileRepo$doRequestLogs$13.I$0 = i4;
                deviceFileRepo$doRequestLogs$13.I$1 = i5;
                deviceFileRepo$doRequestLogs$13.I$2 = i7;
                deviceFileRepo$doRequestLogs$13.I$3 = i6;
                z = false;
                deviceFileRepo$doRequestLogs$13.I$4 = 0;
                deviceFileRepo$doRequestLogs$13.label = 3;
                Object objO = deviceFileRepo.o(str5, i6, deviceFileRepo$doRequestLogs$13);
                if (objO != coroutine_suspended) {
                    obj3 = objO;
                    i8 = i7;
                    aVar3 = aVar5;
                    list6 = list18;
                    completableDeferred4 = completableDeferred3;
                    completableDeferred5 = completableDeferred;
                    deviceFileRepo$doRequestLogs$12 = deviceFileRepo$doRequestLogs$13;
                    list7 = list5;
                    list8 = list17;
                    r18 = r182;
                    ((Boolean) obj3).booleanValue();
                    i7 = i8;
                    list4 = list8;
                    list5 = list7;
                    deviceFileRepo$doRequestLogs$13 = deviceFileRepo$doRequestLogs$12;
                    completableDeferred = completableDeferred5;
                    completableDeferred3 = completableDeferred4;
                    z2 = r18;
                    List<String> list142 = list6;
                    i6 = i7;
                    list3 = list142;
                    r182 = z2;
                    if (it.hasNext()) {
                    }
                }
            }
            f2b.c("DLF.DeviceLogRepo", "requestLogs error: node disconnected");
            list4 = list17;
            list6 = list3;
            z = false;
            z2 = r182;
            List<String> list1422 = list6;
            i6 = i7;
            list3 = list1422;
            r182 = z2;
            if (it.hasNext()) {
                if (!lo4.managerApi.isCurrentConnected()) {
                    f2b.c("DLF.DeviceLogRepo", "requestLogs error: node disconnected");
                    throw new DisconnectException("disconnected");
                }
                List<File> list19 = filesGeted;
                List list20 = list19.isEmpty() ? r182 : CollectionsKt.toList(list19);
                if (!completableDeferred.isCompleted()) {
                    completableDeferred.complete(list19.isEmpty() ? r182 : CollectionsKt.toList(list19));
                }
                n(str2);
                synchronized (this) {
                    try {
                        if (inFlightResult == completableDeferred) {
                            inFlightResult = r182;
                        }
                        Unit unit4 = Unit.INSTANCE;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
                return list20;
            }
        }
    }

    public final void n(String fileUri) {
        progress = 0.0f;
        logFileSize = 0;
        logRequestListener = null;
        transforIngTask = null;
        lo4.devicePrimary.fileApi.i(fileUri, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, int i2, Continuation<? super Boolean> continuation) throws Throwable {
        DeviceFileRepo$requestFileWithProgress$1 deviceFileRepo$requestFileWithProgress$1;
        a aVar;
        if (continuation instanceof DeviceFileRepo$requestFileWithProgress$1) {
            deviceFileRepo$requestFileWithProgress$1 = (DeviceFileRepo$requestFileWithProgress$1) continuation;
            int i3 = deviceFileRepo$requestFileWithProgress$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceFileRepo$requestFileWithProgress$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceFileRepo$requestFileWithProgress$1 = new DeviceFileRepo$requestFileWithProgress$1(this, continuation);
            }
        }
        Object objT = deviceFileRepo$requestFileWithProgress$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = deviceFileRepo$requestFileWithProgress$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objT);
            r();
            deviceFileRepo$requestFileWithProgress$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            deviceFileRepo$requestFileWithProgress$1.I$0 = i2;
            deviceFileRepo$requestFileWithProgress$1.label = 1;
            objT = t(str, deviceFileRepo$requestFileWithProgress$1);
            if (objT == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = deviceFileRepo$requestFileWithProgress$1.I$0;
            ResultKt.throwOnFailure(objT);
        }
        boolean z = objT != null;
        r();
        float f = (i2 + 1) / logFileSize;
        progress = f;
        if (f < 1.0f) {
            a aVar2 = logRequestListener;
            if (aVar2 != null) {
                aVar2.a(f, null);
            }
        } else if (z && (aVar = logRequestListener) != null) {
            aVar.a(f, DEVICE_FILE_DIR + reqFileUri + "/");
        }
        return Boxing.boxBoolean(z);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        f2b.o("DLF.DeviceLogRepo", "onPeerConnected");
        logRequestListener = null;
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        f2b.v("DLF.DeviceLogRepo", "onPeerDisconnected");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(requestGeneration, null), 3, null);
    }

    public final void p(String reason, long generation) {
        synchronized (this) {
            if (generation != requestGeneration) {
                f2b.v("DLF.DeviceLogRepo", "requestLogs reset skipped, gen mismatch " + generation + " vs " + requestGeneration + " reason=" + reason);
                return;
            }
            f2b.v("DLF.DeviceLogRepo", "requestLogs reset in-flight request: " + reason + " gen=" + generation);
            timeoutChecker.removeMessages(0);
            CompletableDeferred<List<File>> completableDeferred = inFlightResult;
            inFlightResult = null;
            Function1<? super yn7, Unit> function1 = transferCompleted;
            transferCompleted = new Function1() { // from class: com.oplus.aiunit.vision.kv5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceFileRepo.q((yn7) obj);
                }
            };
            i.n(reqFileUri);
            Unit unit = Unit.INSTANCE;
            if (completableDeferred != null) {
                if (completableDeferred.isCompleted()) {
                    completableDeferred = null;
                }
                if (completableDeferred != null) {
                    completableDeferred.completeExceptionally(new DisconnectException(reason));
                }
            }
            try {
                function1.invoke(null);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public final void r() {
        lastActivityTime = SystemClock.elapsedRealtime();
    }

    public final Object t(String str, Continuation<? super yn7> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        f2b.o("DLF.DeviceLogRepo", "requestLogs requestFile: " + str);
        transferCompleted = new c(safeContinuation);
        transforIngTask = null;
        MessageEvent messageEvent = new MessageEvent(26, 1, FileProto$FileRequest.newBuilder().setName(str).setUri(reqFileUri).setServiceId(26).build().toByteArray());
        timeoutChecker.sendEmptyMessageDelayed(0, 10000L);
        nn4.o(lo4.devicePrimary.callApi, messageEvent, new d(), null, 0L, 0, 28, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
