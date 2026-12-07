package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.oplus.aiunit.vision.jse;
import java.io.File;

/* loaded from: classes3.dex */
final class zzbgk {
    public static File zza(Context context, String str) {
        File file = new File(context.getFilesDir(), "cross_stack_logs");
        if (!file.exists()) {
            file.mkdirs();
            File file2 = new File(context.getFilesDir(), "notification");
            if (file2.exists()) {
                zzb(file2, new File(new File(context.getFilesDir(), "cross_stack_logs"), "notification"));
            }
        }
        File file3 = new File(file, str);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        return file3;
    }

    private static void zzb(File file, File file2) {
        if (file.exists() && file.isDirectory()) {
            file2.mkdirs();
            for (File file3 : (File[]) jse.s(file.listFiles())) {
                File file4 = new File(file2, file3.getName());
                if (file3.isDirectory()) {
                    zzb(file3, file4);
                } else if (file3.isFile()) {
                    file3.renameTo(file4);
                }
            }
            file.delete();
        }
    }
}
