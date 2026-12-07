package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.k3n;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/VideoSwitchPlaceholderBinder;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", TypedValues.AttributesType.S_TARGET, "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "allowCachedStrokeCover", "e", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "artifacts", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAMING_FORMAT_HLS, "", "path", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoSwitchPlaceholderBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSwitchPlaceholderBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/VideoSwitchPlaceholderBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoSwitchPlaceholderBinder {

    @NotNull
    public static final VideoSwitchPlaceholderBinder a = new VideoSwitchPlaceholderBinder();

    @Nullable
    public final Object e(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, @Nullable nsh nshVar, boolean z, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoSwitchPlaceholderBinder$bind$2(nshVar, templateImageItem, z, context, null), continuation);
    }

    public final TemplateImageItem f(TemplateImageItem item, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d artifacts) {
        String strA;
        return (i(item.getCover()) != null || artifacts == null || (strA = artifacts.A()) == null) ? item : TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, strA, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8388609, -1, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[PHI: r0
  0x0026: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v9 java.lang.String) binds: [B:7:0x0018, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem g(TemplateImageItem item, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d artifacts, boolean allowCachedStrokeCover) {
        if (item.getStrokeParams().getEnabled() && allowCachedStrokeCover) {
            String strI = i(item.getStrokeCoverImagePath());
            if (strI == null) {
                strI = artifacts != null ? artifacts.F() : null;
                if (strI != null) {
                }
            } else if (!Intrinsics.areEqual(strI, item.getStrokeCoverImagePath())) {
                return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, strI, null, null, null, -1, -1073741825, 3, null);
            }
        } else if (item.getStrokeCoverImagePath() != null) {
            return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1073741825, 3, null);
        }
        return item;
    }

    public final TemplateImageItem h(TemplateImageItem item, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d artifacts) {
        s98 s98VarD;
        File fileQ;
        boolean dofEnabled = item.getDofEnabled();
        boolean enabled = item.getStrokeParams().getEnabled();
        if ((!dofEnabled && !enabled) || e3n.g(item, dofEnabled, enabled) != null || (s98VarD = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.d(dofEnabled, enabled, item.getCutoutEnabled())) == null || artifacts == null || (fileQ = artifacts.q(s98VarD)) == null || !k3n.a.a(fileQ.getAbsolutePath())) {
            return item;
        }
        String absolutePath = fileQ.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return e3n.o(item, absolutePath, s98VarD);
    }

    public final String i(String path) {
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile() || file.length() <= 0) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }
}
