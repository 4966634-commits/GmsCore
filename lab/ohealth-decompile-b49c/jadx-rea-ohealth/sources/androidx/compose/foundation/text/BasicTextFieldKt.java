package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010\"\u001aì\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010$\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020%2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010&\u001aì\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020%2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020%X\u008a\u008e\u0002"}, d2 = {"BasicTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "foundation_release", "textFieldValueState", "lastTextValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,400:1\n25#2:401\n25#2:408\n36#2:421\n25#2:434\n25#2:447\n25#2:454\n1116#3,6:402\n1116#3,6:409\n1116#3,6:415\n1116#3,6:422\n1116#3,6:428\n1116#3,6:435\n1116#3,6:441\n1116#3,6:448\n1116#3,6:455\n81#4:461\n107#4,2:462\n81#4:464\n107#4,2:465\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n*L\n142#1:401\n149#1:408\n164#1:421\n292#1:434\n336#1:447\n376#1:454\n142#1:402,6\n149#1:409,6\n155#1:415,6\n164#1:422,6\n168#1:428,6\n292#1:435,6\n299#1:441,6\n336#1:448,6\n376#1:455,6\n149#1:461\n149#1:462,2\n164#1:464\n164#1:465,2\n*E\n"})
/* loaded from: classes.dex */
public final class BasicTextFieldKt {
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z3, int i, int i2, @Nullable VisualTransformation visualTransformation, @Nullable Function1<? super TextLayoutResult, Unit> function12, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        int i9;
        TextStyle textStyle2;
        int i10;
        KeyboardOptions keyboardOptions2;
        int i11;
        KeyboardActions keyboardActions2;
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
        KeyboardActions keyboardActions3;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        boolean z6;
        Brush solidColor;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M841getLambda1$foundation_release;
        boolean z7;
        int i27;
        int i28;
        boolean z8;
        TextStyle textStyle3;
        KeyboardOptions keyboardOptions3;
        VisualTransformation visualTransformation2;
        Modifier modifier3;
        Function1<? super TextLayoutResult, Unit> function13;
        KeyboardActions keyboardActions4;
        MutableInteractionSource mutableInteractionSource4;
        Brush brush2;
        boolean z9;
        Object objRememberedValue;
        Composer.Companion companion;
        int i29;
        boolean zChanged;
        Modifier modifier4;
        boolean zChanged2;
        Object objRememberedValue2;
        final MutableState mutableState;
        boolean zChanged3;
        Object objRememberedValue3;
        Composer composer2;
        final TextStyle textStyle4;
        final MutableInteractionSource mutableInteractionSource5;
        final Brush brush3;
        final boolean z10;
        final boolean z11;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        final KeyboardOptions keyboardOptions4;
        final boolean z12;
        final Modifier modifier5;
        final VisualTransformation visualTransformation3;
        final Function1<? super TextLayoutResult, Unit> function14;
        final KeyboardActions keyboardActions5;
        final int i30;
        final int i31;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(945255183);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 112) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i32 = i5 & 4;
        if (i32 != 0) {
            i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i3 & 896) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 == 0) {
                i6 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i3 & 7168) == 0) {
                    z4 = z;
                    i6 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
                }
                i8 = i5 & 16;
                if (i8 != 0) {
                    i6 |= 24576;
                    z5 = z2;
                } else {
                    z5 = z2;
                    if ((i3 & 57344) == 0) {
                        i6 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                    }
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i3 & 458752) == 0) {
                        i6 |= composerStartRestartGroup.changed(textStyle2) ? 131072 : 65536;
                    }
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & 3670016) == 0) {
                        i6 |= composerStartRestartGroup.changed(keyboardOptions2) ? 1048576 : 524288;
                    }
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i3 & 29360128) == 0) {
                        i6 |= composerStartRestartGroup.changed(keyboardActions2) ? 8388608 : 4194304;
                    }
                }
                i12 = i5 & 256;
                if (i12 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 234881024) == 0) {
                    i6 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
                }
                if ((i3 & 1879048192) == 0) {
                    i6 |= ((i5 & 512) == 0 && composerStartRestartGroup.changed(i)) ? 536870912 : 268435456;
                }
                i13 = i5 & 1024;
                if (i13 != 0) {
                    i15 = i4 | 6;
                    i14 = i13;
                } else if ((i4 & 14) == 0) {
                    i14 = i13;
                    i15 = i4 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
                } else {
                    i14 = i13;
                    i15 = i4;
                }
                i16 = i5 & 2048;
                if (i16 != 0) {
                    i15 |= 48;
                    i17 = i16;
                } else if ((i4 & 112) == 0) {
                    i17 = i16;
                    i15 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                } else {
                    i17 = i16;
                }
                int i33 = i15;
                i18 = i5 & 4096;
                if (i18 != 0) {
                    i19 = i33 | RendererCapabilities.DECODER_SUPPORT_MASK;
                } else {
                    int i34 = i33;
                    if ((i4 & 896) == 0) {
                        i34 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
                    }
                    i19 = i34;
                }
                i20 = i5 & 8192;
                if (i20 != 0) {
                    i21 = i19 | ConfigPackage.FRAME_SIZE_4;
                } else {
                    int i35 = i19;
                    if ((i4 & 7168) == 0) {
                        i21 = i35 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                    } else {
                        i21 = i35;
                    }
                }
                i22 = i5 & 16384;
                if (i22 != 0) {
                    i21 |= 24576;
                } else {
                    if ((i4 & 57344) == 0) {
                        i23 = i21 | (composerStartRestartGroup.changed(brush) ? 16384 : 8192);
                    }
                    i24 = i5 & 32768;
                    if (i24 != 0) {
                        if ((i4 & 458752) == 0) {
                            i25 = composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                        }
                        int i36 = i23;
                        if ((i6 & 1533916891) == 306783378 && (374491 & i36) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            i31 = i;
                            mutableInteractionSource5 = mutableInteractionSource;
                            function32 = function3;
                            composer2 = composerStartRestartGroup;
                            z10 = z4;
                            keyboardActions5 = keyboardActions2;
                            z11 = z5;
                            textStyle4 = textStyle2;
                            keyboardOptions4 = keyboardOptions2;
                            modifier5 = modifier2;
                            z12 = z3;
                            i30 = i2;
                            visualTransformation3 = visualTransformation;
                            function14 = function12;
                            brush3 = brush;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i32 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i7 != 0) {
                                    z4 = true;
                                }
                                if (i8 != 0) {
                                    z5 = false;
                                }
                                if (i9 != 0) {
                                    textStyle2 = TextStyle.INSTANCE.getDefault();
                                }
                                if (i10 != 0) {
                                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                }
                                KeyboardActions keyboardActions6 = i11 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
                                boolean z13 = i12 == 0 ? false : z3;
                                if ((i5 & 512) == 0) {
                                    i26 = z13 ? 1 : Integer.MAX_VALUE;
                                    i6 &= -1879048193;
                                } else {
                                    i26 = i;
                                }
                                int i37 = i14 == 0 ? 1 : i2;
                                VisualTransformation none = i17 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                Function1<? super TextLayoutResult, Unit> function15 = i18 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.1
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                        invoke2(textLayoutResult);
                                        return Unit.INSTANCE;
                                    }
                                } : function12;
                                if (i20 == 0) {
                                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                    keyboardActions3 = keyboardActions6;
                                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue4;
                                } else {
                                    keyboardActions3 = keyboardActions6;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                                if (i22 == 0) {
                                    z6 = z13;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    z6 = z13;
                                    solidColor = brush;
                                }
                                function3M841getLambda1$foundation_release = i24 == 0 ? ComposableSingletons$BasicTextFieldKt.INSTANCE.m841getLambda1$foundation_release() : function3;
                                z7 = z4;
                                i27 = i26;
                                i28 = i37;
                                z8 = z5;
                                textStyle3 = textStyle2;
                                keyboardOptions3 = keyboardOptions2;
                                visualTransformation2 = none;
                                modifier3 = modifier2;
                                function13 = function15;
                                keyboardActions4 = keyboardActions3;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                brush2 = solidColor;
                                z9 = z6;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i5 & 512) != 0) {
                                    i6 &= -1879048193;
                                }
                                z9 = z3;
                                i27 = i;
                                i28 = i2;
                                visualTransformation2 = visualTransformation;
                                function3M841getLambda1$foundation_release = function3;
                                z7 = z4;
                                z8 = z5;
                                keyboardOptions3 = keyboardOptions2;
                                modifier3 = modifier2;
                                function13 = function12;
                                brush2 = brush;
                                keyboardActions4 = keyboardActions2;
                                textStyle3 = textStyle2;
                                mutableInteractionSource4 = mutableInteractionSource;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(945255183, i6, i36, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:145)");
                            }
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            companion = Composer.INSTANCE;
                            if (objRememberedValue != companion.getEmpty()) {
                                i29 = i27;
                                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                                objRememberedValue = objMutableStateOf$default;
                            } else {
                                i29 = i27;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final MutableState mutableState2 = (MutableState) objRememberedValue;
                            final TextFieldValue textFieldValueM4105copy3r_uNRQ$default = TextFieldValue.m4105copy3r_uNRQ$default(BasicTextField$lambda$2(mutableState2), str, 0L, (TextRange) null, 6, (Object) null);
                            int i38 = i28;
                            composerStartRestartGroup.startReplaceableGroup(223633121);
                            zChanged = composerStartRestartGroup.changed(textFieldValueM4105copy3r_uNRQ$default) | composerStartRestartGroup.changed(mutableState2);
                            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                modifier4 = modifier3;
                                if (objRememberedValue5 == companion.getEmpty()) {
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                EffectsKt.SideEffect((Function0) objRememberedValue5, composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                zChanged2 = composerStartRestartGroup.changed(str);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == companion.getEmpty()) {
                                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableState = (MutableState) objRememberedValue2;
                                ImeOptions imeOptions$foundation_release = keyboardOptions3.toImeOptions$foundation_release(z9);
                                boolean z14 = !z9;
                                int i39 = !z9 ? 1 : i38;
                                int i40 = !z9 ? 1 : i29;
                                composerStartRestartGroup.startReplaceableGroup(223633776);
                                zChanged3 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                KeyboardOptions keyboardOptions5 = keyboardOptions3;
                                if (!zChanged3 || objRememberedValue3 == companion.getEmpty()) {
                                    objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                            invoke2(textFieldValue);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
                                            mutableState2.setValue(textFieldValue);
                                            boolean zAreEqual = Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$6(mutableState), textFieldValue.getText());
                                            mutableState.setValue(textFieldValue.getText());
                                            if (zAreEqual) {
                                                return;
                                            }
                                            function1.invoke(textFieldValue.getText());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                int i41 = i36 << 9;
                                Modifier modifier6 = modifier4;
                                composer2 = composerStartRestartGroup;
                                CoreTextFieldKt.CoreTextField(textFieldValueM4105copy3r_uNRQ$default, (Function1) objRememberedValue3, modifier6, textStyle3, visualTransformation2, function13, mutableInteractionSource4, brush2, z14, i40, i39, imeOptions$foundation_release, keyboardActions4, z7, z8, function3M841getLambda1$foundation_release, composer2, (i6 & 896) | ((i6 >> 6) & 7168) | (i41 & 57344) | (i41 & 458752) | (3670016 & i41) | (i41 & 29360128), (i6 & 57344) | ((i6 >> 15) & 896) | (i6 & 7168) | (i36 & 458752), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                textStyle4 = textStyle3;
                                mutableInteractionSource5 = mutableInteractionSource4;
                                brush3 = brush2;
                                z10 = z7;
                                z11 = z8;
                                function32 = function3M841getLambda1$foundation_release;
                                keyboardOptions4 = keyboardOptions5;
                                z12 = z9;
                                modifier5 = modifier6;
                                visualTransformation3 = visualTransformation2;
                                function14 = function13;
                                keyboardActions5 = keyboardActions4;
                                i30 = i38;
                                i31 = i29;
                            } else {
                                modifier4 = modifier3;
                            }
                            objRememberedValue5 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (TextRange.m3864equalsimpl0(textFieldValueM4105copy3r_uNRQ$default.getSelection(), BasicTextFieldKt.BasicTextField$lambda$2(mutableState2).getSelection()) && Intrinsics.areEqual(textFieldValueM4105copy3r_uNRQ$default.getComposition(), BasicTextFieldKt.BasicTextField$lambda$2(mutableState2).getComposition())) {
                                        return;
                                    }
                                    mutableState2.setValue(textFieldValueM4105copy3r_uNRQ$default);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            composerStartRestartGroup.endReplaceableGroup();
                            EffectsKt.SideEffect((Function0) objRememberedValue5, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            zChanged2 = composerStartRestartGroup.changed(str);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (zChanged2) {
                                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableState = (MutableState) objRememberedValue2;
                                ImeOptions imeOptions$foundation_release2 = keyboardOptions3.toImeOptions$foundation_release(z9);
                                boolean z142 = !z9;
                                if (!z9) {
                                }
                                if (!z9) {
                                }
                                composerStartRestartGroup.startReplaceableGroup(223633776);
                                zChanged3 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                KeyboardOptions keyboardOptions52 = keyboardOptions3;
                                if (!zChanged3) {
                                    objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                            invoke2(textFieldValue);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
                                            mutableState2.setValue(textFieldValue);
                                            boolean zAreEqual = Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$6(mutableState), textFieldValue.getText());
                                            mutableState.setValue(textFieldValue.getText());
                                            if (zAreEqual) {
                                                return;
                                            }
                                            function1.invoke(textFieldValue.getText());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    int i412 = i36 << 9;
                                    Modifier modifier62 = modifier4;
                                    composer2 = composerStartRestartGroup;
                                    CoreTextFieldKt.CoreTextField(textFieldValueM4105copy3r_uNRQ$default, (Function1) objRememberedValue3, modifier62, textStyle3, visualTransformation2, function13, mutableInteractionSource4, brush2, z142, i40, i39, imeOptions$foundation_release2, keyboardActions4, z7, z8, function3M841getLambda1$foundation_release, composer2, (i6 & 896) | ((i6 >> 6) & 7168) | (i412 & 57344) | (i412 & 458752) | (3670016 & i412) | (i412 & 29360128), (i6 & 57344) | ((i6 >> 15) & 896) | (i6 & 7168) | (i36 & 458752), 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    textStyle4 = textStyle3;
                                    mutableInteractionSource5 = mutableInteractionSource4;
                                    brush3 = brush2;
                                    z10 = z7;
                                    z11 = z8;
                                    function32 = function3M841getLambda1$foundation_release;
                                    keyboardOptions4 = keyboardOptions52;
                                    z12 = z9;
                                    modifier5 = modifier62;
                                    visualTransformation3 = visualTransformation2;
                                    function14 = function13;
                                    keyboardActions5 = keyboardActions4;
                                    i30 = i38;
                                    i31 = i29;
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.5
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

                                public final void invoke(@Nullable Composer composer3, int i42) {
                                    BasicTextFieldKt.BasicTextField(str, function1, modifier5, z10, z11, textStyle4, keyboardOptions4, keyboardActions5, z12, i31, i30, visualTransformation3, function14, mutableInteractionSource5, brush3, function32, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i25 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i23 |= i25;
                    int i362 = i23;
                    if ((i6 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0) {
                            if (i32 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i11 == 0) {
                            }
                            if (i12 == 0) {
                            }
                            if ((i5 & 512) == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            if (i20 == 0) {
                            }
                            if (i22 == 0) {
                            }
                            if (i24 == 0) {
                            }
                            z7 = z4;
                            i27 = i26;
                            i28 = i37;
                            z8 = z5;
                            textStyle3 = textStyle2;
                            keyboardOptions3 = keyboardOptions2;
                            visualTransformation2 = none;
                            modifier3 = modifier2;
                            function13 = function15;
                            keyboardActions4 = keyboardActions3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            brush2 = solidColor;
                            z9 = z6;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            companion = Composer.INSTANCE;
                            if (objRememberedValue != companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final MutableState<TextFieldValue> mutableState22 = (MutableState) objRememberedValue;
                            final TextFieldValue textFieldValueM4105copy3r_uNRQ$default2 = TextFieldValue.m4105copy3r_uNRQ$default(BasicTextField$lambda$2(mutableState22), str, 0L, (TextRange) null, 6, (Object) null);
                            int i382 = i28;
                            composerStartRestartGroup.startReplaceableGroup(223633121);
                            zChanged = composerStartRestartGroup.changed(textFieldValueM4105copy3r_uNRQ$default2) | composerStartRestartGroup.changed(mutableState22);
                            Object objRememberedValue52 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                            }
                            objRememberedValue52 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (TextRange.m3864equalsimpl0(textFieldValueM4105copy3r_uNRQ$default2.getSelection(), BasicTextFieldKt.BasicTextField$lambda$2(mutableState22).getSelection()) && Intrinsics.areEqual(textFieldValueM4105copy3r_uNRQ$default2.getComposition(), BasicTextFieldKt.BasicTextField$lambda$2(mutableState22).getComposition())) {
                                        return;
                                    }
                                    mutableState22.setValue(textFieldValueM4105copy3r_uNRQ$default2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue52);
                            composerStartRestartGroup.endReplaceableGroup();
                            EffectsKt.SideEffect((Function0) objRememberedValue52, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            zChanged2 = composerStartRestartGroup.changed(str);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (zChanged2) {
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i23 = i21;
                i24 = i5 & 32768;
                if (i24 != 0) {
                }
                i23 |= i25;
                int i3622 = i23;
                if ((i6 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z4 = z;
            i8 = i5 & 16;
            if (i8 != 0) {
            }
            i9 = i5 & 32;
            if (i9 != 0) {
            }
            i10 = i5 & 64;
            if (i10 != 0) {
            }
            i11 = i5 & 128;
            if (i11 != 0) {
            }
            i12 = i5 & 256;
            if (i12 != 0) {
            }
            if ((i3 & 1879048192) == 0) {
            }
            i13 = i5 & 1024;
            if (i13 != 0) {
            }
            i16 = i5 & 2048;
            if (i16 != 0) {
            }
            int i332 = i15;
            i18 = i5 & 4096;
            if (i18 != 0) {
            }
            i20 = i5 & 8192;
            if (i20 != 0) {
            }
            i22 = i5 & 16384;
            if (i22 != 0) {
            }
            i23 = i21;
            i24 = i5 & 32768;
            if (i24 != 0) {
            }
            i23 |= i25;
            int i36222 = i23;
            if ((i6 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 == 0) {
        }
        z4 = z;
        i8 = i5 & 16;
        if (i8 != 0) {
        }
        i9 = i5 & 32;
        if (i9 != 0) {
        }
        i10 = i5 & 64;
        if (i10 != 0) {
        }
        i11 = i5 & 128;
        if (i11 != 0) {
        }
        i12 = i5 & 256;
        if (i12 != 0) {
        }
        if ((i3 & 1879048192) == 0) {
        }
        i13 = i5 & 1024;
        if (i13 != 0) {
        }
        i16 = i5 & 2048;
        if (i16 != 0) {
        }
        int i3322 = i15;
        i18 = i5 & 4096;
        if (i18 != 0) {
        }
        i20 = i5 & 8192;
        if (i20 != 0) {
        }
        i22 = i5 & 16384;
        if (i22 != 0) {
        }
        i23 = i21;
        i24 = i5 & 32768;
        if (i24 != 0) {
        }
        i23 |= i25;
        int i362222 = i23;
        if ((i6 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue BasicTextField$lambda$2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BasicTextField$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(@NotNull final TextFieldValue textFieldValue, @NotNull final Function1<? super TextFieldValue, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable TextStyle textStyle, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean z3, int i, int i2, @Nullable VisualTransformation visualTransformation, @Nullable Function1<? super TextLayoutResult, Unit> function12, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        int i9;
        TextStyle textStyle2;
        int i10;
        KeyboardOptions keyboardOptions2;
        int i11;
        KeyboardActions keyboardActions2;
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
        VisualTransformation none;
        Function1<? super TextLayoutResult, Unit> function13;
        boolean z6;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        int i28;
        Brush solidColor;
        MutableInteractionSource mutableInteractionSource4;
        TextStyle textStyle3;
        int i29;
        KeyboardOptions keyboardOptions3;
        int i30;
        KeyboardActions keyboardActions3;
        boolean z7;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M842getLambda2$foundation_release;
        boolean z8;
        Brush brush2;
        boolean z9;
        int i31;
        TextStyle textStyle4;
        boolean zChanged;
        MutableInteractionSource mutableInteractionSource5;
        final KeyboardActions keyboardActions4;
        Composer composer2;
        final int i32;
        final int i33;
        final boolean z10;
        final VisualTransformation visualTransformation2;
        final boolean z11;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        final Function1<? super TextLayoutResult, Unit> function14;
        final Brush brush3;
        final boolean z12;
        final KeyboardOptions keyboardOptions4;
        final MutableInteractionSource mutableInteractionSource6;
        final TextStyle textStyle5;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1804514146);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(textFieldValue) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 112) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i34 = i5 & 4;
        if (i34 != 0) {
            i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i3 & 896) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 == 0) {
                i6 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i3 & 7168) == 0) {
                    z4 = z;
                    i6 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
                }
                i8 = i5 & 16;
                if (i8 != 0) {
                    i6 |= 24576;
                    z5 = z2;
                } else {
                    z5 = z2;
                    if ((i3 & 57344) == 0) {
                        i6 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                    }
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i3 & 458752) == 0) {
                        i6 |= composerStartRestartGroup.changed(textStyle2) ? 131072 : 65536;
                    }
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & 3670016) == 0) {
                        i6 |= composerStartRestartGroup.changed(keyboardOptions2) ? 1048576 : 524288;
                    }
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i3 & 29360128) == 0) {
                        i6 |= composerStartRestartGroup.changed(keyboardActions2) ? 8388608 : 4194304;
                    }
                }
                i12 = i5 & 256;
                if (i12 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 234881024) == 0) {
                    i6 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
                }
                if ((i3 & 1879048192) == 0) {
                    i6 |= ((i5 & 512) == 0 && composerStartRestartGroup.changed(i)) ? 536870912 : 268435456;
                }
                i13 = i5 & 1024;
                if (i13 != 0) {
                    i15 = i4 | 6;
                    i14 = i13;
                } else if ((i4 & 14) == 0) {
                    i14 = i13;
                    i15 = i4 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
                } else {
                    i14 = i13;
                    i15 = i4;
                }
                i16 = i5 & 2048;
                if (i16 != 0) {
                    i15 |= 48;
                    i17 = i16;
                } else if ((i4 & 112) == 0) {
                    i17 = i16;
                    i15 |= composerStartRestartGroup.changed(visualTransformation) ? 32 : 16;
                } else {
                    i17 = i16;
                }
                int i35 = i15;
                i18 = i5 & 4096;
                if (i18 != 0) {
                    i19 = i35 | RendererCapabilities.DECODER_SUPPORT_MASK;
                } else {
                    int i36 = i35;
                    if ((i4 & 896) == 0) {
                        i36 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
                    }
                    i19 = i36;
                }
                i20 = i5 & 8192;
                if (i20 != 0) {
                    i21 = i19 | ConfigPackage.FRAME_SIZE_4;
                } else {
                    int i37 = i19;
                    if ((i4 & 7168) == 0) {
                        i21 = i37 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                    } else {
                        i21 = i37;
                    }
                }
                i22 = i5 & 16384;
                if (i22 != 0) {
                    i21 |= 24576;
                } else {
                    if ((i4 & 57344) == 0) {
                        i23 = i21 | (composerStartRestartGroup.changed(brush) ? 16384 : 8192);
                    }
                    i24 = i5 & 32768;
                    if (i24 != 0) {
                        if ((i4 & 458752) == 0) {
                            i25 = composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                        }
                        i26 = i23;
                        if ((i6 & 1533916891) == 306783378 && (374491 & i26) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            i32 = i;
                            function14 = function12;
                            function32 = function3;
                            composer2 = composerStartRestartGroup;
                            z11 = z4;
                            z12 = z5;
                            textStyle5 = textStyle2;
                            keyboardOptions4 = keyboardOptions2;
                            keyboardActions4 = keyboardActions2;
                            modifier3 = modifier2;
                            z10 = z3;
                            i33 = i2;
                            visualTransformation2 = visualTransformation;
                            mutableInteractionSource6 = mutableInteractionSource;
                            brush3 = brush;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i5 & 512) != 0) {
                                    i6 &= -1879048193;
                                }
                                z9 = z3;
                                i29 = i;
                                i30 = i2;
                                none = visualTransformation;
                                function13 = function12;
                                i31 = i6;
                                z8 = z4;
                                textStyle3 = textStyle2;
                                keyboardOptions3 = keyboardOptions2;
                                keyboardActions3 = keyboardActions2;
                                mutableInteractionSource4 = mutableInteractionSource;
                                brush2 = brush;
                                z7 = z5;
                                function3M842getLambda2$foundation_release = function3;
                            } else {
                                if (i34 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i7 != 0) {
                                    z4 = true;
                                }
                                boolean z13 = i8 == 0 ? false : z5;
                                TextStyle textStyle6 = i9 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
                                if (i10 != 0) {
                                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                }
                                if (i11 != 0) {
                                    keyboardActions2 = KeyboardActions.INSTANCE.getDefault();
                                }
                                boolean z14 = i12 == 0 ? false : z3;
                                if ((i5 & 512) == 0) {
                                    i27 = z14 ? 1 : Integer.MAX_VALUE;
                                    i6 &= -1879048193;
                                } else {
                                    i27 = i;
                                }
                                int i38 = i14 == 0 ? 1 : i2;
                                none = i17 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                function13 = i18 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                        invoke2(textLayoutResult);
                                        return Unit.INSTANCE;
                                    }
                                } : function12;
                                if (i20 == 0) {
                                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    z6 = z13;
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                } else {
                                    z6 = z13;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                                if (i22 == 0) {
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    i28 = i6;
                                    solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    i28 = i6;
                                    solidColor = brush;
                                }
                                if (i24 == 0) {
                                    TextStyle textStyle7 = textStyle6;
                                    function3M842getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m842getLambda2$foundation_release();
                                    textStyle3 = textStyle7;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    i29 = i27;
                                    keyboardOptions3 = keyboardOptions2;
                                    i30 = i38;
                                    keyboardActions3 = keyboardActions2;
                                    z7 = z6;
                                } else {
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    textStyle3 = textStyle6;
                                    i29 = i27;
                                    keyboardOptions3 = keyboardOptions2;
                                    i30 = i38;
                                    keyboardActions3 = keyboardActions2;
                                    z7 = z6;
                                    function3M842getLambda2$foundation_release = function3;
                                }
                                z8 = z4;
                                brush2 = solidColor;
                                z9 = z14;
                                i31 = i28;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                textStyle4 = textStyle3;
                            } else {
                                textStyle4 = textStyle3;
                                ComposerKt.traceEventStart(1804514146, i31, i26, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:295)");
                            }
                            ImeOptions imeOptions$foundation_release = keyboardOptions3.toImeOptions$foundation_release(z9);
                            MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource4;
                            Brush brush4 = brush2;
                            boolean z15 = !z9;
                            int i39 = !z9 ? 1 : i30;
                            Modifier modifier4 = modifier2;
                            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33 = function3M842getLambda2$foundation_release;
                            int i40 = !z9 ? 1 : i29;
                            composerStartRestartGroup.startReplaceableGroup(223641526);
                            zChanged = composerStartRestartGroup.changed(textFieldValue) | composerStartRestartGroup.changedInstance(function1);
                            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                mutableInteractionSource5 = mutableInteractionSource7;
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                int i41 = i26 << 9;
                                int i42 = ((i31 >> 6) & 7168) | (i31 & 910) | (i41 & 57344) | (i41 & 458752) | (i41 & 3670016) | (i41 & 29360128);
                                int i43 = (i31 & 7168) | ((i31 >> 15) & 896) | (i31 & 57344) | (i26 & 458752);
                                boolean z16 = z9;
                                Function1<? super TextLayoutResult, Unit> function15 = function13;
                                TextStyle textStyle8 = textStyle4;
                                KeyboardOptions keyboardOptions5 = keyboardOptions3;
                                VisualTransformation visualTransformation3 = none;
                                MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource5;
                                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue2, modifier4, textStyle8, visualTransformation3, function15, mutableInteractionSource8, brush4, z15, i40, i39, imeOptions$foundation_release, keyboardActions3, z8, z7, function33, composerStartRestartGroup, i42, i43, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                keyboardActions4 = keyboardActions3;
                                composer2 = composerStartRestartGroup;
                                i32 = i29;
                                i33 = i30;
                                z10 = z16;
                                visualTransformation2 = visualTransformation3;
                                z11 = z8;
                                function32 = function33;
                                function14 = function15;
                                brush3 = brush4;
                                z12 = z7;
                                keyboardOptions4 = keyboardOptions5;
                                mutableInteractionSource6 = mutableInteractionSource8;
                                textStyle5 = textStyle8;
                                modifier3 = modifier4;
                            } else {
                                mutableInteractionSource5 = mutableInteractionSource7;
                            }
                            objRememberedValue2 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            composerStartRestartGroup.endReplaceableGroup();
                            int i412 = i26 << 9;
                            int i422 = ((i31 >> 6) & 7168) | (i31 & 910) | (i412 & 57344) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128);
                            int i432 = (i31 & 7168) | ((i31 >> 15) & 896) | (i31 & 57344) | (i26 & 458752);
                            boolean z162 = z9;
                            Function1<? super TextLayoutResult, Unit> function152 = function13;
                            TextStyle textStyle82 = textStyle4;
                            KeyboardOptions keyboardOptions52 = keyboardOptions3;
                            VisualTransformation visualTransformation32 = none;
                            MutableInteractionSource mutableInteractionSource82 = mutableInteractionSource5;
                            CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue2, modifier4, textStyle82, visualTransformation32, function152, mutableInteractionSource82, brush4, z15, i40, i39, imeOptions$foundation_release, keyboardActions3, z8, z7, function33, composerStartRestartGroup, i422, i432, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            keyboardActions4 = keyboardActions3;
                            composer2 = composerStartRestartGroup;
                            i32 = i29;
                            i33 = i30;
                            z10 = z162;
                            visualTransformation2 = visualTransformation32;
                            z11 = z8;
                            function32 = function33;
                            function14 = function152;
                            brush3 = brush4;
                            z12 = z7;
                            keyboardOptions4 = keyboardOptions52;
                            mutableInteractionSource6 = mutableInteractionSource82;
                            textStyle5 = textStyle82;
                            modifier3 = modifier4;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.9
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

                                public final void invoke(@Nullable Composer composer3, int i44) {
                                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z11, z12, textStyle5, keyboardOptions4, keyboardActions4, z10, i32, i33, visualTransformation2, function14, mutableInteractionSource6, brush3, function32, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i25 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i23 |= i25;
                    i26 = i23;
                    if ((i6 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) == 0) {
                            if (i34 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 == 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i12 == 0) {
                            }
                            if ((i5 & 512) == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            if (i20 == 0) {
                            }
                            if (i22 == 0) {
                            }
                            if (i24 == 0) {
                            }
                            z8 = z4;
                            brush2 = solidColor;
                            z9 = z14;
                            i31 = i28;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            ImeOptions imeOptions$foundation_release2 = keyboardOptions3.toImeOptions$foundation_release(z9);
                            MutableInteractionSource mutableInteractionSource72 = mutableInteractionSource4;
                            Brush brush42 = brush2;
                            boolean z152 = !z9;
                            if (!z9) {
                            }
                            Modifier modifier42 = modifier2;
                            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function332 = function3M842getLambda2$foundation_release;
                            if (!z9) {
                            }
                            composerStartRestartGroup.startReplaceableGroup(223641526);
                            zChanged = composerStartRestartGroup.changed(textFieldValue) | composerStartRestartGroup.changedInstance(function1);
                            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                            }
                            objRememberedValue22 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
                            composerStartRestartGroup.endReplaceableGroup();
                            int i4122 = i26 << 9;
                            int i4222 = ((i31 >> 6) & 7168) | (i31 & 910) | (i4122 & 57344) | (i4122 & 458752) | (i4122 & 3670016) | (i4122 & 29360128);
                            int i4322 = (i31 & 7168) | ((i31 >> 15) & 896) | (i31 & 57344) | (i26 & 458752);
                            boolean z1622 = z9;
                            Function1<? super TextLayoutResult, Unit> function1522 = function13;
                            TextStyle textStyle822 = textStyle4;
                            KeyboardOptions keyboardOptions522 = keyboardOptions3;
                            VisualTransformation visualTransformation322 = none;
                            MutableInteractionSource mutableInteractionSource822 = mutableInteractionSource5;
                            CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue22, modifier42, textStyle822, visualTransformation322, function1522, mutableInteractionSource822, brush42, z152, i40, i39, imeOptions$foundation_release2, keyboardActions3, z8, z7, function332, composerStartRestartGroup, i4222, i4322, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            keyboardActions4 = keyboardActions3;
                            composer2 = composerStartRestartGroup;
                            i32 = i29;
                            i33 = i30;
                            z10 = z1622;
                            visualTransformation2 = visualTransformation322;
                            z11 = z8;
                            function32 = function332;
                            function14 = function1522;
                            brush3 = brush42;
                            z12 = z7;
                            keyboardOptions4 = keyboardOptions522;
                            mutableInteractionSource6 = mutableInteractionSource822;
                            textStyle5 = textStyle822;
                            modifier3 = modifier42;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i23 = i21;
                i24 = i5 & 32768;
                if (i24 != 0) {
                }
                i23 |= i25;
                i26 = i23;
                if ((i6 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z4 = z;
            i8 = i5 & 16;
            if (i8 != 0) {
            }
            i9 = i5 & 32;
            if (i9 != 0) {
            }
            i10 = i5 & 64;
            if (i10 != 0) {
            }
            i11 = i5 & 128;
            if (i11 != 0) {
            }
            i12 = i5 & 256;
            if (i12 != 0) {
            }
            if ((i3 & 1879048192) == 0) {
            }
            i13 = i5 & 1024;
            if (i13 != 0) {
            }
            i16 = i5 & 2048;
            if (i16 != 0) {
            }
            int i352 = i15;
            i18 = i5 & 4096;
            if (i18 != 0) {
            }
            i20 = i5 & 8192;
            if (i20 != 0) {
            }
            i22 = i5 & 16384;
            if (i22 != 0) {
            }
            i23 = i21;
            i24 = i5 & 32768;
            if (i24 != 0) {
            }
            i23 |= i25;
            i26 = i23;
            if ((i6 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 == 0) {
        }
        z4 = z;
        i8 = i5 & 16;
        if (i8 != 0) {
        }
        i9 = i5 & 32;
        if (i9 != 0) {
        }
        i10 = i5 & 64;
        if (i10 != 0) {
        }
        i11 = i5 & 128;
        if (i11 != 0) {
        }
        i12 = i5 & 256;
        if (i12 != 0) {
        }
        if ((i3 & 1879048192) == 0) {
        }
        i13 = i5 & 1024;
        if (i13 != 0) {
        }
        i16 = i5 & 2048;
        if (i16 != 0) {
        }
        int i3522 = i15;
        i18 = i5 & 4096;
        if (i18 != 0) {
        }
        i20 = i5 & 8192;
        if (i20 != 0) {
        }
        i22 = i5 & 16384;
        if (i22 != 0) {
        }
        i23 = i21;
        i24 = i5 & 32768;
        if (i24 != 0) {
        }
        i23 |= i25;
        i26 = i23;
        if ((i6 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012b  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void BasicTextField(final String str, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, VisualTransformation visualTransformation, Function1 function12, MutableInteractionSource mutableInteractionSource, Brush brush, Function3 function3, Composer composer, final int i2, final int i3, final int i4) {
        String str2;
        int i5;
        Function1 function13;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        int i9;
        TextStyle textStyle2;
        int i10;
        KeyboardOptions keyboardOptions2;
        int i11;
        KeyboardActions keyboardActions2;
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
        boolean z6;
        MutableInteractionSource mutableInteractionSource2;
        boolean z7;
        Brush solidColor;
        Composer composer2;
        final Modifier modifier3;
        final boolean z8;
        final boolean z9;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean z10;
        final int i27;
        final VisualTransformation visualTransformation2;
        final Function1 function14;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush2;
        final Function3 function32;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-454732590);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
            str2 = str;
        } else if ((i2 & 14) == 0) {
            str2 = str;
            i5 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                function13 = function1;
                i5 |= composerStartRestartGroup.changedInstance(function13) ? 32 : 16;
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
                        z4 = z;
                        i5 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        z5 = z2;
                    } else {
                        z5 = z2;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                        }
                    }
                    i9 = i4 & 32;
                    if (i9 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        textStyle2 = textStyle;
                    } else {
                        textStyle2 = textStyle;
                        if ((i2 & 458752) == 0) {
                            i5 |= composerStartRestartGroup.changed(textStyle2) ? 131072 : 65536;
                        }
                    }
                    i10 = i4 & 64;
                    if (i10 == 0) {
                        i5 |= 1572864;
                        keyboardOptions2 = keyboardOptions;
                    } else {
                        keyboardOptions2 = keyboardOptions;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changed(keyboardOptions2) ? 1048576 : 524288;
                        }
                    }
                    i11 = i4 & 128;
                    if (i11 == 0) {
                        i5 |= 12582912;
                        keyboardActions2 = keyboardActions;
                    } else {
                        keyboardActions2 = keyboardActions;
                        if ((i2 & 29360128) == 0) {
                            i5 |= composerStartRestartGroup.changed(keyboardActions2) ? 8388608 : 4194304;
                        }
                    }
                    i12 = i4 & 256;
                    if (i12 == 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 234881024) == 0) {
                        i5 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
                    }
                    i13 = i4 & 512;
                    if (i13 != 0) {
                        if ((i2 & 1879048192) == 0) {
                            i14 = i13;
                            i5 |= composerStartRestartGroup.changed(i) ? 536870912 : 268435456;
                        }
                        i15 = i4 & 1024;
                        if (i15 != 0) {
                            i17 = i3 | 6;
                            i16 = i15;
                        } else if ((i3 & 14) == 0) {
                            i16 = i15;
                            i17 = i3 | (composerStartRestartGroup.changed(visualTransformation) ? 4 : 2);
                        } else {
                            i16 = i15;
                            i17 = i3;
                        }
                        i18 = i4 & 2048;
                        if (i18 != 0) {
                            i17 |= 48;
                            i19 = i18;
                        } else if ((i3 & 112) == 0) {
                            i19 = i18;
                            i17 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
                        } else {
                            i19 = i18;
                        }
                        int i28 = i17;
                        i20 = i4 & 4096;
                        if (i20 != 0) {
                            i21 = i28 | RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else {
                            int i29 = i28;
                            if ((i3 & 896) == 0) {
                                i29 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 256 : 128;
                            }
                            i21 = i29;
                        }
                        i22 = i4 & 8192;
                        if (i22 != 0) {
                            i23 = i21 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i30 = i21;
                            if ((i3 & 7168) == 0) {
                                i23 = i30 | (composerStartRestartGroup.changed(brush) ? 2048 : 1024);
                            } else {
                                i23 = i30;
                            }
                        }
                        i24 = i4 & 16384;
                        if (i24 != 0) {
                            i26 = i23 | 24576;
                        } else {
                            if ((i3 & 57344) == 0) {
                                i25 = i23 | (composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192);
                            } else {
                                i25 = i23;
                            }
                            i26 = i25;
                        }
                        if ((i5 & 1533916891) == 306783378 && (46811 & i26) == 9362 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            z10 = z3;
                            function14 = function12;
                            mutableInteractionSource3 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            z8 = z4;
                            z9 = z5;
                            textStyle3 = textStyle2;
                            keyboardOptions3 = keyboardOptions2;
                            keyboardActions3 = keyboardActions2;
                            modifier3 = modifier2;
                            i27 = i;
                            visualTransformation2 = visualTransformation;
                            brush2 = brush;
                            function32 = function3;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            boolean z11 = i7 == 0 ? true : z4;
                            boolean z12 = i8 == 0 ? false : z5;
                            TextStyle textStyle4 = i9 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
                            KeyboardOptions keyboardOptions4 = i10 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions2;
                            KeyboardActions keyboardActions4 = i11 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
                            boolean z13 = i12 == 0 ? false : z3;
                            int i31 = i14 == 0 ? Integer.MAX_VALUE : i;
                            VisualTransformation none = i16 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                            Function1 function15 = i19 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                    invoke2(textLayoutResult);
                                    return Unit.INSTANCE;
                                }
                            } : function12;
                            if (i20 == 0) {
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                z6 = z11;
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                            } else {
                                z6 = z11;
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 == 0) {
                                z7 = z12;
                                solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                            } else {
                                z7 = z12;
                                solidColor = brush;
                            }
                            Function3 function3M843getLambda3$foundation_release = i24 == 0 ? ComposableSingletons$BasicTextFieldKt.INSTANCE.m843getLambda3$foundation_release() : function3;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-454732590, i5, i26, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:339)");
                            }
                            int i32 = i26 << 3;
                            boolean z14 = z7;
                            Brush brush3 = solidColor;
                            composer2 = composerStartRestartGroup;
                            String str3 = str2;
                            Function1 function16 = function13;
                            TextStyle textStyle5 = textStyle4;
                            Modifier modifier4 = modifier2;
                            VisualTransformation visualTransformation3 = none;
                            boolean z15 = z6;
                            BasicTextField(str3, (Function1<? super String, Unit>) function16, modifier4, z15, z14, textStyle5, keyboardOptions4, keyboardActions4, z13, i31, 1, visualTransformation3, (Function1<? super TextLayoutResult, Unit>) function15, mutableInteractionSource2, brush3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) function3M843getLambda3$foundation_release, composer2, i5 & 2147483646, (i32 & 112) | 6 | (i32 & 896) | (i32 & 7168) | (i32 & 57344) | (i32 & 458752), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier4;
                            z8 = z15;
                            z9 = z14;
                            textStyle3 = textStyle5;
                            keyboardOptions3 = keyboardOptions4;
                            keyboardActions3 = keyboardActions4;
                            z10 = z13;
                            i27 = i31;
                            visualTransformation2 = visualTransformation3;
                            function14 = function15;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = brush3;
                            function32 = function3M843getLambda3$foundation_release;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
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

                                public final void invoke(@Nullable Composer composer3, int i33) {
                                    BasicTextFieldKt.BasicTextField(str, function1, modifier3, z8, z9, textStyle3, keyboardOptions3, keyboardActions3, z10, i27, visualTransformation2, function14, mutableInteractionSource3, brush2, function32, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i5 |= 805306368;
                    i14 = i13;
                    i15 = i4 & 1024;
                    if (i15 != 0) {
                    }
                    i18 = i4 & 2048;
                    if (i18 != 0) {
                    }
                    int i282 = i17;
                    i20 = i4 & 4096;
                    if (i20 != 0) {
                    }
                    i22 = i4 & 8192;
                    if (i22 != 0) {
                    }
                    i24 = i4 & 16384;
                    if (i24 != 0) {
                    }
                    if ((i5 & 1533916891) == 306783378) {
                        if (i6 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 == 0) {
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
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i322 = i26 << 3;
                        boolean z142 = z7;
                        Brush brush32 = solidColor;
                        composer2 = composerStartRestartGroup;
                        String str32 = str2;
                        Function1 function162 = function13;
                        TextStyle textStyle52 = textStyle4;
                        Modifier modifier42 = modifier2;
                        VisualTransformation visualTransformation32 = none;
                        boolean z152 = z6;
                        BasicTextField(str32, (Function1<? super String, Unit>) function162, modifier42, z152, z142, textStyle52, keyboardOptions4, keyboardActions4, z13, i31, 1, visualTransformation32, (Function1<? super TextLayoutResult, Unit>) function15, mutableInteractionSource2, brush32, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) function3M843getLambda3$foundation_release, composer2, i5 & 2147483646, (i322 & 112) | 6 | (i322 & 896) | (i322 & 7168) | (i322 & 57344) | (i322 & 458752), 0);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        modifier3 = modifier42;
                        z8 = z152;
                        z9 = z142;
                        textStyle3 = textStyle52;
                        keyboardOptions3 = keyboardOptions4;
                        keyboardActions3 = keyboardActions4;
                        z10 = z13;
                        i27 = i31;
                        visualTransformation2 = visualTransformation32;
                        function14 = function15;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = brush32;
                        function32 = function3M843getLambda3$foundation_release;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                z4 = z;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                i9 = i4 & 32;
                if (i9 == 0) {
                }
                i10 = i4 & 64;
                if (i10 == 0) {
                }
                i11 = i4 & 128;
                if (i11 == 0) {
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                }
                i13 = i4 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i4 & 1024;
                if (i15 != 0) {
                }
                i18 = i4 & 2048;
                if (i18 != 0) {
                }
                int i2822 = i17;
                i20 = i4 & 4096;
                if (i20 != 0) {
                }
                i22 = i4 & 8192;
                if (i22 != 0) {
                }
                i24 = i4 & 16384;
                if (i24 != 0) {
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
            z4 = z;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            i9 = i4 & 32;
            if (i9 == 0) {
            }
            i10 = i4 & 64;
            if (i10 == 0) {
            }
            i11 = i4 & 128;
            if (i11 == 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            i13 = i4 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i4 & 1024;
            if (i15 != 0) {
            }
            i18 = i4 & 2048;
            if (i18 != 0) {
            }
            int i28222 = i17;
            i20 = i4 & 4096;
            if (i20 != 0) {
            }
            i22 = i4 & 8192;
            if (i22 != 0) {
            }
            i24 = i4 & 16384;
            if (i24 != 0) {
            }
            if ((i5 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function13 = function1;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        modifier2 = modifier;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        z4 = z;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        i9 = i4 & 32;
        if (i9 == 0) {
        }
        i10 = i4 & 64;
        if (i10 == 0) {
        }
        i11 = i4 & 128;
        if (i11 == 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        i13 = i4 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i4 & 1024;
        if (i15 != 0) {
        }
        i18 = i4 & 2048;
        if (i18 != 0) {
        }
        int i282222 = i17;
        i20 = i4 & 4096;
        if (i20 != 0) {
        }
        i22 = i4 & 8192;
        if (i22 != 0) {
        }
        i24 = i4 & 16384;
        if (i24 != 0) {
        }
        if ((i5 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012b  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void BasicTextField(final TextFieldValue textFieldValue, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, VisualTransformation visualTransformation, Function1 function12, MutableInteractionSource mutableInteractionSource, Brush brush, Function3 function3, Composer composer, final int i2, final int i3, final int i4) {
        TextFieldValue textFieldValue2;
        int i5;
        Function1 function13;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        int i9;
        TextStyle textStyle2;
        int i10;
        KeyboardOptions keyboardOptions2;
        int i11;
        KeyboardActions keyboardActions2;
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
        boolean z6;
        MutableInteractionSource mutableInteractionSource2;
        boolean z7;
        Brush solidColor;
        Composer composer2;
        final Modifier modifier3;
        final boolean z8;
        final boolean z9;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean z10;
        final int i27;
        final VisualTransformation visualTransformation2;
        final Function1 function14;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush2;
        final Function3 function32;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-560482651);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
            textFieldValue2 = textFieldValue;
        } else if ((i2 & 14) == 0) {
            textFieldValue2 = textFieldValue;
            i5 = (composerStartRestartGroup.changed(textFieldValue2) ? 4 : 2) | i2;
        } else {
            textFieldValue2 = textFieldValue;
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                function13 = function1;
                i5 |= composerStartRestartGroup.changedInstance(function13) ? 32 : 16;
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
                        z4 = z;
                        i5 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        z5 = z2;
                    } else {
                        z5 = z2;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                        }
                    }
                    i9 = i4 & 32;
                    if (i9 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        textStyle2 = textStyle;
                    } else {
                        textStyle2 = textStyle;
                        if ((i2 & 458752) == 0) {
                            i5 |= composerStartRestartGroup.changed(textStyle2) ? 131072 : 65536;
                        }
                    }
                    i10 = i4 & 64;
                    if (i10 == 0) {
                        i5 |= 1572864;
                        keyboardOptions2 = keyboardOptions;
                    } else {
                        keyboardOptions2 = keyboardOptions;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changed(keyboardOptions2) ? 1048576 : 524288;
                        }
                    }
                    i11 = i4 & 128;
                    if (i11 == 0) {
                        i5 |= 12582912;
                        keyboardActions2 = keyboardActions;
                    } else {
                        keyboardActions2 = keyboardActions;
                        if ((i2 & 29360128) == 0) {
                            i5 |= composerStartRestartGroup.changed(keyboardActions2) ? 8388608 : 4194304;
                        }
                    }
                    i12 = i4 & 256;
                    if (i12 == 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 234881024) == 0) {
                        i5 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
                    }
                    i13 = i4 & 512;
                    if (i13 != 0) {
                        if ((i2 & 1879048192) == 0) {
                            i14 = i13;
                            i5 |= composerStartRestartGroup.changed(i) ? 536870912 : 268435456;
                        }
                        i15 = i4 & 1024;
                        if (i15 != 0) {
                            i17 = i3 | 6;
                            i16 = i15;
                        } else if ((i3 & 14) == 0) {
                            i16 = i15;
                            i17 = i3 | (composerStartRestartGroup.changed(visualTransformation) ? 4 : 2);
                        } else {
                            i16 = i15;
                            i17 = i3;
                        }
                        i18 = i4 & 2048;
                        if (i18 != 0) {
                            i17 |= 48;
                            i19 = i18;
                        } else if ((i3 & 112) == 0) {
                            i19 = i18;
                            i17 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
                        } else {
                            i19 = i18;
                        }
                        int i28 = i17;
                        i20 = i4 & 4096;
                        if (i20 != 0) {
                            i21 = i28 | RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else {
                            int i29 = i28;
                            if ((i3 & 896) == 0) {
                                i29 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 256 : 128;
                            }
                            i21 = i29;
                        }
                        i22 = i4 & 8192;
                        if (i22 != 0) {
                            i23 = i21 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i30 = i21;
                            if ((i3 & 7168) == 0) {
                                i23 = i30 | (composerStartRestartGroup.changed(brush) ? 2048 : 1024);
                            } else {
                                i23 = i30;
                            }
                        }
                        i24 = i4 & 16384;
                        if (i24 != 0) {
                            i26 = i23 | 24576;
                        } else {
                            if ((i3 & 57344) == 0) {
                                i25 = i23 | (composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192);
                            } else {
                                i25 = i23;
                            }
                            i26 = i25;
                        }
                        if ((i5 & 1533916891) == 306783378 && (46811 & i26) == 9362 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            z10 = z3;
                            function14 = function12;
                            mutableInteractionSource3 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            z8 = z4;
                            z9 = z5;
                            textStyle3 = textStyle2;
                            keyboardOptions3 = keyboardOptions2;
                            keyboardActions3 = keyboardActions2;
                            modifier3 = modifier2;
                            i27 = i;
                            visualTransformation2 = visualTransformation;
                            brush2 = brush;
                            function32 = function3;
                        } else {
                            if (i6 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            boolean z11 = i7 == 0 ? true : z4;
                            boolean z12 = i8 == 0 ? false : z5;
                            TextStyle textStyle4 = i9 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
                            KeyboardOptions keyboardOptions4 = i10 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions2;
                            KeyboardActions keyboardActions4 = i11 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
                            boolean z13 = i12 == 0 ? false : z3;
                            int i31 = i14 == 0 ? Integer.MAX_VALUE : i;
                            VisualTransformation none = i16 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                            Function1 function15 = i19 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13
                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                    invoke2(textLayoutResult);
                                    return Unit.INSTANCE;
                                }
                            } : function12;
                            if (i20 == 0) {
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                z6 = z11;
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                            } else {
                                z6 = z11;
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if (i22 == 0) {
                                z7 = z12;
                                solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                            } else {
                                z7 = z12;
                                solidColor = brush;
                            }
                            Function3 function3M844getLambda4$foundation_release = i24 == 0 ? ComposableSingletons$BasicTextFieldKt.INSTANCE.m844getLambda4$foundation_release() : function3;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-560482651, i5, i26, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:379)");
                            }
                            int i32 = i26 << 3;
                            boolean z14 = z7;
                            Brush brush3 = solidColor;
                            composer2 = composerStartRestartGroup;
                            TextFieldValue textFieldValue3 = textFieldValue2;
                            Function1 function16 = function13;
                            TextStyle textStyle5 = textStyle4;
                            Modifier modifier4 = modifier2;
                            VisualTransformation visualTransformation3 = none;
                            boolean z15 = z6;
                            BasicTextField(textFieldValue3, (Function1<? super TextFieldValue, Unit>) function16, modifier4, z15, z14, textStyle5, keyboardOptions4, keyboardActions4, z13, i31, 1, visualTransformation3, (Function1<? super TextLayoutResult, Unit>) function15, mutableInteractionSource2, brush3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) function3M844getLambda4$foundation_release, composer2, i5 & 2147483646, (i32 & 112) | 6 | (i32 & 896) | (i32 & 7168) | (i32 & 57344) | (i32 & 458752), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier4;
                            z8 = z15;
                            z9 = z14;
                            textStyle3 = textStyle5;
                            keyboardOptions3 = keyboardOptions4;
                            keyboardActions3 = keyboardActions4;
                            z10 = z13;
                            i27 = i31;
                            visualTransformation2 = visualTransformation3;
                            function14 = function15;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush2 = brush3;
                            function32 = function3M844getLambda4$foundation_release;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.15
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

                                public final void invoke(@Nullable Composer composer3, int i33) {
                                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z8, z9, textStyle3, keyboardOptions3, keyboardActions3, z10, i27, visualTransformation2, function14, mutableInteractionSource3, brush2, function32, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i5 |= 805306368;
                    i14 = i13;
                    i15 = i4 & 1024;
                    if (i15 != 0) {
                    }
                    i18 = i4 & 2048;
                    if (i18 != 0) {
                    }
                    int i282 = i17;
                    i20 = i4 & 4096;
                    if (i20 != 0) {
                    }
                    i22 = i4 & 8192;
                    if (i22 != 0) {
                    }
                    i24 = i4 & 16384;
                    if (i24 != 0) {
                    }
                    if ((i5 & 1533916891) == 306783378) {
                        if (i6 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 == 0) {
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
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i322 = i26 << 3;
                        boolean z142 = z7;
                        Brush brush32 = solidColor;
                        composer2 = composerStartRestartGroup;
                        TextFieldValue textFieldValue32 = textFieldValue2;
                        Function1 function162 = function13;
                        TextStyle textStyle52 = textStyle4;
                        Modifier modifier42 = modifier2;
                        VisualTransformation visualTransformation32 = none;
                        boolean z152 = z6;
                        BasicTextField(textFieldValue32, (Function1<? super TextFieldValue, Unit>) function162, modifier42, z152, z142, textStyle52, keyboardOptions4, keyboardActions4, z13, i31, 1, visualTransformation32, (Function1<? super TextLayoutResult, Unit>) function15, mutableInteractionSource2, brush32, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) function3M844getLambda4$foundation_release, composer2, i5 & 2147483646, (i322 & 112) | 6 | (i322 & 896) | (i322 & 7168) | (i322 & 57344) | (i322 & 458752), 0);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        modifier3 = modifier42;
                        z8 = z152;
                        z9 = z142;
                        textStyle3 = textStyle52;
                        keyboardOptions3 = keyboardOptions4;
                        keyboardActions3 = keyboardActions4;
                        z10 = z13;
                        i27 = i31;
                        visualTransformation2 = visualTransformation32;
                        function14 = function15;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush2 = brush32;
                        function32 = function3M844getLambda4$foundation_release;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                z4 = z;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                i9 = i4 & 32;
                if (i9 == 0) {
                }
                i10 = i4 & 64;
                if (i10 == 0) {
                }
                i11 = i4 & 128;
                if (i11 == 0) {
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                }
                i13 = i4 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i4 & 1024;
                if (i15 != 0) {
                }
                i18 = i4 & 2048;
                if (i18 != 0) {
                }
                int i2822 = i17;
                i20 = i4 & 4096;
                if (i20 != 0) {
                }
                i22 = i4 & 8192;
                if (i22 != 0) {
                }
                i24 = i4 & 16384;
                if (i24 != 0) {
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
            z4 = z;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            i9 = i4 & 32;
            if (i9 == 0) {
            }
            i10 = i4 & 64;
            if (i10 == 0) {
            }
            i11 = i4 & 128;
            if (i11 == 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            i13 = i4 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i4 & 1024;
            if (i15 != 0) {
            }
            i18 = i4 & 2048;
            if (i18 != 0) {
            }
            int i28222 = i17;
            i20 = i4 & 4096;
            if (i20 != 0) {
            }
            i22 = i4 & 8192;
            if (i22 != 0) {
            }
            i24 = i4 & 16384;
            if (i24 != 0) {
            }
            if ((i5 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function13 = function1;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        modifier2 = modifier;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        z4 = z;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        i9 = i4 & 32;
        if (i9 == 0) {
        }
        i10 = i4 & 64;
        if (i10 == 0) {
        }
        i11 = i4 & 128;
        if (i11 == 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        i13 = i4 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i4 & 1024;
        if (i15 != 0) {
        }
        i18 = i4 & 2048;
        if (i18 != 0) {
        }
        int i282222 = i17;
        i20 = i4 & 4096;
        if (i20 != 0) {
        }
        i22 = i4 & 8192;
        if (i22 != 0) {
        }
        i24 = i4 & 16384;
        if (i24 != 0) {
        }
        if ((i5 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }
}
