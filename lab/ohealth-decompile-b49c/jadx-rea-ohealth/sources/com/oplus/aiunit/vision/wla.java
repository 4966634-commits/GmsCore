package com.oplus.aiunit.vision;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.log.dto.TraceConfigDto;
import com.oplus.aiunit.vision.mp7;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class wla {

    public class a implements Runnable {
        public final /* synthetic */ String i;
        public final /* synthetic */ mp7.c j;

        /* renamed from: com.oplus.aiunit.vision.wla$a$a, reason: collision with other inner class name */
        public class C0582a implements mp7.c {
            public final /* synthetic */ TraceConfigDto a;

            public C0582a(TraceConfigDto traceConfigDto) {
                this.a = traceConfigDto;
            }

            @Override // com.oplus.aiunit.vision.mp7.c
            public void a(int i, String str) {
                mp7.c cVar = a.this.j;
                if (cVar != null) {
                    cVar.a(i, str);
                }
            }

            @Override // com.oplus.aiunit.vision.mp7.c
            public void b(int i, File file) {
                if (a.this.j != null) {
                    Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils onZipOk uploadCode : " + i);
                    Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils onZipOk file size : " + file.length());
                    Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils onZipOk file info : " + file.getAbsolutePath());
                    File fileF = fp7.f("act_" + this.a.getTraceId() + "", file);
                    if (fileF.exists() && fileF.isFile() && fileF.length() > 0) {
                        a.this.j.b(i, fileF);
                        return;
                    }
                    Log.e("HLog_KitUploadHelper", "granteKitUploadZipFils rename file failure");
                    mp7.c cVar = a.this.j;
                    if (cVar != null) {
                        cVar.a(-103, "");
                    }
                }
            }
        }

        public a(String str, mp7.c cVar) {
            this.i = str;
            this.j = cVar;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            TraceConfigDto traceConfigDtoB = wlm.b(this.i);
            if (traceConfigDtoB == null) {
                mp7.c cVar = this.j;
                if (cVar != null) {
                    cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "没有匹配的文件");
                    return;
                }
                return;
            }
            Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils TraceConfigDto : " + traceConfigDtoB);
            String strG = cnh.a().g("opush-nx-dir");
            if (!wla.c(strG)) {
                Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils zipLogPath verify failure ");
                mp7.c cVar2 = this.j;
                if (cVar2 != null) {
                    cVar2.a(ErrorInfo.ENV_ERROR_NO_HOST, "没有匹配的文件");
                    return;
                }
                return;
            }
            String str = strG + File.separator + ".zip";
            Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils zipLogPath : " + str);
            Intent intent = new Intent("com.heytap.log.brd.action.HLOG_FLUSH");
            if (ll0.b() != null) {
                intent.setPackage(ll0.b().getPackageName());
                intent.putExtra(DBDataCollection.BUSINESS, traceConfigDtoB.getBusiness());
                ll0.b().sendBroadcast(intent);
            }
            try {
                Thread.sleep(z0b.a * 2);
            } catch (InterruptedException unused) {
            }
            long maxLogSize = traceConfigDtoB.getMaxLogSize() * 1048576;
            if (maxLogSize < 1048576) {
                maxLogSize = 10485760;
            }
            String business = traceConfigDtoB.getBusiness();
            long beginTime = traceConfigDtoB.getBeginTime();
            long endTime = traceConfigDtoB.getEndTime();
            String strE = fp7.e(traceConfigDtoB, strG);
            mp7.f(business, beginTime, endTime, strE, str, traceConfigDtoB.getTraceId() + "", maxLogSize, new C0582a(traceConfigDtoB));
        }
    }

    public static void b(String str, mp7.c cVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (ll0.t()) {
                Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils system app can not support kit mode !");
                return;
            }
            Log.d("HLog_KitUploadHelper", "granteKitUploadZipFils jsonConfig : " + str);
            Executors.newSingleThreadExecutor().execute(new a(str, cVar));
        } catch (Throwable th) {
            Log.e("HLog_KitUploadHelper", "granteKitUploadZipFils Throwable : " + th.getMessage());
        }
    }

    public static boolean c(String str) {
        return !TextUtils.isEmpty(str) && str.contains("cache") && str.contains("HeyTap") && str.contains("HLog_file");
    }
}
