package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/lho;", "", "<init>", "()V", "", "name", "g", "(Ljava/lang/String;)Ljava/lang/String;", "e", "()Ljava/lang/String;", "saveName", "d", "Landroid/content/Context;", "context", "tempPath", "savePath", "", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "", "f", "(Landroid/content/Context;Ljava/lang/String;)V", "deleteTemp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Z)Z", "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class lho {

    @NotNull
    public static final lho a = new lho();

    public final boolean a(String tempPath, String savePath, boolean deleteTemp) {
        try {
            File file = new File(savePath);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(new File(tempPath));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    ByteStreamsKt.copyTo$default(fileInputStream, fileOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (!deleteTemp) {
                        return true;
                    }
                    new File(tempPath).delete();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            f2b.g("VideoFileManager", "copyToLegacyPath failed: " + e.getMessage());
            return false;
        }
    }

    public final boolean b(Context context, String tempPath, String savePath) throws FileNotFoundException {
        File file = new File(tempPath);
        if (!file.exists()) {
            return false;
        }
        String name = new File(savePath).getName();
        String str = Environment.DIRECTORY_DCIM + File.separator + "HeytapHealth";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", name);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("relative_path", str);
        contentValues.put("is_pending", (Integer) 1);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Video.Media.getContentUri("external_primary"), contentValues);
        if (uriInsert == null) {
            return false;
        }
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                return false;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", (Integer) 0);
                    context.getContentResolver().update(uriInsert, contentValues2, null, null);
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            f2b.g("VideoFileManager", "copyToMediaStore failed: " + e.getMessage());
            return false;
        }
    }

    public final boolean c(@NotNull Context context, @NotNull String tempPath, @NotNull String savePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempPath, "tempPath");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        if (!b(context, tempPath, savePath)) {
            return a(tempPath, savePath, true);
        }
        new File(tempPath).delete();
        return true;
    }

    @NotNull
    public final String d(@NotNull String saveName) {
        Intrinsics.checkNotNullParameter(saveName, "saveName");
        String strG = g(saveName);
        File file = new File(strG);
        if (file.exists()) {
            file.delete();
            return strG;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        return strG;
    }

    @NotNull
    public final String e() {
        String path;
        File parentFile;
        Context contextA = jf8.a();
        File externalCacheDir = contextA.getExternalCacheDir();
        if (externalCacheDir == null || (path = externalCacheDir.getPath()) == null) {
            path = contextA.getCacheDir().getPath();
        }
        String str = path + "/track/dynamic_track_temp_" + System.currentTimeMillis() + ".mp4";
        File file = new File(str);
        File parentFile2 = file.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        return str;
    }

    public final void f(@NotNull Context context, @NotNull String savePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(new File(savePath)));
        context.sendBroadcast(intent);
    }

    @NotNull
    public final String g(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/HeytapHealth/" + name + ".mp4";
    }
}
