package com.oplus.aiunit.vision;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.records.IRecordFileSyncListener;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ+\u0010\u0010\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0015\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/cvg;", "", "<init>", "()V", "Landroid/os/RemoteCallbackList;", "Lcom/heytap/health/watch/records/IRecordFileSyncListener;", "statusListeners", "listener", "", "k", "(Landroid/os/RemoteCallbackList;Lcom/heytap/health/watch/records/IRecordFileSyncListener;)V", CmcdData.STREAM_TYPE_LIVE, "", "fileId", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/os/RemoteCallbackList;JLcom/oplus/aiunit/vision/yn7;)V", "", "nodeId", "fileName", "e", "(Landroid/os/RemoteCallbackList;Ljava/lang/String;Ljava/lang/String;J)V", "g", "(Landroid/os/RemoteCallbackList;Ljava/lang/String;)V", "tag", "Lkotlin/Function1;", "callback", "d", "(Ljava/lang/String;Landroid/os/RemoteCallbackList;Lkotlin/jvm/functions/Function1;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class cvg {

    @NotNull
    public static final cvg a = new cvg();

    public static final Unit f(String str, String str2, long j, IRecordFileSyncListener recordFileSyncListener) throws RemoteException {
        Intrinsics.checkNotNullParameter(recordFileSyncListener, "recordFileSyncListener");
        recordFileSyncListener.onRecordDeleted(str, str2, j);
        return Unit.INSTANCE;
    }

    public static final Unit h(String str, IRecordFileSyncListener recordFileSyncListener) throws RemoteException {
        Intrinsics.checkNotNullParameter(recordFileSyncListener, "recordFileSyncListener");
        recordFileSyncListener.onStartAutoSync(str);
        return Unit.INSTANCE;
    }

    public static final Unit j(yn7 yn7Var, long j, IRecordFileSyncListener recordFileSyncListener) throws RemoteException {
        Intrinsics.checkNotNullParameter(recordFileSyncListener, "recordFileSyncListener");
        RecordFileTaskInfo recordFileTaskInfo = new RecordFileTaskInfo(null, 0, null, null, 0, 0, false, null, 0L, 511, null);
        recordFileTaskInfo.setErrorCode(yn7Var.a());
        recordFileTaskInfo.setFileName(yn7Var.b());
        recordFileTaskInfo.setFileId(j);
        recordFileTaskInfo.setProgress(yn7Var.f());
        recordFileTaskInfo.setFileSize(yn7Var.c());
        recordFileTaskInfo.setTaskId(yn7Var.h());
        recordFileTaskInfo.setNodeId(yn7Var.e());
        recordFileTaskInfo.setReceiveTask(yn7Var.j());
        recordFileSyncListener.onStatusChanged(recordFileTaskInfo);
        return Unit.INSTANCE;
    }

    public final void d(String tag, RemoteCallbackList<IRecordFileSyncListener> statusListeners, Function1<? super IRecordFileSyncListener, Unit> callback) {
        try {
            int iBeginBroadcast = statusListeners.beginBroadcast();
            a4h.d("RemoteListener", tag + " listener count " + iBeginBroadcast + " ");
            for (int i = 0; i < iBeginBroadcast; i++) {
                IInterface broadcastItem = statusListeners.getBroadcastItem(i);
                Intrinsics.checkNotNullExpressionValue(broadcastItem, "getBroadcastItem(...)");
                callback.invoke(broadcastItem);
            }
            statusListeners.finishBroadcast();
        } catch (Exception e) {
            a4h.b("RemoteListener", tag + ":" + e.getMessage());
        }
    }

    public final void e(@NotNull RemoteCallbackList<IRecordFileSyncListener> statusListeners, @NotNull final String nodeId, @NotNull final String fileName, final long fileId) {
        Intrinsics.checkNotNullParameter(statusListeners, "statusListeners");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        d("notifyRecordDeleted", statusListeners, new Function1() { // from class: com.oplus.aiunit.vision.zug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cvg.f(nodeId, fileName, fileId, (IRecordFileSyncListener) obj);
            }
        });
    }

    public final void g(@NotNull RemoteCallbackList<IRecordFileSyncListener> statusListeners, @NotNull final String nodeId) {
        Intrinsics.checkNotNullParameter(statusListeners, "statusListeners");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        d("notifyStartAutoSync", statusListeners, new Function1() { // from class: com.oplus.aiunit.vision.bvg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cvg.h(nodeId, (IRecordFileSyncListener) obj);
            }
        });
    }

    public final void i(@NotNull RemoteCallbackList<IRecordFileSyncListener> statusListeners, final long fileId, @NotNull final yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(statusListeners, "statusListeners");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        d("notifyStatusChanged", statusListeners, new Function1() { // from class: com.oplus.aiunit.vision.avg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cvg.j(fileTaskInfo, fileId, (IRecordFileSyncListener) obj);
            }
        });
    }

    public final void k(@NotNull RemoteCallbackList<IRecordFileSyncListener> statusListeners, @NotNull IRecordFileSyncListener listener) {
        Intrinsics.checkNotNullParameter(statusListeners, "statusListeners");
        Intrinsics.checkNotNullParameter(listener, "listener");
        a4h.a("RemoteListener", "register listener " + listener);
        statusListeners.register(listener);
    }

    public final void l(@NotNull RemoteCallbackList<IRecordFileSyncListener> statusListeners, @NotNull IRecordFileSyncListener listener) {
        Intrinsics.checkNotNullParameter(statusListeners, "statusListeners");
        Intrinsics.checkNotNullParameter(listener, "listener");
        a4h.a("RemoteListener", "unregister listener " + listener);
        statusListeners.unregister(listener);
    }
}
