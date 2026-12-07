package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/wum;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "", "packRoot", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "item", "", "index", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "path", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;I)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateInstallRemarkSanitizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateInstallRemarkSanitizer.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRemarkSanitizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1573#2:132\n1604#2,4:133\n1#3:137\n*S KotlinDebug\n*F\n+ 1 TemplateInstallRemarkSanitizer.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRemarkSanitizer\n*L\n19#1:132\n19#1:133,4\n*E\n"})
/* loaded from: classes2.dex */
public final class wum {

    @NotNull
    public static final wum a = new wum();

    public final boolean a(String path) {
        String strReplace$default = StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/template/temp/", false, 2, (Object) null)) {
            return true;
        }
        return StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/slot_", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/img/", false, 2, (Object) null);
    }

    public final boolean b(String path) {
        String lowerCase = StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "/video_", false, 2, (Object) null);
    }

    public final String c(TemplateImageItem item, String packRoot, int index) {
        String strI;
        String strI2;
        String strN;
        String strI3;
        String strF = f(item.getSourceUri(), packRoot);
        if (item.isVideoType()) {
            return ((strF != null && b(strF)) || packRoot == null || StringsKt.isBlank(packRoot) || (strN = pym.a.n(packRoot, item.getWidgetId(), index)) == null || (strI3 = nvm.a.I(strN, packRoot)) == null) ? strF : strI3;
        }
        if (strF != null) {
            return strF;
        }
        if (packRoot != null && !StringsKt.isBlank(packRoot)) {
            String strK = pym.k(pym.a, packRoot, item.getWidgetId(), index, null, 8, null);
            if (strK != null && (strI2 = nvm.a.I(strK, packRoot)) != null) {
                return strI2;
            }
            String strE = jvm.a.e(packRoot, item);
            if (strE != null && (strI = nvm.a.I(strE, packRoot)) != null) {
                return strI;
            }
        }
        return null;
    }

    @NotNull
    public final TemplateImageItem d(@NotNull TemplateImageItem item, @Nullable String packRoot, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strC = item.getUserImageReplaced() ? c(item, packRoot, index) : f(item.getSourceUri(), packRoot);
        String strF = item.isVideoType() ? f(item.getUserImagePath(), packRoot) : null;
        hnp.a("TemplateInstallRemark", "sourceUri " + item.getSourceUri() + ",cover " + item.getCover() + " motion " + item.getMotionEnabled() + " type " + item.getMediaType());
        hnp.a("TemplateInstallRemark", "sourceUri " + strC + " bg " + item.getBgPath() + " fg " + item.getFgPath());
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(item, f(item.getBgPath(), packRoot), f(item.getFgPath(), packRoot), f(item.getOverlayMaskPath(), packRoot), f(item.getBgMaskPath(), packRoot), f(item.getFgMaskPath(), packRoot), f(item.getVideoFgMaskPath(), packRoot), f(item.getBorderPath(), packRoot), null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, strC, f(item.getCover(), packRoot), false, null, strF, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, f(item.getBgShadeMask(), packRoot), false, f(item.getDofBitmapPath(), packRoot), null, 0L, null, null, f(item.getVideoMaskUri(), packRoot), f(item.getVideoStrokeMaskUri(), packRoot), f(item.getVideoFusedUri(), packRoot), null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, f(item.getBorderDofBitmapPath(), packRoot), f(item.getStrokeCoverImagePath(), packRoot), f(item.getStrokeBlackSourceVideoPath(), packRoot), null, null, -113246336, 535940095, 3, null);
        hnp.a("TemplateInstallRemark", "sourceUri " + templateImageItemCopy$default.getSourceUri() + ",cover " + templateImageItemCopy$default.getCover() + " motion " + templateImageItemCopy$default.getMotionEnabled() + " type " + templateImageItemCopy$default.getMediaType());
        return templateImageItemCopy$default;
    }

    @NotNull
    public final List<TemplateImageItem> e(@NotNull List<TemplateImageItem> items, @Nullable String packRoot) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.d((TemplateImageItem) obj, packRoot, i));
            i = i2;
        }
        return arrayList;
    }

    @Nullable
    public final String f(@Nullable String path, @Nullable String packRoot) {
        if (path == null || StringsKt.isBlank(path)) {
            return path;
        }
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)).toString();
        if (StringsKt.startsWith$default(string, "_building/", false, 2, (Object) null)) {
            string = StringsKt.removePrefix(string, (CharSequence) "_building/");
        }
        if (a(string)) {
            return null;
        }
        if (!new File(path).isAbsolute()) {
            return StringsKt.trimStart(string, '/');
        }
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        return nvm.a.I(path, packRoot);
    }
}
