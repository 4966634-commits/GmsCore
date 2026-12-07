package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextPaint;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.i;
import com.heytap.health.watchface.business.creation.category.template.preview.j;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.dzd;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0004JNLYB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001c\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010(Jm\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010.\u001a\u00020\u00132\b\b\u0002\u0010/\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u00104\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107J%\u00108\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b8\u0010\u0018J\u0019\u00109\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b;\u0010:J-\u0010?\u001a\u00020>2\u0006\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b?\u0010@JM\u0010G\u001a\u00020>2\u0006\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020+2\u0006\u0010C\u001a\u00020+2\u0006\u0010D\u001a\u00020+2\u0006\u0010E\u001a\u00020+2\u0006\u0010F\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\bG\u0010HJC\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ/\u0010L\u001a\u0004\u0018\u00010I2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\bL\u0010MJ9\u0010N\u001a\u0004\u0018\u0001012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u0001012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\bP\u0010QJO\u0010R\u001a\u0004\u0018\u0001012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\bR\u0010SJ=\u0010Y\u001a\u0004\u0018\u00010W2\u0006\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V¢\u0006\u0004\bY\u0010ZJ/\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b\\\u0010]JS\u0010a\u001a\u0004\u0018\u00010W2\u0006\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V2\u0014\u0010`\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0006\u0012\u0004\u0018\u00010_0^¢\u0006\u0004\ba\u0010bJK\u0010i\u001a\u0002052\u0006\u0010U\u001a\u00020T2\u0006\u0010c\u001a\u00020!2\u0006\u0010d\u001a\u00020+2\u0006\u0010e\u001a\u00020+2\u0006\u0010f\u001a\u00020\u00132\b\u0010g\u001a\u0004\u0018\u00010_2\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bi\u0010jJ9\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\u0010g\u001a\u0004\u0018\u00010_¢\u0006\u0004\bl\u0010mJE\u0010q\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0p2\u0006\u0010c\u001a\u00020!2\u0006\u0010f\u001a\u00020\u00132\b\u0010g\u001a\u0004\u0018\u00010_2\u0006\u0010n\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u0013H\u0000¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020+2\b\u0010s\u001a\u0004\u0018\u00010+¢\u0006\u0004\bt\u0010u¨\u0006v"}, d2 = {"Lcom/oplus/aiunit/vision/d4n;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "overlayScene", "", TtmlNode.TAG_P, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;)Z", "selectedSlotDof", "Lcom/oplus/aiunit/vision/n63;", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/n63;", "Landroid/content/Context;", "context", "dofEnabled", "Lkotlin/Triple;", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lkotlin/Triple;", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;)Lcom/oplus/aiunit/vision/i9n;", "v", "textureWindow", "useFusedOverlaySampling", "k", "(Lcom/oplus/aiunit/vision/i9n;Z)Z", "Lcom/oplus/aiunit/vision/d4n$c;", "D", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/oplus/aiunit/vision/d4n$c;", "", "path", "r", "(Ljava/lang/String;)Ljava/lang/String;", "effectiveDof", "Lcom/oplus/aiunit/vision/d4n$a;", "u", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lcom/oplus/aiunit/vision/d4n$a;", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "hostWidth", "hostHeight", "maskOutsideVideoAlpha", "inheritCarrierTextureWindow", "forceFullHostLayout", "Lcom/oplus/aiunit/vision/dzd$c;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILandroid/content/Context;FZZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/dzd$c;", "imagePath", "Landroid/graphics/Bitmap;", "j", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "w", "C", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "B", "bitmapWidth", "bitmapHeight", "Lcom/oplus/aiunit/vision/dzd$e;", "x", "(IIII)Lcom/oplus/aiunit/vision/dzd$e;", "positionX", "positionY", "widthPx", "heightPx", "frameScreenWidth", "frameScreenHeight", "t", "(IIIIIIII)Lcom/oplus/aiunit/vision/dzd$e;", "Lcom/oplus/aiunit/vision/dzd$b;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/dzd$b;", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;II)Lcom/oplus/aiunit/vision/dzd$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILandroid/content/Context;F)Lcom/oplus/aiunit/vision/dzd$c;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/dzd$c;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILandroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/dzd$c;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "Lkotlin/Function0;", "Landroid/widget/ImageView;", "createImageView", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/oplus/aiunit/vision/azm;IILkotlin/jvm/functions/Function0;)Landroid/widget/ImageView;", "Lcom/oplus/aiunit/vision/d4n$d;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/oplus/aiunit/vision/azm;II)Lcom/oplus/aiunit/vision/d4n$d;", "Lkotlin/Function1;", "Landroid/graphics/Typeface;", "resolveTypeface", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/oplus/aiunit/vision/azm;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroid/widget/ImageView;", "text", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "textSizePx", "typeface", "spacingPx", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Ljava/lang/String;IIFLandroid/graphics/Typeface;Ljava/lang/Float;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/d4n$b;", "y", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/oplus/aiunit/vision/azm;IILandroid/graphics/Typeface;)Lcom/oplus/aiunit/vision/d4n$b;", "templateWidthPx", "templateHeightPx", "Lkotlin/Pair;", "z", "(Ljava/lang/String;FLandroid/graphics/Typeface;FF)Lkotlin/Pair;", "weight", "q", "(Ljava/lang/Integer;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpOverlayLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpOverlayLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpOverlayLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,968:1\n1#2:969\n*E\n"})
/* loaded from: classes2.dex */
public final class d4n {

    @NotNull
    public static final d4n a = new d4n();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/d4n$a;", "", "", "enabled", "Landroid/net/Uri;", "fusedUri", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "<init>", "(ZLandroid/net/Uri;Lcom/oplus/aiunit/vision/dxd;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Landroid/net/Uri;", "()Landroid/net/Uri;", "c", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d4n$a, reason: from toString */
    public static final /* data */ class MultiSlotVideoOutlineOverlay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Uri fusedUri;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final OutlineMaskParams params;

        public MultiSlotVideoOutlineOverlay(boolean z, @Nullable Uri uri, @NotNull OutlineMaskParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.enabled = z;
            this.fusedUri = uri;
            this.params = params;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Uri getFusedUri() {
            return this.fusedUri;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final OutlineMaskParams getParams() {
            return this.params;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiSlotVideoOutlineOverlay)) {
                return false;
            }
            MultiSlotVideoOutlineOverlay multiSlotVideoOutlineOverlay = (MultiSlotVideoOutlineOverlay) other;
            return this.enabled == multiSlotVideoOutlineOverlay.enabled && Intrinsics.areEqual(this.fusedUri, multiSlotVideoOutlineOverlay.fusedUri) && Intrinsics.areEqual(this.params, multiSlotVideoOutlineOverlay.params);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.enabled) * 31;
            Uri uri = this.fusedUri;
            return ((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiSlotVideoOutlineOverlay(enabled=" + this.enabled + ", fusedUri=" + this.fusedUri + ", params=" + this.params + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/d4n$b;", "", "", "leftPx", "topPx", "widthPx", "heightPx", "", "textSizePx", "", "displayText", "spacingPx", "<init>", "(IIIIFLjava/lang/String;Ljava/lang/Float;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "f", "g", "d", "e", UserInfo.SEX_FEMALE, "()F", "Ljava/lang/String;", "Ljava/lang/Float;", "()Ljava/lang/Float;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d4n$b, reason: from toString */
    public static final /* data */ class TextOverlayExportLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int leftPx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int topPx;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int widthPx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int heightPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float textSizePx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Float spacingPx;

        public TextOverlayExportLayout(int i, int i2, int i3, int i4, float f, @NotNull String displayText, @Nullable Float f2) {
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            this.leftPx = i;
            this.topPx = i2;
            this.widthPx = i3;
            this.heightPx = i4;
            this.textSizePx = f;
            this.displayText = displayText;
            this.spacingPx = f2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        /* renamed from: b, reason: from getter */
        public final int getHeightPx() {
            return this.heightPx;
        }

        /* renamed from: c, reason: from getter */
        public final int getLeftPx() {
            return this.leftPx;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final Float getSpacingPx() {
            return this.spacingPx;
        }

        /* renamed from: e, reason: from getter */
        public final float getTextSizePx() {
            return this.textSizePx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextOverlayExportLayout)) {
                return false;
            }
            TextOverlayExportLayout textOverlayExportLayout = (TextOverlayExportLayout) other;
            return this.leftPx == textOverlayExportLayout.leftPx && this.topPx == textOverlayExportLayout.topPx && this.widthPx == textOverlayExportLayout.widthPx && this.heightPx == textOverlayExportLayout.heightPx && Float.compare(this.textSizePx, textOverlayExportLayout.textSizePx) == 0 && Intrinsics.areEqual(this.displayText, textOverlayExportLayout.displayText) && Intrinsics.areEqual((Object) this.spacingPx, (Object) textOverlayExportLayout.spacingPx);
        }

        /* renamed from: f, reason: from getter */
        public final int getTopPx() {
            return this.topPx;
        }

        /* renamed from: g, reason: from getter */
        public final int getWidthPx() {
            return this.widthPx;
        }

        public int hashCode() {
            int iHashCode = ((((((((((Integer.hashCode(this.leftPx) * 31) + Integer.hashCode(this.topPx)) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx)) * 31) + Float.hashCode(this.textSizePx)) * 31) + this.displayText.hashCode()) * 31;
            Float f = this.spacingPx;
            return iHashCode + (f == null ? 0 : f.hashCode());
        }

        @NotNull
        public String toString() {
            return "TextOverlayExportLayout(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", textSizePx=" + this.textSizePx + ", displayText=" + this.displayText + ", spacingPx=" + this.spacingPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/d4n$c;", "", "", "widgetId", "sourceUri", "playbackPath", "", "dof", "strokeEnabled", "mode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "f", "b", "d", "c", "Z", "()Z", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d4n$c, reason: from toString */
    public static final /* data */ class VideoSlotPlaybackParts {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String widgetId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sourceUri;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String playbackPath;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean dof;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean strokeEnabled;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String mode;

        public VideoSlotPlaybackParts(@NotNull String widgetId, @NotNull String sourceUri, @NotNull String playbackPath, boolean z, boolean z2, @NotNull String mode) {
            Intrinsics.checkNotNullParameter(widgetId, "widgetId");
            Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
            Intrinsics.checkNotNullParameter(playbackPath, "playbackPath");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.widgetId = widgetId;
            this.sourceUri = sourceUri;
            this.playbackPath = playbackPath;
            this.dof = z;
            this.strokeEnabled = z2;
            this.mode = mode;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDof() {
            return this.dof;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMode() {
            return this.mode;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPlaybackPath() {
            return this.playbackPath;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSourceUri() {
            return this.sourceUri;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getStrokeEnabled() {
            return this.strokeEnabled;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoSlotPlaybackParts)) {
                return false;
            }
            VideoSlotPlaybackParts videoSlotPlaybackParts = (VideoSlotPlaybackParts) other;
            return Intrinsics.areEqual(this.widgetId, videoSlotPlaybackParts.widgetId) && Intrinsics.areEqual(this.sourceUri, videoSlotPlaybackParts.sourceUri) && Intrinsics.areEqual(this.playbackPath, videoSlotPlaybackParts.playbackPath) && this.dof == videoSlotPlaybackParts.dof && this.strokeEnabled == videoSlotPlaybackParts.strokeEnabled && Intrinsics.areEqual(this.mode, videoSlotPlaybackParts.mode);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getWidgetId() {
            return this.widgetId;
        }

        public int hashCode() {
            return (((((((((this.widgetId.hashCode() * 31) + this.sourceUri.hashCode()) * 31) + this.playbackPath.hashCode()) * 31) + Boolean.hashCode(this.dof)) * 31) + Boolean.hashCode(this.strokeEnabled)) * 31) + this.mode.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoSlotPlaybackParts(widgetId=" + this.widgetId + ", sourceUri=" + this.sourceUri + ", playbackPath=" + this.playbackPath + ", dof=" + this.dof + ", strokeEnabled=" + this.strokeEnabled + ", mode=" + this.mode + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/d4n$d;", "", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_LAYOUT, "<init>", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/dzd$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Lcom/oplus/aiunit/vision/dzd$e;", "()Lcom/oplus/aiunit/vision/dzd$e;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d4n$d, reason: from toString */
    public static final /* data */ class WidgetImageRender {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final dzd.RectLayout layout;

        public WidgetImageRender(@NotNull Bitmap bitmap, @NotNull dzd.RectLayout layout) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.bitmap = bitmap;
            this.layout = layout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final dzd.RectLayout getLayout() {
            return this.layout;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WidgetImageRender)) {
                return false;
            }
            WidgetImageRender widgetImageRender = (WidgetImageRender) other;
            return Intrinsics.areEqual(this.bitmap, widgetImageRender.bitmap) && Intrinsics.areEqual(this.layout, widgetImageRender.layout);
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + this.layout.hashCode();
        }

        @NotNull
        public String toString() {
            return "WidgetImageRender(bitmap=" + this.bitmap + ", layout=" + this.layout + ")";
        }
    }

    public static /* synthetic */ dzd.MaskedSlotVideo f(d4n d4nVar, TemplateImageItem templateImageItem, TemplatePreviewFrame templatePreviewFrame, int i, int i2, Context context, float f, boolean z, boolean z2, OverlayScene overlayScene, boolean z3, int i3, Object obj) {
        boolean z4;
        d4n d4nVar2;
        TemplateImageItem templateImageItem2;
        TemplatePreviewFrame templatePreviewFrame2;
        int i4;
        int i5;
        Context context2;
        float f2 = (i3 & 32) != 0 ? 0.0f : f;
        boolean z5 = (i3 & 64) != 0 ? false : z;
        boolean z6 = (i3 & 128) != 0 ? false : z2;
        OverlayScene overlayScene2 = (i3 & 256) != 0 ? OverlayScene.VP : overlayScene;
        if ((i3 & 512) != 0) {
            z4 = false;
            templateImageItem2 = templateImageItem;
            templatePreviewFrame2 = templatePreviewFrame;
            i4 = i;
            i5 = i2;
            context2 = context;
            d4nVar2 = d4nVar;
        } else {
            z4 = z3;
            d4nVar2 = d4nVar;
            templateImageItem2 = templateImageItem;
            templatePreviewFrame2 = templatePreviewFrame;
            i4 = i;
            i5 = i2;
            context2 = context;
        }
        return d4nVar2.e(templateImageItem2, templatePreviewFrame2, i4, i5, context2, f2, z5, z6, overlayScene2, z4);
    }

    public static /* synthetic */ ChromeDecision o(d4n d4nVar, TemplateImageItem templateImageItem, OverlayScene overlayScene, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            overlayScene = OverlayScene.VP;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return d4nVar.n(templateImageItem, overlayScene, z);
    }

    @Nullable
    public final WidgetImageRender A(@NotNull TemplateTopOverlayData overlay, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Bitmap bitmapJ;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(frame, "frame");
        String imagePath = overlay.getImagePath();
        if (imagePath != null) {
            if (StringsKt.isBlank(imagePath)) {
                imagePath = null;
            }
            if (imagePath == null || (bitmapJ = j(imagePath)) == null) {
                return null;
            }
            Integer tintColor = overlay.getTintColor();
            if (tintColor != null) {
                try {
                    Bitmap bitmapD = in1.d(bitmapJ, tintColor.intValue());
                    if (bitmapD != bitmapJ) {
                    }
                    if (bitmapD != null) {
                        bitmapJ = bitmapD;
                    }
                } finally {
                    bitmapJ.recycle();
                }
            }
            float fCoerceAtLeast = hostWidth / RangesKt.coerceAtLeast(frame.getScreenWidth(), 1.0f);
            float fCoerceAtLeast2 = hostHeight / RangesKt.coerceAtLeast(frame.getScreenHeight(), 1.0f);
            Float positionX = overlay.getPositionX();
            int iFloatValue = (int) ((positionX != null ? positionX.floatValue() : 0.0f) * fCoerceAtLeast);
            Float positionY = overlay.getPositionY();
            int iFloatValue2 = (int) ((positionY != null ? positionY.floatValue() : 0.0f) * fCoerceAtLeast2);
            Float width = overlay.getWidth();
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((width != null ? width.floatValue() : bitmapJ.getWidth()) * fCoerceAtLeast), 1);
            Float height = overlay.getHeight();
            return new WidgetImageRender(bitmapJ, new dzd.RectLayout(iFloatValue, iFloatValue2, iCoerceAtLeast, RangesKt.coerceAtLeast((int) ((height != null ? height.floatValue() : bitmapJ.getHeight()) * fCoerceAtLeast2), 1)));
        }
        return null;
    }

    @Nullable
    public final String B(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        VideoSlotPlaybackParts videoSlotPlaybackPartsD = D(item);
        if (videoSlotPlaybackPartsD == null) {
            return null;
        }
        TemplateStrokeParams strokeParams = item.getStrokeParams();
        StringBuilder sb = new StringBuilder();
        sb.append(videoSlotPlaybackPartsD.getWidgetId());
        sb.append('|');
        sb.append(videoSlotPlaybackPartsD.getPlaybackPath());
        sb.append('|');
        sb.append(a.r(videoSlotPlaybackPartsD.getPlaybackPath()));
        sb.append("|style=" + strokeParams.getStyle() + "|color=" + strokeParams.getColor());
        sb.append("|w=" + strokeParams.getStrokeWidth() + "|off=" + strokeParams.getStrokeOffset() + "|cap=" + strokeParams.getCapStyle());
        return sb.toString();
    }

    @Nullable
    public final String C(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        VideoSlotPlaybackParts videoSlotPlaybackPartsD = D(item);
        if (videoSlotPlaybackPartsD == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(videoSlotPlaybackPartsD.getWidgetId());
        sb.append('|');
        sb.append(videoSlotPlaybackPartsD.getSourceUri());
        sb.append('|');
        sb.append(videoSlotPlaybackPartsD.getPlaybackPath());
        sb.append("|dof=" + videoSlotPlaybackPartsD.getDof() + "|stroke=" + videoSlotPlaybackPartsD.getStrokeEnabled() + "|mode=" + videoSlotPlaybackPartsD.getMode());
        return sb.toString();
    }

    public final VideoSlotPlaybackParts D(TemplateImageItem item) {
        String sourceUri;
        String widgetId;
        String strG;
        if (!item.isVideoSlot() || (sourceUri = item.getSourceUri()) == null || StringsKt.isBlank(sourceUri) || (widgetId = item.getWidgetId()) == null) {
            return null;
        }
        boolean zB = g3n.a.b(item);
        boolean enabled = item.getStrokeParams().getEnabled();
        String str = (!item.isCoop() || enabled ? (strG = e3n.g(item, zB, enabled)) != null : (strG = e3n.j(item)) != null) ? strG : "";
        String sourceUri2 = item.getSourceUri();
        String videoFusionModeName = item.getVideoFusionModeName();
        return new VideoSlotPlaybackParts(widgetId, sourceUri2, str, zB, enabled, videoFusionModeName == null ? "" : videoFusionModeName);
    }

    @Nullable
    public final dzd.MaskedSlotVideo a(@NotNull TemplateImageItem item, int hostWidth, int hostHeight, @Nullable Context context, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(item, "item");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(hostWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(hostHeight, 1);
        return f(this, item, new TemplatePreviewFrame("edit_video_" + item.getWidgetId(), "", iCoerceAtLeast, iCoerceAtLeast2, CollectionsKt.listOf(item), false, null, 0L, null, null, null, 2016, null), iCoerceAtLeast, iCoerceAtLeast2, context, maskOutsideVideoAlpha, true, true, null, false, 768, null);
    }

    @Nullable
    public final ImageView b(@NotNull TemplateTopOverlayData overlay, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @NotNull Function0<? extends ImageView> createImageView) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(createImageView, "createImageView");
        WidgetImageRender widgetImageRenderA = A(overlay, frame, hostWidth, hostHeight);
        if (widgetImageRenderA == null) {
            return null;
        }
        ImageView imageViewInvoke = createImageView.invoke();
        imageViewInvoke.setImageBitmap(widgetImageRenderA.getBitmap());
        imageViewInvoke.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(widgetImageRenderA.getLayout().getWidthPx(), widgetImageRenderA.getLayout().getHeightPx());
        layoutParams.leftMargin = widgetImageRenderA.getLayout().getLeftPx();
        layoutParams.topMargin = widgetImageRenderA.getLayout().getTopPx();
        imageViewInvoke.setLayoutParams(layoutParams);
        return imageViewInvoke;
    }

    @Nullable
    public final dzd.Image c(@NotNull TemplateImageItem item, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @NotNull OverlayScene overlayScene, boolean selectedSlotDof) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(overlayScene, "overlayScene");
        String strL = stm.a.l(item);
        String str = (strL == null || !new File(strL).exists()) ? null : strL;
        String strE = (overlayScene == OverlayScene.EDIT && str == null) ? m3n.e(m3n.a, item, null, null, 6, null) : null;
        if (str == null) {
            str = strE;
        }
        if (str != null) {
            File file = new File(str);
            ChromeDecision chromeDecisionN = n(item, overlayScene, selectedSlotDof);
            Uri uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return new dzd.Image(uriFromFile, chromeDecisionN.getLayerZ(), 0.0f, chromeDecisionN.d(), chromeDecisionN.getTrack(), t(item.getPositionX(), item.getPositionY(), item.getWidthPx(), item.getHeightPx(), frame.getScreenWidth(), frame.getScreenHeight(), hostWidth, hostHeight), 4, null);
        }
        hnp.g("TemplateVpOverlayLayout", "buildMultiSlotImageOverlay no readable source widgetId=" + item.getWidgetId() + " scene=" + overlayScene + " src=" + item.getSourceUri() + " bg=" + item.getBgPath() + " fg=" + item.getFgPath());
        return null;
    }

    @Nullable
    public final dzd.Image d(@NotNull TemplateImageItem item, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frame, "frame");
        String strL = stm.a.l(item);
        if (strL == null) {
            return null;
        }
        File file = new File(strL);
        if (!file.exists()) {
            return null;
        }
        ChromeDecision chromeDecisionO = o(this, item, null, false, 6, null);
        Uri uriFromFile = Uri.fromFile(file);
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return new dzd.Image(uriFromFile, chromeDecisionO.getLayerZ(), 0.0f, chromeDecisionO.d(), chromeDecisionO.getTrack(), t(item.getPositionX(), item.getPositionY(), item.getWidthPx(), item.getHeightPx(), frame.getScreenWidth(), frame.getScreenHeight(), hostWidth, hostHeight), 4, null);
    }

    public final dzd.MaskedSlotVideo e(TemplateImageItem item, TemplatePreviewFrame frame, int hostWidth, int hostHeight, Context context, float maskOutsideVideoAlpha, boolean inheritCarrierTextureWindow, boolean forceFullHostLayout, OverlayScene overlayScene, boolean selectedSlotDof) {
        String sourceUri;
        Uri uri;
        TextureWindowState textureWindowState;
        boolean z;
        Triple<Float, Float, Float> tripleM;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str2;
        boolean z7;
        boolean z8;
        Bitmap bitmap;
        TextureWindowState textureWindowState2;
        boolean z9;
        dzd.RectLayout rectLayoutT;
        String str3 = null;
        Uri uriFromFile = null;
        str3 = null;
        if (!item.isCoop() ? (sourceUri = item.getSourceUri()) == null || StringsKt.isBlank(sourceUri) : (sourceUri = e3n.h(item)) == null || StringsKt.isBlank(sourceUri)) {
            sourceUri = null;
        }
        if (sourceUri == null) {
            hnp.g("TemplateVpOverlayLayout", "buildMultiSlotVideoSpec missing video path widgetId=" + item.getWidgetId() + " coop=" + item.isCoop() + " fused=" + item.getVideoFusedUri() + " source=" + item.getSourceUri());
            return null;
        }
        File file = new File(sourceUri);
        if (!file.exists() && !StringsKt.startsWith$default(sourceUri, "content:", false, 2, (Object) null)) {
            hnp.g("TemplateVpOverlayLayout", "buildMultiSlotVideoSpec video file missing widgetId=" + item.getWidgetId() + " path=" + sourceUri);
            return null;
        }
        Uri uriFromFile2 = StringsKt.startsWith$default(sourceUri, "content:", false, 2, (Object) null) ? Uri.parse(sourceUri) : Uri.fromFile(file);
        ChromeDecision chromeDecisionN = n(item, overlayScene, selectedSlotDof);
        g3n g3nVar = g3n.a;
        boolean zB = g3nVar.b(item);
        MultiSlotVideoOutlineOverlay multiSlotVideoOutlineOverlayU = u(item, zB);
        boolean enabled = item.getStrokeParams().getEnabled();
        boolean cutoutEnabled = item.getCutoutEnabled();
        if (cutoutEnabled && !e3n.c(item)) {
            hnp.b("TemplateVpOverlayLayout", "cutout portrait split fused missing widgetId=" + item.getWidgetId() + " mode=" + item.getVideoFusionModeName());
            return null;
        }
        boolean z10 = zB && multiSlotVideoOutlineOverlayU.getEnabled() && multiSlotVideoOutlineOverlayU.getFusedUri() != null;
        boolean z11 = (zB || !multiSlotVideoOutlineOverlayU.getEnabled() || multiSlotVideoOutlineOverlayU.getFusedUri() == null) ? false : true;
        if (!cutoutEnabled || enabled) {
            String strG = e3n.g(item, zB, enabled);
            if (strG != null) {
                if (zB && e3n.c(item)) {
                    str3 = strG;
                }
                if (str3 != null) {
                    uriFromFile = Uri.fromFile(new File(str3));
                    uri = uriFromFile;
                }
            }
            uri = null;
        } else {
            uri = uriFromFile;
        }
        boolean z12 = (!zB || uri == null || enabled) ? false : true;
        boolean z13 = z11 || z10 || z12 || cutoutEnabled;
        Bitmap bitmapK = i1n.a.k(item);
        Bitmap bitmapM = g3nVar.m(item);
        TextureWindowState textureWindowStateV = inheritCarrierTextureWindow ? null : (z11 || z10) ? v(item, context) : l(item, context);
        boolean z14 = inheritCarrierTextureWindow || k(textureWindowStateV, z13);
        if (z14) {
            textureWindowState = textureWindowStateV;
            z = enabled;
            tripleM = new Triple<>(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
        } else {
            textureWindowState = textureWindowStateV;
            z = enabled;
            tripleM = m(context, item, zB);
        }
        float fFloatValue = tripleM.component1().floatValue();
        float fFloatValue2 = tripleM.component2().floatValue();
        float fFloatValue3 = tripleM.component3().floatValue();
        int contentViewWidth = z14 ? 0 : item.getContentViewWidth();
        int contentViewHeight = z14 ? 0 : item.getContentViewHeight();
        boolean z15 = z11 || z10;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(hostWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(hostHeight, 1);
        if (forceFullHostLayout) {
            rectLayoutT = new dzd.RectLayout(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
            z4 = zB;
            str = " mode=";
            z8 = false;
            z2 = z11;
            str2 = "TemplateVpOverlayLayout";
            z3 = z14;
            bitmap = bitmapK;
            textureWindowState2 = textureWindowState;
            z5 = cutoutEnabled;
            z7 = z;
            z9 = true;
            z6 = z10;
        } else {
            str = " mode=";
            z2 = z11;
            z3 = z14;
            z4 = zB;
            z5 = cutoutEnabled;
            z6 = z10;
            str2 = "TemplateVpOverlayLayout";
            z7 = z;
            z8 = false;
            bitmap = bitmapK;
            textureWindowState2 = textureWindowState;
            z9 = true;
            rectLayoutT = t(item.getPositionX(), item.getPositionY(), item.getWidthPx(), item.getHeightPx(), frame.getScreenWidth(), frame.getScreenHeight(), hostWidth, hostHeight);
        }
        hnp.a(str2, "buildMultiSlotVideoSpec widgetId=" + item.getWidgetId() + " dof=" + z4 + " stroke=" + z7 + " useOutlineOnly=" + z2 + " useDepthOutline=" + z6 + " usePortraitSplitOnly=" + z12 + " portraitOnly=" + z5 + " layerZ=" + chromeDecisionN.getLayerZ() + " fused=" + item.getVideoFusedUri() + str + item.getVideoFusionModeName() + " outlineTw=" + ((z2 || z6) ? z9 : z8) + " textureWindow=" + (textureWindowState2 != null ? z9 : z8) + " twSample=" + z3 + " maskOutside=" + maskOutsideVideoAlpha + " inheritCarrier=" + inheritCarrierTextureWindow + " fullHost=" + forceFullHostLayout);
        Intrinsics.checkNotNull(uriFromFile2);
        return new dzd.MaskedSlotVideo(uriFromFile2, rectLayoutT, bitmapM, bitmap, textureWindowState2, fFloatValue, fFloatValue2, fFloatValue3, contentViewWidth, contentViewHeight, uri, z4, z2 ? multiSlotVideoOutlineOverlayU.getFusedUri() : null, z15, z15 ? multiSlotVideoOutlineOverlayU.getParams() : new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null), 0.0f, 0.0f, maskOutsideVideoAlpha, (!jym.a.P0(item) || item.isCoop()) ? z8 : z9, !item.isCoop(), z5, chromeDecisionN.getLayerZ(), 0.0f, chromeDecisionN.d(), chromeDecisionN.getTrack(), 4292608, null);
    }

    @Nullable
    public final dzd.MaskedSlotVideo g(@NotNull TemplateImageItem item, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @Nullable Context context, @NotNull OverlayScene overlayScene, boolean selectedSlotDof) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(overlayScene, "overlayScene");
        return f(this, item, frame, hostWidth, hostHeight, context, 0.0f, false, false, overlayScene, selectedSlotDof, 224, null);
    }

    @Nullable
    public final dzd.MaskedSlotVideo h(@NotNull TemplateImageItem item, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @NotNull OverlayScene overlayScene, boolean selectedSlotDof) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(overlayScene, "overlayScene");
        return f(this, item, frame, hostWidth, hostHeight, null, 0.0f, false, false, overlayScene, selectedSlotDof, 224, null);
    }

    @Nullable
    public final ImageView i(@NotNull TemplateTopOverlayData overlay, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @NotNull Function0<? extends ImageView> createImageView, @NotNull Function1<? super TemplateTopOverlayData, ? extends Typeface> resolveTypeface) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(createImageView, "createImageView");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        Typeface typefaceInvoke = resolveTypeface.invoke(overlay);
        TextOverlayExportLayout textOverlayExportLayoutY = y(overlay, frame, hostWidth, hostHeight, typefaceInvoke);
        if (textOverlayExportLayoutY == null) {
            return null;
        }
        Bitmap bitmapS = s(overlay, textOverlayExportLayoutY.getDisplayText(), textOverlayExportLayoutY.getWidthPx(), textOverlayExportLayoutY.getHeightPx(), textOverlayExportLayoutY.getTextSizePx(), typefaceInvoke, textOverlayExportLayoutY.getSpacingPx());
        ImageView imageViewInvoke = createImageView.invoke();
        imageViewInvoke.setImageBitmap(bitmapS);
        imageViewInvoke.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(textOverlayExportLayoutY.getWidthPx(), textOverlayExportLayoutY.getHeightPx());
        layoutParams.leftMargin = textOverlayExportLayoutY.getLeftPx();
        layoutParams.topMargin = textOverlayExportLayoutY.getTopPx();
        imageViewInvoke.setLayoutParams(layoutParams);
        return imageViewInvoke;
    }

    public final Bitmap j(String imagePath) {
        File file = new File(imagePath);
        if (file.exists()) {
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
        return null;
    }

    public final boolean k(TextureWindowState textureWindow, boolean useFusedOverlaySampling) {
        if (useFusedOverlaySampling) {
            return true;
        }
        return (textureWindow == null || ic4.INSTANCE.b(textureWindow)) ? false : true;
    }

    public final TextureWindowState l(TemplateImageItem item, Context context) {
        return w(item, context);
    }

    public final Triple<Float, Float, Float> m(Context context, TemplateImageItem item, boolean dofEnabled) {
        return erm.a.y(context, item, dofEnabled);
    }

    public final ChromeDecision n(TemplateImageItem item, OverlayScene overlayScene, boolean selectedSlotDof) {
        return jym.a.H0(PackLayerComponentId.MULTI_SLOT, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, overlayScene, true, false, p(item, overlayScene), selectedSlotDof, null, null, false, ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE, null));
    }

    public final boolean p(TemplateImageItem item, OverlayScene overlayScene) {
        return overlayScene == OverlayScene.EDIT ? item.getDofEnabled() : item.getBehindTime() && item.getDofEnabled();
    }

    public final int q(@Nullable Integer weight) {
        return RangesKt.coerceIn((((weight != null ? weight.intValue() : 400) + 50) / 100) * 100, 100, 900);
    }

    public final String r(String path) {
        if (StringsKt.isBlank(path)) {
            return "-";
        }
        File file = new File(path);
        if (!file.isFile()) {
            return "-";
        }
        return file.length() + ":" + file.lastModified();
    }

    @NotNull
    public final Bitmap s(@NotNull TemplateTopOverlayData overlay, @NotNull String text, int width, int height, float textSizePx, @Nullable Typeface typeface, @Nullable Float spacingPx) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(text, "text");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        TextPaint textPaint = new TextPaint(1);
        Integer textColor = overlay.getTextColor();
        textPaint.setColor(textColor != null ? textColor.intValue() : -1);
        textPaint.setTextSize(RangesKt.coerceAtLeast(textSizePx, 1.0f));
        textPaint.setTypeface(typeface);
        textPaint.setTextAlign(Paint.Align.CENTER);
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float fDescent = f2 - ((textPaint.descent() + textPaint.ascent()) / 2.0f);
        if (overlay.getSideDecorNoTint()) {
            numValueOf = null;
        } else {
            Integer textColor2 = overlay.getTextColor();
            numValueOf = Integer.valueOf(textColor2 != null ? textColor2.intValue() : -1);
        }
        com.heytap.health.watchface.business.creation.category.template.preview.i iVar = com.heytap.health.watchface.business.creation.category.template.preview.i.a;
        Bitmap bitmapB = iVar.b(overlay.getDrawableLeftPath(), numValueOf);
        Bitmap bitmapB2 = iVar.b(overlay.getDrawableRightPath(), numValueOf);
        i.Measured measuredD = iVar.d(textPaint.measureText(text), textSizePx, overlay, bitmapB, bitmapB2, spacingPx);
        if (measuredD.a()) {
            Paint paint = new Paint(1);
            paint.setFilterBitmap(true);
            iVar.c(canvas, textPaint, text, f, f2, fDescent, measuredD, bitmapB, bitmapB2, paint);
        } else {
            canvas.drawText(text, f, fDescent, textPaint);
        }
        if (bitmapB != null) {
            bitmapB.recycle();
        }
        if (bitmapB2 != null) {
            bitmapB2.recycle();
        }
        return bitmapCreateBitmap;
    }

    @NotNull
    public final dzd.RectLayout t(int positionX, int positionY, int widthPx, int heightPx, int frameScreenWidth, int frameScreenHeight, int hostWidth, int hostHeight) {
        Integer numValueOf = Integer.valueOf(widthPx);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : frameScreenWidth;
        Integer numValueOf2 = Integer.valueOf(heightPx);
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : frameScreenHeight;
        float fCoerceAtLeast = hostWidth / RangesKt.coerceAtLeast(frameScreenWidth, 1.0f);
        float fCoerceAtLeast2 = hostHeight / RangesKt.coerceAtLeast(frameScreenHeight, 1.0f);
        return new dzd.RectLayout((int) (positionX * fCoerceAtLeast), (int) (positionY * fCoerceAtLeast2), RangesKt.coerceAtLeast((int) (iIntValue * fCoerceAtLeast), 1), RangesKt.coerceAtLeast((int) (iIntValue2 * fCoerceAtLeast2), 1));
    }

    public final MultiSlotVideoOutlineOverlay u(TemplateImageItem item, boolean effectiveDof) {
        String strG;
        if (item.getStrokeParams().getEnabled() && (strG = e3n.g(item, effectiveDof, true)) != null) {
            return new MultiSlotVideoOutlineOverlay(true, Uri.fromFile(new File(strG)), VideoStrokeFusionCoordinator.a.g(item.getStrokeParams()));
        }
        return new MultiSlotVideoOutlineOverlay(false, null, new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null));
    }

    public final TextureWindowState v(TemplateImageItem item, Context context) {
        TextureWindowState textureWindowStateW = w(item, context);
        return textureWindowStateW == null ? new TextureWindowState(1.0f, 1.0f, 0.0f, 0.0f) : textureWindowStateW;
    }

    @Nullable
    public final TextureWindowState w(@NotNull TemplateImageItem item, @Nullable Context context) {
        Bitmap bitmapK;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zIsCoop = item.isCoop();
        RectF rectFD = (zIsCoop || (bitmapK = i1n.a.k(item)) == null) ? null : rj5.d(rj5.a, bitmapK, 0, 0, 6, null);
        ic4 persistedCropRegion = item.readPersistedCropRegion();
        TextureWindowState textureWindowStateA = persistedCropRegion != null ? jc4.a(persistedCropRegion) : null;
        if (textureWindowStateA != null) {
            TextureWindowState textureWindowStateA2 = rj5.a.a(textureWindowStateA, rectFD, !zIsCoop);
            if (ic4.INSTANCE.b(textureWindowStateA2)) {
                return null;
            }
            return textureWindowStateA2;
        }
        erm ermVar = erm.a;
        if (!ermVar.d(item)) {
            return null;
        }
        Pair<Integer, Integer> pairA = ermVar.A(item, RangesKt.coerceAtLeast(item.getWidthPx(), 1), RangesKt.coerceAtLeast(item.getHeightPx(), 1));
        TextureWindowState textureWindowStateA3 = rj5.a.a(erm.x(ermVar, item, pairA.component1().intValue(), pairA.component2().intValue(), null, context, 8, null), rectFD, !zIsCoop);
        if (ic4.INSTANCE.b(textureWindowStateA3)) {
            return null;
        }
        return textureWindowStateA3;
    }

    @NotNull
    public final dzd.RectLayout x(int bitmapWidth, int bitmapHeight, int hostWidth, int hostHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(bitmapWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(bitmapHeight, 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(hostWidth, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(hostHeight, 1);
        if (iCoerceAtLeast == iCoerceAtLeast3 && iCoerceAtLeast2 == iCoerceAtLeast4) {
            return new dzd.RectLayout(0, 0, iCoerceAtLeast3, iCoerceAtLeast4);
        }
        float f = iCoerceAtLeast;
        float f2 = iCoerceAtLeast2;
        float fMin = Math.min(iCoerceAtLeast3 / f, iCoerceAtLeast4 / f2);
        int iCoerceAtLeast5 = RangesKt.coerceAtLeast((int) (f * fMin), 1);
        int iCoerceAtLeast6 = RangesKt.coerceAtLeast((int) (f2 * fMin), 1);
        return new dzd.RectLayout((iCoerceAtLeast3 - iCoerceAtLeast5) / 2, (iCoerceAtLeast4 - iCoerceAtLeast6) / 2, iCoerceAtLeast5, iCoerceAtLeast6);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TextOverlayExportLayout y(@NotNull TemplateTopOverlayData overlay, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @Nullable Typeface typeface) {
        Float fValueOf;
        String strA;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(frame, "frame");
        String text = overlay.getText();
        Float fValueOf2 = null;
        if (text != null) {
            if (StringsKt.isBlank(text)) {
                text = null;
            }
            if (text != null) {
                float fCoerceAtLeast = hostWidth / RangesKt.coerceAtLeast(frame.getScreenWidth(), 1.0f);
                float fCoerceAtLeast2 = hostHeight / RangesKt.coerceAtLeast(frame.getScreenHeight(), 1.0f);
                com.heytap.health.watchface.business.creation.category.template.preview.j jVar = com.heytap.health.watchface.business.creation.category.template.preview.j.a;
                j.Result aVarB = jVar.f(overlay) ? jVar.b(overlay, typeface) : null;
                String str = (aVarB == null || (strA = aVarB.getDisplayText()) == null) ? text : strA;
                float fCoerceAtLeast3 = RangesKt.coerceAtLeast((aVarB != null ? aVarB.getTextSizePx() : TemplateTopOverlayData.INSTANCE.d(frame.getScreenWidth(), overlay.getTextSize())) * fCoerceAtLeast2, 1.0f);
                com.heytap.health.watchface.business.creation.category.template.preview.i iVar = com.heytap.health.watchface.business.creation.category.template.preview.i.a;
                Bitmap bitmapA = iVar.a(overlay.getDrawableLeftPath());
                Bitmap bitmapA2 = iVar.a(overlay.getDrawableRightPath());
                Paint paint = new Paint(1);
                paint.setTextSize(RangesKt.coerceAtLeast(fCoerceAtLeast3, 1.0f));
                paint.setTypeface(typeface);
                float fMeasureText = paint.measureText(str);
                Float drawableSpacing = overlay.getDrawableSpacing();
                if (drawableSpacing == null) {
                    fValueOf = null;
                } else {
                    if (drawableSpacing.floatValue() < 0.0f) {
                        drawableSpacing = null;
                    }
                    if (drawableSpacing != null) {
                        fValueOf = Float.valueOf(drawableSpacing.floatValue() * fCoerceAtLeast2);
                    }
                }
                i.Measured measuredD = iVar.d(fMeasureText, fCoerceAtLeast3, overlay, bitmapA, bitmapA2, fValueOf);
                Float f = fValueOf;
                if (bitmapA != null) {
                    bitmapA.recycle();
                }
                if (bitmapA2 != null) {
                    bitmapA2.recycle();
                }
                TemplateTopOverlayData.Companion companion = TemplateTopOverlayData.INSTANCE;
                float fA = companion.a(frame.getScreenHeight(), overlay.getHeight()) * fCoerceAtLeast2;
                float fCoerceAtLeast4 = RangesKt.coerceAtLeast(fCoerceAtLeast3, 1.0f);
                float fMax = Math.max(fA, Math.max(measuredD.getLeftHeight(), measuredD.getRightHeight()));
                String str2 = str;
                int iIntValue = z(str2, fCoerceAtLeast4, typeface, 0.0f, fMax).component2().intValue();
                float f2 = 0.04f * fCoerceAtLeast3;
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (measuredD.getTotalWidth() + (f2 * 2.0f)), 1);
                float fB = companion.b(frame.getScreenWidth(), overlay.getPositionX()) * fCoerceAtLeast;
                d2n d2nVar = d2n.a;
                Float width = overlay.getWidth();
                if (width != null) {
                    if (width.floatValue() <= 0.0f) {
                        width = null;
                    }
                    if (width != null) {
                        fValueOf2 = Float.valueOf(width.floatValue() * fCoerceAtLeast);
                    }
                }
                return new TextOverlayExportLayout((int) (d2nVar.b(fB, fValueOf2, measuredD.getTotalWidth(), overlay.getAlign()) - f2), (int) ((companion.c(frame.getScreenHeight(), overlay.getPositionY()) * fCoerceAtLeast2) - (iIntValue / 2.0f)), iCoerceAtLeast, iIntValue, fCoerceAtLeast3, str2, f);
            }
        }
        return null;
    }

    @NotNull
    public final Pair<Integer, Integer> z(@NotNull String text, float textSizePx, @Nullable Typeface typeface, float templateWidthPx, float templateHeightPx) {
        Intrinsics.checkNotNullParameter(text, "text");
        Paint paint = new Paint(1);
        paint.setTextSize(textSizePx);
        paint.setTypeface(typeface);
        float fMeasureText = paint.measureText(text);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.descent - fontMetrics.ascent;
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast((int) Math.max(templateWidthPx, fMeasureText + (0.04f * textSizePx * 2.0f)), 1)), Integer.valueOf(RangesKt.coerceAtLeast((int) Math.max(templateHeightPx, f + (textSizePx * 0.08f * 2.0f)), 1)));
    }
}
