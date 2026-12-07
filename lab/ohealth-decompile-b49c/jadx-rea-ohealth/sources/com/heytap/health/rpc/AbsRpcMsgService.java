package com.heytap.health.rpc;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.MsgInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u001a\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/rpc/AbsRpcMsgService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "rootIntent", "", "onTaskRemoved", "(Landroid/content/Intent;)V", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "b", "(Lcom/heytap/health/rpc/RpcMsg;)V", "callingUid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "com/heytap/health/rpc/AbsRpcMsgService$msgBinder$1", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/rpc/AbsRpcMsgService$msgBinder$1;", "msgBinder", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class AbsRpcMsgService extends Service {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AbsRpcMsgService$msgBinder$1 msgBinder = new MsgInterface.Stub() { // from class: com.heytap.health.rpc.AbsRpcMsgService$msgBinder$1
        @Override // com.heytap.health.rpc.MsgInterface
        public void msgCall(RpcMsg msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.this$0.b(msg);
        }

        @Override // com.heytap.health.rpc.MsgInterface.Stub, android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.this$0.a(Binder.getCallingUid())) {
                return super.onTransact(code, data, reply, flags);
            }
            c.INSTANCE.d("Check calling app fail, callingUid=" + Binder.getCallingUid());
            if (reply == null) {
                return true;
            }
            reply.writeException(new SecurityException("Call permission not granted, callUid=" + Binder.getCallingUid()));
            return true;
        }
    };

    public abstract boolean a(int callingUid);

    public abstract void b(@NotNull RpcMsg msg);

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return this.msgBinder;
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(@Nullable Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        stopSelf();
    }
}
