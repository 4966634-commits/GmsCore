package com.heytap.sports.record.details.cards.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.sport.netresouces.INetResourcesDownloadService;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.sports.R$array;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nh2;
import com.oplus.aiunit.vision.ni7;
import com.oplus.aiunit.vision.ro3;
import com.oplus.aiunit.vision.sp3;
import com.oplus.aiunit.vision.wyk;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a½\u0001\u0010\u001e\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00132\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u00132\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\"\u0010#\u001a)\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b%\u0010&\u001a{\u0010'\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0003¢\u0006\u0004\b'\u0010(\u001a!\u0010*\u001a\u00020\u0017*\u00020)2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010,\u001a\u00020\u00172\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b,\u0010-\u001a9\u00101\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\nH\u0003¢\u0006\u0004\b3\u00104\u001a1\u00105\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0003¢\u0006\u0004\b5\u00106\u001a1\u00107\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0003¢\u0006\u0004\b7\u00106\u001a#\u00108\u001a\u00020\u0011*\u00020\u00112\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0003¢\u0006\u0004\b8\u00109\u001a\u001d\u0010;\u001a\u00020\u00172\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b;\u0010<\"\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?\"\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?\"\u0014\u0010D\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?\"\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G\"\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K\"\u0014\u0010N\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010?\"\u0014\u0010P\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010?\"\u0014\u0010R\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010?\"\u0014\u0010T\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010?\"\u0014\u0010V\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010?\"\u0014\u0010X\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010?\"\u0014\u0010Z\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010?\"\u0014\u0010\\\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010?\"\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_\"\u0014\u0010b\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_\"\u0014\u0010d\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010_\"\u0014\u0010f\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010_\"\u001a\u0010l\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bh\u0010i\u0012\u0004\bj\u0010k¨\u0006u²\u0006\u0014\u0010m\u001a\b\u0012\u0004\u0012\u00020\n0\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010o\u001a\u0004\u0018\u00010n8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\t8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010t\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "efficiencyPercent", "", "N0", "(I)F", "Landroid/content/Context;", "context", "", "isNightMode", "", "", "K0", "(Landroid/content/Context;Z)Ljava/util/List;", "isFold", "Landroidx/compose/runtime/MutableState;", "Lcom/oplus/aiunit/vision/u9k;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "autoFormatKc2Kj", "getKcalOrKjUnitString", "Lkotlin/Function0;", "", "onSportInfoClick", "onMainDataClick", "onSkiFieldClick", "showDivider", "summeryMoreState", "summeryItemOnClick", "q0", "(ZLandroidx/compose/runtime/MutableState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "U", "(ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "M", "(Lcom/oplus/aiunit/vision/u9k;Landroidx/compose/runtime/Composer;I)V", "jetProgress", "c0", "(FZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "h0", "(ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/BoxScope;", "w0", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "n0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "name", "iconUrl", "onClick", "j0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "l0", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "u0", "(Lcom/oplus/aiunit/vision/u9k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "f0", "O0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "framePaths", "C", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "HEAD_CARD_HORIZONTAL_MARGIN", "b", "HEAD_CARD_CORNER_RADIUS", "c", "HEAD_CARD_TOP_PADDING", "Lkotlin/text/Regex;", "d", "Lkotlin/text/Regex;", "FAT_MAX_FLAME_FRAME_INDEX", "Landroidx/compose/animation/core/CubicBezierEasing;", "e", "Landroidx/compose/animation/core/CubicBezierEasing;", "FlameJetEasing", "f", "USER_AVATAR_OUTER_SIZE", "g", "USER_AVATAR_IMAGE_SIZE", CmcdData.STREAMING_FORMAT_HLS, "USER_AVATAR_RING_INSET", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "USER_AVATAR_TO_CARD_END_PADDING", "j", "USER_INFO_NAME_TO_AVATAR_SPACING", "k", "USER_INFO_TEXT_LINE_SPACING", CmcdData.STREAM_TYPE_LIVE, "HEAD_CARD_DIVIDER_TOP_PADDING", CmcdData.OBJECT_TYPE_MANIFEST, "HEAD_CARD_DIVIDER_BOTTOM_EXTRA_PADDING", "Landroidx/compose/ui/unit/TextUnit;", "n", "J", "USER_INFO_NAME_TEXT_SIZE", "o", "USER_INFO_NAME_LINE_HEIGHT", TtmlNode.TAG_P, "USER_INFO_SECONDARY_TEXT_SIZE", "q", "USER_INFO_SECONDARY_LINE_HEIGHT", "Landroidx/compose/ui/text/TextStyle;", "r", "Landroidx/compose/ui/text/TextStyle;", "getUserInfoNoFontPaddingStyle$annotations", "()V", "UserInfoNoFontPaddingStyle", "loadedAnimResList", "Lcom/oplus/aiunit/vision/nh2;", "toolTips", "Landroid/graphics/Bitmap;", "bitmaps", "Landroidx/compose/ui/graphics/ImageBitmap;", "imageBitmaps", "frameIndex", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordHeaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 14 Color.kt\nandroidx/core/graphics/ColorKt\n+ 15 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 18 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1449:1\n608#2:1450\n73#3,7:1451\n80#3:1486\n73#3,7:1523\n80#3:1558\n84#3:1565\n84#3:1625\n73#3,7:1691\n80#3:1726\n74#3,6:1784\n80#3:1818\n73#3,7:1862\n80#3:1897\n84#3:1916\n84#3:1926\n74#3,6:2185\n80#3:2219\n84#3:2231\n84#3:2242\n74#3,6:2320\n80#3:2354\n84#3:2364\n74#3,6:2367\n80#3:2401\n84#3:2458\n73#3,7:2620\n80#3:2655\n84#3:2670\n73#3,7:2778\n80#3:2813\n84#3:2899\n78#4,11:1458\n78#4,11:1494\n78#4,11:1530\n91#4:1564\n78#4,11:1582\n91#4:1614\n91#4:1619\n91#4:1624\n78#4,11:1644\n91#4:1676\n78#4,11:1698\n78#4,11:1754\n78#4,11:1790\n78#4,11:1833\n78#4,11:1869\n91#4:1915\n91#4:1920\n91#4:1925\n91#4:1931\n78#4,11:1948\n78#4,11:2004\n91#4:2036\n78#4,11:2045\n78#4,11:2081\n91#4:2135\n91#4:2140\n91#4:2145\n78#4,11:2155\n78#4,11:2191\n91#4:2230\n91#4:2236\n91#4:2241\n78#4,11:2262\n91#4:2309\n78#4,11:2326\n91#4:2363\n78#4,11:2373\n78#4,11:2407\n91#4:2452\n91#4:2457\n78#4,11:2484\n91#4:2517\n78#4,11:2540\n91#4:2576\n78#4,11:2584\n78#4,11:2627\n91#4:2669\n91#4:2674\n78#4,11:2785\n91#4:2898\n78#4,11:2910\n91#4:2956\n456#5,8:1469\n464#5,3:1483\n456#5,8:1505\n464#5,3:1519\n456#5,8:1541\n464#5,3:1555\n467#5,3:1561\n456#5,8:1593\n464#5,3:1607\n467#5,3:1611\n467#5,3:1616\n467#5,3:1621\n456#5,8:1655\n464#5,3:1669\n467#5,3:1673\n456#5,8:1709\n464#5,3:1723\n456#5,8:1765\n464#5,3:1779\n456#5,8:1801\n464#5,3:1815\n456#5,8:1844\n464#5,3:1858\n456#5,8:1880\n464#5,3:1894\n467#5,3:1912\n467#5,3:1917\n467#5,3:1922\n467#5,3:1928\n456#5,8:1959\n464#5,3:1973\n456#5,8:2015\n464#5,3:2029\n467#5,3:2033\n456#5,8:2056\n464#5,3:2070\n456#5,8:2092\n464#5,3:2106\n467#5,3:2132\n467#5,3:2137\n467#5,3:2142\n456#5,8:2166\n464#5,3:2180\n456#5,8:2202\n464#5,3:2216\n467#5,3:2227\n467#5,3:2233\n467#5,3:2238\n456#5,8:2273\n464#5,3:2287\n467#5,3:2306\n456#5,8:2337\n464#5,3:2351\n467#5,3:2360\n456#5,8:2384\n464#5,3:2398\n456#5,8:2418\n464#5,3:2432\n467#5,3:2449\n467#5,3:2454\n456#5,8:2495\n464#5,3:2509\n467#5,3:2514\n456#5,8:2551\n464#5,3:2565\n467#5,3:2573\n456#5,8:2595\n464#5,3:2609\n456#5,8:2638\n464#5,3:2652\n467#5,3:2666\n467#5,3:2671\n456#5,8:2796\n464#5,3:2810\n467#5,3:2895\n456#5,8:2921\n464#5,3:2935\n467#5,3:2953\n3737#6,6:1477\n3737#6,6:1513\n3737#6,6:1549\n3737#6,6:1601\n3737#6,6:1663\n3737#6,6:1717\n3737#6,6:1773\n3737#6,6:1809\n3737#6,6:1852\n3737#6,6:1888\n3737#6,6:1967\n3737#6,6:2023\n3737#6,6:2064\n3737#6,6:2100\n3737#6,6:2174\n3737#6,6:2210\n3737#6,6:2281\n3737#6,6:2345\n3737#6,6:2392\n3737#6,6:2426\n3737#6,6:2503\n3737#6,6:2559\n3737#6,6:2603\n3737#6,6:2646\n3737#6,6:2804\n3737#6,6:2929\n154#7:1487\n154#7:1559\n154#7:1560\n154#7:1566\n154#7:1567\n154#7:1568\n154#7:1575\n154#7:1746\n154#7:1747\n154#7:1783\n154#7:1825\n154#7:1826\n154#7:1904\n154#7:1905\n154#7:1927\n154#7:1933\n154#7:1934\n154#7:1935\n154#7:1989\n154#7:1990\n174#7:1997\n154#7:1998\n154#7:2038\n154#7,11:2110\n154#7,11:2121\n154#7:2147\n154#7:2148\n154#7:2184\n154#7:2220\n154#7:2232\n154#7:2291\n154#7:2292\n154#7:2293\n154#7:2311\n154#7:2318\n154#7:2319\n154#7:2355\n154#7:2356\n154#7:2357\n154#7:2358\n164#7:2359\n154#7:2476\n154#7:2477\n154#7:2513\n154#7:2532\n154#7:2533\n154#7:2569\n154#7:2570\n154#7:2571\n154#7:2572\n154#7:2656\n154#7:2657\n154#7:2665\n154#7:2814\n154#7:2869\n154#7:2894\n154#7:2939\n154#7:2959\n154#7:2960\n154#7:2961\n154#7:2971\n154#7:2972\n154#7:2973\n154#7:2974\n154#7:2975\n154#7:2976\n154#7:2977\n154#7:2992\n154#7:2993\n154#7:2994\n154#7:2995\n154#7:2996\n154#7:2999\n154#7:3000\n154#7:3001\n154#7:3002\n154#7:3003\n87#8,6:1488\n93#8:1522\n97#8:1620\n87#8,6:2039\n93#8:2073\n86#8,7:2074\n93#8:2109\n97#8:2136\n97#8:2141\n86#8,7:2255\n93#8:2290\n97#8:2310\n87#8,6:2478\n93#8:2512\n97#8:2518\n87#8,6:2534\n93#8:2568\n97#8:2577\n87#8,6:2578\n93#8:2612\n97#8:2675\n86#8,7:2903\n93#8:2938\n97#8:2957\n1225#9,6:1569\n1225#9,6:1626\n1225#9,6:1632\n1225#9,6:1679\n1225#9,6:1685\n1225#9,6:1728\n1225#9,6:1734\n1225#9,6:1740\n1225#9,6:1819\n1225#9,6:1898\n1225#9,6:1906\n1225#9,6:1936\n1225#9,6:1977\n1225#9,6:1983\n1225#9,6:1991\n1225#9,6:2221\n1225#9,6:2243\n1225#9,6:2249\n1225#9,6:2294\n1225#9,6:2300\n1225#9,6:2312\n1225#9,6:2436\n1225#9,6:2443\n1225#9,3:2459\n1228#9,3:2467\n1225#9,6:2470\n1225#9,6:2519\n1225#9,6:2526\n1225#9,6:2676\n1225#9,6:2682\n1225#9,6:2688\n1225#9,6:2694\n1225#9,6:2700\n1225#9,6:2706\n1225#9,6:2712\n1225#9,6:2718\n1225#9,6:2724\n1225#9,6:2730\n1225#9,6:2736\n1225#9,6:2742\n1225#9,6:2748\n1225#9,6:2754\n1225#9,6:2760\n1225#9,6:2766\n1225#9,6:2772\n1225#9,6:2815\n1225#9,6:2821\n1225#9,6:2827\n1225#9,6:2833\n1225#9,6:2839\n1225#9,6:2845\n1225#9,6:2851\n1225#9,6:2857\n1225#9,6:2863\n1225#9,6:2870\n1225#9,6:2876\n1225#9,6:2882\n1225#9,6:2888\n68#10,6:1576\n74#10:1610\n78#10:1615\n68#10,6:1638\n74#10:1672\n78#10:1677\n68#10,6:1748\n74#10:1782\n68#10,6:1827\n74#10:1861\n78#10:1921\n78#10:1932\n68#10,6:1942\n74#10:1976\n69#10,5:1999\n74#10:2032\n78#10:2037\n78#10:2146\n68#10,6:2149\n74#10:2183\n78#10:2237\n69#10,5:2402\n74#10:2435\n78#10:2453\n77#11:1678\n77#11:1727\n77#11:2442\n77#11:2525\n58#12:2365\n51#12:2366\n58#12:2997\n75#12:2998\n11228#13:2462\n11563#13,2:2463\n11565#13:2466\n470#14:2465\n1099#15:2613\n928#15,6:2614\n1099#15:2658\n928#15,6:2659\n1099#15:2940\n928#15,6:2941\n928#15,6:2947\n81#16:2900\n107#16,2:2901\n81#16:2962\n107#16,2:2963\n81#16:2978\n107#16,2:2979\n81#16:2981\n107#16,2:2982\n81#16:2989\n107#16,2:2990\n246#17:2958\n246#17:2970\n64#18,5:2965\n64#18,5:2984\n*S KotlinDebug\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt\n*L\n166#1:1450\n370#1:1451,7\n370#1:1486\n372#1:1523,7\n372#1:1558\n372#1:1565\n370#1:1625\n486#1:1691,7\n486#1:1726\n526#1:1784,6\n526#1:1818\n548#1:1862,7\n548#1:1897\n548#1:1916\n526#1:1926\n783#1:2185,6\n783#1:2219\n783#1:2231\n486#1:2242\n918#1:2320,6\n918#1:2354\n918#1:2364\n1005#1:2367,6\n1005#1:2401\n1005#1:2458\n1268#1:2620,7\n1268#1:2655\n1268#1:2670\n1418#1:2778,7\n1418#1:2813\n1418#1:2899\n370#1:1458,11\n371#1:1494,11\n372#1:1530,11\n372#1:1564\n387#1:1582,11\n387#1:1614\n371#1:1619\n370#1:1624\n429#1:1644,11\n429#1:1676\n486#1:1698,11\n519#1:1754,11\n526#1:1790,11\n547#1:1833,11\n548#1:1869,11\n548#1:1915\n547#1:1920\n526#1:1925\n519#1:1931\n665#1:1948,11\n721#1:2004,11\n721#1:2036\n730#1:2045,11\n737#1:2081,11\n737#1:2135\n730#1:2140\n665#1:2145\n776#1:2155,11\n783#1:2191,11\n783#1:2230\n776#1:2236\n486#1:2241\n823#1:2262,11\n823#1:2309\n918#1:2326,11\n918#1:2363\n1005#1:2373,11\n1013#1:2407,11\n1013#1:2452\n1005#1:2457\n1160#1:2484,11\n1160#1:2517\n1214#1:2540,11\n1214#1:2576\n1254#1:2584,11\n1268#1:2627,11\n1268#1:2669\n1254#1:2674\n1418#1:2785,11\n1418#1:2898\n574#1:2910,11\n574#1:2956\n370#1:1469,8\n370#1:1483,3\n371#1:1505,8\n371#1:1519,3\n372#1:1541,8\n372#1:1555,3\n372#1:1561,3\n387#1:1593,8\n387#1:1607,3\n387#1:1611,3\n371#1:1616,3\n370#1:1621,3\n429#1:1655,8\n429#1:1669,3\n429#1:1673,3\n486#1:1709,8\n486#1:1723,3\n519#1:1765,8\n519#1:1779,3\n526#1:1801,8\n526#1:1815,3\n547#1:1844,8\n547#1:1858,3\n548#1:1880,8\n548#1:1894,3\n548#1:1912,3\n547#1:1917,3\n526#1:1922,3\n519#1:1928,3\n665#1:1959,8\n665#1:1973,3\n721#1:2015,8\n721#1:2029,3\n721#1:2033,3\n730#1:2056,8\n730#1:2070,3\n737#1:2092,8\n737#1:2106,3\n737#1:2132,3\n730#1:2137,3\n665#1:2142,3\n776#1:2166,8\n776#1:2180,3\n783#1:2202,8\n783#1:2216,3\n783#1:2227,3\n776#1:2233,3\n486#1:2238,3\n823#1:2273,8\n823#1:2287,3\n823#1:2306,3\n918#1:2337,8\n918#1:2351,3\n918#1:2360,3\n1005#1:2384,8\n1005#1:2398,3\n1013#1:2418,8\n1013#1:2432,3\n1013#1:2449,3\n1005#1:2454,3\n1160#1:2495,8\n1160#1:2509,3\n1160#1:2514,3\n1214#1:2551,8\n1214#1:2565,3\n1214#1:2573,3\n1254#1:2595,8\n1254#1:2609,3\n1268#1:2638,8\n1268#1:2652,3\n1268#1:2666,3\n1254#1:2671,3\n1418#1:2796,8\n1418#1:2810,3\n1418#1:2895,3\n574#1:2921,8\n574#1:2935,3\n574#1:2953,3\n370#1:1477,6\n371#1:1513,6\n372#1:1549,6\n387#1:1601,6\n429#1:1663,6\n486#1:1717,6\n519#1:1773,6\n526#1:1809,6\n547#1:1852,6\n548#1:1888,6\n665#1:1967,6\n721#1:2023,6\n730#1:2064,6\n737#1:2100,6\n776#1:2174,6\n783#1:2210,6\n823#1:2281,6\n918#1:2345,6\n1005#1:2392,6\n1013#1:2426,6\n1160#1:2503,6\n1214#1:2559,6\n1254#1:2603,6\n1268#1:2646,6\n1418#1:2804,6\n574#1:2929,6\n371#1:1487\n377#1:1559\n381#1:1560\n386#1:1566\n390#1:1567\n391#1:1568\n401#1:1575\n521#1:1746\n523#1:1747\n526#1:1783\n543#1:1825\n547#1:1826\n569#1:1904\n570#1:1905\n660#1:1927\n668#1:1933\n669#1:1934\n670#1:1935\n690#1:1989\n691#1:1990\n724#1:1997\n725#1:1998\n734#1:2038\n751#1:2110,11\n760#1:2121,11\n778#1:2147\n780#1:2148\n784#1:2184\n787#1:2220\n801#1:2232\n831#1:2291\n852#1:2292\n853#1:2293\n871#1:2311\n920#1:2318\n926#1:2319\n948#1:2355\n965#1:2356\n973#1:2357\n974#1:2358\n986#1:2359\n1162#1:2476\n1163#1:2477\n1174#1:2513\n1199#1:2532\n1204#1:2533\n1222#1:2569\n1229#1:2570\n1230#1:2571\n1240#1:2572\n1274#1:2656\n1275#1:2657\n1289#1:2665\n1419#1:2814\n1436#1:2869\n1446#1:2894\n579#1:2939\n697#1:2959\n698#1:2960\n699#1:2961\n891#1:2971\n896#1:2972\n897#1:2973\n898#1:2974\n1108#1:2975\n1109#1:2976\n1110#1:2977\n107#1:2992\n110#1:2993\n117#1:2994\n183#1:2995\n186#1:2996\n196#1:2999\n202#1:3000\n208#1:3001\n214#1:3002\n220#1:3003\n371#1:1488,6\n371#1:1522\n371#1:1620\n730#1:2039,6\n730#1:2073\n737#1:2074,7\n737#1:2109\n737#1:2136\n730#1:2141\n823#1:2255,7\n823#1:2290\n823#1:2310\n1160#1:2478,6\n1160#1:2512\n1160#1:2518\n1214#1:2534,6\n1214#1:2568\n1214#1:2577\n1254#1:2578,6\n1254#1:2612\n1254#1:2675\n574#1:2903,7\n574#1:2938\n574#1:2957\n396#1:1569,6\n420#1:1626,6\n421#1:1632,6\n475#1:1679,6\n476#1:1685,6\n489#1:1728,6\n491#1:1734,6\n493#1:1740,6\n527#1:1819,6\n549#1:1898,6\n572#1:1906,6\n672#1:1936,6\n675#1:1977,6\n676#1:1983,6\n694#1:1991,6\n788#1:2221,6\n816#1:2243,6\n817#1:2249,6\n834#1:2294,6\n840#1:2300,6\n873#1:2312,6\n1020#1:2436,6\n1023#1:2443,6\n1101#1:2459,3\n1101#1:2467,3\n1104#1:2470,6\n1181#1:2519,6\n1183#1:2526,6\n1302#1:2676,6\n1311#1:2682,6\n1312#1:2688,6\n1313#1:2694,6\n1325#1:2700,6\n1342#1:2706,6\n1343#1:2712,6\n1364#1:2718,6\n1367#1:2724,6\n1368#1:2730,6\n1373#1:2736,6\n1378#1:2742,6\n1379#1:2748,6\n1381#1:2754,6\n1385#1:2760,6\n1389#1:2766,6\n1413#1:2772,6\n1421#1:2815,6\n1422#1:2821,6\n1423#1:2827,6\n1424#1:2833,6\n1432#1:2839,6\n1429#1:2845,6\n1430#1:2851,6\n1434#1:2857,6\n1433#1:2863,6\n1440#1:2870,6\n1441#1:2876,6\n1443#1:2882,6\n1444#1:2888,6\n387#1:1576,6\n387#1:1610\n387#1:1615\n429#1:1638,6\n429#1:1672\n429#1:1677\n519#1:1748,6\n519#1:1782\n547#1:1827,6\n547#1:1861\n547#1:1921\n519#1:1932\n665#1:1942,6\n665#1:1976\n721#1:1999,5\n721#1:2032\n721#1:2037\n665#1:2146\n776#1:2149,6\n776#1:2183\n776#1:2237\n1013#1:2402,5\n1013#1:2435\n1013#1:2453\n471#1:1678\n488#1:1727\n1022#1:2442\n1182#1:2525\n1004#1:2365\n1009#1:2366\n189#1:2997\n189#1:2998\n1102#1:2462\n1102#1:2463,2\n1102#1:2466\n1102#1:2465\n1259#1:2613\n1260#1:2614,6\n1279#1:2658\n1280#1:2659,6\n583#1:2940\n584#1:2941,6\n590#1:2947,6\n475#1:2900\n475#1:2901,2\n816#1:2962\n816#1:2963,2\n1311#1:2978\n1311#1:2979,2\n1312#1:2981\n1312#1:2982,2\n1342#1:2989\n1342#1:2990,2\n695#1:2958\n875#1:2970\n818#1:2965,5\n1326#1:2984,5\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt {
    public static final float a;
    public static final float b = Dp.m4370constructorimpl(14);
    public static final float c = Dp.m4370constructorimpl(12);

    @NotNull
    public static final Regex d = new Regex("_(\\d+)\\.[^.]+$");

    @NotNull
    public static final CubicBezierEasing e = new CubicBezierEasing(0.05f, 0.75f, 0.15f, 1.0f);
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;

    @NotNull
    public static final TextStyle r;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt\n*L\n1#1,328:1\n167#2,2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            List<String> groupValues;
            String str;
            Integer intOrNull;
            List<String> groupValues2;
            String str2;
            Integer intOrNull2;
            Regex regex = SportRecordHeaderComposeKt.d;
            String name = ((File) t).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            MatchResult matchResultFind$default = Regex.find$default(regex, name, 0, 2, null);
            int iIntValue = Integer.MAX_VALUE;
            Integer numValueOf = Integer.valueOf((matchResultFind$default == null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? Integer.MAX_VALUE : intOrNull2.intValue());
            Regex regex2 = SportRecordHeaderComposeKt.d;
            String name2 = ((File) t2).getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            MatchResult matchResultFind$default2 = Regex.find$default(regex2, name2, 0, 2, null);
            if (matchResultFind$default2 != null && (groupValues = matchResultFind$default2.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            }
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue));
        }
    }

    static {
        float f2 = 16;
        a = Dp.m4370constructorimpl(f2);
        float fM4370constructorimpl = Dp.m4370constructorimpl(46);
        f = fM4370constructorimpl;
        float fM4370constructorimpl2 = Dp.m4370constructorimpl(40);
        g = fM4370constructorimpl2;
        float fM4370constructorimpl3 = Dp.m4370constructorimpl(fM4370constructorimpl - fM4370constructorimpl2);
        float f3 = 2;
        h = Dp.m4370constructorimpl(fM4370constructorimpl3 / f3);
        i = Dp.m4370constructorimpl(10);
        j = Dp.m4370constructorimpl(8);
        k = Dp.m4370constructorimpl(f3);
        l = Dp.m4370constructorimpl(f2);
        m = Dp.m4370constructorimpl(4);
        n = TextUnitKt.getSp(14);
        o = TextUnitKt.getSp(20);
        p = TextUnitKt.getSp(12);
        q = TextUnitKt.getSp(16);
        r = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(false), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252927, (DefaultConstructorMarker) null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void C(final List<String> list, Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(9620962);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(9620962, i3, -1, "com.heytap.sports.record.details.cards.widget.AnimatedFlameImage (SportRecordHeaderCompose.kt:1308)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_fat_max, composerStartRestartGroup, 0);
            boolean zChanged = composerStartRestartGroup.changed(list);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            boolean zChanged2 = composerStartRestartGroup.changed(list);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new SportRecordHeaderComposeKt$AnimatedFlameImage$1$1(list, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, i3 & 14);
            List<Bitmap> listD = D(mutableState);
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.skk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.H(mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            EffectsKt.DisposableEffect(listD, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, 0);
            if (F(mutableState2).isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1143765354);
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_fat_max_flame_anim_def, composerStartRestartGroup, 0), strStringResource, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getFillWidth(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24960, 104);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.tkk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SportRecordHeaderComposeKt.I(list, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-1193751552);
            composerStartRestartGroup.endReplaceGroup();
            boolean zChanged4 = composerStartRestartGroup.changed(F(mutableState2));
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue5;
            List<ImageBitmap> listF = F(mutableState2);
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new SportRecordHeaderComposeKt$AnimatedFlameImage$4$1(mutableState3, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            EffectsKt.LaunchedEffect(listF, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composerStartRestartGroup, 0);
            ImageKt.m258Image5hnEew(F(mutableState2).get(J(mutableState3)), strStringResource, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composerStartRestartGroup, 24960, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ukk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.L(list, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final List<Bitmap> D(MutableState<List<Bitmap>> mutableState) {
        return mutableState.getValue();
    }

    public static final void E(MutableState<List<Bitmap>> mutableState, List<Bitmap> list) {
        mutableState.setValue(list);
    }

    public static final List<ImageBitmap> F(MutableState<List<ImageBitmap>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void G(MutableState<List<ImageBitmap>> mutableState, List<? extends ImageBitmap> list) {
        mutableState.setValue(list);
    }

    public static final DisposableEffectResult H(final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$AnimatedFlameImage$lambda$119$lambda$118$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                for (Bitmap bitmap : SportRecordHeaderComposeKt.D(mutableState)) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            }
        };
    }

    public static final Unit I(List list, int i2, Composer composer, int i3) {
        C(list, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final int J(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void K(MutableState<Integer> mutableState, int i2) {
        mutableState.setValue(Integer.valueOf(i2));
    }

    public static final List<String> K0(Context context, boolean z) {
        File file = new File(INetResourcesDownloadService.INSTANCE.a(context));
        if (!file.isDirectory()) {
            f2b.o("SportRecordHeaderCompos", "loadFatMaxFlameAnimResList dir=" + file.getPath() + " isDir=false");
            return CollectionsKt.emptyList();
        }
        final String str = z ? "dark" : CervicalMucusRecord.Sensation.LIGHT;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            f2b.o("SportRecordHeaderCompos", "loadFatMaxFlameAnimResList dir=" + file.getPath() + " listFiles=null");
            return CollectionsKt.emptyList();
        }
        List<String> list = SequencesKt.toList(SequencesKt.map(SequencesKt.sortedWith(SequencesKt.filter(ArraysKt.asSequence(fileArrListFiles), new Function1() { // from class: com.oplus.aiunit.vision.nkk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SportRecordHeaderComposeKt.L0(str, (File) obj));
            }
        }), new a()), new Function1() { // from class: com.oplus.aiunit.vision.ykk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordHeaderComposeKt.M0((File) obj);
            }
        }));
        f2b.o("SportRecordHeaderCompos", "loadFatMaxFlameAnimResList dir=" + file.getPath() + " mode=" + str + " size=" + list.size());
        return list;
    }

    public static final Unit L(List list, int i2, Composer composer, int i3) {
        C(list, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean L0(String str, File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.contains((CharSequence) name, (CharSequence) str, true);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void M(final SportHeadCardMainDataState sportHeadCardMainDataState, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(826108795);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changedInstance(sportHeadCardMainDataState) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(826108795, i3, -1, "com.heytap.sports.record.details.cards.widget.FatBurnTotalTitleRow (SportRecordHeaderCompose.kt:813)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_burn_fat_total_tooltips, composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.vkk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.P(mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 54);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(sportHeadCardMainDataState.getSportName(), SizeKt.m610widthInVpY3zN4$default(companion2, 0.0f, Dp.m4370constructorimpl(184), 1, null), ColorResources_androidKt.colorResource(R$color.lib_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 3120, 120752);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(16));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.wkk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.Q((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(sportHeadCardMainDataState) | composerStartRestartGroup.changed(strStringResource);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.xkk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.R(sportHeadCardMainDataState, mutableState, strStringResource, (ImageView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM603size3ABfNKs, (Function1) objRememberedValue4, composerStartRestartGroup, 54, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zkk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.T(sportHeadCardMainDataState, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String M0(File file) {
        return file.getAbsolutePath();
    }

    public static final nh2 N(MutableState<nh2> mutableState) {
        return mutableState.getValue();
    }

    public static final float N0(int i2) {
        if (i2 <= 0) {
            return 0.0f;
        }
        return ((RangesKt.coerceIn(i2, 0, 100) / 100.0f) * 0.9f) + 0.1f;
    }

    public static final void O(MutableState<nh2> mutableState, nh2 nh2Var) {
        mutableState.setValue(nh2Var);
    }

    @Composable
    public static final Modifier O0(Modifier modifier, Function0<Unit> function0, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1624889914, i2, -1, "com.heytap.sports.record.details.cards.widget.noRippleClickable (SportRecordHeaderCompose.kt:1295)");
        }
        if (function0 == null) {
            composer.startReplaceGroup(-1480846572);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1480816130);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            modifier = ClickableKt.m234clickableO2vRcR0$default(modifier, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifier;
    }

    public static final DisposableEffectResult P(final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatBurnTotalTitleRow$lambda$61$lambda$60$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                nh2 nh2VarN = SportRecordHeaderComposeKt.N(mutableState);
                if (nh2VarN != null) {
                    nh2VarN.dismiss();
                }
                SportRecordHeaderComposeKt.O(mutableState, null);
            }
        };
    }

    public static final ImageView Q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R$drawable.sports_record_info);
        return imageView;
    }

    public static final Unit R(SportHeadCardMainDataState sportHeadCardMainDataState, final MutableState mutableState, final String str, final ImageView anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        anchorView.setContentDescription(sportHeadCardMainDataState.getSportName());
        anchorView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.flk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordHeaderComposeKt.S(anchorView, mutableState, str, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void S(ImageView imageView, MutableState mutableState, String str, View view) {
        nh2 nh2VarN = N(mutableState);
        if (nh2VarN != null) {
            nh2VarN.dismiss();
        }
        nh2 nh2Var = new nh2(imageView.getContext(), 1);
        nh2Var.T(str);
        nh2Var.U(true);
        nh2Var.Y(imageView, 256);
        O(mutableState, nh2Var);
    }

    public static final Unit T(SportHeadCardMainDataState sportHeadCardMainDataState, int i2, Composer composer, int i3) {
        M(sportHeadCardMainDataState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void U(boolean z, final MutableState<SportHeadCardMainDataState> mutableState, final Function1<? super Integer, Integer> function1, final Function1<? super Integer, String> function12, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i2) throws Resources.NotFoundException {
        boolean z2;
        int i3;
        MutableState<SportHeadCardMainDataState> mutableState2;
        Context context;
        boolean z3;
        int i4;
        Object obj;
        int i5;
        String str;
        float f2;
        List<String> list;
        Object obj2;
        final boolean z4;
        float f3;
        Object obj3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1774513418);
        if ((i2 & 6) == 0) {
            z2 = z;
            i3 = (composerStartRestartGroup.changed(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            mutableState2 = mutableState;
            i3 |= composerStartRestartGroup.changed(mutableState2) ? 32 : 16;
        } else {
            mutableState2 = mutableState;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1774513418, i3, -1, "com.heytap.sports.record.details.cards.widget.FatModeDataCard (SportRecordHeaderCompose.kt:469)");
            }
            Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zA = eq3.a(composerStartRestartGroup, 0);
            Context applicationContext = context2.getApplicationContext();
            boolean z5 = mutableState2.getValue().getFatBurningEfficiency() > 0;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            int i6 = i3;
            Boolean boolValueOf = Boolean.valueOf(zA);
            Boolean boolValueOf2 = Boolean.valueOf(z5);
            boolean z6 = z5;
            boolean zChanged = composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changedInstance(applicationContext) | composerStartRestartGroup.changed(zA);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                context = applicationContext;
                objRememberedValue2 = new SportRecordHeaderComposeKt$FatModeDataCard$1$1(z6, context, zA, mutableState3, null);
                z3 = zA;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                context = applicationContext;
                z3 = zA;
            }
            EffectsKt.LaunchedEffect(boolValueOf, context, boolValueOf2, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            Composer composer2 = composerStartRestartGroup;
            List<String> listV = z6 ? V(mutableState3) : CollectionsKt.emptyList();
            composer2.startReplaceableGroup(-483455358);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Resources resourcesD = eq3.d(composer2, 0);
            Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
            Object objRememberedValue3 = composer2.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                i4 = 2;
                obj = null;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composer2.updateRememberedValue(objRememberedValue3);
            } else {
                i4 = 2;
                obj = null;
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = composer2.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = AnimatableKt.Animatable$default(0.0f, 0.0f, i4, obj);
                composer2.updateRememberedValue(objRememberedValue4);
            }
            Animatable animatable = (Animatable) objRememberedValue4;
            float fN0 = N0(mutableState.getValue().getFatBurningEfficiency());
            Object value = mutableState4.getValue();
            Float fValueOf = Float.valueOf(fN0);
            boolean zChangedInstance = composer2.changedInstance(animatable) | composer2.changed(fN0);
            Object objRememberedValue5 = composer2.rememberedValue();
            boolean z7 = z3;
            if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new SportRecordHeaderComposeKt$FatModeDataCard$2$1$1(mutableState4, animatable, fN0, null);
                composer2.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.LaunchedEffect(value, fValueOf, (Function2) objRememberedValue5, composer2, 0);
            float fFloatValue = ((Number) animatable.getValue()).floatValue();
            float f4 = (((Number) mutableState4.getValue()).intValue() <= 0 ? -9999.0f : -density.mo302toDpu2uoSUM(((Number) mutableState4.getValue()).intValue())) * (1.0f - fFloatValue);
            float f5 = 16;
            float f6 = 20;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f5), c, Dp.m4370constructorimpl(f5), 0.0f, 8, null), 0.0f, 1, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6))), sp3.g(composer2, 0), null, 2, null);
            composer2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(companion2, Dp.m4370constructorimpl(f5));
            composer2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            boolean zChanged2 = composer2.changed(mutableState.getValue().getFatBurning());
            Object objRememberedValue6 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue6 == companion.getEmpty()) {
                String string = resourcesD.getString(R$string.sports_record_burn_fat_total_cal);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strValueOf = String.valueOf(mutableState.getValue().getFatBurning() / 100.0f);
                String quantityString = resourcesD.getQuantityString(R$plurals.sports_record_weight_g, mutableState.getValue().getFatBurning() / 100, "");
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                objRememberedValue6 = new SportHeadCardMainDataState(string, false, false, null, strValueOf, 0, quantityString, false, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33554350, null);
                composer2.updateRememberedValue(objRememberedValue6);
            }
            SportHeadCardMainDataState sportHeadCardMainDataState = (SportHeadCardMainDataState) objRememberedValue6;
            M(sportHeadCardMainDataState, composer2, 0);
            f0(sportHeadCardMainDataState, PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 13, null), null, composer2, 432, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(11), 0.0f, 0.0f, 13, null);
            composer2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            composer2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion2);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor5);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyColumnMeasurePolicy3, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            composer2.startReplaceGroup(-1828715590);
            Object objRememberedValue7 = composer2.rememberedValue();
            if (objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = mutableState.getValue().g();
                composer2.updateRememberedValue(objRememberedValue7);
            }
            List list2 = (List) objRememberedValue7;
            if (list2.isEmpty()) {
                composer2.endReplaceGroup();
                str = "getQuantityString(...)";
                f2 = f5;
                list = listV;
                obj2 = null;
                i5 = 12;
            } else {
                final ArrayList arrayList = new ArrayList();
                int i7 = 1;
                if (list2.size() == 1) {
                    arrayList.add(TuplesKt.to(1, CollectionsKt.first(list2)));
                } else {
                    int size = list2.size();
                    int i8 = 1;
                    int i9 = 1;
                    while (i8 < size) {
                        int i10 = i7;
                        int i11 = i8 - 1;
                        if (((Number) list2.get(i8)).intValue() == ((Number) list2.get(i11)).intValue()) {
                            i9++;
                        } else {
                            arrayList.add(TuplesKt.to(Integer.valueOf(i9), list2.get(i11)));
                            Unit unit = Unit.INSTANCE;
                            i9 = i10;
                        }
                        i8++;
                        i7 = 1;
                    }
                    arrayList.add(TuplesKt.to(Integer.valueOf(i9), CollectionsKt.last(list2)));
                }
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(26)), 0.0f, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 11, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                boolean zChangedInstance2 = composer2.changedInstance(arrayList);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.mlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return SportRecordHeaderComposeKt.X(arrayList, (LazyListScope) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                i5 = 12;
                str = "getQuantityString(...)";
                f2 = f5;
                list = listV;
                obj2 = null;
                LazyDslKt.LazyRow(modifierM558paddingqDBjuR0$default2, null, null, false, null, centerVertically, null, false, (Function1) objRememberedValue8, composer2, 196614, 222);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_record_fat_max_summary_equivalent, composer2, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composer2, 0), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                composer2 = composer2;
                composer2.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Function6<String, String, String, Integer, Composer, Integer, Unit> function6C = ro3.a.c();
            int iIntValue = function1.invoke(Integer.valueOf(mutableState.getValue().getTotalCal())).intValue();
            String strInvoke = function12.invoke(Integer.valueOf(iIntValue));
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_total_consumption, composer2, 0);
            Composer composer3 = composer2;
            function6C.invoke(String.valueOf(iIntValue), " " + strInvoke, strStringResource, 104, composer3, 27648);
            float avgFatBurningRate = (mutableState.getValue().getAvgFatBurningRate() / 10) / 10.0f;
            String quantityString2 = eq3.d(composer3, 0).getQuantityString(R$plurals.sports_record_burn_fat_speed, (int) avgFatBurningRate, "");
            Intrinsics.checkNotNullExpressionValue(quantityString2, str);
            function6C.invoke(String.valueOf(avgFatBurningRate), quantityString2, StringResources_androidKt.stringResource(R$string.sports_record_avg_burn_fat_rate, composer3, 0), 208, composer3, 27648);
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            if (z6) {
                composer3.startReplaceGroup(224234234);
                f3 = 0.0f;
                c0(fFloatValue, z7, OffsetKt.m515offsetVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), 0.0f, Dp.m4370constructorimpl(f2), 1, obj2), composer3, 0, 0);
                z4 = z7;
            } else {
                z4 = z7;
                f3 = 0.0f;
                composer3.startReplaceGroup(198373352);
            }
            composer3.endReplaceGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            float f7 = i5;
            Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m555paddingVpY3zN4(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion5, f3, 1, obj2), Dp.m4370constructorimpl(74)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f7)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6))), sp3.g(composer3, 0), null, 2, null);
            Object objRememberedValue9 = composer3.rememberedValue();
            Composer.Companion companion6 = Composer.INSTANCE;
            if (objRememberedValue9 == companion6.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.oplus.aiunit.vision.nlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return SportRecordHeaderComposeKt.Z(mutableState4, (IntSize) obj4);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue9);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM202backgroundbw27NRU$default2, (Function1) objRememberedValue9);
            composer3.startReplaceableGroup(733328855);
            Alignment.Companion companion7 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion7.getTopStart(), false, composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor6 = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor6);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRememberBoxMeasurePolicy3, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            Object objRememberedValue10 = composer3.rememberedValue();
            if (objRememberedValue10 == companion6.getEmpty()) {
                objRememberedValue10 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composer3.updateRememberedValue(objRememberedValue10);
            }
            Animatable animatable2 = (Animatable) objRememberedValue10;
            Object value2 = mutableState4.getValue();
            Boolean boolValueOf3 = Boolean.valueOf(z6);
            boolean zChanged3 = composer3.changed(z6) | composer3.changedInstance(animatable2);
            Object objRememberedValue11 = composer3.rememberedValue();
            if (zChanged3 || objRememberedValue11 == companion6.getEmpty()) {
                obj3 = null;
                objRememberedValue11 = new SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1(mutableState4, z6, animatable2, null);
                composer3.updateRememberedValue(objRememberedValue11);
            } else {
                obj3 = null;
            }
            EffectsKt.LaunchedEffect(value2, boolValueOf3, (Function2) objRememberedValue11, composer3, 0);
            Modifier modifierAlpha = AlphaKt.alpha(boxScopeInstance2.align(PaddingKt.m556paddingVpY3zN4$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, obj3), Dp.m4370constructorimpl(24)), Dp.m4370constructorimpl(f2), 0.0f, 2, obj3), companion7.getCenter()), ((Number) animatable2.getValue()).floatValue());
            boolean zChanged4 = composer3.changed(z4);
            Object objRememberedValue12 = composer3.rememberedValue();
            if (zChanged4 || objRememberedValue12 == companion6.getEmpty()) {
                objRememberedValue12 = new Function1() { // from class: com.oplus.aiunit.vision.olk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return SportRecordHeaderComposeKt.a0(z4, (DrawScope) obj4);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue12);
            }
            CanvasKt.Canvas(modifierAlpha, (Function1) objRememberedValue12, composer3, 0);
            if (z6) {
                composer3.startReplaceGroup(-534527224);
                Modifier modifierClip = ClipKt.clip(OffsetKt.m515offsetVpY3zN4$default(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), Dp.m4370constructorimpl(f4), 0.0f, 2, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6)));
                Alignment centerStart = companion7.getCenterStart();
                composer3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composer3, 6);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor7 = companion8.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierClip);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor7);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyRememberBoxMeasurePolicy4, companion8.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap7, companion8.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion8.getSetCompositeKeyHash();
                if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                }
                function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                C(list, composer3, 0);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            } else {
                composer3.startReplaceGroup(-563187809);
            }
            composer3.endReplaceGroup();
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(boxScopeInstance2.align(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), companion7.getCenterStart()), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f7));
            Alignment.Vertical centerVertically2 = companion7.getCenterVertically();
            composer3.startReplaceableGroup(693286680);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composer3, 48);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor8 = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor8);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl8 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl8, measurePolicyRowMeasurePolicy, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl8, currentCompositionLocalMap8, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                composerM1583constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM1583constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
            }
            function3ModifierMaterializerOf8.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer3.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion7.getTop(), composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor9 = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf9 = LayoutKt.modifierMaterializerOf(companion5);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor9);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl9 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl9, measurePolicyRowMeasurePolicy2, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl9, currentCompositionLocalMap9, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                composerM1583constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM1583constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
            }
            function3ModifierMaterializerOf9.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            String strValueOf2 = String.valueOf(mutableState.getValue().getFatBurningEfficiency());
            long sp = TextUnitKt.getSp(24);
            FontFamily fontFamilyA = wyk.a();
            int i12 = R$color.lib_base_black_90alpha;
            boolean z8 = z4;
            TextKt.m1514Text4IGK_g(strValueOf2, (Modifier) null, ColorResources_androidKt.colorResource(i12, composer3, 0), sp, (FontStyle) null, (FontWeight) null, fontFamilyA, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            float f8 = 2;
            float f9 = (float) 1.5d;
            TextKt.m1514Text4IGK_g("%", PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion5, companion7.getBottom()), Dp.m4370constructorimpl(f8), 0.0f, 0.0f, Dp.m4370constructorimpl(f9), 6, null), ColorResources_androidKt.colorResource(i12, composer3, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3078, 0, 130992);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_record_burn_fat_efficiency, composer3, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion5, companion7.getBottom()), Dp.m4370constructorimpl(f8), 0.0f, 0.0f, Dp.m4370constructorimpl(f9), 6, null), ColorResources_androidKt.colorResource(i12, composer3, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            BoxKt.Box(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), composer3, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(ni7.a.a(mutableState.getValue().getFatBurningEfficiency()), composer3, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_d9000000, composer3, 0), TextUnitKt.getSp(18), (FontStyle) null, new FontWeight(COUINumericKeyboard.FONT_VARIATION_DEFAULT), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 130962);
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            Modifier modifierM202backgroundbw27NRU$default3 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), 0.0f, 1, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6))), sp3.g(composer3, 0), null, 2, null);
            composer3.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = BoxKt.rememberBoxMeasurePolicy(companion7.getTopStart(), false, composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor10 = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf10 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default3);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor10);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl10 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl10, measurePolicyRememberBoxMeasurePolicy5, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl10, currentCompositionLocalMap10, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                composerM1583constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM1583constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash10);
            }
            function3ModifierMaterializerOf10.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            Modifier modifierM554padding3ABfNKs2 = PaddingKt.m554padding3ABfNKs(companion5, Dp.m4370constructorimpl(f2));
            composer3.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion7.getStart(), composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor11 = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf11 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs2);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor11);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl11 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl11, measurePolicyColumnMeasurePolicy4, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl11, currentCompositionLocalMap11, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                composerM1583constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                composerM1583constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash11);
            }
            function3ModifierMaterializerOf11.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            u0(mutableState.getValue(), companion5, null, composer3, 432, 0);
            f0(mutableState.getValue(), PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), function0, composer3, ((i6 >> 6) & 896) | 48, 0);
            Object objRememberedValue13 = composer3.rememberedValue();
            if (objRememberedValue13 == companion6.getEmpty()) {
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composer3.updateRememberedValue(objRememberedValue13);
            }
            SportRecordSummaryComposeKt.i(mutableState.getValue().y(), (MutableState) objRememberedValue13, null, Boolean.valueOf(z2), function02, composer3, ((i6 << 9) & 7168) | 48 | ((i6 >> 3) & 57344), 4);
            composerStartRestartGroup = composer3;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (z6) {
                composerStartRestartGroup.startReplaceGroup(1279483518);
                c0(fFloatValue, z8, OffsetKt.m515offsetVpY3zN4$default(companion5, 0.0f, Dp.m4370constructorimpl(-16), 1, null), composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(1247554944);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z9 = z2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.okk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return SportRecordHeaderComposeKt.b0(z9, mutableState, function1, function12, function0, function02, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    public static final List<String> V(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    public static final void W(MutableState<List<String>> mutableState, List<String> list) {
        mutableState.setValue(list);
    }

    public static final Unit X(final List list, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.items$default(LazyRow, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(1466162483, true, new Function4() { // from class: com.oplus.aiunit.vision.dlk
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return SportRecordHeaderComposeKt.Y(list, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Y(List list, LazyItemScope items, int i2, Composer composer, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i3 & 48) == 0) {
            i4 = i3 | (composer.changed(i2) ? 32 : 16);
        } else {
            i4 = i3;
        }
        if ((i4 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1466162483, i4, -1, "com.heytap.sports.record.details.cards.widget.FatModeDataCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SportRecordHeaderCompose.kt:573)");
            }
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composer, 48);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Pair pair = (Pair) list.get(i2);
            ImageKt.Image(PainterResources_androidKt.painterResource(((Number) pair.getSecond()).intValue(), composer, 0), StringResources_androidKt.stringResource(R$string.sports_fat_max, composer, 0), SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(26)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
            if (list.size() == 1 || ((Number) pair.getFirst()).intValue() > 1) {
                composer.startReplaceGroup(-197867158);
                AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                int iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                try {
                    builder.append("X");
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(24), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                    try {
                        builder.append(String.valueOf(((Number) pair.getFirst()).intValue()));
                        builder.pop(iPushStyle);
                        TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, ColorResources_androidKt.colorResource(R$color.lib_base_black_90alpha, composer, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262138);
                        composer.endReplaceGroup();
                    } finally {
                    }
                } finally {
                }
            } else {
                composer.startReplaceGroup(-219703093);
                composer.endReplaceGroup();
            }
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z(MutableState mutableState, IntSize intSize) {
        mutableState.setValue(Integer.valueOf(IntSize.m4540getWidthimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    public static final Unit a0(boolean z, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
        float f2 = 3;
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2));
        float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2));
        float f3 = fMo305toPx0680j_4 / 2;
        float fM1884getHeightimpl = (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / 2.0f) - fMo305toPx0680j_42;
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - f3;
        float fM1884getHeightimpl2 = fMo305toPx0680j_42 + (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / 2.0f);
        Paint paint = new Paint();
        paint.setShader(new LinearGradient(f3, Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / 2.0f, fM1887getWidthimpl, Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / 2.0f, -342473, z ? -39112 : -26368, Shader.TileMode.CLAMP));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setMaskFilter(new BlurMaskFilter(fMo305toPx0680j_4, BlurMaskFilter.Blur.NORMAL));
        nativeCanvas.drawRoundRect(f3, fM1884getHeightimpl, fM1887getWidthimpl, fM1884getHeightimpl2, fMo305toPx0680j_43, fMo305toPx0680j_43, paint);
        return Unit.INSTANCE;
    }

    public static final Unit b0(boolean z, MutableState mutableState, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        U(z, mutableState, function1, function12, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void c0(final float f2, final boolean z, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(480157579);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(f2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(480157579, i4, -1, "com.heytap.sports.record.details.cards.widget.FlameReflectionGlow (SportRecordHeaderCompose.kt:866)");
            }
            Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4370constructorimpl(32)), f2);
            boolean z2 = ((i4 & 14) == 4) | ((i4 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.qkk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.d0(f2, z, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CanvasKt.Canvas(modifierAlpha, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rkk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.e0(f2, z, modifier2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d0(float f2, boolean z, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        if (f2 <= 0.0f) {
            return Unit.INSTANCE;
        }
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        long j2 = z ? 4294967295L : 2164260863L;
        long j3 = 4294624823L & j2;
        long j4 = j2 & (z ? 4294924066L : 4294940928L);
        Paint paint = new Paint();
        float f3 = 2;
        paint.setShader(new LinearGradient(0.0f, Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / f3, Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * f2, Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / f3, (int) j3, (int) j4, Shader.TileMode.CLAMP));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setMaskFilter(new BlurMaskFilter(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(16)), BlurMaskFilter.Blur.NORMAL));
        nativeCanvas.drawRoundRect(0.0f, (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / f3) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)), Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * f2, (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / f3) + Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)), paint);
        return Unit.INSTANCE;
    }

    public static final Unit e0(float f2, boolean z, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        c0(f2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f0(SportHeadCardMainDataState sportHeadCardMainDataState, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        SportHeadCardMainDataState sportHeadCardMainDataState2;
        int i4;
        Modifier modifier2;
        Modifier modifier3;
        Alignment.Companion companion;
        Arrangement arrangement;
        int currentCompositeKeyHash;
        ComposeUiNode.Companion companion2;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        AnnotatedString.Builder builder;
        int iPushStyle;
        Modifier modifier4;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Modifier.Companion companion3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1572454021);
        if ((i2 & 6) == 0) {
            sportHeadCardMainDataState2 = sportHeadCardMainDataState;
            i4 = (composerStartRestartGroup.changedInstance(sportHeadCardMainDataState2) ? 4 : 2) | i2;
        } else {
            sportHeadCardMainDataState2 = sportHeadCardMainDataState;
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                modifier3 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1572454021, i4, -1, "com.heytap.sports.record.details.cards.widget.MainDataRow (SportRecordHeaderCompose.kt:1251)");
                }
                long sp = TextUnitKt.getSp(sportHeadCardMainDataState2.getMainValueTextSizeSp());
                Modifier modifierO0 = O0(modifier3, function0, composerStartRestartGroup, (i4 >> 3) & 126);
                companion = Alignment.INSTANCE;
                Alignment.Vertical bottom = companion.getBottom();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierO0);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2016967253);
                builder = new AnnotatedString.Builder(0, 1, null);
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_card_text_color, composerStartRestartGroup, 0), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                try {
                    builder.append(sportHeadCardMainDataState2.getMainValue());
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composerStartRestartGroup.endReplaceGroup();
                    modifier4 = modifier3;
                    TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composerStartRestartGroup, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion4);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor2);
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    if (sportHeadCardMainDataState2.getShowArrow()) {
                        companion3 = companion4;
                        composerStartRestartGroup.startReplaceGroup(-2083554515);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2035663235);
                        companion3 = companion4;
                        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sport_data_arrow, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(2), 7, null), Dp.m4370constructorimpl(16)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1042723229);
                    builder = new AnnotatedString.Builder(0, 1, null);
                    iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                    try {
                        builder.append(sportHeadCardMainDataState2.getMainUnit());
                        builder.pop(iPushStyle);
                        AnnotatedString annotatedString2 = builder.toAnnotatedString();
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        TextKt.m1515TextIbK3jfQ(annotatedString2, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(5), 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer2, 48, ConfigPackage.FRAME_SIZE_4, 253948);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } finally {
                    }
                } finally {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final SportHeadCardMainDataState sportHeadCardMainDataState3 = sportHeadCardMainDataState2;
                final Modifier modifier5 = modifier4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.pkk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordHeaderComposeKt.g0(sportHeadCardMainDataState3, modifier5, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & 147) == 146) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            long sp2 = TextUnitKt.getSp(sportHeadCardMainDataState2.getMainValueTextSizeSp());
            Modifier modifierO02 = O0(modifier3, function0, composerStartRestartGroup, (i4 >> 3) & 126);
            companion = Alignment.INSTANCE;
            Alignment.Vertical bottom2 = companion.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierO02);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2016967253);
                builder = new AnnotatedString.Builder(0, 1, null);
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_card_text_color, composerStartRestartGroup, 0), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                builder.append(sportHeadCardMainDataState2.getMainValue());
                Unit unit2 = Unit.INSTANCE;
                builder.pop(iPushStyle);
                AnnotatedString annotatedString3 = builder.toAnnotatedString();
                composerStartRestartGroup.endReplaceGroup();
                modifier4 = modifier3;
                TextKt.m1515TextIbK3jfQ(annotatedString3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composerStartRestartGroup, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion42 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion42);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    if (sportHeadCardMainDataState2.getShowArrow()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1042723229);
                    builder = new AnnotatedString.Builder(0, 1, null);
                    iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                    builder.append(sportHeadCardMainDataState2.getMainUnit());
                    builder.pop(iPushStyle);
                    AnnotatedString annotatedString22 = builder.toAnnotatedString();
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    TextKt.m1515TextIbK3jfQ(annotatedString22, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(5), 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer2, 48, ConfigPackage.FRAME_SIZE_4, 253948);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit g0(SportHeadCardMainDataState sportHeadCardMainDataState, Modifier modifier, Function0 function0, int i2, int i3, Composer composer, int i4) {
        f0(sportHeadCardMainDataState, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h0(final boolean z, MutableState<SportHeadCardMainDataState> mutableState, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final boolean z2, final MutableState<Boolean> mutableState2, final Function0<Unit> function04, Composer composer, final int i2) throws Resources.NotFoundException {
        int i3;
        MutableState<SportHeadCardMainDataState> mutableState3;
        Function0<Unit> function05;
        Modifier.Companion companion;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1999515184);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            mutableState3 = mutableState;
            i3 |= composerStartRestartGroup.changed(mutableState3) ? 32 : 16;
        } else {
            mutableState3 = mutableState;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            function05 = function02;
            i3 |= composerStartRestartGroup.changedInstance(function05) ? 2048 : 1024;
        } else {
            function05 = function02;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function03) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(mutableState2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function04) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999515184, i3, -1, "com.heytap.sports.record.details.cards.widget.NormalDataCard (SportRecordHeaderCompose.kt:916)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f2 = 16;
            int i4 = i3;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f2), c, Dp.m4370constructorimpl(f2), 0.0f, 8, null), 0.0f, 1, null), sp3.g(composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(b)), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            u0(mutableState3.getValue(), companion2, function0, composerStartRestartGroup, (i4 & 896) | 48, 0);
            String submodeDesc = mutableState3.getValue().getSubmodeDesc();
            if (submodeDesc == null) {
                composerStartRestartGroup.startReplaceGroup(-2132798603);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2132798602);
                TextKt.m1514Text4IGK_g(submodeDesc, (Modifier) null, ColorResources_androidKt.colorResource(R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 3120, 120754);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion4 = companion2;
            f0(mutableState3.getValue(), PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(10), 0.0f, 0.0f, 13, null), function05, composerStartRestartGroup, ((i4 >> 3) & 896) | 48, 0);
            String volumeDesc = mutableState3.getValue().getVolumeDesc();
            if (volumeDesc == null) {
                composerStartRestartGroup.startReplaceGroup(-2132298697);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2132298696);
                Composer composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(volumeDesc, (Modifier) companion4, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 130992);
                companion4 = companion4;
                composerStartRestartGroup = composer2;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (mutableState3.getValue().getShowSkiField()) {
                composerStartRestartGroup.startReplaceGroup(-2131990804);
                companion = companion4;
                Composer composer3 = composerStartRestartGroup;
                j0(mutableState3.getValue().getSkiFieldName(), mutableState3.getValue().getSkiFieldIcon(), function03, PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), composer3, ((i4 >> 6) & 896) | ConfigPackage.FRAME_SIZE_4, 0);
                composerStartRestartGroup = composer3;
            } else {
                companion = companion4;
                composerStartRestartGroup.startReplaceGroup(2125909544);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (mutableState3.getValue().getShowSpeedTips()) {
                composerStartRestartGroup.startReplaceGroup(-2131701605);
                n0(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(14)), composerStartRestartGroup, 6, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(2125909544);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-2131464765);
                SpacerKt.Spacer(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, l, 0.0f, m, 5, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_header_line, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(2125909544);
            }
            composerStartRestartGroup.endReplaceGroup();
            Composer composer4 = composerStartRestartGroup;
            SportRecordSummaryComposeKt.i(mutableState3.getValue().y(), mutableState2, mutableState3.getValue().getSourceStr(), Boolean.valueOf(z), function04, composer4, ((i4 >> 15) & 112) | ((i4 << 9) & 7168) | (57344 & (i4 >> 9)), 0);
            composerStartRestartGroup = composer4;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final MutableState<SportHeadCardMainDataState> mutableState4 = mutableState3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.klk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.i0(z, mutableState4, function0, function02, function03, z2, mutableState2, function04, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i0(boolean z, MutableState mutableState, Function0 function0, Function0 function02, Function0 function03, boolean z2, MutableState mutableState2, Function0 function04, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        h0(z, mutableState, function0, function02, function03, z2, mutableState2, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j0(final String str, final String str2, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i2, final int i3) {
        String str3;
        int i4;
        Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(2076162176);
        if ((i2 & 6) == 0) {
            str3 = str;
            i4 = (composerStartRestartGroup.changed(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2076162176, i4, -1, "com.heytap.sports.record.details.cards.widget.SkiFieldGroup (SportRecordHeaderCompose.kt:1158)");
                }
                int i6 = i4 >> 3;
                Modifier modifierO0 = O0(PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(modifier4, ColorKt.Color(4294375158L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(30))), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(6)), function0, composerStartRestartGroup, i6 & 112);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierO0);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                l0(str2, composerStartRestartGroup, i6 & 14);
                Modifier modifier5 = modifier4;
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str3, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & i4) | 3120, ConfigPackage.FRAME_SIZE_4, 122800);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.elk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordHeaderComposeKt.k0(str, str2, function0, modifier3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= ConfigPackage.FRAME_SIZE_4;
        modifier2 = modifier;
        if ((i4 & 1171) == 1170) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            int i62 = i4 >> 3;
            Modifier modifierO02 = O0(PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(modifier4, ColorKt.Color(4294375158L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(30))), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(6)), function0, composerStartRestartGroup, i62 & 112);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierO02);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                l0(str2, composerStartRestartGroup, i62 & 14);
                Modifier modifier52 = modifier4;
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str3, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & i4) | 3120, ConfigPackage.FRAME_SIZE_4, 122800);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier52;
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit k0(String str, String str2, Function0 function0, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        j0(str, str2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l0(final String str, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1359070050);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1359070050, i3, -1, "com.heytap.sports.record.details.cards.widget.SkiFieldIcon (SportRecordHeaderCompose.kt:1179)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            Unit unit = null;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int i4 = i3 & 14;
            boolean zChangedInstance = (i4 == 4) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new SportRecordHeaderComposeKt$SkiFieldIcon$1$1(str, mutableState, context, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, i4);
            Bitmap bitmap = (Bitmap) mutableState.getValue();
            ImageBitmap imageBitmapAsImageBitmap = bitmap != null ? AndroidImageBitmap_androidKt.asImageBitmap(bitmap) : null;
            if (imageBitmapAsImageBitmap == null) {
                composerStartRestartGroup.startReplaceGroup(601355187);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(601355188);
                composer2 = composerStartRestartGroup;
                ImageKt.m258Image5hnEew(imageBitmapAsImageBitmap, null, SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(13)), null, null, 0.0f, null, 0, composer2, 432, 248);
                composer2.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composer2.startReplaceGroup(-396238686);
                Composer composer3 = composer2;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_ski_field_default, composer2, 0), (String) null, SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(13)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 432, 120);
                composer2 = composer3;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-396244359);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.glk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.m0(str, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m0(String str, int i2, Composer composer, int i3) {
        l0(str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n0(final Modifier modifier, Composer composer, final int i2, final int i3) throws Resources.NotFoundException {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-336275533);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336275533, i4, -1, "com.heytap.sports.record.details.cards.widget.SpeedTipsColorBar (SportRecordHeaderCompose.kt:1096)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_track_speed_tips_low, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_track_speed_tips_high, composerStartRestartGroup, 0);
            String[] strArrStringArrayResource = StringResources_androidKt.stringArrayResource(R$array.sports_speed_tips_color, composerStartRestartGroup, 0);
            boolean zChanged = composerStartRestartGroup.changed(strArrStringArrayResource);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList = new ArrayList(strArrStringArrayResource.length);
                for (String str : strArrStringArrayResource) {
                    arrayList.add(Integer.valueOf(android.graphics.Color.parseColor(str)));
                }
                objRememberedValue = CollectionsKt.toIntArray(arrayList);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final int[] iArr = (int[]) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(iArr) | composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(strStringResource2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.blk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordHeaderComposeKt.o0(strStringResource, strStringResource2, iArr, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue2, composerStartRestartGroup, i4 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.clk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordHeaderComposeKt.p0(modifier, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o0(String str, String str2, int[] iArr, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc());
        float fM1884getHeightimpl = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc());
        float fMo304toPxR2X_6o = Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(12));
        float f2 = 2;
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2));
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(12));
        float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(fMo304toPxR2X_6o);
        paint.setShader(new LinearGradient(0.0f, 0.0f, fM1887getWidthimpl, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP));
        float fMeasureText = paint.measureText(str);
        float fMeasureText2 = paint.measureText(str2);
        float f3 = fMo305toPx0680j_42 + fMo305toPx0680j_4;
        float f4 = ((fM1887getWidthimpl - fMo305toPx0680j_42) - fMeasureText2) - fMo305toPx0680j_4;
        float f5 = fMeasureText + f3 + fMo305toPx0680j_4;
        float f6 = fM1884getHeightimpl / 2.0f;
        float f7 = fMo305toPx0680j_43 / 2.0f;
        float f8 = f6 - f7;
        float f9 = f6 + f7;
        float f10 = f6 - ((paint.getFontMetrics().ascent + paint.getFontMetrics().descent) / 2.0f);
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        nativeCanvas.drawRect(0.0f, f8, RangesKt.coerceAtLeast(f3 - fMo305toPx0680j_4, 0.0f), f9, paint);
        nativeCanvas.drawRect(f5, f8, RangesKt.coerceAtLeast(f4 - fMo305toPx0680j_4, f5), f9, paint);
        nativeCanvas.drawRect(RangesKt.coerceAtMost(fMeasureText2 + f4 + fMo305toPx0680j_4, fM1887getWidthimpl), f8, fM1887getWidthimpl, f9, paint);
        nativeCanvas.drawText(str, f3, f10, paint);
        nativeCanvas.drawText(str2, f4, f10, paint);
        return Unit.INSTANCE;
    }

    public static final Unit p0(Modifier modifier, int i2, int i3, Composer composer, int i4) throws Resources.NotFoundException {
        n0(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q0(final boolean z, @NotNull MutableState<SportHeadCardMainDataState> state, @Nullable Modifier modifier, @Nullable Function1<? super Integer, Integer> function1, @Nullable Function1<? super Integer, String> function12, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function02, @Nullable Function0<Unit> function03, boolean z2, @Nullable MutableState<Boolean> mutableState, @Nullable Function0<Unit> function04, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function1<? super Integer, Integer> function13;
        int i7;
        Function1<? super Integer, String> function14;
        int i8;
        Function0<Unit> function05;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Modifier modifier3;
        Function1<? super Integer, Integer> function15;
        Function1<? super Integer, String> function16;
        Function0<Unit> function06;
        Function0<Unit> function07;
        boolean z3;
        MutableState<Boolean> mutableStateMutableStateOf$default;
        int i16;
        Function0<Unit> function08;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Function0<Unit> function09;
        final MutableState<SportHeadCardMainDataState> mutableState2;
        Function0<Unit> function010;
        final Function0<Unit> function011;
        final Function1<? super Integer, String> function17;
        final Function0<Unit> function012;
        final Function1<? super Integer, Integer> function18;
        final Function0<Unit> function013;
        final boolean z4;
        final MutableState<Boolean> mutableState3;
        final Function0<Unit> function014;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1213410231);
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(state) ? 32 : 16;
        }
        int i17 = i4 & 4;
        if (i17 != 0) {
            i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 == 0) {
                i5 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    function13 = function1;
                    i5 |= composerStartRestartGroup.changedInstance(function13) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                if (i7 != 0) {
                    i5 |= 24576;
                } else {
                    if ((i2 & 24576) == 0) {
                        function14 = function12;
                        i5 |= composerStartRestartGroup.changedInstance(function14) ? 16384 : 8192;
                    }
                    i8 = i4 & 32;
                    if (i8 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function05 = function0;
                    } else {
                        function05 = function0;
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i5 |= composerStartRestartGroup.changedInstance(function05) ? 131072 : 65536;
                        }
                    }
                    i9 = i4 & 64;
                    if (i9 == 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                    }
                    i10 = i4 & 128;
                    if (i10 == 0) {
                        i5 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function03) ? 8388608 : 4194304;
                    }
                    i11 = i4 & 256;
                    if (i11 != 0) {
                        if ((i2 & 100663296) == 0) {
                            i12 = i11;
                            i5 |= composerStartRestartGroup.changed(z2) ? 67108864 : 33554432;
                        }
                        if ((i2 & 805306368) == 0) {
                            i5 |= ((i4 & 512) == 0 && composerStartRestartGroup.changed(mutableState)) ? 536870912 : 268435456;
                        }
                        i13 = i4 & 1024;
                        if (i13 != 0) {
                            i14 = i13;
                            i15 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            i14 = i13;
                            i15 = i3 | (composerStartRestartGroup.changedInstance(function04) ? 4 : 2);
                        } else {
                            i14 = i13;
                            i15 = i3;
                        }
                        if ((i5 & 306783379) == 306783378 && (i15 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableState2 = state;
                            function013 = function02;
                            z4 = z2;
                            function014 = function04;
                            function012 = function05;
                            modifier4 = modifier2;
                            function18 = function13;
                            function17 = function14;
                            function011 = function03;
                            mutableState3 = mutableState;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                modifier3 = i17 == 0 ? Modifier.INSTANCE : modifier2;
                                if (i6 == 0) {
                                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.hlk
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Integer.valueOf(SportRecordHeaderComposeKt.r0(((Integer) obj).intValue()));
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    function15 = (Function1) objRememberedValue;
                                } else {
                                    function15 = function13;
                                }
                                if (i7 == 0) {
                                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ilk
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return SportRecordHeaderComposeKt.s0(((Integer) obj).intValue());
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    function16 = (Function1) objRememberedValue2;
                                } else {
                                    function16 = function14;
                                }
                                if (i8 != 0) {
                                    function05 = null;
                                }
                                function06 = i9 == 0 ? null : function02;
                                function07 = i10 == 0 ? null : function03;
                                z3 = i12 == 0 ? true : z2;
                                if ((i4 & 512) == 0) {
                                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                                    i5 &= -1879048193;
                                } else {
                                    mutableStateMutableStateOf$default = mutableState;
                                }
                                i16 = i5;
                                if (i14 == 0) {
                                    function08 = null;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1213410231, i16, i15, "com.heytap.sports.record.details.cards.widget.SportHeadCardMainDataCard (SportRecordHeaderCompose.kt:427)");
                                }
                                int i18 = i15;
                                Modifier modifier5 = modifier3;
                                Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), null, false, 3, null);
                                composerStartRestartGroup.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
                                if (composerStartRestartGroup.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                                Function0<Unit> function015 = function05;
                                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                if (state.getValue().getFatMode()) {
                                    function09 = function08;
                                    composerStartRestartGroup.startReplaceGroup(1166942836);
                                    int i19 = i16 >> 9;
                                    h0(z, state, function015, function06, function07, z3, mutableStateMutableStateOf$default, function09, composerStartRestartGroup, (i16 & 126) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016) | ((i18 << 21) & 29360128));
                                    mutableState2 = state;
                                    function010 = function015;
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1166695053);
                                    int i20 = i16 >> 3;
                                    Function0<Unit> function016 = function08;
                                    U(z, state, function15, function16, function06, function016, composerStartRestartGroup, (i16 & 126) | (i20 & 896) | (i20 & 7168) | ((i16 >> 6) & 57344) | ((i18 << 15) & 458752));
                                    function09 = function016;
                                    composerStartRestartGroup.endReplaceGroup();
                                    mutableState2 = state;
                                    function010 = function015;
                                }
                                w0(boxScopeInstance, mutableState2, composerStartRestartGroup, (i16 & 112) | 6);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                Function1<? super Integer, String> function19 = function16;
                                function011 = function07;
                                function17 = function19;
                                function012 = function010;
                                function18 = function15;
                                function013 = function06;
                                z4 = z3;
                                mutableState3 = mutableStateMutableStateOf$default;
                                function014 = function09;
                                modifier4 = modifier5;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                }
                                function06 = function02;
                                function07 = function03;
                                mutableStateMutableStateOf$default = mutableState;
                                modifier3 = modifier2;
                                function15 = function13;
                                function16 = function14;
                                z3 = z2;
                                i16 = i5;
                            }
                            function08 = function04;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i182 = i15;
                            Modifier modifier52 = modifier3;
                            Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), null, false, 3, null);
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default2);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Function0<Unit> function0152 = function05;
                            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl.getInserting()) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                if (state.getValue().getFatMode()) {
                                }
                                w0(boxScopeInstance2, mutableState2, composerStartRestartGroup, (i16 & 112) | 6);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                Function1<? super Integer, String> function192 = function16;
                                function011 = function07;
                                function17 = function192;
                                function012 = function010;
                                function18 = function15;
                                function013 = function06;
                                z4 = z3;
                                mutableState3 = mutableStateMutableStateOf$default;
                                function014 = function09;
                                modifier4 = modifier52;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jlk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return SportRecordHeaderComposeKt.t0(z, mutableState2, modifier4, function18, function17, function012, function013, function011, z4, mutableState3, function014, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i5 |= 100663296;
                    i12 = i11;
                    if ((i2 & 805306368) == 0) {
                    }
                    i13 = i4 & 1024;
                    if (i13 != 0) {
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 == 0) {
                            }
                            if (i6 == 0) {
                            }
                            if (i7 == 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i12 == 0) {
                            }
                            if ((i4 & 512) == 0) {
                            }
                            i16 = i5;
                            if (i14 == 0) {
                                function08 = function04;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i1822 = i15;
                            Modifier modifier522 = modifier3;
                            Modifier modifierWrapContentHeight$default22 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), null, false, 3, null);
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default22);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Function0<Unit> function01522 = function05;
                            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy22, companion22.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl.getInserting()) {
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                function14 = function12;
                i8 = i4 & 32;
                if (i8 == 0) {
                }
                i9 = i4 & 64;
                if (i9 == 0) {
                }
                i10 = i4 & 128;
                if (i10 == 0) {
                }
                i11 = i4 & 256;
                if (i11 != 0) {
                }
                i12 = i11;
                if ((i2 & 805306368) == 0) {
                }
                i13 = i4 & 1024;
                if (i13 != 0) {
                }
                if ((i5 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            function13 = function1;
            i7 = i4 & 16;
            if (i7 != 0) {
            }
            function14 = function12;
            i8 = i4 & 32;
            if (i8 == 0) {
            }
            i9 = i4 & 64;
            if (i9 == 0) {
            }
            i10 = i4 & 128;
            if (i10 == 0) {
            }
            i11 = i4 & 256;
            if (i11 != 0) {
            }
            i12 = i11;
            if ((i2 & 805306368) == 0) {
            }
            i13 = i4 & 1024;
            if (i13 != 0) {
            }
            if ((i5 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        function13 = function1;
        i7 = i4 & 16;
        if (i7 != 0) {
        }
        function14 = function12;
        i8 = i4 & 32;
        if (i8 == 0) {
        }
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        i10 = i4 & 128;
        if (i10 == 0) {
        }
        i11 = i4 & 256;
        if (i11 != 0) {
        }
        i12 = i11;
        if ((i2 & 805306368) == 0) {
        }
        i13 = i4 & 1024;
        if (i13 != 0) {
        }
        if ((i5 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final int r0(int i2) {
        return fwk.e(i2);
    }

    public static final String s0(int i2) {
        return cwk.INSTANCE.b(i2);
    }

    public static final Unit t0(boolean z, MutableState mutableState, Modifier modifier, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function0 function03, boolean z2, MutableState mutableState2, Function0 function04, int i2, int i3, int i4, Composer composer, int i5) {
        q0(z, mutableState, modifier, function1, function12, function0, function02, function03, z2, mutableState2, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u0(SportHeadCardMainDataState sportHeadCardMainDataState, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        final SportHeadCardMainDataState sportHeadCardMainDataState2;
        int i4;
        Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Modifier.Companion companion;
        RowScopeInstance rowScopeInstance;
        int i5;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(970257915);
        if ((i2 & 6) == 0) {
            sportHeadCardMainDataState2 = sportHeadCardMainDataState;
            i4 = (composerStartRestartGroup.changedInstance(sportHeadCardMainDataState2) ? 4 : 2) | i2;
        } else {
            sportHeadCardMainDataState2 = sportHeadCardMainDataState;
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(970257915, i4, -1, "com.heytap.sports.record.details.cards.widget.SportNameRow (SportRecordHeaderCompose.kt:1212)");
                }
                int i7 = i4 >> 3;
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier4);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                String sportName = sportHeadCardMainDataState2.getSportName();
                long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_black_90alpha, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(14);
                FontFamily fontFamilyC = wyk.c(0, 1, null);
                int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                TextKt.m1514Text4IGK_g(sportName, SizeKt.m610widthInVpY3zN4$default(companion4, 0.0f, Dp.m4370constructorimpl(184), 1, null), jColorResource, sp, (FontStyle) null, (FontWeight) null, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 3120, 120752);
                composerStartRestartGroup = composerStartRestartGroup;
                if (sportHeadCardMainDataState2.getShowSportInfo()) {
                    companion = companion4;
                    rowScopeInstance = rowScopeInstance2;
                    i5 = 16;
                    composerStartRestartGroup.startReplaceGroup(-56425173);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-9990614);
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_record_info, composerStartRestartGroup, 0);
                    Modifier modifierO0 = O0(rowScopeInstance2.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(16)), companion2.getCenterVertically()), function0, composerStartRestartGroup, i7 & 112);
                    i5 = 16;
                    rowScopeInstance = rowScopeInstance2;
                    companion = companion4;
                    ImageKt.Image(painterPainterResource, (String) null, modifierO0, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (sportHeadCardMainDataState2.getShowBestRecord()) {
                    composerStartRestartGroup.startReplaceGroup(-56425173);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-9577074);
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_best_record, composerStartRestartGroup, 0), (String) null, rowScopeInstance.align(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(i5)), companion2.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.alk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordHeaderComposeKt.v0(sportHeadCardMainDataState2, modifier3, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & 147) == 146) {
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            int i72 = i4 >> 3;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement.Horizontal start2 = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion22 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(start2, companion22.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier4);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion32.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion32.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                String sportName2 = sportHeadCardMainDataState2.getSportName();
                long jColorResource2 = ColorResources_androidKt.colorResource(R$color.lib_base_black_90alpha, composerStartRestartGroup, 0);
                long sp2 = TextUnitKt.getSp(14);
                FontFamily fontFamilyC2 = wyk.c(0, 1, null);
                int iM4312getEllipsisgIe3tQ82 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                Modifier.Companion companion42 = Modifier.INSTANCE;
                TextKt.m1514Text4IGK_g(sportName2, SizeKt.m610widthInVpY3zN4$default(companion42, 0.0f, Dp.m4370constructorimpl(184), 1, null), jColorResource2, sp2, (FontStyle) null, (FontWeight) null, fontFamilyC2, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ82, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 3120, 120752);
                composerStartRestartGroup = composerStartRestartGroup;
                if (sportHeadCardMainDataState2.getShowSportInfo()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                if (sportHeadCardMainDataState2.getShowBestRecord()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier4;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit v0(SportHeadCardMainDataState sportHeadCardMainDataState, Modifier modifier, Function0 function0, int i2, int i3, Composer composer, int i4) {
        u0(sportHeadCardMainDataState, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void w0(final BoxScope boxScope, final MutableState<SportHeadCardMainDataState> mutableState, Composer composer, final int i2) {
        int i3;
        float f2;
        int i4;
        Modifier.Companion companion;
        Modifier.Companion companion2;
        int i5;
        float f3;
        Object obj;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-654635400);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mutableState) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-654635400, i3, -1, "com.heytap.sports.record.details.cards.widget.UserInfo (SportRecordHeaderCompose.kt:1001)");
            }
            float f4 = j;
            float f5 = h;
            float fM4370constructorimpl = Dp.m4370constructorimpl(f4 - f5);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Alignment.Companion companion4 = Alignment.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(boxScope.align(companion3, companion4.getTopEnd()), 0.0f, 0.0f, Dp.m4370constructorimpl(a + i), 0.0f, 11, null);
            Alignment.Horizontal end = companion4.getEnd();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(companion3, f), RoundedCornerShapeKt.getCircleShape()), sp3.g(composerStartRestartGroup, 0), null, 2, null);
            Alignment center = companion4.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion6 = Composer.INSTANCE;
            Unit unit = null;
            if (objRememberedValue == companion6.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            if (mutableState.getValue().getAvatar().length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-1519291705);
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                String avatar = mutableState.getValue().getAvatar();
                boolean zChangedInstance = ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == companion6.getEmpty()) {
                    objRememberedValue2 = new SportRecordHeaderComposeKt$UserInfo$1$1$1$1(context, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                EffectsKt.LaunchedEffect(avatar, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1558439962);
            }
            composerStartRestartGroup.endReplaceGroup();
            Bitmap bitmap = (Bitmap) mutableState2.getValue();
            ImageBitmap imageBitmapAsImageBitmap = bitmap != null ? AndroidImageBitmap_androidKt.asImageBitmap(bitmap) : null;
            if (imageBitmapAsImageBitmap == null) {
                composerStartRestartGroup.startReplaceGroup(-1518865456);
                composerStartRestartGroup.endReplaceGroup();
                f2 = fM4370constructorimpl;
                companion = companion3;
                i4 = 0;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1518865455);
                f2 = fM4370constructorimpl;
                i4 = 0;
                companion = companion3;
                ImageKt.m258Image5hnEew(imageBitmapAsImageBitmap, null, ClipKt.clip(SizeKt.m603size3ABfNKs(companion3, g), RoundedCornerShapeKt.getCircleShape()), null, null, 0.0f, null, 0, composerStartRestartGroup, 48, 248);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit2 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composerStartRestartGroup.startReplaceGroup(920844647);
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_avatar_def, composerStartRestartGroup, i4), (String) null, ClipKt.clip(SizeKt.m603size3ABfNKs(companion, g), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(920834789);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (mutableState.getValue().getNickname().length() > 0) {
                composerStartRestartGroup.startReplaceGroup(1003016708);
                Modifier.Companion companion7 = companion;
                companion2 = companion7;
                f3 = f5;
                Composer composer3 = composerStartRestartGroup;
                i5 = 962767424;
                TextKt.m1514Text4IGK_g(mutableState.getValue().getNickname(), PaddingKt.m558paddingqDBjuR0$default(companion7, 0.0f, f2, f5, 0.0f, 9, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_user_name, composerStartRestartGroup, i4), n, (FontStyle) null, (FontWeight) null, wyk.c(i4, 1, null), 0L, (TextDecoration) null, (TextAlign) null, o, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, r, composer3, 3120, 1575990, 54192);
                composerStartRestartGroup = composer3;
            } else {
                companion2 = companion;
                i5 = 962767424;
                f3 = f5;
                composerStartRestartGroup.startReplaceGroup(962767424);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (mutableState.getValue().getDeviceName().length() > 0) {
                composerStartRestartGroup.startReplaceGroup(1003604623);
                Composer composer4 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(mutableState.getValue().getDeviceName(), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, k, f3, 0.0f, 9, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, i4), p, (FontStyle) null, (FontWeight) null, wyk.e(i4, 1, null), 0L, (TextDecoration) null, (TextAlign) null, q, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, r, composer4, 3120, 1575990, 54192);
                composerStartRestartGroup = composer4;
                composerStartRestartGroup.endReplaceGroup();
                obj = null;
            } else {
                obj = null;
                composerStartRestartGroup.startReplaceGroup(i5);
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(mutableState.getValue().getEndTime(), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, k, f3, 0.0f, 9, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, i4), p, (FontStyle) null, (FontWeight) null, wyk.e(i4, 1, obj), 0L, (TextDecoration) null, (TextAlign) null, q, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, r, composer2, 3120, 1575990, 54192);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.llk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SportRecordHeaderComposeKt.x0(boxScope, mutableState, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit x0(BoxScope boxScope, MutableState mutableState, int i2, Composer composer, int i3) {
        w0(boxScope, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
