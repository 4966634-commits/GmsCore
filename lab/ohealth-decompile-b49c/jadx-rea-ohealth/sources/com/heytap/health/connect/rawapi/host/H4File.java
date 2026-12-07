package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.IHFileListener;
import com.heytap.health.connect.rawapi.host.H4File;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.l6p;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.WearableApiManager;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H4File;", "Lcom/heytap/health/connect/rawapi/host/H3Message;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "TAG", "sendFile", IDeviceEvent.FLAG_MAC, "type", "serviceId", "", "filePath", "fileUri", "Landroid/net/Uri;", "receiveFile", "", "taskId", "receiveFileName", "rejectFile", "", "cancelFile", "addAllListener", "listener", "Lcom/heytap/health/connect/rawapi/IHFileListener;", "removeAllListener", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class H4File extends H3Message {

    @NotNull
    private final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H4File(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
        this.TAG = "H4File";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean receiveFile$lambda$0(H4File h4File, String str, int i, String str2, String str3, String str4) {
        return h4File.getMOlink().u().receiveFile(str, i, str2, str3, str4);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void addAllListener(@NotNull IHFileListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.D(listener);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void cancelFile(@NotNull String taskId) throws RemoteException {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (StringsKt.startsWith$default(taskId, "Oaf_", false, 2, (Object) null)) {
            getMOaf().k.cancelFile(taskId);
        } else {
            getMOlink().u().cancelFile(getMPkgName(), taskId);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean receiveFile(@Nullable String taskId, @NotNull String receiveFileName) {
        Intrinsics.checkNotNullParameter(receiveFileName, "receiveFileName");
        if (taskId == null) {
            return false;
        }
        return StringsKt.startsWith$default(taskId, "Oaf_", false, 2, (Object) null) ? getMOaf().k.receiveFile(taskId, receiveFileName) : l6p.e(getMContext(), taskId, receiveFileName, new l6p.a() { // from class: com.oplus.aiunit.vision.dl8
            @Override // com.oplus.aiunit.vision.l6p.a
            public final boolean receiveFile(String str, int i, String str2, String str3, String str4) {
                return H4File.receiveFile$lambda$0(this.a, str, i, str2, str3, str4);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void rejectFile(@NotNull String taskId) throws RemoteException {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (StringsKt.startsWith$default(taskId, "Oaf_", false, 2, (Object) null)) {
            getMOaf().k.rejectFile(taskId);
        } else {
            getMOlink().u().rejectFile(getMPkgName(), taskId);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void removeAllListener(@NotNull IHFileListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.K(listener);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @Nullable
    public String sendFile(@NotNull String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri) throws RemoteException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!ConnectManager.a.E(mac)) {
            return getMOaf().k.sendFile(mac, type, serviceId, filePath, fileUri);
        }
        FileTransferTask fileTransferTaskB = l6p.b(getMContext(), mac, type, serviceId, filePath, fileUri);
        if (fileTransferTaskB == null) {
            r6p.k(this.TAG, "sendFile: task is null");
            return null;
        }
        FileTransferTask fileTransferTaskOlinkSendFile = getMOlink().u().olinkSendFile(getMPkgName(), fileTransferTaskB);
        if (fileTransferTaskOlinkSendFile != null) {
            return fileTransferTaskOlinkSendFile.getTaskId();
        }
        r6p.k(this.TAG, "sendFile: failed");
        return null;
    }
}
