package com.heytap.health.devicemanagerimpl.host;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanagerimpl.processor.TryConnectService;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.health.apiprovider.ClientManager;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JA\u0010\f\u001a\u00020\n\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0014\b\u0004\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0084\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u0016H\u0015¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/HDM0Heytap;", "Lcom/heytap/health/devicemanager/manager/IDeviceManager$Stub;", "Lcom/oplus/health/apiprovider/ClientManager$b;", "<init>", "()V", "Landroid/os/IInterface;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/RemoteCallbackList;", "callList", "Lkotlin/Function1;", "", "block", "remoteCallbackListForEach", "(Landroid/os/RemoteCallbackList;Lkotlin/jvm/functions/Function1;)V", "", "sNodeId", "oNodeId", "", "isIdenticalNode", "(Ljava/lang/String;Ljava/lang/String;)Z", "Ljava/io/PrintWriter;", "writer", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "doDump", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/Executor;", "mDispatchThread", "Ljava/util/concurrent/Executor;", "getMDispatchThread", "()Ljava/util/concurrent/Executor;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class HDM0Heytap extends IDeviceManager.Stub implements ClientManager.b {

    @NotNull
    private final String TAG = "D0Heytap";

    @NotNull
    private final Executor mDispatchThread;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/devicemanagerimpl/host/HDM0Heytap$a", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nHDM0Heytap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDM0Heytap.kt\ncom/heytap/health/devicemanagerimpl/host/HDM0Heytap$remoteCallbackListForEach$1\n*L\n1#1,92:1\n*E\n"})
    public static final class b implements Runnable {
        public final /* synthetic */ RemoteCallbackList<T> i;
        public final /* synthetic */ Function1<T, Unit> j;
        public final /* synthetic */ HDM0Heytap k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(RemoteCallbackList<T> remoteCallbackList, Function1<? super T, Unit> function1, HDM0Heytap hDM0Heytap) {
            this.i = remoteCallbackList;
            this.j = function1;
            this.k = hDM0Heytap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                int iBeginBroadcast = this.i.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    Function1<T, Unit> function1 = this.j;
                    IInterface broadcastItem = this.i.getBroadcastItem(i);
                    Intrinsics.checkNotNullExpressionValue(broadcastItem, "getBroadcastItem(...)");
                    function1.invoke(broadcastItem);
                }
            } catch (RemoteException e) {
                gp4.b(this.k.TAG, "remoteCallbackListForEach error " + e.getMessage());
            } finally {
                this.i.finishBroadcast();
            }
        }
    }

    public HDM0Heytap() {
        jf8.a().bindService(new Intent(jf8.a(), (Class<?>) TryConnectService.class), new a(), 1);
        ClientManager.getInstance().addDumpables(this);
        ExecutorService executorServiceE = iw8.e("D0Heytap");
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        this.mDispatchThread = executorServiceE;
    }

    @CallSuper
    public void doDump(@Nullable PrintWriter writer, @Nullable String[] param) {
    }

    @Override // com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@Nullable PrintWriter writer, @Nullable String[] param) {
        if (ml0.n()) {
            try {
                doDump(writer, param);
            } catch (Exception unused) {
            }
        }
    }

    @NotNull
    public final Executor getMDispatchThread() {
        return this.mDispatchThread;
    }

    public final boolean isIdenticalNode(@Nullable String sNodeId, @Nullable String oNodeId) {
        if (TextUtils.isEmpty(sNodeId) || TextUtils.isEmpty(oNodeId)) {
            return false;
        }
        Intrinsics.checkNotNull(sNodeId);
        Locale locale = Locale.ROOT;
        String lowerCase = sNodeId.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Intrinsics.checkNotNull(oNodeId);
        String lowerCase2 = oNodeId.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return TextUtils.equals(lowerCase, lowerCase2);
    }

    public final <T extends IInterface> void remoteCallbackListForEach(@NotNull RemoteCallbackList<T> callList, @NotNull Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(callList, "callList");
        Intrinsics.checkNotNullParameter(block, "block");
        this.mDispatchThread.execute(new b(callList, block, this));
    }
}
