package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes9.dex */
public final class tsb implements rcc<Uri, File> {
    public final Context a;

    public static final class a implements scc<Uri, File> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, File> d(okc okcVar) {
            return new tsb(this.a);
        }
    }

    public static class b implements fy4<File> {
        public static final String[] k = {"_data"};
        public final Context i;
        public final Uri j;

        public b(Context context, Uri uri) {
            this.i = context;
            this.j = uri;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<File> a() {
            return File.class;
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
        public void cleanup() {
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super File> aVar) {
            Cursor cursorQuery = this.i.getContentResolver().query(this.j, k, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.c(new File(string));
                return;
            }
            aVar.d(new FileNotFoundException("Failed to find file path for: " + this.j));
        }
    }

    public tsb(Context context) {
        this.a = context;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<File> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(uri), new b(this.a, uri));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return vsb.c(uri);
    }
}
