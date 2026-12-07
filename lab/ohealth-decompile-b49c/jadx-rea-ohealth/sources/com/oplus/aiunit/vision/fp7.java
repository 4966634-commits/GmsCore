package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.log.dto.TraceConfigDto;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes2.dex */
public class fp7 {
    public static byte[] a(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (FileNotFoundException | IOException unused) {
            return null;
        }
    }

    public static byte[] b(String str) {
        return a(d(str));
    }

    public static File c(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static File d(String str) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException unused) {
            return null;
        }
    }

    public static String e(TraceConfigDto traceConfigDto, String str) {
        if (traceConfigDto == null || TextUtils.isEmpty(traceConfigDto.getKeyWords())) {
            return str;
        }
        return str + File.separator + "kws";
    }

    public static File f(String str, File file) {
        if (file == null) {
            return null;
        }
        String str2 = str + "_" + file.length() + "_" + file.getName();
        File file2 = new File(file.getAbsolutePath().replace(file.getName(), "") + str2);
        if (!file.renameTo(file2)) {
            return file;
        }
        file.delete();
        return file2;
    }
}
