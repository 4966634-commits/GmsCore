package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJe\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0019\u0010\u001aJY\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u000fJ)\u0010$\u001a\u0004\u0018\u00010\u00132\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\"\"\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/g0n;", "", "<init>", "()V", "", "pickSource", "toneIndex", "", "bgColorHex", "", "d", "(IILjava/lang/String;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "Landroid/content/Context;", "context", "slotDirPath", "Landroid/graphics/Bitmap;", "videoPreviewFrame", "editorColorArgb", "editorPickSource", "editorToneIndex", "jsonBgColorHex", "f", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "j", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Landroid/graphics/Bitmap;", "c", "", "paths", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Ljava/lang/String;)Landroid/graphics/Bitmap;", "videoUri", "b", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShadeTintColorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShadeTintColorResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateShadeTintColorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,180:1\n1#2:181\n1869#3,2:182\n13472#4,2:184\n*S KotlinDebug\n*F\n+ 1 TemplateShadeTintColorResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateShadeTintColorResolver\n*L\n152#1:182,2\n161#1:184,2\n*E\n"})
/* loaded from: classes2.dex */
public final class g0n {

    @NotNull
    public static final g0n a = new g0n();

    public static /* synthetic */ String g(g0n g0nVar, Context context, TemplateImageItem templateImageItem, String str, Bitmap bitmap, Integer num, Integer num2, Integer num3, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bitmap = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            str2 = templateImageItem.getBgColor();
        }
        return g0nVar.f(context, templateImageItem, str, bitmap, num, num2, num3, str2);
    }

    public static /* synthetic */ int k(g0n g0nVar, Context context, TemplateImageItem templateImageItem, String str, Bitmap bitmap, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bitmap = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        return g0nVar.j(context, templateImageItem, str, bitmap, num, num2, num3);
    }

    public final Bitmap a(String... paths) {
        String string;
        Bitmap bitmapB;
        int length = paths.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            String str = paths[i];
            if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                String str2 = string.length() > 0 ? string : null;
                if (str2 != null && new File(str2).exists() && (bitmapB = ln1.b(str2)) != null) {
                    return bitmapB;
                }
            }
            i++;
        }
    }

    public final Bitmap b(Context context, String videoUri) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(context, Uri.parse(videoUri));
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
                AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                objM4889constructorimpl = Result.m4889constructorimpl(frameAtTime);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateShadeTintColorResolver", "extractVideoFirstFrame failed uri=" + videoUri + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final String c(TemplateImageItem item) {
        String str;
        String parent;
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{item.getUserImagePath(), item.getFgPath(), item.getBgPath()}).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null) {
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null && (parent = new File(str2).getParent()) != null) {
                    str = StringsKt.isBlank(parent) ? null : parent;
                    if (str != null) {
                        break;
                    }
                }
            }
        }
        return str;
    }

    public final boolean d(int pickSource, int toneIndex, @Nullable String bgColorHex) {
        return (pickSource == 0 && toneIndex < 0 && otm.a.c(bgColorHex) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap e(TemplateImageItem item, String slotDirPath) {
        String widgetId = item.getWidgetId();
        if (widgetId == null && (widgetId = item.getSourceUri()) == null) {
            return null;
        }
        if (slotDirPath == null) {
            slotDirPath = c(item);
            if (slotDirPath == null) {
                return null;
            }
        } else {
            if (StringsKt.isBlank(slotDirPath)) {
                slotDirPath = null;
            }
            if (slotDirPath == null) {
            }
        }
        File file = new File(slotDirPath, "video_first_frame_" + widgetId + ".png");
        if (file.isFile()) {
            return ln1.b(file.getAbsolutePath());
        }
        return null;
    }

    @NotNull
    public final String f(@NotNull Context context, @NotNull TemplateImageItem item, @Nullable String slotDirPath, @Nullable Bitmap videoPreviewFrame, @Nullable Integer editorColorArgb, @Nullable Integer editorPickSource, @Nullable Integer editorToneIndex, @Nullable String jsonBgColorHex) {
        String strH;
        Bitmap bitmapI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (d(editorPickSource != null ? editorPickSource.intValue() : 0, editorToneIndex != null ? editorToneIndex.intValue() : -1, item.getBgColor())) {
            if (editorColorArgb != null) {
                return otm.a.a(editorColorArgb.intValue());
            }
            String bgColor = item.getBgColor();
            if (bgColor != null && otm.a.c(bgColor) != null) {
                return bgColor;
            }
        }
        String bgShadeMask = item.getBgShadeMask();
        if (bgShadeMask != null && !StringsKt.isBlank(bgShadeMask) && (bitmapI = i(context, item, slotDirPath, videoPreviewFrame)) != null) {
            Integer numC = item.isLinkage() ? fso.a.c(context, bitmapI) : fso.a.e(context, bitmapI);
            if (numC != null) {
                return otm.a.a(numC.intValue());
            }
        }
        return (!item.getContentType().isLinkage() || (strH = h(item)) == null || otm.a.c(strH) == null) ? (jsonBgColorHex == null || otm.a.c(jsonBgColorHex) == null) ? "#000000" : jsonBgColorHex : strH;
    }

    @Nullable
    public final String h(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getContentType().isLinkage()) {
            return nva.a.i(item);
        }
        String bgColor = item.getBgColor();
        if (bgColor == null || StringsKt.isBlank(bgColor)) {
            return null;
        }
        return bgColor;
    }

    public final Bitmap i(Context context, TemplateImageItem item, String slotDirPath, Bitmap videoPreviewFrame) {
        if (!item.isVideoSlot()) {
            Bitmap origin = item.getOrigin();
            if (origin != null) {
                if (origin.isRecycled()) {
                    origin = null;
                }
                if (origin != null) {
                    return origin;
                }
            }
            Bitmap bitmapA = a(item.getUserImagePath(), item.getPresetImagePath(), item.getSourceUri());
            if (bitmapA != null) {
                return bitmapA;
            }
            return null;
        }
        if (videoPreviewFrame != null) {
            if (videoPreviewFrame.isRecycled()) {
                videoPreviewFrame = null;
            }
            if (videoPreviewFrame != null) {
                return videoPreviewFrame;
            }
        }
        Bitmap bitmapE = e(item, slotDirPath);
        if (bitmapE != null) {
            return bitmapE;
        }
        String sourceUri = item.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                return b(context, sourceUri);
            }
        }
        return null;
    }

    public final int j(@NotNull Context context, @NotNull TemplateImageItem item, @Nullable String slotDirPath, @Nullable Bitmap videoPreviewFrame, @Nullable Integer editorColorArgb, @Nullable Integer editorPickSource, @Nullable Integer editorToneIndex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        String bgShadeMask = item.getBgShadeMask();
        if (bgShadeMask == null || StringsKt.isBlank(bgShadeMask)) {
            return otm.a.b();
        }
        String strG = g(this, context, item, slotDirPath, videoPreviewFrame, editorColorArgb, editorPickSource, editorToneIndex, null, 128, null);
        otm otmVar = otm.a;
        Integer numC = otmVar.c(strG);
        return numC != null ? numC.intValue() : otmVar.b();
    }
}
