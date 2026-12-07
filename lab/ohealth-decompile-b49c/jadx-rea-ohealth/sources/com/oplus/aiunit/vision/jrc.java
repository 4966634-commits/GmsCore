package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.oplus.anim.network.FileExtension;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public class jrc {

    @Nullable
    public final zqc a;

    @NonNull
    public final ru6 b;

    public jrc(@Nullable zqc zqcVar, @NonNull ru6 ru6Var) {
        this.a = zqcVar;
        this.b = ru6Var;
    }

    @Nullable
    @WorkerThread
    public final et6 a(Context context, @NonNull String str, @Nullable String str2) {
        zqc zqcVar;
        Pair<FileExtension, InputStream> pairA;
        if (str2 == null || (zqcVar = this.a) == null || (pairA = zqcVar.a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        ut6<et6> ut6VarY = fileExtension == FileExtension.ZIP ? ku6.y(context, new ZipInputStream(inputStream), str2) : ku6.o(inputStream, str2);
        if (ut6VarY.b() != null) {
            return ut6VarY.b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    public final ut6<et6> b(Context context, @NonNull String str, @Nullable String str2) throws IOException {
        p2b.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                mu6 mu6VarA = this.b.a(str);
                if (!mu6VarA.isSuccessful()) {
                    ut6<et6> ut6Var = new ut6<>(new IllegalArgumentException(mu6VarA.a()));
                    try {
                        mu6VarA.close();
                        return ut6Var;
                    } catch (IOException e) {
                        p2b.d("EffectiveFetchResult close failed ", e);
                        return ut6Var;
                    }
                }
                ut6<et6> ut6VarD = d(context, str, mu6VarA.d(), mu6VarA.c(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(ut6VarD.b() != null);
                p2b.a(sb.toString());
                try {
                    mu6VarA.close();
                    return ut6VarD;
                } catch (IOException e2) {
                    p2b.d("EffectiveFetchResult close failed ", e2);
                    return ut6VarD;
                }
            } catch (Exception e3) {
                ut6<et6> ut6Var2 = new ut6<>(e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        p2b.d("EffectiveFetchResult close failed ", e4);
                    }
                }
                return ut6Var2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e5) {
                p2b.d("EffectiveFetchResult close failed ", e5);
                throw th;
            }
        }
    }

    @NonNull
    @WorkerThread
    public ut6<et6> c(Context context, @NonNull String str, @Nullable String str2) {
        et6 et6VarA = a(context, str, str2);
        if (et6VarA != null) {
            return new ut6<>(et6VarA);
        }
        p2b.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }

    @NonNull
    public final ut6<et6> d(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        ut6<et6> ut6VarF;
        FileExtension fileExtension;
        zqc zqcVar;
        if (str2 == null) {
            str2 = FileSyncModel.JsonMime;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || fao.n(str.split("\\?")[0], ".lottie")) {
            p2b.a("Handling zip response.");
            FileExtension fileExtension2 = FileExtension.ZIP;
            ut6VarF = f(context, str, inputStream, str3);
            fileExtension = fileExtension2;
        } else {
            p2b.a("Received json response.");
            fileExtension = FileExtension.JSON;
            ut6VarF = e(str, inputStream, str3);
        }
        if (str3 != null && ut6VarF.b() != null && (zqcVar = this.a) != null) {
            zqcVar.e(str, fileExtension);
        }
        return ut6VarF;
    }

    @NonNull
    public final ut6<et6> e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        zqc zqcVar;
        return (str2 == null || (zqcVar = this.a) == null) ? ku6.o(inputStream, null) : ku6.o(new FileInputStream(zqcVar.f(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    @NonNull
    public final ut6<et6> f(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        zqc zqcVar;
        return (str2 == null || (zqcVar = this.a) == null) ? ku6.y(context, new ZipInputStream(inputStream), null) : ku6.y(context, new ZipInputStream(new FileInputStream(zqcVar.f(str, inputStream, FileExtension.ZIP))), str);
    }
}
