package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class xo0<T> implements fy4<T> {
    public final String i;
    public final AssetManager j;
    public T k;

    public xo0(AssetManager assetManager, String str) {
        this.j = assetManager;
        this.i = str;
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
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
        }
    }

    public abstract T d(AssetManager assetManager, String str) throws IOException;

    @Override // com.oplus.aiunit.vision.fy4
    public void e(@NonNull Priority priority, @NonNull fy4.a<? super T> aVar) {
        try {
            T tD = d(this.j, this.i);
            this.k = tD;
            aVar.c(tD);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.d(e);
        }
    }
}
