package retrofit2;

import com.oplus.aiunit.vision.ari;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.do2;
import com.oplus.aiunit.vision.f1h;
import com.oplus.aiunit.vision.g3h;
import com.oplus.aiunit.vision.l4i;
import com.oplus.aiunit.vision.pyg;
import com.oplus.aiunit.vision.red;
import com.oplus.aiunit.vision.x74;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public abstract class a<ResponseT, ReturnT> extends l4i<ReturnT> {
    public final pyg a;
    public final Call.Factory b;
    public final x74<ResponseBody, ResponseT> c;

    /* renamed from: retrofit2.a$a, reason: collision with other inner class name */
    public static final class C0650a<ResponseT, ReturnT> extends a<ResponseT, ReturnT> {
        public final do2<ResponseT, ReturnT> d;

        public C0650a(pyg pygVar, Call.Factory factory, x74<ResponseBody, ResponseT> x74Var, do2<ResponseT, ReturnT> do2Var) {
            super(pygVar, factory, x74Var);
            this.d = do2Var;
        }

        @Override // retrofit2.a
        public ReturnT c(bo2<ResponseT> bo2Var, Object[] objArr) {
            return this.d.b(bo2Var);
        }
    }

    public static final class b<ResponseT> extends a<ResponseT, Object> {
        public final do2<ResponseT, bo2<ResponseT>> d;
        public final boolean e;

        public b(pyg pygVar, Call.Factory factory, x74<ResponseBody, ResponseT> x74Var, do2<ResponseT, bo2<ResponseT>> do2Var, boolean z) {
            super(pygVar, factory, x74Var);
            this.d = do2Var;
            this.e = z;
        }

        @Override // retrofit2.a
        public Object c(bo2<ResponseT> bo2Var, Object[] objArr) {
            bo2<ResponseT> bo2VarB = this.d.b(bo2Var);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return this.e ? KotlinExtensions.b(bo2VarB, continuation) : KotlinExtensions.a(bo2VarB, continuation);
            } catch (Exception e) {
                return KotlinExtensions.d(e, continuation);
            }
        }
    }

    public static final class c<ResponseT> extends a<ResponseT, Object> {
        public final do2<ResponseT, bo2<ResponseT>> d;

        public c(pyg pygVar, Call.Factory factory, x74<ResponseBody, ResponseT> x74Var, do2<ResponseT, bo2<ResponseT>> do2Var) {
            super(pygVar, factory, x74Var);
            this.d = do2Var;
        }

        @Override // retrofit2.a
        public Object c(bo2<ResponseT> bo2Var, Object[] objArr) {
            bo2<ResponseT> bo2VarB = this.d.b(bo2Var);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.c(bo2VarB, continuation);
            } catch (Exception e) {
                return KotlinExtensions.d(e, continuation);
            }
        }
    }

    public a(pyg pygVar, Call.Factory factory, x74<ResponseBody, ResponseT> x74Var) {
        this.a = pygVar;
        this.b = factory;
        this.c = x74Var;
    }

    public static <ResponseT, ReturnT> do2<ResponseT, ReturnT> d(g3h g3hVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (do2<ResponseT, ReturnT>) g3hVar.b(type, annotationArr);
        } catch (RuntimeException e) {
            throw Utils.n(method, e, "Unable to create call adapter for %s", type);
        }
    }

    public static <ResponseT> x74<ResponseBody, ResponseT> e(g3h g3hVar, Method method, Type type) {
        try {
            return g3hVar.i(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw Utils.n(method, e, "Unable to create converter for %s", type);
        }
    }

    public static <ResponseT, ReturnT> a<ResponseT, ReturnT> f(g3h g3hVar, Method method, pyg pygVar) {
        Type genericReturnType;
        boolean z;
        boolean z2 = pygVar.k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeF = Utils.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.h(typeF) == f1h.class && (typeF instanceof ParameterizedType)) {
                typeF = Utils.g(0, (ParameterizedType) typeF);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, bo2.class, typeF);
            annotations = ari.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        do2 do2VarD = d(g3hVar, method, genericReturnType, annotations);
        Type typeA = do2VarD.a();
        if (typeA == Response.class) {
            throw Utils.m(method, "'" + Utils.h(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == f1h.class) {
            throw Utils.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (pygVar.c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw Utils.m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        x74 x74VarE = e(g3hVar, method, typeA);
        Call.Factory factory = g3hVar.b;
        return !z2 ? new C0650a(pygVar, factory, x74VarE, do2VarD) : z ? new c(pygVar, factory, x74VarE, do2VarD) : new b(pygVar, factory, x74VarE, do2VarD, false);
    }

    @Override // com.oplus.aiunit.vision.l4i
    public final ReturnT a(Object[] objArr) {
        return c(new red(this.a, objArr, this.b, this.c), objArr);
    }

    public abstract ReturnT c(bo2<ResponseT> bo2Var, Object[] objArr);
}
