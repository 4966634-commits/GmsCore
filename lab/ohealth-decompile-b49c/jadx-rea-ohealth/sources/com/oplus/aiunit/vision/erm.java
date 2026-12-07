package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\"\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJI\u0010!\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b!\u0010\"J?\u0010'\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\bJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010\bJ\u0015\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010\bJ\u0015\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\bJ\u0015\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010\bJ\u0015\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b0\u00101J5\u00105\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u00103\u001a\u000202¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u0002022\u0006\u00107\u001a\u000202¢\u0006\u0004\b8\u00109JI\u0010:\u001a\u0002022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b:\u0010;J5\u00107\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b7\u0010<J\u0017\u0010=\u001a\u0004\u0018\u00010#2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b=\u0010>Ja\u0010F\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00152\n\b\u0002\u0010E\u001a\u0004\u0018\u00010#¢\u0006\u0004\bF\u0010GJ1\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJc\u0010M\u001a\u0014\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?0L2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00152\n\b\u0002\u0010E\u001a\u0004\u0018\u00010#¢\u0006\u0004\bM\u0010NJS\u0010P\u001a\u0016\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0018\u00010L2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\u0006¢\u0006\u0004\bP\u0010QJ9\u0010S\u001a\u0014\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?0L2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u0006¢\u0006\u0004\bS\u0010TJ\u001d\u0010U\u001a\u00020\u00062\u0006\u00105\u001a\u00020\n2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\n¢\u0006\u0004\bX\u0010\rJ\u001d\u0010Z\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J1\u0010\\\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\\\u0010]J+\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u0019¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\ba\u0010bJ?\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010O\u001a\u00020\u0006¢\u0006\u0004\bd\u0010eJI\u0010W\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bW\u0010\"J/\u0010h\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010f\u001a\u00020?2\u0006\u0010g\u001a\u00020?H\u0000¢\u0006\u0004\bh\u0010iR\u0017\u0010m\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u0010j\u001a\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lcom/oplus/aiunit/vision/erm;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "g", "Lcom/oplus/aiunit/vision/i9n;", "window", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/i9n;)Z", "", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "Landroid/content/Context;", "context", "videoUri", "Lkotlin/Pair;", "", "B", "(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;", ResourcesUtil.ResourceType.RAW, "Landroid/net/Uri;", "I", "(Ljava/lang/String;)Landroid/net/Uri;", "H", "(Ljava/lang/String;)Lkotlin/Pair;", "viewW", "viewH", "splitPortraitLayoutSize", "C", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILkotlin/Pair;Landroid/content/Context;)Lcom/oplus/aiunit/vision/i9n;", "Landroid/graphics/RectF;", "limitNorm", "contentW", "contentH", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/RectF;IIII)Lcom/oplus/aiunit/vision/i9n;", "e", ExifInterface.LONGITUDE_EAST, UserInfo.SEX_FEMALE, "D", "d", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/ic4;", "crop", "Landroid/graphics/Matrix;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIILcom/oplus/aiunit/vision/ic4;)Landroid/graphics/Matrix;", "b", "f", "(Lcom/oplus/aiunit/vision/ic4;Lcom/oplus/aiunit/vision/ic4;)Z", "u", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILkotlin/Pair;Landroid/content/Context;)Lcom/oplus/aiunit/vision/ic4;", "(IIIILcom/oplus/aiunit/vision/i9n;)Landroid/graphics/Matrix;", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/RectF;", "", "contentScale", "translateX", "translateY", "recordedViewW", "recordedViewH", "limitRectNorm", "J", "(IIIIFFFIILandroid/graphics/RectF;)Lcom/oplus/aiunit/vision/i9n;", "hostViewW", "hostViewH", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Lkotlin/Pair;", "Lkotlin/Triple;", CmcdData.OBJECT_TYPE_MANIFEST, "(IIIILcom/oplus/aiunit/vision/i9n;IILandroid/graphics/RectF;)Lkotlin/Triple;", "dofEnabled", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/ic4;IIZ)Lkotlin/Triple;", "item", "y", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lkotlin/Triple;", "j", "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/i9n;)Z", "w", CmcdData.STREAMING_FORMAT_HLS, "mediaLoadKey", "K", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/lang/String;", TtmlNode.TAG_P, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILandroid/content/Context;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "portraitSplitUri", "G", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "z", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lkotlin/Pair;", "portraitSplitPath", "k", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Z)Lkotlin/Pair;", "viewAspect", "contentAspect", "r", "(Lcom/oplus/aiunit/vision/i9n;Landroid/graphics/RectF;FF)Lcom/oplus/aiunit/vision/i9n;", "Lcom/oplus/aiunit/vision/i9n;", "getDEFAULT_TEXTURE_WINDOW", "()Lcom/oplus/aiunit/vision/i9n;", "DEFAULT_TEXTURE_WINDOW", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditDepthViewMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditDepthViewMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditDepthViewMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
/* loaded from: classes2.dex */
public final class erm {

    @NotNull
    public static final erm a = new erm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final TextureWindowState DEFAULT_TEXTURE_WINDOW = new TextureWindowState(1.0f, 1.0f, 0.0f, 0.0f);
    public static final int c = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ic4 v(erm ermVar, TemplateImageItem templateImageItem, int i, int i2, Pair pair, Context context, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            pair = null;
        }
        if ((i3 & 16) != 0) {
            context = null;
        }
        return ermVar.u(templateImageItem, i, i2, pair, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextureWindowState x(erm ermVar, TemplateImageItem templateImageItem, int i, int i2, Pair pair, Context context, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            pair = null;
        }
        if ((i3 & 16) != 0) {
            context = null;
        }
        return ermVar.w(templateImageItem, i, i2, pair, context);
    }

    @NotNull
    public final Pair<Integer, Integer> A(@NotNull TemplateImageItem template, int hostViewW, int hostViewH) {
        Intrinsics.checkNotNullParameter(template, "template");
        int widthPx = template.getWidthPx();
        int heightPx = template.getHeightPx();
        return (widthPx <= 0 || heightPx <= 0) ? TuplesKt.to(Integer.valueOf(hostViewW), Integer.valueOf(hostViewH)) : TuplesKt.to(Integer.valueOf(widthPx), Integer.valueOf(heightPx));
    }

    public final Pair<Integer, Integer> B(Context context, String videoUri) {
        Uri uriI;
        Pair<Integer, Integer> pairC;
        if (videoUri != null) {
            if (StringsKt.isBlank(videoUri)) {
                videoUri = null;
            }
            if (videoUri != null) {
                return (context == null || (uriI = I(videoUri)) == null || (pairC = dm5.a.c(context, uriI)) == null) ? H(videoUri) : pairC;
            }
        }
        return null;
    }

    public final TextureWindowState C(TemplateImageItem template, int viewW, int viewH, Pair<Integer, Integer> splitPortraitLayoutSize, Context context) {
        erm ermVar;
        RectF rectFT = template.isCoop() ? null : t(template);
        if (c(template)) {
            return new TextureWindowState(template.getTextureWindowVisibleW(), template.getTextureWindowVisibleH(), template.getTextureWindowPanX(), template.getTextureWindowPanY());
        }
        boolean zB = g3n.a.b(template);
        Pair<Integer, Integer> pairK = (splitPortraitLayoutSize == null || !zB) ? null : splitPortraitLayoutSize;
        if (pairK == null || pairK.getFirst().intValue() <= 0 || pairK.getSecond().intValue() <= 0) {
            ermVar = this;
            pairK = ermVar.k(context, template, e3n.j(template), zB);
            if (pairK == null) {
                return null;
            }
        } else {
            ermVar = this;
        }
        int iIntValue = pairK.component1().intValue();
        int iIntValue2 = pairK.component2().intValue();
        Pair<Integer, Integer> pairA = A(template, viewW, viewH);
        int iIntValue3 = pairA.component1().intValue();
        int iIntValue4 = pairA.component2().intValue();
        if (!e(template) && !d(template)) {
            return rj5.a.e(iIntValue3 / iIntValue4, iIntValue / iIntValue2, rectFT);
        }
        TextureWindowState textureWindowStateJ = ermVar.J(iIntValue3, iIntValue4, iIntValue, iIntValue2, template.getContentScale(), template.getContentTranslateX(), template.getContentTranslateY(), template.getContentViewWidth(), template.getContentViewHeight(), rectFT);
        return !e(template) ? textureWindowStateJ : TextureWindowState.b(textureWindowStateJ, 0.0f, 0.0f, template.getTextureWindowPanX(), template.getTextureWindowPanY(), 3, null);
    }

    public final boolean D(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        return template.isVideoSlot() && !e(template) && !d(template) && template.getOrigin() == null;
    }

    public final boolean E(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (e(template)) {
            return true;
        }
        if (template.getUserImageReplaced() && g(template)) {
            return true;
        }
        return d(template);
    }

    public final boolean F(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (e(template) || !template.getUserImageReplaced() || d(template)) {
            return false;
        }
        return g(template) || template.isVideoSlot();
    }

    @Nullable
    public final Pair<Integer, Integer> G(@NotNull Context context, @NotNull Uri portraitSplitUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(portraitSplitUri, "portraitSplitUri");
        return zn5.a.b(context, portraitSplitUri);
    }

    public final Pair<Integer, Integer> H(String raw) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        int iIntValue = 0;
        Pair<Integer, Integer> pair = null;
        if (StringsKt.startsWith$default(raw, "content:", false, 2, (Object) null)) {
            return null;
        }
        if (StringsKt.startsWith$default(raw, "file:", false, 2, (Object) null)) {
            raw = Uri.parse(raw).getPath();
        }
        if (raw != null) {
            if (StringsKt.isBlank(raw) || !new File(raw).exists()) {
                raw = null;
            }
            if (raw != null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(raw);
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        if (strExtractMetadata == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata)) == null) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                mediaMetadataRetriever.release();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                return null;
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m4889constructorimpl(ResultKt.createFailure(th));
                                return null;
                            }
                        }
                        int iIntValue2 = intOrNull.intValue();
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        if (strExtractMetadata2 == null || (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                mediaMetadataRetriever.release();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                return null;
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m4889constructorimpl(ResultKt.createFailure(th2));
                                return null;
                            }
                        }
                        int iIntValue3 = intOrNull2.intValue();
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                        if (strExtractMetadata3 != null && (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata3)) != null) {
                            iIntValue = intOrNull3.intValue();
                        }
                        if (iIntValue == 90 || iIntValue == 270) {
                            iIntValue3 = iIntValue2;
                            iIntValue2 = iIntValue3;
                        }
                        pair = TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
                        Result.Companion companion5 = Result.INSTANCE;
                        mediaMetadataRetriever.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th3));
                    }
                } catch (Exception unused) {
                    Result.Companion companion7 = Result.INSTANCE;
                    mediaMetadataRetriever.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    try {
                        Result.Companion companion8 = Result.INSTANCE;
                        mediaMetadataRetriever.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th5) {
                        Result.Companion companion9 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th5));
                    }
                    throw th4;
                }
            }
        }
        return pair;
    }

    public final Uri I(String raw) {
        return (StringsKt.startsWith$default(raw, "content:", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "file:", false, 2, (Object) null)) ? Uri.parse(raw) : Uri.fromFile(new File(raw));
    }

    @NotNull
    public final TextureWindowState J(int viewW, int viewH, int contentW, int contentH, float contentScale, float translateX, float translateY, int recordedViewW, int recordedViewH, @Nullable RectF limitRectNorm) {
        if (viewW <= 0 || viewH <= 0 || contentW <= 0 || contentH <= 0) {
            return DEFAULT_TEXTURE_WINDOW;
        }
        if (contentScale == 0.0f) {
            return DEFAULT_TEXTURE_WINDOW;
        }
        TextureWindowState textureWindowStateI = rj5.a.i(viewW, viewH, contentW, contentH, contentScale, translateX, translateY, recordedViewW > 0 ? recordedViewW : viewW, recordedViewH > 0 ? recordedViewH : viewH, limitRectNorm);
        return i(textureWindowStateI) ? textureWindowStateI : DEFAULT_TEXTURE_WINDOW;
    }

    @NotNull
    public final String K(@NotNull TemplateImageItem template, @NotNull String mediaLoadKey) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(mediaLoadKey, "mediaLoadKey");
        if (!e(template)) {
            return template.getWidgetId() + "|" + mediaLoadKey;
        }
        return template.getWidgetId() + '|' + template.getSourceUri() + "|p=" + template.getContentViewWidth() + '|' + template.getUserImagePath() + '|' + a.n(template);
    }

    @NotNull
    public final Matrix a(int viewW, int viewH, int contentW, int contentH, @NotNull ic4 crop) {
        Intrinsics.checkNotNullParameter(crop, "crop");
        return b(viewW, viewH, contentW, contentH, jc4.a(crop));
    }

    @NotNull
    public final Matrix b(int viewW, int viewH, int contentW, int contentH, @NotNull TextureWindowState window) {
        Intrinsics.checkNotNullParameter(window, "window");
        Matrix matrix = new Matrix();
        if (viewW > 0 && viewH > 0 && contentW > 0 && contentH > 0) {
            float f = viewW;
            float f2 = viewH;
            float fCoerceIn = RangesKt.coerceIn(window.getVisibleWidth(), 0.01f, 4.0f);
            float fCoerceIn2 = RangesKt.coerceIn(window.getVisibleHeight(), 0.01f, 4.0f);
            float panX = window.getPanX();
            float f3 = f2 / (contentH * fCoerceIn2);
            float panY = f2 * ((((-0.5f) - window.getPanY()) / fCoerceIn2) + 0.5f);
            matrix.setScale(f / (contentW * fCoerceIn), f3);
            matrix.postTranslate(f * ((((-0.5f) - panX) / fCoerceIn) + 0.5f), panY);
        }
        return matrix;
    }

    public final boolean c(TemplateImageItem template) {
        return e(template) && template.getTextureWindowVisibleH() > 0.05f;
    }

    public final boolean d(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (template.isUninitializedContentTransform()) {
            return false;
        }
        return Math.abs(template.getContentTranslateX()) > 0.002f || Math.abs(template.getContentTranslateY()) > 0.002f || Math.abs(template.getContentScale() - 1.0f) > 0.002f;
    }

    public final boolean e(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        return template.getContentViewWidth() > 0 && template.getTextureWindowVisibleW() > 0.0f;
    }

    public final boolean f(@NotNull ic4 a2, @NotNull ic4 b) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return j(jc4.a(a2), jc4.a(b));
    }

    public final boolean g(TemplateImageItem template) {
        return template.isUninitializedContentTransform() && template.getTextureWindowVisibleW() <= 0.0f;
    }

    public final boolean h(@NotNull TextureWindowState w) {
        Intrinsics.checkNotNullParameter(w, "w");
        return ic4.INSTANCE.b(w);
    }

    public final boolean i(TextureWindowState window) {
        float visibleWidth = window.getVisibleWidth();
        if (0.05f > visibleWidth || visibleWidth > 4.0f) {
            return false;
        }
        float visibleHeight = window.getVisibleHeight();
        return 0.05f <= visibleHeight && visibleHeight <= 4.0f && Math.abs(window.getPanX()) <= Float.MAX_VALUE && Math.abs(window.getPanY()) <= Float.MAX_VALUE;
    }

    public final boolean j(@NotNull TextureWindowState a2, @NotNull TextureWindowState b) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Math.abs(a2.getVisibleWidth() - b.getVisibleWidth()) <= 0.002f && Math.abs(a2.getVisibleHeight() - b.getVisibleHeight()) <= 0.002f && Math.abs(a2.getPanX() - b.getPanX()) <= 0.002f && Math.abs(a2.getPanY() - b.getPanY()) <= 0.002f;
    }

    @Nullable
    public final Pair<Integer, Integer> k(@Nullable Context context, @NotNull TemplateImageItem template, @Nullable String portraitSplitPath, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (template.isVideoSlot() && dofEnabled && portraitSplitPath != null && !StringsKt.isBlank(portraitSplitPath) && context != null) {
            erm ermVar = a;
            Uri uriFromFile = Uri.fromFile(new File(portraitSplitPath));
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            Pair<Integer, Integer> pairG = ermVar.G(context, uriFromFile);
            if (pairG != null) {
                return pairG;
            }
        }
        Bitmap origin = template.getOrigin();
        if (origin != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                return TuplesKt.to(Integer.valueOf(origin.getWidth()), Integer.valueOf(origin.getHeight()));
            }
        }
        if (template.isVideoSlot()) {
            return B(context, template.getSourceUri());
        }
        return null;
    }

    @Nullable
    public final Triple<Float, Float, Float> l(@Nullable Context context, @NotNull TemplateImageItem template, @NotNull ic4 crop, int viewW, int viewH, boolean dofEnabled) {
        Pair<Integer, Integer> pairK;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(crop, "crop");
        if (viewW <= 0 || viewH <= 0 || (pairK = k(context, template, template.getVideoFusedUri(), dofEnabled)) == null) {
            return null;
        }
        return m(viewW, viewH, pairK.component1().intValue(), pairK.component2().intValue(), jc4.a(crop), viewW, viewH, t(template));
    }

    @NotNull
    public final Triple<Float, Float, Float> m(int viewW, int viewH, int contentW, int contentH, @NotNull TextureWindowState window, int recordedViewW, int recordedViewH, @Nullable RectF limitRectNorm) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (viewW <= 0 || viewH <= 0 || contentW <= 0 || contentH <= 0) {
            return new Triple<>(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        if (recordedViewW > 0) {
            viewW = recordedViewW;
        }
        if (recordedViewH > 0) {
            viewH = recordedViewH;
        }
        float fCoerceIn = RangesKt.coerceIn(window.getVisibleWidth(), 0.01f, 4.0f);
        float fCoerceIn2 = RangesKt.coerceIn(window.getVisibleHeight(), 0.01f, 4.0f);
        float f = viewW;
        float f2 = contentW;
        float f3 = f / (f2 * fCoerceIn);
        float f4 = viewH;
        float f5 = contentH;
        float f6 = f4 / (f5 * fCoerceIn2);
        if (f / f4 <= f2 / f5) {
            f3 = f6;
        }
        return new Triple<>(Float.valueOf(RangesKt.coerceIn(f3, 0.05f, 8.0f)), Float.valueOf(f * ((((-0.5f) - window.getPanX()) / fCoerceIn) + 0.5f)), Float.valueOf(f4 * ((((-0.5f) - window.getPanY()) / fCoerceIn2) + 0.5f)));
    }

    public final String n(TemplateImageItem template) {
        RectF rectFT = t(template);
        if (rectFT == null) {
            return "nomask";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(rectFT.left);
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(rectFT.top);
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(rectFT.right);
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(rectFT.bottom);
        return sb.toString();
    }

    @NotNull
    public final TemplateImageItem o(@NotNull TemplateImageItem template, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (!template.isVideoSlot()) {
            return template;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(template.getWidthPx(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(template.getHeightPx(), 1);
        TemplateImageItem templateImageItemS = s(template);
        Pair<Integer, Integer> pairK = k(context, templateImageItemS, e3n.j(templateImageItemS), g3n.a.b(templateImageItemS));
        if (pairK == null) {
            return templateImageItemS;
        }
        RectF rectFT = t(templateImageItemS);
        TextureWindowState textureWindowStateE = rj5.a.e(iCoerceAtLeast / iCoerceAtLeast2, pairK.getFirst().floatValue() / pairK.getSecond().intValue(), rectFT);
        Triple<Float, Float, Float> tripleM = m(iCoerceAtLeast, iCoerceAtLeast2, pairK.getFirst().intValue(), pairK.getSecond().intValue(), textureWindowStateE, iCoerceAtLeast, iCoerceAtLeast2, rectFT);
        return TemplateImageItem.copy$default(templateImageItemS, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, tripleM.component1().floatValue(), tripleM.component2().floatValue(), tripleM.component3().floatValue(), iCoerceAtLeast, iCoerceAtLeast2, null, null, null, false, null, null, 0L, null, null, null, null, null, null, textureWindowStateE.getVisibleWidth(), textureWindowStateE.getVisibleHeight(), textureWindowStateE.getPanX(), textureWindowStateE.getPanY(), null, false, false, null, null, null, null, null, null, -1, -31457529, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[PHI: r2
  0x0028: PHI (r2v13 java.lang.Integer) = (r2v4 java.lang.Integer), (r2v7 java.lang.Integer), (r2v10 java.lang.Integer) binds: [B:11:0x0026, B:17:0x003e, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[PHI: r2
  0x0062: PHI (r2v36 java.lang.Integer) = (r2v16 java.lang.Integer), (r2v19 java.lang.Integer) binds: [B:29:0x0060, B:36:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem p(@NotNull TemplateImageItem template, int viewW, int viewH, @Nullable Context context) {
        int iIntValue;
        int contentViewHeight;
        int iIntValue2;
        int iIntValue3;
        RectF rectFT;
        boolean zB;
        Pair<Integer, Integer> pairK;
        Intrinsics.checkNotNullParameter(template, "template");
        if (template.isVideoSlot() && e(template)) {
            Integer numValueOf = Integer.valueOf(viewW);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue4 = numValueOf.intValue();
                Integer numValueOf2 = Integer.valueOf(viewH);
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                    contentViewHeight = iIntValue;
                    Pair<Integer, Integer> pairA = A(template, iIntValue4, contentViewHeight);
                    iIntValue2 = pairA.component1().intValue();
                    iIntValue3 = pairA.component2().intValue();
                    rectFT = t(template);
                    if (rectFT != null && (pairK = k(context, template, e3n.j(template), (zB = g3n.a.b(template)))) != null) {
                        TextureWindowState textureWindowStateQ = q(template, rectFT, iIntValue2, iIntValue3, pairK.component1().intValue(), pairK.component2().intValue());
                        float visibleWidth = textureWindowStateQ.getVisibleWidth();
                        float visibleHeight = textureWindowStateQ.getVisibleHeight();
                        float panX = textureWindowStateQ.getPanX();
                        float panY = textureWindowStateQ.getPanY();
                        if (template.getContentViewWidth() > 0) {
                            iIntValue4 = template.getContentViewWidth();
                        }
                        int i = iIntValue4;
                        if (template.getContentViewHeight() > 0) {
                            contentViewHeight = template.getContentViewHeight();
                        }
                        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, i, contentViewHeight, null, null, null, false, null, null, 0L, null, null, null, null, null, null, visibleWidth, visibleHeight, panX, panY, null, false, false, null, null, null, null, null, null, -1, -31457473, 3, null);
                        Triple<Float, Float, Float> tripleY = y(context, templateImageItemCopy$default, zB);
                        return TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, tripleY.component1().floatValue(), tripleY.component2().floatValue(), tripleY.component3().floatValue(), 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -57, 3, null);
                    }
                } else {
                    numValueOf2 = Integer.valueOf(template.getContentViewHeight());
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 == null) {
                        Integer numValueOf3 = Integer.valueOf(template.getHeightPx());
                        Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    }
                    contentViewHeight = iIntValue;
                    Pair<Integer, Integer> pairA2 = A(template, iIntValue4, contentViewHeight);
                    iIntValue2 = pairA2.component1().intValue();
                    iIntValue3 = pairA2.component2().intValue();
                    rectFT = t(template);
                    if (rectFT != null) {
                        TextureWindowState textureWindowStateQ2 = q(template, rectFT, iIntValue2, iIntValue3, pairK.component1().intValue(), pairK.component2().intValue());
                        float visibleWidth2 = textureWindowStateQ2.getVisibleWidth();
                        float visibleHeight2 = textureWindowStateQ2.getVisibleHeight();
                        float panX2 = textureWindowStateQ2.getPanX();
                        float panY2 = textureWindowStateQ2.getPanY();
                        if (template.getContentViewWidth() > 0) {
                        }
                        int i2 = iIntValue4;
                        if (template.getContentViewHeight() > 0) {
                        }
                        TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, i2, contentViewHeight, null, null, null, false, null, null, 0L, null, null, null, null, null, null, visibleWidth2, visibleHeight2, panX2, panY2, null, false, false, null, null, null, null, null, null, -1, -31457473, 3, null);
                        Triple<Float, Float, Float> tripleY2 = y(context, templateImageItemCopy$default2, zB);
                        return TemplateImageItem.copy$default(templateImageItemCopy$default2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, tripleY2.component1().floatValue(), tripleY2.component2().floatValue(), tripleY2.component3().floatValue(), 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -57, 3, null);
                    }
                }
            } else {
                numValueOf = Integer.valueOf(template.getContentViewWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(template.getWidthPx());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                    }
                }
            }
        }
        return template;
    }

    public final TextureWindowState q(TemplateImageItem template, RectF limitNorm, int viewW, int viewH, int contentW, int contentH) {
        return r(new TextureWindowState(template.getTextureWindowVisibleW(), template.getTextureWindowVisibleH(), template.getTextureWindowPanX(), template.getTextureWindowPanY()), limitNorm, viewW / viewH, contentW / contentH);
    }

    @NotNull
    public final TextureWindowState r(@NotNull TextureWindowState window, @NotNull RectF limitNorm, float viewAspect, float contentAspect) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(limitNorm, "limitNorm");
        rj5 rj5Var = rj5.a;
        TextureWindowState textureWindowStateE = rj5Var.e(viewAspect, contentAspect, limitNorm);
        return (window.getVisibleWidth() <= 0.002f || window.getVisibleHeight() <= 0.002f || window.getVisibleWidth() > textureWindowStateE.getVisibleWidth() + 0.002f || window.getVisibleHeight() > textureWindowStateE.getVisibleHeight() + 0.002f) ? textureWindowStateE : rj5.b(rj5Var, new TextureWindowState(window.getVisibleWidth(), window.getVisibleHeight(), window.getPanX(), window.getPanY()), limitNorm, false, 4, null);
    }

    @NotNull
    public final TemplateImageItem s(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        TextureWindowState textureWindowState = DEFAULT_TEXTURE_WINDOW;
        return TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, textureWindowState.getPanX(), textureWindowState.getPanY(), null, false, false, null, null, null, null, null, null, -1, -31457529, 3, null);
    }

    @Nullable
    public final RectF t(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        Bitmap bitmapK = i1n.a.k(template);
        if (bitmapK != null) {
            return rj5.d(rj5.a, bitmapK, 0, 0, 6, null);
        }
        return null;
    }

    @NotNull
    public final ic4 u(@NotNull TemplateImageItem template, int viewW, int viewH, @Nullable Pair<Integer, Integer> splitPortraitLayoutSize, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(template, "template");
        return ic4.INSTANCE.a(w(template, viewW, viewH, splitPortraitLayoutSize, context));
    }

    @NotNull
    public final TextureWindowState w(@NotNull TemplateImageItem template, int viewW, int viewH, @Nullable Pair<Integer, Integer> splitPortraitLayoutSize, @Nullable Context context) {
        TextureWindowState textureWindowStateC;
        Intrinsics.checkNotNullParameter(template, "template");
        if (e(template)) {
            TextureWindowState textureWindowState = new TextureWindowState(template.getTextureWindowVisibleW(), template.getTextureWindowVisibleH(), template.getTextureWindowPanX(), template.getTextureWindowPanY());
            return (h(textureWindowState) || textureWindowState.getVisibleWidth() <= 0.0f) ? DEFAULT_TEXTURE_WINDOW : (!template.isVideoSlot() || t(template) == null || (textureWindowStateC = C(template, viewW, viewH, splitPortraitLayoutSize, context)) == null) ? textureWindowState : textureWindowStateC;
        }
        if (template.isVideoSlot()) {
            TextureWindowState textureWindowStateC2 = C(template, viewW, viewH, splitPortraitLayoutSize, context);
            return textureWindowStateC2 == null ? DEFAULT_TEXTURE_WINDOW : textureWindowStateC2;
        }
        Bitmap origin = template.getOrigin();
        if (origin == null) {
            return DEFAULT_TEXTURE_WINDOW;
        }
        Pair<Integer, Integer> pairA = A(template, viewW, viewH);
        return J(pairA.component1().intValue(), pairA.component2().intValue(), origin.getWidth(), origin.getHeight(), template.getContentScale(), template.getContentTranslateX(), template.getContentTranslateY(), template.getContentViewWidth(), template.getContentViewHeight(), t(template));
    }

    @NotNull
    public final Triple<Float, Float, Float> y(@Nullable Context context, @NotNull TemplateImageItem item, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        ic4 persistedCropRegion = item.readPersistedCropRegion();
        int contentViewWidth = item.getContentViewWidth();
        int contentViewHeight = item.getContentViewHeight();
        if (persistedCropRegion != null && contentViewWidth > 0 && contentViewHeight > 0) {
            RectF rectFT = t(item);
            Pair<Integer, Integer> pairK = k(context, item, item.getVideoFusedUri(), dofEnabled);
            if (pairK != null) {
                return a.m(contentViewWidth, contentViewHeight, pairK.component1().intValue(), pairK.component2().intValue(), jc4.a(persistedCropRegion), contentViewWidth, contentViewHeight, rectFT);
            }
        }
        return new Triple<>(Float.valueOf(item.getContentScale()), Float.valueOf(item.getContentTranslateX()), Float.valueOf(item.getContentTranslateY()));
    }

    @Nullable
    public final Pair<Integer, Integer> z(@Nullable Context context, @NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        String strJ = e3n.j(template);
        if (strJ == null || context == null) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(new File(strJ));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return G(context, uriFromFile);
    }
}
