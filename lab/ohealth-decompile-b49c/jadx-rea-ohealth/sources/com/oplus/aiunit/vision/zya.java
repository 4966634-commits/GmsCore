package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class zya<T> implements fy4<T> {
    public final Uri i;
    public final ContentResolver j;
    public T k;

    public zya(ContentResolver contentResolver, Uri uri) {
        this.j = contentResolver;
        this.i = uri;
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public DataSource b() {
        return DataSource.LOCAL;
    }

    public abstract void c(T t) throws IOException;

    @Override // com.oplus.aiunit.vision.fy4
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void cleanup() {
        T t = this.k;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract T d(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.oplus.aiunit.vision.fy4
    public final void e(@NonNull Priority priority, @NonNull fy4.a<? super T> aVar) {
        try {
            T tD = d(this.i, this.j);
            this.k = tD;
            aVar.c(tD);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.d(e);
        }
    }
}
