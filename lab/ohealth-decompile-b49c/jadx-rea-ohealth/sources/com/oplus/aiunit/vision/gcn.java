package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class gcn implements fy4<InputStream> {
    public final Uri i;
    public final mcn j;
    public InputStream k;

    public static class a implements lcn {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.lcn
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements lcn {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.lcn
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    public gcn(Uri uri, mcn mcnVar) {
        this.i = uri;
        this.j = mcnVar;
    }

    public static gcn c(Context context, Uri uri, lcn lcnVar) {
        return new gcn(uri, new mcn(com.bumptech.glide.a.c(context).j().g(), lcnVar, com.bumptech.glide.a.c(context).e(), context.getContentResolver()));
    }

    public static gcn d(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static gcn f(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public DataSource b() {
        return DataSource.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void cleanup() throws IOException {
        InputStream inputStream = this.k;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void e(@NonNull Priority priority, @NonNull fy4.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamG = g();
            this.k = inputStreamG;
            aVar.c(inputStreamG);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.d(e);
        }
    }

    public final InputStream g() throws Throwable {
        InputStream inputStreamD = this.j.d(this.i);
        int iA = inputStreamD != null ? this.j.a(this.i) : -1;
        return iA != -1 ? new r77(inputStreamD, iA) : inputStreamD;
    }
}
