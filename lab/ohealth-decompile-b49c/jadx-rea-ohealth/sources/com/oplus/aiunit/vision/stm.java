package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0010J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u0006*\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/stm;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "c", "d", "e", "f", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", CmcdData.STREAM_TYPE_LIVE, "n", "path", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "b", "(Landroid/graphics/Bitmap;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageLayerResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageLayerResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageLayerResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
/* loaded from: classes2.dex */
public final class stm {

    @NotNull
    public static final stm a = new stm();

    public final boolean a(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getBehindTime() || item.isVideoSlot()) {
            return false;
        }
        if (f(item)) {
            return h(item.getFgPath()) != null;
        }
        String fgPath = item.getFgPath();
        if (fgPath != null) {
            if (StringsKt.isBlank(fgPath)) {
                fgPath = null;
            }
            if (fgPath != null) {
                return new File(fgPath).exists();
            }
        }
        return false;
    }

    public final boolean b(Bitmap bitmap) {
        return bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    public final boolean c(@NotNull TemplateImageItem item) {
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isVideoSlot() || item.getBehindTime() || (bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask)) {
            return false;
        }
        return b(item.getBorder());
    }

    public final boolean d(@NotNull TemplateImageItem item) {
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(item, "item");
        if (c(item) || item.getBehindTime() || item.isVideoSlot() || (bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask)) {
            return false;
        }
        return s1n.a.b(item);
    }

    public final boolean e(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.isVideoSlot() && !item.getBehindTime()) {
            if (c(item)) {
                return true;
            }
            if (h(item.getFgPath()) != null) {
                return false;
            }
            if (d(item) || h(j(item)) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return d(item) && h(item.getFgPath()) != null;
    }

    public final boolean g(@NotNull TemplateImageItem item) {
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(item, "item");
        return (!item.isVideoSlot() || !item.getPenetrationEnabled() || item.getBehindTime() || (bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask)) ? false : true;
    }

    public final String h(String path) {
        if (path != null && !StringsKt.isBlank(path) && !StringsKt.startsWith$default(path, "content://", false, 2, (Object) null)) {
            String path2 = StringsKt.startsWith$default(path, "file://", false, 2, (Object) null) ? Uri.parse(path).getPath() : path;
            if (path2 != null && !StringsKt.isBlank(path2)) {
                String lowerCase = path2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) && !StringsKt.endsWith$default(lowerCase, ".mov", false, 2, (Object) null) && !StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null) && new File(path2).exists()) {
                    return path;
                }
            }
        }
        return null;
    }

    @Nullable
    public final String i(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return h(item.getFgPath());
    }

    @Nullable
    public final String j(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String bgPath = item.getBgPath();
        if (bgPath == null || StringsKt.isBlank(bgPath)) {
            bgPath = null;
        }
        if (item.getPenetrationEnabled()) {
            String strH = h(bgPath);
            if (strH != null) {
                return strH;
            }
        } else {
            String strH2 = h(bgPath);
            if (strH2 != null) {
                return strH2;
            }
        }
        return bgPath;
    }

    @Nullable
    public final String k(@NotNull TemplateImageItem item) {
        String fgPath;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!a(item) || (fgPath = item.getFgPath()) == null || StringsKt.isBlank(fgPath)) {
            return null;
        }
        return fgPath;
    }

    @Nullable
    public final String l(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.getBehindTime() || item.getLocked()) {
            return j(item);
        }
        String strH = h(item.getFgPath());
        return strH != null ? strH : j(item);
    }

    @Nullable
    public final String m(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return f(item) ? h(item.getFgPath()) : k(item);
    }

    @Nullable
    public final String n(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isVideoSlot()) {
            return h(item.getCover());
        }
        String strH = h(item.getSourceUri());
        return (strH == null && (strH = h(item.getCover())) == null) ? h(item.getBgPath()) : strH;
    }
}
