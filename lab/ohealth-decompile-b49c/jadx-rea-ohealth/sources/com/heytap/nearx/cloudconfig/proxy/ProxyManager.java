package com.heytap.nearx.cloudconfig.proxy;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.impl.FileServiceImpl;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef0;
import com.oplus.aiunit.vision.iao;
import com.oplus.aiunit.vision.jr3;
import com.oplus.aiunit.vision.k4i;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.rn7;
import com.oplus.aiunit.vision.v7e;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0018\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u001a\u0010\u0016\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\b0\u0015\"\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\u00172\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010(\"\u0004\b\u0000\u0010\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00152\u0006\u0010'\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u0006\u0012\u0002\b\u0003012\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103R&\u00107\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000201048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020+088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010<\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u0001048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00106R0\u0010>\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106R\u001b\u0010B\u001a\u00020?8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b2\u0010@\u001a\u0004\b=\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010C¨\u0006D"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "Lcom/oplus/aiunit/vision/jr3;", "", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "", "configId", "", "configType", "g", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "configParser", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "clazz", "", "k", "(Lcom/oplus/aiunit/vision/jr3;Lcom/heytap/nearx/cloudconfig/Env;Lcom/oplus/aiunit/vision/n2b;[Ljava/lang/Class;)V", "j", "(Ljava/lang/Class;Ljava/lang/String;I)V", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;)Lkotlin/Pair;", "H", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, TtmlNode.TAG_P, "Ljava/lang/reflect/Type;", "type", "", "annotations", "annotation", "Lcom/oplus/aiunit/vision/v7e;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/v7e;", "Lcom/oplus/aiunit/vision/ef0;", "annotationParser", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ef0;)V", "d", "()V", "Lcom/oplus/aiunit/vision/k4i;", "f", "(Ljava/lang/reflect/Method;)Lcom/oplus/aiunit/vision/k4i;", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "serviceMethodCache", "Ljava/util/concurrent/CopyOnWriteArrayList;", "c", "Ljava/util/concurrent/CopyOnWriteArrayList;", "parameterAnnotationHandlers", "configParserMap", "e", "configServiceCache", "Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "Lkotlin/Lazy;", "()Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "fileService", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ProxyManager implements jr3 {

    /* renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<Method, k4i<Object>> serviceMethodCache;

    /* renamed from: c, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<ef0> parameterAnnotationHandlers;

    /* renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<Class<?>, jr3> configParserMap;

    /* renamed from: e, reason: from kotlin metadata */
    public final ConcurrentHashMap<Class<?>, Pair<String, Integer>> configServiceCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy fileService;

    /* renamed from: g, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfigCtrl;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/heytap/nearx/cloudconfig/proxy/ProxyManager$a", "Ljava/lang/reflect/InvocationHandler;", "", "proxy", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[Ljava/lang/Object;", "emptyArgs", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a implements InvocationHandler {

        /* renamed from: i, reason: from kotlin metadata */
        public final Object[] emptyArgs = new Object[0];
        public final /* synthetic */ String k;

        public a(String str) {
            this.k = str;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object proxy, @NotNull Method method, @Nullable Object[] args) throws Throwable {
            Intrinsics.checkParameterIsNotNull(proxy, "proxy");
            Intrinsics.checkParameterIsNotNull(method, "method");
            if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
                if (args == null) {
                    Intrinsics.throwNpe();
                }
                return method.invoke(this, Arrays.copyOf(args, args.length));
            }
            k4i k4iVarF = ProxyManager.this.f(method);
            String str = this.k;
            if (args == null && (args = this.emptyArgs) == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
            }
            return k4iVarF.a(str, args);
        }
    }

    public ProxyManager(@NotNull CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.serviceMethodCache = new ConcurrentHashMap<>();
        this.parameterAnnotationHandlers = new CopyOnWriteArrayList<>();
        this.configParserMap = new ConcurrentHashMap<>();
        this.configServiceCache = new ConcurrentHashMap<>();
        this.fileService = LazyKt.lazy(new Function0<FileServiceImpl>() { // from class: com.heytap.nearx.cloudconfig.proxy.ProxyManager$fileService$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FileServiceImpl invoke() {
                return new FileServiceImpl(this.this$0.cloudConfigCtrl, this.this$0.cloudConfigCtrl.getLogger());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jr3
    @NotNull
    public Pair<String, Integer> a(@NotNull Class<?> service) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        if (this.configServiceCache.containsKey(service)) {
            Pair<String, Integer> pair = this.configServiceCache.get(service);
            if (pair == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(pair, "configServiceCache[service]!!");
            return pair;
        }
        jr3 jr3VarA = this.configParserMap.get(service);
        if (jr3VarA == null) {
            jr3VarA = jr3.INSTANCE.a();
        }
        Pair<String, Integer> pairA = jr3VarA.a(service);
        this.configServiceCache.put(service, pairA);
        return pairA;
    }

    public final void d() {
        this.serviceMethodCache.clear();
        this.parameterAnnotationHandlers.clear();
        this.configParserMap.clear();
    }

    @NotNull
    public final FileServiceImpl e() {
        return (FileServiceImpl) this.fileService.getValue();
    }

    public final synchronized k4i<?> f(Method method) {
        k4i<?> k4iVarA;
        k4iVarA = this.serviceMethodCache.get(method);
        if (k4iVarA == null) {
            k4iVarA = k4i.INSTANCE.a(this.cloudConfigCtrl, method);
            this.serviceMethodCache.put(method, k4iVarA);
        }
        return k4iVarA;
    }

    public final <T> T g(@NotNull Class<T> service, @Nullable String configId, int configType) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        iao.n(service);
        return rn7.class.isAssignableFrom(service) ? (T) e() : (T) Proxy.newProxyInstance(service.getClassLoader(), new Class[]{service}, new a(configId));
    }

    @Nullable
    public final <H> v7e<H> h(@NotNull Method method, int p, @NotNull Type type, @NotNull Annotation[] annotations, @NotNull Annotation annotation) {
        Object next;
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        Iterator<T> it = this.parameterAnnotationHandlers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ef0) next).b(annotation)) {
                break;
            }
        }
        ef0 ef0Var = (ef0) next;
        if (ef0Var != null) {
            return ef0Var.a(this.cloudConfigCtrl, method, p, type, annotations, annotation);
        }
        return null;
    }

    public final void i(@NotNull ef0 annotationParser) {
        Intrinsics.checkParameterIsNotNull(annotationParser, "annotationParser");
        if (this.parameterAnnotationHandlers.contains(annotationParser)) {
            return;
        }
        this.parameterAnnotationHandlers.add(annotationParser);
    }

    public final void j(@NotNull Class<?> service, @NotNull String configId, int configType) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (!this.configServiceCache.containsKey(service)) {
            this.configServiceCache.put(service, new Pair<>(configId, Integer.valueOf(configType)));
            return;
        }
        n2b.n(this.cloudConfigCtrl.getLogger(), "ProxyManager", "you have already registered " + service + Consistents.SPLIT_DOS + this.configServiceCache.get(service), null, null, 12, null);
    }

    public void k(@Nullable jr3 configParser, @NotNull Env apiEnv, @NotNull n2b logger, @NotNull Class<?>... clazz) {
        Intrinsics.checkParameterIsNotNull(apiEnv, "apiEnv");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (configParser != null) {
            for (Class<?> cls : clazz) {
                String first = configParser.a(cls).getFirst();
                if (first == null || first.length() == 0) {
                    iao.a("custom configParser " + cls.getName() + " configCode must not be null or empty !!!", apiEnv, logger);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls2 : clazz) {
            if (!this.configParserMap.containsKey(cls2)) {
                arrayList.add(cls2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.configParserMap.put((Class) it.next(), configParser != null ? configParser : jr3.INSTANCE.a());
        }
    }
}
