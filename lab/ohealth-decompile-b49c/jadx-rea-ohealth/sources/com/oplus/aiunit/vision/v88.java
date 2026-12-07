package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes8.dex */
public class v88 {
    public static String a(String str, int i) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str) || i == -1) {
            return FileTransferTask.ERROR_TASK_ID;
        }
        String str2 = str + "#" + i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str2.getBytes(StandardCharsets.UTF_8));
            return "Oaf_" + im8.a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            r6p.b("FileTransferTask", "generateTaskId: can not get MD5 MessageDigest");
            return null;
        }
    }
}
