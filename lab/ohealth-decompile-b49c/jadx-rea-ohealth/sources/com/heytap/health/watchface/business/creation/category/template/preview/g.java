package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.a;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.s1n;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0004\b,\u0010\u001eJQ\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00122\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00101\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b3\u00104J)\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J)\u00107\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00106J3\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u001c2\b\u00100\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/g;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "screenW", "screenH", "Lcom/heytap/health/watchface/business/creation/category/template/preview/g$a;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Lcom/heytap/health/watchface/business/creation/category/template/preview/g$a;", "packIndex", "", "editableWorkspaceRoot", "packRoot", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIILjava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/g$a;", "", "isForeground", "Landroid/graphics/Bitmap;", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Landroid/graphics/Bitmap;", "liveMask", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZIIZ)Landroid/graphics/Bitmap;", "", "items", "", "b", "(Ljava/util/List;)J", "c", "itemCount", "isMultiImageTemplate", "r", "(IZ)I", "pageIndex", "vpPageCount", "f", "(Ljava/util/List;II)J", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "e", "(Lcom/oplus/aiunit/vision/azm;)J", "d", "packApply", TtmlNode.TAG_P, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIZILjava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/g$a;", "path", "k", "(Ljava/lang/String;)Ljava/lang/String;", "g", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Landroid/graphics/Bitmap;", "v", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;II)Ljava/util/List;", "mask", "j", "(Landroid/graphics/Bitmap;)J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewLayerBitmapResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewLayerBitmapResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewLayerBitmapResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1#2:311\n1869#3,2:312\n1869#3,2:314\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewLayerBitmapResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewLayerBitmapResolver\n*L\n231#1:312,2\n288#1:314,2\n*E\n"})
/* loaded from: classes2.dex */
public final class g {

    @NotNull
    public static final g a = new g();

    public static /* synthetic */ Bitmap m(g gVar, TemplateImageItem templateImageItem, boolean z, int i, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return gVar.l(templateImageItem, z, i, i2, z2);
    }

    public static /* synthetic */ VpStaticPreviewLayers q(g gVar, TemplateImageItem templateImageItem, int i, int i2, boolean z, int i3, String str, String str2, int i4, Object obj) {
        String str3;
        g gVar2;
        TemplateImageItem templateImageItem2;
        int i5;
        int i6;
        boolean z2;
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        int i7 = i3;
        String str4 = (i4 & 32) != 0 ? null : str;
        if ((i4 & 64) != 0) {
            str3 = null;
            templateImageItem2 = templateImageItem;
            i5 = i;
            i6 = i2;
            z2 = z;
            gVar2 = gVar;
        } else {
            str3 = str2;
            gVar2 = gVar;
            templateImageItem2 = templateImageItem;
            i5 = i;
            i6 = i2;
            z2 = z;
        }
        return gVar2.p(templateImageItem2, i5, i6, z2, i7, str4, str3);
    }

    public static final Bitmap u(a.FrameLayers use) {
        Intrinsics.checkNotNullParameter(use, "$this$use");
        return use.getMerged();
    }

    public final long b(@NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return d(items) + c(items);
    }

    public final long c(@NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        long j = 0;
        for (TemplateImageItem templateImageItem : items) {
            g gVar = a;
            j = j + gVar.j(templateImageItem.getBgMask()) + gVar.j(s1n.a.c(templateImageItem)) + gVar.j(g3n.a.m(templateImageItem)) + gVar.j(templateImageItem.getBorder()) + (templateImageItem.getDofEnabled() ? 1L : 0L) + (templateImageItem.getStrokeParams().getEnabled() ? 1L : 0L) + (templateImageItem.getVideoFusionModeName() != null ? r4.hashCode() : 0L) + (templateImageItem.getCutoutEnabled() ? 1L : 0L) + (templateImageItem.getUserImageReplaced() ? 1L : 0L) + (templateImageItem.getBehindTime() ? 1L : 0L) + (templateImageItem.getBgColor() != null ? r10.hashCode() : 0L);
        }
        return j;
    }

    public final long d(@NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        long jI = 0;
        for (TemplateImageItem templateImageItem : items) {
            long editVersion = jI + templateImageItem.getEditVersion();
            g gVar = a;
            jI = editVersion + gVar.i(templateImageItem.getBgPath()) + gVar.i(templateImageItem.getFgPath()) + gVar.i(templateImageItem.getSourceUri()) + gVar.i(templateImageItem.getVideoFusedUri()) + (templateImageItem.getVideoContentKey() != null ? r8.hashCode() : 0L);
        }
        return jI;
    }

    public final long e(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return c(frame.e());
    }

    public final long f(@NotNull List<TemplateImageItem> items, int pageIndex, int vpPageCount) {
        Intrinsics.checkNotNullParameter(items, "items");
        return c(h(items, pageIndex, vpPageCount));
    }

    public final Bitmap g(String path) {
        Object objM4889constructorimpl;
        if (path == null || StringsKt.isBlank(path)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(path));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final List<TemplateImageItem> h(List<TemplateImageItem> items, int pageIndex, int vpPageCount) {
        return items.isEmpty() ? CollectionsKt.emptyList() : vpPageCount <= 1 ? items : CollectionsKt.listOf(items.get(RangesKt.coerceIn(pageIndex, 0, CollectionsKt.getLastIndex(items))));
    }

    public final long i(String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return 0L;
        }
        File file = new File(path);
        if (!file.exists()) {
            return path.hashCode();
        }
        return path.hashCode() ^ file.lastModified();
    }

    public final long j(Bitmap mask) {
        if (mask == null || mask.isRecycled()) {
            return 0L;
        }
        return System.identityHashCode(mask);
    }

    public final String k(String path) {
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
    public final Bitmap l(@NotNull TemplateImageItem item, boolean isForeground, int screenW, int screenH, boolean liveMask) {
        Object objM4889constructorimpl;
        Bitmap bitmapG;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getBehindTime() && isForeground) {
            return null;
        }
        if (!isForeground && item.isVideoSlot() && !liveMask) {
            String strN = stm.a.n(item);
            if (strN == null || StringsKt.isBlank(strN) || (bitmapG = g(strN)) == null) {
                return null;
            }
            return bitmapG;
        }
        if (!liveMask) {
            String strK = isForeground ? stm.a.k(item) : stm.a.j(item);
            if (strK != null && !StringsKt.isBlank(strK)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(strK));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Bitmap bitmap = (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
                if (bitmap != null) {
                    return bitmap;
                }
            }
        }
        return isForeground ? v(item, screenW, screenH) : t(item, screenW, screenH);
    }

    @Nullable
    public final Bitmap n(@NotNull TemplateImageItem item, boolean isForeground) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getBehindTime() && isForeground) {
            return null;
        }
        return g(k(isForeground ? stm.a.k(item) : stm.a.j(item)));
    }

    @NotNull
    public final VpStaticPreviewLayers o(@NotNull TemplateImageItem item, int screenW, int screenH, int packIndex, @Nullable String editableWorkspaceRoot, @Nullable String packRoot) {
        Intrinsics.checkNotNullParameter(item, "item");
        return p(item, screenW, screenH, true, packIndex, editableWorkspaceRoot, packRoot);
    }

    public final VpStaticPreviewLayers p(TemplateImageItem item, int screenW, int screenH, boolean packApply, int packIndex, String editableWorkspaceRoot, String packRoot) {
        TemplateImageItem templateImageItem;
        int i;
        String str;
        String str2;
        String strJ;
        String strK;
        String strF;
        if (packApply) {
            q1n q1nVar = q1n.a;
            stm stmVar = stm.a;
            templateImageItem = item;
            i = packIndex;
            str = editableWorkspaceRoot;
            str2 = packRoot;
            strJ = q1nVar.F(stmVar.j(item), templateImageItem, i, str, str2, "bg");
            if (strJ == null) {
                strJ = stmVar.j(templateImageItem);
            }
        } else {
            templateImageItem = item;
            i = packIndex;
            str = editableWorkspaceRoot;
            str2 = packRoot;
            strJ = stm.a.j(templateImageItem);
        }
        Bitmap bitmapG = g(k(strJ));
        String str3 = bitmapG != null ? "bakedBg" : "missing";
        if (packApply) {
            strK = stm.a.m(templateImageItem);
        } else {
            stm stmVar2 = stm.a;
            strK = stmVar2.a(templateImageItem) ? stmVar2.k(templateImageItem) : null;
        }
        String str4 = strK;
        if (packApply && (strF = q1n.a.F(str4, templateImageItem, i, str, str2, "fg")) != null) {
            str4 = strF;
        }
        Bitmap bitmapG2 = g(k(str4));
        return new VpStaticPreviewLayers(bitmapG, bitmapG2, str3, bitmapG2 != null ? "bakedFg" : "missing", null, 16, null);
    }

    public final int r(int itemCount, boolean isMultiImageTemplate) {
        if (isMultiImageTemplate) {
            return 1;
        }
        return RangesKt.coerceAtLeast(itemCount, 1);
    }

    @NotNull
    public final VpStaticPreviewLayers s(@NotNull TemplateImageItem item, int screenW, int screenH) {
        Intrinsics.checkNotNullParameter(item, "item");
        return q(this, item, screenW, screenH, false, 0, null, null, 112, null);
    }

    public final Bitmap t(TemplateImageItem item, int screenW, int screenH) {
        if (item.getOrigin() == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : screenW;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        a.FrameLayers frameLayersM = a.a.m((!item.getPenetrationEnabled() || item.getBehindTime()) ? item : TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null), iIntValue, numValueOf2 != null ? numValueOf2.intValue() : screenH, screenW, screenH);
        if (frameLayersM != null) {
            return (Bitmap) frameLayersM.f(true, new Function1() { // from class: com.oplus.aiunit.vision.kzm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.health.watchface.business.creation.category.template.preview.g.u((a.FrameLayers) obj);
                }
            });
        }
        return null;
    }

    public final Bitmap v(TemplateImageItem item, int screenW, int screenH) {
        if (!item.getPenetrationEnabled() || rtm.c(item) == null) {
            return null;
        }
        a aVar = a.a;
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            screenW = numValueOf.intValue();
        }
        int i = screenW;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            screenH = num.intValue();
        }
        return a.o(aVar, item, i, screenH, 0.0f, 8, null);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/g$a;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "bgSource", "fgSource", "mode", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "d", "c", "Ljava/lang/String;", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.g$a, reason: from toString */
    public static final /* data */ class VpStaticPreviewLayers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap background;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foreground;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String bgSource;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fgSource;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String mode;

        public VpStaticPreviewLayers(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull String bgSource, @NotNull String fgSource, @NotNull String mode) {
            Intrinsics.checkNotNullParameter(bgSource, "bgSource");
            Intrinsics.checkNotNullParameter(fgSource, "fgSource");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.background = bitmap;
            this.foreground = bitmap2;
            this.bgSource = bgSource;
            this.fgSource = fgSource;
            this.mode = mode;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getBackground() {
            return this.background;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getBgSource() {
            return this.bgSource;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getFgSource() {
            return this.fgSource;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final Bitmap getForeground() {
            return this.foreground;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getMode() {
            return this.mode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VpStaticPreviewLayers)) {
                return false;
            }
            VpStaticPreviewLayers vpStaticPreviewLayers = (VpStaticPreviewLayers) other;
            return Intrinsics.areEqual(this.background, vpStaticPreviewLayers.background) && Intrinsics.areEqual(this.foreground, vpStaticPreviewLayers.foreground) && Intrinsics.areEqual(this.bgSource, vpStaticPreviewLayers.bgSource) && Intrinsics.areEqual(this.fgSource, vpStaticPreviewLayers.fgSource) && Intrinsics.areEqual(this.mode, vpStaticPreviewLayers.mode);
        }

        public int hashCode() {
            Bitmap bitmap = this.background;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.foreground;
            return ((((((iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + this.bgSource.hashCode()) * 31) + this.fgSource.hashCode()) * 31) + this.mode.hashCode();
        }

        @NotNull
        public String toString() {
            return "VpStaticPreviewLayers(background=" + this.background + ", foreground=" + this.foreground + ", bgSource=" + this.bgSource + ", fgSource=" + this.fgSource + ", mode=" + this.mode + ")";
        }

        public /* synthetic */ VpStaticPreviewLayers(Bitmap bitmap, Bitmap bitmap2, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bitmap, bitmap2, str, str2, (i & 16) != 0 ? "baked" : str3);
        }
    }
}
