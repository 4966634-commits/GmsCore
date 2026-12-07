package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class co7 implements su9<IWearableListener> {
    public final FileTransferTask a;

    public co7(FileTransferTask fileTransferTask) {
        this.a = fileTransferTask;
    }

    public static co7 a(FileTransferTask fileTransferTask) {
        return new co7(fileTransferTask);
    }

    @Override // com.oplus.aiunit.vision.su9
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void execute(IWearableListener iWearableListener) {
        if (iWearableListener == null) {
            return;
        }
        try {
            if (!this.a.isChecked() && this.a.isReceiveTask()) {
                iWearableListener.checkFileInfo(this.a);
                eo7.e().i(this.a.getTaskId(), this.a.getErrorCode());
            }
        } catch (RemoteException e) {
            r6p.b("FileTransferCompleteTas", "receiveFileComplete RemoteException: " + e.getMessage());
        }
        try {
            iWearableListener.onTransferComplete(this.a);
        } catch (RemoteException e2) {
            r6p.b("FileTransferCompleteTas", "onTransferComplete RemoteException: " + e2.getMessage());
        }
    }

    public String toString() {
        return "FileTransferCompleteTask{mFileTransferTask=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
