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
/* loaded from: classes7.dex */
public class ad5 implements mu6 {

    @NonNull
    public final HttpURLConnection i;

    public ad5(@NonNull HttpURLConnection httpURLConnection) {
        this.i = httpURLConnection;
    }

    @Override // com.oplus.aiunit.vision.mu6
    @Nullable
    public String a() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.i.getURL() + ". Failed with " + this.i.getResponseCode() + "\n" + h(this.i);
        } catch (IOException e) {
            p2b.d("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.oplus.aiunit.vision.mu6
    @Nullable
    public String c() {
        return this.i.getContentType();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i.disconnect();
    }

    @Override // com.oplus.aiunit.vision.mu6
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

    @Override // com.oplus.aiunit.vision.mu6
    public boolean isSuccessful() {
        return this.i.getResponseCode() / 100 == 2;
    }
}
