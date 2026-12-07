package okio.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.cn7;
import com.oplus.aiunit.vision.jae;
import com.oplus.aiunit.vision.s1q;
import com.oplus.aiunit.vision.sm7;
import com.oplus.aiunit.vision.xn7;
import com.oplus.aiunit.vision.ztj;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 &2\u00020\u0001:\u00010B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010!J\u0013\u0010(\u001a\u00020'*\u00020\bH\u0002¢\u0006\u0004\b(\u0010)R-\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0*0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lokio/internal/ResourceFileSystem;", "Lcom/oplus/aiunit/vision/xn7;", "Ljava/lang/ClassLoader;", "classLoader", "", "indexEagerly", "<init>", "(Ljava/lang/ClassLoader;Z)V", "Lcom/oplus/aiunit/vision/jae;", "path", "r", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/jae;", "dir", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/jae;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "file", "Lcom/oplus/aiunit/vision/sm7;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/sm7;", "mustCreate", "mustExist", "n", "(Lcom/oplus/aiunit/vision/jae;ZZ)Lcom/oplus/aiunit/vision/sm7;", "Lcom/oplus/aiunit/vision/cn7;", "k", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/cn7;", "Lcom/oplus/aiunit/vision/ztj;", "o", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/ztj;", "", "d", "(Lcom/oplus/aiunit/vision/jae;Z)V", "source", TypedValues.AttributesType.S_TARGET, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;)V", "f", "", "t", "(Lcom/oplus/aiunit/vision/jae;)Ljava/lang/String;", "Lkotlin/Pair;", "e", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/List;", "roots", "Companion", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n766#2:213\n857#2,2:214\n1549#2:216\n1620#2,3:217\n766#2:220\n857#2,2:221\n1549#2:223\n1620#2,3:224\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n72#1:213\n72#1:214,2\n73#1:216\n73#1:217,3\n88#1:220\n88#1:221,2\n89#1:223\n89#1:224,3\n*E\n"})
/* loaded from: classes12.dex */
public final class ResourceFileSystem extends xn7 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Deprecated
    @NotNull
    public static final jae g = jae.Companion.e(jae.INSTANCE, "/", false, 1, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy roots;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t*\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n*\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lokio/internal/ResourceFileSystem$Companion;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jae;", TtmlNode.RUBY_BASE, "d", "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/jae;", "Ljava/lang/ClassLoader;", "", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/xn7;", "e", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "f", "(Ljava/net/URL;)Lkotlin/Pair;", "g", "path", "", "c", "(Lcom/oplus/aiunit/vision/jae;)Z", "ROOT", "Lcom/oplus/aiunit/vision/jae;", "b", "()Lcom/oplus/aiunit/vision/jae;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1603#2,9:213\n1855#2:222\n1856#2:224\n1612#2:225\n1603#2,9:226\n1855#2:235\n1856#2:237\n1612#2:238\n1#3:223\n1#3:236\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem$Companion\n*L\n183#1:213,9\n183#1:222\n183#1:224\n183#1:225\n184#1:226,9\n184#1:235\n184#1:237\n184#1:238\n183#1:223\n184#1:236\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final jae b() {
            return ResourceFileSystem.g;
        }

        public final boolean c(jae path) {
            return !StringsKt.endsWith(path.j(), ".class", true);
        }

        @NotNull
        public final jae d(@NotNull jae jaeVar, @NotNull jae base) {
            Intrinsics.checkNotNullParameter(jaeVar, "<this>");
            Intrinsics.checkNotNullParameter(base, "base");
            return b().q(StringsKt.replace$default(StringsKt.removePrefix(jaeVar.toString(), (CharSequence) base.toString()), AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
        }

        @NotNull
        public final List<Pair<xn7, jae>> e(@NotNull ClassLoader classLoader) throws IOException {
            Intrinsics.checkNotNullParameter(classLoader, "<this>");
            Enumeration<URL> resources = classLoader.getResources("");
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(\"\")");
            ArrayList<URL> list = Collections.list(resources);
            Intrinsics.checkNotNullExpressionValue(list, "list(this)");
            ArrayList arrayList = new ArrayList();
            for (URL it : list) {
                Companion companion = ResourceFileSystem.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Pair<xn7, jae> pairF = companion.f(it);
                if (pairF != null) {
                    arrayList.add(pairF);
                }
            }
            Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(\"META-INF/MANIFEST.MF\")");
            ArrayList<URL> list2 = Collections.list(resources2);
            Intrinsics.checkNotNullExpressionValue(list2, "list(this)");
            ArrayList arrayList2 = new ArrayList();
            for (URL it2 : list2) {
                Companion companion2 = ResourceFileSystem.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                Pair<xn7, jae> pairG = companion2.g(it2);
                if (pairG != null) {
                    arrayList2.add(pairG);
                }
            }
            return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
        }

        @Nullable
        public final Pair<xn7, jae> f(@NotNull URL url) {
            Intrinsics.checkNotNullParameter(url, "<this>");
            if (Intrinsics.areEqual(url.getProtocol(), "file")) {
                return TuplesKt.to(xn7.b, jae.Companion.d(jae.INSTANCE, new File(url.toURI()), false, 1, null));
            }
            return null;
        }

        @Nullable
        public final Pair<xn7, jae> g(@NotNull URL url) {
            int iLastIndexOf$default;
            Intrinsics.checkNotNullParameter(url, "<this>");
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            if (!StringsKt.startsWith$default(string, "jar:file:", false, 2, (Object) null) || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) string, "!", 0, false, 6, (Object) null)) == -1) {
                return null;
            }
            jae.Companion companion = jae.INSTANCE;
            String strSubstring = string.substring(4, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return TuplesKt.to(ZipFilesKt.d(jae.Companion.d(companion, new File(URI.create(strSubstring)), false, 1, null), xn7.b, new Function1<s1q, Boolean>() { // from class: okio.internal.ResourceFileSystem$Companion$toJarRoot$zip$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull s1q entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    return Boolean.valueOf(ResourceFileSystem.INSTANCE.c(entry.getCanonicalPath()));
                }
            }), b());
        }

        public Companion() {
        }
    }

    public ResourceFileSystem(@NotNull final ClassLoader classLoader, boolean z) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.roots = LazyKt.lazy(new Function0<List<? extends Pair<? extends xn7, ? extends jae>>>() { // from class: okio.internal.ResourceFileSystem$roots$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends Pair<? extends xn7, ? extends jae>> invoke() {
                return ResourceFileSystem.INSTANCE.e(classLoader);
            }
        });
        if (z) {
            s().size();
        }
    }

    private final jae r(jae path) {
        return g.p(path, true);
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void a(@NotNull jae source, @NotNull jae target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void d(@NotNull jae dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void f(@NotNull jae path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public List<jae> h(@NotNull jae dir) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strT = t(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair<xn7, jae> pair : s()) {
            xn7 xn7VarComponent1 = pair.component1();
            jae jaeVarComponent2 = pair.component2();
            try {
                List<jae> listH = xn7VarComponent1.h(jaeVarComponent2.q(strT));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listH) {
                    if (INSTANCE.c((jae) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(INSTANCE.d((jae) it.next(), jaeVarComponent2));
                }
                CollectionsKt.addAll(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.toList(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public List<jae> i(@NotNull jae dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strT = t(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<xn7, jae>> it = s().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<xn7, jae> next = it.next();
            xn7 xn7VarComponent1 = next.component1();
            jae jaeVarComponent2 = next.component2();
            List<jae> listI = xn7VarComponent1.i(jaeVarComponent2.q(strT));
            if (listI != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listI) {
                    if (INSTANCE.c((jae) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(INSTANCE.d((jae) it2.next(), jaeVarComponent2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt.addAll(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return CollectionsKt.toList(linkedHashSet);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public cn7 k(@NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!INSTANCE.c(path)) {
            return null;
        }
        String strT = t(path);
        for (Pair<xn7, jae> pair : s()) {
            cn7 cn7VarK = pair.component1().k(pair.component2().q(strT));
            if (cn7VarK != null) {
                return cn7VarK;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 l(@NotNull jae file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!INSTANCE.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strT = t(file);
        Iterator<Pair<xn7, jae>> it = s().iterator();
        while (it.hasNext()) {
            Pair<xn7, jae> next = it.next();
            try {
                return next.component1().l(next.component2().q(strT));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 n(@NotNull jae file, boolean mustCreate, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public ztj o(@NotNull jae file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!INSTANCE.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strT = t(file);
        Iterator<Pair<xn7, jae>> it = s().iterator();
        while (it.hasNext()) {
            Pair<xn7, jae> next = it.next();
            try {
                return next.component1().o(next.component2().q(strT));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    public final List<Pair<xn7, jae>> s() {
        return (List) this.roots.getValue();
    }

    public final String t(jae jaeVar) {
        return r(jaeVar).n(g).toString();
    }
}
