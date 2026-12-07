package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a\u0087\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0007¢\u0006\u0002\u0010+\u001a\u0091\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010,\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0007¢\u0006\u0002\u0010-\u001a\u0087\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0007¢\u0006\u0002\u0010.\u001a\u0091\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010,\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0007¢\u0006\u0002\u0010/\u001aÁ\u0001\u00100\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\t0\u0016¢\u0006\u0002\b\u00172\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\r¢\u0006\u0002\b\u00172\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0013\u00102\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0013\u00103\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0006\u0010\"\u001a\u00020\u00112\u0006\u00104\u001a\u0002052\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t0\r2\u0011\u00108\u001a\r\u0012\u0004\u0012\u00020\t0\u0016¢\u0006\u0002\b\u00172\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\u0010;\u001aZ\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002052\u0006\u00109\u001a\u00020:H\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001aZ\u0010G\u001a\u00020$2\u0006\u0010H\u001a\u00020$2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002052\u0006\u00109\u001a\u00020:H\u0002ø\u0001\u0000¢\u0006\u0004\bM\u0010F\u001a&\u0010N\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010O\u001a\u0002072\u0006\u00109\u001a\u00020:H\u0000ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a|\u0010R\u001a\u00020\t*\u00020S2\u0006\u0010T\u001a\u00020$2\u0006\u0010U\u001a\u00020$2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010Y\u001a\u00020W2\b\u0010Z\u001a\u0004\u0018\u00010W2\b\u0010[\u001a\u0004\u0018\u00010W2\u0006\u0010\\\u001a\u00020W2\u0006\u00104\u001a\u0002052\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010D\u001a\u0002052\u0006\u0010]\u001a\u00020^2\u0006\u00109\u001a\u00020:H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006_"}, d2 = {"BorderId", "", "OutlinedTextFieldInnerPadding", "Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "OutlinedTextFieldTopPadding", "getOutlinedTextFieldTopPadding", "()F", "OutlinedTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "OutlinedTextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "onLabelMeasured", "Landroidx/compose/ui/geometry/Size;", OutlinedTextFieldKt.BorderId, "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "calculateHeight", "leadingPlaceableHeight", "trailingPlaceableHeight", "textFieldPlaceableHeight", "labelPlaceableHeight", "placeholderPlaceableHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-O3s9Psw", "(IIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I", "calculateWidth", "leadingPlaceableWidth", "trailingPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "calculateWidth-O3s9Psw", "outlineCutout", "labelSize", "outlineCutout-12SF9DM", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/ui/Modifier;", "place", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "width", "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "borderPlaceable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,984:1\n74#2:985\n74#2:995\n74#2:1003\n74#2:1013\n74#2:1030\n25#3:986\n25#3:996\n25#3:1004\n25#3:1014\n83#3,3:1021\n456#3,8:1042\n464#3,3:1056\n456#3,8:1075\n464#3,3:1089\n467#3,3:1093\n456#3,8:1114\n464#3,3:1128\n467#3,3:1132\n456#3,8:1160\n464#3,3:1174\n467#3,3:1178\n456#3,8:1200\n464#3,3:1214\n467#3,3:1218\n467#3,3:1223\n1116#4,6:987\n1116#4,6:997\n1116#4,6:1005\n1116#4,6:1015\n1116#4,6:1024\n658#5:993\n646#5:994\n658#5:1011\n646#5:1012\n78#6,11:1031\n78#6,11:1064\n91#6:1096\n78#6,11:1103\n91#6:1135\n78#6,11:1149\n91#6:1181\n78#6,11:1189\n91#6:1221\n91#6:1226\n3737#7,6:1050\n3737#7,6:1083\n3737#7,6:1122\n3737#7,6:1168\n3737#7,6:1208\n69#8,5:1059\n74#8:1092\n78#8:1097\n69#8,5:1098\n74#8:1131\n78#8:1136\n68#8,6:1143\n74#8:1177\n78#8:1182\n68#8,6:1183\n74#8:1217\n78#8:1222\n58#9:1137\n58#9:1140\n51#9:1227\n154#10:1138\n211#10:1139\n154#10:1141\n211#10:1142\n154#10:1228\n154#10:1229\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt\n*L\n142#1:985\n233#1:995\n344#1:1003\n435#1:1013\n502#1:1030\n154#1:986\n244#1:996\n356#1:1004\n446#1:1014\n494#1:1021,3\n503#1:1042,8\n503#1:1056,3\n514#1:1075,8\n514#1:1089,3\n514#1:1093,3\n522#1:1114,8\n522#1:1128,3\n522#1:1132,3\n550#1:1160,8\n550#1:1174,3\n550#1:1178,3\n558#1:1200,8\n558#1:1214,3\n558#1:1218,3\n503#1:1223,3\n154#1:987,6\n244#1:997,6\n356#1:1005,6\n446#1:1015,6\n494#1:1024,6\n159#1:993\n159#1:994\n361#1:1011\n361#1:1012\n503#1:1031,11\n514#1:1064,11\n514#1:1096\n522#1:1103,11\n522#1:1135\n550#1:1149,11\n550#1:1181\n558#1:1189,11\n558#1:1221\n503#1:1226\n503#1:1050,6\n514#1:1083,6\n522#1:1122,6\n550#1:1168,6\n558#1:1208,6\n514#1:1059,5\n514#1:1092\n514#1:1097\n522#1:1098,5\n522#1:1131\n522#1:1136\n550#1:1143,6\n550#1:1177\n550#1:1182\n558#1:1183,6\n558#1:1217\n558#1:1222\n534#1:1137\n541#1:1140\n815#1:1227\n535#1:1138\n534#1:1139\n541#1:1141\n541#1:1142\n973#1:1228\n981#1:1229\n*E\n"})
/* loaded from: classes.dex */
public final class OutlinedTextFieldKt {

    @NotNull
    public static final String BorderId = "border";
    private static final float OutlinedTextFieldInnerPadding = Dp.m4370constructorimpl(4);
    private static final float OutlinedTextFieldTopPadding = Dp.m4370constructorimpl(8);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, @Nullable Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, @Nullable VisualTransformation visualTransformation, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z4, int i, int i2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Shape shape, @Nullable TextFieldColors textFieldColors, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        boolean z5;
        int i9;
        boolean z6;
        TextStyle textStyle2;
        int i10;
        Function2<? super Composer, ? super Integer, Unit> function25;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function26;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Modifier modifier3;
        TextStyle textStyle3;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Function2<? super Composer, ? super Integer, Unit> function28;
        Function2<? super Composer, ? super Integer, Unit> function29;
        KeyboardOptions keyboardOptions2;
        int i29;
        MutableInteractionSource mutableInteractionSource2;
        Shape small;
        int i30;
        Composer composer2;
        TextFieldColors textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
        boolean z7;
        boolean z8;
        TextStyle textStyle4;
        int i31;
        boolean z9;
        VisualTransformation visualTransformation2;
        KeyboardActions keyboardActions2;
        boolean z10;
        int i32;
        int i33;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        int i34;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        long jM3901getColor0d7_KjU;
        int i35;
        Modifier modifierM558paddingqDBjuR0$default;
        Composer composer3;
        final boolean z11;
        final VisualTransformation visualTransformation3;
        final TextFieldColors textFieldColors2;
        final boolean z12;
        final boolean z13;
        final int i36;
        final MutableInteractionSource mutableInteractionSource4;
        final Modifier modifier4;
        final TextStyle textStyle5;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        final Shape shape3;
        final KeyboardOptions keyboardOptions3;
        final int i37;
        final Function2<? super Composer, ? super Integer, Unit> function214;
        final KeyboardActions keyboardActions3;
        final boolean z14;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-621914704);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & 896) == 0) {
                    modifier2 = modifier;
                    i6 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i3 & 7168) == 0) {
                        z5 = z;
                        i6 |= composerStartRestartGroup.changed(z5) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                        z6 = z2;
                    } else {
                        z6 = z2;
                        if ((i3 & 57344) == 0) {
                            i6 |= composerStartRestartGroup.changed(z6) ? 16384 : 8192;
                        }
                    }
                    if ((i3 & 458752) != 0) {
                        textStyle2 = textStyle;
                        i6 |= ((i5 & 32) == 0 && composerStartRestartGroup.changed(textStyle2)) ? 131072 : 65536;
                    } else {
                        textStyle2 = textStyle;
                    }
                    i10 = i5 & 64;
                    if (i10 == 0) {
                        i6 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i3 & 3670016) == 0) {
                            i6 |= composerStartRestartGroup.changedInstance(function25) ? 1048576 : 524288;
                        }
                    }
                    i11 = i5 & 128;
                    if (i11 == 0) {
                        i6 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i3 & 29360128) == 0) {
                            i6 |= composerStartRestartGroup.changedInstance(function26) ? 8388608 : 4194304;
                        }
                    }
                    i12 = i5 & 256;
                    if (i12 == 0) {
                        i6 |= 100663296;
                    } else {
                        if ((i3 & 234881024) == 0) {
                            i13 = i12;
                            i6 |= composerStartRestartGroup.changedInstance(function23) ? 67108864 : 33554432;
                        }
                        i14 = i5 & 512;
                        if (i14 != 0) {
                            i6 |= 805306368;
                        } else {
                            if ((i3 & 1879048192) == 0) {
                                i15 = i14;
                                i6 |= composerStartRestartGroup.changedInstance(function24) ? 536870912 : 268435456;
                            }
                            i16 = i5 & 1024;
                            if (i16 == 0) {
                                i18 = i4 | 6;
                                i17 = i16;
                            } else if ((i4 & 14) == 0) {
                                i17 = i16;
                                i18 = i4 | (composerStartRestartGroup.changed(z3) ? 4 : 2);
                            } else {
                                i17 = i16;
                                i18 = i4;
                            }
                            i19 = i5 & 2048;
                            if (i19 == 0) {
                                i18 |= 48;
                                i20 = i19;
                            } else if ((i4 & 112) == 0) {
                                i20 = i19;
                                i18 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                            } else {
                                i20 = i19;
                            }
                            int i38 = i18;
                            i21 = i5 & 4096;
                            if (i21 == 0) {
                                i22 = i38 | RendererCapabilities.DECODER_SUPPORT_MASK;
                            } else {
                                int i39 = i38;
                                if ((i4 & 896) == 0) {
                                    i39 |= composerStartRestartGroup.changed(keyboardOptions) ? 256 : 128;
                                }
                                i22 = i39;
                            }
                            i23 = i5 & 8192;
                            if (i23 == 0) {
                                i24 = i22 | ConfigPackage.FRAME_SIZE_4;
                            } else {
                                int i40 = i22;
                                if ((i4 & 7168) == 0) {
                                    i24 = i40 | (composerStartRestartGroup.changed(keyboardActions) ? 2048 : 1024);
                                } else {
                                    i24 = i40;
                                }
                            }
                            i25 = i5 & 16384;
                            if (i25 != 0) {
                                if ((i4 & 57344) == 0) {
                                    i26 = i24 | (composerStartRestartGroup.changed(z4) ? 16384 : 8192);
                                }
                                if ((i4 & 458752) == 0) {
                                    i26 |= ((i5 & 32768) == 0 && composerStartRestartGroup.changed(i)) ? 131072 : 65536;
                                }
                                i27 = i5 & 65536;
                                if (i27 != 0) {
                                    i26 |= 1572864;
                                } else if ((i4 & 3670016) == 0) {
                                    i26 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                                }
                                i28 = i5 & 131072;
                                if (i28 != 0) {
                                    i26 |= 12582912;
                                } else if ((i4 & 29360128) == 0) {
                                    i26 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 8388608 : 4194304;
                                }
                                if ((i4 & 234881024) == 0) {
                                    i26 |= ((i5 & 262144) == 0 && composerStartRestartGroup.changed(shape)) ? 67108864 : 33554432;
                                }
                                if ((i4 & 1879048192) == 0) {
                                    i26 |= ((i5 & 524288) == 0 && composerStartRestartGroup.changed(textFieldColors)) ? 536870912 : 268435456;
                                }
                                if ((i6 & 1533916891) == 306783378 && (i26 & 1533916891) == 306783378 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    z14 = z3;
                                    visualTransformation3 = visualTransformation;
                                    z11 = z4;
                                    i36 = i;
                                    i37 = i2;
                                    mutableInteractionSource4 = mutableInteractionSource;
                                    shape3 = shape;
                                    textFieldColors2 = textFieldColors;
                                    composer3 = composerStartRestartGroup;
                                    z12 = z5;
                                    z13 = z6;
                                    textStyle5 = textStyle2;
                                    function211 = function25;
                                    function212 = function26;
                                    modifier4 = modifier2;
                                    function213 = function23;
                                    function214 = function24;
                                    keyboardOptions3 = keyboardOptions;
                                    keyboardActions3 = keyboardActions;
                                } else {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                        modifier3 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                                        boolean z15 = i8 == 0 ? true : z;
                                        if (i9 != 0) {
                                            z6 = false;
                                        }
                                        boolean z16 = z6;
                                        if ((i5 & 32) == 0) {
                                            i6 &= -458753;
                                            textStyle3 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                        } else {
                                            textStyle3 = textStyle2;
                                        }
                                        int i41 = i6;
                                        Function2<? super Composer, ? super Integer, Unit> function215 = i10 == 0 ? null : function25;
                                        function27 = i11 == 0 ? null : function26;
                                        function28 = i13 == 0 ? null : function23;
                                        function29 = i15 == 0 ? null : function24;
                                        boolean z17 = i17 == 0 ? false : z3;
                                        VisualTransformation none = i20 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                        keyboardOptions2 = i21 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                        KeyboardActions keyboardActions4 = i23 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                        boolean z18 = i25 == 0 ? false : z4;
                                        if ((32768 & i5) == 0) {
                                            i26 &= -458753;
                                            i29 = z18 ? 1 : Integer.MAX_VALUE;
                                        } else {
                                            i29 = i;
                                        }
                                        int i42 = i27 == 0 ? 1 : i2;
                                        if (i28 == 0) {
                                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                                            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                            }
                                            composerStartRestartGroup.endReplaceableGroup();
                                            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                        } else {
                                            mutableInteractionSource2 = mutableInteractionSource;
                                        }
                                        if ((262144 & i5) == 0) {
                                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                            i30 = i26 & (-234881025);
                                        } else {
                                            small = shape;
                                            i30 = i26;
                                        }
                                        if ((i5 & 524288) == 0) {
                                            composer2 = composerStartRestartGroup;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1497outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, 48, 2097151);
                                            i34 = i30 & (-1879048193);
                                            z7 = z15;
                                            z8 = z16;
                                            textStyle4 = textStyle3;
                                            i31 = i41;
                                            function25 = function215;
                                            z9 = z17;
                                            visualTransformation2 = none;
                                            keyboardActions2 = keyboardActions4;
                                            z10 = z18;
                                            i32 = i29;
                                            i33 = i42;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                            shape2 = small;
                                        } else {
                                            composer2 = composerStartRestartGroup;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                            z7 = z15;
                                            z8 = z16;
                                            textStyle4 = textStyle3;
                                            i31 = i41;
                                            function25 = function215;
                                            z9 = z17;
                                            visualTransformation2 = none;
                                            keyboardActions2 = keyboardActions4;
                                            z10 = z18;
                                            i32 = i29;
                                            i33 = i42;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                            shape2 = small;
                                            i34 = i30;
                                        }
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        if ((i5 & 32) != 0) {
                                            i6 &= -458753;
                                        }
                                        if ((32768 & i5) != 0) {
                                            i26 &= -458753;
                                        }
                                        if ((262144 & i5) != 0) {
                                            i26 &= -234881025;
                                        }
                                        if ((i5 & 524288) != 0) {
                                            i26 &= -1879048193;
                                        }
                                        function28 = function23;
                                        function29 = function24;
                                        visualTransformation2 = visualTransformation;
                                        keyboardOptions2 = keyboardOptions;
                                        keyboardActions2 = keyboardActions;
                                        z10 = z4;
                                        mutableInteractionSource3 = mutableInteractionSource;
                                        textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                        composer2 = composerStartRestartGroup;
                                        z8 = z6;
                                        i31 = i6;
                                        textStyle4 = textStyle2;
                                        function27 = function26;
                                        modifier3 = modifier2;
                                        i34 = i26;
                                        z7 = z;
                                        z9 = z3;
                                        i32 = i;
                                        i33 = i2;
                                        shape2 = shape;
                                    }
                                    composer2.endDefaults();
                                    boolean z19 = z8;
                                    if (ComposerKt.isTraceInProgress()) {
                                        function210 = function25;
                                    } else {
                                        function210 = function25;
                                        ComposerKt.traceEventStart(-621914704, i31, i34, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:156)");
                                    }
                                    composer2.startReplaceableGroup(1961395303);
                                    jM3901getColor0d7_KjU = textStyle4.m3901getColor0d7_KjU();
                                    if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                        jM3901getColor0d7_KjU = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.textColor(z7, composer2, ((i31 >> 9) & 14) | ((i34 >> 24) & 112)).getValue().m2069unboximpl();
                                    }
                                    long j = jM3901getColor0d7_KjU;
                                    composer2.endReplaceableGroup();
                                    TextStyle textStyleMerge = textStyle4.merge(new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                    if (function210 == null) {
                                        i35 = i34;
                                        modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SemanticsModifierKt.semantics(modifier3, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.2
                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                invoke2(semanticsPropertyReceiver);
                                                return Unit.INSTANCE;
                                            }
                                        }), 0.0f, OutlinedTextFieldTopPadding, 0.0f, 0.0f, 13, null);
                                    } else {
                                        i35 = i34;
                                        modifierM558paddingqDBjuR0$default = modifier3;
                                    }
                                    int i43 = (i35 >> 24) & 112;
                                    int i44 = i31;
                                    TextStyle textStyle6 = textStyle4;
                                    Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.backgroundColor(z7, composer2, ((i31 >> 9) & 14) | i43).getValue().m2069unboximpl(), shape2), z9, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6));
                                    TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                                    Modifier modifier5 = modifier3;
                                    final TextFieldColors textFieldColors3 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                    final boolean z20 = z9;
                                    final boolean z21 = z7;
                                    final Shape shape4 = shape2;
                                    final boolean z22 = z10;
                                    final VisualTransformation visualTransformation4 = visualTransformation2;
                                    final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                                    final Function2<? super Composer, ? super Integer, Unit> function216 = function27;
                                    final Function2<? super Composer, ? super Integer, Unit> function217 = function28;
                                    final Function2<? super Composer, ? super Integer, Unit> function218 = function29;
                                    Function2<? super Composer, ? super Integer, Unit> function219 = function210;
                                    int i45 = i35 << 12;
                                    Composer composer4 = composer2;
                                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                                    BasicTextFieldKt.BasicTextField(str, function1, SizeKt.m587defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, textFieldDefaults.m1494getMinWidthD9Ej5fM(), textFieldDefaults.m1493getMinHeightD9Ej5fM()), z7, z19, textStyleMerge, keyboardOptions4, keyboardActions2, z10, i32, i33, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, new SolidColor(textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.cursorColor(z9, composer2, (i35 & 14) | i43).getValue().m2069unboximpl(), null), ComposableLambdaKt.composableLambda(composer2, 1710364390, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function220, Composer composer5, Integer num) {
                                            invoke((Function2<? super Composer, ? super Integer, Unit>) function220, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @Composable
                                        @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                        public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function220, @Nullable Composer composer5, int i46) {
                                            int i47;
                                            if ((i46 & 14) == 0) {
                                                i47 = i46 | (composer5.changedInstance(function220) ? 4 : 2);
                                            } else {
                                                i47 = i46;
                                            }
                                            if ((i47 & 91) == 18 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1710364390, i47, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:194)");
                                            }
                                            TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                            int i48 = i47;
                                            String str2 = str;
                                            final boolean z23 = z21;
                                            boolean z24 = z22;
                                            VisualTransformation visualTransformation5 = visualTransformation4;
                                            final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                                            final boolean z25 = z20;
                                            Function2<Composer, Integer, Unit> function221 = function210;
                                            Function2<Composer, Integer, Unit> function222 = function216;
                                            Function2<Composer, Integer, Unit> function223 = function217;
                                            Function2<Composer, Integer, Unit> function224 = function218;
                                            final TextFieldColors textFieldColors4 = textFieldColors3;
                                            final Shape shape5 = shape4;
                                            textFieldDefaults2.OutlinedTextFieldDecorationBox(str2, function220, z23, z24, visualTransformation5, mutableInteractionSource6, z25, function221, function222, function223, function224, textFieldColors4, null, ComposableLambdaKt.composableLambda(composer5, -1823843281, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.3.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                                    invoke(composer6, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer6, int i49) {
                                                    if ((i49 & 11) == 2 && composer6.getSkipping()) {
                                                        composer6.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1823843281, i49, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:208)");
                                                    }
                                                    TextFieldDefaults.INSTANCE.m1491BorderBoxnbWgWpA(z23, z25, mutableInteractionSource6, textFieldColors4, shape5, 0.0f, 0.0f, composer6, 12582912, 96);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), composer5, (i48 << 3) & 112, 27648, 4096);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), composer4, (i44 & 64638) | (i45 & 3670016) | (i45 & 29360128) | (234881024 & i45) | (i45 & 1879048192), ((i35 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i35 & 112) | ((i35 >> 12) & 7168), 4096);
                                    composer3 = composer4;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    VisualTransformation visualTransformation5 = visualTransformation2;
                                    z11 = z10;
                                    visualTransformation3 = visualTransformation5;
                                    textFieldColors2 = textFieldColors3;
                                    z12 = z7;
                                    z13 = z19;
                                    i36 = i32;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    modifier4 = modifier5;
                                    textStyle5 = textStyle6;
                                    function211 = function219;
                                    function212 = function27;
                                    function213 = function28;
                                    shape3 = shape4;
                                    keyboardOptions3 = keyboardOptions4;
                                    i37 = i33;
                                    function214 = function29;
                                    keyboardActions3 = keyboardActions2;
                                    z14 = z20;
                                }
                                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.4
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                            invoke(composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(@Nullable Composer composer5, int i46) {
                                            OutlinedTextFieldKt.OutlinedTextField(str, function1, modifier4, z12, z13, textStyle5, function211, function212, function213, function214, z14, visualTransformation3, keyboardOptions3, keyboardActions3, z11, i36, i37, mutableInteractionSource4, shape3, textFieldColors2, composer5, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i24 |= 24576;
                            i26 = i24;
                            if ((i4 & 458752) == 0) {
                            }
                            i27 = i5 & 65536;
                            if (i27 != 0) {
                            }
                            i28 = i5 & 131072;
                            if (i28 != 0) {
                            }
                            if ((i4 & 234881024) == 0) {
                            }
                            if ((i4 & 1879048192) == 0) {
                            }
                            if ((i6 & 1533916891) == 306783378) {
                                composerStartRestartGroup.startDefaults();
                                if ((i3 & 1) != 0) {
                                    if (i7 == 0) {
                                    }
                                    if (i8 == 0) {
                                    }
                                    if (i9 != 0) {
                                    }
                                    boolean z162 = z6;
                                    if ((i5 & 32) == 0) {
                                    }
                                    int i412 = i6;
                                    if (i10 == 0) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    if (i13 == 0) {
                                    }
                                    if (i15 == 0) {
                                    }
                                    if (i17 == 0) {
                                    }
                                    if (i20 == 0) {
                                    }
                                    if (i21 == 0) {
                                    }
                                    if (i23 == 0) {
                                    }
                                    if (i25 == 0) {
                                    }
                                    if ((32768 & i5) == 0) {
                                    }
                                    if (i27 == 0) {
                                    }
                                    if (i28 == 0) {
                                    }
                                    if ((262144 & i5) == 0) {
                                    }
                                    if ((i5 & 524288) == 0) {
                                    }
                                    composer2.endDefaults();
                                    boolean z192 = z8;
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    composer2.startReplaceableGroup(1961395303);
                                    jM3901getColor0d7_KjU = textStyle4.m3901getColor0d7_KjU();
                                    if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                    }
                                    long j2 = jM3901getColor0d7_KjU;
                                    composer2.endReplaceableGroup();
                                    TextStyle textStyleMerge2 = textStyle4.merge(new TextStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                    if (function210 == null) {
                                    }
                                    int i432 = (i35 >> 24) & 112;
                                    int i442 = i31;
                                    TextStyle textStyle62 = textStyle4;
                                    Modifier modifierDefaultErrorSemantics2 = TextFieldImplKt.defaultErrorSemantics(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.backgroundColor(z7, composer2, ((i31 >> 9) & 14) | i432).getValue().m2069unboximpl(), shape2), z9, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6));
                                    TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                    Modifier modifier52 = modifier3;
                                    final TextFieldColors textFieldColors32 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                    final boolean z202 = z9;
                                    final boolean z212 = z7;
                                    final Shape shape42 = shape2;
                                    final boolean z222 = z10;
                                    final VisualTransformation visualTransformation42 = visualTransformation2;
                                    final MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                    final Function2<? super Composer, ? super Integer, Unit> function2162 = function27;
                                    final Function2<? super Composer, ? super Integer, Unit> function2172 = function28;
                                    final Function2<? super Composer, ? super Integer, Unit> function2182 = function29;
                                    Function2<? super Composer, ? super Integer, Unit> function2192 = function210;
                                    int i452 = i35 << 12;
                                    Composer composer42 = composer2;
                                    KeyboardOptions keyboardOptions42 = keyboardOptions2;
                                    BasicTextFieldKt.BasicTextField(str, function1, SizeKt.m587defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics2, textFieldDefaults2.m1494getMinWidthD9Ej5fM(), textFieldDefaults2.m1493getMinHeightD9Ej5fM()), z7, z192, textStyleMerge2, keyboardOptions42, keyboardActions2, z10, i32, i33, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, new SolidColor(textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.cursorColor(z9, composer2, (i35 & 14) | i432).getValue().m2069unboximpl(), null), ComposableLambdaKt.composableLambda(composer2, 1710364390, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function220, Composer composer5, Integer num) {
                                            invoke((Function2<? super Composer, ? super Integer, Unit>) function220, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @Composable
                                        @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                        public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function220, @Nullable Composer composer5, int i46) {
                                            int i47;
                                            if ((i46 & 14) == 0) {
                                                i47 = i46 | (composer5.changedInstance(function220) ? 4 : 2);
                                            } else {
                                                i47 = i46;
                                            }
                                            if ((i47 & 91) == 18 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1710364390, i47, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:194)");
                                            }
                                            TextFieldDefaults textFieldDefaults22 = TextFieldDefaults.INSTANCE;
                                            int i48 = i47;
                                            String str2 = str;
                                            final boolean z23 = z212;
                                            boolean z24 = z222;
                                            VisualTransformation visualTransformation52 = visualTransformation42;
                                            final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource52;
                                            final boolean z25 = z202;
                                            Function2<Composer, Integer, Unit> function221 = function210;
                                            Function2<Composer, Integer, Unit> function222 = function2162;
                                            Function2<Composer, Integer, Unit> function223 = function2172;
                                            Function2<Composer, Integer, Unit> function224 = function2182;
                                            final TextFieldColors textFieldColors4 = textFieldColors32;
                                            final Shape shape5 = shape42;
                                            textFieldDefaults22.OutlinedTextFieldDecorationBox(str2, function220, z23, z24, visualTransformation52, mutableInteractionSource6, z25, function221, function222, function223, function224, textFieldColors4, null, ComposableLambdaKt.composableLambda(composer5, -1823843281, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.3.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                                    invoke(composer6, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer6, int i49) {
                                                    if ((i49 & 11) == 2 && composer6.getSkipping()) {
                                                        composer6.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1823843281, i49, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:208)");
                                                    }
                                                    TextFieldDefaults.INSTANCE.m1491BorderBoxnbWgWpA(z23, z25, mutableInteractionSource6, textFieldColors4, shape5, 0.0f, 0.0f, composer6, 12582912, 96);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), composer5, (i48 << 3) & 112, 27648, 4096);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), composer42, (i442 & 64638) | (i452 & 3670016) | (i452 & 29360128) | (234881024 & i452) | (i452 & 1879048192), ((i35 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i35 & 112) | ((i35 >> 12) & 7168), 4096);
                                    composer3 = composer42;
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    VisualTransformation visualTransformation52 = visualTransformation2;
                                    z11 = z10;
                                    visualTransformation3 = visualTransformation52;
                                    textFieldColors2 = textFieldColors32;
                                    z12 = z7;
                                    z13 = z192;
                                    i36 = i32;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    modifier4 = modifier52;
                                    textStyle5 = textStyle62;
                                    function211 = function2192;
                                    function212 = function27;
                                    function213 = function28;
                                    shape3 = shape42;
                                    keyboardOptions3 = keyboardOptions42;
                                    i37 = i33;
                                    function214 = function29;
                                    keyboardActions3 = keyboardActions2;
                                    z14 = z202;
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i15 = i14;
                        i16 = i5 & 1024;
                        if (i16 == 0) {
                        }
                        i19 = i5 & 2048;
                        if (i19 == 0) {
                        }
                        int i382 = i18;
                        i21 = i5 & 4096;
                        if (i21 == 0) {
                        }
                        i23 = i5 & 8192;
                        if (i23 == 0) {
                        }
                        i25 = i5 & 16384;
                        if (i25 != 0) {
                        }
                        i26 = i24;
                        if ((i4 & 458752) == 0) {
                        }
                        i27 = i5 & 65536;
                        if (i27 != 0) {
                        }
                        i28 = i5 & 131072;
                        if (i28 != 0) {
                        }
                        if ((i4 & 234881024) == 0) {
                        }
                        if ((i4 & 1879048192) == 0) {
                        }
                        if ((i6 & 1533916891) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i13 = i12;
                    i14 = i5 & 512;
                    if (i14 != 0) {
                    }
                    i15 = i14;
                    i16 = i5 & 1024;
                    if (i16 == 0) {
                    }
                    i19 = i5 & 2048;
                    if (i19 == 0) {
                    }
                    int i3822 = i18;
                    i21 = i5 & 4096;
                    if (i21 == 0) {
                    }
                    i23 = i5 & 8192;
                    if (i23 == 0) {
                    }
                    i25 = i5 & 16384;
                    if (i25 != 0) {
                    }
                    i26 = i24;
                    if ((i4 & 458752) == 0) {
                    }
                    i27 = i5 & 65536;
                    if (i27 != 0) {
                    }
                    i28 = i5 & 131072;
                    if (i28 != 0) {
                    }
                    if ((i4 & 234881024) == 0) {
                    }
                    if ((i4 & 1879048192) == 0) {
                    }
                    if ((i6 & 1533916891) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                z5 = z;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                if ((i3 & 458752) != 0) {
                }
                i10 = i5 & 64;
                if (i10 == 0) {
                }
                i11 = i5 & 128;
                if (i11 == 0) {
                }
                i12 = i5 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i5 & 512;
                if (i14 != 0) {
                }
                i15 = i14;
                i16 = i5 & 1024;
                if (i16 == 0) {
                }
                i19 = i5 & 2048;
                if (i19 == 0) {
                }
                int i38222 = i18;
                i21 = i5 & 4096;
                if (i21 == 0) {
                }
                i23 = i5 & 8192;
                if (i23 == 0) {
                }
                i25 = i5 & 16384;
                if (i25 != 0) {
                }
                i26 = i24;
                if ((i4 & 458752) == 0) {
                }
                i27 = i5 & 65536;
                if (i27 != 0) {
                }
                i28 = i5 & 131072;
                if (i28 != 0) {
                }
                if ((i4 & 234881024) == 0) {
                }
                if ((i4 & 1879048192) == 0) {
                }
                if ((i6 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            modifier2 = modifier;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            z5 = z;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            if ((i3 & 458752) != 0) {
            }
            i10 = i5 & 64;
            if (i10 == 0) {
            }
            i11 = i5 & 128;
            if (i11 == 0) {
            }
            i12 = i5 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i5 & 512;
            if (i14 != 0) {
            }
            i15 = i14;
            i16 = i5 & 1024;
            if (i16 == 0) {
            }
            i19 = i5 & 2048;
            if (i19 == 0) {
            }
            int i382222 = i18;
            i21 = i5 & 4096;
            if (i21 == 0) {
            }
            i23 = i5 & 8192;
            if (i23 == 0) {
            }
            i25 = i5 & 16384;
            if (i25 != 0) {
            }
            i26 = i24;
            if ((i4 & 458752) == 0) {
            }
            i27 = i5 & 65536;
            if (i27 != 0) {
            }
            i28 = i5 & 131072;
            if (i28 != 0) {
            }
            if ((i4 & 234881024) == 0) {
            }
            if ((i4 & 1879048192) == 0) {
            }
            if ((i6 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        modifier2 = modifier;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        z5 = z;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        if ((i3 & 458752) != 0) {
        }
        i10 = i5 & 64;
        if (i10 == 0) {
        }
        i11 = i5 & 128;
        if (i11 == 0) {
        }
        i12 = i5 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i5 & 512;
        if (i14 != 0) {
        }
        i15 = i14;
        i16 = i5 & 1024;
        if (i16 == 0) {
        }
        i19 = i5 & 2048;
        if (i19 == 0) {
        }
        int i3822222 = i18;
        i21 = i5 & 4096;
        if (i21 == 0) {
        }
        i23 = i5 & 8192;
        if (i23 == 0) {
        }
        i25 = i5 & 16384;
        if (i25 != 0) {
        }
        i26 = i24;
        if ((i4 & 458752) == 0) {
        }
        i27 = i5 & 65536;
        if (i27 != 0) {
        }
        i28 = i5 & 131072;
        if (i28 != 0) {
        }
        if ((i4 & 234881024) == 0) {
        }
        if ((i4 & 1879048192) == 0) {
        }
        if ((i6 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void OutlinedTextFieldLayout(@NotNull Modifier modifier, @NotNull final Function2<? super Composer, ? super Integer, Unit> function2, @Nullable final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, @Nullable final Function2<? super Composer, ? super Integer, Unit> function22, @Nullable final Function2<? super Composer, ? super Integer, Unit> function23, @Nullable final Function2<? super Composer, ? super Integer, Unit> function24, final boolean z, final float f, @NotNull final Function1<? super Size, Unit> function1, @NotNull final Function2<? super Composer, ? super Integer, Unit> function25, @NotNull final PaddingValues paddingValues, @Nullable Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2049536174);
        if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = i | (composerStartRestartGroup.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((1879048192 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function25) ? 536870912 : 268435456;
        }
        int i5 = i3;
        int i6 = (i2 & 14) == 0 ? i2 | (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) : i2;
        if ((i5 & 1533916891) == 306783378 && (i6 & 11) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2049536174, i5, i6, "androidx.compose.material.OutlinedTextFieldLayout (OutlinedTextField.kt:492)");
            }
            Object[] objArr = {function1, Boolean.valueOf(z), Float.valueOf(f), paddingValues};
            composerStartRestartGroup.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (int i7 = 0; i7 < 4; i7++) {
                zChanged |= composerStartRestartGroup.changed(objArr[i7]);
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new OutlinedTextFieldMeasurePolicy(function1, z, f, paddingValues);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = (OutlinedTextFieldMeasurePolicy) objRememberedValue;
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            Updater.m1590setimpl(composerM1583constructorimpl, outlinedTextFieldMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            function25.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 27) & 14));
            composerStartRestartGroup.startReplaceableGroup(1169918334);
            if (function23 != null) {
                Modifier modifierThen = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.LeadingId).then(TextFieldImplKt.getIconDefaultSizeModifier());
                Alignment center = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierThen);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                function23.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 12) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1169918619);
            if (function24 != null) {
                Modifier modifierThen2 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.TrailingId).then(TextFieldImplKt.getIconDefaultSizeModifier());
                Alignment center2 = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierThen2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                function24.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 15) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            float fCalculateStartPadding = PaddingKt.calculateStartPadding(paddingValues, layoutDirection);
            float fCalculateEndPadding = PaddingKt.calculateEndPadding(paddingValues, layoutDirection);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (function23 != null) {
                i4 = 0;
                fCalculateStartPadding = Dp.m4370constructorimpl(RangesKt.coerceAtLeast(Dp.m4370constructorimpl(fCalculateStartPadding - TextFieldImplKt.getHorizontalIconPadding()), Dp.m4370constructorimpl(0)));
            } else {
                i4 = 0;
            }
            float f2 = fCalculateStartPadding;
            if (function24 != null) {
                fCalculateEndPadding = Dp.m4370constructorimpl(RangesKt.coerceAtLeast(Dp.m4370constructorimpl(fCalculateEndPadding - TextFieldImplKt.getHorizontalIconPadding()), Dp.m4370constructorimpl(i4)));
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, f2, 0.0f, fCalculateEndPadding, 0.0f, 10, null);
            composerStartRestartGroup.startReplaceableGroup(1169919630);
            if (function3 != null) {
                function3.invoke(LayoutIdKt.layoutId(companion2, TextFieldImplKt.PlaceholderId).then(modifierM558paddingqDBjuR0$default), composerStartRestartGroup, Integer.valueOf((i5 >> 3) & 112));
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierThen3 = LayoutIdKt.layoutId(companion2, TextFieldImplKt.TextFieldId).then(modifierM558paddingqDBjuR0$default);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), true, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierThen3);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 3) & 14));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-614207693);
            if (function22 != null) {
                Modifier modifierLayoutId = LayoutIdKt.layoutId(companion2, TextFieldImplKt.LabelId);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierLayoutId);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy4, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                function22.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 9) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextFieldLayout.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i8) {
                    OutlinedTextFieldKt.OutlinedTextFieldLayout(modifier3, function2, function3, function22, function23, function24, z, f, function1, function25, paddingValues, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateHeight-O3s9Psw, reason: not valid java name */
    public static final int m1394calculateHeightO3s9Psw(int i, int i2, int i3, int i4, int i5, float f, long j, float f2, PaddingValues paddingValues) {
        int iMax = Math.max(i3, Math.max(i5, MathHelpersKt.lerp(i4, 0, f)));
        float top = paddingValues.getTop() * f2;
        return Math.max(Constraints.m4327getMinHeightimpl(j), Math.max(i, Math.max(i2, MathKt.roundToInt(MathHelpersKt.lerp(top, Math.max(top, i4 / 2.0f), f) + iMax + (paddingValues.getBottom() * f2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateWidth-O3s9Psw, reason: not valid java name */
    public static final int m1395calculateWidthO3s9Psw(int i, int i2, int i3, int i4, int i5, float f, long j, float f2, PaddingValues paddingValues) {
        int iMax = i + Math.max(i3, Math.max(MathHelpersKt.lerp(i4, 0, f), i5)) + i2;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return Math.max(iMax, Math.max(MathKt.roundToInt((i4 + (Dp.m4370constructorimpl(paddingValues.mo505calculateLeftPaddingu2uoSUM(layoutDirection) + paddingValues.mo506calculateRightPaddingu2uoSUM(layoutDirection)) * f2)) * f), Constraints.m4328getMinWidthimpl(j)));
    }

    public static final float getOutlinedTextFieldTopPadding() {
        return OutlinedTextFieldTopPadding;
    }

    @NotNull
    /* renamed from: outlineCutout-12SF9DM, reason: not valid java name */
    public static final Modifier m1396outlineCutout12SF9DM(@NotNull Modifier modifier, final long j, @NotNull final PaddingValues paddingValues) {
        return DrawModifierKt.drawWithContent(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$outlineCutout$1

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LayoutDirection.values().length];
                    try {
                        iArr[LayoutDirection.Rtl.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ContentDrawScope contentDrawScope) {
                float fM1887getWidthimpl = Size.m1887getWidthimpl(j);
                if (fM1887getWidthimpl <= 0.0f) {
                    contentDrawScope.drawContent();
                    return;
                }
                float fMo305toPx0680j_4 = contentDrawScope.mo305toPx0680j_4(OutlinedTextFieldKt.OutlinedTextFieldInnerPadding);
                float fMo305toPx0680j_42 = contentDrawScope.mo305toPx0680j_4(paddingValues.mo505calculateLeftPaddingu2uoSUM(contentDrawScope.getLayoutDirection())) - fMo305toPx0680j_4;
                float f = 2;
                float fM1887getWidthimpl2 = fM1887getWidthimpl + fMo305toPx0680j_42 + (fMo305toPx0680j_4 * f);
                LayoutDirection layoutDirection = contentDrawScope.getLayoutDirection();
                int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                float fM1887getWidthimpl3 = iArr[layoutDirection.ordinal()] == 1 ? Size.m1887getWidthimpl(contentDrawScope.mo2602getSizeNHjbRc()) - fM1887getWidthimpl2 : RangesKt.coerceAtLeast(fMo305toPx0680j_42, 0.0f);
                if (iArr[contentDrawScope.getLayoutDirection().ordinal()] == 1) {
                    fM1887getWidthimpl2 = Size.m1887getWidthimpl(contentDrawScope.mo2602getSizeNHjbRc()) - RangesKt.coerceAtLeast(fMo305toPx0680j_42, 0.0f);
                }
                float f2 = fM1887getWidthimpl2;
                float fM1884getHeightimpl = Size.m1884getHeightimpl(j);
                float f3 = (-fM1884getHeightimpl) / f;
                float f4 = fM1884getHeightimpl / f;
                int iM2047getDifferencertfAjoo = ClipOp.INSTANCE.m2047getDifferencertfAjoo();
                DrawContext drawContext = contentDrawScope.getDrawContext();
                long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
                drawContext.getCanvas().save();
                drawContext.getTransform().mo2530clipRectN_I0leg(fM1887getWidthimpl3, f3, f2, f4, iM2047getDifferencertfAjoo);
                contentDrawScope.drawContent();
                drawContext.getCanvas().restore();
                drawContext.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void place(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, Placeable placeable6, float f, boolean z, float f2, LayoutDirection layoutDirection, PaddingValues paddingValues) {
        int iRoundToInt = MathKt.roundToInt(paddingValues.getTop() * f2);
        int iRoundToInt2 = MathKt.roundToInt(PaddingKt.calculateStartPadding(paddingValues, layoutDirection) * f2);
        float horizontalIconPadding = TextFieldImplKt.getHorizontalIconPadding() * f2;
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, Alignment.INSTANCE.getCenterVertically().align(placeable.getHeight(), i), 0.0f, 4, null);
        }
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i2 - placeable2.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i), 0.0f, 4, null);
        }
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, MathKt.roundToInt(placeable == null ? 0.0f : (TextFieldImplKt.widthOrZero(placeable) - horizontalIconPadding) * (1 - f)) + iRoundToInt2, MathHelpersKt.lerp(z ? Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i) : iRoundToInt, -(placeable4.getHeight() / 2), f), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, TextFieldImplKt.widthOrZero(placeable), Math.max(z ? Alignment.INSTANCE.getCenterVertically().align(placeable3.getHeight(), i) : iRoundToInt, TextFieldImplKt.heightOrZero(placeable4) / 2), 0.0f, 4, null);
        if (placeable5 != null) {
            if (z) {
                iRoundToInt = Alignment.INSTANCE.getCenterVertically().align(placeable5.getHeight(), i);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, TextFieldImplKt.widthOrZero(placeable), Math.max(iRoundToInt, TextFieldImplKt.heightOrZero(placeable4) / 2), 0.0f, 4, null);
        }
        Placeable.PlacementScope.m3375place70tqf50$default(placementScope, placeable6, IntOffset.INSTANCE.m4508getZeronOccac(), 0.0f, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void OutlinedTextField(final String str, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        TextStyle textStyle2;
        int i9;
        Function2 function25;
        int i10;
        Function2 function26;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        TextStyle textStyle3;
        MutableInteractionSource mutableInteractionSource2;
        Shape small;
        Composer composer2;
        TextFieldColors textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
        Modifier modifier3;
        boolean z7;
        boolean z8;
        int i28;
        Function2 function27;
        Function2 function28;
        Function2 function29;
        boolean z9;
        VisualTransformation visualTransformation2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        boolean z10;
        int i29;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        int i30;
        final Modifier modifier4;
        final boolean z11;
        final boolean z12;
        final TextStyle textStyle4;
        final Function2 function210;
        final Function2 function211;
        final Function2 function212;
        final Function2 function213;
        final boolean z13;
        final VisualTransformation visualTransformation3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean z14;
        final int i31;
        final MutableInteractionSource mutableInteractionSource4;
        final Shape shape3;
        final TextFieldColors textFieldColors2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2099955827);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & 896) == 0) {
                    modifier2 = modifier;
                    i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i2 & 7168) == 0) {
                        z5 = z;
                        i5 |= composerStartRestartGroup.changed(z5) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        z6 = z2;
                    } else {
                        z6 = z2;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(z6) ? 16384 : 8192;
                        }
                    }
                    if ((i2 & 458752) != 0) {
                        textStyle2 = textStyle;
                        i5 |= ((i4 & 32) == 0 && composerStartRestartGroup.changed(textStyle2)) ? 131072 : 65536;
                    } else {
                        textStyle2 = textStyle;
                    }
                    i9 = i4 & 64;
                    if (i9 == 0) {
                        i5 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changedInstance(function25) ? 1048576 : 524288;
                        }
                    }
                    i10 = i4 & 128;
                    if (i10 == 0) {
                        i5 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i2 & 29360128) == 0) {
                            i5 |= composerStartRestartGroup.changedInstance(function26) ? 8388608 : 4194304;
                        }
                    }
                    i11 = i4 & 256;
                    if (i11 == 0) {
                        i5 |= 100663296;
                    } else {
                        if ((i2 & 234881024) == 0) {
                            i12 = i11;
                            i5 |= composerStartRestartGroup.changedInstance(function23) ? 67108864 : 33554432;
                        }
                        i13 = i4 & 512;
                        if (i13 != 0) {
                            i5 |= 805306368;
                        } else {
                            if ((i2 & 1879048192) == 0) {
                                i14 = i13;
                                i5 |= composerStartRestartGroup.changedInstance(function24) ? 536870912 : 268435456;
                            }
                            i15 = i4 & 1024;
                            if (i15 == 0) {
                                i17 = i3 | 6;
                                i16 = i15;
                            } else if ((i3 & 14) == 0) {
                                i16 = i15;
                                i17 = i3 | (composerStartRestartGroup.changed(z3) ? 4 : 2);
                            } else {
                                i16 = i15;
                                i17 = i3;
                            }
                            i18 = i4 & 2048;
                            if (i18 == 0) {
                                i17 |= 48;
                                i19 = i18;
                            } else if ((i3 & 112) == 0) {
                                i19 = i18;
                                i17 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                            } else {
                                i19 = i18;
                            }
                            int i32 = i17;
                            i20 = i4 & 4096;
                            if (i20 == 0) {
                                i21 = i32 | RendererCapabilities.DECODER_SUPPORT_MASK;
                            } else {
                                int i33 = i32;
                                if ((i3 & 896) == 0) {
                                    i33 |= composerStartRestartGroup.changed(keyboardOptions) ? 256 : 128;
                                }
                                i21 = i33;
                            }
                            i22 = i4 & 8192;
                            if (i22 == 0) {
                                i23 = i21 | ConfigPackage.FRAME_SIZE_4;
                            } else {
                                int i34 = i21;
                                if ((i3 & 7168) == 0) {
                                    i23 = i34 | (composerStartRestartGroup.changed(keyboardActions) ? 2048 : 1024);
                                } else {
                                    i23 = i34;
                                }
                            }
                            i24 = i4 & 16384;
                            if (i24 != 0) {
                                if ((i3 & 57344) == 0) {
                                    i25 = i23 | (composerStartRestartGroup.changed(z4) ? 16384 : 8192);
                                }
                                i26 = i4 & 32768;
                                if (i26 != 0) {
                                    i25 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                } else if ((i3 & 458752) == 0) {
                                    i25 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
                                }
                                i27 = i4 & 65536;
                                if (i27 != 0) {
                                    i25 |= 1572864;
                                } else if ((i3 & 3670016) == 0) {
                                    i25 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
                                }
                                if ((i3 & 29360128) == 0) {
                                    i25 |= ((i4 & 131072) == 0 && composerStartRestartGroup.changed(shape)) ? 8388608 : 4194304;
                                }
                                if ((i3 & 234881024) == 0) {
                                    i25 |= ((i4 & 262144) == 0 && composerStartRestartGroup.changed(textFieldColors)) ? 67108864 : 33554432;
                                }
                                if ((i5 & 1533916891) == 306783378 && (i25 & 191739611) == 38347922 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    z13 = z3;
                                    visualTransformation3 = visualTransformation;
                                    z14 = z4;
                                    i31 = i;
                                    mutableInteractionSource4 = mutableInteractionSource;
                                    shape3 = shape;
                                    textFieldColors2 = textFieldColors;
                                    composer2 = composerStartRestartGroup;
                                    z11 = z5;
                                    z12 = z6;
                                    textStyle4 = textStyle2;
                                    function210 = function25;
                                    function211 = function26;
                                    modifier4 = modifier2;
                                    function212 = function23;
                                    function213 = function24;
                                    keyboardOptions3 = keyboardOptions;
                                    keyboardActions3 = keyboardActions;
                                } else {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        if ((i4 & 32) != 0) {
                                            i5 &= -458753;
                                        }
                                        if ((i4 & 131072) != 0) {
                                            i25 &= -29360129;
                                        }
                                        if ((262144 & i4) != 0) {
                                            i25 &= -234881025;
                                        }
                                        function28 = function23;
                                        visualTransformation2 = visualTransformation;
                                        keyboardActions2 = keyboardActions;
                                        z10 = z4;
                                        i29 = i;
                                        mutableInteractionSource3 = mutableInteractionSource;
                                        shape2 = shape;
                                        textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                        composer2 = composerStartRestartGroup;
                                        z8 = z6;
                                        i28 = i5;
                                        function27 = function26;
                                        modifier3 = modifier2;
                                        i30 = i25;
                                        function29 = function24;
                                        z9 = z3;
                                        keyboardOptions2 = keyboardOptions;
                                        z7 = z5;
                                    } else {
                                        Modifier modifier5 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                                        boolean z15 = i7 == 0 ? true : z5;
                                        boolean z16 = i8 == 0 ? false : z6;
                                        if ((i4 & 32) == 0) {
                                            i5 &= -458753;
                                            textStyle3 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                        } else {
                                            textStyle3 = textStyle2;
                                        }
                                        int i35 = i5;
                                        Function2 function214 = i9 == 0 ? null : function25;
                                        Function2 function215 = i10 == 0 ? null : function26;
                                        Function2 function216 = i12 == 0 ? null : function23;
                                        Function2 function217 = i14 == 0 ? null : function24;
                                        boolean z17 = i16 == 0 ? false : z3;
                                        VisualTransformation none = i19 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                        KeyboardOptions keyboardOptions4 = i20 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                        KeyboardActions keyboardActions4 = i22 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                        boolean z18 = i24 == 0 ? false : z4;
                                        int i36 = i26 == 0 ? Integer.MAX_VALUE : i;
                                        if (i27 == 0) {
                                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                                            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                            }
                                            composerStartRestartGroup.endReplaceableGroup();
                                            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                        } else {
                                            mutableInteractionSource2 = mutableInteractionSource;
                                        }
                                        if ((i4 & 131072) == 0) {
                                            i25 &= -29360129;
                                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                        } else {
                                            small = shape;
                                        }
                                        int i37 = i25;
                                        if ((262144 & i4) == 0) {
                                            composer2 = composerStartRestartGroup;
                                            modifier3 = modifier5;
                                            z7 = z15;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1497outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 48, 2097151);
                                            i30 = i37 & (-234881025);
                                            z8 = z16;
                                            textStyle2 = textStyle3;
                                            i28 = i35;
                                            function25 = function214;
                                            function27 = function215;
                                            function28 = function216;
                                            function29 = function217;
                                            z9 = z17;
                                            visualTransformation2 = none;
                                            keyboardOptions2 = keyboardOptions4;
                                            keyboardActions2 = keyboardActions4;
                                            z10 = z18;
                                            i29 = i36;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                            shape2 = small;
                                        } else {
                                            composer2 = composerStartRestartGroup;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                            modifier3 = modifier5;
                                            z7 = z15;
                                            z8 = z16;
                                            textStyle2 = textStyle3;
                                            i28 = i35;
                                            function25 = function214;
                                            function27 = function215;
                                            function28 = function216;
                                            function29 = function217;
                                            z9 = z17;
                                            visualTransformation2 = none;
                                            keyboardOptions2 = keyboardOptions4;
                                            keyboardActions2 = keyboardActions4;
                                            z10 = z18;
                                            i29 = i36;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                            shape2 = small;
                                            i30 = i37;
                                        }
                                    }
                                    composer2.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2099955827, i28, i30, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:246)");
                                    }
                                    int i38 = i28 & 2147483646;
                                    int i39 = (i30 & 14) | 1572864 | (i30 & 112) | (i30 & 896) | (i30 & 7168) | (i30 & 57344) | (i30 & 458752);
                                    int i40 = i30 << 3;
                                    OutlinedTextField(str, (Function1<? super String, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions2, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs, composer2, i38, i39 | (29360128 & i40) | (234881024 & i40) | (i40 & 1879048192), 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    modifier4 = modifier3;
                                    z11 = z7;
                                    z12 = z8;
                                    textStyle4 = textStyle2;
                                    function210 = function25;
                                    function211 = function27;
                                    function212 = function28;
                                    function213 = function29;
                                    z13 = z9;
                                    visualTransformation3 = visualTransformation2;
                                    keyboardOptions3 = keyboardOptions2;
                                    keyboardActions3 = keyboardActions2;
                                    z14 = z10;
                                    i31 = i29;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    shape3 = shape2;
                                    textFieldColors2 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.6
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(@Nullable Composer composer3, int i41) {
                                            OutlinedTextFieldKt.OutlinedTextField(str, function1, modifier4, z11, z12, textStyle4, function210, function211, function212, function213, z13, visualTransformation3, keyboardOptions3, keyboardActions3, z14, i31, mutableInteractionSource4, shape3, textFieldColors2, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i23 |= 24576;
                            i25 = i23;
                            i26 = i4 & 32768;
                            if (i26 != 0) {
                            }
                            i27 = i4 & 65536;
                            if (i27 != 0) {
                            }
                            if ((i3 & 29360128) == 0) {
                            }
                            if ((i3 & 234881024) == 0) {
                            }
                            if ((i5 & 1533916891) == 306783378) {
                                composerStartRestartGroup.startDefaults();
                                if ((i2 & 1) == 0) {
                                    if (i6 == 0) {
                                    }
                                    if (i7 == 0) {
                                    }
                                    if (i8 == 0) {
                                    }
                                    if ((i4 & 32) == 0) {
                                    }
                                    int i352 = i5;
                                    if (i9 == 0) {
                                    }
                                    if (i10 == 0) {
                                    }
                                    if (i12 == 0) {
                                    }
                                    if (i14 == 0) {
                                    }
                                    if (i16 == 0) {
                                    }
                                    if (i19 == 0) {
                                    }
                                    if (i20 == 0) {
                                    }
                                    if (i22 == 0) {
                                    }
                                    if (i24 == 0) {
                                    }
                                    if (i26 == 0) {
                                    }
                                    if (i27 == 0) {
                                    }
                                    if ((i4 & 131072) == 0) {
                                    }
                                    int i372 = i25;
                                    if ((262144 & i4) == 0) {
                                    }
                                    composer2.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    int i382 = i28 & 2147483646;
                                    int i392 = (i30 & 14) | 1572864 | (i30 & 112) | (i30 & 896) | (i30 & 7168) | (i30 & 57344) | (i30 & 458752);
                                    int i402 = i30 << 3;
                                    OutlinedTextField(str, (Function1<? super String, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions2, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs, composer2, i382, i392 | (29360128 & i402) | (234881024 & i402) | (i402 & 1879048192), 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    modifier4 = modifier3;
                                    z11 = z7;
                                    z12 = z8;
                                    textStyle4 = textStyle2;
                                    function210 = function25;
                                    function211 = function27;
                                    function212 = function28;
                                    function213 = function29;
                                    z13 = z9;
                                    visualTransformation3 = visualTransformation2;
                                    keyboardOptions3 = keyboardOptions2;
                                    keyboardActions3 = keyboardActions2;
                                    z14 = z10;
                                    i31 = i29;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    shape3 = shape2;
                                    textFieldColors2 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i14 = i13;
                        i15 = i4 & 1024;
                        if (i15 == 0) {
                        }
                        i18 = i4 & 2048;
                        if (i18 == 0) {
                        }
                        int i322 = i17;
                        i20 = i4 & 4096;
                        if (i20 == 0) {
                        }
                        i22 = i4 & 8192;
                        if (i22 == 0) {
                        }
                        i24 = i4 & 16384;
                        if (i24 != 0) {
                        }
                        i25 = i23;
                        i26 = i4 & 32768;
                        if (i26 != 0) {
                        }
                        i27 = i4 & 65536;
                        if (i27 != 0) {
                        }
                        if ((i3 & 29360128) == 0) {
                        }
                        if ((i3 & 234881024) == 0) {
                        }
                        if ((i5 & 1533916891) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i12 = i11;
                    i13 = i4 & 512;
                    if (i13 != 0) {
                    }
                    i14 = i13;
                    i15 = i4 & 1024;
                    if (i15 == 0) {
                    }
                    i18 = i4 & 2048;
                    if (i18 == 0) {
                    }
                    int i3222 = i17;
                    i20 = i4 & 4096;
                    if (i20 == 0) {
                    }
                    i22 = i4 & 8192;
                    if (i22 == 0) {
                    }
                    i24 = i4 & 16384;
                    if (i24 != 0) {
                    }
                    i25 = i23;
                    i26 = i4 & 32768;
                    if (i26 != 0) {
                    }
                    i27 = i4 & 65536;
                    if (i27 != 0) {
                    }
                    if ((i3 & 29360128) == 0) {
                    }
                    if ((i3 & 234881024) == 0) {
                    }
                    if ((i5 & 1533916891) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                z5 = z;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                if ((i2 & 458752) != 0) {
                }
                i9 = i4 & 64;
                if (i9 == 0) {
                }
                i10 = i4 & 128;
                if (i10 == 0) {
                }
                i11 = i4 & 256;
                if (i11 == 0) {
                }
                i12 = i11;
                i13 = i4 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i4 & 1024;
                if (i15 == 0) {
                }
                i18 = i4 & 2048;
                if (i18 == 0) {
                }
                int i32222 = i17;
                i20 = i4 & 4096;
                if (i20 == 0) {
                }
                i22 = i4 & 8192;
                if (i22 == 0) {
                }
                i24 = i4 & 16384;
                if (i24 != 0) {
                }
                i25 = i23;
                i26 = i4 & 32768;
                if (i26 != 0) {
                }
                i27 = i4 & 65536;
                if (i27 != 0) {
                }
                if ((i3 & 29360128) == 0) {
                }
                if ((i3 & 234881024) == 0) {
                }
                if ((i5 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            modifier2 = modifier;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            z5 = z;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            if ((i2 & 458752) != 0) {
            }
            i9 = i4 & 64;
            if (i9 == 0) {
            }
            i10 = i4 & 128;
            if (i10 == 0) {
            }
            i11 = i4 & 256;
            if (i11 == 0) {
            }
            i12 = i11;
            i13 = i4 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i4 & 1024;
            if (i15 == 0) {
            }
            i18 = i4 & 2048;
            if (i18 == 0) {
            }
            int i322222 = i17;
            i20 = i4 & 4096;
            if (i20 == 0) {
            }
            i22 = i4 & 8192;
            if (i22 == 0) {
            }
            i24 = i4 & 16384;
            if (i24 != 0) {
            }
            i25 = i23;
            i26 = i4 & 32768;
            if (i26 != 0) {
            }
            i27 = i4 & 65536;
            if (i27 != 0) {
            }
            if ((i3 & 29360128) == 0) {
            }
            if ((i3 & 234881024) == 0) {
            }
            if ((i5 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        modifier2 = modifier;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        z5 = z;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        if ((i2 & 458752) != 0) {
        }
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        i10 = i4 & 128;
        if (i10 == 0) {
        }
        i11 = i4 & 256;
        if (i11 == 0) {
        }
        i12 = i11;
        i13 = i4 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i4 & 1024;
        if (i15 == 0) {
        }
        i18 = i4 & 2048;
        if (i18 == 0) {
        }
        int i3222222 = i17;
        i20 = i4 & 4096;
        if (i20 == 0) {
        }
        i22 = i4 & 8192;
        if (i22 == 0) {
        }
        i24 = i4 & 16384;
        if (i24 != 0) {
        }
        i25 = i23;
        i26 = i4 & 32768;
        if (i26 != 0) {
        }
        i27 = i4 & 65536;
        if (i27 != 0) {
        }
        if ((i3 & 29360128) == 0) {
        }
        if ((i3 & 234881024) == 0) {
        }
        if ((i5 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:330:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(@NotNull final TextFieldValue textFieldValue, @NotNull final Function1<? super TextFieldValue, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, @Nullable Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, @Nullable VisualTransformation visualTransformation, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z4, int i, int i2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Shape shape, @Nullable TextFieldColors textFieldColors, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        boolean z5;
        int i9;
        boolean z6;
        TextStyle textStyle2;
        int i10;
        Function2<? super Composer, ? super Integer, Unit> function25;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function26;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Function2<? super Composer, ? super Integer, Unit> function28;
        Function2<? super Composer, ? super Integer, Unit> function29;
        KeyboardOptions keyboardOptions2;
        int i27;
        KeyboardActions keyboardActions2;
        int i28;
        MutableInteractionSource mutableInteractionSource2;
        Shape outlinedTextFieldShape;
        Composer composer2;
        TextFieldColors textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
        KeyboardActions keyboardActions3;
        boolean z7;
        boolean z8;
        TextStyle textStyle3;
        int i29;
        boolean z9;
        VisualTransformation visualTransformation2;
        boolean z10;
        int i30;
        int i31;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        int i32;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        long jM3901getColor0d7_KjU;
        TextStyle textStyle4;
        Modifier modifierM558paddingqDBjuR0$default;
        Composer composer3;
        final boolean z11;
        final VisualTransformation visualTransformation3;
        final TextStyle textStyle5;
        final TextFieldColors textFieldColors2;
        final boolean z12;
        final boolean z13;
        final int i33;
        final MutableInteractionSource mutableInteractionSource4;
        final Modifier modifier4;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        final Shape shape3;
        final KeyboardOptions keyboardOptions3;
        final int i34;
        final Function2<? super Composer, ? super Integer, Unit> function214;
        final KeyboardActions keyboardActions4;
        final boolean z14;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(237745923);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(textFieldValue) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & 896) == 0) {
                    modifier2 = modifier;
                    i6 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i8 = i5 & 8;
                int i35 = 1024;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i3 & 7168) == 0) {
                        z5 = z;
                        i6 |= composerStartRestartGroup.changed(z5) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                        z6 = z2;
                    } else {
                        z6 = z2;
                        if ((i3 & 57344) == 0) {
                            i6 |= composerStartRestartGroup.changed(z6) ? 16384 : 8192;
                        }
                    }
                    if ((i3 & 458752) != 0) {
                        textStyle2 = textStyle;
                        i6 |= ((i5 & 32) == 0 && composerStartRestartGroup.changed(textStyle2)) ? 131072 : 65536;
                    } else {
                        textStyle2 = textStyle;
                    }
                    i10 = i5 & 64;
                    if (i10 == 0) {
                        i6 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i3 & 3670016) == 0) {
                            i6 |= composerStartRestartGroup.changedInstance(function25) ? 1048576 : 524288;
                        }
                    }
                    i11 = i5 & 128;
                    if (i11 == 0) {
                        i6 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i3 & 29360128) == 0) {
                            i6 |= composerStartRestartGroup.changedInstance(function26) ? 8388608 : 4194304;
                        }
                    }
                    i12 = i5 & 256;
                    if (i12 == 0) {
                        i6 |= 100663296;
                    } else {
                        if ((i3 & 234881024) == 0) {
                            i13 = i12;
                            i6 |= composerStartRestartGroup.changedInstance(function23) ? 67108864 : 33554432;
                        }
                        i14 = i5 & 512;
                        if (i14 != 0) {
                            i6 |= 805306368;
                        } else {
                            if ((i3 & 1879048192) == 0) {
                                i15 = i14;
                                i6 |= composerStartRestartGroup.changedInstance(function24) ? 536870912 : 268435456;
                            }
                            i16 = i5 & 1024;
                            if (i16 == 0) {
                                i18 = i4 | 6;
                                i17 = i16;
                            } else if ((i4 & 14) == 0) {
                                i17 = i16;
                                i18 = i4 | (composerStartRestartGroup.changed(z3) ? 4 : 2);
                            } else {
                                i17 = i16;
                                i18 = i4;
                            }
                            i19 = i5 & 2048;
                            if (i19 == 0) {
                                i18 |= 48;
                                i20 = i19;
                            } else if ((i4 & 112) == 0) {
                                i20 = i19;
                                i18 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                            } else {
                                i20 = i19;
                            }
                            int i36 = i18;
                            i21 = i5 & 4096;
                            if (i21 == 0) {
                                i22 = i36 | RendererCapabilities.DECODER_SUPPORT_MASK;
                            } else {
                                i22 = i36;
                                if ((i4 & 896) == 0) {
                                    i22 |= composerStartRestartGroup.changed(keyboardOptions) ? 256 : 128;
                                }
                                if ((i4 & 7168) == 0) {
                                    if ((i5 & 8192) == 0 && composerStartRestartGroup.changed(keyboardActions)) {
                                        i35 = 2048;
                                    }
                                    i22 |= i35;
                                }
                                int i37 = i22;
                                i23 = i5 & 16384;
                                if (i23 == 0) {
                                    if ((i4 & 57344) == 0) {
                                        i24 = i37 | (composerStartRestartGroup.changed(z4) ? 16384 : 8192);
                                    }
                                    if ((i4 & 458752) == 0) {
                                        i24 |= ((i5 & 32768) == 0 && composerStartRestartGroup.changed(i)) ? 131072 : 65536;
                                    }
                                    i25 = i5 & 65536;
                                    if (i25 == 0) {
                                        i24 |= 1572864;
                                    } else if ((i4 & 3670016) == 0) {
                                        i24 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                                    }
                                    i26 = i5 & 131072;
                                    if (i26 == 0) {
                                        i24 |= 12582912;
                                    } else if ((i4 & 29360128) == 0) {
                                        i24 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 8388608 : 4194304;
                                    }
                                    if ((i4 & 234881024) == 0) {
                                        i24 |= ((i5 & 262144) == 0 && composerStartRestartGroup.changed(shape)) ? 67108864 : 33554432;
                                    }
                                    if ((i4 & 1879048192) == 0) {
                                        i24 |= ((i5 & 524288) == 0 && composerStartRestartGroup.changed(textFieldColors)) ? 536870912 : 268435456;
                                    }
                                    int i38 = i24;
                                    if ((i6 & 1533916891) != 306783378 && (1533916891 & i38) == 306783378 && composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        z14 = z3;
                                        visualTransformation3 = visualTransformation;
                                        z11 = z4;
                                        i33 = i;
                                        i34 = i2;
                                        mutableInteractionSource4 = mutableInteractionSource;
                                        shape3 = shape;
                                        textFieldColors2 = textFieldColors;
                                        composer3 = composerStartRestartGroup;
                                        z12 = z5;
                                        z13 = z6;
                                        textStyle5 = textStyle2;
                                        function211 = function25;
                                        function212 = function26;
                                        modifier4 = modifier2;
                                        function213 = function23;
                                        function214 = function24;
                                        keyboardOptions3 = keyboardOptions;
                                        keyboardActions4 = keyboardActions;
                                    } else {
                                        composerStartRestartGroup.startDefaults();
                                        if ((i3 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i5 & 32) != 0) {
                                                i6 &= -458753;
                                            }
                                            if ((i5 & 8192) != 0) {
                                                i38 &= -7169;
                                            }
                                            if ((32768 & i5) != 0) {
                                                i38 &= -458753;
                                            }
                                            if ((262144 & i5) != 0) {
                                                i38 &= -234881025;
                                            }
                                            if ((i5 & 524288) != 0) {
                                                i38 &= -1879048193;
                                            }
                                            z8 = z2;
                                            function28 = function23;
                                            function29 = function24;
                                            z9 = z3;
                                            visualTransformation2 = visualTransformation;
                                            keyboardOptions2 = keyboardOptions;
                                            keyboardActions3 = keyboardActions;
                                            z10 = z4;
                                            mutableInteractionSource3 = mutableInteractionSource;
                                            shape2 = shape;
                                            composer2 = composerStartRestartGroup;
                                            i29 = i6;
                                            function27 = function26;
                                            modifier3 = modifier2;
                                            z7 = z;
                                            i30 = i;
                                            i31 = i2;
                                            i32 = i38;
                                            textStyle3 = textStyle2;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                        } else {
                                            modifier3 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                                            boolean z15 = i8 == 0 ? true : z;
                                            boolean z16 = i9 == 0 ? false : z2;
                                            if ((i5 & 32) != 0) {
                                                textStyle2 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                                i6 &= -458753;
                                            }
                                            int i39 = i6;
                                            TextStyle textStyle6 = textStyle2;
                                            Function2<? super Composer, ? super Integer, Unit> function215 = i10 == 0 ? null : function25;
                                            function27 = i11 == 0 ? null : function26;
                                            function28 = i13 == 0 ? null : function23;
                                            function29 = i15 == 0 ? null : function24;
                                            boolean z17 = i17 == 0 ? false : z3;
                                            VisualTransformation none = i20 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                            keyboardOptions2 = i21 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                            if ((i5 & 8192) == 0) {
                                                i27 = i38 & (-7169);
                                                keyboardActions2 = new KeyboardActions(null, null, null, null, null, null, 63, null);
                                            } else {
                                                i27 = i38;
                                                keyboardActions2 = keyboardActions;
                                            }
                                            boolean z18 = i23 == 0 ? false : z4;
                                            if ((32768 & i5) == 0) {
                                                i27 &= -458753;
                                                i28 = z18 ? 1 : Integer.MAX_VALUE;
                                            } else {
                                                i28 = i;
                                            }
                                            int i40 = i25 == 0 ? 1 : i2;
                                            if (i26 == 0) {
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                            } else {
                                                mutableInteractionSource2 = mutableInteractionSource;
                                            }
                                            if ((262144 & i5) == 0) {
                                                i27 &= -234881025;
                                                outlinedTextFieldShape = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(composerStartRestartGroup, 6);
                                            } else {
                                                outlinedTextFieldShape = shape;
                                            }
                                            int i41 = i27;
                                            if ((i5 & 524288) == 0) {
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1497outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, 48, 2097151);
                                                i32 = i41 & (-1879048193);
                                                z7 = z15;
                                                z8 = z16;
                                                textStyle3 = textStyle6;
                                                i29 = i39;
                                                function25 = function215;
                                                z9 = z17;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = outlinedTextFieldShape;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                                keyboardActions3 = keyboardActions2;
                                                z7 = z15;
                                                z8 = z16;
                                                textStyle3 = textStyle6;
                                                i29 = i39;
                                                function25 = function215;
                                                z9 = z17;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = outlinedTextFieldShape;
                                                i32 = i41;
                                            }
                                        }
                                        composer2.endDefaults();
                                        boolean z19 = z8;
                                        if (ComposerKt.isTraceInProgress()) {
                                            function210 = function25;
                                        } else {
                                            function210 = function25;
                                            ComposerKt.traceEventStart(237745923, i29, i32, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:358)");
                                        }
                                        composer2.startReplaceableGroup(1961404947);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                            jM3901getColor0d7_KjU = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.textColor(z7, composer2, ((i29 >> 9) & 14) | ((i32 >> 24) & 112)).getValue().m2069unboximpl();
                                        }
                                        long j = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge = textStyle3.merge(new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        if (function210 == null) {
                                            textStyle4 = textStyle3;
                                            modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SemanticsModifierKt.semantics(modifier3, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.8
                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                    invoke2(semanticsPropertyReceiver);
                                                    return Unit.INSTANCE;
                                                }
                                            }), 0.0f, OutlinedTextFieldTopPadding, 0.0f, 0.0f, 13, null);
                                        } else {
                                            textStyle4 = textStyle3;
                                            modifierM558paddingqDBjuR0$default = modifier3;
                                        }
                                        int i42 = (i32 >> 24) & 112;
                                        Modifier modifier5 = modifier3;
                                        Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.backgroundColor(z7, composer2, ((i29 >> 9) & 14) | i42).getValue().m2069unboximpl(), shape2), z9, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6));
                                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                                        int i43 = i32;
                                        final boolean z20 = z9;
                                        final Shape shape4 = shape2;
                                        final boolean z21 = z7;
                                        final TextFieldColors textFieldColors3 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                        final boolean z22 = z10;
                                        final VisualTransformation visualTransformation4 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function216 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function217 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function218 = function29;
                                        Function2<? super Composer, ? super Integer, Unit> function219 = function210;
                                        int i44 = i43 << 12;
                                        int i45 = ((i43 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i43 & 112) | ((i43 >> 12) & 7168);
                                        Composer composer4 = composer2;
                                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, SizeKt.m587defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, textFieldDefaults.m1494getMinWidthD9Ej5fM(), textFieldDefaults.m1493getMinHeightD9Ej5fM()), z7, z19, textStyleMerge, keyboardOptions4, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, new SolidColor(textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.cursorColor(z9, composer2, (i32 & 14) | i42).getValue().m2069unboximpl(), null), ComposableLambdaKt.composableLambda(composer2, -1001528775, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.9
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function220, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function220, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function220, @Nullable Composer composer5, int i46) {
                                                int i47;
                                                if ((i46 & 14) == 0) {
                                                    i47 = i46 | (composer5.changedInstance(function220) ? 4 : 2);
                                                } else {
                                                    i47 = i46;
                                                }
                                                if ((i47 & 91) == 18 && composer5.getSkipping()) {
                                                    composer5.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1001528775, i47, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:396)");
                                                }
                                                TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                                String text = textFieldValue.getText();
                                                final boolean z23 = z21;
                                                boolean z24 = z22;
                                                VisualTransformation visualTransformation5 = visualTransformation4;
                                                final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                                                final boolean z25 = z20;
                                                Function2<Composer, Integer, Unit> function221 = function210;
                                                Function2<Composer, Integer, Unit> function222 = function216;
                                                Function2<Composer, Integer, Unit> function223 = function217;
                                                Function2<Composer, Integer, Unit> function224 = function218;
                                                final TextFieldColors textFieldColors4 = textFieldColors3;
                                                final Shape shape5 = shape4;
                                                textFieldDefaults2.OutlinedTextFieldDecorationBox(text, function220, z23, z24, visualTransformation5, mutableInteractionSource6, z25, function221, function222, function223, function224, textFieldColors4, null, ComposableLambdaKt.composableLambda(composer5, -753611134, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.9.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                                        invoke(composer6, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                    @Composable
                                                    public final void invoke(@Nullable Composer composer6, int i48) {
                                                        if ((i48 & 11) == 2 && composer6.getSkipping()) {
                                                            composer6.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-753611134, i48, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:410)");
                                                        }
                                                        TextFieldDefaults.INSTANCE.m1491BorderBoxnbWgWpA(z23, z25, mutableInteractionSource6, textFieldColors4, shape5, 0.0f, 0.0f, composer6, 12582912, 96);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }), composer5, (i47 << 3) & 112, 27648, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer4, (i29 & 64638) | (i44 & 3670016) | (i44 & 29360128) | (234881024 & i44) | (i44 & 1879048192), i45, 4096);
                                        composer3 = composer4;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        VisualTransformation visualTransformation5 = visualTransformation2;
                                        z11 = z10;
                                        visualTransformation3 = visualTransformation5;
                                        textStyle5 = textStyle4;
                                        textFieldColors2 = textFieldColors3;
                                        z12 = z7;
                                        z13 = z19;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        modifier4 = modifier5;
                                        function211 = function219;
                                        function212 = function27;
                                        function213 = function28;
                                        shape3 = shape4;
                                        keyboardOptions3 = keyboardOptions4;
                                        i34 = i31;
                                        function214 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z14 = z20;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.10
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                invoke(composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(@Nullable Composer composer5, int i46) {
                                                OutlinedTextFieldKt.OutlinedTextField(textFieldValue, function1, modifier4, z12, z13, textStyle5, function211, function212, function213, function214, z14, visualTransformation3, keyboardOptions3, keyboardActions4, z11, i33, i34, mutableInteractionSource4, shape3, textFieldColors2, composer5, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i37 |= 24576;
                                i24 = i37;
                                if ((i4 & 458752) == 0) {
                                }
                                i25 = i5 & 65536;
                                if (i25 == 0) {
                                }
                                i26 = i5 & 131072;
                                if (i26 == 0) {
                                }
                                if ((i4 & 234881024) == 0) {
                                }
                                if ((i4 & 1879048192) == 0) {
                                }
                                int i382 = i24;
                                if ((i6 & 1533916891) != 306783378) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i3 & 1) == 0) {
                                        if (i7 == 0) {
                                        }
                                        if (i8 == 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if ((i5 & 32) != 0) {
                                        }
                                        int i392 = i6;
                                        TextStyle textStyle62 = textStyle2;
                                        if (i10 == 0) {
                                        }
                                        if (i11 == 0) {
                                        }
                                        if (i13 == 0) {
                                        }
                                        if (i15 == 0) {
                                        }
                                        if (i17 == 0) {
                                        }
                                        if (i20 == 0) {
                                        }
                                        if (i21 == 0) {
                                        }
                                        if ((i5 & 8192) == 0) {
                                        }
                                        if (i23 == 0) {
                                        }
                                        if ((32768 & i5) == 0) {
                                        }
                                        if (i25 == 0) {
                                        }
                                        if (i26 == 0) {
                                        }
                                        if ((262144 & i5) == 0) {
                                        }
                                        int i412 = i27;
                                        if ((i5 & 524288) == 0) {
                                        }
                                        composer2.endDefaults();
                                        boolean z192 = z8;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composer2.startReplaceableGroup(1961404947);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                        }
                                        long j2 = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge2 = textStyle3.merge(new TextStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        if (function210 == null) {
                                        }
                                        int i422 = (i32 >> 24) & 112;
                                        Modifier modifier52 = modifier3;
                                        Modifier modifierDefaultErrorSemantics2 = TextFieldImplKt.defaultErrorSemantics(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.backgroundColor(z7, composer2, ((i29 >> 9) & 14) | i422).getValue().m2069unboximpl(), shape2), z9, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6));
                                        TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                        int i432 = i32;
                                        final boolean z202 = z9;
                                        final Shape shape42 = shape2;
                                        final boolean z212 = z7;
                                        final TextFieldColors textFieldColors32 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                        final boolean z222 = z10;
                                        final VisualTransformation visualTransformation42 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function2162 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function2172 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function2182 = function29;
                                        Function2<? super Composer, ? super Integer, Unit> function2192 = function210;
                                        int i442 = i432 << 12;
                                        int i452 = ((i432 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i432 & 112) | ((i432 >> 12) & 7168);
                                        Composer composer42 = composer2;
                                        KeyboardOptions keyboardOptions42 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, SizeKt.m587defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics2, textFieldDefaults2.m1494getMinWidthD9Ej5fM(), textFieldDefaults2.m1493getMinHeightD9Ej5fM()), z7, z192, textStyleMerge2, keyboardOptions42, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, new SolidColor(textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs.cursorColor(z9, composer2, (i32 & 14) | i422).getValue().m2069unboximpl(), null), ComposableLambdaKt.composableLambda(composer2, -1001528775, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.9
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function220, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function220, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function220, @Nullable Composer composer5, int i46) {
                                                int i47;
                                                if ((i46 & 14) == 0) {
                                                    i47 = i46 | (composer5.changedInstance(function220) ? 4 : 2);
                                                } else {
                                                    i47 = i46;
                                                }
                                                if ((i47 & 91) == 18 && composer5.getSkipping()) {
                                                    composer5.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1001528775, i47, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:396)");
                                                }
                                                TextFieldDefaults textFieldDefaults22 = TextFieldDefaults.INSTANCE;
                                                String text = textFieldValue.getText();
                                                final boolean z23 = z212;
                                                boolean z24 = z222;
                                                VisualTransformation visualTransformation52 = visualTransformation42;
                                                final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource52;
                                                final boolean z25 = z202;
                                                Function2<Composer, Integer, Unit> function221 = function210;
                                                Function2<Composer, Integer, Unit> function222 = function2162;
                                                Function2<Composer, Integer, Unit> function223 = function2172;
                                                Function2<Composer, Integer, Unit> function224 = function2182;
                                                final TextFieldColors textFieldColors4 = textFieldColors32;
                                                final Shape shape5 = shape42;
                                                textFieldDefaults22.OutlinedTextFieldDecorationBox(text, function220, z23, z24, visualTransformation52, mutableInteractionSource6, z25, function221, function222, function223, function224, textFieldColors4, null, ComposableLambdaKt.composableLambda(composer5, -753611134, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.9.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                                        invoke(composer6, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                    @Composable
                                                    public final void invoke(@Nullable Composer composer6, int i48) {
                                                        if ((i48 & 11) == 2 && composer6.getSkipping()) {
                                                            composer6.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-753611134, i48, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:410)");
                                                        }
                                                        TextFieldDefaults.INSTANCE.m1491BorderBoxnbWgWpA(z23, z25, mutableInteractionSource6, textFieldColors4, shape5, 0.0f, 0.0f, composer6, 12582912, 96);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }), composer5, (i47 << 3) & 112, 27648, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer42, (i29 & 64638) | (i442 & 3670016) | (i442 & 29360128) | (234881024 & i442) | (i442 & 1879048192), i452, 4096);
                                        composer3 = composer42;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        VisualTransformation visualTransformation52 = visualTransformation2;
                                        z11 = z10;
                                        visualTransformation3 = visualTransformation52;
                                        textStyle5 = textStyle4;
                                        textFieldColors2 = textFieldColors32;
                                        z12 = z7;
                                        z13 = z192;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        modifier4 = modifier52;
                                        function211 = function2192;
                                        function212 = function27;
                                        function213 = function28;
                                        shape3 = shape42;
                                        keyboardOptions3 = keyboardOptions42;
                                        i34 = i31;
                                        function214 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z14 = z202;
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            if ((i4 & 7168) == 0) {
                            }
                            int i372 = i22;
                            i23 = i5 & 16384;
                            if (i23 == 0) {
                            }
                            i24 = i372;
                            if ((i4 & 458752) == 0) {
                            }
                            i25 = i5 & 65536;
                            if (i25 == 0) {
                            }
                            i26 = i5 & 131072;
                            if (i26 == 0) {
                            }
                            if ((i4 & 234881024) == 0) {
                            }
                            if ((i4 & 1879048192) == 0) {
                            }
                            int i3822 = i24;
                            if ((i6 & 1533916891) != 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i15 = i14;
                        i16 = i5 & 1024;
                        if (i16 == 0) {
                        }
                        i19 = i5 & 2048;
                        if (i19 == 0) {
                        }
                        int i362 = i18;
                        i21 = i5 & 4096;
                        if (i21 == 0) {
                        }
                        if ((i4 & 7168) == 0) {
                        }
                        int i3722 = i22;
                        i23 = i5 & 16384;
                        if (i23 == 0) {
                        }
                        i24 = i3722;
                        if ((i4 & 458752) == 0) {
                        }
                        i25 = i5 & 65536;
                        if (i25 == 0) {
                        }
                        i26 = i5 & 131072;
                        if (i26 == 0) {
                        }
                        if ((i4 & 234881024) == 0) {
                        }
                        if ((i4 & 1879048192) == 0) {
                        }
                        int i38222 = i24;
                        if ((i6 & 1533916891) != 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i13 = i12;
                    i14 = i5 & 512;
                    if (i14 != 0) {
                    }
                    i15 = i14;
                    i16 = i5 & 1024;
                    if (i16 == 0) {
                    }
                    i19 = i5 & 2048;
                    if (i19 == 0) {
                    }
                    int i3622 = i18;
                    i21 = i5 & 4096;
                    if (i21 == 0) {
                    }
                    if ((i4 & 7168) == 0) {
                    }
                    int i37222 = i22;
                    i23 = i5 & 16384;
                    if (i23 == 0) {
                    }
                    i24 = i37222;
                    if ((i4 & 458752) == 0) {
                    }
                    i25 = i5 & 65536;
                    if (i25 == 0) {
                    }
                    i26 = i5 & 131072;
                    if (i26 == 0) {
                    }
                    if ((i4 & 234881024) == 0) {
                    }
                    if ((i4 & 1879048192) == 0) {
                    }
                    int i382222 = i24;
                    if ((i6 & 1533916891) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                z5 = z;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                if ((i3 & 458752) != 0) {
                }
                i10 = i5 & 64;
                if (i10 == 0) {
                }
                i11 = i5 & 128;
                if (i11 == 0) {
                }
                i12 = i5 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i5 & 512;
                if (i14 != 0) {
                }
                i15 = i14;
                i16 = i5 & 1024;
                if (i16 == 0) {
                }
                i19 = i5 & 2048;
                if (i19 == 0) {
                }
                int i36222 = i18;
                i21 = i5 & 4096;
                if (i21 == 0) {
                }
                if ((i4 & 7168) == 0) {
                }
                int i372222 = i22;
                i23 = i5 & 16384;
                if (i23 == 0) {
                }
                i24 = i372222;
                if ((i4 & 458752) == 0) {
                }
                i25 = i5 & 65536;
                if (i25 == 0) {
                }
                i26 = i5 & 131072;
                if (i26 == 0) {
                }
                if ((i4 & 234881024) == 0) {
                }
                if ((i4 & 1879048192) == 0) {
                }
                int i3822222 = i24;
                if ((i6 & 1533916891) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i8 = i5 & 8;
            int i352 = 1024;
            if (i8 != 0) {
            }
            z5 = z;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            if ((i3 & 458752) != 0) {
            }
            i10 = i5 & 64;
            if (i10 == 0) {
            }
            i11 = i5 & 128;
            if (i11 == 0) {
            }
            i12 = i5 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i5 & 512;
            if (i14 != 0) {
            }
            i15 = i14;
            i16 = i5 & 1024;
            if (i16 == 0) {
            }
            i19 = i5 & 2048;
            if (i19 == 0) {
            }
            int i362222 = i18;
            i21 = i5 & 4096;
            if (i21 == 0) {
            }
            if ((i4 & 7168) == 0) {
            }
            int i3722222 = i22;
            i23 = i5 & 16384;
            if (i23 == 0) {
            }
            i24 = i3722222;
            if ((i4 & 458752) == 0) {
            }
            i25 = i5 & 65536;
            if (i25 == 0) {
            }
            i26 = i5 & 131072;
            if (i26 == 0) {
            }
            if ((i4 & 234881024) == 0) {
            }
            if ((i4 & 1879048192) == 0) {
            }
            int i38222222 = i24;
            if ((i6 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        modifier2 = modifier;
        i8 = i5 & 8;
        int i3522 = 1024;
        if (i8 != 0) {
        }
        z5 = z;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        if ((i3 & 458752) != 0) {
        }
        i10 = i5 & 64;
        if (i10 == 0) {
        }
        i11 = i5 & 128;
        if (i11 == 0) {
        }
        i12 = i5 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i5 & 512;
        if (i14 != 0) {
        }
        i15 = i14;
        i16 = i5 & 1024;
        if (i16 == 0) {
        }
        i19 = i5 & 2048;
        if (i19 == 0) {
        }
        int i3622222 = i18;
        i21 = i5 & 4096;
        if (i21 == 0) {
        }
        if ((i4 & 7168) == 0) {
        }
        int i37222222 = i22;
        i23 = i5 & 16384;
        if (i23 == 0) {
        }
        i24 = i37222222;
        if ((i4 & 458752) == 0) {
        }
        i25 = i5 & 65536;
        if (i25 == 0) {
        }
        i26 = i5 & 131072;
        if (i26 == 0) {
        }
        if ((i4 & 234881024) == 0) {
        }
        if ((i4 & 1879048192) == 0) {
        }
        int i382222222 = i24;
        if ((i6 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void OutlinedTextField(final TextFieldValue textFieldValue, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        TextStyle textStyle2;
        int i9;
        Function2 function25;
        int i10;
        Function2 function26;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        TextStyle textStyle3;
        int i27;
        KeyboardActions keyboardActions2;
        MutableInteractionSource mutableInteractionSource2;
        Shape outlinedTextFieldShape;
        Composer composer2;
        TextFieldColors textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
        KeyboardActions keyboardActions3;
        Modifier modifier3;
        boolean z7;
        boolean z8;
        int i28;
        Function2 function27;
        Function2 function28;
        Function2 function29;
        boolean z9;
        VisualTransformation visualTransformation2;
        KeyboardOptions keyboardOptions2;
        boolean z10;
        int i29;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        final Modifier modifier4;
        final boolean z11;
        final boolean z12;
        final TextStyle textStyle4;
        final Function2 function210;
        final Function2 function211;
        final Function2 function212;
        final Function2 function213;
        final boolean z13;
        final VisualTransformation visualTransformation3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions4;
        final boolean z14;
        final int i30;
        final MutableInteractionSource mutableInteractionSource4;
        final Shape shape3;
        final TextFieldColors textFieldColors2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-288998816);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(textFieldValue) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & 896) == 0) {
                    modifier2 = modifier;
                    i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i7 = i4 & 8;
                int i31 = 1024;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i2 & 7168) == 0) {
                        z5 = z;
                        i5 |= composerStartRestartGroup.changed(z5) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        z6 = z2;
                    } else {
                        z6 = z2;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(z6) ? 16384 : 8192;
                        }
                    }
                    if ((i2 & 458752) != 0) {
                        textStyle2 = textStyle;
                        i5 |= ((i4 & 32) == 0 && composerStartRestartGroup.changed(textStyle2)) ? 131072 : 65536;
                    } else {
                        textStyle2 = textStyle;
                    }
                    i9 = i4 & 64;
                    if (i9 == 0) {
                        i5 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changedInstance(function25) ? 1048576 : 524288;
                        }
                    }
                    i10 = i4 & 128;
                    if (i10 == 0) {
                        i5 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i2 & 29360128) == 0) {
                            i5 |= composerStartRestartGroup.changedInstance(function26) ? 8388608 : 4194304;
                        }
                    }
                    i11 = i4 & 256;
                    if (i11 == 0) {
                        i5 |= 100663296;
                    } else {
                        if ((i2 & 234881024) == 0) {
                            i12 = i11;
                            i5 |= composerStartRestartGroup.changedInstance(function23) ? 67108864 : 33554432;
                        }
                        i13 = i4 & 512;
                        if (i13 != 0) {
                            i5 |= 805306368;
                        } else {
                            if ((i2 & 1879048192) == 0) {
                                i14 = i13;
                                i5 |= composerStartRestartGroup.changedInstance(function24) ? 536870912 : 268435456;
                            }
                            i15 = i4 & 1024;
                            if (i15 == 0) {
                                i17 = i3 | 6;
                                i16 = i15;
                            } else if ((i3 & 14) == 0) {
                                i16 = i15;
                                i17 = i3 | (composerStartRestartGroup.changed(z3) ? 4 : 2);
                            } else {
                                i16 = i15;
                                i17 = i3;
                            }
                            i18 = i4 & 2048;
                            if (i18 == 0) {
                                i17 |= 48;
                                i19 = i18;
                            } else if ((i3 & 112) == 0) {
                                i19 = i18;
                                i17 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                            } else {
                                i19 = i18;
                            }
                            int i32 = i17;
                            i20 = i4 & 4096;
                            if (i20 == 0) {
                                i21 = i32 | RendererCapabilities.DECODER_SUPPORT_MASK;
                            } else {
                                i21 = i32;
                                if ((i3 & 896) == 0) {
                                    i21 |= composerStartRestartGroup.changed(keyboardOptions) ? 256 : 128;
                                }
                                if ((i3 & 7168) == 0) {
                                    if ((i4 & 8192) == 0 && composerStartRestartGroup.changed(keyboardActions)) {
                                        i31 = 2048;
                                    }
                                    i21 |= i31;
                                }
                                int i33 = i21;
                                i22 = i4 & 16384;
                                if (i22 == 0) {
                                    if ((i3 & 57344) == 0) {
                                        i23 = i33 | (composerStartRestartGroup.changed(z4) ? 16384 : 8192);
                                    }
                                    i24 = i4 & 32768;
                                    if (i24 == 0) {
                                        i23 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else if ((i3 & 458752) == 0) {
                                        i23 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
                                    }
                                    i25 = i4 & 65536;
                                    if (i25 == 0) {
                                        i23 |= 1572864;
                                    } else if ((i3 & 3670016) == 0) {
                                        i23 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
                                    }
                                    if ((i3 & 29360128) == 0) {
                                        i23 |= ((i4 & 131072) == 0 && composerStartRestartGroup.changed(shape)) ? 8388608 : 4194304;
                                    }
                                    if ((i3 & 234881024) == 0) {
                                        i23 |= ((i4 & 262144) == 0 && composerStartRestartGroup.changed(textFieldColors)) ? 67108864 : 33554432;
                                    }
                                    i26 = i23;
                                    if ((i5 & 1533916891) != 306783378 && (191739611 & i26) == 38347922 && composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        z13 = z3;
                                        visualTransformation3 = visualTransformation;
                                        z14 = z4;
                                        i30 = i;
                                        mutableInteractionSource4 = mutableInteractionSource;
                                        shape3 = shape;
                                        textFieldColors2 = textFieldColors;
                                        composer2 = composerStartRestartGroup;
                                        z11 = z5;
                                        z12 = z6;
                                        textStyle4 = textStyle2;
                                        function210 = function25;
                                        function211 = function26;
                                        modifier4 = modifier2;
                                        function212 = function23;
                                        function213 = function24;
                                        keyboardOptions3 = keyboardOptions;
                                        keyboardActions4 = keyboardActions;
                                    } else {
                                        composerStartRestartGroup.startDefaults();
                                        if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i4 & 32) != 0) {
                                                i5 &= -458753;
                                            }
                                            if ((i4 & 8192) != 0) {
                                                i26 &= -7169;
                                            }
                                            if ((i4 & 131072) != 0) {
                                                i26 &= -29360129;
                                            }
                                            if ((262144 & i4) != 0) {
                                                i26 &= -234881025;
                                            }
                                            function28 = function23;
                                            visualTransformation2 = visualTransformation;
                                            keyboardOptions2 = keyboardOptions;
                                            keyboardActions3 = keyboardActions;
                                            z10 = z4;
                                            i29 = i;
                                            mutableInteractionSource3 = mutableInteractionSource;
                                            shape2 = shape;
                                            textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                            composer2 = composerStartRestartGroup;
                                            z8 = z6;
                                            i28 = i5;
                                            function27 = function26;
                                            modifier3 = modifier2;
                                            function29 = function24;
                                            z9 = z3;
                                            z7 = z5;
                                        } else {
                                            Modifier modifier5 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                                            boolean z15 = i7 == 0 ? true : z5;
                                            boolean z16 = i8 == 0 ? false : z6;
                                            if ((i4 & 32) == 0) {
                                                i5 &= -458753;
                                                textStyle3 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                            } else {
                                                textStyle3 = textStyle2;
                                            }
                                            int i34 = i5;
                                            Function2 function214 = i9 == 0 ? null : function25;
                                            Function2 function215 = i10 == 0 ? null : function26;
                                            Function2 function216 = i12 == 0 ? null : function23;
                                            Function2 function217 = i14 == 0 ? null : function24;
                                            boolean z17 = i16 == 0 ? false : z3;
                                            VisualTransformation none = i19 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                            KeyboardOptions keyboardOptions4 = i20 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                            if ((i4 & 8192) == 0) {
                                                i27 = i26 & (-7169);
                                                keyboardActions2 = new KeyboardActions(null, null, null, null, null, null, 63, null);
                                            } else {
                                                i27 = i26;
                                                keyboardActions2 = keyboardActions;
                                            }
                                            boolean z18 = i22 == 0 ? false : z4;
                                            int i35 = i24 == 0 ? Integer.MAX_VALUE : i;
                                            if (i25 == 0) {
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                            } else {
                                                mutableInteractionSource2 = mutableInteractionSource;
                                            }
                                            if ((i4 & 131072) == 0) {
                                                i27 &= -29360129;
                                                outlinedTextFieldShape = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(composerStartRestartGroup, 6);
                                            } else {
                                                outlinedTextFieldShape = shape;
                                            }
                                            int i36 = i27;
                                            if ((262144 & i4) == 0) {
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                modifier3 = modifier5;
                                                textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1497outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 48, 2097151);
                                                i26 = i36 & (-234881025);
                                                z7 = z15;
                                                z8 = z16;
                                                textStyle2 = textStyle3;
                                                i28 = i34;
                                                function25 = function214;
                                                function27 = function215;
                                                function28 = function216;
                                                function29 = function217;
                                                z9 = z17;
                                                visualTransformation2 = none;
                                                keyboardOptions2 = keyboardOptions4;
                                                z10 = z18;
                                                i29 = i35;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = outlinedTextFieldShape;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs = textFieldColors;
                                                keyboardActions3 = keyboardActions2;
                                                modifier3 = modifier5;
                                                z7 = z15;
                                                z8 = z16;
                                                textStyle2 = textStyle3;
                                                i28 = i34;
                                                function25 = function214;
                                                function27 = function215;
                                                function28 = function216;
                                                function29 = function217;
                                                z9 = z17;
                                                visualTransformation2 = none;
                                                keyboardOptions2 = keyboardOptions4;
                                                z10 = z18;
                                                i29 = i35;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = outlinedTextFieldShape;
                                                i26 = i36;
                                            }
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-288998816, i28, i26, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:448)");
                                        }
                                        int i37 = i28 & 2147483646;
                                        int i38 = (i26 & 14) | 1572864 | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752);
                                        int i39 = i26 << 3;
                                        OutlinedTextField(textFieldValue, (Function1<? super TextFieldValue, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs, composer2, i37, i38 | (29360128 & i39) | (234881024 & i39) | (i39 & 1879048192), 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        modifier4 = modifier3;
                                        z11 = z7;
                                        z12 = z8;
                                        textStyle4 = textStyle2;
                                        function210 = function25;
                                        function211 = function27;
                                        function212 = function28;
                                        function213 = function29;
                                        z13 = z9;
                                        visualTransformation3 = visualTransformation2;
                                        keyboardOptions3 = keyboardOptions2;
                                        keyboardActions4 = keyboardActions3;
                                        z14 = z10;
                                        i30 = i29;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        shape3 = shape2;
                                        textFieldColors2 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt.OutlinedTextField.12
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(@Nullable Composer composer3, int i40) {
                                                OutlinedTextFieldKt.OutlinedTextField(textFieldValue, function1, modifier4, z11, z12, textStyle4, function210, function211, function212, function213, z13, visualTransformation3, keyboardOptions3, keyboardActions4, z14, i30, mutableInteractionSource4, shape3, textFieldColors2, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i33 |= 24576;
                                i23 = i33;
                                i24 = i4 & 32768;
                                if (i24 == 0) {
                                }
                                i25 = i4 & 65536;
                                if (i25 == 0) {
                                }
                                if ((i3 & 29360128) == 0) {
                                }
                                if ((i3 & 234881024) == 0) {
                                }
                                i26 = i23;
                                if ((i5 & 1533916891) != 306783378) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i2 & 1) == 0) {
                                        if (i6 == 0) {
                                        }
                                        if (i7 == 0) {
                                        }
                                        if (i8 == 0) {
                                        }
                                        if ((i4 & 32) == 0) {
                                        }
                                        int i342 = i5;
                                        if (i9 == 0) {
                                        }
                                        if (i10 == 0) {
                                        }
                                        if (i12 == 0) {
                                        }
                                        if (i14 == 0) {
                                        }
                                        if (i16 == 0) {
                                        }
                                        if (i19 == 0) {
                                        }
                                        if (i20 == 0) {
                                        }
                                        if ((i4 & 8192) == 0) {
                                        }
                                        if (i22 == 0) {
                                        }
                                        if (i24 == 0) {
                                        }
                                        if (i25 == 0) {
                                        }
                                        if ((i4 & 131072) == 0) {
                                        }
                                        int i362 = i27;
                                        if ((262144 & i4) == 0) {
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        int i372 = i28 & 2147483646;
                                        int i382 = (i26 & 14) | 1572864 | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752);
                                        int i392 = i26 << 3;
                                        OutlinedTextField(textFieldValue, (Function1<? super TextFieldValue, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs, composer2, i372, i382 | (29360128 & i392) | (234881024 & i392) | (i392 & 1879048192), 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        modifier4 = modifier3;
                                        z11 = z7;
                                        z12 = z8;
                                        textStyle4 = textStyle2;
                                        function210 = function25;
                                        function211 = function27;
                                        function212 = function28;
                                        function213 = function29;
                                        z13 = z9;
                                        visualTransformation3 = visualTransformation2;
                                        keyboardOptions3 = keyboardOptions2;
                                        keyboardActions4 = keyboardActions3;
                                        z14 = z10;
                                        i30 = i29;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        shape3 = shape2;
                                        textFieldColors2 = textFieldColorsM1497outlinedTextFieldColorsdx8h9Zs;
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            if ((i3 & 7168) == 0) {
                            }
                            int i332 = i21;
                            i22 = i4 & 16384;
                            if (i22 == 0) {
                            }
                            i23 = i332;
                            i24 = i4 & 32768;
                            if (i24 == 0) {
                            }
                            i25 = i4 & 65536;
                            if (i25 == 0) {
                            }
                            if ((i3 & 29360128) == 0) {
                            }
                            if ((i3 & 234881024) == 0) {
                            }
                            i26 = i23;
                            if ((i5 & 1533916891) != 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i14 = i13;
                        i15 = i4 & 1024;
                        if (i15 == 0) {
                        }
                        i18 = i4 & 2048;
                        if (i18 == 0) {
                        }
                        int i322 = i17;
                        i20 = i4 & 4096;
                        if (i20 == 0) {
                        }
                        if ((i3 & 7168) == 0) {
                        }
                        int i3322 = i21;
                        i22 = i4 & 16384;
                        if (i22 == 0) {
                        }
                        i23 = i3322;
                        i24 = i4 & 32768;
                        if (i24 == 0) {
                        }
                        i25 = i4 & 65536;
                        if (i25 == 0) {
                        }
                        if ((i3 & 29360128) == 0) {
                        }
                        if ((i3 & 234881024) == 0) {
                        }
                        i26 = i23;
                        if ((i5 & 1533916891) != 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i12 = i11;
                    i13 = i4 & 512;
                    if (i13 != 0) {
                    }
                    i14 = i13;
                    i15 = i4 & 1024;
                    if (i15 == 0) {
                    }
                    i18 = i4 & 2048;
                    if (i18 == 0) {
                    }
                    int i3222 = i17;
                    i20 = i4 & 4096;
                    if (i20 == 0) {
                    }
                    if ((i3 & 7168) == 0) {
                    }
                    int i33222 = i21;
                    i22 = i4 & 16384;
                    if (i22 == 0) {
                    }
                    i23 = i33222;
                    i24 = i4 & 32768;
                    if (i24 == 0) {
                    }
                    i25 = i4 & 65536;
                    if (i25 == 0) {
                    }
                    if ((i3 & 29360128) == 0) {
                    }
                    if ((i3 & 234881024) == 0) {
                    }
                    i26 = i23;
                    if ((i5 & 1533916891) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                z5 = z;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                if ((i2 & 458752) != 0) {
                }
                i9 = i4 & 64;
                if (i9 == 0) {
                }
                i10 = i4 & 128;
                if (i10 == 0) {
                }
                i11 = i4 & 256;
                if (i11 == 0) {
                }
                i12 = i11;
                i13 = i4 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i4 & 1024;
                if (i15 == 0) {
                }
                i18 = i4 & 2048;
                if (i18 == 0) {
                }
                int i32222 = i17;
                i20 = i4 & 4096;
                if (i20 == 0) {
                }
                if ((i3 & 7168) == 0) {
                }
                int i332222 = i21;
                i22 = i4 & 16384;
                if (i22 == 0) {
                }
                i23 = i332222;
                i24 = i4 & 32768;
                if (i24 == 0) {
                }
                i25 = i4 & 65536;
                if (i25 == 0) {
                }
                if ((i3 & 29360128) == 0) {
                }
                if ((i3 & 234881024) == 0) {
                }
                i26 = i23;
                if ((i5 & 1533916891) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i7 = i4 & 8;
            int i312 = 1024;
            if (i7 != 0) {
            }
            z5 = z;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            if ((i2 & 458752) != 0) {
            }
            i9 = i4 & 64;
            if (i9 == 0) {
            }
            i10 = i4 & 128;
            if (i10 == 0) {
            }
            i11 = i4 & 256;
            if (i11 == 0) {
            }
            i12 = i11;
            i13 = i4 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i4 & 1024;
            if (i15 == 0) {
            }
            i18 = i4 & 2048;
            if (i18 == 0) {
            }
            int i322222 = i17;
            i20 = i4 & 4096;
            if (i20 == 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            int i3322222 = i21;
            i22 = i4 & 16384;
            if (i22 == 0) {
            }
            i23 = i3322222;
            i24 = i4 & 32768;
            if (i24 == 0) {
            }
            i25 = i4 & 65536;
            if (i25 == 0) {
            }
            if ((i3 & 29360128) == 0) {
            }
            if ((i3 & 234881024) == 0) {
            }
            i26 = i23;
            if ((i5 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        modifier2 = modifier;
        i7 = i4 & 8;
        int i3122 = 1024;
        if (i7 != 0) {
        }
        z5 = z;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        if ((i2 & 458752) != 0) {
        }
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        i10 = i4 & 128;
        if (i10 == 0) {
        }
        i11 = i4 & 256;
        if (i11 == 0) {
        }
        i12 = i11;
        i13 = i4 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i4 & 1024;
        if (i15 == 0) {
        }
        i18 = i4 & 2048;
        if (i18 == 0) {
        }
        int i3222222 = i17;
        i20 = i4 & 4096;
        if (i20 == 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        int i33222222 = i21;
        i22 = i4 & 16384;
        if (i22 == 0) {
        }
        i23 = i33222222;
        i24 = i4 & 32768;
        if (i24 == 0) {
        }
        i25 = i4 & 65536;
        if (i25 == 0) {
        }
        if ((i3 & 29360128) == 0) {
        }
        if ((i3 & 234881024) == 0) {
        }
        i26 = i23;
        if ((i5 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
