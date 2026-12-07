package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/vxo;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class vxo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\bJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0002¢\u0006\u0004\b$\u0010\bJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010\t\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010(R\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010(R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010)R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0016\u0010#\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010(R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010,R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/vxo$a;", "", "", "templatePath", "<init>", "(Ljava/lang/String;)V", "pkgName", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/vxo$a;", "versionName", "j", "previewPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "editPath", "c", "Lcom/oplus/aiunit/vision/vqa;", "watchfaceName", "k", "(Lcom/oplus/aiunit/vision/vqa;)Lcom/oplus/aiunit/vision/vxo$a;", "", "", "map", "b", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/vxo$a;", "", "src", "firstSrc", "d", "(Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/vxo$a;", "Lcom/oplus/aiunit/vision/hae;", "patch", "g", "(Lcom/oplus/aiunit/vision/hae;)Lcom/oplus/aiunit/vision/vxo$a;", "color", "e", "outputPath", "f", "Lcom/oplus/aiunit/vision/vzm;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/vzm;", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/vqa;", "Ljava/util/Map;", "widgetSlotMap", "Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/hae;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String templatePath;

        /* renamed from: b, reason: from kotlin metadata */
        public String pkgName;

        /* renamed from: c, reason: from kotlin metadata */
        public String versionName;

        /* renamed from: d, reason: from kotlin metadata */
        public String previewPath;

        /* renamed from: e, reason: from kotlin metadata */
        public String editPath;

        /* renamed from: f, reason: from kotlin metadata */
        public LangDesc watchfaceName;

        /* renamed from: g, reason: from kotlin metadata */
        public Map<Integer, Integer> widgetSlotMap;

        /* renamed from: h, reason: from kotlin metadata */
        public String color;

        /* renamed from: i, reason: from kotlin metadata */
        public String outputPath;

        /* renamed from: j, reason: from kotlin metadata */
        public List<String> src;

        /* renamed from: k, reason: from kotlin metadata */
        public List<String> firstSrc;

        /* renamed from: l, reason: from kotlin metadata */
        public Patch patch;

        public a(@NotNull String templatePath) {
            Intrinsics.checkNotNullParameter(templatePath, "templatePath");
            this.templatePath = templatePath;
        }

        @NotNull
        public final vzm a() {
            String str = this.pkgName;
            Patch patch = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pkgName");
                str = null;
            }
            String str2 = this.templatePath;
            String str3 = this.outputPath;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("outputPath");
                str3 = null;
            }
            vzm vzmVar = new vzm(str, str2, str3);
            LangDesc langDesc = this.watchfaceName;
            if (langDesc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchfaceName");
                langDesc = null;
            }
            vzmVar.o(langDesc);
            String str4 = this.previewPath;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewPath");
                str4 = null;
            }
            vzmVar.l(str4);
            String str5 = this.editPath;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editPath");
                str5 = null;
            }
            vzmVar.f(str5);
            String str6 = this.color;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("color");
                str6 = null;
            }
            vzmVar.j(str6);
            String str7 = this.versionName;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("versionName");
                str7 = null;
            }
            vzmVar.n(str7);
            Map<Integer, Integer> map = this.widgetSlotMap;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetSlotMap");
                map = null;
            }
            vzmVar.e(map);
            List<String> list = this.src;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("src");
                list = null;
            }
            List<String> list2 = this.firstSrc;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstSrc");
                list2 = null;
            }
            vzmVar.i(list, list2);
            Patch patch2 = this.patch;
            if (patch2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("patch");
            } else {
                patch = patch2;
            }
            vzmVar.k(patch);
            return vzmVar;
        }

        @NotNull
        public final a b(@NotNull Map<Integer, Integer> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.widgetSlotMap = map;
            return this;
        }

        @NotNull
        public final a c(@NotNull String editPath) {
            Intrinsics.checkNotNullParameter(editPath, "editPath");
            this.editPath = editPath;
            return this;
        }

        @NotNull
        public final a d(@NotNull List<String> src, @NotNull List<String> firstSrc) {
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(firstSrc, "firstSrc");
            this.src = src;
            this.firstSrc = firstSrc;
            return this;
        }

        @NotNull
        public final a e(@NotNull String color) {
            Intrinsics.checkNotNullParameter(color, "color");
            this.color = color;
            return this;
        }

        @NotNull
        public final a f(@NotNull String outputPath) {
            Intrinsics.checkNotNullParameter(outputPath, "outputPath");
            this.outputPath = outputPath;
            return this;
        }

        @NotNull
        public final a g(@NotNull Patch patch) {
            Intrinsics.checkNotNullParameter(patch, "patch");
            this.patch = patch;
            return this;
        }

        @NotNull
        public final a h(@NotNull String pkgName) {
            Intrinsics.checkNotNullParameter(pkgName, "pkgName");
            this.pkgName = pkgName;
            return this;
        }

        @NotNull
        public final a i(@NotNull String previewPath) {
            Intrinsics.checkNotNullParameter(previewPath, "previewPath");
            this.previewPath = previewPath;
            return this;
        }

        @NotNull
        public final a j(@NotNull String versionName) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            this.versionName = versionName;
            return this;
        }

        @NotNull
        public final a k(@NotNull LangDesc watchfaceName) {
            Intrinsics.checkNotNullParameter(watchfaceName, "watchfaceName");
            this.watchfaceName = watchfaceName;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/vxo$b;", "", "<init>", "()V", "", "templatePath", "Lcom/oplus/aiunit/vision/vxo$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/vxo$a;", "TAG", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vxo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull String templatePath) {
            Intrinsics.checkNotNullParameter(templatePath, "templatePath");
            return new a(templatePath);
        }

        public Companion() {
        }
    }
}
