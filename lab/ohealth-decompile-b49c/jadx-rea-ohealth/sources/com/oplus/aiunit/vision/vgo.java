package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.ugo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015sB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJU\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J5\u0010'\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-JA\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020$H\u0000¢\u0006\u0004\b0\u00101J\u001d\u00105\u001a\u00020)2\f\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0002¢\u0006\u0004\b5\u00106J'\u00107\u001a\u00020/2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u00108JY\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;Ja\u0010>\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020/H\u0002¢\u0006\u0004\b>\u0010?JA\u0010@\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010AJ+\u0010C\u001a\u0004\u0018\u00010\u00142\u0006\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020$2\u0006\u0010=\u001a\u00020/H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u0004\u0018\u00010\u00172\u0006\u0010=\u001a\u00020/H\u0002¢\u0006\u0004\bG\u0010HJ/\u0010K\u001a\u00020)2\u0006\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020/2\u0006\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u0004\u0018\u00010\u00172\u0006\u0010M\u001a\u00020/H\u0002¢\u0006\u0004\bN\u0010HJ\u001f\u0010O\u001a\u00020)2\u0006\u0010M\u001a\u00020/2\u0006\u0010I\u001a\u00020\u0017H\u0002¢\u0006\u0004\bO\u0010PJ;\u0010U\u001a\u00020)2\"\u0010S\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170Qj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0017`R2\u0006\u0010T\u001a\u00020\u000eH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0017H\u0002¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u0004\u0018\u00010\u0017*\u00020\u0017H\u0002¢\u0006\u0004\bY\u0010ZJA\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u0010]JG\u0010`\u001a\u00020_2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u0014H\u0002¢\u0006\u0004\b`\u0010aJ7\u0010b\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bb\u0010cJ7\u0010d\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bd\u0010cJ?\u0010e\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010.\u001a\u00020$H\u0002¢\u0006\u0004\be\u00101J\u0019\u0010g\u001a\u00020/2\b\u0010f\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bg\u0010hJC\u0010i\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\bi\u0010jJI\u0010k\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u0017H\u0002¢\u0006\u0004\bk\u0010lJ9\u0010m\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u00020/2\b\u0010o\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bp\u0010hR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020r0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010vR\u0014\u0010z\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR0\u0010|\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170Qj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0017`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010{R0\u0010}\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e0Qj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010{R0\u0010~\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170Qj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0017`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010{¨\u0006\u007f"}, d2 = {"Lcom/oplus/aiunit/vision/vgo;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "j", "(Landroid/content/Context;)Ljava/io/File;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "sibling", "selected", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "designW", "designH", "cacheDir", "", "outsideAlpha", "Lcom/oplus/aiunit/vision/ugo$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILjava/io/File;F)Lcom/oplus/aiunit/vision/ugo$a;", "Landroid/graphics/Bitmap;", "shade", "screenW", "screenH", "ringAlpha", "c", "(Landroid/content/Context;Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIFLjava/io/File;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Lcom/oplus/aiunit/vision/zr6;", ImageElement.CONTENT_TYPE_MULTI, "hostWidth", "hostHeight", "", "g", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/oplus/aiunit/vision/zr6;IILjava/io/File;)Z", "u", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/oplus/aiunit/vision/zr6;II)Z", "", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;)V", "v", "(Lcom/oplus/aiunit/vision/zr6;II)Z", "includeSelectedDof", "", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIFZ)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/vgo$a;", "moves", "B", "(Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/zr6;II)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/dzd$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IIIILjava/io/File;)Lcom/oplus/aiunit/vision/dzd$b;", "fullKey", "pixelKey", "e", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILjava/io/File;FLjava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ugo$a;", "n", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;II)Ljava/lang/Integer;", "diskLayerZ", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/ugo$a;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)Z", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "layerZ", "D", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;I)V", "key", "w", "C", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "map", "cap", "H", "(Ljava/util/LinkedHashMap;I)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/graphics/Bitmap;)V", "t", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/vgo$b;", "q", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIF)Lcom/oplus/aiunit/vision/vgo$b;", "baked", "Landroid/net/Uri;", "x", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIFLcom/oplus/aiunit/vision/ugo$a;)Landroid/net/Uri;", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIF)Ljava/lang/String;", "z", "G", "path", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/lang/String;", "r", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;IIF)Ljava/io/File;", "y", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;IIFLandroid/graphics/Bitmap;)V", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;IIF)Ljava/lang/String;", "widgetId", ExifInterface.LONGITUDE_EAST, "", "", "b", "Ljava/util/List;", "boundOverlayIds", "Ljava/lang/String;", "lastBoundSignature", "d", "Ljava/lang/Object;", "memoryLock", "Ljava/util/LinkedHashMap;", "slotPixels", "slotLayerZ", "shadePixels", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditSiblingOverlayBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditSiblingOverlayBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditSiblingOverlayBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,753:1\n1#2:754\n774#3:755\n865#3,2:756\n1869#3,2:758\n774#3:760\n865#3,2:761\n1869#3,2:763\n1869#3,2:765\n774#3:767\n865#3,2:768\n1869#3,2:770\n1761#3,3:772\n1869#3,2:780\n1869#3,2:787\n1310#4,2:775\n3829#4:777\n4344#4,2:778\n1310#4,2:782\n3829#4:784\n4344#4,2:785\n*S KotlinDebug\n*F\n+ 1 VideoEditSiblingOverlayBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditSiblingOverlayBinder\n*L\n176#1:755\n176#1:756,2\n192#1:758,2\n246#1:760\n246#1:761,2\n336#1:763,2\n342#1:765,2\n368#1:767\n368#1:768,2\n372#1:770,2\n564#1:772,3\n609#1:780,2\n718#1:787,2\n586#1:775,2\n608#1:777\n608#1:778,2\n699#1:782,2\n717#1:784\n717#1:785,2\n*E\n"})
/* loaded from: classes2.dex */
public final class vgo {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static String lastBoundSignature;

    @NotNull
    public static final vgo a = new vgo();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Long> boundOverlayIds = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Object memoryLock = new Object();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, Bitmap> slotPixels = new LinkedHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, Integer> slotLayerZ = new LinkedHashMap<>();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, Bitmap> shadePixels = new LinkedHashMap<>();
    public static final int h = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/vgo$a;", "", "", "overlayId", "", "layerZ", "", "fullKey", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(JILjava/lang/String;Landroid/graphics/Bitmap;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "d", "()J", "b", "I", "c", "Ljava/lang/String;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vgo$a, reason: from toString */
    public static final /* data */ class BoundSiblingMove {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long overlayId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fullKey;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        public BoundSiblingMove(long j, int i, @NotNull String fullKey, @NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(fullKey, "fullKey");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.overlayId = j;
            this.layerZ = i;
            this.fullKey = fullKey;
            this.bitmap = bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFullKey() {
            return this.fullKey;
        }

        /* renamed from: c, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: d, reason: from getter */
        public final long getOverlayId() {
            return this.overlayId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoundSiblingMove)) {
                return false;
            }
            BoundSiblingMove boundSiblingMove = (BoundSiblingMove) other;
            return this.overlayId == boundSiblingMove.overlayId && this.layerZ == boundSiblingMove.layerZ && Intrinsics.areEqual(this.fullKey, boundSiblingMove.fullKey) && Intrinsics.areEqual(this.bitmap, boundSiblingMove.bitmap);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.overlayId) * 31) + Integer.hashCode(this.layerZ)) * 31) + this.fullKey.hashCode()) * 31) + this.bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "BoundSiblingMove(overlayId=" + this.overlayId + ", layerZ=" + this.layerZ + ", fullKey=" + this.fullKey + ", bitmap=" + this.bitmap + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/vgo$b;", "", "Ljava/io/File;", "file", "", "layerZ", "<init>", "(Ljava/io/File;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vgo$b, reason: from toString */
    public static final /* data */ class CachedFile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File file;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        public CachedFile(@NotNull File file, int i) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.layerZ = i;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* renamed from: b, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedFile)) {
                return false;
            }
            CachedFile cachedFile = (CachedFile) other;
            return Intrinsics.areEqual(this.file, cachedFile.file) && this.layerZ == cachedFile.layerZ;
        }

        public int hashCode() {
            return (this.file.hashCode() * 31) + Integer.hashCode(this.layerZ);
        }

        @NotNull
        public String toString() {
            return "CachedFile(file=" + this.file + ", layerZ=" + this.layerZ + ")";
        }
    }

    public static /* synthetic */ ugo.BakedSlot b(vgo vgoVar, Context context, TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, TemplatePreviewFrame templatePreviewFrame, int i, int i2, File file, float f, int i3, Object obj) {
        return vgoVar.a(context, templateImageItem, templateImageItem2, templatePreviewFrame, i, i2, (i3 & 64) != 0 ? vgoVar.j(context) : file, (i3 & 128) != 0 ? 0.5f : f);
    }

    public final void A(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        Collection<Bitmap> collectionValues = slotPixels.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Bitmap> collection = collectionValues;
        if (!collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (((Bitmap) it.next()) == bitmap) {
                    return;
                }
            }
        }
        Collection<Bitmap> collectionValues2 = shadePixels.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Collection<Bitmap> collection2 = collectionValues2;
        if (!collection2.isEmpty()) {
            Iterator<T> it2 = collection2.iterator();
            while (it2.hasNext()) {
                if (((Bitmap) it2.next()) == bitmap) {
                    return;
                }
            }
        }
        bitmap.recycle();
    }

    public final void B(List<BoundSiblingMove> moves) {
        for (BoundSiblingMove boundSiblingMove : moves) {
            if (!boundSiblingMove.getBitmap().isRecycled()) {
                boundSiblingMove.getBitmap().recycle();
            }
        }
    }

    public final void C(String key, Bitmap bitmap) {
        Bitmap bitmapT = t(bitmap);
        if (bitmapT == null) {
            return;
        }
        synchronized (memoryLock) {
            try {
                LinkedHashMap<String, Bitmap> linkedHashMap = shadePixels;
                Bitmap bitmapPut = linkedHashMap.put(key, bitmapT);
                if (bitmapPut != null && bitmapPut != bitmapT && !bitmapPut.isRecycled()) {
                    bitmapPut.recycle();
                }
                a.H(linkedHashMap, 8);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(String fullKey, String pixelKey, Bitmap bitmap, int layerZ) {
        Bitmap bitmapT = t(bitmap);
        if (bitmapT == null) {
            return;
        }
        synchronized (memoryLock) {
            try {
                LinkedHashMap<String, Bitmap> linkedHashMap = slotPixels;
                Bitmap bitmapPut = linkedHashMap.put(pixelKey, bitmapT);
                slotLayerZ.put(fullKey, Integer.valueOf(layerZ));
                if (bitmapPut != null && bitmapPut != bitmapT) {
                    a.A(bitmapPut);
                }
                a.H(linkedHashMap, 8);
                while (true) {
                    LinkedHashMap<String, Integer> linkedHashMap2 = slotLayerZ;
                    if (linkedHashMap2.size() <= 16) {
                        break;
                    }
                    Set<Map.Entry<String, Integer>> setEntrySet = linkedHashMap2.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
                    if (entry == null) {
                        break;
                    } else {
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String E(String widgetId) {
        if (widgetId == null) {
            widgetId = "";
        }
        String strReplace = new Regex("[/\\\\]").replace(widgetId, "_");
        return StringsKt.isBlank(strReplace) ? "noid" : strReplace;
    }

    public final String F(TemplateImageItem selected, Bitmap shade, int screenW, int screenH, float ringAlpha) {
        String str;
        String strE = E(selected.getWidgetId());
        if (shade == null || shade.isRecycled()) {
            str = "none";
        } else {
            str = shade.getWidth() + "x" + shade.getHeight() + ":" + System.identityHashCode(shade);
        }
        String str2 = str;
        String widgetId = selected.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        String bgMaskPath = selected.getBgMaskPath();
        return "edit_shade_" + strE + "_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(CollectionsKt.joinToString$default(CollectionsKt.listOf(widgetId, bgMaskPath == null ? "" : bgMaskPath, Float.valueOf(ringAlpha), Integer.valueOf(screenW), Integer.valueOf(screenH), str2), "|", null, null, 0, null, null, 62, null).hashCode()), 16) + "_";
    }

    public final String G(TemplateImageItem selected, TemplateImageItem sibling, int designW, int designH, float outsideAlpha, boolean includeSelectedDof) {
        return "edit_sibling_" + E(selected.getWidgetId()) + "_" + E(sibling.getWidgetId()) + "_" + f(selected, sibling, designW, designH, outsideAlpha, includeSelectedDof) + "_";
    }

    public final void H(LinkedHashMap<String, Bitmap> map, int cap) {
        while (map.size() > cap) {
            Set<Map.Entry<String, Bitmap>> setEntrySet = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
            if (entry == null) {
                return;
            }
            map.remove(entry.getKey());
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            A((Bitmap) value);
        }
    }

    @Nullable
    public final ugo.BakedSlot a(@NotNull Context context, @NotNull TemplateImageItem sibling, @NotNull TemplateImageItem selected, @NotNull TemplatePreviewFrame frame, int designW, int designH, @NotNull File cacheDir, float outsideAlpha) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        String strO = o(selected, sibling, designW, designH, outsideAlpha);
        String strZ = z(selected, sibling, designW, designH, outsideAlpha);
        ugo.BakedSlot aVarM = m(strO, strZ, null);
        if (aVarM != null) {
            hnp.a("VideoEditSiblingOverlay", "bakeOrLoad memHit widgetId=" + sibling.getWidgetId() + " selected=" + selected.getWidgetId() + " z=" + aVarM.getLayerZ());
            return aVarM;
        }
        CachedFile cachedFileQ = q(cacheDir, selected, sibling, designW, designH, outsideAlpha);
        ugo.BakedSlot aVarM2 = m(strO, strZ, cachedFileQ != null ? Integer.valueOf(cachedFileQ.getLayerZ()) : null);
        if (aVarM2 != null) {
            hnp.a("VideoEditSiblingOverlay", "bakeOrLoad memHit widgetId=" + sibling.getWidgetId() + " selected=" + selected.getWidgetId() + " z=" + aVarM2.getLayerZ());
            return aVarM2;
        }
        if (cachedFileQ == null && s(strZ)) {
            Integer numN = n(context, sibling, selected, frame, designW, designH);
            Bitmap bitmapL = numN == null ? null : l(strZ);
            if (numN != null && bitmapL != null) {
                try {
                    x(cacheDir, selected, sibling, designW, designH, outsideAlpha, new ugo.BakedSlot(bitmapL, numN.intValue()));
                    synchronized (memoryLock) {
                        slotLayerZ.put(strO, numN);
                        Unit unit = Unit.INSTANCE;
                    }
                    hnp.a("VideoEditSiblingOverlay", "bakeOrLoad memHit widgetId=" + sibling.getWidgetId() + " selected=" + selected.getWidgetId() + " z=" + numN + " persistZ");
                    return new ugo.BakedSlot(bitmapL, numN.intValue());
                } finally {
                }
            }
        }
        if (cachedFileQ == null) {
            return e(context, sibling, selected, frame, designW, designH, cacheDir, outsideAlpha, strO, strZ);
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(cachedFileQ.getFile().getAbsolutePath());
        if (bitmapDecodeFile == null) {
            return null;
        }
        D(strO, strZ, bitmapDecodeFile, cachedFileQ.getLayerZ());
        hnp.a("VideoEditSiblingOverlay", "bakeOrLoad cacheHit widgetId=" + sibling.getWidgetId() + " selected=" + selected.getWidgetId());
        return new ugo.BakedSlot(bitmapDecodeFile, cachedFileQ.getLayerZ());
    }

    @Nullable
    public final Bitmap c(@NotNull Context context, @Nullable Bitmap shade, @NotNull TemplateImageItem selected, int screenW, int screenH, float ringAlpha, @NotNull File cacheDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        String strF = F(selected, shade, screenW, screenH, ringAlpha);
        Bitmap bitmapW = w(strF);
        if (bitmapW != null) {
            hnp.a("VideoEditSiblingOverlay", "bakeOrLoadShade memHit selected=" + selected.getWidgetId());
            return bitmapW;
        }
        File fileR = r(cacheDir, selected, shade, screenW, screenH, ringAlpha);
        if (fileR != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileR.getAbsolutePath());
            if (bitmapDecodeFile == null) {
                return null;
            }
            C(strF, bitmapDecodeFile);
            hnp.a("VideoEditSiblingOverlay", "bakeOrLoadShade cacheHit selected=" + selected.getWidgetId());
            return bitmapDecodeFile;
        }
        Bitmap bitmapC = ugo.a.c(shade, selected, screenW, screenH, ringAlpha);
        if (bitmapC != null) {
            y(cacheDir, selected, shade, screenW, screenH, ringAlpha, bitmapC);
            C(strF, bitmapC);
            return bitmapC;
        }
        hnp.g("VideoEditSiblingOverlay", "shade bake fail selected=" + selected.getWidgetId());
        return null;
    }

    public final ugo.BakedSlot e(Context context, TemplateImageItem sibling, TemplateImageItem selected, TemplatePreviewFrame frame, int designW, int designH, File cacheDir, float outsideAlpha, String fullKey, String pixelKey) {
        ugo.BakedSlot aVarB = ugo.a.b(context, sibling, selected, frame, designW, designH, outsideAlpha);
        if (aVarB != null) {
            x(cacheDir, selected, sibling, designW, designH, outsideAlpha, aVarB);
            D(fullKey, pixelKey, aVarB.getBitmap(), aVarB.getLayerZ());
            return aVarB;
        }
        hnp.g("VideoEditSiblingOverlay", "sibling bake fail widgetId=" + sibling.getWidgetId());
        return null;
    }

    @NotNull
    public final String f(@NotNull TemplateImageItem selected, @NotNull TemplateImageItem sibling, int designW, int designH, float outsideAlpha, boolean includeSelectedDof) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        ArrayList arrayList = new ArrayList(21);
        String widgetId = selected.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        arrayList.add(widgetId);
        String bgMaskPath = selected.getBgMaskPath();
        if (bgMaskPath == null) {
            bgMaskPath = "";
        }
        arrayList.add(bgMaskPath);
        if (includeSelectedDof) {
            arrayList.add(Boolean.valueOf(selected.getDofEnabled()));
        }
        arrayList.add(Boolean.valueOf(sibling.getDofEnabled()));
        arrayList.add(Boolean.valueOf(sibling.getStrokeParams().getEnabled()));
        arrayList.add(Float.valueOf(sibling.getTextureWindowVisibleW()));
        arrayList.add(Float.valueOf(sibling.getTextureWindowVisibleH()));
        arrayList.add(Float.valueOf(sibling.getTextureWindowPanX()));
        arrayList.add(Float.valueOf(sibling.getTextureWindowPanY()));
        String videoFusedUri = sibling.getVideoFusedUri();
        if (videoFusedUri == null) {
            videoFusedUri = "";
        }
        arrayList.add(videoFusedUri);
        String strokeCoverImagePath = sibling.getStrokeCoverImagePath();
        if (strokeCoverImagePath == null) {
            strokeCoverImagePath = "";
        }
        arrayList.add(strokeCoverImagePath);
        String dofBitmapPath = sibling.getDofBitmapPath();
        if (dofBitmapPath == null) {
            dofBitmapPath = "";
        }
        arrayList.add(dofBitmapPath);
        arrayList.add(Float.valueOf(sibling.getContentScale()));
        arrayList.add(Float.valueOf(sibling.getContentTranslateX()));
        arrayList.add(Float.valueOf(sibling.getContentTranslateY()));
        String videoContentKey = sibling.getVideoContentKey();
        arrayList.add(videoContentKey != null ? videoContentKey : "");
        arrayList.add(p(sibling.getCover()));
        arrayList.add(p(sibling.getSourceUri()));
        arrayList.add(Integer.valueOf(designW));
        arrayList.add(Integer.valueOf(designH));
        arrayList.add(Float.valueOf(outsideAlpha));
        return UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null).hashCode()), 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(@NotNull Context context, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a session, @NotNull EditVideoMultiContext multi, int hostWidth, int hostHeight, @NotNull File cacheDir) {
        TemplateImageItem templateImageItem;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a session2 = session;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(session2, "session");
        Intrinsics.checkNotNullParameter(multi, "multi");
        File cacheDir2 = cacheDir;
        Intrinsics.checkNotNullParameter(cacheDir2, "cacheDir");
        k(session2);
        TemplateImageItem templateImageItemI = multi.i();
        boolean z = false;
        if (templateImageItemI == null) {
            return false;
        }
        if (hostWidth <= 0 || hostHeight <= 0) {
            hnp.g("VideoEditSiblingOverlay", "bind skip invalid host=" + hostWidth + "x" + hostHeight);
            return false;
        }
        List<TemplateImageItem> listC = multi.c();
        ArrayList<TemplateImageItem> arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!Intrinsics.areEqual(((TemplateImageItem) obj).getWidgetId(), templateImageItemI.getWidgetId())) {
                arrayList.add(obj);
            }
        }
        boolean z2 = true;
        if (arrayList.isEmpty()) {
            lastBoundSignature = h(multi, hostWidth, hostHeight);
            return true;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(multi.getScreenWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(multi.getScreenHeight(), 1);
        TemplatePreviewFrame templatePreviewFrame = new TemplatePreviewFrame("edit_video_sibling", "", iCoerceAtLeast, iCoerceAtLeast2, multi.c(), true, null, 0L, null, null, null, 1984, null);
        int i = 0;
        for (TemplateImageItem templateImageItem2 : arrayList) {
            int i2 = i;
            boolean z3 = z;
            boolean z4 = z2;
            TemplatePreviewFrame templatePreviewFrame2 = templatePreviewFrame;
            ArrayList arrayList2 = arrayList;
            dzd.Image imageI = a.i(context2, templateImageItem2, templateImageItemI, templatePreviewFrame2, iCoerceAtLeast, iCoerceAtLeast2, hostWidth, hostHeight, cacheDir2);
            if (imageI == null) {
                templateImageItem = templateImageItemI;
                i = i2;
            } else {
                long jC1 = session2.c1(imageI, hostWidth);
                if (jC1 >= 0) {
                    session2.i0(jC1);
                    boundOverlayIds.add(Long.valueOf(jC1));
                    String widgetId = templateImageItem2.getWidgetId();
                    boolean zIsVideoSlot = templateImageItem2.isVideoSlot();
                    boolean dofEnabled = templateImageItem2.getDofEnabled();
                    int layerZ = imageI.getLayerZ();
                    StringBuilder sb = new StringBuilder();
                    templateImageItem = templateImageItemI;
                    sb.append("bind sibling widgetId=");
                    sb.append(widgetId);
                    sb.append(" video=");
                    sb.append(zIsVideoSlot);
                    sb.append(" dof=");
                    sb.append(dofEnabled);
                    sb.append(" z=");
                    sb.append(layerZ);
                    sb.append(" host=");
                    sb.append(hostWidth);
                    sb.append("x");
                    sb.append(hostHeight);
                    sb.append(" id=");
                    sb.append(jC1);
                    hnp.a("VideoEditSiblingOverlay", sb.toString());
                    i = i2 + 1;
                }
            }
            context2 = context;
            session2 = session;
            cacheDir2 = cacheDir;
            arrayList = arrayList2;
            z = z3;
            templateImageItemI = templateImageItem;
            templatePreviewFrame = templatePreviewFrame2;
            z2 = z4;
        }
        ArrayList arrayList3 = arrayList;
        boolean z5 = z2;
        boolean z6 = z;
        int i3 = i;
        if (i3 != arrayList3.size()) {
            z5 = z6;
        }
        if (z5) {
            lastBoundSignature = h(multi, hostWidth, hostHeight);
            return z5;
        }
        lastBoundSignature = null;
        hnp.b("VideoEditSiblingOverlay", "bind incomplete added=" + i3 + " expected=" + arrayList3.size());
        return z5;
    }

    public final String h(EditVideoMultiContext multi, int hostWidth, int hostHeight) {
        TemplateImageItem templateImageItemI = multi.i();
        if (templateImageItemI == null) {
            return "nosel|" + hostWidth + "x" + hostHeight;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(multi.getScreenWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(multi.getScreenHeight(), 1);
        List<TemplateImageItem> listC = multi.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!Intrinsics.areEqual(((TemplateImageItem) obj).getWidgetId(), templateImageItemI.getWidgetId())) {
                arrayList.add(obj);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(hostWidth);
        sb.append('x');
        sb.append(hostHeight);
        sb.append('|');
        sb.append(templateImageItemI.getWidgetId());
        sb.append('|');
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(a.G(templateImageItemI, (TemplateImageItem) it.next(), iCoerceAtLeast, iCoerceAtLeast2, 0.5f, true));
            sb.append(';');
        }
        return sb.toString();
    }

    public final dzd.Image i(Context context, TemplateImageItem sibling, TemplateImageItem selected, TemplatePreviewFrame frame, int designW, int designH, int hostWidth, int hostHeight, File cacheDir) {
        int iB;
        Uri uriFromFile;
        CachedFile cachedFileQ = q(cacheDir, selected, sibling, designW, designH, 0.5f);
        if (cachedFileQ != null) {
            uriFromFile = Uri.fromFile(cachedFileQ.getFile());
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            iB = cachedFileQ.getLayerZ();
            hnp.a("VideoEditSiblingOverlay", "bind cacheHit widgetId=" + sibling.getWidgetId() + " selected=" + selected.getWidgetId());
        } else {
            ugo.BakedSlot aVarB = b(this, context, sibling, selected, frame, designW, designH, cacheDir, 0.0f, 128, null);
            if (aVarB == null) {
                return null;
            }
            CachedFile cachedFileQ2 = q(cacheDir, selected, sibling, designW, designH, 0.5f);
            if (cachedFileQ2 == null) {
                hnp.b("VideoEditSiblingOverlay", "bind persist missing widgetId=" + sibling.getWidgetId());
                if (!aVarB.getBitmap().isRecycled()) {
                    aVarB.getBitmap().recycle();
                }
                return null;
            }
            Uri uriFromFile2 = Uri.fromFile(cachedFileQ2.getFile());
            Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
            iB = aVarB.getLayerZ();
            if (!aVarB.getBitmap().isRecycled()) {
                aVarB.getBitmap().recycle();
            }
            uriFromFile = uriFromFile2;
        }
        return new dzd.Image(uriFromFile, iB, 1.0f, false, DepthOverlayExportTrack.PREVIEW_ONLY, new dzd.RectLayout(0, 0, hostWidth, hostHeight));
    }

    @NotNull
    public final File j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getCacheDir(), "edit_sibling");
    }

    public final void k(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Iterator<T> it = boundOverlayIds.iterator();
        while (it.hasNext()) {
            session.d1(((Number) it.next()).longValue());
        }
        boundOverlayIds.clear();
        lastBoundSignature = null;
    }

    public final Bitmap l(String pixelKey) {
        Bitmap bitmapT;
        synchronized (memoryLock) {
            Bitmap bitmap = slotPixels.get(pixelKey);
            bitmapT = null;
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmapT = a.t(bitmap);
                }
            }
        }
        return bitmapT;
    }

    public final ugo.BakedSlot m(String fullKey, String pixelKey, Integer diskLayerZ) {
        int iIntValue;
        synchronized (memoryLock) {
            try {
                Bitmap bitmap = slotPixels.get(pixelKey);
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        LinkedHashMap<String, Integer> linkedHashMap = slotLayerZ;
                        Integer num = linkedHashMap.get(fullKey);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            if (diskLayerZ == null) {
                                return null;
                            }
                            iIntValue = diskLayerZ.intValue();
                        }
                        linkedHashMap.put(fullKey, Integer.valueOf(iIntValue));
                        Bitmap bitmapT = a.t(bitmap);
                        if (bitmapT == null) {
                            return null;
                        }
                        return new ugo.BakedSlot(bitmapT, iIntValue);
                    }
                }
                return null;
            } finally {
            }
        }
    }

    public final Integer n(Context context, TemplateImageItem sibling, TemplateImageItem selected, TemplatePreviewFrame frame, int designW, int designH) {
        dzd dzdVarC = k1n.c(k1n.a, sibling, frame, designW, designH, context, false, OverlayScene.EDIT, selected.getDofEnabled(), 32, null);
        if (dzdVarC == null) {
            return null;
        }
        if (dzdVarC instanceof dzd.MaskedSlotVideo) {
            return Integer.valueOf(((dzd.MaskedSlotVideo) dzdVarC).getLayerZ());
        }
        if (dzdVarC instanceof dzd.Image) {
            return Integer.valueOf(((dzd.Image) dzdVarC).getLayerZ());
        }
        return null;
    }

    public final String o(TemplateImageItem selected, TemplateImageItem sibling, int designW, int designH, float outsideAlpha) {
        return G(selected, sibling, designW, designH, outsideAlpha, true);
    }

    public final String p(String path) {
        if (path == null) {
            return "-";
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return "-";
        }
        File file = new File(path);
        if (!file.isFile()) {
            return "-";
        }
        return file.getAbsolutePath() + ":" + file.length() + ":" + file.lastModified();
    }

    public final CachedFile q(File cacheDir, TemplateImageItem selected, TemplateImageItem sibling, int designW, int designH, float outsideAlpha) {
        File file;
        Integer intOrNull;
        if (!cacheDir.isDirectory()) {
            return null;
        }
        String strO = o(selected, sibling, designW, designH, outsideAlpha);
        File[] fileArrListFiles = cacheDir.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    file = null;
                    break;
                }
                file = fileArrListFiles[i];
                if (file.isFile() && file.length() > 0) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, strO, false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".png", false, 2, (Object) null)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            if (file != null) {
                String name3 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(name3, (CharSequence) strO), (CharSequence) ".png");
                if (StringsKt.startsWith$default(strRemoveSuffix, "z", false, 2, (Object) null) && (intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(strRemoveSuffix, (CharSequence) "z"))) != null) {
                    return new CachedFile(file, intOrNull.intValue());
                }
            }
        }
        return null;
    }

    public final File r(File cacheDir, TemplateImageItem selected, Bitmap shade, int screenW, int screenH, float ringAlpha) {
        if (!cacheDir.isDirectory()) {
            return null;
        }
        String strF = F(selected, shade, screenW, screenH, ringAlpha);
        File[] fileArrListFiles = cacheDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.length() > 0) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, strF, false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".png", false, 2, (Object) null)) {
                            return file;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final boolean s(String pixelKey) {
        boolean z;
        synchronized (memoryLock) {
            z = false;
            if (slotPixels.get(pixelKey) != null) {
                if (!r3.isRecycled()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final Bitmap t(Bitmap bitmap) {
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return bitmap.copy(config, false);
    }

    public final boolean u(@NotNull Context context, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a session, @NotNull EditVideoMultiContext multi, int hostWidth, int hostHeight) {
        boolean z = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(multi, "multi");
        TemplateImageItem templateImageItemI = multi.i();
        if (templateImageItemI == null) {
            return false;
        }
        if (hostWidth <= 0 || hostHeight <= 0) {
            hnp.b("VideoEditSiblingOverlay", "moveBoundLayerZ host empty " + hostWidth + "x" + hostHeight);
            return false;
        }
        List<TemplateImageItem> listC = multi.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!Intrinsics.areEqual(((TemplateImageItem) obj).getWidgetId(), templateImageItemI.getWidgetId())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            lastBoundSignature = h(multi, hostWidth, hostHeight);
            return true;
        }
        List<Long> list = boundOverlayIds;
        if (list.size() != arrayList.size()) {
            hnp.b("VideoEditSiblingOverlay", "moveBoundLayerZ count bound=" + list.size() + " siblings=" + arrayList.size());
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(multi.getScreenWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(multi.getScreenHeight(), 1);
        TemplatePreviewFrame templatePreviewFrame = new TemplatePreviewFrame("edit_video_sibling", "", iCoerceAtLeast, iCoerceAtLeast2, multi.c(), true, null, 0L, null, null, null, 1984, null);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TemplateImageItem templateImageItem = (TemplateImageItem) arrayList.get(i);
            int i2 = i;
            TemplatePreviewFrame templatePreviewFrame2 = templatePreviewFrame;
            ArrayList arrayList3 = arrayList;
            int i3 = size;
            boolean z2 = z;
            ArrayList arrayList4 = arrayList2;
            int i4 = iCoerceAtLeast;
            TemplateImageItem templateImageItem2 = templateImageItemI;
            ugo.BakedSlot aVarB = b(this, context, templateImageItem, templateImageItem2, templatePreviewFrame2, i4, iCoerceAtLeast2, null, 0.0f, 192, null);
            templateImageItemI = templateImageItem2;
            iCoerceAtLeast = i4;
            if (aVarB == null) {
                hnp.b("VideoEditSiblingOverlay", "moveBoundLayerZ bake missing widgetId=" + templateImageItem.getWidgetId());
                B(arrayList4);
                return false;
            }
            arrayList4.add(new BoundSiblingMove(boundOverlayIds.get(i2).longValue(), aVarB.getLayerZ(), o(templateImageItemI, templateImageItem, iCoerceAtLeast, iCoerceAtLeast2, 0.5f), aVarB.getBitmap()));
            i = i2 + 1;
            arrayList2 = arrayList4;
            arrayList = arrayList3;
            z = z2;
            templatePreviewFrame = templatePreviewFrame2;
            size = i3;
        }
        boolean z3 = z;
        ArrayList arrayList5 = arrayList2;
        xgo xgoVarM1 = session.m1();
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        Iterator it = arrayList5.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            BoundSiblingMove boundSiblingMove = (BoundSiblingMove) next;
            View viewJ = xgoVarM1.J(boundSiblingMove.getOverlayId());
            ImageView imageView = viewJ instanceof ImageView ? (ImageView) viewJ : null;
            if (imageView == null) {
                hnp.b("VideoEditSiblingOverlay", "moveBoundLayerZ missing image id=" + boundSiblingMove.getOverlayId());
                B(arrayList5);
                return false;
            }
            arrayList6.add(imageView);
        }
        int size2 = arrayList5.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList5.get(i5);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            BoundSiblingMove boundSiblingMove2 = (BoundSiblingMove) obj2;
            ((ImageView) arrayList6.get(i5)).setImageBitmap(boundSiblingMove2.getBitmap());
            xgo xgoVar = xgoVarM1;
            if (!zgo.u0(xgoVar, boundSiblingMove2.getOverlayId(), Integer.valueOf(boundSiblingMove2.getLayerZ()), null, null, null, 28, null)) {
                hnp.b("VideoEditSiblingOverlay", "moveBoundLayerZ update failed id=" + boundSiblingMove2.getOverlayId() + " z=" + boundSiblingMove2.getLayerZ());
                int size3 = arrayList5.size();
                for (int i6 = i5 + 1; i6 < size3; i6++) {
                    Bitmap bitmap = ((BoundSiblingMove) arrayList5.get(i6)).getBitmap();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                return false;
            }
            synchronized (memoryLock) {
                slotLayerZ.put(boundSiblingMove2.getFullKey(), Integer.valueOf(boundSiblingMove2.getLayerZ()));
                Unit unit = Unit.INSTANCE;
            }
            hnp.a("VideoEditSiblingOverlay", "moveBoundLayerZ sibling id=" + boundSiblingMove2.getOverlayId() + " z=" + boundSiblingMove2.getLayerZ());
            i5++;
            xgoVarM1 = xgoVar;
        }
        lastBoundSignature = h(multi, hostWidth, hostHeight);
        return z3;
    }

    public final boolean v(@NotNull EditVideoMultiContext multi, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(multi, "multi");
        return !Intrinsics.areEqual(h(multi, hostWidth, hostHeight), lastBoundSignature);
    }

    public final Bitmap w(String key) {
        synchronized (memoryLock) {
            Bitmap bitmap = shadePixels.get(key);
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    return a.t(bitmap);
                }
            }
            return null;
        }
    }

    public final Uri x(File cacheDir, TemplateImageItem selected, TemplateImageItem sibling, int designW, int designH, float outsideAlpha, ugo.BakedSlot baked) {
        cacheDir.mkdirs();
        String strO = o(selected, sibling, designW, designH, outsideAlpha);
        File[] fileArrListFiles = cacheDir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, strO, false, 2, (Object) null)) {
                        arrayList.add(file);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        File file2 = new File(cacheDir, strO + "z" + baked.getLayerZ() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            baked.getBitmap().compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            Uri uriFromFile = Uri.fromFile(file2);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        } finally {
        }
    }

    public final void y(File cacheDir, TemplateImageItem selected, Bitmap shade, int screenW, int screenH, float ringAlpha, Bitmap baked) {
        cacheDir.mkdirs();
        String strF = F(selected, shade, screenW, screenH, ringAlpha);
        File[] fileArrListFiles = cacheDir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, strF, false, 2, (Object) null)) {
                        arrayList.add(file);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDir, strF + ".png"));
        try {
            baked.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
        } finally {
        }
    }

    public final String z(TemplateImageItem selected, TemplateImageItem sibling, int designW, int designH, float outsideAlpha) {
        return G(selected, sibling, designW, designH, outsideAlpha, false);
    }
}
