package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class ho7 implements su9<IWearableListener> {
    public FileTransferTask a;

    public ho7(FileTransferTask fileTransferTask) {
        this.a = fileTransferTask;
    }

    public static ho7 a(FileTransferTask fileTransferTask) {
        return new ho7(fileTransferTask);
    }

    @Override // com.oplus.aiunit.vision.su9
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void execute(IWearableListener iWearableListener) {
        if (iWearableListener == null) {
            return;
        }
        try {
            iWearableListener.onTransferRequested(this.a);
        } catch (RemoteException e) {
            r6p.b("FileTransferRequestTask", "onTransferRequested Exception : " + e.getMessage());
        }
    }

    public String toString() {
        return "FileTransferRequestTask{mFileTransferTask=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
