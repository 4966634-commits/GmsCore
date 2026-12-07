package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.compose.ui.unit.LayoutDirection;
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

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0087\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u0010,\u001a\u0091\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010-\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u0010.\u001a\u0087\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u00100\u001a\u0091\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010-\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u00101\u001a\u009a\u0001\u00102\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u00182\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0019\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e¢\u0006\u0002\b\u00182\u0013\u00104\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0013\u00105\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0006\u0010#\u001a\u00020\u00122\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\u0010:\u001aZ\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001aB\u0010G\u001a\u00020%2\u0006\u0010H\u001a\u00020%2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020%2\u0006\u0010K\u001a\u00020%2\u0006\u0010L\u001a\u00020%2\u0006\u0010B\u001a\u00020CH\u0002ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a\u0014\u0010O\u001a\u00020\u0010*\u00020\u00102\u0006\u0010P\u001a\u00020QH\u0000\u001at\u0010R\u001a\u00020\n*\u00020S2\u0006\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020%2\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010W2\b\u0010Y\u001a\u0004\u0018\u00010W2\b\u0010Z\u001a\u0004\u0018\u00010W2\b\u0010[\u001a\u0004\u0018\u00010W2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020%2\u0006\u0010]\u001a\u00020%2\u0006\u00106\u001a\u0002072\u0006\u0010D\u001a\u000207H\u0002\u001aZ\u0010^\u001a\u00020\n*\u00020S2\u0006\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020%2\u0006\u0010_\u001a\u00020W2\b\u0010Y\u001a\u0004\u0018\u00010W2\b\u0010Z\u001a\u0004\u0018\u00010W2\b\u0010[\u001a\u0004\u0018\u00010W2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010D\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006`"}, d2 = {"FirstBaselineOffset", "Landroidx/compose/ui/unit/Dp;", "getFirstBaselineOffset", "()F", UserInfo.SEX_FEMALE, "TextFieldBottomPadding", "getTextFieldBottomPadding", "TextFieldTopPadding", "getTextFieldTopPadding", TextFieldImplKt.TextFieldId, "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "TextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "calculateHeight", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-O3s9Psw", "(IZIIIIJFLandroidx/compose/foundation/layout/PaddingValues;)I", "calculateWidth", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "calculateWidth-VsPV1Ek", "(IIIIIJ)I", "drawIndicatorLine", "indicatorBorder", "Landroidx/compose/foundation/BorderStroke;", "placeWithLabel", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "textfieldPlaceable", "Landroidx/compose/ui/layout/Placeable;", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "placeWithoutLabel", "textPlaceable", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,940:1\n74#2:941\n74#2:951\n74#2:959\n74#2:969\n74#2:987\n25#3:942\n25#3:952\n25#3:960\n25#3:970\n67#3,3:977\n66#3:980\n456#3,8:999\n464#3,3:1013\n456#3,8:1032\n464#3,3:1046\n467#3,3:1050\n456#3,8:1071\n464#3,3:1085\n467#3,3:1089\n456#3,8:1117\n464#3,3:1131\n467#3,3:1135\n456#3,8:1157\n464#3,3:1171\n467#3,3:1175\n467#3,3:1180\n1116#4,6:943\n1116#4,6:953\n1116#4,6:961\n1116#4,6:971\n1116#4,6:981\n658#5:949\n646#5:950\n658#5:967\n646#5:968\n78#6,11:988\n78#6,11:1021\n91#6:1053\n78#6,11:1060\n91#6:1092\n78#6,11:1106\n91#6:1138\n78#6,11:1146\n91#6:1178\n91#6:1183\n3737#7,6:1007\n3737#7,6:1040\n3737#7,6:1079\n3737#7,6:1125\n3737#7,6:1165\n69#8,5:1016\n74#8:1049\n78#8:1054\n69#8,5:1055\n74#8:1088\n78#8:1093\n68#8,6:1100\n74#8:1134\n78#8:1139\n68#8,6:1140\n74#8:1174\n78#8:1179\n58#9:1094\n58#9:1097\n154#10:1095\n211#10:1096\n154#10:1098\n211#10:1099\n154#10:1184\n154#10:1185\n154#10:1186\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n*L\n167#1:941\n244#1:951\n357#1:959\n433#1:969\n491#1:987\n179#1:942\n255#1:952\n369#1:960\n444#1:970\n488#1:977,3\n488#1:980\n492#1:999,8\n492#1:1013,3\n496#1:1032,8\n496#1:1046,3\n496#1:1050,3\n504#1:1071,8\n504#1:1085,3\n504#1:1089,3\n532#1:1117,8\n532#1:1131,3\n532#1:1135,3\n534#1:1157,8\n534#1:1171,3\n534#1:1175,3\n492#1:1180,3\n179#1:943,6\n255#1:953,6\n369#1:961,6\n444#1:971,6\n488#1:981,6\n185#1:949\n185#1:950\n374#1:967\n374#1:968\n492#1:988,11\n496#1:1021,11\n496#1:1053\n504#1:1060,11\n504#1:1092\n532#1:1106,11\n532#1:1138\n534#1:1146,11\n534#1:1178\n492#1:1183\n492#1:1007,6\n496#1:1040,6\n504#1:1079,6\n532#1:1125,6\n534#1:1165,6\n496#1:1016,5\n496#1:1049\n496#1:1054\n504#1:1055,5\n504#1:1088\n504#1:1093\n532#1:1100,6\n532#1:1134\n532#1:1139\n534#1:1140,6\n534#1:1174\n534#1:1179\n516#1:1094\n523#1:1097\n517#1:1095\n516#1:1096\n523#1:1098\n523#1:1099\n932#1:1184\n935#1:1185\n939#1:1186\n*E\n"})
/* loaded from: classes.dex */
public final class TextFieldKt {
    private static final float FirstBaselineOffset = Dp.m4370constructorimpl(20);
    private static final float TextFieldBottomPadding = Dp.m4370constructorimpl(10);
    private static final float TextFieldTopPadding = Dp.m4370constructorimpl(2);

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
    /* JADX WARN: Removed duplicated region for block: B:244:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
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
    public static final void TextField(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, @Nullable Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, @Nullable VisualTransformation visualTransformation, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z4, int i, int i2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Shape shape, @Nullable TextFieldColors textFieldColors, @Nullable Composer composer, final int i3, final int i4, final int i5) {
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
        boolean z7;
        KeyboardOptions keyboardOptions2;
        int i27;
        KeyboardActions keyboardActions2;
        int i28;
        MutableInteractionSource mutableInteractionSource2;
        Shape shapeCopy$default;
        Composer composer2;
        TextFieldColors textFieldColors2;
        KeyboardActions keyboardActions3;
        boolean z8;
        boolean z9;
        TextStyle textStyle3;
        int i29;
        VisualTransformation visualTransformation2;
        boolean z10;
        int i30;
        int i31;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        int i32;
        boolean z11;
        long jM3901getColor0d7_KjU;
        Composer composer3;
        final boolean z12;
        final VisualTransformation visualTransformation3;
        final TextStyle textStyle4;
        final TextFieldColors textFieldColors3;
        final boolean z13;
        final boolean z14;
        final int i33;
        final MutableInteractionSource mutableInteractionSource4;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Shape shape3;
        final KeyboardOptions keyboardOptions3;
        final int i34;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        final KeyboardActions keyboardActions4;
        final boolean z15;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1504264404);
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
                                        z15 = z3;
                                        visualTransformation3 = visualTransformation;
                                        z12 = z4;
                                        i33 = i;
                                        i34 = i2;
                                        mutableInteractionSource4 = mutableInteractionSource;
                                        shape3 = shape;
                                        textFieldColors3 = textFieldColors;
                                        composer3 = composerStartRestartGroup;
                                        z13 = z5;
                                        z14 = z6;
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
                                        if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                            modifier3 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                                            boolean z16 = i8 == 0 ? true : z;
                                            boolean z17 = i9 == 0 ? false : z2;
                                            if ((i5 & 32) != 0) {
                                                textStyle2 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                                i6 &= -458753;
                                            }
                                            int i39 = i6;
                                            TextStyle textStyle5 = textStyle2;
                                            Function2<? super Composer, ? super Integer, Unit> function214 = i10 == 0 ? null : function25;
                                            function27 = i11 == 0 ? null : function26;
                                            function28 = i13 == 0 ? null : function23;
                                            function29 = i15 == 0 ? null : function24;
                                            z7 = i17 == 0 ? false : z3;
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
                                                shapeCopy$default = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
                                            } else {
                                                shapeCopy$default = shape;
                                            }
                                            int i41 = i27;
                                            if ((i5 & 524288) == 0) {
                                                TextFieldColors textFieldColorsM1499textFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1499textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, 48, 2097151);
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                i32 = i41 & (-1879048193);
                                                z8 = z16;
                                                z9 = z17;
                                                textStyle3 = textStyle5;
                                                i29 = i39;
                                                function25 = function214;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
                                                shape2 = shapeCopy$default;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColors2 = textFieldColors;
                                                keyboardActions3 = keyboardActions2;
                                                z8 = z16;
                                                z9 = z17;
                                                textStyle3 = textStyle5;
                                                i29 = i39;
                                                function25 = function214;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = shapeCopy$default;
                                                i32 = i41;
                                            }
                                        } else {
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
                                            TextStyle textStyle6 = textStyle2;
                                            i32 = i38;
                                            textStyle3 = textStyle6;
                                            z9 = z2;
                                            function28 = function23;
                                            function29 = function24;
                                            z7 = z3;
                                            visualTransformation2 = visualTransformation;
                                            keyboardOptions2 = keyboardOptions;
                                            keyboardActions3 = keyboardActions;
                                            z10 = z4;
                                            mutableInteractionSource3 = mutableInteractionSource;
                                            shape2 = shape;
                                            textFieldColors2 = textFieldColors;
                                            composer2 = composerStartRestartGroup;
                                            i29 = i6;
                                            function27 = function26;
                                            modifier3 = modifier2;
                                            z8 = z;
                                            i30 = i;
                                            i31 = i2;
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            z11 = z9;
                                        } else {
                                            z11 = z9;
                                            ComposerKt.traceEventStart(-1504264404, i29, i32, "androidx.compose.material.TextField (TextField.kt:182)");
                                        }
                                        composer2.startReplaceableGroup(-833027163);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                            jM3901getColor0d7_KjU = textFieldColors2.textColor(z8, composer2, ((i29 >> 9) & 14) | ((i32 >> 24) & 112)).getValue().m2069unboximpl();
                                        }
                                        long j = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge = textStyle3.merge(new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                                        int i42 = (i32 >> 24) & 112;
                                        TextStyle textStyle7 = textStyle3;
                                        final TextFieldColors textFieldColors4 = textFieldColors2;
                                        final boolean z19 = z8;
                                        final boolean z20 = z7;
                                        Modifier modifier5 = modifier3;
                                        Modifier modifierM587defaultMinSizeVpY3zN4 = SizeKt.m587defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m1487indicatorLinegv0btCI$default(textFieldDefaults, BackgroundKt.m201backgroundbw27NRU(modifier3, textFieldColors2.backgroundColor(z8, composer2, ((i29 >> 9) & 14) | i42).getValue().m2069unboximpl(), shape2), z19, z20, mutableInteractionSource3, textFieldColors4, 0.0f, 0.0f, 48, null), z20, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6)), textFieldDefaults.m1494getMinWidthD9Ej5fM(), textFieldDefaults.m1493getMinHeightD9Ej5fM());
                                        SolidColor solidColor = new SolidColor(textFieldColors4.cursorColor(z20, composer2, (i32 & 14) | i42).getValue().m2069unboximpl(), null);
                                        final Function2<? super Composer, ? super Integer, Unit> function215 = function25;
                                        final boolean z21 = z10;
                                        final VisualTransformation visualTransformation4 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function216 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function217 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function218 = function29;
                                        int i43 = i32 << 12;
                                        boolean z22 = z11;
                                        Shape shape4 = shape2;
                                        Composer composer4 = composer2;
                                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(str, function1, modifierM587defaultMinSizeVpY3zN4, z8, z22, textStyleMerge, keyboardOptions4, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, solidColor, ComposableLambdaKt.composableLambda(composer2, 989834338, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function219, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function219, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function219, @Nullable Composer composer5, int i44) {
                                                Composer composer6;
                                                int i45;
                                                if ((i44 & 14) == 0) {
                                                    composer6 = composer5;
                                                    i45 = i44 | (composer6.changedInstance(function219) ? 4 : 2);
                                                } else {
                                                    composer6 = composer5;
                                                    i45 = i44;
                                                }
                                                if ((i45 & 91) == 18 && composer6.getSkipping()) {
                                                    composer6.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(989834338, i45, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:214)");
                                                }
                                                TextFieldDefaults.INSTANCE.TextFieldDecorationBox(str, function219, z19, z21, visualTransformation4, mutableInteractionSource5, z20, function215, function216, function217, function218, textFieldColors4, null, composer6, (i45 << 3) & 112, ConfigPackage.FRAME_SIZE_4, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer4, (i29 & 64638) | (i43 & 3670016) | (i43 & 29360128) | (234881024 & i43) | (i43 & 1879048192), ((i32 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i32 & 112) | ((i32 >> 12) & 7168), 4096);
                                        composer3 = composer4;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        VisualTransformation visualTransformation5 = visualTransformation2;
                                        z12 = z10;
                                        visualTransformation3 = visualTransformation5;
                                        textStyle4 = textStyle7;
                                        textFieldColors3 = textFieldColors4;
                                        z13 = z8;
                                        z14 = z22;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        function210 = function215;
                                        function211 = function27;
                                        function212 = function28;
                                        shape3 = shape4;
                                        keyboardOptions3 = keyboardOptions4;
                                        i34 = i31;
                                        function213 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z15 = z20;
                                        modifier4 = modifier5;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.3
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

                                            public final void invoke(@Nullable Composer composer5, int i44) {
                                                TextFieldKt.TextField(str, function1, modifier4, z13, z14, textStyle4, function210, function211, function212, function213, z15, visualTransformation3, keyboardOptions3, keyboardActions4, z12, i33, i34, mutableInteractionSource4, shape3, textFieldColors3, composer5, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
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
                                    if ((i3 & 1) != 0) {
                                        if (i7 == 0) {
                                        }
                                        if (i8 == 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if ((i5 & 32) != 0) {
                                        }
                                        int i392 = i6;
                                        TextStyle textStyle52 = textStyle2;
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
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composer2.startReplaceableGroup(-833027163);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                        }
                                        long j2 = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge2 = textStyle3.merge(new TextStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                        int i422 = (i32 >> 24) & 112;
                                        TextStyle textStyle72 = textStyle3;
                                        final TextFieldColors textFieldColors42 = textFieldColors2;
                                        final boolean z192 = z8;
                                        final boolean z202 = z7;
                                        Modifier modifier52 = modifier3;
                                        Modifier modifierM587defaultMinSizeVpY3zN42 = SizeKt.m587defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m1487indicatorLinegv0btCI$default(textFieldDefaults2, BackgroundKt.m201backgroundbw27NRU(modifier3, textFieldColors2.backgroundColor(z8, composer2, ((i29 >> 9) & 14) | i422).getValue().m2069unboximpl(), shape2), z192, z202, mutableInteractionSource3, textFieldColors42, 0.0f, 0.0f, 48, null), z202, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6)), textFieldDefaults2.m1494getMinWidthD9Ej5fM(), textFieldDefaults2.m1493getMinHeightD9Ej5fM());
                                        SolidColor solidColor2 = new SolidColor(textFieldColors42.cursorColor(z202, composer2, (i32 & 14) | i422).getValue().m2069unboximpl(), null);
                                        final Function2<? super Composer, ? super Integer, Unit> function2152 = function25;
                                        final boolean z212 = z10;
                                        final VisualTransformation visualTransformation42 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function2162 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function2172 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function2182 = function29;
                                        int i432 = i32 << 12;
                                        boolean z222 = z11;
                                        Shape shape42 = shape2;
                                        Composer composer42 = composer2;
                                        KeyboardOptions keyboardOptions42 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(str, function1, modifierM587defaultMinSizeVpY3zN42, z8, z222, textStyleMerge2, keyboardOptions42, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, solidColor2, ComposableLambdaKt.composableLambda(composer2, 989834338, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function219, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function219, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function219, @Nullable Composer composer5, int i44) {
                                                Composer composer6;
                                                int i45;
                                                if ((i44 & 14) == 0) {
                                                    composer6 = composer5;
                                                    i45 = i44 | (composer6.changedInstance(function219) ? 4 : 2);
                                                } else {
                                                    composer6 = composer5;
                                                    i45 = i44;
                                                }
                                                if ((i45 & 91) == 18 && composer6.getSkipping()) {
                                                    composer6.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(989834338, i45, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:214)");
                                                }
                                                TextFieldDefaults.INSTANCE.TextFieldDecorationBox(str, function219, z192, z212, visualTransformation42, mutableInteractionSource52, z202, function2152, function2162, function2172, function2182, textFieldColors42, null, composer6, (i45 << 3) & 112, ConfigPackage.FRAME_SIZE_4, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer42, (i29 & 64638) | (i432 & 3670016) | (i432 & 29360128) | (234881024 & i432) | (i432 & 1879048192), ((i32 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i32 & 112) | ((i32 >> 12) & 7168), 4096);
                                        composer3 = composer42;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        VisualTransformation visualTransformation52 = visualTransformation2;
                                        z12 = z10;
                                        visualTransformation3 = visualTransformation52;
                                        textStyle4 = textStyle72;
                                        textFieldColors3 = textFieldColors42;
                                        z13 = z8;
                                        z14 = z222;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        function210 = function2152;
                                        function211 = function27;
                                        function212 = function28;
                                        shape3 = shape42;
                                        keyboardOptions3 = keyboardOptions42;
                                        i34 = i31;
                                        function213 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z15 = z202;
                                        modifier4 = modifier52;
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

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void TextFieldLayout(@NotNull Modifier modifier, @NotNull final Function2<? super Composer, ? super Integer, Unit> function2, @Nullable final Function2<? super Composer, ? super Integer, Unit> function22, @Nullable final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, @Nullable final Function2<? super Composer, ? super Integer, Unit> function23, @Nullable final Function2<? super Composer, ? super Integer, Unit> function24, final boolean z, final float f, @NotNull final PaddingValues paddingValues, @Nullable Composer composer, final int i) {
        Modifier modifier2;
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2112507061);
        if ((i & 14) == 0) {
            modifier2 = modifier;
            i2 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function23) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function24) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(paddingValues) ? 67108864 : 33554432;
        }
        if ((191739611 & i2) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2112507061, i2, -1, "androidx.compose.material.TextFieldLayout (TextField.kt:486)");
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Float fValueOf = Float.valueOf(f);
            composerStartRestartGroup.startReplaceableGroup(1618982084);
            boolean zChanged = composerStartRestartGroup.changed(boolValueOf) | composerStartRestartGroup.changed(fValueOf) | composerStartRestartGroup.changed(paddingValues);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new TextFieldMeasurePolicy(z, f, paddingValues);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            TextFieldMeasurePolicy textFieldMeasurePolicy = (TextFieldMeasurePolicy) objRememberedValue;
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
            Updater.m1590setimpl(composerM1583constructorimpl, textFieldMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(254819939);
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
                function23.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 12) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(254820224);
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
                function24.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 15) & 14));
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
                i3 = 0;
                fCalculateStartPadding = Dp.m4370constructorimpl(RangesKt.coerceAtLeast(Dp.m4370constructorimpl(fCalculateStartPadding - TextFieldImplKt.getHorizontalIconPadding()), Dp.m4370constructorimpl(0)));
            } else {
                i3 = 0;
            }
            float f2 = fCalculateStartPadding;
            if (function24 != null) {
                fCalculateEndPadding = Dp.m4370constructorimpl(RangesKt.coerceAtLeast(Dp.m4370constructorimpl(fCalculateEndPadding - TextFieldImplKt.getHorizontalIconPadding()), Dp.m4370constructorimpl(i3)));
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, f2, 0.0f, fCalculateEndPadding, 0.0f, 10, null);
            composerStartRestartGroup.startReplaceableGroup(254821235);
            if (function3 != null) {
                function3.invoke(LayoutIdKt.layoutId(companion2, TextFieldImplKt.PlaceholderId).then(modifierM558paddingqDBjuR0$default), composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 112));
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(254821364);
            if (function22 != null) {
                Modifier modifierThen3 = LayoutIdKt.layoutId(companion2, TextFieldImplKt.LabelId).then(modifierM558paddingqDBjuR0$default);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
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
                function22.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierThen4 = LayoutIdKt.layoutId(companion2, TextFieldImplKt.TextFieldId).then(modifierM558paddingqDBjuR0$default);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierThen4);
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
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextFieldLayout.2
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

                public final void invoke(@Nullable Composer composer2, int i4) {
                    TextFieldKt.TextFieldLayout(modifier3, function2, function22, function3, function23, function24, z, f, paddingValues, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateHeight-O3s9Psw, reason: not valid java name */
    public static final int m1510calculateHeightO3s9Psw(int i, boolean z, int i2, int i3, int i4, int i5, long j, float f, PaddingValues paddingValues) {
        float f2 = TextFieldTopPadding * f;
        float top = paddingValues.getTop() * f;
        float bottom = paddingValues.getBottom() * f;
        int iMax = Math.max(i, i5);
        return Math.max(MathKt.roundToInt(z ? i2 + f2 + iMax + bottom : top + iMax + bottom), Math.max(Math.max(i3, i4), Constraints.m4327getMinHeightimpl(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateWidth-VsPV1Ek, reason: not valid java name */
    public static final int m1511calculateWidthVsPV1Ek(int i, int i2, int i3, int i4, int i5, long j) {
        return Math.max(i + Math.max(i3, Math.max(i4, i5)) + i2, Constraints.m4328getMinWidthimpl(j));
    }

    @NotNull
    public static final Modifier drawIndicatorLine(@NotNull Modifier modifier, @NotNull final BorderStroke borderStroke) {
        final float width = borderStroke.getWidth();
        return DrawModifierKt.drawWithContent(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material.TextFieldKt.drawIndicatorLine.1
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
                contentDrawScope.drawContent();
                if (Dp.m4375equalsimpl0(width, Dp.INSTANCE.m4388getHairlineD9Ej5fM())) {
                    return;
                }
                float density = width * contentDrawScope.getDensity();
                float fM1884getHeightimpl = Size.m1884getHeightimpl(contentDrawScope.mo2602getSizeNHjbRc()) - (density / 2);
                DrawScope.m2588drawLine1RTmtNc$default(contentDrawScope, borderStroke.getBrush(), OffsetKt.Offset(0.0f, fM1884getHeightimpl), OffsetKt.Offset(Size.m1887getWidthimpl(contentDrawScope.mo2602getSizeNHjbRc()), fM1884getHeightimpl), density, 0, null, 0.0f, null, 0, 496, null);
            }
        });
    }

    public static final float getFirstBaselineOffset() {
        return FirstBaselineOffset;
    }

    public static final float getTextFieldBottomPadding() {
        return TextFieldBottomPadding;
    }

    public static final float getTextFieldTopPadding() {
        return TextFieldTopPadding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeWithLabel(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, boolean z, int i3, int i4, float f, float f2) {
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, 0, Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable5 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, i - placeable5.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable5.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, TextFieldImplKt.widthOrZero(placeable4), (z ? Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i2) : MathKt.roundToInt(TextFieldImplKt.getTextFieldPadding() * f2)) - MathKt.roundToInt((r0 - i3) * f), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, TextFieldImplKt.widthOrZero(placeable4), i4, 0.0f, 4, null);
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, TextFieldImplKt.widthOrZero(placeable4), i4, 0.0f, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeWithoutLabel(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, boolean z, float f, PaddingValues paddingValues) {
        int iRoundToInt = MathKt.roundToInt(paddingValues.getTop() * f);
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, Alignment.INSTANCE.getCenterVertically().align(placeable3.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i - placeable4.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i2), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, TextFieldImplKt.widthOrZero(placeable3), z ? Alignment.INSTANCE.getCenterVertically().align(placeable.getHeight(), i2) : iRoundToInt, 0.0f, 4, null);
        if (placeable2 != null) {
            if (z) {
                iRoundToInt = Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i2);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, TextFieldImplKt.widthOrZero(placeable3), iRoundToInt, 0.0f, 4, null);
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
    /* JADX WARN: Removed duplicated region for block: B:287:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x050d  */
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
    public static final /* synthetic */ void TextField(final String str, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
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
        Shape shapeCopy$default;
        Composer composer2;
        TextFieldColors textFieldColorsM1499textFieldColorsdx8h9Zs;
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1690895095);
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
                                            textFieldColorsM1499textFieldColorsdx8h9Zs = textFieldColors;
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
                                                shapeCopy$default = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
                                            } else {
                                                shapeCopy$default = shape;
                                            }
                                            int i36 = i27;
                                            if ((262144 & i4) == 0) {
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                modifier3 = modifier5;
                                                textFieldColorsM1499textFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1499textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 48, 2097151);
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
                                                shape2 = shapeCopy$default;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColorsM1499textFieldColorsdx8h9Zs = textFieldColors;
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
                                                shape2 = shapeCopy$default;
                                                i26 = i36;
                                            }
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1690895095, i28, i26, "androidx.compose.material.TextField (TextField.kt:258)");
                                        }
                                        int i37 = i28 & 2147483646;
                                        int i38 = (i26 & 14) | 1572864 | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752);
                                        int i39 = i26 << 3;
                                        TextField(str, (Function1<? super String, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1499textFieldColorsdx8h9Zs, composer2, i37, i38 | (29360128 & i39) | (234881024 & i39) | (i39 & 1879048192), 0);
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
                                        textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.5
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
                                                TextFieldKt.TextField(str, function1, modifier4, z11, z12, textStyle4, function210, function211, function212, function213, z13, visualTransformation3, keyboardOptions3, keyboardActions4, z14, i30, mutableInteractionSource4, shape3, textFieldColors2, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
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
                                        TextField(str, (Function1<? super String, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1499textFieldColorsdx8h9Zs, composer2, i372, i382 | (29360128 & i392) | (234881024 & i392) | (i392 & 1879048192), 0);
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
                                        textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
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
    /* JADX WARN: Removed duplicated region for block: B:244:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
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
    public static final void TextField(@NotNull final TextFieldValue textFieldValue, @NotNull final Function1<? super TextFieldValue, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, @Nullable Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, @Nullable VisualTransformation visualTransformation, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z4, int i, int i2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Shape shape, @Nullable TextFieldColors textFieldColors, @Nullable Composer composer, final int i3, final int i4, final int i5) {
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
        boolean z7;
        KeyboardOptions keyboardOptions2;
        int i27;
        KeyboardActions keyboardActions2;
        int i28;
        MutableInteractionSource mutableInteractionSource2;
        Shape textFieldShape;
        Composer composer2;
        TextFieldColors textFieldColors2;
        KeyboardActions keyboardActions3;
        boolean z8;
        boolean z9;
        TextStyle textStyle3;
        int i29;
        VisualTransformation visualTransformation2;
        boolean z10;
        int i30;
        int i31;
        MutableInteractionSource mutableInteractionSource3;
        Shape shape2;
        int i32;
        boolean z11;
        long jM3901getColor0d7_KjU;
        Composer composer3;
        final boolean z12;
        final VisualTransformation visualTransformation3;
        final TextStyle textStyle4;
        final TextFieldColors textFieldColors3;
        final boolean z13;
        final boolean z14;
        final int i33;
        final MutableInteractionSource mutableInteractionSource4;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Shape shape3;
        final KeyboardOptions keyboardOptions3;
        final int i34;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        final KeyboardActions keyboardActions4;
        final boolean z15;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-359119489);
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
                                        z15 = z3;
                                        visualTransformation3 = visualTransformation;
                                        z12 = z4;
                                        i33 = i;
                                        i34 = i2;
                                        mutableInteractionSource4 = mutableInteractionSource;
                                        shape3 = shape;
                                        textFieldColors3 = textFieldColors;
                                        composer3 = composerStartRestartGroup;
                                        z13 = z5;
                                        z14 = z6;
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
                                            TextStyle textStyle5 = textStyle2;
                                            i32 = i38;
                                            textStyle3 = textStyle5;
                                            z9 = z2;
                                            function28 = function23;
                                            function29 = function24;
                                            z7 = z3;
                                            visualTransformation2 = visualTransformation;
                                            keyboardOptions2 = keyboardOptions;
                                            keyboardActions3 = keyboardActions;
                                            z10 = z4;
                                            mutableInteractionSource3 = mutableInteractionSource;
                                            shape2 = shape;
                                            textFieldColors2 = textFieldColors;
                                            composer2 = composerStartRestartGroup;
                                            i29 = i6;
                                            function27 = function26;
                                            modifier3 = modifier2;
                                            z8 = z;
                                            i30 = i;
                                            i31 = i2;
                                        } else {
                                            modifier3 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                                            boolean z16 = i8 == 0 ? true : z;
                                            boolean z17 = i9 == 0 ? false : z2;
                                            if ((i5 & 32) != 0) {
                                                textStyle2 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                                                i6 &= -458753;
                                            }
                                            int i39 = i6;
                                            TextStyle textStyle6 = textStyle2;
                                            Function2<? super Composer, ? super Integer, Unit> function214 = i10 == 0 ? null : function25;
                                            function27 = i11 == 0 ? null : function26;
                                            function28 = i13 == 0 ? null : function23;
                                            function29 = i15 == 0 ? null : function24;
                                            z7 = i17 == 0 ? false : z3;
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
                                                textFieldShape = TextFieldDefaults.INSTANCE.getTextFieldShape(composerStartRestartGroup, 6);
                                            } else {
                                                textFieldShape = shape;
                                            }
                                            int i41 = i27;
                                            if ((i5 & 524288) == 0) {
                                                TextFieldColors textFieldColorsM1499textFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1499textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, 48, 2097151);
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                i32 = i41 & (-1879048193);
                                                z8 = z16;
                                                z9 = z17;
                                                textStyle3 = textStyle6;
                                                i29 = i39;
                                                function25 = function214;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
                                                shape2 = textFieldShape;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColors2 = textFieldColors;
                                                keyboardActions3 = keyboardActions2;
                                                z8 = z16;
                                                z9 = z17;
                                                textStyle3 = textStyle6;
                                                i29 = i39;
                                                function25 = function214;
                                                visualTransformation2 = none;
                                                z10 = z18;
                                                i30 = i28;
                                                i31 = i40;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                shape2 = textFieldShape;
                                                i32 = i41;
                                            }
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            z11 = z9;
                                        } else {
                                            z11 = z9;
                                            ComposerKt.traceEventStart(-359119489, i29, i32, "androidx.compose.material.TextField (TextField.kt:371)");
                                        }
                                        composer2.startReplaceableGroup(-833018012);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                            jM3901getColor0d7_KjU = textFieldColors2.textColor(z8, composer2, ((i29 >> 9) & 14) | ((i32 >> 24) & 112)).getValue().m2069unboximpl();
                                        }
                                        long j = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge = textStyle3.merge(new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                                        int i42 = (i32 >> 24) & 112;
                                        TextStyle textStyle7 = textStyle3;
                                        final TextFieldColors textFieldColors4 = textFieldColors2;
                                        final boolean z19 = z8;
                                        final boolean z20 = z7;
                                        Modifier modifier5 = modifier3;
                                        Modifier modifierM587defaultMinSizeVpY3zN4 = SizeKt.m587defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m1487indicatorLinegv0btCI$default(textFieldDefaults, BackgroundKt.m201backgroundbw27NRU(modifier3, textFieldColors2.backgroundColor(z8, composer2, ((i29 >> 9) & 14) | i42).getValue().m2069unboximpl(), shape2), z19, z20, mutableInteractionSource3, textFieldColors4, 0.0f, 0.0f, 48, null), z20, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6)), textFieldDefaults.m1494getMinWidthD9Ej5fM(), textFieldDefaults.m1493getMinHeightD9Ej5fM());
                                        SolidColor solidColor = new SolidColor(textFieldColors4.cursorColor(z20, composer2, (i32 & 14) | i42).getValue().m2069unboximpl(), null);
                                        final Function2<? super Composer, ? super Integer, Unit> function215 = function25;
                                        final boolean z21 = z10;
                                        final VisualTransformation visualTransformation4 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function216 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function217 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function218 = function29;
                                        int i43 = i32 << 12;
                                        boolean z22 = z11;
                                        Shape shape4 = shape2;
                                        Composer composer4 = composer2;
                                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifierM587defaultMinSizeVpY3zN4, z8, z22, textStyleMerge, keyboardOptions4, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, solidColor, ComposableLambdaKt.composableLambda(composer2, -126640971, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function219, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function219, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function219, @Nullable Composer composer5, int i44) {
                                                Composer composer6;
                                                int i45;
                                                if ((i44 & 14) == 0) {
                                                    composer6 = composer5;
                                                    i45 = i44 | (composer6.changedInstance(function219) ? 4 : 2);
                                                } else {
                                                    composer6 = composer5;
                                                    i45 = i44;
                                                }
                                                if ((i45 & 91) == 18 && composer6.getSkipping()) {
                                                    composer6.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-126640971, i45, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:403)");
                                                }
                                                TextFieldDefaults.INSTANCE.TextFieldDecorationBox(textFieldValue.getText(), function219, z19, z21, visualTransformation4, mutableInteractionSource5, z20, function215, function216, function217, function218, textFieldColors4, null, composer6, (i45 << 3) & 112, ConfigPackage.FRAME_SIZE_4, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer4, (i29 & 64638) | (i43 & 3670016) | (i43 & 29360128) | (234881024 & i43) | (i43 & 1879048192), ((i32 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i32 & 112) | ((i32 >> 12) & 7168), 4096);
                                        composer3 = composer4;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        VisualTransformation visualTransformation5 = visualTransformation2;
                                        z12 = z10;
                                        visualTransformation3 = visualTransformation5;
                                        textStyle4 = textStyle7;
                                        textFieldColors3 = textFieldColors4;
                                        z13 = z8;
                                        z14 = z22;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        function210 = function215;
                                        function211 = function27;
                                        function212 = function28;
                                        shape3 = shape4;
                                        keyboardOptions3 = keyboardOptions4;
                                        i34 = i31;
                                        function213 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z15 = z20;
                                        modifier4 = modifier5;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.8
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

                                            public final void invoke(@Nullable Composer composer5, int i44) {
                                                TextFieldKt.TextField(textFieldValue, function1, modifier4, z13, z14, textStyle4, function210, function211, function212, function213, z15, visualTransformation3, keyboardOptions3, keyboardActions4, z12, i33, i34, mutableInteractionSource4, shape3, textFieldColors3, composer5, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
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
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composer2.startReplaceableGroup(-833018012);
                                        jM3901getColor0d7_KjU = textStyle3.m3901getColor0d7_KjU();
                                        if (jM3901getColor0d7_KjU == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
                                        }
                                        long j2 = jM3901getColor0d7_KjU;
                                        composer2.endReplaceableGroup();
                                        TextStyle textStyleMerge2 = textStyle3.merge(new TextStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                        TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                                        int i422 = (i32 >> 24) & 112;
                                        TextStyle textStyle72 = textStyle3;
                                        final TextFieldColors textFieldColors42 = textFieldColors2;
                                        final boolean z192 = z8;
                                        final boolean z202 = z7;
                                        Modifier modifier52 = modifier3;
                                        Modifier modifierM587defaultMinSizeVpY3zN42 = SizeKt.m587defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m1487indicatorLinegv0btCI$default(textFieldDefaults2, BackgroundKt.m201backgroundbw27NRU(modifier3, textFieldColors2.backgroundColor(z8, composer2, ((i29 >> 9) & 14) | i422).getValue().m2069unboximpl(), shape2), z192, z202, mutableInteractionSource3, textFieldColors42, 0.0f, 0.0f, 48, null), z202, Strings_androidKt.m1452getString4foXLRw(Strings.INSTANCE.m1447getDefaultErrorMessageUdPEhr4(), composer2, 6)), textFieldDefaults2.m1494getMinWidthD9Ej5fM(), textFieldDefaults2.m1493getMinHeightD9Ej5fM());
                                        SolidColor solidColor2 = new SolidColor(textFieldColors42.cursorColor(z202, composer2, (i32 & 14) | i422).getValue().m2069unboximpl(), null);
                                        final Function2<? super Composer, ? super Integer, Unit> function2152 = function25;
                                        final boolean z212 = z10;
                                        final VisualTransformation visualTransformation42 = visualTransformation2;
                                        final MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                        final Function2<? super Composer, ? super Integer, Unit> function2162 = function27;
                                        final Function2<? super Composer, ? super Integer, Unit> function2172 = function28;
                                        final Function2<? super Composer, ? super Integer, Unit> function2182 = function29;
                                        int i432 = i32 << 12;
                                        boolean z222 = z11;
                                        Shape shape42 = shape2;
                                        Composer composer42 = composer2;
                                        KeyboardOptions keyboardOptions42 = keyboardOptions2;
                                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifierM587defaultMinSizeVpY3zN42, z8, z222, textStyleMerge2, keyboardOptions42, keyboardActions3, z10, i30, i31, visualTransformation2, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource3, solidColor2, ComposableLambdaKt.composableLambda(composer2, -126640971, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function219, Composer composer5, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function219, composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @Composable
                                            @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
                                            public final void invoke(@NotNull Function2<? super Composer, ? super Integer, Unit> function219, @Nullable Composer composer5, int i44) {
                                                Composer composer6;
                                                int i45;
                                                if ((i44 & 14) == 0) {
                                                    composer6 = composer5;
                                                    i45 = i44 | (composer6.changedInstance(function219) ? 4 : 2);
                                                } else {
                                                    composer6 = composer5;
                                                    i45 = i44;
                                                }
                                                if ((i45 & 91) == 18 && composer6.getSkipping()) {
                                                    composer6.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-126640971, i45, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:403)");
                                                }
                                                TextFieldDefaults.INSTANCE.TextFieldDecorationBox(textFieldValue.getText(), function219, z192, z212, visualTransformation42, mutableInteractionSource52, z202, function2152, function2162, function2172, function2182, textFieldColors42, null, composer6, (i45 << 3) & 112, ConfigPackage.FRAME_SIZE_4, 4096);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer42, (i29 & 64638) | (i432 & 3670016) | (i432 & 29360128) | (234881024 & i432) | (i432 & 1879048192), ((i32 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i32 & 112) | ((i32 >> 12) & 7168), 4096);
                                        composer3 = composer42;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        VisualTransformation visualTransformation52 = visualTransformation2;
                                        z12 = z10;
                                        visualTransformation3 = visualTransformation52;
                                        textStyle4 = textStyle72;
                                        textFieldColors3 = textFieldColors42;
                                        z13 = z8;
                                        z14 = z222;
                                        i33 = i30;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        function210 = function2152;
                                        function211 = function27;
                                        function212 = function28;
                                        shape3 = shape42;
                                        keyboardOptions3 = keyboardOptions42;
                                        i34 = i31;
                                        function213 = function29;
                                        keyboardActions4 = keyboardActions3;
                                        z15 = z202;
                                        modifier4 = modifier52;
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
    public static final /* synthetic */ void TextField(final TextFieldValue textFieldValue, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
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
        Shape textFieldShape;
        Composer composer2;
        TextFieldColors textFieldColorsM1499textFieldColorsdx8h9Zs;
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1576622884);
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
                                            textFieldColorsM1499textFieldColorsdx8h9Zs = textFieldColors;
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
                                                textFieldShape = TextFieldDefaults.INSTANCE.getTextFieldShape(composerStartRestartGroup, 6);
                                            } else {
                                                textFieldShape = shape;
                                            }
                                            int i36 = i27;
                                            if ((262144 & i4) == 0) {
                                                composer2 = composerStartRestartGroup;
                                                keyboardActions3 = keyboardActions2;
                                                modifier3 = modifier5;
                                                textFieldColorsM1499textFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m1499textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 48, 2097151);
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
                                                shape2 = textFieldShape;
                                            } else {
                                                composer2 = composerStartRestartGroup;
                                                textFieldColorsM1499textFieldColorsdx8h9Zs = textFieldColors;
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
                                                shape2 = textFieldShape;
                                                i26 = i36;
                                            }
                                        }
                                        composer2.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1576622884, i28, i26, "androidx.compose.material.TextField (TextField.kt:446)");
                                        }
                                        int i37 = i28 & 2147483646;
                                        int i38 = (i26 & 14) | 1572864 | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752);
                                        int i39 = i26 << 3;
                                        TextField(textFieldValue, (Function1<? super TextFieldValue, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1499textFieldColorsdx8h9Zs, composer2, i37, i38 | (29360128 & i39) | (234881024 & i39) | (i39 & 1879048192), 0);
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
                                        textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt.TextField.10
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
                                                TextFieldKt.TextField(textFieldValue, function1, modifier4, z11, z12, textStyle4, function210, function211, function212, function213, z13, visualTransformation3, keyboardOptions3, keyboardActions4, z14, i30, mutableInteractionSource4, shape3, textFieldColors2, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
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
                                        TextField(textFieldValue, (Function1<? super TextFieldValue, Unit>) function1, modifier3, z7, z8, textStyle2, (Function2<? super Composer, ? super Integer, Unit>) function25, (Function2<? super Composer, ? super Integer, Unit>) function27, (Function2<? super Composer, ? super Integer, Unit>) function28, (Function2<? super Composer, ? super Integer, Unit>) function29, z9, visualTransformation2, keyboardOptions2, keyboardActions3, z10, i29, 1, mutableInteractionSource3, shape2, textFieldColorsM1499textFieldColorsdx8h9Zs, composer2, i372, i382 | (29360128 & i392) | (234881024 & i392) | (i392 & 1879048192), 0);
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
                                        textFieldColors2 = textFieldColorsM1499textFieldColorsdx8h9Zs;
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
