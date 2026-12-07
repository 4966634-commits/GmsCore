package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.mp7;
import java.io.File;

/* loaded from: classes2.dex */
public class e1b {
    public static final String a = "e1b";

    public class a implements mp7.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ c1b c;

        public a(Context context, String str, c1b c1bVar) {
            this.a = context;
            this.b = str;
            this.c = c1bVar;
        }

        @Override // com.oplus.aiunit.vision.mp7.c
        public void a(int i, String str) {
            c1b c1bVar = this.c;
            if (c1bVar != null) {
                c1bVar.b(i, str);
            }
        }

        @Override // com.oplus.aiunit.vision.mp7.c
        public void b(int i, File file) {
            MspLog.d(e1b.a, "onZipOk:" + file.getAbsolutePath());
            Uri uriB = e1b.b(this.a, this.b, file);
            c1b c1bVar = this.c;
            if (c1bVar != null) {
                c1bVar.a(i, uriB.toString(), file);
            }
        }
    }

    public static Uri b(Context context, String str, File file) {
        String str2 = a;
        MspLog.d(str2, "getGrantFileUri:" + str);
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".hlog.FILEPROVIDER", file);
        context.grantUriPermission(str, uriForFile, 1);
        MspLog.d(str2, "contentUri:" + uriForFile.toString());
        return uriForFile;
    }

    public static void c(Context context, String str, String str2, String str3, c1b c1bVar) {
    }

    public static void d(Context context, String str, String str2, String str3, c1b c1bVar) {
        wla.b(str2, new a(context, str3, c1bVar));
    }
}
