package com.oplus.aiunit.vision;

import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.oplus.aiunit.vision.u7e;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public final class pyg {
    public final Method a;
    public final HttpUrl b;
    public final String c;
    public final String d;
    public final Headers e;
    public final MediaType f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final u7e<?>[] j;
    public final boolean k;

    public static final class a {
        public static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        public static final Pattern y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        public final g3h a;
        public final Method b;
        public final Annotation[] c;
        public final Annotation[][] d;
        public final Type[] e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public String n;
        public boolean o;
        public boolean p;
        public boolean q;
        public String r;
        public Headers s;
        public MediaType t;
        public Set<String> u;
        public u7e<?>[] v;
        public boolean w;

        public a(g3h g3hVar, Method method) {
            this.a = g3hVar;
            this.b = method;
            this.c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        public static Set<String> h(String str) {
            Matcher matcher = x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public pyg b() {
            for (Annotation annotation : this.c) {
                e(annotation);
            }
            if (this.n == null) {
                throw Utils.m(this.b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.o) {
                if (this.q) {
                    throw Utils.m(this.b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.p) {
                    throw Utils.m(this.b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.d.length;
            this.v = new u7e[length];
            int i = length - 1;
            int i2 = 0;
            while (i2 < length) {
                this.v[i2] = f(i2, this.e[i2], this.d[i2], i2 == i);
                i2++;
            }
            if (this.r == null && !this.m) {
                throw Utils.m(this.b, "Missing either @%s URL or @Url parameter.", this.n);
            }
            boolean z = this.p;
            if (!z && !this.q && !this.o && this.h) {
                throw Utils.m(this.b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z && !this.f) {
                throw Utils.m(this.b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.q || this.g) {
                return new pyg(this);
            }
            throw Utils.m(this.b, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        public final Headers c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw Utils.m(this.b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if (FileSyncModel.ContentTypeHeader.equalsIgnoreCase(strSubstring)) {
                    try {
                        this.t = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e) {
                        throw Utils.n(this.b, e, "Malformed content type: %s", strTrim);
                    }
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        public final void d(String str, String str2, boolean z) {
            String str3 = this.n;
            if (str3 != null) {
                throw Utils.m(this.b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.n = str;
            this.o = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (x.matcher(strSubstring).find()) {
                    throw Utils.m(this.b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.r = str2;
            this.u = h(str2);
        }

        public final void e(Annotation annotation) {
            if (annotation instanceof dn4) {
                d("DELETE", ((dn4) annotation).value(), false);
                return;
            }
            if (annotation instanceof ab8) {
                d(ShareTarget.METHOD_GET, ((ab8) annotation).value(), false);
                return;
            }
            if (annotation instanceof hm8) {
                d("HEAD", ((hm8) annotation).value(), false);
                return;
            }
            if (annotation instanceof m1e) {
                d("PATCH", ((m1e) annotation).value(), true);
                return;
            }
            if (annotation instanceof x1e) {
                d(ShareTarget.METHOD_POST, ((x1e) annotation).value(), true);
                return;
            }
            if (annotation instanceof y1e) {
                d("PUT", ((y1e) annotation).value(), true);
                return;
            }
            if (annotation instanceof k5d) {
                d("OPTIONS", ((k5d) annotation).value(), false);
                return;
            }
            if (annotation instanceof ln8) {
                ln8 ln8Var = (ln8) annotation;
                d(ln8Var.method(), ln8Var.path(), ln8Var.hasBody());
                return;
            }
            if (annotation instanceof or8) {
                String[] strArrValue = ((or8) annotation).value();
                if (strArrValue.length == 0) {
                    throw Utils.m(this.b, "@Headers annotation is empty.", new Object[0]);
                }
                this.s = c(strArrValue);
                return;
            }
            if (annotation instanceof plc) {
                if (this.p) {
                    throw Utils.m(this.b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.q = true;
            } else if (annotation instanceof m48) {
                if (this.q) {
                    throw Utils.m(this.b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.p = true;
            }
        }

        public final u7e<?> f(int i, Type type, Annotation[] annotationArr, boolean z) {
            u7e<?> u7eVar;
            if (annotationArr != null) {
                u7eVar = null;
                for (Annotation annotation : annotationArr) {
                    u7e<?> u7eVarG = g(i, type, annotationArr, annotation);
                    if (u7eVarG != null) {
                        if (u7eVar != null) {
                            throw Utils.o(this.b, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        u7eVar = u7eVarG;
                    }
                }
            } else {
                u7eVar = null;
            }
            if (u7eVar != null) {
                return u7eVar;
            }
            if (z) {
                try {
                    if (Utils.h(type) == Continuation.class) {
                        this.w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.o(this.b, i, "No Retrofit annotation found.", new Object[0]);
        }

        public final u7e<?> g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof h4o) {
                j(i, type);
                if (this.m) {
                    throw Utils.o(this.b, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.i) {
                    throw Utils.o(this.b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.j) {
                    throw Utils.o(this.b, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw Utils.o(this.b, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw Utils.o(this.b, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.r != null) {
                    throw Utils.o(this.b, i, "@Url cannot be used with @%s URL", this.n);
                }
                this.m = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new u7e.p(this.b, i);
                }
                throw Utils.o(this.b, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof kae) {
                j(i, type);
                if (this.j) {
                    throw Utils.o(this.b, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw Utils.o(this.b, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw Utils.o(this.b, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.m) {
                    throw Utils.o(this.b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.r == null) {
                    throw Utils.o(this.b, i, "@Path can only be used with relative url on @%s", this.n);
                }
                this.i = true;
                kae kaeVar = (kae) annotation;
                String strValue = kaeVar.value();
                i(i, strValue);
                return new u7e.k(this.b, i, strValue, this.a.j(type, annotationArr), kaeVar.encoded());
            }
            if (annotation instanceof h5f) {
                j(i, type);
                h5f h5fVar = (h5f) annotation;
                String strValue2 = h5fVar.value();
                boolean zEncoded = h5fVar.encoded();
                Class<?> clsH = Utils.h(type);
                this.j = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    if (!clsH.isArray()) {
                        return new u7e.l(strValue2, this.a.j(type, annotationArr), zEncoded);
                    }
                    return new u7e.l(strValue2, this.a.j(a(clsH.getComponentType()), annotationArr), zEncoded).b();
                }
                if (type instanceof ParameterizedType) {
                    return new u7e.l(strValue2, this.a.j(Utils.g(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw Utils.o(this.b, i, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof q5f) {
                j(i, type);
                boolean zEncoded2 = ((q5f) annotation).encoded();
                Class<?> clsH2 = Utils.h(type);
                this.k = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    if (!clsH2.isArray()) {
                        return new u7e.n(this.a.j(type, annotationArr), zEncoded2);
                    }
                    return new u7e.n(this.a.j(a(clsH2.getComponentType()), annotationArr), zEncoded2).b();
                }
                if (type instanceof ParameterizedType) {
                    return new u7e.n(this.a.j(Utils.g(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw Utils.o(this.b, i, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof o5f) {
                j(i, type);
                Class<?> clsH3 = Utils.h(type);
                this.l = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw Utils.o(this.b, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = Utils.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw Utils.o(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = Utils.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new u7e.m(this.b, i, this.a.j(Utils.g(1, parameterizedType), annotationArr), ((o5f) annotation).encoded());
                }
                throw Utils.o(this.b, i, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof uq8) {
                j(i, type);
                String strValue3 = ((uq8) annotation).value();
                Class<?> clsH4 = Utils.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    if (!clsH4.isArray()) {
                        return new u7e.f(strValue3, this.a.j(type, annotationArr));
                    }
                    return new u7e.f(strValue3, this.a.j(a(clsH4.getComponentType()), annotationArr)).b();
                }
                if (type instanceof ParameterizedType) {
                    return new u7e.f(strValue3, this.a.j(Utils.g(0, (ParameterizedType) type), annotationArr)).c();
                }
                throw Utils.o(this.b, i, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof xq8) {
                if (type == Headers.class) {
                    return new u7e.h(this.b, i);
                }
                j(i, type);
                Class<?> clsH5 = Utils.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw Utils.o(this.b, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeI2 = Utils.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw Utils.o(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = Utils.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new u7e.g(this.b, i, this.a.j(Utils.g(1, parameterizedType2), annotationArr));
                }
                throw Utils.o(this.b, i, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof zk7) {
                j(i, type);
                if (!this.p) {
                    throw Utils.o(this.b, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                zk7 zk7Var = (zk7) annotation;
                String strValue4 = zk7Var.value();
                boolean zEncoded3 = zk7Var.encoded();
                this.f = true;
                Class<?> clsH6 = Utils.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    if (!clsH6.isArray()) {
                        return new u7e.d(strValue4, this.a.j(type, annotationArr), zEncoded3);
                    }
                    return new u7e.d(strValue4, this.a.j(a(clsH6.getComponentType()), annotationArr), zEncoded3).b();
                }
                if (type instanceof ParameterizedType) {
                    return new u7e.d(strValue4, this.a.j(Utils.g(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw Utils.o(this.b, i, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof jl7) {
                j(i, type);
                if (!this.p) {
                    throw Utils.o(this.b, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = Utils.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw Utils.o(this.b, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = Utils.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw Utils.o(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = Utils.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    x74 x74VarJ = this.a.j(Utils.g(1, parameterizedType3), annotationArr);
                    this.f = true;
                    return new u7e.e(this.b, i, x74VarJ, ((jl7) annotation).encoded());
                }
                throw Utils.o(this.b, i, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (!(annotation instanceof c9e)) {
                if (annotation instanceof e9e) {
                    j(i, type);
                    if (!this.q) {
                        throw Utils.o(this.b, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.g = true;
                    Class<?> clsH8 = Utils.h(type);
                    if (!Map.class.isAssignableFrom(clsH8)) {
                        throw Utils.o(this.b, i, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeI4 = Utils.i(type, clsH8, Map.class);
                    if (!(typeI4 instanceof ParameterizedType)) {
                        throw Utils.o(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                    Type typeG4 = Utils.g(0, parameterizedType4);
                    if (String.class == typeG4) {
                        Type typeG5 = Utils.g(1, parameterizedType4);
                        if (MultipartBody.Part.class.isAssignableFrom(Utils.h(typeG5))) {
                            throw Utils.o(this.b, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        return new u7e.j(this.b, i, this.a.h(typeG5, annotationArr, this.c), ((e9e) annotation).encoding());
                    }
                    throw Utils.o(this.b, i, "@PartMap keys must be of type String: " + typeG4, new Object[0]);
                }
                if (annotation instanceof gy1) {
                    j(i, type);
                    if (this.p || this.q) {
                        throw Utils.o(this.b, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.h) {
                        throw Utils.o(this.b, i, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        x74 x74VarH = this.a.h(type, annotationArr, this.c);
                        this.h = true;
                        return new u7e.c(this.b, i, x74VarH);
                    } catch (RuntimeException e) {
                        throw Utils.p(this.b, e, i, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof ujm)) {
                    return null;
                }
                j(i, type);
                Class<?> clsH9 = Utils.h(type);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    u7e<?> u7eVar = this.v[i2];
                    if ((u7eVar instanceof u7e.q) && ((u7e.q) u7eVar).a.equals(clsH9)) {
                        throw Utils.o(this.b, i, "@Tag type " + clsH9.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new u7e.q(clsH9);
            }
            j(i, type);
            if (!this.q) {
                throw Utils.o(this.b, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            c9e c9eVar = (c9e) annotation;
            this.g = true;
            String strValue5 = c9eVar.value();
            Class<?> clsH10 = Utils.h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsH10)) {
                    if (clsH10.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsH10.getComponentType())) {
                            return u7e.o.a.b();
                        }
                        throw Utils.o(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (MultipartBody.Part.class.isAssignableFrom(clsH10)) {
                        return u7e.o.a;
                    }
                    throw Utils.o(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.h(Utils.g(0, (ParameterizedType) type)))) {
                        return u7e.o.a.c();
                    }
                    throw Utils.o(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw Utils.o(this.b, i, clsH10.getSimpleName() + " must include generic type (e.g., " + clsH10.getSimpleName() + "<String>)", new Object[0]);
            }
            Headers headersOf = Headers.of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", c9eVar.encoding());
            if (!Iterable.class.isAssignableFrom(clsH10)) {
                if (!clsH10.isArray()) {
                    if (MultipartBody.Part.class.isAssignableFrom(clsH10)) {
                        throw Utils.o(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new u7e.i(this.b, i, headersOf, this.a.h(type, annotationArr, this.c));
                }
                Class<?> clsA = a(clsH10.getComponentType());
                if (MultipartBody.Part.class.isAssignableFrom(clsA)) {
                    throw Utils.o(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new u7e.i(this.b, i, headersOf, this.a.h(clsA, annotationArr, this.c)).b();
            }
            if (type instanceof ParameterizedType) {
                Type typeG6 = Utils.g(0, (ParameterizedType) type);
                if (MultipartBody.Part.class.isAssignableFrom(Utils.h(typeG6))) {
                    throw Utils.o(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new u7e.i(this.b, i, headersOf, this.a.h(typeG6, annotationArr, this.c)).c();
            }
            throw Utils.o(this.b, i, clsH10.getSimpleName() + " must include generic type (e.g., " + clsH10.getSimpleName() + "<String>)", new Object[0]);
        }

        public final void i(int i, String str) {
            if (!y.matcher(str).matches()) {
                throw Utils.o(this.b, i, "@Path parameter name must match %s. Found: %s", x.pattern(), str);
            }
            if (!this.u.contains(str)) {
                throw Utils.o(this.b, i, "URL \"%s\" does not contain \"{%s}\".", this.r, str);
            }
        }

        public final void j(int i, Type type) {
            if (Utils.j(type)) {
                throw Utils.o(this.b, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public pyg(a aVar) {
        this.a = aVar.b;
        this.b = aVar.a.c;
        this.c = aVar.n;
        this.d = aVar.r;
        this.e = aVar.s;
        this.f = aVar.t;
        this.g = aVar.o;
        this.h = aVar.p;
        this.i = aVar.q;
        this.j = aVar.v;
        this.k = aVar.w;
    }

    public static pyg b(g3h g3hVar, Method method) {
        return new a(g3hVar, method).b();
    }

    public Request a(Object[] objArr) throws IOException {
        u7e<?>[] u7eVarArr = this.j;
        int length = objArr.length;
        if (length != u7eVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + u7eVarArr.length + ")");
        }
        ixg ixgVar = new ixg(this.c, this.b, this.d, this.e, this.f, this.g, this.h, this.i);
        if (this.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            u7eVarArr[i].a(ixgVar, objArr[i]);
        }
        return ixgVar.k().tag(fga.class, new fga(this.a, arrayList)).build();
    }
}
