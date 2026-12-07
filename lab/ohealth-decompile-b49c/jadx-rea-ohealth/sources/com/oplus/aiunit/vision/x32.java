package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.x74;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public final class x32 extends x74.a {
    public boolean a = true;

    public static final class a implements x74<ResponseBody, ResponseBody> {
        public static final a a = new a();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return Utils.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    public static final class b implements x74<RequestBody, RequestBody> {
        public static final b a = new b();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    public static final class c implements x74<ResponseBody, ResponseBody> {
        public static final c a = new c();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    public static final class d implements x74<Object, String> {
        public static final d a = new d();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    public static final class e implements x74<ResponseBody, Unit> {
        public static final e a = new e();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit convert(ResponseBody responseBody) {
            responseBody.close();
            return Unit.INSTANCE;
        }
    }

    public static final class f implements x74<ResponseBody, Void> {
        public static final f a = new f();

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, g3h g3hVar) {
        if (RequestBody.class.isAssignableFrom(Utils.h(type))) {
            return b.a;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
        if (type == ResponseBody.class) {
            return Utils.l(annotationArr, ahl.class) ? c.a : a.a;
        }
        if (type == Void.class) {
            return f.a;
        }
        if (!this.a || type != Unit.class) {
            return null;
        }
        try {
            return e.a;
        } catch (NoClassDefFoundError unused) {
            this.a = false;
            return null;
        }
    }
}
