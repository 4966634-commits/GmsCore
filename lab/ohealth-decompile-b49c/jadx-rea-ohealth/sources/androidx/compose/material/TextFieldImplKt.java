package androidx.compose.material;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableOpenTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutIdParentData;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aß\u0001\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\f2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020 0%¢\u0006\u0002\b&2\u0006\u0010'\u001a\u00020(2\u0013\u0010)\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010%¢\u0006\u0002\b&2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010%¢\u0006\u0002\b&2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010%¢\u0006\u0002\b&2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010%¢\u0006\u0002\b&2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010%¢\u0006\u0002\b&H\u0001¢\u0006\u0002\u00108\u001aT\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?2 \u0010@\u001a\u001c\u0012\u0004\u0012\u00020 0%¢\u0006\u0002\b&¢\u0006\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a\u0012\u0010E\u001a\u00020\u00012\b\u0010F\u001a\u0004\u0018\u00010GH\u0000\u001a\u0012\u0010H\u001a\u00020\u00012\b\u0010F\u001a\u0004\u0018\u00010GH\u0000\u001a\u001c\u0010I\u001a\u00020\b*\u00020\b2\u0006\u00100\u001a\u00020.2\u0006\u0010J\u001a\u00020\fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0012\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0013\u0010\u0005\"\u000e\u0010\u0014\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K"}, d2 = {"AnimationDuration", "", "HorizontalIconPadding", "Landroidx/compose/ui/unit/Dp;", "getHorizontalIconPadding", "()F", UserInfo.SEX_FEMALE, "IconDefaultSizeModifier", "Landroidx/compose/ui/Modifier;", "getIconDefaultSizeModifier", "()Landroidx/compose/ui/Modifier;", "LabelId", "", "LeadingId", "PlaceholderAnimationDelayOrDuration", "PlaceholderAnimationDuration", "PlaceholderId", "TextFieldId", "TextFieldPadding", "getTextFieldPadding", "TrailingId", "ZeroConstraints", "Landroidx/compose/ui/unit/Constraints;", "getZeroConstraints", "()J", "J", "layoutId", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getLayoutId", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "CommonDecorationBox", "", "type", "Landroidx/compose/material/TextFieldType;", "value", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "singleLine", "", "enabled", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "colors", "Landroidx/compose/material/TextFieldColors;", OutlinedTextFieldKt.BorderId, "(Landroidx/compose/material/TextFieldType;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/material/TextFieldColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Decoration", "contentColor", "Landroidx/compose/ui/graphics/Color;", "typography", "Landroidx/compose/ui/text/TextStyle;", "contentAlpha", "", DataCollection.CONTENT, "Landroidx/compose/runtime/ComposableOpenTarget;", "index", "Decoration-euL9pac", "(JLandroidx/compose/ui/text/TextStyle;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "heightOrZero", "placeable", "Landroidx/compose/ui/layout/Placeable;", "widthOrZero", "defaultErrorSemantics", "defaultErrorMessage", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,369:1\n50#2:370\n49#2:371\n1116#3,6:372\n658#4:378\n646#4:379\n658#4:380\n646#4:381\n154#5:382\n154#5:383\n154#5:384\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n*L\n80#1:370\n80#1:371\n80#1:372,6\n111#1:378\n111#1:379\n114#1:380\n114#1:381\n365#1:382\n366#1:383\n368#1:384\n*E\n"})
/* loaded from: classes.dex */
public final class TextFieldImplKt {
    public static final int AnimationDuration = 150;

    @NotNull
    private static final Modifier IconDefaultSizeModifier;

    @NotNull
    public static final String LabelId = "Label";

    @NotNull
    public static final String LeadingId = "Leading";
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;

    @NotNull
    public static final String PlaceholderId = "Hint";

    @NotNull
    public static final String TextFieldId = "TextField";

    @NotNull
    public static final String TrailingId = "Trailing";
    private static final long ZeroConstraints = ConstraintsKt.Constraints(0, 0, 0, 0);
    private static final float TextFieldPadding = Dp.m4370constructorimpl(16);
    private static final float HorizontalIconPadding = Dp.m4370constructorimpl(12);

    static {
        float f = 48;
        IconDefaultSizeModifier = SizeKt.m587defaultMinSizeVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CommonDecorationBox(@NotNull final TextFieldType textFieldType, @NotNull final String str, @NotNull final Function2<? super Composer, ? super Integer, Unit> function2, @NotNull final VisualTransformation visualTransformation, @Nullable final Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, @Nullable Function2<? super Composer, ? super Integer, Unit> function24, @Nullable Function2<? super Composer, ? super Integer, Unit> function25, boolean z, boolean z2, boolean z3, @NotNull final InteractionSource interactionSource, @NotNull final PaddingValues paddingValues, @NotNull final TextFieldColors textFieldColors, @Nullable Function2<? super Composer, ? super Integer, Unit> function26, @Nullable Composer composer, final int i, final int i2, final int i3) {
        final TextFieldType textFieldType2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function27;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function28;
        int i6;
        final Function2<? super Composer, ? super Integer, Unit> function29;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean zChanged;
        Object objRememberedValue;
        InputPhase inputPhase;
        Function3<InputPhase, Composer, Integer, Color> function3;
        final boolean z4;
        long jM3901getColor0d7_KjU;
        long jM3901getColor0d7_KjU2;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-712568069);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
            textFieldType2 = textFieldType;
        } else {
            textFieldType2 = textFieldType;
            if ((i & 14) == 0) {
                i4 = (composerStartRestartGroup.changed(textFieldType2) ? 4 : 2) | i;
            } else {
                i4 = i;
            }
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & 896) == 0) {
                function27 = function2;
                i4 |= composerStartRestartGroup.changedInstance(function27) ? 256 : 128;
            }
            if ((i3 & 8) == 0) {
                i4 |= ConfigPackage.FRAME_SIZE_4;
            } else if ((i & 7168) == 0) {
                i4 |= composerStartRestartGroup.changed(visualTransformation) ? 2048 : 1024;
            }
            if ((i3 & 16) == 0) {
                i4 |= 24576;
            } else if ((57344 & i) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function28 = function23;
            } else {
                function28 = function23;
                if ((i & 458752) == 0) {
                    i4 |= composerStartRestartGroup.changedInstance(function28) ? 131072 : 65536;
                }
            }
            i6 = i3 & 64;
            if (i6 == 0) {
                i4 |= 1572864;
                function29 = function24;
            } else {
                function29 = function24;
                if ((i & 3670016) == 0) {
                    i4 |= composerStartRestartGroup.changedInstance(function29) ? 1048576 : 524288;
                }
            }
            i7 = i3 & 128;
            if (i7 == 0) {
                i4 |= 12582912;
            } else if ((i & 29360128) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function25) ? 8388608 : 4194304;
            }
            i8 = i3 & 256;
            if (i8 == 0) {
                i4 |= 100663296;
            } else {
                if ((i & 234881024) == 0) {
                    i9 = i8;
                    i4 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                }
                i10 = i3 & 512;
                if (i10 != 0) {
                    i4 |= 805306368;
                } else {
                    if ((i & 1879048192) == 0) {
                        i11 = i10;
                        i4 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                    }
                    i12 = i3 & 1024;
                    if (i12 == 0) {
                        i14 = i2 | 6;
                        i13 = i12;
                    } else if ((i2 & 14) == 0) {
                        i13 = i12;
                        i14 = i2 | (composerStartRestartGroup.changed(z3) ? 4 : 2);
                    } else {
                        i13 = i12;
                        i14 = i2;
                    }
                    if ((i3 & 2048) == 0) {
                        i14 |= 48;
                    } else if ((i2 & 112) == 0) {
                        i14 |= composerStartRestartGroup.changed(interactionSource) ? 32 : 16;
                    }
                    int i18 = i14;
                    if ((i3 & 4096) != 0) {
                        if ((i2 & 896) == 0) {
                            i18 |= composerStartRestartGroup.changed(paddingValues) ? 256 : 128;
                        }
                        if ((i3 & 8192) != 0) {
                            i18 |= ConfigPackage.FRAME_SIZE_4;
                        } else if ((i2 & 7168) == 0) {
                            i18 |= composerStartRestartGroup.changed(textFieldColors) ? 2048 : 1024;
                        }
                        i15 = i3 & 16384;
                        if (i15 != 0) {
                            i17 = i18 | 24576;
                        } else {
                            if ((i2 & 57344) == 0) {
                                i16 = i18 | (composerStartRestartGroup.changedInstance(function26) ? 16384 : 8192);
                            } else {
                                i16 = i18;
                            }
                            i17 = i16;
                        }
                        if ((i4 & 1533916891) == 306783378 && (46811 & i17) == 9362 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            function211 = function25;
                            z5 = z;
                            z7 = z3;
                            function212 = function26;
                            composer2 = composerStartRestartGroup;
                            function213 = function28;
                            function210 = function29;
                            z6 = z2;
                        } else {
                            if (i5 != 0) {
                                function28 = null;
                            }
                            if (i6 != 0) {
                                function29 = null;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function214 = i7 == 0 ? null : function25;
                            final boolean z8 = i9 == 0 ? false : z;
                            final boolean z9 = i11 == 0 ? true : z2;
                            final boolean z10 = i13 == 0 ? false : z3;
                            final Function2<? super Composer, ? super Integer, Unit> function215 = i15 == 0 ? null : function26;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-712568069, i4, i17, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:78)");
                            }
                            composerStartRestartGroup.startReplaceableGroup(511388516);
                            zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(visualTransformation);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, null, 6, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final String text = ((TransformedText) objRememberedValue).getText().getText();
                            inputPhase = !FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, (i17 >> 3) & 14).getValue().booleanValue() ? InputPhase.Focused : text.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
                            function3 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$labelColor$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase2, Composer composer3, Integer num) {
                                    return Color.m2049boximpl(m1507invokeXeAY9LY(inputPhase2, composer3, num.intValue()));
                                }

                                @Composable
                                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                public final long m1507invokeXeAY9LY(@NotNull InputPhase inputPhase2, @Nullable Composer composer3, int i19) {
                                    composer3.startReplaceableGroup(697243846);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(697243846, i19, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:91)");
                                    }
                                    long jM2069unboximpl = textFieldColors.labelColor(z9, inputPhase2 == InputPhase.UnfocusedEmpty ? false : z10, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    composer3.endReplaceableGroup();
                                    return jM2069unboximpl;
                                }
                            };
                            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                            Typography typography = materialTheme.getTypography(composerStartRestartGroup, 6);
                            TextStyle subtitle1 = typography.getSubtitle1();
                            TextStyle caption = typography.getCaption();
                            final Function2<? super Composer, ? super Integer, Unit> function216 = function28;
                            long jM3901getColor0d7_KjU3 = subtitle1.m3901getColor0d7_KjU();
                            Color.Companion companion = Color.INSTANCE;
                            final Function2<? super Composer, ? super Integer, Unit> function217 = function214;
                            z4 = (Color.m2060equalsimpl0(jM3901getColor0d7_KjU3, companion.m2095getUnspecified0d7_KjU()) && !Color.m2060equalsimpl0(caption.m3901getColor0d7_KjU(), companion.m2095getUnspecified0d7_KjU())) || (!Color.m2060equalsimpl0(subtitle1.m3901getColor0d7_KjU(), companion.m2095getUnspecified0d7_KjU()) && Color.m2060equalsimpl0(caption.m3901getColor0d7_KjU(), companion.m2095getUnspecified0d7_KjU()));
                            TextFieldTransitionScope textFieldTransitionScope = TextFieldTransitionScope.INSTANCE;
                            composerStartRestartGroup.startReplaceableGroup(2129140935);
                            jM3901getColor0d7_KjU = materialTheme.getTypography(composerStartRestartGroup, 6).getCaption().m3901getColor0d7_KjU();
                            if (z4 && jM3901getColor0d7_KjU == companion.m2095getUnspecified0d7_KjU()) {
                                jM3901getColor0d7_KjU = function3.invoke(inputPhase, composerStartRestartGroup, 0).m2069unboximpl();
                            }
                            long j = jM3901getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.startReplaceableGroup(2129141126);
                            jM3901getColor0d7_KjU2 = materialTheme.getTypography(composerStartRestartGroup, 6).getSubtitle1().m3901getColor0d7_KjU();
                            if (z4 && jM3901getColor0d7_KjU2 == companion.m2095getUnspecified0d7_KjU()) {
                                jM3901getColor0d7_KjU2 = function3.invoke(inputPhase, composerStartRestartGroup, 0).m2069unboximpl();
                            }
                            long j2 = jM3901getColor0d7_KjU2;
                            composerStartRestartGroup.endReplaceableGroup();
                            boolean z11 = function22 != null;
                            final boolean z12 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function218 = function27;
                            final boolean z13 = z10;
                            Function6<Float, Color, Color, Float, Composer, Integer, Unit> function6 = new Function6<Float, Color, Color, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.3

                                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                /* renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$WhenMappings */
                                public /* synthetic */ class WhenMappings {
                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                    static {
                                        int[] iArr = new int[TextFieldType.values().length];
                                        try {
                                            iArr[TextFieldType.Filled.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[TextFieldType.Outlined.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        $EnumSwitchMapping$0 = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(6);
                                }

                                @Override // kotlin.jvm.functions.Function6
                                public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color, Color color2, Float f2, Composer composer3, Integer num) {
                                    m1505invokeRIQooxk(f.floatValue(), color.m2069unboximpl(), color2.m2069unboximpl(), f2.floatValue(), composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                @Composable
                                /* renamed from: invoke-RIQooxk, reason: not valid java name */
                                public final void m1505invokeRIQooxk(float f, long j3, final long j4, final float f2, @Nullable Composer composer3, int i19) {
                                    int i20;
                                    long j5;
                                    ComposableLambda composableLambda;
                                    ComposableLambda composableLambda2;
                                    final float f3 = f;
                                    if ((i19 & 14) == 0) {
                                        i20 = (composer3.changed(f3) ? 4 : 2) | i19;
                                    } else {
                                        i20 = i19;
                                    }
                                    if ((i19 & 112) == 0) {
                                        j5 = j3;
                                        i20 |= composer3.changed(j5) ? 32 : 16;
                                    } else {
                                        j5 = j3;
                                    }
                                    if ((i19 & 896) == 0) {
                                        i20 |= composer3.changed(j4) ? 256 : 128;
                                    }
                                    if ((i19 & 7168) == 0) {
                                        i20 |= composer3.changed(f2) ? 2048 : 1024;
                                    }
                                    int i21 = i20;
                                    if ((46811 & i21) == 9362 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(341865432, i21, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:119)");
                                    }
                                    final Function2<Composer, Integer, Unit> function219 = function22;
                                    if (function219 != null) {
                                        final boolean z14 = z4;
                                        final long j6 = j5;
                                        Function2<Composer, Integer, Unit> function220 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(362863774, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:121)");
                                                }
                                                MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                                                TextStyle textStyleLerp = TextStyleKt.lerp(materialTheme2.getTypography(composer4, 6).getSubtitle1(), materialTheme2.getTypography(composer4, 6).getCaption(), f3);
                                                boolean z15 = z14;
                                                long j7 = j6;
                                                if (z15) {
                                                    textStyleLerp = TextStyle.m3884copyp1EtxEg$default(textStyleLerp, j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                                                }
                                                TextFieldImplKt.m1504DecorationeuL9pac(j4, textStyleLerp, null, function219, composer4, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        };
                                        f3 = f3;
                                        composableLambda = ComposableLambdaKt.composableLambda(composer3, 362863774, true, function220);
                                    } else {
                                        composableLambda = null;
                                    }
                                    if (function216 == null || text.length() != 0 || f2 <= 0.0f) {
                                        composableLambda2 = null;
                                    } else {
                                        final TextFieldColors textFieldColors2 = textFieldColors;
                                        final boolean z15 = z12;
                                        final Function2<Composer, Integer, Unit> function221 = function216;
                                        composableLambda2 = ComposableLambdaKt.composableLambda(composer3, 1120552650, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer4, Integer num) {
                                                invoke(modifier, composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@NotNull Modifier modifier, @Nullable Composer composer4, int i22) {
                                                if ((i22 & 14) == 0) {
                                                    i22 |= composer4.changed(modifier) ? 4 : 2;
                                                }
                                                if ((i22 & 91) == 18 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1120552650, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:137)");
                                                }
                                                Modifier modifierAlpha = AlphaKt.alpha(modifier, f2);
                                                TextFieldColors textFieldColors3 = textFieldColors2;
                                                boolean z16 = z15;
                                                Function2<Composer, Integer, Unit> function222 = function221;
                                                composer4.startReplaceableGroup(733328855);
                                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                composer4.startReplaceableGroup(-1323940314);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
                                                if (composer4.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                composer4.startReplaceableGroup(2058660585);
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                TextFieldImplKt.m1504DecorationeuL9pac(textFieldColors3.placeholderColor(z16, composer4, 0).getValue().m2069unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function222, composer4, 0, 4);
                                                composer4.endReplaceableGroup();
                                                composer4.endNode();
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        });
                                    }
                                    final long jM2069unboximpl = textFieldColors.leadingIconColor(z12, z13, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                    final Function2<Composer, Integer, Unit> function222 = function29;
                                    ComposableLambda composableLambda3 = function222 != null ? ComposableLambdaKt.composableLambda(composer3, 1505327088, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                            invoke(composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@Nullable Composer composer4, int i22) {
                                            if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1505327088, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:150)");
                                            }
                                            TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl, null, null, function222, composer4, 0, 6);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }) : null;
                                    final long jM2069unboximpl2 = textFieldColors.trailingIconColor(z12, z13, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                    final Function2<Composer, Integer, Unit> function223 = function217;
                                    ComposableLambda composableLambda4 = function223 != null ? ComposableLambdaKt.composableLambda(composer3, -1894727196, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                            invoke(composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@Nullable Composer composer4, int i22) {
                                            if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1894727196, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:157)");
                                            }
                                            TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl2, null, null, function223, composer4, 0, 6);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }) : null;
                                    int i22 = WhenMappings.$EnumSwitchMapping$0[textFieldType2.ordinal()];
                                    if (i22 == 1) {
                                        composer3.startReplaceableGroup(-1083197552);
                                        TextFieldKt.TextFieldLayout(Modifier.INSTANCE, function218, composableLambda, composableLambda2, composableLambda3, composableLambda4, z8, f, paddingValues, composer3, ((i21 << 21) & 29360128) | 6);
                                        composer3.endReplaceableGroup();
                                    } else if (i22 != 2) {
                                        composer3.startReplaceableGroup(-1083195535);
                                        composer3.endReplaceableGroup();
                                    } else {
                                        composer3.startReplaceableGroup(-1083197009);
                                        composer3.startReplaceableGroup(-492369756);
                                        Object objRememberedValue2 = composer3.rememberedValue();
                                        Composer.Companion companion2 = Composer.INSTANCE;
                                        if (objRememberedValue2 == companion2.getEmpty()) {
                                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1875boximpl(Size.INSTANCE.m1896getZeroNHjbRc()), null, 2, null);
                                            composer3.updateRememberedValue(objRememberedValue2);
                                        }
                                        composer3.endReplaceableGroup();
                                        final MutableState mutableState = (MutableState) objRememberedValue2;
                                        final PaddingValues paddingValues2 = paddingValues;
                                        final Function2<Composer, Integer, Unit> function224 = function215;
                                        ComposableLambda composableLambda5 = ComposableLambdaKt.composableLambda(composer3, 139886979, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$drawBorder$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i23) {
                                                if ((i23 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(139886979, i23, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:179)");
                                                }
                                                Modifier modifierM1396outlineCutout12SF9DM = OutlinedTextFieldKt.m1396outlineCutout12SF9DM(LayoutIdKt.layoutId(Modifier.INSTANCE, OutlinedTextFieldKt.BorderId), mutableState.getValue().getPackedValue(), paddingValues2);
                                                Function2<Composer, Integer, Unit> function225 = function224;
                                                composer4.startReplaceableGroup(733328855);
                                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer4, 48);
                                                composer4.startReplaceableGroup(-1323940314);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM1396outlineCutout12SF9DM);
                                                if (composer4.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                composer4.startReplaceableGroup(2058660585);
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                composer4.startReplaceableGroup(1661575907);
                                                if (function225 != null) {
                                                    function225.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                composer4.endNode();
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        });
                                        Modifier.Companion companion3 = Modifier.INSTANCE;
                                        Function2<Composer, Integer, Unit> function225 = function218;
                                        boolean z16 = z8;
                                        composer3.startReplaceableGroup(-1034527843);
                                        boolean zChanged2 = composer3.changed(f3) | composer3.changed(mutableState);
                                        Object objRememberedValue3 = composer3.rememberedValue();
                                        if (zChanged2 || objRememberedValue3 == companion2.getEmpty()) {
                                            objRememberedValue3 = new Function1<Size, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                    m1506invokeuvyYCjk(size.getPackedValue());
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                public final void m1506invokeuvyYCjk(long j7) {
                                                    float fM1887getWidthimpl = Size.m1887getWidthimpl(j7) * f3;
                                                    float fM1884getHeightimpl = Size.m1884getHeightimpl(j7) * f3;
                                                    if (Size.m1887getWidthimpl(mutableState.getValue().getPackedValue()) == fM1887getWidthimpl && Size.m1884getHeightimpl(mutableState.getValue().getPackedValue()) == fM1884getHeightimpl) {
                                                        return;
                                                    }
                                                    mutableState.setValue(Size.m1875boximpl(androidx.compose.ui.geometry.SizeKt.Size(fM1887getWidthimpl, fM1884getHeightimpl)));
                                                }
                                            };
                                            composer3.updateRememberedValue(objRememberedValue3);
                                        }
                                        composer3.endReplaceableGroup();
                                        OutlinedTextFieldKt.OutlinedTextFieldLayout(companion3, function225, composableLambda2, composableLambda, composableLambda3, composableLambda4, z16, f3, (Function1) objRememberedValue3, composableLambda5, paddingValues, composer3, ((i21 << 21) & 29360128) | 805306374, 0);
                                        composer3.endReplaceableGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            Function2<? super Composer, ? super Integer, Unit> function219 = function29;
                            boolean z14 = z8;
                            Function2<? super Composer, ? super Integer, Unit> function220 = function215;
                            composer2 = composerStartRestartGroup;
                            textFieldTransitionScope.m1512TransitionDTcfvLk(inputPhase, j, j2, function3, z11, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 341865432, true, function6), composer2, 1769472);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function210 = function219;
                            function211 = function217;
                            z5 = z14;
                            z6 = z12;
                            z7 = z13;
                            function212 = function220;
                            function213 = function216;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.4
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

                                public final void invoke(@Nullable Composer composer3, int i19) {
                                    TextFieldImplKt.CommonDecorationBox(textFieldType, str, function2, visualTransformation, function22, function213, function210, function211, z5, z6, z7, interactionSource, paddingValues, textFieldColors, function212, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i18 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                    if ((i3 & 8192) != 0) {
                    }
                    i15 = i3 & 16384;
                    if (i15 != 0) {
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(511388516);
                        zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(visualTransformation);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, null, 6, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            composerStartRestartGroup.endReplaceableGroup();
                            final String text2 = ((TransformedText) objRememberedValue).getText().getText();
                            if (!FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, (i17 >> 3) & 14).getValue().booleanValue()) {
                            }
                            function3 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$labelColor$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase2, Composer composer3, Integer num) {
                                    return Color.m2049boximpl(m1507invokeXeAY9LY(inputPhase2, composer3, num.intValue()));
                                }

                                @Composable
                                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                public final long m1507invokeXeAY9LY(@NotNull InputPhase inputPhase2, @Nullable Composer composer3, int i19) {
                                    composer3.startReplaceableGroup(697243846);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(697243846, i19, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:91)");
                                    }
                                    long jM2069unboximpl = textFieldColors.labelColor(z9, inputPhase2 == InputPhase.UnfocusedEmpty ? false : z10, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    composer3.endReplaceableGroup();
                                    return jM2069unboximpl;
                                }
                            };
                            MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                            Typography typography2 = materialTheme2.getTypography(composerStartRestartGroup, 6);
                            TextStyle subtitle12 = typography2.getSubtitle1();
                            TextStyle caption2 = typography2.getCaption();
                            final Function2<? super Composer, ? super Integer, Unit> function2162 = function28;
                            long jM3901getColor0d7_KjU32 = subtitle12.m3901getColor0d7_KjU();
                            Color.Companion companion2 = Color.INSTANCE;
                            final Function2<? super Composer, ? super Integer, Unit> function2172 = function214;
                            if (Color.m2060equalsimpl0(jM3901getColor0d7_KjU32, companion2.m2095getUnspecified0d7_KjU())) {
                                TextFieldTransitionScope textFieldTransitionScope2 = TextFieldTransitionScope.INSTANCE;
                                composerStartRestartGroup.startReplaceableGroup(2129140935);
                                jM3901getColor0d7_KjU = materialTheme2.getTypography(composerStartRestartGroup, 6).getCaption().m3901getColor0d7_KjU();
                                if (z4) {
                                }
                                long j3 = jM3901getColor0d7_KjU;
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.startReplaceableGroup(2129141126);
                                jM3901getColor0d7_KjU2 = materialTheme2.getTypography(composerStartRestartGroup, 6).getSubtitle1().m3901getColor0d7_KjU();
                                if (z4) {
                                }
                                long j22 = jM3901getColor0d7_KjU2;
                                composerStartRestartGroup.endReplaceableGroup();
                                if (function22 != null) {
                                }
                                final boolean z122 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function2182 = function27;
                                final boolean z132 = z10;
                                Function6<Float, Color, Color, Float, Composer, Integer, Unit> function62 = new Function6<Float, Color, Color, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.3

                                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                    /* renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$WhenMappings */
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[TextFieldType.values().length];
                                            try {
                                                iArr[TextFieldType.Filled.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[TextFieldType.Outlined.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(6);
                                    }

                                    @Override // kotlin.jvm.functions.Function6
                                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color, Color color2, Float f2, Composer composer3, Integer num) {
                                        m1505invokeRIQooxk(f.floatValue(), color.m2069unboximpl(), color2.m2069unboximpl(), f2.floatValue(), composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    /* renamed from: invoke-RIQooxk, reason: not valid java name */
                                    public final void m1505invokeRIQooxk(float f, long j32, final long j4, final float f2, @Nullable Composer composer3, int i19) {
                                        int i20;
                                        long j5;
                                        ComposableLambda composableLambda;
                                        ComposableLambda composableLambda2;
                                        final float f3 = f;
                                        if ((i19 & 14) == 0) {
                                            i20 = (composer3.changed(f3) ? 4 : 2) | i19;
                                        } else {
                                            i20 = i19;
                                        }
                                        if ((i19 & 112) == 0) {
                                            j5 = j32;
                                            i20 |= composer3.changed(j5) ? 32 : 16;
                                        } else {
                                            j5 = j32;
                                        }
                                        if ((i19 & 896) == 0) {
                                            i20 |= composer3.changed(j4) ? 256 : 128;
                                        }
                                        if ((i19 & 7168) == 0) {
                                            i20 |= composer3.changed(f2) ? 2048 : 1024;
                                        }
                                        int i21 = i20;
                                        if ((46811 & i21) == 9362 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(341865432, i21, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:119)");
                                        }
                                        final Function2<? super Composer, ? super Integer, Unit> function2192 = function22;
                                        if (function2192 != null) {
                                            final boolean z142 = z4;
                                            final long j6 = j5;
                                            Function2<Composer, Integer, Unit> function2202 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                    invoke(composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer4, int i22) {
                                                    if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(362863774, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:121)");
                                                    }
                                                    MaterialTheme materialTheme22 = MaterialTheme.INSTANCE;
                                                    TextStyle textStyleLerp = TextStyleKt.lerp(materialTheme22.getTypography(composer4, 6).getSubtitle1(), materialTheme22.getTypography(composer4, 6).getCaption(), f3);
                                                    boolean z15 = z142;
                                                    long j7 = j6;
                                                    if (z15) {
                                                        textStyleLerp = TextStyle.m3884copyp1EtxEg$default(textStyleLerp, j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                                                    }
                                                    TextFieldImplKt.m1504DecorationeuL9pac(j4, textStyleLerp, null, function2192, composer4, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            };
                                            f3 = f3;
                                            composableLambda = ComposableLambdaKt.composableLambda(composer3, 362863774, true, function2202);
                                        } else {
                                            composableLambda = null;
                                        }
                                        if (function2162 == null || text2.length() != 0 || f2 <= 0.0f) {
                                            composableLambda2 = null;
                                        } else {
                                            final TextFieldColors textFieldColors2 = textFieldColors;
                                            final boolean z15 = z122;
                                            final Function2<? super Composer, ? super Integer, Unit> function221 = function2162;
                                            composableLambda2 = ComposableLambdaKt.composableLambda(composer3, 1120552650, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer4, Integer num) {
                                                    invoke(modifier, composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@NotNull Modifier modifier, @Nullable Composer composer4, int i22) {
                                                    if ((i22 & 14) == 0) {
                                                        i22 |= composer4.changed(modifier) ? 4 : 2;
                                                    }
                                                    if ((i22 & 91) == 18 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1120552650, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:137)");
                                                    }
                                                    Modifier modifierAlpha = AlphaKt.alpha(modifier, f2);
                                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                                    boolean z16 = z15;
                                                    Function2<Composer, Integer, Unit> function222 = function221;
                                                    composer4.startReplaceableGroup(733328855);
                                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                    composer4.startReplaceableGroup(-1323940314);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                    ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion22.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
                                                    if (composer4.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion22.getSetMeasurePolicy());
                                                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion22.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                                                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                    TextFieldImplKt.m1504DecorationeuL9pac(textFieldColors3.placeholderColor(z16, composer4, 0).getValue().m2069unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function222, composer4, 0, 4);
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            });
                                        }
                                        final long jM2069unboximpl = textFieldColors.leadingIconColor(z122, z132, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                        final Function2<? super Composer, ? super Integer, Unit> function222 = function29;
                                        ComposableLambda composableLambda3 = function222 != null ? ComposableLambdaKt.composableLambda(composer3, 1505327088, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1505327088, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:150)");
                                                }
                                                TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl, null, null, function222, composer4, 0, 6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }) : null;
                                        final long jM2069unboximpl2 = textFieldColors.trailingIconColor(z122, z132, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                        final Function2<? super Composer, ? super Integer, Unit> function223 = function2172;
                                        ComposableLambda composableLambda4 = function223 != null ? ComposableLambdaKt.composableLambda(composer3, -1894727196, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1894727196, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:157)");
                                                }
                                                TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl2, null, null, function223, composer4, 0, 6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }) : null;
                                        int i22 = WhenMappings.$EnumSwitchMapping$0[textFieldType2.ordinal()];
                                        if (i22 == 1) {
                                            composer3.startReplaceableGroup(-1083197552);
                                            TextFieldKt.TextFieldLayout(Modifier.INSTANCE, function2182, composableLambda, composableLambda2, composableLambda3, composableLambda4, z8, f, paddingValues, composer3, ((i21 << 21) & 29360128) | 6);
                                            composer3.endReplaceableGroup();
                                        } else if (i22 != 2) {
                                            composer3.startReplaceableGroup(-1083195535);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-1083197009);
                                            composer3.startReplaceableGroup(-492369756);
                                            Object objRememberedValue2 = composer3.rememberedValue();
                                            Composer.Companion companion22 = Composer.INSTANCE;
                                            if (objRememberedValue2 == companion22.getEmpty()) {
                                                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1875boximpl(Size.INSTANCE.m1896getZeroNHjbRc()), null, 2, null);
                                                composer3.updateRememberedValue(objRememberedValue2);
                                            }
                                            composer3.endReplaceableGroup();
                                            final MutableState<Size> mutableState = (MutableState) objRememberedValue2;
                                            final PaddingValues paddingValues2 = paddingValues;
                                            final Function2<? super Composer, ? super Integer, Unit> function224 = function215;
                                            ComposableLambda composableLambda5 = ComposableLambdaKt.composableLambda(composer3, 139886979, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$drawBorder$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                    invoke(composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer4, int i23) {
                                                    if ((i23 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(139886979, i23, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:179)");
                                                    }
                                                    Modifier modifierM1396outlineCutout12SF9DM = OutlinedTextFieldKt.m1396outlineCutout12SF9DM(LayoutIdKt.layoutId(Modifier.INSTANCE, OutlinedTextFieldKt.BorderId), mutableState.getValue().getPackedValue(), paddingValues2);
                                                    Function2<Composer, Integer, Unit> function225 = function224;
                                                    composer4.startReplaceableGroup(733328855);
                                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer4, 48);
                                                    composer4.startReplaceableGroup(-1323940314);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM1396outlineCutout12SF9DM);
                                                    if (composer4.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                    composer4.startReplaceableGroup(1661575907);
                                                    if (function225 != null) {
                                                        function225.invoke(composer4, 0);
                                                    }
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            });
                                            Modifier.Companion companion3 = Modifier.INSTANCE;
                                            Function2<Composer, Integer, Unit> function225 = function2182;
                                            boolean z16 = z8;
                                            composer3.startReplaceableGroup(-1034527843);
                                            boolean zChanged2 = composer3.changed(f3) | composer3.changed(mutableState);
                                            Object objRememberedValue3 = composer3.rememberedValue();
                                            if (zChanged2 || objRememberedValue3 == companion22.getEmpty()) {
                                                objRememberedValue3 = new Function1<Size, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                        m1506invokeuvyYCjk(size.getPackedValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                    public final void m1506invokeuvyYCjk(long j7) {
                                                        float fM1887getWidthimpl = Size.m1887getWidthimpl(j7) * f3;
                                                        float fM1884getHeightimpl = Size.m1884getHeightimpl(j7) * f3;
                                                        if (Size.m1887getWidthimpl(mutableState.getValue().getPackedValue()) == fM1887getWidthimpl && Size.m1884getHeightimpl(mutableState.getValue().getPackedValue()) == fM1884getHeightimpl) {
                                                            return;
                                                        }
                                                        mutableState.setValue(Size.m1875boximpl(androidx.compose.ui.geometry.SizeKt.Size(fM1887getWidthimpl, fM1884getHeightimpl)));
                                                    }
                                                };
                                                composer3.updateRememberedValue(objRememberedValue3);
                                            }
                                            composer3.endReplaceableGroup();
                                            OutlinedTextFieldKt.OutlinedTextFieldLayout(companion3, function225, composableLambda2, composableLambda, composableLambda3, composableLambda4, z16, f3, (Function1) objRememberedValue3, composableLambda5, paddingValues, composer3, ((i21 << 21) & 29360128) | 805306374, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                Function2<? super Composer, ? super Integer, Unit> function2192 = function29;
                                boolean z142 = z8;
                                Function2<? super Composer, ? super Integer, Unit> function2202 = function215;
                                composer2 = composerStartRestartGroup;
                                textFieldTransitionScope2.m1512TransitionDTcfvLk(inputPhase, j3, j22, function3, z11, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 341865432, true, function62), composer2, 1769472);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function210 = function2192;
                                function211 = function2172;
                                z5 = z142;
                                z6 = z122;
                                z7 = z132;
                                function212 = function2202;
                                function213 = function2162;
                            } else {
                                TextFieldTransitionScope textFieldTransitionScope22 = TextFieldTransitionScope.INSTANCE;
                                composerStartRestartGroup.startReplaceableGroup(2129140935);
                                jM3901getColor0d7_KjU = materialTheme2.getTypography(composerStartRestartGroup, 6).getCaption().m3901getColor0d7_KjU();
                                if (z4) {
                                    jM3901getColor0d7_KjU = function3.invoke(inputPhase, composerStartRestartGroup, 0).m2069unboximpl();
                                }
                                long j32 = jM3901getColor0d7_KjU;
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.startReplaceableGroup(2129141126);
                                jM3901getColor0d7_KjU2 = materialTheme2.getTypography(composerStartRestartGroup, 6).getSubtitle1().m3901getColor0d7_KjU();
                                if (z4) {
                                    jM3901getColor0d7_KjU2 = function3.invoke(inputPhase, composerStartRestartGroup, 0).m2069unboximpl();
                                }
                                long j222 = jM3901getColor0d7_KjU2;
                                composerStartRestartGroup.endReplaceableGroup();
                                if (function22 != null) {
                                }
                                final boolean z1222 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function21822 = function27;
                                final boolean z1322 = z10;
                                Function6<Float, Color, Color, Float, Composer, Integer, Unit> function622 = new Function6<Float, Color, Color, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.3

                                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                    /* renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$WhenMappings */
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[TextFieldType.values().length];
                                            try {
                                                iArr[TextFieldType.Filled.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[TextFieldType.Outlined.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(6);
                                    }

                                    @Override // kotlin.jvm.functions.Function6
                                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color, Color color2, Float f2, Composer composer3, Integer num) {
                                        m1505invokeRIQooxk(f.floatValue(), color.m2069unboximpl(), color2.m2069unboximpl(), f2.floatValue(), composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    /* renamed from: invoke-RIQooxk, reason: not valid java name */
                                    public final void m1505invokeRIQooxk(float f, long j322, final long j4, final float f2, @Nullable Composer composer3, int i19) {
                                        int i20;
                                        long j5;
                                        ComposableLambda composableLambda;
                                        ComposableLambda composableLambda2;
                                        final float f3 = f;
                                        if ((i19 & 14) == 0) {
                                            i20 = (composer3.changed(f3) ? 4 : 2) | i19;
                                        } else {
                                            i20 = i19;
                                        }
                                        if ((i19 & 112) == 0) {
                                            j5 = j322;
                                            i20 |= composer3.changed(j5) ? 32 : 16;
                                        } else {
                                            j5 = j322;
                                        }
                                        if ((i19 & 896) == 0) {
                                            i20 |= composer3.changed(j4) ? 256 : 128;
                                        }
                                        if ((i19 & 7168) == 0) {
                                            i20 |= composer3.changed(f2) ? 2048 : 1024;
                                        }
                                        int i21 = i20;
                                        if ((46811 & i21) == 9362 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(341865432, i21, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:119)");
                                        }
                                        final Function2<? super Composer, ? super Integer, Unit> function21922 = function22;
                                        if (function21922 != null) {
                                            final boolean z1422 = z4;
                                            final long j6 = j5;
                                            Function2<Composer, Integer, Unit> function22022 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                    invoke(composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer4, int i22) {
                                                    if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(362863774, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:121)");
                                                    }
                                                    MaterialTheme materialTheme22 = MaterialTheme.INSTANCE;
                                                    TextStyle textStyleLerp = TextStyleKt.lerp(materialTheme22.getTypography(composer4, 6).getSubtitle1(), materialTheme22.getTypography(composer4, 6).getCaption(), f3);
                                                    boolean z15 = z1422;
                                                    long j7 = j6;
                                                    if (z15) {
                                                        textStyleLerp = TextStyle.m3884copyp1EtxEg$default(textStyleLerp, j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                                                    }
                                                    TextFieldImplKt.m1504DecorationeuL9pac(j4, textStyleLerp, null, function21922, composer4, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            };
                                            f3 = f3;
                                            composableLambda = ComposableLambdaKt.composableLambda(composer3, 362863774, true, function22022);
                                        } else {
                                            composableLambda = null;
                                        }
                                        if (function2162 == null || text2.length() != 0 || f2 <= 0.0f) {
                                            composableLambda2 = null;
                                        } else {
                                            final TextFieldColors textFieldColors2 = textFieldColors;
                                            final boolean z15 = z1222;
                                            final Function2<? super Composer, ? super Integer, Unit> function221 = function2162;
                                            composableLambda2 = ComposableLambdaKt.composableLambda(composer3, 1120552650, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer4, Integer num) {
                                                    invoke(modifier, composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@NotNull Modifier modifier, @Nullable Composer composer4, int i22) {
                                                    if ((i22 & 14) == 0) {
                                                        i22 |= composer4.changed(modifier) ? 4 : 2;
                                                    }
                                                    if ((i22 & 91) == 18 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1120552650, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:137)");
                                                    }
                                                    Modifier modifierAlpha = AlphaKt.alpha(modifier, f2);
                                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                                    boolean z16 = z15;
                                                    Function2<Composer, Integer, Unit> function222 = function221;
                                                    composer4.startReplaceableGroup(733328855);
                                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                    composer4.startReplaceableGroup(-1323940314);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                    ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion22.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
                                                    if (composer4.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion22.getSetMeasurePolicy());
                                                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion22.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                                                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                    TextFieldImplKt.m1504DecorationeuL9pac(textFieldColors3.placeholderColor(z16, composer4, 0).getValue().m2069unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function222, composer4, 0, 4);
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            });
                                        }
                                        final long jM2069unboximpl = textFieldColors.leadingIconColor(z1222, z1322, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                        final Function2<? super Composer, ? super Integer, Unit> function222 = function29;
                                        ComposableLambda composableLambda3 = function222 != null ? ComposableLambdaKt.composableLambda(composer3, 1505327088, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1505327088, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:150)");
                                                }
                                                TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl, null, null, function222, composer4, 0, 6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }) : null;
                                        final long jM2069unboximpl2 = textFieldColors.trailingIconColor(z1222, z1322, interactionSource, composer3, 0).getValue().m2069unboximpl();
                                        final Function2<? super Composer, ? super Integer, Unit> function223 = function2172;
                                        ComposableLambda composableLambda4 = function223 != null ? ComposableLambdaKt.composableLambda(composer3, -1894727196, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1894727196, i22, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:157)");
                                                }
                                                TextFieldImplKt.m1504DecorationeuL9pac(jM2069unboximpl2, null, null, function223, composer4, 0, 6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }) : null;
                                        int i22 = WhenMappings.$EnumSwitchMapping$0[textFieldType2.ordinal()];
                                        if (i22 == 1) {
                                            composer3.startReplaceableGroup(-1083197552);
                                            TextFieldKt.TextFieldLayout(Modifier.INSTANCE, function21822, composableLambda, composableLambda2, composableLambda3, composableLambda4, z8, f, paddingValues, composer3, ((i21 << 21) & 29360128) | 6);
                                            composer3.endReplaceableGroup();
                                        } else if (i22 != 2) {
                                            composer3.startReplaceableGroup(-1083195535);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-1083197009);
                                            composer3.startReplaceableGroup(-492369756);
                                            Object objRememberedValue2 = composer3.rememberedValue();
                                            Composer.Companion companion22 = Composer.INSTANCE;
                                            if (objRememberedValue2 == companion22.getEmpty()) {
                                                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1875boximpl(Size.INSTANCE.m1896getZeroNHjbRc()), null, 2, null);
                                                composer3.updateRememberedValue(objRememberedValue2);
                                            }
                                            composer3.endReplaceableGroup();
                                            final MutableState<Size> mutableState = (MutableState) objRememberedValue2;
                                            final PaddingValues paddingValues2 = paddingValues;
                                            final Function2<? super Composer, ? super Integer, Unit> function224 = function215;
                                            ComposableLambda composableLambda5 = ComposableLambdaKt.composableLambda(composer3, 139886979, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$drawBorder$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                    invoke(composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                @Composable
                                                public final void invoke(@Nullable Composer composer4, int i23) {
                                                    if ((i23 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(139886979, i23, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:179)");
                                                    }
                                                    Modifier modifierM1396outlineCutout12SF9DM = OutlinedTextFieldKt.m1396outlineCutout12SF9DM(LayoutIdKt.layoutId(Modifier.INSTANCE, OutlinedTextFieldKt.BorderId), mutableState.getValue().getPackedValue(), paddingValues2);
                                                    Function2<Composer, Integer, Unit> function225 = function224;
                                                    composer4.startReplaceableGroup(733328855);
                                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer4, 48);
                                                    composer4.startReplaceableGroup(-1323940314);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM1396outlineCutout12SF9DM);
                                                    if (composer4.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer4);
                                                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                    composer4.startReplaceableGroup(1661575907);
                                                    if (function225 != null) {
                                                        function225.invoke(composer4, 0);
                                                    }
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            });
                                            Modifier.Companion companion3 = Modifier.INSTANCE;
                                            Function2<Composer, Integer, Unit> function225 = function21822;
                                            boolean z16 = z8;
                                            composer3.startReplaceableGroup(-1034527843);
                                            boolean zChanged2 = composer3.changed(f3) | composer3.changed(mutableState);
                                            Object objRememberedValue3 = composer3.rememberedValue();
                                            if (zChanged2 || objRememberedValue3 == companion22.getEmpty()) {
                                                objRememberedValue3 = new Function1<Size, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                        m1506invokeuvyYCjk(size.getPackedValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                    public final void m1506invokeuvyYCjk(long j7) {
                                                        float fM1887getWidthimpl = Size.m1887getWidthimpl(j7) * f3;
                                                        float fM1884getHeightimpl = Size.m1884getHeightimpl(j7) * f3;
                                                        if (Size.m1887getWidthimpl(mutableState.getValue().getPackedValue()) == fM1887getWidthimpl && Size.m1884getHeightimpl(mutableState.getValue().getPackedValue()) == fM1884getHeightimpl) {
                                                            return;
                                                        }
                                                        mutableState.setValue(Size.m1875boximpl(androidx.compose.ui.geometry.SizeKt.Size(fM1887getWidthimpl, fM1884getHeightimpl)));
                                                    }
                                                };
                                                composer3.updateRememberedValue(objRememberedValue3);
                                            }
                                            composer3.endReplaceableGroup();
                                            OutlinedTextFieldKt.OutlinedTextFieldLayout(companion3, function225, composableLambda2, composableLambda, composableLambda3, composableLambda4, z16, f3, (Function1) objRememberedValue3, composableLambda5, paddingValues, composer3, ((i21 << 21) & 29360128) | 805306374, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                Function2<? super Composer, ? super Integer, Unit> function21922 = function29;
                                boolean z1422 = z8;
                                Function2<? super Composer, ? super Integer, Unit> function22022 = function215;
                                composer2 = composerStartRestartGroup;
                                textFieldTransitionScope22.m1512TransitionDTcfvLk(inputPhase, j32, j222, function3, z11, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 341865432, true, function622), composer2, 1769472);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function210 = function21922;
                                function211 = function2172;
                                z5 = z1422;
                                z6 = z1222;
                                z7 = z1322;
                                function212 = function22022;
                                function213 = function2162;
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i11 = i10;
                i12 = i3 & 1024;
                if (i12 == 0) {
                }
                if ((i3 & 2048) == 0) {
                }
                int i182 = i14;
                if ((i3 & 4096) != 0) {
                }
                if ((i3 & 8192) != 0) {
                }
                i15 = i3 & 16384;
                if (i15 != 0) {
                }
                if ((i4 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i9 = i8;
            i10 = i3 & 512;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 1024;
            if (i12 == 0) {
            }
            if ((i3 & 2048) == 0) {
            }
            int i1822 = i14;
            if ((i3 & 4096) != 0) {
            }
            if ((i3 & 8192) != 0) {
            }
            i15 = i3 & 16384;
            if (i15 != 0) {
            }
            if ((i4 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function27 = function2;
        if ((i3 & 8) == 0) {
        }
        if ((i3 & 16) == 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i3 & 64;
        if (i6 == 0) {
        }
        i7 = i3 & 128;
        if (i7 == 0) {
        }
        i8 = i3 & 256;
        if (i8 == 0) {
        }
        i9 = i8;
        i10 = i3 & 512;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 1024;
        if (i12 == 0) {
        }
        if ((i3 & 2048) == 0) {
        }
        int i18222 = i14;
        if ((i3 & 4096) != 0) {
        }
        if ((i3 & 8192) != 0) {
        }
        i15 = i3 & 16384;
        if (i15 != 0) {
        }
        if ((i4 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @Composable
    @ComposableOpenTarget(index = 0)
    /* renamed from: Decoration-euL9pac, reason: not valid java name */
    public static final void m1504DecorationeuL9pac(final long j, @Nullable TextStyle textStyle, @Nullable Float f, @NotNull final Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final Float f2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-399493340);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else if ((i & 896) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= ConfigPackage.FRAME_SIZE_4;
        } else if ((i & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            f2 = f;
        } else {
            if (i4 != 0) {
                textStyle = null;
            }
            final Float f3 = i5 == 0 ? f : null;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-399493340, i3, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:223)");
            }
            ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, 494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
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

                @Composable
                public final void invoke(@Nullable Composer composer2, int i6) {
                    if ((i6 & 11) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(494684590, i6, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:225)");
                    }
                    ProvidedValue<Color> providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2049boximpl(j));
                    final Float f4 = f3;
                    final Function2<Composer, Integer, Unit> function22 = function2;
                    final long j2 = j;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.composableLambda(composer2, -1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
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

                        @Composable
                        public final void invoke(@Nullable Composer composer3, int i7) {
                            if ((i7 & 11) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1132188434, i7, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:226)");
                            }
                            if (f4 != null) {
                                composer3.startReplaceableGroup(-452622690);
                                CompositionLocalKt.CompositionLocalProvider(ContentAlphaKt.getLocalContentAlpha().provides(f4), function22, composer3, ProvidedValue.$stable);
                                composer3.endReplaceableGroup();
                            } else {
                                composer3.startReplaceableGroup(-452622510);
                                CompositionLocalKt.CompositionLocalProvider(ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m2061getAlphaimpl(j2))), function22, composer3, ProvidedValue.$stable);
                                composer3.endReplaceableGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            });
            if (textStyle != null) {
                composerStartRestartGroup.startReplaceableGroup(-2009953423);
                TextKt.ProvideTextStyle(textStyle, composableLambda, composerStartRestartGroup, ((i3 >> 3) & 14) | 48);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-2009953371);
                composableLambda.invoke(composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f2 = f3;
        }
        final TextStyle textStyle2 = textStyle;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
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

                public final void invoke(@Nullable Composer composer2, int i6) {
                    TextFieldImplKt.m1504DecorationeuL9pac(j, textStyle2, f2, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    @NotNull
    public static final Modifier defaultErrorSemantics(@NotNull Modifier modifier, boolean z, @NotNull final String str) {
        return z ? SemanticsModifierKt.semantics$default(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt.defaultErrorSemantics.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                invoke2(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.error(semanticsPropertyReceiver, str);
            }
        }, 1, null) : modifier;
    }

    public static final float getHorizontalIconPadding() {
        return HorizontalIconPadding;
    }

    @NotNull
    public static final Modifier getIconDefaultSizeModifier() {
        return IconDefaultSizeModifier;
    }

    @Nullable
    public static final Object getLayoutId(@NotNull IntrinsicMeasurable intrinsicMeasurable) {
        Object parentData = intrinsicMeasurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getLayoutId();
        }
        return null;
    }

    public static final float getTextFieldPadding() {
        return TextFieldPadding;
    }

    public static final long getZeroConstraints() {
        return ZeroConstraints;
    }

    public static final int heightOrZero(@Nullable Placeable placeable) {
        if (placeable != null) {
            return placeable.getHeight();
        }
        return 0;
    }

    public static final int widthOrZero(@Nullable Placeable placeable) {
        if (placeable != null) {
            return placeable.getWidth();
        }
        return 0;
    }
}
