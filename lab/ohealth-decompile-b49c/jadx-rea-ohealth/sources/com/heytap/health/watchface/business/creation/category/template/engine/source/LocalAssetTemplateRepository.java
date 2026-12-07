package com.heytap.health.watchface.business.creation.category.template.engine.source;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.TemplateBundle;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.tzm;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\rB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/source/LocalAssetTemplateRepository;", "Lcom/oplus/aiunit/vision/tzm;", "Landroid/content/Context;", "context", "", "deviceUnique", "assetRoot", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "templateId", "configFileName", "overrideRootDir", "Lcom/oplus/aiunit/vision/kom;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isDebugAssetRes", "assetSubPath", "Ljava/io/File;", "targetDir", "f", "(ZLjava/lang/String;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "g", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalAssetTemplateRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalAssetTemplateRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/source/LocalAssetTemplateRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: classes2.dex */
public final class LocalAssetTemplateRepository implements tzm {
    public static final int e = 8;

    @NotNull
    public static final Regex f = new Regex("\"version\"\\s*:\\s*\"([^\"]*)\"");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String deviceUnique;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String assetRoot;

    public LocalAssetTemplateRepository(@NotNull Context context, @NotNull String deviceUnique, @NotNull String assetRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUnique, "deviceUnique");
        Intrinsics.checkNotNullParameter(assetRoot, "assetRoot");
        this.context = context;
        this.deviceUnique = deviceUnique;
        this.assetRoot = assetRoot;
    }

    @Override // com.oplus.aiunit.vision.tzm
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Continuation<? super TemplateBundle> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new LocalAssetTemplateRepository$load$2(str, this, str2, str3, null), continuation);
    }

    public final String f(boolean isDebugAssetRes, String assetSubPath, File targetDir, String configFileName) {
        hnp.a("LocalAssetTemplateRepo", "ensureLocalCopy " + targetDir);
        String absolutePath = targetDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String g(String configFileName) {
        String string = StringsKt.trim((CharSequence) configFileName).toString();
        if (StringsKt.isBlank(string)) {
            return "template.json";
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '/', (String) null, 2, (Object) null);
        String str = StringsKt.endsWith$default(strSubstringAfterLast$default, ".json", false, 2, (Object) null) ? strSubstringAfterLast$default : null;
        return str == null ? "template.json" : str;
    }

    public /* synthetic */ LocalAssetTemplateRepository(Context context, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? "template_demo" : str2);
    }
}
