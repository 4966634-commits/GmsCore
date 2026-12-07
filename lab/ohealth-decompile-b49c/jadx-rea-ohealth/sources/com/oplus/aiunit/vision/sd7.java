package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class sd7 {
    public static synchronized void a(FileTransferTask fileTransferTask) {
        if (fileTransferTask == null) {
            r6p.b("FTUtils", "checkFileInfo: FileTransferTask is null");
            return;
        }
        if (fileTransferTask.isChecked()) {
            r6p.d("FTUtils", "checkFileInfo: has checked");
            return;
        }
        int errorCode = fileTransferTask.getErrorCode();
        r6p.d("FTUtils", "checkFileInfo: " + fileTransferTask + ",errorCode=" + errorCode);
        io7.a().c(fileTransferTask.getNodeId(), fileTransferTask.getTaskId());
        if (fileTransferTask.isReceiveTask() && errorCode == 0) {
            String tempFilePath = fileTransferTask.getTempFilePath();
            if (TextUtils.isEmpty(tempFilePath)) {
                r6p.b("FTUtils", "checkFileInfo: tempFilePath is empty");
            } else {
                byte[] md5 = fileTransferTask.getMD5();
                int fileSize = fileTransferTask.getFileSize();
                byte[] bArrA = u6b.a(tempFilePath);
                long length = new File(tempFilePath).length();
                if (length != fileSize) {
                    r6p.b("FTUtils", "checkFileInfo: check size error remote size=" + fileSize + ",local size=" + length);
                    errorCode = 512;
                } else {
                    if (bArrA == null || bArrA.length == 0) {
                        r6p.b("FTUtils", "checkFileInfo: localMD5 is empty");
                    } else if (!Arrays.equals(md5, bArrA)) {
                        r6p.b("FTUtils", "checkFileInfo: check crc error remote md5=" + im8.a(md5) + ",local localMD5=" + im8.a(bArrA));
                    }
                    errorCode = 508;
                }
                if (errorCode == 0) {
                    if (b(tempFilePath, fileTransferTask.getFinalSavePath())) {
                        r6p.a("FTUtils", "checkFileInfo check success " + fileTransferTask.getTransferId());
                    } else {
                        r6p.a("FTUtils", "checkFileInfo: rename fail");
                        errorCode = 511;
                    }
                }
            }
        } else {
            File file = new File(fileTransferTask.getTempFilePath());
            if (file.exists()) {
                r6p.a("FTUtils", "checkFileInfo: delete tempFile " + file.delete() + " ,taskId" + fileTransferTask.getTransferId());
            }
        }
        fileTransferTask.setChecked(true);
        fileTransferTask.setErrorCode(errorCode);
    }

    public static boolean b(String str, String str2) {
        boolean zRenameTo = new File(str).renameTo(new File(str2));
        r6p.a("FTUtils", "renameTo: from " + str + " to " + str2 + " : " + zRenameTo);
        return zRenameTo;
    }
}
