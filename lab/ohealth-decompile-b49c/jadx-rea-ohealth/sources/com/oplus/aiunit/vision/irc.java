package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.network.FileExtension;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class irc {

    @Nullable
    public final arc a;

    @NonNull
    public final n5b b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FileExtension.values().length];
            a = iArr;
            try {
                iArr[FileExtension.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FileExtension.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public irc(@Nullable arc arcVar, @NonNull n5b n5bVar) {
        this.a = arcVar;
        this.b = n5bVar;
    }

    @Nullable
    @WorkerThread
    public final x3b a(Context context, @NonNull String str, @Nullable String str2) {
        arc arcVar;
        Pair<FileExtension, InputStream> pairB;
        q5b<x3b> q5bVarH;
        if (str2 == null || (arcVar = this.a) == null || (pairB = arcVar.b(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairB.first;
        InputStream inputStream = (InputStream) pairB.second;
        int i = a.a[fileExtension.ordinal()];
        if (i == 1) {
            q5bVarH = j4b.H(context, new ZipInputStream(inputStream), str2);
        } else if (i != 2) {
            q5bVarH = j4b.s(inputStream, str2);
        } else {
            try {
                q5bVarH = j4b.s(new GZIPInputStream(inputStream), str2);
            } catch (IOException e) {
                q5bVarH = new q5b<>(e);
            }
        }
        if (q5bVarH.b() != null) {
            return q5bVarH.b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    public final q5b<x3b> b(Context context, @NonNull String str, @Nullable String str2) throws IOException {
        t2b.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                h5b h5bVarA = this.b.a(str);
                if (!h5bVarA.isSuccessful()) {
                    q5b<x3b> q5bVar = new q5b<>(new IllegalArgumentException(h5bVarA.a()));
                    try {
                        h5bVarA.close();
                        return q5bVar;
                    } catch (IOException e) {
                        t2b.d("LottieFetchResult close failed ", e);
                        return q5bVar;
                    }
                }
                q5b<x3b> q5bVarE = e(context, str, h5bVarA.d(), h5bVarA.c(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(q5bVarE.b() != null);
                t2b.a(sb.toString());
                try {
                    h5bVarA.close();
                    return q5bVarE;
                } catch (IOException e2) {
                    t2b.d("LottieFetchResult close failed ", e2);
                    return q5bVarE;
                }
            } catch (Exception e3) {
                q5b<x3b> q5bVar2 = new q5b<>(e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        t2b.d("LottieFetchResult close failed ", e4);
                    }
                }
                return q5bVar2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e5) {
                t2b.d("LottieFetchResult close failed ", e5);
                throw th;
            }
        }
    }

    @NonNull
    @WorkerThread
    public q5b<x3b> c(Context context, @NonNull String str, @Nullable String str2) {
        x3b x3bVarA = a(context, str, str2);
        if (x3bVarA != null) {
            return new q5b<>(x3bVarA);
        }
        t2b.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }

    @NonNull
    public final q5b<x3b> d(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        arc arcVar;
        return (str2 == null || (arcVar = this.a) == null) ? j4b.s(new GZIPInputStream(inputStream), null) : j4b.s(new GZIPInputStream(new FileInputStream(arcVar.h(str, inputStream, FileExtension.GZIP))), str);
    }

    @NonNull
    public final q5b<x3b> e(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws NoSuchAlgorithmException, IOException {
        q5b<x3b> q5bVarG;
        FileExtension fileExtension;
        arc arcVar;
        if (str2 == null) {
            str2 = FileSyncModel.JsonMime;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            t2b.a("Handling zip response.");
            FileExtension fileExtension2 = FileExtension.ZIP;
            q5bVarG = g(context, str, inputStream, str3);
            fileExtension = fileExtension2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            t2b.a("Handling gzip response.");
            fileExtension = FileExtension.GZIP;
            q5bVarG = d(str, inputStream, str3);
        } else {
            t2b.a("Received json response.");
            fileExtension = FileExtension.JSON;
            q5bVarG = f(str, inputStream, str3);
        }
        if (str3 != null && q5bVarG.b() != null && (arcVar = this.a) != null) {
            arcVar.g(str, fileExtension);
        }
        return q5bVarG;
    }

    @NonNull
    public final q5b<x3b> f(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        arc arcVar;
        return (str2 == null || (arcVar = this.a) == null) ? j4b.s(inputStream, null) : j4b.s(new FileInputStream(arcVar.h(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    @NonNull
    public final q5b<x3b> g(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        arc arcVar;
        return (str2 == null || (arcVar = this.a) == null) ? j4b.H(context, new ZipInputStream(inputStream), null) : j4b.H(context, new ZipInputStream(new FileInputStream(arcVar.h(str, inputStream, FileExtension.ZIP))), str);
    }
}
