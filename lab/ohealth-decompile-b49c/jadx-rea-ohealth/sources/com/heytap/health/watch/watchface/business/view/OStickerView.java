package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.metadata.DeviceTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.business.view.OStickerView;
import com.oplus.aiunit.vision.StickerSnapshot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\f²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0018\u00010\u001aR\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\u00152\n\u0010\u001b\u001a\u00060\u001aR\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u000f\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u000f\u0010$J!\u0010'\u001a\u00020\u00152\u0010\u0010&\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u00000%H\u0002¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\n\u0010\u001b\u001a\u00060\u001aR\u00020\u0000H\u0002¢\u0006\u0004\b+\u0010,J1\u00101\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u0010\u0012J\u001f\u00104\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0015H\u0002¢\u0006\u0004\b8\u00107J5\u0010\u000e\u001a\u0004\u0018\u00010:2\n\u0010\u001b\u001a\u00060\u001aR\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010;J+\u0010<\u001a\u00020\u00102\n\u0010\u001b\u001a\u00060\u001aR\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u00102\n\u0010\u001b\u001a\u00060\u001aR\u00020\u00002\u0006\u0010A\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00152\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0010¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\b\u0018\u00010\u001aR\u00020\u0000¢\u0006\u0004\bJ\u0010KJ\u0013\u0010M\u001a\b\u0012\u0004\u0012\u00020D0L¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020\u00152\f\u0010O\u001a\b\u0012\u0004\u0012\u00020D0L¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bT\u0010SJ\u0017\u0010U\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00102\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZR*\u0010b\u001a\u00020[2\u0006\u0010\\\u001a\u00020[8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001d\u0010f\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010c\u001a\u0004\bd\u0010eR\u001d\u0010h\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010c\u001a\u0004\bg\u0010eR\u001d\u0010j\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010c\u001a\u0004\bi\u0010eR\u0014\u0010m\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010lR\u0014\u0010o\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010lR\u001b\u0010r\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010c\u001a\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010tR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010tR\u001e\u0010y\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u00000w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010xR\u001c\u0010{\u001a\b\u0018\u00010\u001aR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010zR\u0016\u0010~\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010}R\u0016\u0010\u007f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010lR\u0017\u0010\u0080\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010lR\u0017\u0010\u0081\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010lR\u0017\u0010\u0082\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010lR\u0018\u0010\u0084\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u0083\u0001R\u001b\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008e\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010lR\u0017\u0010\u008f\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010lR\u0017\u0010\u0090\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010lR2\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00132\b\u0010\\\u001a\u0004\u0018\u00010\u00138\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\bB\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010\u0019\"\u0005\b\u0093\u0001\u0010\u0017R\u0017\u0010\u0097\u0001\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009a\u0001R\u0017\u0010\u009f\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0091\u0001R0\u0010¤\u0001\u001a\u00020\u00102\u0006\u0010\\\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010\u0083\u0001\u001a\u0005\b¡\u0001\u0010I\"\u0006\b¢\u0001\u0010£\u0001R>\u0010¬\u0001\u001a\u0017\u0012\n\u0012\b\u0018\u00010\u001aR\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R<\u0010°\u0001\u001a\u0015\u0012\b\u0012\u00060\u001aR\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010§\u0001\u001a\u0006\b®\u0001\u0010©\u0001\"\u0006\b¯\u0001\u0010«\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/RectF;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/graphics/RectF;", "", "x", "y", "", "k", "(FF)Z", "Landroid/graphics/Path;", "out", "", "q", "(Landroid/graphics/Path;)V", "o", "()Landroid/graphics/Path;", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;", "sticker", "setFocus", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/Bitmap;", "source", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "bitmap", "(Landroid/graphics/Bitmap;)V", "", "items", "z", "(Ljava/lang/Iterable;)V", "Landroid/graphics/Canvas;", "canvas", "n", "(Landroid/graphics/Canvas;Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;)V", "Landroid/graphics/drawable/Drawable;", "icon", "cx", "cy", TtmlNode.TAG_P, "(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;FF)V", "t", "u", "(FF)V", "v", "()V", CmcdData.STREAMING_FORMAT_SS, "radius", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$c;", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;FFF)Lcom/heytap/health/watch/watchface/business/view/OStickerView$c;", "w", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;FF)Z", "Landroid/graphics/PointF;", "j", "()Landroid/graphics/PointF;", "point", "G", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;Landroid/graphics/PointF;)Z", "Lcom/oplus/aiunit/vision/hfl;", "snapshot", "f", "(Lcom/oplus/aiunit/vision/hfl;)V", "r", "()Z", "getSelectedSticker", "()Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "snapshots", "B", "(Ljava/util/List;)V", "D", "()Landroid/graphics/Bitmap;", ExifInterface.LONGITUDE_EAST, "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;", "value", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;", "getConfig", "()Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;", "setConfig", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;)V", DBTableConstants.BreathRateTable.CONFIG, "Lkotlin/Lazy;", "getDeleteIcon", "()Landroid/graphics/drawable/Drawable;", "deleteIcon", "getRotateIcon", "rotateIcon", "getScaleIcon", "scaleIcon", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_FEMALE, "density", "touchSlopPx", "iconHitRadiusPx", "getStrictIconHitRadiusPx", "()F", "strictIconHitRadiusPx", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "borderPaint", "borderShadowPaint", "", "Ljava/util/List;", "stickers", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;", "focusedSticker", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$OpMode;", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$OpMode;", "opMode", "downX", "downY", "lastX", "lastY", "Z", "isClickEvent", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", "pressedIcon", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "savedMatrix", "C", "Landroid/graphics/PointF;", "gesturePivot", "gestureInitialAngle", "gestureInitialDist", "savedAbsoluteScale", "Landroid/graphics/Path;", "getBoundaryPath", "setBoundaryPath", "boundaryPath", "H", "Landroid/graphics/RectF;", "boundaryBounds", "Landroid/graphics/Region;", "I", "Landroid/graphics/Region;", "boundaryRegion", "L", "boundaryRegionClip", "M", "localClipPath", "Q", "getShowFocusedOnly", "setShowFocusedOnly", "(Z)V", "showFocusedOnly", "Lkotlin/Function1;", "R", "Lkotlin/jvm/functions/Function1;", "getOnStickerFocusChanged", "()Lkotlin/jvm/functions/Function1;", "setOnStickerFocusChanged", "(Lkotlin/jvm/functions/Function1;)V", "onStickerFocusChanged", ExifInterface.LONGITUDE_WEST, "getOnStickerDeleted", "setOnStickerDeleted", "onStickerDeleted", "d0", "b", "d", "IconHit", "OpMode", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOStickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OStickerView.kt\ncom/heytap/health/watch/watchface/business/view/OStickerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,874:1\n1#2:875\n1563#3:876\n1634#3,3:877\n1869#3,2:880\n2423#3,14:882\n2746#3,3:896\n*S KotlinDebug\n*F\n+ 1 OStickerView.kt\ncom/heytap/health/watch/watchface/business/view/OStickerView\n*L\n415#1:876\n415#1:877,3\n544#1:880,2\n821#1:882,14\n855#1:896,3\n*E\n"})
/* loaded from: classes2.dex */
public final class OStickerView extends View {
    public static final int e0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public IconHit pressedIcon;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Matrix savedMatrix;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final PointF gesturePivot;

    /* renamed from: D, reason: from kotlin metadata */
    public float gestureInitialAngle;

    /* renamed from: E, reason: from kotlin metadata */
    public float gestureInitialDist;

    /* renamed from: F, reason: from kotlin metadata */
    public float savedAbsoluteScale;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public Path boundaryPath;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final RectF boundaryBounds;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Region boundaryRegion;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Region boundaryRegionClip;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Path localClipPath;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean showFocusedOnly;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public Function1<? super d, Unit> onStickerFocusChanged;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public Function1<? super d, Unit> onStickerDeleted;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Config config;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy deleteIcon;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy rotateIcon;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy scaleIcon;

    /* renamed from: m, reason: from kotlin metadata */
    public final float density;

    /* renamed from: n, reason: from kotlin metadata */
    public final float touchSlopPx;

    /* renamed from: o, reason: from kotlin metadata */
    public final float iconHitRadiusPx;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy strictIconHitRadiusPx;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Paint borderPaint;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Paint borderShadowPaint;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<d> stickers;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public d focusedSticker;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public OpMode opMode;

    /* renamed from: v, reason: from kotlin metadata */
    public float downX;

    /* renamed from: w, reason: from kotlin metadata */
    public float downY;

    /* renamed from: x, reason: from kotlin metadata */
    public float lastX;

    /* renamed from: y, reason: from kotlin metadata */
    public float lastY;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isClickEvent;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", "", "<init>", "(Ljava/lang/String;I)V", "DELETE", "ROTATE", DeviceTypes.SCALE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IconHit {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IconHit[] $VALUES;
        public static final IconHit DELETE = new IconHit("DELETE", 0);
        public static final IconHit ROTATE = new IconHit("ROTATE", 1);
        public static final IconHit SCALE = new IconHit(DeviceTypes.SCALE, 2);

        private static final /* synthetic */ IconHit[] $values() {
            return new IconHit[]{DELETE, ROTATE, SCALE};
        }

        static {
            IconHit[] iconHitArr$values = $values();
            $VALUES = iconHitArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(iconHitArr$values);
        }

        private IconHit(String str, int i) {
        }

        @NotNull
        public static EnumEntries<IconHit> getEntries() {
            return $ENTRIES;
        }

        public static IconHit valueOf(String str) {
            return (IconHit) Enum.valueOf(IconHit.class, str);
        }

        public static IconHit[] values() {
            return (IconHit[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView$OpMode;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "TRANSLATE", "ROTATE", DeviceTypes.SCALE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OpMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OpMode[] $VALUES;
        public static final OpMode NONE = new OpMode("NONE", 0);
        public static final OpMode TRANSLATE = new OpMode("TRANSLATE", 1);
        public static final OpMode ROTATE = new OpMode("ROTATE", 2);
        public static final OpMode SCALE = new OpMode(DeviceTypes.SCALE, 3);

        private static final /* synthetic */ OpMode[] $values() {
            return new OpMode[]{NONE, TRANSLATE, ROTATE, SCALE};
        }

        static {
            OpMode[] opModeArr$values = $values();
            $VALUES = opModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(opModeArr$values);
        }

        private OpMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<OpMode> getEntries() {
            return $ENTRIES;
        }

        public static OpMode valueOf(String str) {
            return (OpMode) Enum.valueOf(OpMode.class, str);
        }

        public static OpMode[] values() {
            return (OpMode[]) $VALUES.clone();
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;", "", "", "borderStrokeWidthDp", "borderPaddingDp", "baseStickerLongEdgePx", "minScale", "maxScale", "cascadeOffsetDp", "<init>", "(FFFFFF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFFFF)Lcom/heytap/health/watch/watchface/business/view/OStickerView$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", UserInfo.SEX_FEMALE, "e", "()F", "b", "d", "c", CmcdData.STREAMING_FORMAT_HLS, "g", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.view.OStickerView$b, reason: from toString */
    public static final /* data */ class Config {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float borderStrokeWidthDp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float borderPaddingDp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float baseStickerLongEdgePx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float minScale;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float maxScale;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float cascadeOffsetDp;

        public Config() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
        }

        public static /* synthetic */ Config b(Config config, float f, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
            if ((i & 1) != 0) {
                f = config.borderStrokeWidthDp;
            }
            if ((i & 2) != 0) {
                f2 = config.borderPaddingDp;
            }
            if ((i & 4) != 0) {
                f3 = config.baseStickerLongEdgePx;
            }
            if ((i & 8) != 0) {
                f4 = config.minScale;
            }
            if ((i & 16) != 0) {
                f5 = config.maxScale;
            }
            if ((i & 32) != 0) {
                f6 = config.cascadeOffsetDp;
            }
            float f7 = f5;
            float f8 = f6;
            return config.a(f, f2, f3, f4, f7, f8);
        }

        @NotNull
        public final Config a(float borderStrokeWidthDp, float borderPaddingDp, float baseStickerLongEdgePx, float minScale, float maxScale, float cascadeOffsetDp) {
            return new Config(borderStrokeWidthDp, borderPaddingDp, baseStickerLongEdgePx, minScale, maxScale, cascadeOffsetDp);
        }

        /* renamed from: c, reason: from getter */
        public final float getBaseStickerLongEdgePx() {
            return this.baseStickerLongEdgePx;
        }

        /* renamed from: d, reason: from getter */
        public final float getBorderPaddingDp() {
            return this.borderPaddingDp;
        }

        /* renamed from: e, reason: from getter */
        public final float getBorderStrokeWidthDp() {
            return this.borderStrokeWidthDp;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Float.compare(this.borderStrokeWidthDp, config.borderStrokeWidthDp) == 0 && Float.compare(this.borderPaddingDp, config.borderPaddingDp) == 0 && Float.compare(this.baseStickerLongEdgePx, config.baseStickerLongEdgePx) == 0 && Float.compare(this.minScale, config.minScale) == 0 && Float.compare(this.maxScale, config.maxScale) == 0 && Float.compare(this.cascadeOffsetDp, config.cascadeOffsetDp) == 0;
        }

        /* renamed from: f, reason: from getter */
        public final float getCascadeOffsetDp() {
            return this.cascadeOffsetDp;
        }

        /* renamed from: g, reason: from getter */
        public final float getMaxScale() {
            return this.maxScale;
        }

        /* renamed from: h, reason: from getter */
        public final float getMinScale() {
            return this.minScale;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.borderStrokeWidthDp) * 31) + Float.hashCode(this.borderPaddingDp)) * 31) + Float.hashCode(this.baseStickerLongEdgePx)) * 31) + Float.hashCode(this.minScale)) * 31) + Float.hashCode(this.maxScale)) * 31) + Float.hashCode(this.cascadeOffsetDp);
        }

        @NotNull
        public String toString() {
            return "Config(borderStrokeWidthDp=" + this.borderStrokeWidthDp + ", borderPaddingDp=" + this.borderPaddingDp + ", baseStickerLongEdgePx=" + this.baseStickerLongEdgePx + ", minScale=" + this.minScale + ", maxScale=" + this.maxScale + ", cascadeOffsetDp=" + this.cascadeOffsetDp + ")";
        }

        public Config(float f, float f2, float f3, float f4, float f5, float f6) {
            this.borderStrokeWidthDp = f;
            this.borderPaddingDp = f2;
            this.baseStickerLongEdgePx = f3;
            this.minScale = f4;
            this.maxScale = f5;
            this.cascadeOffsetDp = f6;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Config(float f, float f2, float f3, float f4, float f5, float f6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            f = (i & 1) != 0 ? 1.0f : f;
            f2 = (i & 2) != 0 ? 4.0f : f2;
            f3 = (i & 4) != 0 ? 90.0f : f3;
            this(f, f2, f3, (i & 8) != 0 ? 54.0f / f3 : f4, (i & 16) != 0 ? 256.0f / f3 : f5, (i & 32) != 0 ? 16.0f : f6);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView$c;", "", "Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", "icon", "", "distance", "<init>", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", "b", "()Lcom/heytap/health/watch/watchface/business/view/OStickerView$IconHit;", UserInfo.SEX_FEMALE, "()F", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.view.OStickerView$c, reason: from toString */
    public static final /* data */ class IconHitResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconHit icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float distance;

        public IconHitResult(@NotNull IconHit icon, float f) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            this.distance = f;
        }

        /* renamed from: a, reason: from getter */
        public final float getDistance() {
            return this.distance;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final IconHit getIcon() {
            return this.icon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IconHitResult)) {
                return false;
            }
            IconHitResult iconHitResult = (IconHitResult) other;
            return this.icon == iconHitResult.icon && Float.compare(this.distance, iconHitResult.distance) == 0;
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + Float.hashCode(this.distance);
        }

        @NotNull
        public String toString() {
            return "IconHitResult(icon=" + this.icon + ", distance=" + this.distance + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u0014\u00101\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0014\u00102\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u000e¨\u00063"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/OStickerView$d;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "id", "path", "<init>", "(Lcom/heytap/health/watch/watchface/business/view/OStickerView;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/PointF;", "f", "()Landroid/graphics/PointF;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()F", "b", "cx", "cy", "scale", "", "j", "(FFF)V", "lx", "ly", CmcdData.STREAM_TYPE_LIVE, "(FF)Landroid/graphics/PointF;", "Landroid/graphics/Bitmap;", "c", "()Landroid/graphics/Bitmap;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Matrix;", "d", "Landroid/graphics/Matrix;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/graphics/Matrix;", "matrix", "", "e", "Z", "k", "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "(Z)V", "isAtDefaultPosition", UserInfo.SEX_FEMALE, "baseScale", "bmpW", "bmpH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String path;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Matrix matrix;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean isAtDefaultPosition;

        /* renamed from: f, reason: from kotlin metadata */
        public final float baseScale;
        public final /* synthetic */ OStickerView g;

        public d(@NotNull OStickerView oStickerView, @NotNull Bitmap bitmap, @NotNull String id, String path) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(path, "path");
            this.g = oStickerView;
            this.bitmap = bitmap;
            this.id = id;
            this.path = path;
            this.matrix = new Matrix();
            this.isAtDefaultPosition = true;
            this.baseScale = RangesKt.coerceAtLeast(oStickerView.getConfig().getBaseStickerLongEdgePx(), 1.0f) / RangesKt.coerceAtLeast(Math.max(e(), d()), 1.0f);
        }

        public final float a() {
            this.matrix.getValues(new float[9]);
            return (float) Math.hypot(r0[0], r0[3]);
        }

        public final float b() {
            return a() / this.baseScale;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final float d() {
            return this.bitmap.getHeight();
        }

        public final float e() {
            return this.bitmap.getWidth();
        }

        @NotNull
        public final PointF f() {
            return l(e() / 2.0f, d() / 2.0f);
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final Matrix getMatrix() {
            return this.matrix;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final void j(float cx2, float cy, float scale) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(scale, 0.0f) * this.baseScale;
            this.matrix.reset();
            this.matrix.postScale(fCoerceAtLeast, fCoerceAtLeast);
            this.matrix.postTranslate(cx2 - ((e() * fCoerceAtLeast) / 2.0f), cy - ((d() * fCoerceAtLeast) / 2.0f));
        }

        /* renamed from: k, reason: from getter */
        public final boolean getIsAtDefaultPosition() {
            return this.isAtDefaultPosition;
        }

        public final PointF l(float lx, float ly) {
            float[] fArr = {lx, ly};
            this.matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }

        public final void m(boolean z) {
            this.isAtDefaultPosition = z;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IconHit.values().length];
            try {
                iArr[IconHit.ROTATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IconHit.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IconHit.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OpMode.values().length];
            try {
                iArr2[OpMode.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OpMode.ROTATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OpMode.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OpMode.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OStickerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Drawable C(Context context) {
        return ContextCompat.getDrawable(context, R$drawable.watch_face_ic_sticker_rotate);
    }

    public static final Drawable F(Context context) {
        return ContextCompat.getDrawable(context, R$drawable.watch_face_ic_sticker_scale);
    }

    public static final float H(OStickerView oStickerView) {
        Float fValueOf;
        Iterator it = CollectionsKt.listOfNotNull((Object[]) new Drawable[]{oStickerView.getDeleteIcon(), oStickerView.getRotateIcon(), oStickerView.getScaleIcon()}).iterator();
        if (it.hasNext()) {
            Drawable drawable = (Drawable) it.next();
            float fMax = Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()) / 2.0f;
            while (it.hasNext()) {
                Drawable drawable2 = (Drawable) it.next();
                fMax = Math.max(fMax, Math.max(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight()) / 2.0f);
            }
            fValueOf = Float.valueOf(fMax);
        } else {
            fValueOf = null;
        }
        return Math.max(fValueOf != null ? fValueOf.floatValue() : oStickerView.density * 12.0f, oStickerView.density * 12.0f);
    }

    public static final void g(OStickerView oStickerView, StickerSnapshot stickerSnapshot) {
        oStickerView.f(stickerSnapshot);
    }

    private final Drawable getDeleteIcon() {
        return (Drawable) this.deleteIcon.getValue();
    }

    private final Drawable getRotateIcon() {
        return (Drawable) this.rotateIcon.getValue();
    }

    private final Drawable getScaleIcon() {
        return (Drawable) this.scaleIcon.getValue();
    }

    private final float getStrictIconHitRadiusPx() {
        return ((Number) this.strictIconHitRadiusPx.getValue()).floatValue();
    }

    public static final Drawable m(Context context) {
        return ContextCompat.getDrawable(context, R$drawable.watch_face_ic_sticker_delete);
    }

    private final void setFocus(d sticker) {
        if (sticker != null && this.stickers.remove(sticker)) {
            this.stickers.add(sticker);
        }
        this.focusedSticker = sticker;
        Function1<? super d, Unit> function1 = this.onStickerFocusChanged;
        if (function1 != null) {
            function1.invoke(sticker);
        }
        invalidate();
    }

    public final void A(d sticker) {
        Function1<? super d, Unit> function1 = this.onStickerDeleted;
        if (function1 != null) {
            function1.invoke(sticker);
        }
        this.stickers.remove(sticker);
        y(sticker.getBitmap());
        setFocus(null);
        invalidate();
    }

    public final void B(@NotNull List<StickerSnapshot> snapshots) {
        Intrinsics.checkNotNullParameter(snapshots, "snapshots");
        z(this.stickers);
        this.stickers.clear();
        RectF rectFH = h();
        for (StickerSnapshot stickerSnapshot : snapshots) {
            Bitmap bitmapL = l(stickerSnapshot.getBitmap());
            if (bitmapL != null) {
                d dVar = new d(this, bitmapL, stickerSnapshot.getId(), stickerSnapshot.getPath());
                float centerX = stickerSnapshot.getCenterX() + rectFH.left;
                float centerY = stickerSnapshot.getCenterY() + rectFH.top;
                dVar.j(centerX, centerY, stickerSnapshot.getScale());
                if (stickerSnapshot.getRotation() != 0.0f) {
                    dVar.getMatrix().postRotate(stickerSnapshot.getRotation(), centerX, centerY);
                }
                dVar.m(false);
                this.stickers.add(dVar);
            }
        }
        setFocus(null);
        invalidate();
    }

    @Nullable
    public final Bitmap D() {
        if (this.stickers.isEmpty()) {
            return null;
        }
        RectF rectFH = h();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast((int) rectFH.width(), 1), RangesKt.coerceAtLeast((int) rectFH.height(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        q(this.localClipPath);
        canvas.clipPath(this.localClipPath);
        for (d dVar : this.stickers) {
            if (!dVar.getBitmap().isRecycled()) {
                Matrix matrix = new Matrix(dVar.getMatrix());
                matrix.postTranslate(-rectFH.left, -rectFH.top);
                canvas.drawBitmap(dVar.getBitmap(), matrix, null);
            }
        }
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap E() {
        if (this.stickers.isEmpty()) {
            return null;
        }
        RectF rectFH = h();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast((int) rectFH.width(), 1), RangesKt.coerceAtLeast((int) rectFH.height(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        q(this.localClipPath);
        canvas.clipPath(this.localClipPath);
        for (d dVar : this.stickers) {
            if (!Intrinsics.areEqual(dVar, this.focusedSticker) && !dVar.getBitmap().isRecycled()) {
                Matrix matrix = new Matrix(dVar.getMatrix());
                matrix.postTranslate(-rectFH.left, -rectFH.top);
                canvas.drawBitmap(dVar.getBitmap(), matrix, null);
            }
        }
        return bitmapCreateBitmap;
    }

    public final boolean G(d sticker, PointF point) {
        PointF pointFF = sticker.f();
        return ((float) Math.hypot((double) (pointFF.x - point.x), (double) (pointFF.y - point.y))) < 4.0f;
    }

    public final void f(@NotNull final StickerSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (getWidth() == 0 || getHeight() == 0) {
            post(new Runnable() { // from class: com.oplus.aiunit.vision.u5d
                @Override // java.lang.Runnable
                public final void run() {
                    OStickerView.g(this.i, snapshot);
                }
            });
            return;
        }
        Bitmap bitmapL = l(snapshot.getBitmap());
        if (bitmapL == null) {
            return;
        }
        d dVar = new d(this, bitmapL, snapshot.getId(), snapshot.getPath());
        if (snapshot.getCenterX() == -1.0f || snapshot.getCenterY() == -1.0f) {
            PointF pointFJ = j();
            dVar.j(pointFJ.x, pointFJ.y, snapshot.getScale());
        } else {
            RectF rectFH = h();
            dVar.j(snapshot.getCenterX() + rectFH.left, snapshot.getCenterY() + rectFH.top, snapshot.getScale());
        }
        if (snapshot.getRotation() != 0.0f) {
            PointF pointFF = dVar.f();
            dVar.getMatrix().postRotate(snapshot.getRotation(), pointFF.x, pointFF.y);
        }
        this.stickers.add(dVar);
        this.focusedSticker = dVar;
        invalidate();
        Function1<? super d, Unit> function1 = this.onStickerFocusChanged;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    @Nullable
    public final Path getBoundaryPath() {
        return this.boundaryPath;
    }

    @NotNull
    public final Config getConfig() {
        return this.config;
    }

    @Nullable
    public final Function1<d, Unit> getOnStickerDeleted() {
        return this.onStickerDeleted;
    }

    @Nullable
    public final Function1<d, Unit> getOnStickerFocusChanged() {
        return this.onStickerFocusChanged;
    }

    @Nullable
    /* renamed from: getSelectedSticker, reason: from getter */
    public final d getFocusedSticker() {
        return this.focusedSticker;
    }

    public final boolean getShowFocusedOnly() {
        return this.showFocusedOnly;
    }

    public final RectF h() {
        return (this.boundaryPath == null || this.boundaryBounds.isEmpty()) ? new RectF(0.0f, 0.0f, getWidth(), getHeight()) : this.boundaryBounds;
    }

    @NotNull
    public final List<StickerSnapshot> i() {
        RectF rectFH = h();
        List<d> list = this.stickers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (d dVar : list) {
            PointF pointFF = dVar.f();
            dVar.getMatrix().getValues(new float[9]);
            arrayList.add(new StickerSnapshot(dVar.getId(), dVar.getPath(), dVar.getBitmap(), dVar.b(), (float) Math.toDegrees(Math.atan2(r4[3], r4[0])), pointFF.x - rectFH.left, pointFF.y - rectFH.top));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF j() {
        PointF pointF = new PointF(getWidth() / 2.0f, getHeight() / 2.0f);
        d dVar = (d) CollectionsKt.lastOrNull((List) this.stickers);
        if (dVar != null && dVar.getIsAtDefaultPosition()) {
            float cascadeOffsetDp = this.config.getCascadeOffsetDp() * this.density;
            int i = 1;
            while (i < 7) {
                float f = i * cascadeOffsetDp;
                PointF pointF2 = new PointF(pointF.x + f, pointF.y + f);
                if (pointF2.x > getWidth() || pointF2.y > getHeight()) {
                    break;
                }
                List<d> list = this.stickers;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return pointF2;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (G((d) it.next(), pointF2)) {
                        break;
                    }
                }
                return pointF2;
            }
        }
        return pointF;
    }

    public final boolean k(float x, float y) {
        return this.boundaryPath != null ? this.boundaryRegion.contains((int) x, (int) y) : h().contains(x, y);
    }

    public final Bitmap l(Bitmap source) {
        if (source.isRecycled()) {
            return null;
        }
        Bitmap.Config config = source.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return source.copy(config, false);
    }

    public final void n(Canvas canvas, d sticker) {
        float borderPaddingDp = this.config.getBorderPaddingDp() * this.density;
        float borderStrokeWidthDp = this.config.getBorderStrokeWidthDp() * this.density;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(sticker.a(), 0.001f);
        float f = borderPaddingDp / fCoerceAtLeast;
        float f2 = borderStrokeWidthDp / fCoerceAtLeast;
        float f3 = (this.density * 0.0f) / fCoerceAtLeast;
        canvas.save();
        canvas.concat(sticker.getMatrix());
        float f4 = -f;
        RectF rectF = new RectF(f4, f4, sticker.e() + f, sticker.d() + f);
        this.borderShadowPaint.setStrokeWidth((this.density / fCoerceAtLeast) + f2);
        canvas.drawRoundRect(rectF, f3, f3, this.borderShadowPaint);
        this.borderPaint.setStrokeWidth(f2);
        canvas.drawRoundRect(rectF, f3, f3, this.borderPaint);
        canvas.restore();
        float[] fArr = {f4, f4, sticker.e() + f, f4, sticker.e() + f, sticker.d() + f};
        sticker.getMatrix().mapPoints(fArr);
        p(canvas, getDeleteIcon(), fArr[0], fArr[1]);
        p(canvas, getRotateIcon(), fArr[2], fArr[3]);
        p(canvas, getScaleIcon(), fArr[4], fArr[5]);
    }

    public final Path o() {
        Path path = this.boundaryPath;
        if (path != null) {
            return path;
        }
        this.localClipPath.reset();
        this.localClipPath.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
        return this.localClipPath;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.clipPath(o());
        for (d dVar : this.stickers) {
            if (!this.showFocusedOnly || dVar == this.focusedSticker) {
                if (!dVar.getBitmap().isRecycled() && dVar != this.focusedSticker) {
                    canvas.drawBitmap(dVar.getBitmap(), dVar.getMatrix(), null);
                }
            }
        }
        canvas.restore();
        d dVar2 = this.focusedSticker;
        if (dVar2 != null) {
            if (dVar2.getBitmap().isRecycled()) {
                dVar2 = null;
            }
            if (dVar2 != null) {
                canvas.drawBitmap(dVar2.getBitmap(), dVar2.getMatrix(), null);
                n(canvas, dVar2);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            return t(event.getX(), event.getY());
        }
        if (actionMasked == 1) {
            v();
            return true;
        }
        if (actionMasked == 2) {
            u(event.getX(), event.getY());
            return true;
        }
        if (actionMasked != 3) {
            return false;
        }
        s();
        return true;
    }

    public final void p(Canvas canvas, Drawable icon, float cx2, float cy) {
        if (icon == null) {
            return;
        }
        float intrinsicWidth = icon.getIntrinsicWidth() / 2;
        float intrinsicHeight = icon.getIntrinsicHeight() / 2;
        icon.setBounds((int) (cx2 - intrinsicWidth), (int) (cy - intrinsicHeight), (int) (cx2 + intrinsicWidth), (int) (cy + intrinsicHeight));
        icon.draw(canvas);
    }

    public final void q(Path out) {
        Path path = this.boundaryPath;
        RectF rectFH = h();
        if (path != null) {
            out.set(path);
            out.offset(-rectFH.left, -rectFH.top);
        } else {
            out.reset();
            out.addRect(0.0f, 0.0f, rectFH.width(), rectFH.height(), Path.Direction.CW);
        }
    }

    public final boolean r() {
        if (this.focusedSticker == null) {
            return false;
        }
        setFocus(null);
        return true;
    }

    public final void s() {
        Function1<? super d, Unit> function1;
        OpMode opMode = this.opMode;
        OpMode opMode2 = OpMode.NONE;
        boolean z = opMode != opMode2;
        this.opMode = opMode2;
        this.pressedIcon = null;
        invalidate();
        if (!z || (function1 = this.onStickerFocusChanged) == null) {
            return;
        }
        function1.invoke(null);
    }

    public final void setBoundaryPath(@Nullable Path path) {
        Path path2 = path != null ? new Path(path) : null;
        this.boundaryPath = path2;
        if (path2 == null) {
            this.boundaryBounds.setEmpty();
            this.boundaryRegion.setEmpty();
        } else {
            path2.computeBounds(this.boundaryBounds, true);
            Region region = this.boundaryRegionClip;
            RectF rectF = this.boundaryBounds;
            region.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.boundaryRegion.setPath(path2, this.boundaryRegionClip);
        }
        invalidate();
    }

    public final void setConfig(@NotNull Config value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.config = value;
        invalidate();
    }

    public final void setOnStickerDeleted(@Nullable Function1<? super d, Unit> function1) {
        this.onStickerDeleted = function1;
    }

    public final void setOnStickerFocusChanged(@Nullable Function1<? super d, Unit> function1) {
        this.onStickerFocusChanged = function1;
    }

    public final void setShowFocusedOnly(boolean z) {
        this.showFocusedOnly = z;
        invalidate();
    }

    public final boolean t(float x, float y) {
        IconHitResult iconHitResultX;
        this.downX = x;
        this.downY = y;
        this.lastX = x;
        this.lastY = y;
        this.isClickEvent = true;
        this.opMode = OpMode.NONE;
        this.pressedIcon = null;
        d dVar = this.focusedSticker;
        if (dVar != null && (iconHitResultX = x(dVar, x, y, this.iconHitRadiusPx)) != null) {
            setFocus(dVar);
            if (!w(dVar, x, y) || iconHitResultX.getDistance() <= getStrictIconHitRadiusPx()) {
                this.pressedIcon = iconHitResultX.getIcon();
                int i = e.$EnumSwitchMapping$0[iconHitResultX.getIcon().ordinal()];
                if (i == 1) {
                    this.opMode = OpMode.ROTATE;
                    PointF pointFF = dVar.f();
                    PointF pointF = this.gesturePivot;
                    pointF.x = pointFF.x;
                    pointF.y = pointFF.y;
                    this.gestureInitialAngle = (float) Math.atan2(y - r1, x - r4);
                    this.savedMatrix.set(dVar.getMatrix());
                } else if (i == 2) {
                    this.opMode = OpMode.SCALE;
                    PointF pointFF2 = dVar.f();
                    PointF pointF2 = this.gesturePivot;
                    pointF2.x = pointFF2.x;
                    pointF2.y = pointFF2.y;
                    this.gestureInitialDist = (float) Math.hypot(x - r4, y - r1);
                    this.savedAbsoluteScale = dVar.b();
                    this.savedMatrix.set(dVar.getMatrix());
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                invalidate();
                return true;
            }
        }
        int size = this.stickers.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                d dVar2 = this.stickers.get(size);
                if (w(dVar2, x, y)) {
                    setFocus(dVar2);
                    this.opMode = OpMode.TRANSLATE;
                    invalidate();
                    return true;
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        if (this.focusedSticker == null) {
            return false;
        }
        this.focusedSticker = null;
        return true;
    }

    public final void u(float x, float y) {
        if (this.isClickEvent && ((float) Math.hypot(x - this.downX, y - this.downY)) > this.touchSlopPx) {
            this.isClickEvent = false;
            this.pressedIcon = null;
        }
        d dVar = this.focusedSticker;
        if (dVar == null) {
            this.lastX = x;
            this.lastY = y;
            return;
        }
        int i = e.$EnumSwitchMapping$1[this.opMode.ordinal()];
        if (i == 1) {
            PointF pointFF = dVar.f();
            float f = x - this.lastX;
            float f2 = y - this.lastY;
            float f3 = pointFF.x + f;
            float f4 = pointFF.y + f2;
            if (k(f3, f4)) {
                dVar.getMatrix().postTranslate(f, f2);
            } else if (k(f3, pointFF.y)) {
                dVar.getMatrix().postTranslate(f, 0.0f);
            } else if (k(pointFF.x, f4)) {
                dVar.getMatrix().postTranslate(0.0f, f2);
            }
            dVar.m(false);
            invalidate();
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!this.isClickEvent && this.gestureInitialDist > 0.0f) {
                PointF pointF = this.gesturePivot;
                float fCoerceIn = RangesKt.coerceIn(this.savedAbsoluteScale * (((float) Math.hypot(x - pointF.x, y - pointF.y)) / this.gestureInitialDist), this.config.getMinScale(), this.config.getMaxScale()) / this.savedAbsoluteScale;
                dVar.getMatrix().set(this.savedMatrix);
                Matrix matrix = dVar.getMatrix();
                PointF pointF2 = this.gesturePivot;
                matrix.postScale(fCoerceIn, fCoerceIn, pointF2.x, pointF2.y);
                PointF pointFF2 = dVar.f();
                if (k(pointFF2.x, pointFF2.y)) {
                    dVar.m(false);
                    invalidate();
                } else {
                    dVar.getMatrix().set(this.savedMatrix);
                }
            }
        } else if (!this.isClickEvent) {
            PointF pointF3 = this.gesturePivot;
            float degrees = (float) Math.toDegrees(((float) Math.atan2(y - pointF3.y, x - pointF3.x)) - this.gestureInitialAngle);
            dVar.getMatrix().set(this.savedMatrix);
            Matrix matrix2 = dVar.getMatrix();
            PointF pointF4 = this.gesturePivot;
            matrix2.postRotate(degrees, pointF4.x, pointF4.y);
            PointF pointFF3 = dVar.f();
            if (k(pointFF3.x, pointFF3.y)) {
                dVar.m(false);
                invalidate();
            } else {
                dVar.getMatrix().set(this.savedMatrix);
            }
        }
        this.lastX = x;
        this.lastY = y;
    }

    public final void v() {
        Function1<? super d, Unit> function1;
        d dVar;
        OpMode opMode = OpMode.NONE;
        if (this.isClickEvent && this.pressedIcon == IconHit.DELETE && (dVar = this.focusedSticker) != null) {
            A(dVar);
        }
        this.opMode = opMode;
        if (this.pressedIcon != IconHit.DELETE && (function1 = this.onStickerFocusChanged) != null) {
            function1.invoke(null);
        }
        this.pressedIcon = null;
        invalidate();
    }

    public final boolean w(d sticker, float x, float y) {
        Matrix matrix = new Matrix();
        if (!sticker.getMatrix().invert(matrix)) {
            return false;
        }
        float[] fArr = {x, y};
        matrix.mapPoints(fArr);
        float f = fArr[0];
        if (f >= 0.0f && f <= sticker.e()) {
            float f2 = fArr[1];
            if (f2 >= 0.0f && f2 <= sticker.d()) {
                return true;
            }
        }
        return false;
    }

    public final IconHitResult x(d sticker, float x, float y, float radius) {
        Object next;
        float borderPaddingDp = (this.config.getBorderPaddingDp() * this.density) / RangesKt.coerceAtLeast(sticker.a(), 0.001f);
        float f = -borderPaddingDp;
        sticker.getMatrix().mapPoints(new float[]{f, f, sticker.e() + borderPaddingDp, f, sticker.e() + borderPaddingDp, sticker.d() + borderPaddingDp});
        Iterator it = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(IconHit.DELETE, Float.valueOf((float) Math.hypot(x - r1[0], y - r1[1]))), TuplesKt.to(IconHit.ROTATE, Float.valueOf((float) Math.hypot(x - r1[2], y - r1[3]))), TuplesKt.to(IconHit.SCALE, Float.valueOf((float) Math.hypot(x - r1[4], y - r1[5])))}).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((Number) ((Pair) next).getSecond()).floatValue();
                do {
                    Object next2 = it.next();
                    float fFloatValue2 = ((Number) ((Pair) next2).getSecond()).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair = (Pair) next;
        if (pair != null && ((Number) pair.getSecond()).floatValue() <= radius) {
            return new IconHitResult((IconHit) pair.getFirst(), ((Number) pair.getSecond()).floatValue());
        }
        return null;
    }

    public final void y(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final void z(Iterable<d> items) {
        Iterator<d> it = items.iterator();
        while (it.hasNext()) {
            y(it.next().getBitmap());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OStickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OStickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OStickerView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.config = new Config(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
        this.deleteIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q5d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OStickerView.m(context);
            }
        });
        this.rotateIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r5d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OStickerView.C(context);
            }
        });
        this.scaleIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s5d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OStickerView.F(context);
            }
        });
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        this.touchSlopPx = ViewConfiguration.get(context).getScaledTouchSlop();
        this.iconHitRadiusPx = f * 24.0f;
        this.strictIconHitRadiusPx = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t5d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(OStickerView.H(this.i));
            }
        });
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.borderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(1275068416);
        paint2.setStrokeJoin(join);
        this.borderShadowPaint = paint2;
        this.stickers = new ArrayList();
        this.opMode = OpMode.NONE;
        this.isClickEvent = true;
        this.savedMatrix = new Matrix();
        this.gesturePivot = new PointF();
        this.savedAbsoluteScale = 1.0f;
        this.boundaryBounds = new RectF();
        this.boundaryRegion = new Region();
        this.boundaryRegionClip = new Region();
        this.localClipPath = new Path();
        this.showFocusedOnly = true;
    }
}
