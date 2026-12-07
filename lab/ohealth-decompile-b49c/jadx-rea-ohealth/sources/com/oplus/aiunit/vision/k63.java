package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.core.content.MimeTypeFilter;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/k63;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "", "d", "(Landroid/content/Context;Landroid/net/Uri;)Z", "", "", "acceptTypes", "capture", "Lcom/oplus/aiunit/vision/qda;", "b", "(Landroid/content/Context;[Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/qda;", "mimeType", "filter", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "contentUri", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Landroid/content/Intent;", "c", "(Landroid/content/Context;)Landroid/net/Uri;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChooserIntentUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooserIntentUtil.kt\ncom/heytap/webview/extension/utils/ChooserIntentUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,81:1\n37#2,2:82\n*S KotlinDebug\n*F\n+ 1 ChooserIntentUtil.kt\ncom/heytap/webview/extension/utils/ChooserIntentUtil\n*L\n61#1:82,2\n*E\n"})
/* loaded from: classes7.dex */
public final class k63 {

    @NotNull
    public static final k63 a = new k63();

    public final Intent a(Uri contentUri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.addFlags(3);
        intent.putExtra("output", contentUri);
        return intent;
    }

    @NotNull
    public final qda b(@NotNull Context context, @NotNull String[] acceptTypes, boolean capture) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acceptTypes, "acceptTypes");
        Uri uriC = null;
        if ((!capture) || (acceptTypes.length == 0)) {
            return new qda(null, null, 3, null);
        }
        String str = acceptTypes[0];
        ArrayList arrayList = new ArrayList();
        if (e("*/*", str)) {
            uriC = c(context);
            arrayList.add(a(uriC));
            arrayList.add(new Intent("android.media.action.VIDEO_CAPTURE"));
            arrayList.add(new Intent("android.provider.MediaStore.RECORD_SOUND"));
        } else if (e(str, "image/*")) {
            uriC = c(context);
            arrayList.add(a(uriC));
        } else if (MimeTypeFilter.matches(str, "video/*")) {
            arrayList.add(new Intent("android.media.action.VIDEO_CAPTURE"));
        } else if (MimeTypeFilter.matches(str, "audio/*")) {
            arrayList.add(new Intent("android.provider.MediaStore.RECORD_SOUND"));
        }
        return new qda((Intent[]) arrayList.toArray(new Intent[0]), uriC);
    }

    public final Uri c(Context context) throws IOException {
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".WebExt.fileProvider", File.createTempFile(String.valueOf(System.currentTimeMillis()), ".jpg", context.getFilesDir()));
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(context,\n …\",\n            mediaFile)");
        return uriForFile;
    }

    public final boolean d(@NotNull Context context, @NotNull Uri imageUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Cursor cursorQuery = context.getContentResolver().query(imageUri, null, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        return cursorQuery != null && cursorQuery.getLong(cursorQuery.getColumnIndex("_size")) > 0;
    }

    public final boolean e(String mimeType, String filter) {
        try {
            return MimeTypeFilter.matches(mimeType, filter);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
