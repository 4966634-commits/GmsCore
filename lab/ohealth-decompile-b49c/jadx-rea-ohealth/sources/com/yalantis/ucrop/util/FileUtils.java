package com.yalantis.ucrop.util;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes12.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    private FileUtils() {
    }

    public static long copyFile(@NonNull String str, @NonNull String str2) throws Exception {
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        if (str.equalsIgnoreCase(str2)) {
            return 0L;
        }
        FileChannel fileChannel = null;
        try {
            channel2 = new FileInputStream(new File(str)).getChannel();
            try {
                channel = new FileOutputStream(new File(str2)).getChannel();
            } catch (Throwable th2) {
                th = th2;
                channel = null;
            }
        } catch (Throwable th3) {
            th = th3;
            channel = null;
        }
        try {
            long jTransferTo = channel2.transferTo(0L, channel2.size(), channel);
            channel2.close();
            channel2.close();
            if (channel != null) {
                channel.close();
            }
            return jTransferTo;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = channel2;
            if (fileChannel != null) {
                fileChannel.close();
            }
            if (channel == null) {
                throw th;
            }
            channel.close();
            throw th;
        }
    }
}
