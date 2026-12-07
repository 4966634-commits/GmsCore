package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010!R$\u0010)\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/qom;", "", "<init>", "()V", "", "shareDirPath", "packageName", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "", "j", "()Z", "Ljava/io/File;", "shareRoot", "g", "(Ljava/io/File;Ljava/lang/String;)V", "parent", "child", "k", "(Ljava/io/File;Ljava/io/File;)Z", "label", "Lkotlin/Function0;", "block", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "extension", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", NotificationCompat.CATEGORY_MESSAGE, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "b", "Ljava/lang/Boolean;", "getCleanupEnabledOverride", "()Ljava/lang/Boolean;", "setCleanupEnabledOverride", "(Ljava/lang/Boolean;)V", "cleanupEnabledOverride", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateCleanHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateCleanHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/cleanup/TemplateCleanHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n1#2:193\n*E\n"})
/* loaded from: classes2.dex */
public final class qom {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile Boolean cleanupEnabledOverride;

    @NotNull
    public static final qom a = new qom();
    public static final int c = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            qom.a.m(this.i + " async fail: " + it.getMessage());
        }
    }

    @JvmStatic
    public static final void e(@NotNull final String shareDirPath, @NotNull final String packageName) {
        Intrinsics.checkNotNullParameter(shareDirPath, "shareDirPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        a.n("shareUpload", new Function0() { // from class: com.oplus.aiunit.vision.nom
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qom.f(shareDirPath, packageName);
            }
        });
    }

    public static final Unit f(String str, String str2) {
        a.g(new File(str), str2);
        return Unit.INSTANCE;
    }

    public static final void o(Function0 function0) {
        function0.invoke();
    }

    public static final void p() {
    }

    public final void g(@NotNull File shareRoot, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (i("shareUpload") && !StringsKt.isBlank(packageName)) {
            h(shareRoot, packageName, "bin", "shareUploadBin");
            h(shareRoot, packageName, "zip", "shareUploadZip");
        }
    }

    public final boolean h(File parent, String packageName, String extension, String label) {
        Object objM4889constructorimpl;
        boolean z = false;
        if (StringsKt.isBlank(packageName)) {
            return false;
        }
        File file = new File(parent, packageName + "." + extension);
        if (!file.exists()) {
            return true;
        }
        if (!k(parent, file)) {
            m(label + " reject unsafe path=" + file.getPath());
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (file.delete() && !file.exists()) {
                z = true;
            }
            if (z) {
                l(label + " deleted " + file.getPath());
            } else {
                m(label + " delete incomplete path=" + file.getPath());
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            a.m(label + " delete fail: " + thM4892exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean i(String label) {
        if (j()) {
            return true;
        }
        l(label + " skipped: cleanup disabled (prerelease)");
        return false;
    }

    public final boolean j() {
        Object objM4889constructorimpl;
        Boolean bool = cleanupEnabledOverride;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(!ml0.t()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.TRUE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool2;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean k(@NotNull File parent, @NotNull File child) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(parent.getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        File file = (File) objM4889constructorimpl;
        if (file == null) {
            return false;
        }
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(child.getCanonicalFile());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
            objM4889constructorimpl2 = null;
        }
        File file2 = (File) objM4889constructorimpl2;
        if (file2 == null || Intrinsics.areEqual(file2, file)) {
            return false;
        }
        String str = file.getPath() + File.separator;
        String path = file2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return StringsKt.startsWith$default(path, str, false, 2, (Object) null);
    }

    public final void l(String msg) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.d("TemplateCleanHelper", msg);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void m(String msg) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.g("TemplateCleanHelper", msg);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void n(String label, final Function0<Unit> block) {
        sk3.f(new qr() { // from class: com.oplus.aiunit.vision.oom
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                qom.o(block);
            }
        }).k(pz8.b("wf_template_clean_" + label)).i(new qr() { // from class: com.oplus.aiunit.vision.pom
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                qom.p();
            }
        }, new a(label));
    }
}
