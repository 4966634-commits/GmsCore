package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u0015j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/z1;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "arouterPath", "Lkotlin/Function1;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "", "block", "b", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "path", "Lcom/oplus/aiunit/vision/z1$a;", "c", "(Landroid/content/Context;Ljava/lang/String;)Lcom/oplus/aiunit/vision/z1$a;", "handlerWrapper", "d", "(Lcom/oplus/aiunit/vision/z1$a;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "mArouterCache", "Landroid/os/Handler;", "Landroid/os/Handler;", "getMTimeOutHandler", "()Landroid/os/Handler;", "mTimeOutHandler", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class z1 {

    @NotNull
    public static final z1 a = new z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, IMessageHandlerWrapper> mArouterCache = new HashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Handler mTimeOutHandler = new Handler(pvc.a.a(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.w1
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return z1.e(message);
        }
    });

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/z1$a;", "", "", "path", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "messageHandler", "<init>", "(Ljava/lang/String;Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "()Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z1$a, reason: from toString */
    public static final /* data */ class IMessageHandlerWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String path;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DMIMessageHandler messageHandler;

        public IMessageHandlerWrapper(@NotNull String path, @NotNull DMIMessageHandler messageHandler) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
            this.path = path;
            this.messageHandler = messageHandler;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DMIMessageHandler getMessageHandler() {
            return this.messageHandler;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IMessageHandlerWrapper)) {
                return false;
            }
            IMessageHandlerWrapper iMessageHandlerWrapper = (IMessageHandlerWrapper) other;
            return Intrinsics.areEqual(this.path, iMessageHandlerWrapper.path) && Intrinsics.areEqual(this.messageHandler, iMessageHandlerWrapper.messageHandler);
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + this.messageHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "IMessageHandlerWrapper(path=" + this.path + ", messageHandler=" + this.messageHandler + ")";
        }
    }

    public static final boolean e(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == 1) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.ARouterServiceManager.IMessageHandlerWrapper");
            IMessageHandlerWrapper iMessageHandlerWrapper = (IMessageHandlerWrapper) obj;
            HashMap<String, IMessageHandlerWrapper> map = mArouterCache;
            synchronized (map) {
                IMessageHandlerWrapper iMessageHandlerWrapperRemove = map.remove(iMessageHandlerWrapper.getPath());
                if (iMessageHandlerWrapperRemove == null) {
                    return true;
                }
                iMessageHandlerWrapperRemove.getMessageHandler().onDestroy();
            }
        }
        return true;
    }

    public final void b(@NotNull Context context, @Nullable String arouterPath, @NotNull Function1<? super DMIMessageHandler, Unit> block) {
        IMessageHandlerWrapper iMessageHandlerWrapperC;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        if (arouterPath == null || (iMessageHandlerWrapperC = c(context, arouterPath)) == null) {
            return;
        }
        block.invoke(iMessageHandlerWrapperC.getMessageHandler());
        d(iMessageHandlerWrapperC);
    }

    public final IMessageHandlerWrapper c(Context context, String path) {
        HashMap<String, IMessageHandlerWrapper> map = mArouterCache;
        synchronized (map) {
            IMessageHandlerWrapper iMessageHandlerWrapper = map.get(path);
            if (iMessageHandlerWrapper != null) {
                return iMessageHandlerWrapper;
            }
            Object objNavigation = u1.c().a(path).navigation();
            if (objNavigation == null) {
                return null;
            }
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler");
            IMessageHandlerWrapper iMessageHandlerWrapper2 = new IMessageHandlerWrapper(path, (DMIMessageHandler) objNavigation);
            iMessageHandlerWrapper2.getMessageHandler().J2(context);
            if (iMessageHandlerWrapper2.getMessageHandler().R() != 0) {
                map.put(path, iMessageHandlerWrapper2);
            }
            return iMessageHandlerWrapper2;
        }
    }

    public final void d(IMessageHandlerWrapper handlerWrapper) {
        long jR = handlerWrapper.getMessageHandler().R();
        if (jR == 0) {
            handlerWrapper.getMessageHandler().onDestroy();
            return;
        }
        Handler handler = mTimeOutHandler;
        handler.removeMessages(1, handlerWrapper);
        Message messageObtainMessage = handler.obtainMessage(1, handlerWrapper);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        handler.sendMessageDelayed(messageObtainMessage, jR);
    }
}
