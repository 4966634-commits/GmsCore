package com.oplus.aisubsystem.core.client;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient;", "Lcom/oplus/aiunit/vision/l1;", "", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "InferenceCallback", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SDKLog.kt\ncom/oplus/aisubsystem/sdk/common/utils/SDKLog\n+ 5 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,898:1\n805#1,15:899\n805#1,15:914\n805#1,15:929\n805#1,15:944\n805#1,15:959\n805#1,8:986\n813#1,7:1000\n805#1,8:1007\n813#1,7:1021\n805#1,8:1028\n813#1,7:1042\n805#1,8:1049\n813#1,7:1063\n805#1,8:1070\n813#1,7:1084\n17#2,6:974\n17#2,6:980\n17#2,6:994\n17#2,6:1015\n17#2,6:1036\n17#2,6:1057\n17#2,6:1078\n17#2,6:1107\n1855#3,2:1091\n1855#3,2:1093\n136#4,4:1095\n136#4,4:1099\n48#5,4:1103\n*S KotlinDebug\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient\n*L\n185#1:899,15\n196#1:914,15\n208#1:929,15\n219#1:944,15\n230#1:959,15\n311#1:986,8\n311#1:1000,7\n325#1:1007,8\n325#1:1021,7\n347#1:1028,8\n347#1:1042,7\n389#1:1049,8\n389#1:1063,7\n420#1:1070,8\n420#1:1084,7\n263#1:974,6\n283#1:980,6\n313#1:994,6\n327#1:1015,6\n349#1:1036,6\n393#1:1057,6\n423#1:1078,6\n833#1:1107,6\n560#1:1091,2\n635#1:1093,2\n661#1:1095,4\n669#1:1099,4\n680#1:1103,4\n*E\n"})
/* loaded from: classes11.dex */
public abstract class AiClient extends l1 {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient$InferenceCallback;", "Lcom/oplus/aiunit/core/callback/IInferenceCallback$Stub;", "Lcom/oplus/aiunit/vision/i78;", "inputSlot", "Lcom/oplus/aiunit/vision/j78;", "outputSlot", "<init>", "(Lcom/oplus/aisubsystem/core/client/AiClient;Lcom/oplus/aiunit/vision/i78;Lcom/oplus/aiunit/vision/j78;)V", "", "onInferenceSuccess", "(Lcom/oplus/aiunit/vision/j78;)V", "", "errCode", "", NotificationCompat.CATEGORY_MESSAGE, "onInferenceFailure", "(ILjava/lang/String;)V", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "onInferenceCallback", "(Lcom/oplus/aiunit/core/FramePackage;)V", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/j78;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public abstract class InferenceCallback extends IInferenceCallback.Stub {

        @NotNull
        private final i78 inputSlot;

        @NotNull
        private final j78 outputSlot;
        final /* synthetic */ AiClient this$0;

        public InferenceCallback(@NotNull AiClient aiClient, @NotNull i78 inputSlot, j78 outputSlot) {
            Intrinsics.checkNotNullParameter(inputSlot, "inputSlot");
            Intrinsics.checkNotNullParameter(outputSlot, "outputSlot");
            this.inputSlot = inputSlot;
            this.outputSlot = outputSlot;
        }

        @Override // com.oplus.aiunit.core.callback.IInferenceCallback
        public final void onInferenceCallback(@Nullable FramePackage framePackage) {
            if (framePackage != null) {
                throw null;
            }
            onInferenceFailure(ErrorCode.kErrorProcessFail.value(), "framePackage is null");
        }

        public abstract void onInferenceFailure(int errCode, @Nullable String msg);

        public abstract void onInferenceSuccess(@NotNull j78 outputSlot);
    }

    public static final /* synthetic */ void a(AiClient aiClient) {
        throw null;
    }

    public static final /* synthetic */ IInferenceCallback b(AiClient aiClient, String str) {
        throw null;
    }

    public static final /* synthetic */ CountDownLatch c(AiClient aiClient) {
        throw null;
    }

    public static final /* synthetic */ AtomicBoolean d(AiClient aiClient) {
        throw null;
    }

    public static final /* synthetic */ AtomicBoolean e(AiClient aiClient) {
        throw null;
    }

    public static final /* synthetic */ AtomicBoolean f(AiClient aiClient) {
        throw null;
    }

    public static final /* synthetic */ void g(AiClient aiClient, String str) {
        throw null;
    }
}
