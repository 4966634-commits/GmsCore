package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/v6d;", "", "<init>", "()V", "", "firmwareUrl", "Ljava/io/File;", "d", "(Ljava/lang/String;)Ljava/io/File;", "", "b", "(Ljava/lang/String;)V", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/device/ota/bean/OTAVersion;)Z", Constants.KEY_WEB_URL, "f", "(Ljava/lang/String;)Ljava/lang/String;", "e", "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "c", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class v6d {

    @NotNull
    public static final v6d a = new v6d();

    @JvmStatic
    public static final void b(@Nullable String firmwareUrl) {
        try {
            if (TextUtils.isEmpty(firmwareUrl)) {
                return;
            }
            v6d v6dVar = a;
            File fileC = v6dVar.c(firmwareUrl);
            if (fileC != null && fileC.exists() && !fileC.delete() && fileC.exists()) {
                f2b.g("OTADownloadHelp", "failed to delete ota file: " + fileC.getAbsolutePath());
            }
            String str = gz3.a;
            Intrinsics.checkNotNull(firmwareUrl);
            File file = new File(str, v6dVar.g(firmwareUrl));
            if (file.exists()) {
                hp7.i(file);
                f2b.c("OTADownloadHelp", "deleted unzip dir: " + file.getAbsolutePath());
            }
        } catch (Exception e) {
            f2b.g("OTADownloadHelp", e.getMessage());
        }
    }

    @JvmStatic
    @Nullable
    public static final File d(@Nullable String firmwareUrl) {
        File fileC = a.c(firmwareUrl);
        if (fileC == null || !fileC.exists()) {
            return null;
        }
        f2b.c("OTADownloadHelp", "otaUpdate locafile = " + fileC.getAbsolutePath());
        return fileC;
    }

    @JvmStatic
    public static final boolean h(@Nullable OTAVersion otaVersion) {
        if (otaVersion == null) {
            f2b.g("OTADownloadHelp", "updateOTAFileVersion with otaVersion is null");
            return false;
        }
        v6d v6dVar = a;
        String firmwareUrl = otaVersion.firmwareUrl;
        Intrinsics.checkNotNullExpressionValue(firmwareUrl, "firmwareUrl");
        String strF = v6dVar.f(firmwareUrl);
        try {
            b7d b7dVar = new b7d();
            b7dVar.a = 1;
            b7dVar.b = otaVersion.otaVersion;
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(gz3.a, strF), "r");
            b7dVar.d = randomAccessFile;
            b7dVar.c = randomAccessFile.length();
            ArrayList arrayList = new ArrayList();
            otaVersion.fileList = arrayList;
            arrayList.add(b7dVar);
            return true;
        } catch (Exception e) {
            f2b.g("OTADownloadHelp", e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0109 A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:17:0x008e, B:19:0x0097, B:20:0x009b, B:22:0x00a1, B:24:0x00ad, B:26:0x00e1, B:28:0x00fb, B:30:0x0101, B:33:0x0109, B:35:0x0123, B:38:0x012b), top: B:53:0x008e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@Nullable String firmwareUrl) {
        f2b.c("OTADownloadHelp", "start to actionAfterDownload");
        boolean z = false;
        if (TextUtils.isEmpty(firmwareUrl)) {
            f2b.g("OTADownloadHelp", "actionAfterDownload with empty firmwareUrl");
            return false;
        }
        Intrinsics.checkNotNull(firmwareUrl);
        String strF = f(firmwareUrl);
        String strE = e(firmwareUrl);
        String strG = g(firmwareUrl);
        f2b.c("OTADownloadHelp", "otaFileName: " + strF + ", zip: " + strE + ", unzipDir: " + strG);
        String str = gz3.a;
        File file = new File(str, strG);
        File file2 = new File(str, strE);
        File file3 = new File(str, strF);
        if (file.exists()) {
            hp7.i(file);
        }
        if (!file.mkdirs() && !file.exists()) {
            f2b.g("OTADownloadHelp", "failed to create unzip dir: " + file.getAbsolutePath());
            return false;
        }
        if (file2.exists()) {
            try {
                u1q.h(file2, file);
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (true) {
                        if (it.hasNext()) {
                            File file4 = (File) it.next();
                            if (!file4.isDirectory()) {
                                f2b.c("OTADownloadHelp", "rename: " + file4.getPath() + " -> " + file3.getPath() + ", targetExists=" + file3.exists());
                                if (file3.exists()) {
                                    boolean zDelete = file3.delete();
                                    f2b.c("OTADownloadHelp", "delete existing target result: " + zDelete);
                                    if (zDelete || !file3.exists()) {
                                        boolean zRenameTo = file4.renameTo(file3);
                                        f2b.c("OTADownloadHelp", "rename result: " + zRenameTo);
                                        if (zRenameTo && file3.exists()) {
                                            z = true;
                                        } else {
                                            f2b.g("OTADownloadHelp", "rename failed, sourceExists=" + file4.exists() + ", targetExists=" + file3.exists());
                                        }
                                    } else {
                                        f2b.g("OTADownloadHelp", "failed to delete existing ota file before rename");
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            } catch (Exception e) {
                f2b.g("OTADownloadHelp", e.getMessage());
            }
        } else {
            f2b.g("OTADownloadHelp", "download zip not found: " + file2.getAbsolutePath());
        }
        if (z) {
            f2b.c("OTADownloadHelp", "success, delete download file");
            hp7.i(file2);
        }
        if (file.exists()) {
            hp7.i(file);
        }
        File file5 = new File(gz3.a, "unzip");
        if (file5.exists()) {
            hp7.i(file5);
        }
        f2b.c("OTADownloadHelp", "stop to actionAfterDownload with result: " + z);
        return z;
    }

    public final File c(String url) {
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        String str = gz3.a;
        Intrinsics.checkNotNull(url);
        File file = new File(str, f(url));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    @NotNull
    public final String e(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return rbo.b(url) + ".zip";
    }

    @NotNull
    public final String f(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return rbo.b(url) + ".bin";
    }

    @NotNull
    public final String g(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return "unzip_" + rbo.b(url);
    }
}
