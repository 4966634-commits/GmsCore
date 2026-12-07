package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class ria implements nw6<ria> {
    public static final dcd<Object> e = new dcd() { // from class: com.oplus.aiunit.vision.oia
        @Override // com.oplus.aiunit.vision.lw6
        public final void a(Object obj, ecd ecdVar) {
            ria.c(obj, ecdVar);
        }
    };
    public static final tao<String> f = new tao() { // from class: com.oplus.aiunit.vision.pia
        @Override // com.oplus.aiunit.vision.lw6
        public final void a(Object obj, uao uaoVar) throws IOException {
            uaoVar.a((String) obj);
        }
    };
    public static final tao<Boolean> g = new tao() { // from class: com.oplus.aiunit.vision.qia
        @Override // com.oplus.aiunit.vision.lw6
        public final void a(Object obj, uao uaoVar) throws IOException {
            uaoVar.b(((Boolean) obj).booleanValue());
        }
    };
    public static final b h = new b(null);
    public final Map<Class<?>, dcd<?>> a = new HashMap();
    public final Map<Class<?>, tao<?>> b = new HashMap();
    public dcd<Object> c = e;
    public boolean d = false;

    public class a implements yx4 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yx4
        public void a(@NonNull Object obj, @NonNull Writer writer) throws IOException {
            aja ajaVar = new aja(writer, ria.this.a, ria.this.b, ria.this.c, ria.this.d);
            ajaVar.k(obj, false);
            ajaVar.u();
        }

        @Override // com.oplus.aiunit.vision.yx4
        public String encode(@NonNull Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    public static final class b implements tao<Date> {
        public static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull Date date, @NonNull uao uaoVar) throws IOException {
            uaoVar.a(a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public ria() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ void c(Object obj, ecd ecdVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @NonNull
    public yx4 i() {
        return new a();
    }

    @NonNull
    public ria j(@NonNull ts3 ts3Var) {
        ts3Var.a(this);
        return this;
    }

    @NonNull
    public ria k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // com.oplus.aiunit.vision.nw6
    @NonNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> ria a(@NonNull Class<T> cls, @NonNull dcd<? super T> dcdVar) {
        this.a.put(cls, dcdVar);
        this.b.remove(cls);
        return this;
    }

    @NonNull
    public <T> ria m(@NonNull Class<T> cls, @NonNull tao<? super T> taoVar) {
        this.b.put(cls, taoVar);
        this.a.remove(cls);
        return this;
    }
}
