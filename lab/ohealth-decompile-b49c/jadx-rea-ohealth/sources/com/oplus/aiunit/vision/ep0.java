package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public final class ep0 extends z1q {
    public final Context d;
    public final String e;

    public ep0(Context context, String str) {
        this.d = context;
        this.e = str;
    }

    @Override // com.oplus.aiunit.vision.z1q
    public void b() throws IOException {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = this.d.getAssets().open(this.e);
                org.threeten.bp.zone.a aVar = new org.threeten.bp.zone.a(inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                a2q.f(aVar);
            } catch (IOException e) {
                throw new IllegalStateException(this.e + " missing from assets", e);
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }
}
