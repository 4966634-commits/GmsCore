package com.platform.account.webview.util;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.lm;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class WebViewDownloadManager {
    public static final Map<Long, a> a = new HashMap();
    public static DownloadReceiver b;
    public static Context c;

    public static class DownloadReceiver extends BroadcastReceiver {
        /* JADX WARN: Removed duplicated region for block: B:47:0x011a A[Catch: all -> 0x0099, Exception -> 0x009d, TRY_LEAVE, TryCatch #4 {Exception -> 0x009d, all -> 0x0099, blocks: (B:22:0x0072, B:24:0x0078, B:26:0x008d, B:33:0x00a1, B:36:0x00bf, B:40:0x00c8, B:39:0x00c6, B:44:0x00e6, B:45:0x00ea, B:46:0x0102, B:47:0x011a), top: B:67:0x0072 }] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onReceive(Context context, Intent intent) throws Throwable {
            if (intent == null || !"android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                return;
            }
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            lm.b("WebViewDownloadManager", "Download completed, id: " + longExtra);
            a aVar = (a) WebViewDownloadManager.a.remove(Long.valueOf(longExtra));
            if (aVar == null) {
                WebViewDownloadManager.e();
                return;
            }
            b bVar = aVar.a;
            if (bVar == null) {
                WebViewDownloadManager.e();
                return;
            }
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            if (downloadManager == null) {
                bVar.a(false, "DownloadManager service not available");
                WebViewDownloadManager.e();
                return;
            }
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(longExtra);
            Cursor cursor = null;
            cursor = null;
            try {
                try {
                    Cursor cursorQuery = downloadManager.query(query);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex = cursorQuery.getColumnIndex("status");
                                int columnIndex2 = cursorQuery.getColumnIndex("reason");
                                int columnIndex3 = cursorQuery.getColumnIndex("local_uri");
                                if (columnIndex == -1) {
                                    bVar.a(false, "Cannot get download status");
                                    cursorQuery.close();
                                    WebViewDownloadManager.e();
                                    return;
                                }
                                int i = cursorQuery.getInt(columnIndex);
                                lm.b("WebViewDownloadManager", "Download status: " + i);
                                if (i == 8) {
                                    String string = columnIndex3 != -1 ? cursorQuery.getString(columnIndex3) : null;
                                    if (string == null) {
                                        string = aVar.b;
                                    }
                                    lm.b("WebViewDownloadManager", "Download successful, path: " + string);
                                    bVar.a(true, string);
                                } else if (i == 16) {
                                    String str = "Download failed, reason code: " + (columnIndex2 != -1 ? cursorQuery.getInt(columnIndex2) : -1);
                                    lm.c("WebViewDownloadManager", str);
                                    bVar.a(false, str);
                                } else {
                                    String str2 = "Download in unexpected status: " + i;
                                    lm.b("WebViewDownloadManager", str2);
                                    bVar.a(false, str2);
                                }
                            } else {
                                bVar.a(false, "Download record not found");
                            }
                        } catch (Exception e) {
                            e = e;
                            cursor = cursorQuery;
                            String str3 = "Query download status error: " + e.getMessage();
                            lm.c("WebViewDownloadManager", str3);
                            bVar.a(false, str3);
                            if (cursor != null) {
                                cursor.close();
                            }
                            WebViewDownloadManager.e();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            WebViewDownloadManager.e();
                            throw th;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    WebViewDownloadManager.e();
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static class a {
        public b a;
        public String b;

        public a(b bVar, String str) {
            this.a = bVar;
            this.b = str;
        }
    }

    public interface b {
        void a(boolean z, String str);
    }

    public static void c(@NonNull Activity activity, String str, b bVar) {
        String lastPathSegment;
        lm.b("WebViewDownloadManager", "download url: " + str);
        try {
            Uri uri = Uri.parse(str);
            try {
                lastPathSegment = uri.getLastPathSegment();
            } catch (Exception e) {
                lm.c("WebViewDownloadManager", "startDownload. getLastPathSegment fail:" + e.getMessage());
                lastPathSegment = "unKnow";
            }
            DownloadManager.Request request = new DownloadManager.Request(uri);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, lastPathSegment);
            DownloadManager downloadManager = (DownloadManager) activity.getSystemService("download");
            if (downloadManager == null) {
                lm.c("WebViewDownloadManager", "DownloadManager service not available");
                if (bVar != null) {
                    bVar.a(false, "DownloadManager service not available");
                    return;
                }
                return;
            }
            d(activity.getApplicationContext());
            long jEnqueue = downloadManager.enqueue(request);
            lm.b("WebViewDownloadManager", "download enqueued with id: " + jEnqueue);
            a.put(Long.valueOf(jEnqueue), new a(bVar, Environment.DIRECTORY_DOWNLOADS + File.separator + lastPathSegment));
        } catch (Exception e2) {
            String str2 = "startDownload fail:" + e2.getMessage();
            lm.c("WebViewDownloadManager", str2);
            if (bVar != null) {
                bVar.a(false, str2);
            }
        }
    }

    public static void d(Context context) {
        if (b == null) {
            c = context.getApplicationContext();
            b = new DownloadReceiver();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    c.registerReceiver(b, intentFilter, 2);
                } else {
                    c.registerReceiver(b, intentFilter);
                }
                lm.b("WebViewDownloadManager", "DownloadReceiver registered");
            } catch (Exception e) {
                lm.c("WebViewDownloadManager", "Failed to register receiver: " + e.getMessage());
                b = null;
            }
        }
    }

    public static void e() {
        DownloadReceiver downloadReceiver;
        Context context;
        if (!a.isEmpty() || (downloadReceiver = b) == null || (context = c) == null) {
            return;
        }
        try {
            context.unregisterReceiver(downloadReceiver);
            b = null;
            c = null;
            lm.b("WebViewDownloadManager", "DownloadReceiver unregistered (no pending downloads)");
        } catch (Exception e) {
            lm.c("WebViewDownloadManager", "unregisterReceiver error: " + e.getMessage());
        }
    }
}
