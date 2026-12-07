package com.oplus.aiunit.vision;

import java.io.IOException;
import java.util.Set;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes10.dex */
public class olc extends RequestBody {
    public final Set<a> a;
    public final MultipartBody b;

    public static final class a implements Comparable {
        public String i;
        public String j;

        public String a() {
            return this.j;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            if (obj instanceof a) {
                return this.i.compareTo(((a) obj).i);
            }
            return 0;
        }
    }

    public Set<a> a() {
        return this.a;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public MediaType getContentType() {
        return this.b.getContentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(x22 x22Var) throws IOException {
        this.b.writeTo(x22Var);
    }
}
