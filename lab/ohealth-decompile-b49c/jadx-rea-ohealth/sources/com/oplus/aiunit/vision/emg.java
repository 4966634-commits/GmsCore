package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\f*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/emg;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/gjg;", "recordFileInfo", "Landroid/net/Uri;", "g", "(Lcom/oplus/aiunit/vision/gjg;)Landroid/net/Uri;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/gjg;)Z", "", "fileName", "deviceNameDir", "b", "(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "relativePath", "j", "uri", "c", "(Landroid/net/Uri;)Z", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "e", "filePath", CmcdData.STREAMING_FORMAT_HLS, "originalFileName", "", "counter", "d", "(Ljava/lang/String;I)Ljava/lang/String;", "", "k", "([B)Ljava/lang/String;", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordMediaFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordMediaFileUtil.kt\ncom/heytap/health/watch/records/utils/RecordMediaFileUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n1#2:387\n*E\n"})
/* loaded from: classes2.dex */
public final class emg {

    @NotNull
    public static final emg a = new emg();

    public static final CharSequence l(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final Uri b(@NotNull String fileName, @NotNull String deviceNameDir) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(deviceNameDir, "deviceNameDir");
        String str = "Music/Recordings/Watch Recordings/" + deviceNameDir;
        ContentResolver contentResolver = jf8.a().getContentResolver();
        String strD = fileName;
        int i = 0;
        while (j(strD, str) != null) {
            try {
                i++;
                strD = d(fileName, i);
                a4h.d("RecordMediaFileUtil", "file name exists, trying renamed: " + strD);
                if (i > 200) {
                    a4h.d("RecordMediaFileUtil", "failed rename and return.");
                    return null;
                }
            } catch (Exception e) {
                a4h.b("RecordMediaFileUtil", "copyRecordToMediaStore error: " + e.getMessage());
                return null;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", str);
        contentValues.put("_display_name", strD);
        contentValues.put("mime_type", MimeTypes.AUDIO_MPEG);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            a4h.b("RecordMediaFileUtil", "failed to insert MediaStore record");
            return null;
        }
        a4h.d("RecordMediaFileUtil", "created MediaStore Uri: " + uriInsert);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "w");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).flush();
                    a4h.d("RecordMediaFileUtil", "created empty file: " + fileName);
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
            CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("is_pending", (Integer) 0);
            if (contentResolver.update(uriInsert, contentValues2, null, null) <= 0) {
                a4h.b("RecordMediaFileUtil", "failed to update IS_PENDING");
                contentResolver.delete(uriInsert, null, null);
                return null;
            }
            a4h.d("RecordMediaFileUtil", "successfully created empty record file: " + fileName + " at " + str + " uri " + uriInsert);
            return uriInsert;
        } catch (IOException e2) {
            a4h.b("RecordMediaFileUtil", "error creating empty file: " + e2.getMessage());
            contentResolver.delete(uriInsert, null, null);
            return null;
        }
    }

    public final boolean c(@Nullable Uri uri) {
        a4h.d("RecordMediaFileUtil", "delete uri " + uri);
        if (uri == null) {
            a4h.b("RecordMediaFileUtil", "delete failed: Uri is null");
            return false;
        }
        try {
            boolean z = jf8.a().getContentResolver().delete(uri, null, null) > 0;
            a4h.d("RecordMediaFileUtil", "successful: " + z + " deleted record file: " + uri);
            return z;
        } catch (Exception e) {
            a4h.b("RecordMediaFileUtil", "error deleting record file: " + e.getMessage());
            return false;
        }
    }

    public final String d(String originalFileName, int counter) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) originalFileName, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0) {
            return originalFileName + " (" + counter + ")";
        }
        String strSubstring = originalFileName.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = originalFileName.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + " (" + counter + ")" + strSubstring2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    @Nullable
    public final String e(@NotNull Uri uri) {
        MessageDigest messageDigest;
        InputStream inputStreamOpenInputStream;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentResolver contentResolver = jf8.a().getContentResolver();
        ?? r3 = 0;
        try {
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
            } catch (NoSuchAlgorithmException e) {
                a4h.b("RecordMediaFileUtil", "not support SHA1 algorithm " + e);
                return null;
            }
        } catch (Throwable th) {
            th = th;
            r3 = contentResolver;
        }
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    a4h.b("RecordMediaFileUtil", "open stream failed " + uri);
                    return null;
                }
                byte[] bArr = new byte[8192];
                Ref.IntRef intRef = new Ref.IntRef();
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    intRef.element = i;
                    if (i == -1) {
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                        String strK = k(bArrDigest);
                        try {
                            inputStreamOpenInputStream.close();
                            return strK;
                        } catch (IOException e2) {
                            a4h.b("RecordMediaFileUtil", "close stream error " + e2);
                            return strK;
                        }
                    }
                    messageDigest.update(bArr, 0, i);
                }
            } catch (IOException e3) {
                e = e3;
                a4h.b("RecordMediaFileUtil", "read file error " + e);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e4) {
                        a4h.b("RecordMediaFileUtil", "close stream error " + e4);
                    }
                }
                return null;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                try {
                    r3.close();
                } catch (IOException e6) {
                    a4h.b("RecordMediaFileUtil", "close stream error " + e6);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[SYNTHETIC] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String f(@Nullable Uri uri) {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        Cursor cursor = null;
        if (uri == null) {
            return null;
        }
        try {
            cursorQuery = jf8.a().getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Exception e) {
                        exc = e;
                        a4h.b("RecordMediaFileUtil", "error getting file path: " + exc.getMessage());
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
            }
        }
    }

    @Nullable
    public final Uri g(@NotNull RecordFileDbBean recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
        String uri = recordFileInfo.getUri();
        if (uri != null && uri.length() != 0) {
            try {
                Uri uri2 = Uri.parse(recordFileInfo.getUri());
                a4h.a("RecordMediaFileUtil", "Using stored URI: " + uri2);
                return uri2;
            } catch (Exception e) {
                a4h.b("RecordMediaFileUtil", "Failed to parse stored URI: " + recordFileInfo.getUri() + " " + e);
            }
        }
        if (recordFileInfo.getPath().length() > 0) {
            return h(recordFileInfo.getPath(), recordFileInfo.getFileName());
        }
        a4h.b("RecordMediaFileUtil", "Both uri and path are empty for file: " + recordFileInfo.getFileName());
        return null;
    }

    public final Uri h(String filePath, String fileName) throws Throwable {
        Context contextA = jf8.a();
        File file = new File(filePath);
        if (!file.exists()) {
            a4h.b("RecordMediaFileUtil", "File does not exist: " + filePath);
            return null;
        }
        try {
            xpl xplVar = xpl.a;
            String parent = file.getParent();
            if (parent == null) {
                parent = "";
            }
            Uri uriJ = j(fileName, xplVar.j(parent));
            if (uriJ != null) {
                a4h.a("RecordMediaFileUtil", "Found MediaStore URI: " + uriJ);
                return uriJ;
            }
        } catch (Exception e) {
            a4h.e("RecordMediaFileUtil", "Failed to query MediaStore URI " + e);
        }
        try {
            Uri uriForFile = FileProvider.getUriForFile(contextA, "com.heytap.health.sharefileprovider", file);
            a4h.a("RecordMediaFileUtil", "Using FileProvider URI: " + uriForFile);
            return uriForFile;
        } catch (Exception e2) {
            a4h.b("RecordMediaFileUtil", "Failed to get FileProvider URI " + e2);
            return null;
        }
    }

    public final boolean i(@NotNull RecordFileDbBean recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
        if (recordFileInfo.getPath().length() > 0) {
            return new File(recordFileInfo.getPath()).exists();
        }
        return false;
    }

    @Nullable
    public final Uri j(@NotNull String fileName, @NotNull String relativePath) throws Throwable {
        Throwable th;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        ContentResolver contentResolver = jf8.a().getContentResolver();
        Cursor cursor = null;
        try {
            Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id", "_display_name", "relative_path"}, "_display_name = ? AND relative_path LIKE ?", new String[]{fileName, relativePath + "%"}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        Uri uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))));
                        a4h.a("RecordMediaFileUtil", "found record file: " + relativePath + "/" + fileName + " at " + uriWithAppendedPath);
                        cursorQuery.close();
                        return uriWithAppendedPath;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            a4h.a("RecordMediaFileUtil", "record file not found: " + relativePath + "/" + fileName);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final String k(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.dmg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return emg.l(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }
}
