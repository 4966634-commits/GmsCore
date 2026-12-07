package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class qd5 implements h5b {

    @NonNull
    public final HttpURLConnection i;

    public qd5(@NonNull HttpURLConnection httpURLConnection) {
        this.i = httpURLConnection;
    }

    @Override // com.oplus.aiunit.vision.h5b
    @Nullable
    public String a() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.i.getURL() + ". Failed with " + this.i.getResponseCode() + "\n" + h(this.i);
        } catch (IOException e) {
            t2b.d("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.oplus.aiunit.vision.h5b
    @Nullable
    public String c() {
        return this.i.getContentType();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i.disconnect();
    }

    @Override // com.oplus.aiunit.vision.h5b
    @NonNull
    public InputStream d() throws IOException {
        return this.i.getInputStream();
    }

    public final String h(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.h5b
    public boolean isSuccessful() {
        return this.i.getResponseCode() / 100 == 2;
    }
}
