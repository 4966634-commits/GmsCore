package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.health.apiprovider.ClientManager;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.io.IOException;

/* loaded from: classes12.dex */
public class l6p implements ClientManager.d {

    public interface a {
        boolean receiveFile(String str, int i, String str2, String str3, String str4) throws RemoteException;
    }

    public static FileTransferTask b(Context context, String str, String str2, int i, String str3, Uri uri) {
        String strD = v6p.d(context, str3);
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        File file = new File(strD);
        if (!file.exists()) {
            r6p.b("WearableClient", "File does not exist");
            return null;
        }
        if (file.isDirectory()) {
            r6p.b("WearableClient", "File is a directory");
            return null;
        }
        if (file.length() == 0) {
            r6p.b("WearableClient", "File length is 0");
            return null;
        }
        Uri uriG = v6p.g(context, strD, 1);
        String string = uriG != null ? uriG.toString() : null;
        int length = (int) file.length();
        byte[] bArrB = uri != null ? u6b.b(context, uri) : u6b.a(strD);
        FileTransferTask fileTransferTask = new FileTransferTask();
        fileTransferTask.setUri(str2);
        fileTransferTask.setFileName(file.getName());
        fileTransferTask.setFilePath(string);
        fileTransferTask.setMD5(bArrB);
        fileTransferTask.setFileSize(length);
        fileTransferTask.setNodeId(str);
        fileTransferTask.setServiceId(i);
        fileTransferTask.setReceiveTask(false);
        fileTransferTask.setFileAndroidUri(uri);
        return fileTransferTask;
    }

    public static boolean e(Context context, String str, @Nullable String str2, a aVar) throws IOException {
        boolean zCreateNewFile;
        Uri uriG;
        Uri uri;
        int i;
        String string;
        r6p.a("WearableClient", "receiveFile: taskId=" + str + " filePath=" + str2);
        File file = null;
        if (TextUtils.isEmpty(str2)) {
            r6p.b("WearableClient", "receiveFile: filePath is empty");
            i = 513;
            string = null;
        } else {
            File file2 = new File(str2);
            boolean zIsDirectory = file2.isDirectory();
            int i2 = ScreenMirrorSportProto.DataType.DETAIL_MAX_ROTATIONS_PER_MINUTE_VALUE;
            if (zIsDirectory) {
                r6p.b("WearableClient", "receiveFile: filePath is directory");
            } else {
                File parentFile = file2.getParentFile();
                if (parentFile == null) {
                    r6p.b("WearableClient", "receiveFile: rcvFile parent is null");
                } else if (parentFile.exists() || parentFile.mkdirs()) {
                    i2 = 0;
                } else {
                    r6p.b("WearableClient", "receiveFile: rcvFile parent mkdirs error");
                    i2 = 522;
                }
            }
            File file3 = new File(v6p.c(str, str2));
            if (i2 == 0) {
                try {
                    zCreateNewFile = file3.createNewFile();
                } catch (IOException e) {
                    r6p.b("WearableClient", "receiveFile: IOException: " + e.getMessage());
                    zCreateNewFile = false;
                    i2 = 522;
                }
                if (!zCreateNewFile) {
                    r6p.b("WearableClient", "receiveFile: rcvFile create tempFile error");
                } else if (file3.canWrite()) {
                    try {
                        uriG = v6p.g(context, file3.getAbsolutePath(), 2);
                    } catch (IllegalArgumentException e2) {
                        r6p.b("WearableClient", "receiveFile: rcvFile tempFileUri exception " + e2.getMessage());
                        uriG = null;
                        i2 = 522;
                    }
                    if (uriG == null) {
                        r6p.b("WearableClient", "receiveFile: rcvFile create tempFileUri error ");
                        uri = uriG;
                        i = 522;
                    } else {
                        int i3 = i2;
                        uri = uriG;
                        i = i3;
                    }
                } else {
                    r6p.b("WearableClient", "receiveFile: rcvFile tempFile can not write");
                }
                uri = null;
                i = 522;
            } else {
                i = i2;
                uri = null;
            }
            if (i != 0) {
                r6p.k("WearableClient", "receiveFile: failed, delete temp file " + file3.delete());
            }
            string = uri != null ? uri.toString() : null;
            file = file3;
        }
        try {
            boolean zReceiveFile = aVar.receiveFile(context.getPackageName(), i, str, string, str2);
            if (!zReceiveFile && file != null) {
                r6p.d("WearableClient", "receiveFile: failed, delete temp file" + file.delete());
            }
            return zReceiveFile;
        } catch (RemoteException e3) {
            r6p.b("WearableClient", "receiveFile: RemoteException: " + e3.getMessage());
            return false;
        }
    }
}
