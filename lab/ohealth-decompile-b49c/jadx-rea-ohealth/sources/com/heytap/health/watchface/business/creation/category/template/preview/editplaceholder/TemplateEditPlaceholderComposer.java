package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.oplus.aiunit.vision.BRingLayout;
import com.oplus.aiunit.vision.EditVideoMultiContext;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TaggedOverlayExportLayer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.j1p;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.km5;
import com.oplus.aiunit.vision.myd;
import com.oplus.aiunit.vision.pyd;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.ugo;
import com.oplus.aiunit.vision.vgo;
import com.oplus.aiunit.vision.vyd;
import com.oplus.aiunit.vision.yho;
import com.oplus.aiunit.vision.yin;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001:\bvwxyzsn{B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J9\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,JA\u0010/\u001a\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00105\u001a\u0002042\u0006\u00102\u001a\u0002012\u0006\u0010\u000e\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106JW\u0010;\u001a\u00020:2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020-2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b;\u0010<JG\u0010>\u001a\u00020=2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020-H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u00020\u001c2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0002¢\u0006\u0004\bC\u0010DJ5\u0010F\u001a\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020(2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010E\u001a\u00020\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020*2\u0006\u0010H\u001a\u00020=H\u0002¢\u0006\u0004\bI\u0010JJ?\u0010P\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u001c2\u0006\u0010O\u001a\u00020\u0011H\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010T\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010RH\u0002¢\u0006\u0004\bT\u0010UJ-\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0@2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020XH\u0002¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010]\u001a\u00020\u0014H\u0002¢\u0006\u0004\b_\u0010`J%\u0010b\u001a\u00020^2\u0006\u0010]\u001a\u00020\u00142\f\u0010a\u001a\b\u0012\u0004\u0012\u00020Z0@H\u0002¢\u0006\u0004\bb\u0010cJ\u0019\u0010e\u001a\u00020*2\b\u0010d\u001a\u0004\u0018\u00010^H\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020*2\u0006\u0010d\u001a\u00020^H\u0002¢\u0006\u0004\bg\u0010fJ\u001d\u0010h\u001a\u00020*2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020Z0@H\u0002¢\u0006\u0004\bh\u0010iJ \u0010j\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\u0002012\b\u0010'\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR0\u0010u\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020^0qj\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020^`r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010t¨\u0006|"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "request", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "q", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;)Lcom/oplus/aiunit/vision/dzd$c;", "", "w", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "path", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/wy0;", "bRing", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/wy0;)Lcom/oplus/aiunit/vision/dzd$c;", "", "viewW", "viewH", "Lcom/oplus/aiunit/vision/i9n;", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;II)Lcom/oplus/aiunit/vision/i9n;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$f;", "C", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/wy0;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$f;", "Landroid/graphics/Canvas;", "canvas", "window", "Landroid/graphics/Paint;", "paint", "", "x", "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/wy0;Landroid/graphics/Paint;)V", "", "aRingAlpha", CmcdData.STREAMING_FORMAT_SS, "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/wy0;FLandroid/graphics/Paint;)V", "Landroid/graphics/RectF;", "dest", "Lcom/oplus/aiunit/vision/hpe;", "Landroid/graphics/Path;", "k", "(Landroid/graphics/RectF;Lcom/oplus/aiunit/vision/hpe;)Landroid/graphics/Path;", "bDest", "chromeOriginX", "chromeOriginY", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "t", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/wy0;Landroid/graphics/RectF;FFLandroid/graphics/Canvas;Landroid/graphics/Paint;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$e;", "y", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/wy0;Landroid/graphics/RectF;FF)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$e;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$d;", "layers", "H", "(Ljava/util/List;)I", "fromIndex", "u", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;I)V", "stack", "G", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$e;)V", "bW", "bH", "screenW", "screenH", "isMulti", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;IIIIZ)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmap", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lyd;", "build", "Lcom/oplus/aiunit/vision/vyd;", "export", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$b;", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lcom/oplus/aiunit/vision/lyd;Lcom/oplus/aiunit/vision/vyd;)Ljava/util/List;", "key", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "n", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "slices", "D", "(Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "plate", "K", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;)V", "v", UserInfo.SEX_FEMALE, "(Ljava/util/List;)V", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/wy0;)Landroid/graphics/RectF;", "b", "Ljava/lang/Object;", "chromeLock", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "c", "Ljava/util/LinkedHashMap;", "chromePlates", "g", CmcdData.STREAMING_FORMAT_HLS, "f", "d", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditPlaceholderComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,913:1\n1#2:914\n1788#3,4:915\n1869#3,2:919\n774#3:921\n865#3,2:922\n1869#3,2:924\n1869#3,2:926\n360#3,7:928\n1869#3,2:935\n808#3,11:937\n1869#3,2:948\n1869#3,2:950\n808#3,11:952\n1869#3,2:963\n1761#3,3:965\n2746#3,3:968\n295#3,2:971\n1869#3,2:973\n*S KotlinDebug\n*F\n+ 1 TemplateEditPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer\n*L\n224#1:915,4\n618#1:919,2\n678#1:921\n678#1:922,2\n678#1:924,2\n702#1:926,2\n736#1:928,7\n752#1:935,2\n755#1:937,11\n755#1:948,2\n825#1:950,2\n850#1:952,11\n850#1:963,2\n858#1:965,3\n873#1:968,3\n887#1:971,2\n908#1:973,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderComposer {

    @NotNull
    public static final TemplateEditPlaceholderComposer a = new TemplateEditPlaceholderComposer();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object chromeLock = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, a> chromePlates = new LinkedHashMap<>();
    public static final int d = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$b;", "", "Lcom/heytap/health/video/api/PreviewComposeBand;", "band", "", "layerZ", "Landroid/graphics/Bitmap;", "bitmap", "childLeftPx", "childTopPx", "childWidthPx", "childHeightPx", "<init>", "(Lcom/heytap/health/video/api/PreviewComposeBand;ILandroid/graphics/Bitmap;IIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/PreviewComposeBand;", "()Lcom/heytap/health/video/api/PreviewComposeBand;", "b", "I", "g", "()I", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "d", "e", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PreviewComposeBand band;

        /* renamed from: b, reason: from kotlin metadata */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: d, reason: from kotlin metadata */
        public final int childLeftPx;

        /* renamed from: e, reason: from kotlin metadata */
        public final int childTopPx;

        /* renamed from: f, reason: from kotlin metadata */
        public final int childWidthPx;

        /* renamed from: g, reason: from kotlin metadata */
        public final int childHeightPx;

        public b(@NotNull PreviewComposeBand band, int i, @NotNull Bitmap bitmap, int i2, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(band, "band");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.band = band;
            this.layerZ = i;
            this.bitmap = bitmap;
            this.childLeftPx = i2;
            this.childTopPx = i3;
            this.childWidthPx = i4;
            this.childHeightPx = i5;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PreviewComposeBand getBand() {
            return this.band;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* renamed from: c, reason: from getter */
        public final int getChildHeightPx() {
            return this.childHeightPx;
        }

        /* renamed from: d, reason: from getter */
        public final int getChildLeftPx() {
            return this.childLeftPx;
        }

        /* renamed from: e, reason: from getter */
        public final int getChildTopPx() {
            return this.childTopPx;
        }

        /* renamed from: f, reason: from getter */
        public final int getChildWidthPx() {
            return this.childWidthPx;
        }

        /* renamed from: g, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "", "", "siblingMs", "recipeMs", "chromeMs", "", "chromeMemHit", "<init>", "(JJJZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "d", "()J", "b", "c", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        public final long siblingMs;

        /* renamed from: b, reason: from kotlin metadata */
        public final long recipeMs;

        /* renamed from: c, reason: from kotlin metadata */
        public final long chromeMs;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean chromeMemHit;

        public c(long j, long j2, long j3, boolean z) {
            this.siblingMs = j;
            this.recipeMs = j2;
            this.chromeMs = j3;
            this.chromeMemHit = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getChromeMemHit() {
            return this.chromeMemHit;
        }

        /* renamed from: b, reason: from getter */
        public final long getChromeMs() {
            return this.chromeMs;
        }

        /* renamed from: c, reason: from getter */
        public final long getRecipeMs() {
            return this.recipeMs;
        }

        /* renamed from: d, reason: from getter */
        public final long getSiblingMs() {
            return this.siblingMs;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\r\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$e;", "", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$d;", "layers", "Lcom/oplus/aiunit/vision/yin;", "exportLayers", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "timings", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "chromePlate", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$c;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<d> layers;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<yin> exportLayers;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final c timings;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final a chromePlate;

        /* JADX WARN: Multi-variable type inference failed */
        public e(@NotNull List<d> layers, @NotNull List<? extends yin> exportLayers, @NotNull c timings, @Nullable a aVar) {
            Intrinsics.checkNotNullParameter(layers, "layers");
            Intrinsics.checkNotNullParameter(exportLayers, "exportLayers");
            Intrinsics.checkNotNullParameter(timings, "timings");
            this.layers = layers;
            this.exportLayers = exportLayers;
            this.timings = timings;
            this.chromePlate = aVar;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final a getChromePlate() {
            return this.chromePlate;
        }

        @NotNull
        public final List<yin> b() {
            return this.exportLayers;
        }

        @NotNull
        public final List<d> c() {
            return this.layers;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final c getTimings() {
            return this.timings;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$f;", "", "", "outW", "outH", "Landroid/graphics/RectF;", "bDest", "", "chromeOriginX", "chromeOriginY", "", "drawARingContent", "viewLeftPx", "viewTopPx", "<init>", "(IILandroid/graphics/RectF;FFZII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "f", "()I", "b", "e", "c", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "d", UserInfo.SEX_FEMALE, "()F", "Z", "()Z", "g", CmcdData.STREAMING_FORMAT_HLS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f {

        /* renamed from: a, reason: from kotlin metadata */
        public final int outW;

        /* renamed from: b, reason: from kotlin metadata */
        public final int outH;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final RectF bDest;

        /* renamed from: d, reason: from kotlin metadata */
        public final float chromeOriginX;

        /* renamed from: e, reason: from kotlin metadata */
        public final float chromeOriginY;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean drawARingContent;

        /* renamed from: g, reason: from kotlin metadata */
        public final int viewLeftPx;

        /* renamed from: h, reason: from kotlin metadata */
        public final int viewTopPx;

        public f(int i, int i2, @NotNull RectF bDest, float f, float f2, boolean z, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bDest, "bDest");
            this.outW = i;
            this.outH = i2;
            this.bDest = bDest;
            this.chromeOriginX = f;
            this.chromeOriginY = f2;
            this.drawARingContent = z;
            this.viewLeftPx = i3;
            this.viewTopPx = i4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RectF getBDest() {
            return this.bDest;
        }

        /* renamed from: b, reason: from getter */
        public final float getChromeOriginX() {
            return this.chromeOriginX;
        }

        /* renamed from: c, reason: from getter */
        public final float getChromeOriginY() {
            return this.chromeOriginY;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getDrawARingContent() {
            return this.drawARingContent;
        }

        /* renamed from: e, reason: from getter */
        public final int getOutH() {
            return this.outH;
        }

        /* renamed from: f, reason: from getter */
        public final int getOutW() {
            return this.outW;
        }

        /* renamed from: g, reason: from getter */
        public final int getViewLeftPx() {
            return this.viewLeftPx;
        }

        /* renamed from: h, reason: from getter */
        public final int getViewTopPx() {
            return this.viewTopPx;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b\"\u00102R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b3\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b)\u0010\u001eR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010'\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b;\u00102R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b6\u0010=\u001a\u0004\b4\u0010>R\u0017\u0010\u0017\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b9\u00108\u001a\u0004\b<\u0010:¨\u0006?"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "hostWidth", "hostHeight", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "", "aRingAlpha", "maskOutsideVideoAlpha", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", "isMultiImage", "deviceWidth", "deviceHeight", "siblingContentAlpha", "Lcom/oplus/aiunit/vision/zr6;", ImageElement.CONTENT_TYPE_MULTI, "slotOnly", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILcom/oplus/aiunit/vision/p4h;Lcom/oplus/aiunit/vision/hpe;FFLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;ZIIFLcom/oplus/aiunit/vision/zr6;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "I", "e", "c", "d", "Lcom/oplus/aiunit/vision/p4h;", "j", "()Lcom/oplus/aiunit/vision/p4h;", "Lcom/oplus/aiunit/vision/hpe;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/hpe;", UserInfo.SEX_FEMALE, "()F", "g", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Z", "n", "()Z", "k", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/zr6;", "()Lcom/oplus/aiunit/vision/zr6;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer$g, reason: from toString */
    public static final /* data */ class Request {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem item;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int hostWidth;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int hostHeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RingPreviewParams ringPreviewParams;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final PlayerPresentationShapeSpec presentationShape;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float aRingAlpha;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float maskOutsideVideoAlpha;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateTimeState time;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean isMultiImage;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int deviceWidth;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int deviceHeight;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final float siblingContentAlpha;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final EditVideoMultiContext multi;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean slotOnly;

        public Request(@NotNull TemplateImageItem item, int i, int i2, @NotNull RingPreviewParams ringPreviewParams, @NotNull PlayerPresentationShapeSpec presentationShape, float f, float f2, @Nullable TemplateTimeState templateTimeState, boolean z, int i3, int i4, float f3, @Nullable EditVideoMultiContext editVideoMultiContext, boolean z2) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(ringPreviewParams, "ringPreviewParams");
            Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
            this.item = item;
            this.hostWidth = i;
            this.hostHeight = i2;
            this.ringPreviewParams = ringPreviewParams;
            this.presentationShape = presentationShape;
            this.aRingAlpha = f;
            this.maskOutsideVideoAlpha = f2;
            this.time = templateTimeState;
            this.isMultiImage = z;
            this.deviceWidth = i3;
            this.deviceHeight = i4;
            this.siblingContentAlpha = f3;
            this.multi = editVideoMultiContext;
            this.slotOnly = z2;
        }

        /* renamed from: a, reason: from getter */
        public final float getARingAlpha() {
            return this.aRingAlpha;
        }

        /* renamed from: b, reason: from getter */
        public final int getDeviceHeight() {
            return this.deviceHeight;
        }

        /* renamed from: c, reason: from getter */
        public final int getDeviceWidth() {
            return this.deviceWidth;
        }

        /* renamed from: d, reason: from getter */
        public final int getHostHeight() {
            return this.hostHeight;
        }

        /* renamed from: e, reason: from getter */
        public final int getHostWidth() {
            return this.hostWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.item, request.item) && this.hostWidth == request.hostWidth && this.hostHeight == request.hostHeight && Intrinsics.areEqual(this.ringPreviewParams, request.ringPreviewParams) && Intrinsics.areEqual(this.presentationShape, request.presentationShape) && Float.compare(this.aRingAlpha, request.aRingAlpha) == 0 && Float.compare(this.maskOutsideVideoAlpha, request.maskOutsideVideoAlpha) == 0 && Intrinsics.areEqual(this.time, request.time) && this.isMultiImage == request.isMultiImage && this.deviceWidth == request.deviceWidth && this.deviceHeight == request.deviceHeight && Float.compare(this.siblingContentAlpha, request.siblingContentAlpha) == 0 && Intrinsics.areEqual(this.multi, request.multi) && this.slotOnly == request.slotOnly;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final TemplateImageItem getItem() {
            return this.item;
        }

        /* renamed from: g, reason: from getter */
        public final float getMaskOutsideVideoAlpha() {
            return this.maskOutsideVideoAlpha;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final EditVideoMultiContext getMulti() {
            return this.multi;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.item.hashCode() * 31) + Integer.hashCode(this.hostWidth)) * 31) + Integer.hashCode(this.hostHeight)) * 31) + this.ringPreviewParams.hashCode()) * 31) + this.presentationShape.hashCode()) * 31) + Float.hashCode(this.aRingAlpha)) * 31) + Float.hashCode(this.maskOutsideVideoAlpha)) * 31;
            TemplateTimeState templateTimeState = this.time;
            int iHashCode2 = (((((((((iHashCode + (templateTimeState == null ? 0 : templateTimeState.hashCode())) * 31) + Boolean.hashCode(this.isMultiImage)) * 31) + Integer.hashCode(this.deviceWidth)) * 31) + Integer.hashCode(this.deviceHeight)) * 31) + Float.hashCode(this.siblingContentAlpha)) * 31;
            EditVideoMultiContext editVideoMultiContext = this.multi;
            return ((iHashCode2 + (editVideoMultiContext != null ? editVideoMultiContext.hashCode() : 0)) * 31) + Boolean.hashCode(this.slotOnly);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final PlayerPresentationShapeSpec getPresentationShape() {
            return this.presentationShape;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final RingPreviewParams getRingPreviewParams() {
            return this.ringPreviewParams;
        }

        /* renamed from: k, reason: from getter */
        public final float getSiblingContentAlpha() {
            return this.siblingContentAlpha;
        }

        /* renamed from: l, reason: from getter */
        public final boolean getSlotOnly() {
            return this.slotOnly;
        }

        @Nullable
        /* renamed from: m, reason: from getter */
        public final TemplateTimeState getTime() {
            return this.time;
        }

        /* renamed from: n, reason: from getter */
        public final boolean getIsMultiImage() {
            return this.isMultiImage;
        }

        @NotNull
        public String toString() {
            return "Request(item=" + this.item + ", hostWidth=" + this.hostWidth + ", hostHeight=" + this.hostHeight + ", ringPreviewParams=" + this.ringPreviewParams + ", presentationShape=" + this.presentationShape + ", aRingAlpha=" + this.aRingAlpha + ", maskOutsideVideoAlpha=" + this.maskOutsideVideoAlpha + ", time=" + this.time + ", isMultiImage=" + this.isMultiImage + ", deviceWidth=" + this.deviceWidth + ", deviceHeight=" + this.deviceHeight + ", siblingContentAlpha=" + this.siblingContentAlpha + ", multi=" + this.multi + ", slotOnly=" + this.slotOnly + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface h {

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "", "reason", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer$h$a, reason: from toString */
        public static final /* data */ class Failure implements h {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String reason;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final Throwable cause;

            public Failure(@NotNull String reason, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
                this.cause = th;
            }

            @Nullable
            /* renamed from: a, reason: from getter */
            public final Throwable getCause() {
                return this.cause;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.reason, failure.reason) && Intrinsics.areEqual(this.cause, failure.cause);
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                Throwable th = this.cause;
                return iHashCode + (th == null ? 0 : th.hashCode());
            }

            @NotNull
            public String toString() {
                return "Failure(reason=" + this.reason + ", cause=" + this.cause + ")";
            }

            public /* synthetic */ Failure(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : th);
            }
        }

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$b;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "Landroid/graphics/Bitmap;", "bitmap", "", "viewLeftPx", "viewTopPx", "viewWidthPx", "viewHeightPx", "<init>", "(Landroid/graphics/Bitmap;IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "I", "c", "d", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer$h$b, reason: from toString */
        public static final /* data */ class Success implements h {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Bitmap bitmap;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final int viewLeftPx;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final int viewTopPx;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            public final int viewWidthPx;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            public final int viewHeightPx;

            public Success(@NotNull Bitmap bitmap, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                this.bitmap = bitmap;
                this.viewLeftPx = i;
                this.viewTopPx = i2;
                this.viewWidthPx = i3;
                this.viewHeightPx = i4;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final Bitmap getBitmap() {
                return this.bitmap;
            }

            /* renamed from: b, reason: from getter */
            public final int getViewHeightPx() {
                return this.viewHeightPx;
            }

            /* renamed from: c, reason: from getter */
            public final int getViewLeftPx() {
                return this.viewLeftPx;
            }

            /* renamed from: d, reason: from getter */
            public final int getViewTopPx() {
                return this.viewTopPx;
            }

            /* renamed from: e, reason: from getter */
            public final int getViewWidthPx() {
                return this.viewWidthPx;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.bitmap, success.bitmap) && this.viewLeftPx == success.viewLeftPx && this.viewTopPx == success.viewTopPx && this.viewWidthPx == success.viewWidthPx && this.viewHeightPx == success.viewHeightPx;
            }

            public int hashCode() {
                return (((((((this.bitmap.hashCode() * 31) + Integer.hashCode(this.viewLeftPx)) * 31) + Integer.hashCode(this.viewTopPx)) * 31) + Integer.hashCode(this.viewWidthPx)) * 31) + Integer.hashCode(this.viewHeightPx);
            }

            @NotNull
            public String toString() {
                return "Success(bitmap=" + this.bitmap + ", viewLeftPx=" + this.viewLeftPx + ", viewTopPx=" + this.viewTopPx + ", viewWidthPx=" + this.viewWidthPx + ", viewHeightPx=" + this.viewHeightPx + ")";
            }
        }
    }

    public static final Comparable A(d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getLayerZ());
    }

    public static final Comparable B(d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getOrder());
    }

    public static final Comparable z(d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBand();
    }

    public final f C(Request request, BRingLayout bRing) {
        int iMax = Math.max(1, (int) bRing.getWidthPx());
        int iMax2 = Math.max(1, (int) bRing.getHeightPx());
        return request.getARingAlpha() > 0.0f ? new f(request.getHostWidth(), request.getHostHeight(), new RectF(bRing.getLeftPx(), bRing.getTopPx(), bRing.getLeftPx() + bRing.getWidthPx(), bRing.getTopPx() + bRing.getHeightPx()), bRing.getLeftPx(), bRing.getTopPx(), true, 0, 0) : new f(iMax, iMax2, new RectF(0.0f, 0.0f, iMax, iMax2), 0.0f, 0.0f, false, MathKt.roundToInt(bRing.getLeftPx()), MathKt.roundToInt(bRing.getTopPx()));
    }

    public final a D(String key, List<b> slices) {
        Object next;
        a aVarRemove;
        synchronized (chromeLock) {
            try {
                a aVar = chromePlates.get(key);
                if (aVar != null) {
                    List<b> listC = aVar.c();
                    if (!(listC instanceof Collection) || !listC.isEmpty()) {
                        Iterator<T> it = listC.iterator();
                        while (it.hasNext()) {
                            if (((b) it.next()).getBitmap().isRecycled()) {
                            }
                        }
                    }
                    aVar.e(aVar.getPins() + 1);
                    LinkedHashMap<String, a> linkedHashMap = chromePlates;
                    linkedHashMap.remove(key);
                    linkedHashMap.put(key, aVar);
                    return aVar;
                }
                if (aVar != null) {
                    chromePlates.remove(key);
                    a.v(aVar);
                }
                a aVar2 = new a(slices, 0, false, 6, null);
                aVar2.e(1);
                chromePlates.put(key, aVar2);
                while (true) {
                    LinkedHashMap<String, a> linkedHashMap2 = chromePlates;
                    if (linkedHashMap2.size() <= 4) {
                        break;
                    }
                    Set<String> setKeySet = linkedHashMap2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Iterator<T> it2 = setKeySet.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if (!Intrinsics.areEqual((String) next, key)) {
                            break;
                        }
                    }
                    String str = (String) next;
                    if (str != null && (aVarRemove = chromePlates.remove(str)) != null) {
                        a.v(aVarRemove);
                    }
                }
                return aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String E(String path) {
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

    public final void F(List<b> slices) {
        for (b bVar : slices) {
            if (!bVar.getBitmap().isRecycled()) {
                bVar.getBitmap().recycle();
            }
        }
    }

    public final void G(e stack) {
        K(stack.getChromePlate());
        for (d dVar : stack.c()) {
            if (dVar.getRecycle() && !dVar.getBitmap().isRecycled()) {
                dVar.getBitmap().recycle();
            }
        }
        List<yin> listB = stack.b();
        ArrayList<yin.Rasterized> arrayList = new ArrayList();
        for (Object obj : listB) {
            if (obj instanceof yin.Rasterized) {
                arrayList.add(obj);
            }
        }
        for (yin.Rasterized rasterized : arrayList) {
            if (!rasterized.getBitmap().isRecycled()) {
                rasterized.getBitmap().recycle();
            }
        }
    }

    public final int H(List<d> layers) {
        Iterator<d> it = layers.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getSlot()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final List<b> I(Request request, OverlayBuildContext build, vyd export) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (TaggedOverlayExportLayer taggedOverlayExportLayer : export.f()) {
            yin layer = taggedOverlayExportLayer.getLayer();
            yin.Rasterized rasterized = layer instanceof yin.Rasterized ? (yin.Rasterized) layer : null;
            if (rasterized != null && taggedOverlayExportLayer.getComponentId() != PackLayerComponentId.BIZ_BLACK_PLATE) {
                PackLayerComponentId componentId = taggedOverlayExportLayer.getComponentId();
                PackLayerComponentId packLayerComponentId = PackLayerComponentId.BIZ_BORDER;
                int layerZ = (componentId == packLayerComponentId && request.getItem().isCoop()) ? jym.a.H0(packLayerComponentId, OverlayBuildContext.b(build, OverlayScene.EDIT, null, null, null, null, false, false, false, false, 510, null)).getLayerZ() : rasterized.getLayerZ();
                hashSet.add(rasterized.getBitmap());
                arrayList.add(new b(km5.a.a(layerZ), layerZ, rasterized.getBitmap(), rasterized.getChildLeftPx(), rasterized.getChildTopPx(), rasterized.getChildWidthPx(), rasterized.getChildHeightPx()));
            }
        }
        List<yin> listE = export.e();
        ArrayList<yin.Rasterized> arrayList2 = new ArrayList();
        for (Object obj : listE) {
            if (obj instanceof yin.Rasterized) {
                arrayList2.add(obj);
            }
        }
        for (yin.Rasterized rasterized2 : arrayList2) {
            if (!hashSet.contains(rasterized2.getBitmap()) && !rasterized2.getBitmap().isRecycled()) {
                rasterized2.getBitmap().recycle();
            }
        }
        return arrayList;
    }

    @NotNull
    public final RectF J(@Nullable TextureWindowState window, @NotNull BRingLayout bRing) {
        float panY;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(bRing, "bRing");
        if (window == null) {
            f3 = 0.0f;
            f2 = 1.0f;
            f4 = 1.0f;
            panY = 0.0f;
        } else {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(window.getVisibleWidth(), 1.0E-6f);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(window.getVisibleHeight(), 1.0E-6f);
            float panX = window.getPanX();
            panY = window.getPanY();
            f2 = fCoerceAtLeast;
            f3 = panX;
            f4 = fCoerceAtLeast2;
        }
        return new RectF(bRing.getLeftPx() + (((((-0.5f) - f3) / f2) + 0.5f) * bRing.getWidthPx()), bRing.getTopPx() + (((((-0.5f) - panY) / f4) + 0.5f) * bRing.getHeightPx()), bRing.getLeftPx() + ((((0.5f - f3) / f2) + 0.5f) * bRing.getWidthPx()), bRing.getTopPx() + ((((0.5f - panY) / f4) + 0.5f) * bRing.getHeightPx()));
    }

    public final void K(a plate) {
        if (plate == null) {
            return;
        }
        synchronized (chromeLock) {
            try {
                if (plate.getPins() > 0) {
                    plate.e(plate.getPins() - 1);
                }
                if (plate.getDropped() && plate.getPins() <= 0) {
                    a.F(plate.c());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final dzd.MaskedSlotVideo j(TemplateImageItem item, dzd.MaskedSlotVideo spec) {
        Uri uri;
        if (spec.getPortraitOnlySampling()) {
            return spec;
        }
        boolean z = item.getDofEnabled() && w(item);
        boolean z2 = item.getStrokeParams().getEnabled() && E(item.getStrokeCoverImagePath()) != null;
        Uri outlineFusedUri = null;
        if (z) {
            Uri portraitUri = spec.getPortraitUri();
            if (portraitUri == null) {
                portraitUri = spec.getUri();
            }
            uri = portraitUri;
        } else {
            uri = null;
        }
        if (z2 && (outlineFusedUri = spec.getOutlineFusedUri()) == null) {
            outlineFusedUri = spec.getUri();
        }
        return dzd.MaskedSlotVideo.d(spec, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0, 0, uri, z, outlineFusedUri, z2, null, 0.0f, 0.0f, 0.0f, false, false, false, 0, 0.0f, false, null, 33539071, null);
    }

    public final Path k(RectF dest, PlayerPresentationShapeSpec spec) {
        Path pathA = j1p.a.a(RangesKt.coerceAtLeast((int) dest.width(), 1), RangesKt.coerceAtLeast((int) dest.height(), 1), spec);
        pathA.offset(dest.left, dest.top);
        return pathA;
    }

    public final String l(Bitmap bitmap) {
        if (bitmap == null) {
            return "-";
        }
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            bitmap = null;
        }
        if (bitmap == null) {
            return "-";
        }
        return bitmap.getGenerationId() + ":" + bitmap.getWidth() + "x" + bitmap.getHeight();
    }

    public final dzd.MaskedSlotVideo m(Context context, Request request, BRingLayout bRing) {
        dzd.MaskedSlotVideo maskedSlotVideoA = k1n.a.a(request.getItem(), request.getHostWidth(), request.getHostHeight(), context, request.getMaskOutsideVideoAlpha());
        if (maskedSlotVideoA == null) {
            return null;
        }
        int iMax = Math.max(1, (int) bRing.getWidthPx());
        int iMax2 = Math.max(1, (int) bRing.getHeightPx());
        TextureWindowState textureWindow = maskedSlotVideoA.getTextureWindow();
        if (textureWindow == null && (textureWindow = d4n.a.w(request.getItem(), context)) == null) {
            textureWindow = r(request.getItem(), context, iMax, iMax2);
        }
        return dzd.MaskedSlotVideo.d(maskedSlotVideoA, null, new dzd.RectLayout(0, 0, iMax, iMax2), null, null, textureWindow, 0.0f, 0.0f, 0.0f, 0, 0, null, false, null, false, null, 0.0f, 0.0f, 0.0f, false, false, false, 0, 0.0f, false, null, 33554413, null);
    }

    public final a n(String key) {
        synchronized (chromeLock) {
            try {
                a aVar = chromePlates.get(key);
                if (aVar == null) {
                    return null;
                }
                List<b> listC = aVar.c();
                if (!(listC instanceof Collection) || !listC.isEmpty()) {
                    Iterator<T> it = listC.iterator();
                    while (it.hasNext()) {
                        if (((b) it.next()).getBitmap().isRecycled()) {
                            chromePlates.remove(key);
                            a.v(aVar);
                            hnp.b("TemplateEditPlaceholderComposer", "chrome plate recycled key=" + key);
                            return null;
                        }
                    }
                }
                aVar.e(aVar.getPins() + 1);
                LinkedHashMap<String, a> linkedHashMap = chromePlates;
                linkedHashMap.remove(key);
                linkedHashMap.put(key, aVar);
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String o(Request request, int bW, int bH, int screenW, int screenH, boolean isMulti) {
        TemplateTimeState time = request.getTime();
        Integer numValueOf = Integer.valueOf(bW);
        Integer numValueOf2 = Integer.valueOf(bH);
        Integer numValueOf3 = Integer.valueOf(screenW);
        Integer numValueOf4 = Integer.valueOf(screenH);
        Boolean boolValueOf = Boolean.valueOf(isMulti);
        Boolean boolValueOf2 = Boolean.valueOf(request.getItem().getDofEnabled());
        Boolean boolValueOf3 = Boolean.valueOf(request.getItem().isCoop());
        Boolean boolValueOf4 = Boolean.valueOf(request.getItem().isLinkage());
        String widgetId = request.getItem().getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(numValueOf, numValueOf2, numValueOf3, numValueOf4, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, widgetId, l(request.getItem().getBorder()), l(time != null ? time.getTimeBp() : null), time != null ? time.getStartX() : null, time != null ? time.getStartY() : null, time != null ? time.getWidth() : null, time != null ? time.getHeight() : null, l(time != null ? time.getTimeBgBp() : null), time != null ? time.getTimeBgStartX() : null, time != null ? time.getTimeBgStartY() : null, time != null ? time.getTimeBgWidth() : null, time != null ? time.getTimeBgHeight() : null), "|", null, null, 0, null, null, 62, null);
    }

    @Nullable
    public final Object p(@NotNull Context context, @NotNull Request request, @NotNull Continuation<? super h> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new TemplateEditPlaceholderComposer$compose$2(request, context, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h q(Context context, Request request) {
        Canvas canvas;
        Paint paint;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BRingLayout bRingLayoutL = request.getRingPreviewParams().l(request.getHostWidth(), request.getHostHeight());
        dzd.MaskedSlotVideo maskedSlotVideoM = m(context, request, bRingLayoutL);
        int i = 2;
        e eVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (maskedSlotVideoM == null) {
            return new h.Failure("edit placeholder slot spec missing widgetId=" + request.getItem().getWidgetId(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
        }
        dzd.MaskedSlotVideo maskedSlotVideoJ = j(request.getItem(), maskedSlotVideoM);
        f fVarC = C(request, bRingLayoutL);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(fVarC.getOutW(), fVarC.getOutH(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        try {
            try {
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                Paint paint2 = new Paint(3);
                if (fVarC.getDrawARingContent()) {
                    x(canvas2, request, maskedSlotVideoJ.getTextureWindow(), bRingLayoutL, paint2);
                    canvas = canvas2;
                    paint = paint2;
                } else {
                    canvas = canvas2;
                    paint = paint2;
                }
                canvas.save();
                canvas.clipPath(k(fVarC.getBDest(), request.getPresentationShape()));
                if (fVarC.getDrawARingContent()) {
                    canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
                }
                e eVarY = y(context, request, maskedSlotVideoJ, bRingLayoutL, fVarC.getBDest(), fVarC.getChromeOriginX(), fVarC.getChromeOriginY());
                try {
                    int iH = H(eVarY.c());
                    if (iH < 0) {
                        bitmapCreateBitmap.recycle();
                        h.Failure failure = new h.Failure("edit placeholder slot layers empty widgetId=" + request.getItem().getWidgetId(), objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                        a.G(eVarY);
                        return failure;
                    }
                    u(canvas, paint, eVarY.c(), iH);
                    canvas.restore();
                    List<d> listC = eVarY.c();
                    int i2 = 0;
                    if (!(listC instanceof Collection) || !listC.isEmpty()) {
                        Iterator<T> it = listC.iterator();
                        while (it.hasNext()) {
                            if (((d) it.next()).getSlot() && (i2 = i2 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    try {
                        hnp.d("TemplateEditPlaceholderComposer", "fact slotCover out=" + fVarC.getOutW() + "x" + fVarC.getOutH() + " aRing=" + fVarC.getDrawARingContent() + " slotLayers=" + i2 + " drawn=" + (eVarY.c().size() - iH) + " chromeMs=" + eVarY.getTimings().getChromeMs() + " chromeMemHit=" + eVarY.getTimings().getChromeMemHit() + " siblingMs=" + eVarY.getTimings().getSiblingMs() + " recipeMs=" + eVarY.getTimings().getRecipeMs() + " totalMs=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                        bitmapCreateBitmap = bitmapCreateBitmap;
                        try {
                            h.Success success = new h.Success(bitmapCreateBitmap, fVarC.getViewLeftPx(), fVarC.getViewTopPx(), fVarC.getOutW(), fVarC.getOutH());
                            a.G(eVarY);
                            return success;
                        } catch (CancellationException e2) {
                            e = e2;
                            eVarY = eVarY;
                            if (!bitmapCreateBitmap.isRecycled()) {
                                bitmapCreateBitmap.recycle();
                            }
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            eVarY = eVarY;
                            eVar = eVarY;
                            if (!bitmapCreateBitmap.isRecycled()) {
                                bitmapCreateBitmap.recycle();
                            }
                            h.Failure failure2 = new h.Failure("edit placeholder slot cover failed widgetId=" + request.getItem().getWidgetId() + ": " + th.getMessage(), th);
                            if (eVar != null) {
                                a.G(eVar);
                            }
                            return failure2;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        eVarY = eVarY;
                        bitmapCreateBitmap = bitmapCreateBitmap;
                    } catch (Throwable th2) {
                        th = th2;
                        eVarY = eVarY;
                        bitmapCreateBitmap = bitmapCreateBitmap;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                if (0 != 0) {
                    a.G(null);
                }
                throw th4;
            }
        } catch (CancellationException e5) {
            e = e5;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final TextureWindowState r(TemplateImageItem item, Context context, int viewW, int viewH) {
        if (!item.isVideoSlot()) {
            return null;
        }
        erm ermVar = erm.a;
        Pair<Integer, Integer> pairA = ermVar.A(item, viewW, viewH);
        TextureWindowState textureWindowStateW = ermVar.w(item, pairA.component1().intValue(), pairA.component2().intValue(), ermVar.z(context, item), context);
        if (ic4.INSTANCE.b(textureWindowStateW)) {
            return null;
        }
        return textureWindowStateW;
    }

    public final void s(Canvas canvas, TemplateImageItem item, TextureWindowState window, BRingLayout bRing, float aRingAlpha, Paint paint) {
        Bitmap bitmapDecodeFile;
        boolean zIsRecycled;
        String cover = item.getCover();
        if (cover != null) {
            if (StringsKt.isBlank(cover) || !new File(cover).isFile()) {
                cover = null;
            }
            if (cover == null || (bitmapDecodeFile = BitmapFactory.decodeFile(cover)) == null) {
                return;
            }
            try {
                RectF rectFJ = J(window, bRing);
                if (rectFJ.width() > 0.0f && rectFJ.height() > 0.0f) {
                    int alpha = paint.getAlpha();
                    paint.setAlpha(RangesKt.coerceIn((int) (RangesKt.coerceIn(aRingAlpha, 0.0f, 1.0f) * 255.0f), 0, 255));
                    canvas.drawBitmap(bitmapDecodeFile, (Rect) null, rectFJ, paint);
                    paint.setAlpha(alpha);
                    if (zIsRecycled) {
                        return;
                    } else {
                        return;
                    }
                }
                if (bitmapDecodeFile.isRecycled()) {
                    return;
                }
                bitmapDecodeFile.recycle();
            } finally {
                if (!bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
            }
        }
    }

    public final c t(Context context, Request request, dzd.MaskedSlotVideo spec, BRingLayout bRing, RectF bDest, float chromeOriginX, float chromeOriginY, Canvas canvas, Paint paint) throws Throwable {
        e eVarY = y(context, request, spec, bRing, bDest, chromeOriginX, chromeOriginY);
        try {
            u(canvas, paint, eVarY.c(), 0);
            G(eVarY);
            return eVarY.getTimings();
        } catch (Throwable th) {
            G(eVarY);
            throw th;
        }
    }

    public final void u(Canvas canvas, Paint paint, List<d> layers, int fromIndex) {
        int size = layers.size();
        while (fromIndex < size) {
            d dVar = layers.get(fromIndex);
            canvas.drawBitmap(dVar.getBitmap(), (Rect) null, dVar.getDest(), paint);
            fromIndex++;
        }
    }

    public final void v(a plate) {
        plate.d(true);
        if (plate.getPins() <= 0) {
            F(plate.c());
        }
    }

    public final boolean w(TemplateImageItem item) {
        Bitmap dofBitmap = item.getDofBitmap();
        return (dofBitmap != null && !dofBitmap.isRecycled() && dofBitmap.getWidth() > 0 && dofBitmap.getHeight() > 0) || E(item.getDofBitmapPath()) != null;
    }

    public final void x(Canvas canvas, Request request, TextureWindowState window, BRingLayout bRing, Paint paint) {
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        s(canvas, request.getItem(), window, bRing, request.getARingAlpha(), paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e y(Context context, Request request, dzd.MaskedSlotVideo spec, BRingLayout bRing, RectF bDest, float chromeOriginX, float chromeOriginY) throws Throwable {
        int iIntValue;
        int iIntValue2;
        Bitmap bitmap;
        a aVarN;
        Request request2;
        boolean z;
        int i;
        Bitmap shadeBackground;
        PackLayerAssignment packLayerAssignmentB = myd.b(myd.a, request.getItem(), false, request.getIsMultiImage() || request.getItem().isMulti(), false, 8, null);
        EditVideoMultiContext multi = request.getMulti();
        EditVideoMultiContext editVideoMultiContext = (multi == null || !multi.h()) ? null : multi;
        if (editVideoMultiContext != null) {
            iIntValue = RangesKt.coerceAtLeast(editVideoMultiContext.getScreenWidth(), 1);
        } else {
            Integer numValueOf = Integer.valueOf(request.getDeviceWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : request.getHostWidth();
        }
        int i2 = iIntValue;
        if (editVideoMultiContext != null) {
            iIntValue2 = RangesKt.coerceAtLeast(editVideoMultiContext.getScreenHeight(), 1);
        } else {
            Integer numValueOf2 = Integer.valueOf(request.getDeviceHeight());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : request.getHostHeight();
        }
        int i3 = iIntValue2;
        TemplatePreviewFrame templatePreviewFrame = new TemplatePreviewFrame("edit_placeholder_" + request.getItem().getWidgetId(), "", i2, i3, CollectionsKt.listOf(request.getItem()), request.getIsMultiImage() || request.getItem().isMulti(), null, 0L, request.getTime(), null, null, 1728, null);
        boolean z2 = request.getIsMultiImage() || request.getItem().isMulti();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (editVideoMultiContext != null) {
            TemplateImageItem templateImageItemI = editVideoMultiContext.i();
            if (templateImageItemI == null) {
                templateImageItemI = request.getItem();
            }
            vgo vgoVar = vgo.a;
            Bitmap bitmapC = vgoVar.c(context, editVideoMultiContext.getShadeBackground(), templateImageItemI, i2, i3, request.getSiblingContentAlpha(), (64 & 64) != 0 ? vgoVar.j(context) : null);
            i2 = i2;
            i3 = i3;
            bitmap = bitmapC;
        } else {
            bitmap = null;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        pyd pydVar = pyd.a;
        OverlayBuildContext overlayBuildContextE = pydVar.e(OverlayScene.PREVIEW_COVER, templatePreviewFrame, packLayerAssignmentB, rtm.a(request.getItem()).getBorder(), bitmap);
        int iMax = Math.max(1, (int) bRing.getWidthPx());
        int iMax2 = Math.max(1, (int) bRing.getHeightPx());
        int i4 = i2;
        int i5 = i3;
        String strO = o(request, iMax, iMax2, i4, i5, request.getIsMultiImage() || request.getItem().isMulti());
        int i6 = i4;
        int i7 = i5;
        try {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            aVarN = n(strO);
            if (aVarN != null) {
                try {
                    hnp.a("TemplateEditPlaceholderComposer", "chrome memHit widgetId=" + request.getItem().getWidgetId() + " dof=" + request.getItem().getDofEnabled());
                    request2 = request;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    K(aVarN);
                    throw th;
                }
            } else {
                vyd vydVarC = pydVar.c(overlayBuildContextE, iMax, iMax2);
                request2 = request;
                List<b> listI = I(request2, overlayBuildContextE, vydVarC);
                a aVarD = D(strO, listI);
                try {
                    if (aVarD.c() != listI) {
                        F(listI);
                    }
                    aVarN = aVarD;
                    z = false;
                } catch (Throwable th2) {
                    th = th2;
                    aVarN = aVarD;
                    K(aVarN);
                    throw th;
                }
            }
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            for (b bVar : aVarN.c()) {
                arrayList.add(new d(bVar.getBand(), bVar.getLayerZ(), i8, bVar.getBitmap(), new RectF(chromeOriginX + bVar.getChildLeftPx(), chromeOriginY + bVar.getChildTopPx(), chromeOriginX + bVar.getChildLeftPx() + bVar.getChildWidthPx(), chromeOriginY + bVar.getChildTopPx() + bVar.getChildHeightPx()), false, false, 64, null));
                i8++;
            }
            long jElapsedRealtime5 = SystemClock.elapsedRealtime();
            int layerZ = jym.a.H0(PackLayerComponentId.BIZ_SHADE_BG, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, OverlayScene.EDIT, z2, false, false, false, null, null, false, 252, null)).getLayerZ();
            if (editVideoMultiContext != null && (shadeBackground = editVideoMultiContext.getShadeBackground()) != null) {
                Bitmap bitmap2 = (shadeBackground.isRecycled() || shadeBackground.getWidth() <= 0 || shadeBackground.getHeight() <= 0) ? null : shadeBackground;
                if (bitmap2 != null) {
                    arrayList.add(new d(km5.a.a(-2), -2, i8, bitmap2, new RectF(bDest), false, false, 64, null));
                    Unit unit = Unit.INSTANCE;
                    i8++;
                }
            }
            int i9 = i8;
            if (bitmap == null) {
                i = i9;
            } else {
                Bitmap bitmap3 = (bitmap.isRecycled() || request2.getSiblingContentAlpha() <= 0.0f) ? null : bitmap;
                if (bitmap3 != null) {
                    i = i9 + 1;
                    arrayList.add(new d(km5.a.a(layerZ), layerZ, i9, bitmap3, new RectF(bDest), true, false, 64, null));
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (editVideoMultiContext != null) {
                EditVideoMultiContext editVideoMultiContext2 = request2.getSiblingContentAlpha() > 0.0f ? editVideoMultiContext : null;
                if (editVideoMultiContext2 != null) {
                    TemplateImageItem templateImageItemI2 = editVideoMultiContext2.i();
                    if (templateImageItemI2 == null) {
                        templateImageItemI2 = request2.getItem();
                    }
                    TemplatePreviewFrame templatePreviewFrame2 = new TemplatePreviewFrame("edit_placeholder_sibling_" + request2.getItem().getWidgetId(), "", i6, i7, editVideoMultiContext2.c(), true, null, 0L, null, null, null, 1984, null);
                    List<TemplateImageItem> listC = editVideoMultiContext2.c();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listC) {
                        if (!Intrinsics.areEqual(((TemplateImageItem) obj).getWidgetId(), templateImageItemI2.getWidgetId())) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        int i10 = i7;
                        TemplatePreviewFrame templatePreviewFrame3 = templatePreviewFrame2;
                        int i11 = i6;
                        TemplateImageItem templateImageItem = templateImageItemI2;
                        ugo.BakedSlot aVarB = vgo.b(vgo.a, context, (TemplateImageItem) it.next(), templateImageItem, templatePreviewFrame3, i11, i10, null, 0.5f, 64, null);
                        templatePreviewFrame2 = templatePreviewFrame3;
                        i6 = i11;
                        i7 = i10;
                        if (aVarB != null) {
                            arrayList.add(new d(km5.a.a(aVarB.getLayerZ()), aVarB.getLayerZ(), i, aVarB.getBitmap(), new RectF(bDest), true, false, 64, null));
                            i++;
                        }
                        templateImageItemI2 = templateImageItem;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    i = i;
                }
            }
            long jElapsedRealtime6 = jElapsedRealtime2 + (SystemClock.elapsedRealtime() - jElapsedRealtime5);
            long jElapsedRealtime7 = SystemClock.elapsedRealtime();
            List<yho.LayerBitmap> listK = yho.a.k(request2.getItem(), spec);
            long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime7;
            Iterator<T> it2 = listK.iterator();
            while (true) {
                int i12 = i;
                if (!it2.hasNext()) {
                    CollectionsKt.sortWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.frm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateEditPlaceholderComposer.z((TemplateEditPlaceholderComposer.d) obj2);
                        }
                    }, new Function1() { // from class: com.oplus.aiunit.vision.grm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateEditPlaceholderComposer.A((TemplateEditPlaceholderComposer.d) obj2);
                        }
                    }, new Function1() { // from class: com.oplus.aiunit.vision.hrm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateEditPlaceholderComposer.B((TemplateEditPlaceholderComposer.d) obj2);
                        }
                    }));
                    return new e(arrayList, CollectionsKt.emptyList(), new c(jElapsedRealtime6, jElapsedRealtime8, jElapsedRealtime4, z), aVarN);
                }
                yho.LayerBitmap aVar = (yho.LayerBitmap) it2.next();
                i = i12 + 1;
                arrayList.add(new d(aVar.getLayer().getBand(), spec.getLayerZ(), i12, aVar.getBitmap(), new RectF(bDest), true, true));
            }
        } catch (Throwable th3) {
            th = th3;
            aVarN = null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$a;", "", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$b;", "slices", "", "pins", "", "dropped", "<init>", "(Ljava/util/List;IZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "I", "()I", "e", "(I)V", "Z", "()Z", "d", "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<b> slices;

        /* renamed from: b, reason: from kotlin metadata */
        public int pins;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean dropped;

        public a(@NotNull List<b> slices, int i, boolean z) {
            Intrinsics.checkNotNullParameter(slices, "slices");
            this.slices = slices;
            this.pins = i;
            this.dropped = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDropped() {
            return this.dropped;
        }

        /* renamed from: b, reason: from getter */
        public final int getPins() {
            return this.pins;
        }

        @NotNull
        public final List<b> c() {
            return this.slices;
        }

        public final void d(boolean z) {
            this.dropped = z;
        }

        public final void e(int i) {
            this.pins = i;
        }

        public /* synthetic */ a(List list, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$d;", "", "Lcom/heytap/health/video/api/PreviewComposeBand;", "band", "", "layerZ", "order", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/RectF;", "dest", "", "recycle", "slot", "<init>", "(Lcom/heytap/health/video/api/PreviewComposeBand;IILandroid/graphics/Bitmap;Landroid/graphics/RectF;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/PreviewComposeBand;", "()Lcom/heytap/health/video/api/PreviewComposeBand;", "b", "I", "d", "()I", "c", "e", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "f", "Z", "()Z", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PreviewComposeBand band;

        /* renamed from: b, reason: from kotlin metadata */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata */
        public final int order;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final RectF dest;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean recycle;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean slot;

        public d(@NotNull PreviewComposeBand band, int i, int i2, @NotNull Bitmap bitmap, @NotNull RectF dest, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(band, "band");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.band = band;
            this.layerZ = i;
            this.order = i2;
            this.bitmap = bitmap;
            this.dest = dest;
            this.recycle = z;
            this.slot = z2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PreviewComposeBand getBand() {
            return this.band;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RectF getDest() {
            return this.dest;
        }

        /* renamed from: d, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: e, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getRecycle() {
            return this.recycle;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getSlot() {
            return this.slot;
        }

        public /* synthetic */ d(PreviewComposeBand previewComposeBand, int i, int i2, Bitmap bitmap, RectF rectF, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(previewComposeBand, i, i2, bitmap, rectF, z, (i3 & 64) != 0 ? false : z2);
        }
    }
}
