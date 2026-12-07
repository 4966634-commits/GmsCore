package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteCallbackList;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.IHFileListener;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/uma;", "Lcom/oplus/aiunit/vision/qma;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/connect/rawapi/IHFileListener;", "listener", "", "D", "(Lcom/heytap/health/connect/rawapi/IHFileListener;)V", "K", "Lcom/oplus/wearable/linkservice/sdk/internal/file/FileTransferTask;", "task", "I", "(Lcom/oplus/wearable/linkservice/sdk/internal/file/FileTransferTask;)V", "G", ExifInterface.LONGITUDE_EAST, "Landroid/os/RemoteCallbackList;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/os/RemoteCallbackList;", "mFileCbHolder", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class uma extends qma {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<IHFileListener> mFileCbHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uma(@NotNull Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mFileCbHolder = new RemoteCallbackList<>();
    }

    public static final void F(uma umaVar, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = umaVar.mFileCbHolder.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IHFileListener) umaVar.mFileCbHolder.getBroadcastItem(i)).onTransferComplete(fileTransferTask);
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notifyTransferComplete: ex " + e);
            }
        }
        umaVar.mFileCbHolder.finishBroadcast();
    }

    public static final void H(uma umaVar, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = umaVar.mFileCbHolder.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IHFileListener) umaVar.mFileCbHolder.getBroadcastItem(i)).onTransferProgress(fileTransferTask);
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notifyTransferProgress: ex " + e);
            }
        }
        umaVar.mFileCbHolder.finishBroadcast();
    }

    public static final void J(uma umaVar, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = umaVar.mFileCbHolder.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IHFileListener) umaVar.mFileCbHolder.getBroadcastItem(i)).onTransferRequested(fileTransferTask);
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notifyTransferRequested: ex " + e);
            }
        }
        umaVar.mFileCbHolder.finishBroadcast();
    }

    public final void D(@NotNull IHFileListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "addFileListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mFileCbHolder.register(listener);
    }

    public final void E(@NotNull final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.sma
            @Override // java.lang.Runnable
            public final void run() {
                uma.F(this.i, task);
            }
        });
    }

    public final void G(@NotNull final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.tma
            @Override // java.lang.Runnable
            public final void run() {
                uma.H(this.i, task);
            }
        });
    }

    public final void I(@NotNull final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.rma
            @Override // java.lang.Runnable
            public final void run() {
                uma.J(this.i, task);
            }
        });
    }

    public final void K(@NotNull IHFileListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "removeFileListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mFileCbHolder.unregister(listener);
    }
}
