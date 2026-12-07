package androidx.compose.foundation.text2;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HeightInLinesModifierKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextFieldSizeKt;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.SingleLineCodepointTransformation;
import androidx.compose.foundation.text2.input.TextFieldLineLimits;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.StateSyncingModifierKt;
import androidx.compose.foundation.text2.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifier;
import androidx.compose.foundation.text2.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import androidx.profileinstaller.ProfileVerifier;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aÙ\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u001628\b\u0002\u0010\u0017\u001a2\u0012\u0004\u0012\u00020\u0019\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0002\b\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010'\u001a\u00020(H\u0007¢\u0006\u0002\u0010)\u001aí\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00050-2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u001628\b\u0002\u0010\u0017\u001a2\u0012\u0004\u0012\u00020\u0019\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0002\b\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010'\u001a\u00020(H\u0007¢\u0006\u0002\u0010.\u001a\u0015\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\u00102\u001a\u0015\u00103\u001a\u00020\u00052\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\u00102\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u00064²\u0006\n\u00105\u001a\u000206X\u008a\u008e\u0002"}, d2 = {"DefaultTextFieldDecorator", "Landroidx/compose/foundation/text2/TextFieldDecorator;", "getDefaultTextFieldDecorator$annotations", "()V", "BasicTextField2", "", "state", "Landroidx/compose/foundation/text2/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "inputTransformation", "Landroidx/compose/foundation/text2/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "lineLimits", "Landroidx/compose/foundation/text2/input/TextFieldLineLimits;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "codepointTransformation", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "decorator", "scrollState", "Landroidx/compose/foundation/ScrollState;", "(Landroidx/compose/foundation/text2/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/foundation/text2/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text2/input/CodepointTransformation;Landroidx/compose/foundation/text2/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "value", "", "onValueChange", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/foundation/text2/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text2/input/CodepointTransformation;Landroidx/compose/foundation/text2/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "TextFieldCursorHandle", "selectionState", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "(Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/runtime/Composer;I)V", "TextFieldSelectionHandles", "foundation_release", "valueWithSelection", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextField2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField2.kt\nandroidx/compose/foundation/text2/BasicTextField2Kt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,543:1\n25#2:544\n25#2:551\n25#2:567\n67#2,3:574\n66#2:577\n36#2:585\n36#2:592\n456#2,8:619\n464#2,3:633\n467#2,3:637\n1116#3,6:545\n1116#3,6:552\n1116#3,6:558\n1116#3,6:568\n1116#3,3:578\n1119#3,3:582\n1116#3,6:586\n1116#3,6:593\n1116#3,6:642\n74#4:564\n74#4:565\n74#4:566\n74#4:599\n74#4:600\n74#4:601\n1#5:581\n68#6,6:602\n74#6:636\n78#6:641\n78#7,11:608\n91#7:640\n3737#8,6:627\n81#9:648\n107#9,2:649\n*S KotlinDebug\n*F\n+ 1 BasicTextField2.kt\nandroidx/compose/foundation/text2/BasicTextField2Kt\n*L\n191#1:544\n201#1:551\n342#1:567\n347#1:574,3\n347#1:577\n358#1:585\n360#1:592\n424#1:619,8\n424#1:633,3\n424#1:637,3\n191#1:545,6\n201#1:552,6\n216#1:558,6\n342#1:568,6\n347#1:578,3\n347#1:582,3\n358#1:586,6\n360#1:593,6\n494#1:642,6\n336#1:564\n337#1:565\n338#1:566\n370#1:599\n371#1:600\n372#1:601\n424#1:602,6\n424#1:636\n424#1:641\n424#1:608,11\n424#1:640\n424#1:627,6\n201#1:648\n201#1:649,2\n*E\n"})
/* loaded from: classes.dex */
public final class BasicTextField2Kt {

    @NotNull
    private static final TextFieldDecorator DefaultTextFieldDecorator = BasicTextField2Kt$DefaultTextFieldDecorator$1.INSTANCE;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldCursorHandle$2", f = "BasicTextField2.kt", i = {}, l = {503}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBasicTextField2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField2.kt\nandroidx/compose/foundation/text2/BasicTextField2Kt$TextFieldCursorHandle$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
    /* renamed from: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldCursorHandle$2, reason: invalid class name and case insensitive filesystem */
    public static final class C08172 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextFieldSelectionState $selectionState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08172(TextFieldSelectionState textFieldSelectionState, Continuation<? super C08172> continuation) {
            super(2, continuation);
            this.$selectionState = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08172 c08172 = new C08172(this.$selectionState, continuation);
            c08172.L$0 = obj;
            return c08172;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull PointerInputScope pointerInputScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08172) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                TextFieldSelectionState textFieldSelectionState = this.$selectionState;
                this.label = 1;
                if (textFieldSelectionState.cursorHandleGestures(pointerInputScope, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$2", f = "BasicTextField2.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBasicTextField2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField2.kt\nandroidx/compose/foundation/text2/BasicTextField2Kt$TextFieldSelectionHandles$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
    /* renamed from: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$2, reason: invalid class name and case insensitive filesystem */
    public static final class C08192 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextFieldSelectionState $selectionState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08192(TextFieldSelectionState textFieldSelectionState, Continuation<? super C08192> continuation) {
            super(2, continuation);
            this.$selectionState = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08192 c08192 = new C08192(this.$selectionState, continuation);
            c08192.L$0 = obj;
            return c08192;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull PointerInputScope pointerInputScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08192) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                TextFieldSelectionState textFieldSelectionState = this.$selectionState;
                this.label = 1;
                if (textFieldSelectionState.selectionHandleGestures(pointerInputScope, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$4", f = "BasicTextField2.kt", i = {}, l = {535}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBasicTextField2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField2.kt\nandroidx/compose/foundation/text2/BasicTextField2Kt$TextFieldSelectionHandles$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
    /* renamed from: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$4, reason: invalid class name and case insensitive filesystem */
    public static final class C08214 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextFieldSelectionState $selectionState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08214(TextFieldSelectionState textFieldSelectionState, Continuation<? super C08214> continuation) {
            super(2, continuation);
            this.$selectionState = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08214 c08214 = new C08214(this.$selectionState, continuation);
            c08214.L$0 = obj;
            return c08214;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull PointerInputScope pointerInputScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08214) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                TextFieldSelectionState textFieldSelectionState = this.$selectionState;
                this.label = 1;
                if (textFieldSelectionState.selectionHandleGestures(pointerInputScope, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField2(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable InputTransformation inputTransformation, @Nullable TextStyle textStyle, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, @Nullable TextFieldLineLimits textFieldLineLimits, @Nullable Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable CodepointTransformation codepointTransformation, @Nullable TextFieldDecorator textFieldDecorator, @Nullable ScrollState scrollState, @Nullable Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        InputTransformation inputTransformation2;
        int i8;
        TextStyle textStyle2;
        int i9;
        KeyboardOptions keyboardOptions2;
        int i10;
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
        TextFieldLineLimits textFieldLineLimits2;
        int i24;
        Brush solidColor;
        CodepointTransformation codepointTransformation2;
        KeyboardOptions keyboardOptions3;
        boolean z5;
        TextStyle textStyle3;
        KeyboardActions keyboardActions2;
        InputTransformation inputTransformation3;
        ScrollState scrollStateRememberScrollState;
        Modifier modifier3;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function22;
        int i25;
        MutableInteractionSource mutableInteractionSource2;
        Brush brush2;
        TextFieldDecorator textFieldDecorator2;
        CodepointTransformation codepointTransformation3;
        Object objRememberedValue;
        Composer.Companion companion;
        int i26;
        boolean z6;
        Object objRememberedValue2;
        final MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue3;
        Composer composer2;
        final Modifier modifier4;
        final boolean z7;
        final boolean z8;
        final InputTransformation inputTransformation4;
        final TextStyle textStyle4;
        final KeyboardOptions keyboardOptions4;
        final KeyboardActions keyboardActions3;
        final TextFieldLineLimits textFieldLineLimits3;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function23;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush3;
        final CodepointTransformation codepointTransformation4;
        final TextFieldDecorator textFieldDecorator3;
        final ScrollState scrollState2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-797091052);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 14) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i27 = i3 & 4;
        if (i27 != 0) {
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & 896) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i & 7168) == 0) {
                    z3 = z;
                    i4 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                    z4 = z2;
                } else {
                    z4 = z2;
                    if ((i & 57344) == 0) {
                        i4 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
                    }
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    inputTransformation2 = inputTransformation;
                } else {
                    inputTransformation2 = inputTransformation;
                    if ((i & 458752) == 0) {
                        i4 |= composerStartRestartGroup.changed(inputTransformation2) ? 131072 : 65536;
                    }
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i4 |= 1572864;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i & 3670016) == 0) {
                        i4 |= composerStartRestartGroup.changed(textStyle2) ? 1048576 : 524288;
                    }
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= 12582912;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i & 29360128) == 0) {
                        i4 |= composerStartRestartGroup.changed(keyboardOptions2) ? 8388608 : 4194304;
                    }
                }
                i10 = i3 & 256;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    i4 |= composerStartRestartGroup.changed(keyboardActions) ? 67108864 : 33554432;
                }
                i11 = i3 & 512;
                if (i11 != 0) {
                    i4 |= 805306368;
                } else {
                    if ((i & 1879048192) == 0) {
                        i12 = i11;
                        i4 |= composerStartRestartGroup.changed(textFieldLineLimits) ? 536870912 : 268435456;
                    }
                    i13 = i3 & 1024;
                    if (i13 == 0) {
                        i15 = i2 | 6;
                        i14 = i13;
                    } else if ((i2 & 14) == 0) {
                        i14 = i13;
                        i15 = i2 | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
                    } else {
                        i14 = i13;
                        i15 = i2;
                    }
                    i16 = i3 & 2048;
                    if (i16 == 0) {
                        i15 |= 48;
                        i17 = i16;
                    } else if ((i2 & 112) == 0) {
                        i17 = i16;
                        i15 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
                    } else {
                        i17 = i16;
                    }
                    int i28 = i15;
                    i18 = i3 & 4096;
                    if (i18 == 0) {
                        i19 = i28 | RendererCapabilities.DECODER_SUPPORT_MASK;
                    } else {
                        int i29 = i28;
                        if ((i2 & 896) == 0) {
                            i29 |= composerStartRestartGroup.changed(brush) ? 256 : 128;
                        }
                        i19 = i29;
                    }
                    i20 = i3 & 8192;
                    if (i20 == 0) {
                        i21 = i19 | ConfigPackage.FRAME_SIZE_4;
                    } else {
                        int i30 = i19;
                        if ((i2 & 7168) == 0) {
                            i21 = i30 | (composerStartRestartGroup.changed(codepointTransformation) ? 2048 : 1024);
                        } else {
                            i21 = i30;
                        }
                    }
                    i22 = i3 & 16384;
                    if (i22 != 0) {
                        if ((i2 & 57344) == 0) {
                            i23 = i21 | (composerStartRestartGroup.changed(textFieldDecorator) ? 16384 : 8192);
                        }
                        if ((i2 & 458752) == 0) {
                            i23 |= ((i3 & 32768) == 0 && composerStartRestartGroup.changed(scrollState)) ? 131072 : 65536;
                        }
                        if ((i4 & 1533916891) == 306783378 && (i23 & 374491) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            textFieldLineLimits3 = textFieldLineLimits;
                            codepointTransformation4 = codepointTransformation;
                            scrollState2 = scrollState;
                            composer2 = composerStartRestartGroup;
                            z7 = z3;
                            keyboardOptions4 = keyboardOptions2;
                            z8 = z4;
                            inputTransformation4 = inputTransformation2;
                            textStyle4 = textStyle2;
                            modifier4 = modifier2;
                            keyboardActions3 = keyboardActions;
                            function23 = function2;
                            mutableInteractionSource3 = mutableInteractionSource;
                            brush3 = brush;
                            textFieldDecorator3 = textFieldDecorator;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i27 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    z3 = true;
                                }
                                if (i6 != 0) {
                                    z4 = false;
                                }
                                if (i7 != 0) {
                                    inputTransformation2 = null;
                                }
                                if (i8 != 0) {
                                    textStyle2 = TextStyle.INSTANCE.getDefault();
                                }
                                if (i9 != 0) {
                                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                }
                                KeyboardActions keyboardActions4 = i10 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                textFieldLineLimits2 = i12 == 0 ? TextFieldLineLimits.INSTANCE.getDefault() : textFieldLineLimits;
                                Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function24 = i14 == 0 ? null : function2;
                                MutableInteractionSource mutableInteractionSource4 = i17 == 0 ? null : mutableInteractionSource;
                                if (i18 == 0) {
                                    i24 = i20;
                                    solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                                } else {
                                    i24 = i20;
                                    solidColor = brush;
                                }
                                codepointTransformation2 = i24 == 0 ? null : codepointTransformation;
                                TextFieldDecorator textFieldDecorator4 = i22 == 0 ? null : textFieldDecorator;
                                Brush brush4 = solidColor;
                                if ((i3 & 32768) == 0) {
                                    i23 &= -458753;
                                    InputTransformation inputTransformation5 = inputTransformation2;
                                    keyboardOptions3 = keyboardOptions2;
                                    z5 = z4;
                                    textStyle3 = textStyle2;
                                    keyboardActions2 = keyboardActions4;
                                    inputTransformation3 = inputTransformation5;
                                    scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                                } else {
                                    InputTransformation inputTransformation6 = inputTransformation2;
                                    keyboardOptions3 = keyboardOptions2;
                                    z5 = z4;
                                    textStyle3 = textStyle2;
                                    keyboardActions2 = keyboardActions4;
                                    inputTransformation3 = inputTransformation6;
                                    scrollStateRememberScrollState = scrollState;
                                }
                                modifier3 = modifier2;
                                function22 = function24;
                                i25 = i23;
                                mutableInteractionSource2 = mutableInteractionSource4;
                                brush2 = brush4;
                                textFieldDecorator2 = textFieldDecorator4;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 32768) != 0) {
                                    i23 &= -458753;
                                }
                                textFieldLineLimits2 = textFieldLineLimits;
                                mutableInteractionSource2 = mutableInteractionSource;
                                codepointTransformation2 = codepointTransformation;
                                textFieldDecorator2 = textFieldDecorator;
                                scrollStateRememberScrollState = scrollState;
                                inputTransformation3 = inputTransformation2;
                                modifier3 = modifier2;
                                i25 = i23;
                                function22 = function2;
                                brush2 = brush;
                                keyboardOptions3 = keyboardOptions2;
                                z5 = z4;
                                textStyle3 = textStyle2;
                                keyboardActions2 = keyboardActions;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                codepointTransformation3 = codepointTransformation2;
                            } else {
                                codepointTransformation3 = codepointTransformation2;
                                ComposerKt.traceEventStart(-797091052, i4, i25, "androidx.compose.foundation.text2.BasicTextField2 (BasicTextField2.kt:189)");
                            }
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            companion = Composer.INSTANCE;
                            int i31 = i25;
                            if (objRememberedValue != companion.getEmpty()) {
                                i26 = i4;
                                z6 = z3;
                                objRememberedValue = new TextFieldState(str, TextRangeKt.TextRange(str.length()), (DefaultConstructorMarker) null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                i26 = i4;
                                z6 = z3;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            TextFieldState textFieldState = (TextFieldState) objRememberedValue;
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == companion.getEmpty()) {
                                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableState = (MutableState) objRememberedValue2;
                            mutableState.setValue(TextFieldValue.m4105copy3r_uNRQ$default(BasicTextField2$lambda$2(mutableState), str, 0L, (TextRange) null, 6, (Object) null));
                            TextFieldValue textFieldValueBasicTextField2$lambda$2 = BasicTextField2$lambda$2(mutableState);
                            composerStartRestartGroup.startReplaceableGroup(-949375112);
                            zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue3 == companion.getEmpty()) {
                                objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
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
                                        if (!Intrinsics.areEqual(textFieldValue.getText(), BasicTextField2Kt.BasicTextField2$lambda$2(mutableState).getText())) {
                                            function1.invoke(textFieldValue.getText());
                                        }
                                        mutableState.setValue(textFieldValue);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            Modifier modifierSyncTextFieldState = StateSyncingModifierKt.syncTextFieldState(modifier3, textFieldState, textFieldValueBasicTextField2$lambda$2, (Function1) objRememberedValue3, false);
                            int i32 = i26 >> 3;
                            int i33 = (i32 & 234881024) | (i32 & 896) | 6 | (i32 & 7168) | (i32 & 57344) | (i32 & 458752) | (3670016 & i32) | (29360128 & i32) | ((i31 << 27) & 1879048192);
                            int i34 = (i31 >> 3) & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
                            CodepointTransformation codepointTransformation5 = codepointTransformation3;
                            boolean z9 = z6;
                            composer2 = composerStartRestartGroup;
                            BasicTextField2(textFieldState, modifierSyncTextFieldState, z9, z5, inputTransformation3, textStyle3, keyboardOptions3, keyboardActions2, textFieldLineLimits2, function22, mutableInteractionSource2, brush2, codepointTransformation5, textFieldDecorator2, scrollStateRememberScrollState, composer2, i33, i34, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier4 = modifier3;
                            z7 = z9;
                            z8 = z5;
                            inputTransformation4 = inputTransformation3;
                            textStyle4 = textStyle3;
                            keyboardOptions4 = keyboardOptions3;
                            keyboardActions3 = keyboardActions2;
                            textFieldLineLimits3 = textFieldLineLimits2;
                            function23 = function22;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush3 = brush2;
                            codepointTransformation4 = codepointTransformation5;
                            textFieldDecorator3 = textFieldDecorator2;
                            scrollState2 = scrollStateRememberScrollState;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.BasicTextField2.2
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

                                public final void invoke(@Nullable Composer composer3, int i35) {
                                    BasicTextField2Kt.BasicTextField2(str, function1, modifier4, z7, z8, inputTransformation4, textStyle4, keyboardOptions4, keyboardActions3, textFieldLineLimits3, function23, mutableInteractionSource3, brush3, codepointTransformation4, textFieldDecorator3, scrollState2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i21 |= 24576;
                    i23 = i21;
                    if ((i2 & 458752) == 0) {
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i27 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i12 == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            if (i24 == 0) {
                            }
                            if (i22 == 0) {
                            }
                            Brush brush42 = solidColor;
                            if ((i3 & 32768) == 0) {
                            }
                            modifier3 = modifier2;
                            function22 = function24;
                            i25 = i23;
                            mutableInteractionSource2 = mutableInteractionSource4;
                            brush2 = brush42;
                            textFieldDecorator2 = textFieldDecorator4;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            companion = Composer.INSTANCE;
                            int i312 = i25;
                            if (objRememberedValue != companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            TextFieldState textFieldState2 = (TextFieldState) objRememberedValue;
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableState = (MutableState) objRememberedValue2;
                            mutableState.setValue(TextFieldValue.m4105copy3r_uNRQ$default(BasicTextField2$lambda$2(mutableState), str, 0L, (TextRange) null, 6, (Object) null));
                            TextFieldValue textFieldValueBasicTextField2$lambda$22 = BasicTextField2$lambda$2(mutableState);
                            composerStartRestartGroup.startReplaceableGroup(-949375112);
                            zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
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
                                        if (!Intrinsics.areEqual(textFieldValue.getText(), BasicTextField2Kt.BasicTextField2$lambda$2(mutableState).getText())) {
                                            function1.invoke(textFieldValue.getText());
                                        }
                                        mutableState.setValue(textFieldValue);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                composerStartRestartGroup.endReplaceableGroup();
                                Modifier modifierSyncTextFieldState2 = StateSyncingModifierKt.syncTextFieldState(modifier3, textFieldState2, textFieldValueBasicTextField2$lambda$22, (Function1) objRememberedValue3, false);
                                int i322 = i26 >> 3;
                                int i332 = (i322 & 234881024) | (i322 & 896) | 6 | (i322 & 7168) | (i322 & 57344) | (i322 & 458752) | (3670016 & i322) | (29360128 & i322) | ((i312 << 27) & 1879048192);
                                int i342 = (i312 >> 3) & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
                                CodepointTransformation codepointTransformation52 = codepointTransformation3;
                                boolean z92 = z6;
                                composer2 = composerStartRestartGroup;
                                BasicTextField2(textFieldState2, modifierSyncTextFieldState2, z92, z5, inputTransformation3, textStyle3, keyboardOptions3, keyboardActions2, textFieldLineLimits2, function22, mutableInteractionSource2, brush2, codepointTransformation52, textFieldDecorator2, scrollStateRememberScrollState, composer2, i332, i342, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier4 = modifier3;
                                z7 = z92;
                                z8 = z5;
                                inputTransformation4 = inputTransformation3;
                                textStyle4 = textStyle3;
                                keyboardOptions4 = keyboardOptions3;
                                keyboardActions3 = keyboardActions2;
                                textFieldLineLimits3 = textFieldLineLimits2;
                                function23 = function22;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                brush3 = brush2;
                                codepointTransformation4 = codepointTransformation52;
                                textFieldDecorator3 = textFieldDecorator2;
                                scrollState2 = scrollStateRememberScrollState;
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i12 = i11;
                i13 = i3 & 1024;
                if (i13 == 0) {
                }
                i16 = i3 & 2048;
                if (i16 == 0) {
                }
                int i282 = i15;
                i18 = i3 & 4096;
                if (i18 == 0) {
                }
                i20 = i3 & 8192;
                if (i20 == 0) {
                }
                i22 = i3 & 16384;
                if (i22 != 0) {
                }
                i23 = i21;
                if ((i2 & 458752) == 0) {
                }
                if ((i4 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z3 = z;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            i9 = i3 & 128;
            if (i9 != 0) {
            }
            i10 = i3 & 256;
            if (i10 != 0) {
            }
            i11 = i3 & 512;
            if (i11 != 0) {
            }
            i12 = i11;
            i13 = i3 & 1024;
            if (i13 == 0) {
            }
            i16 = i3 & 2048;
            if (i16 == 0) {
            }
            int i2822 = i15;
            i18 = i3 & 4096;
            if (i18 == 0) {
            }
            i20 = i3 & 8192;
            if (i20 == 0) {
            }
            i22 = i3 & 16384;
            if (i22 != 0) {
            }
            i23 = i21;
            if ((i2 & 458752) == 0) {
            }
            if ((i4 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        z3 = z;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        i9 = i3 & 128;
        if (i9 != 0) {
        }
        i10 = i3 & 256;
        if (i10 != 0) {
        }
        i11 = i3 & 512;
        if (i11 != 0) {
        }
        i12 = i11;
        i13 = i3 & 1024;
        if (i13 == 0) {
        }
        i16 = i3 & 2048;
        if (i16 == 0) {
        }
        int i28222 = i15;
        i18 = i3 & 4096;
        if (i18 == 0) {
        }
        i20 = i3 & 8192;
        if (i20 == 0) {
        }
        i22 = i3 & 16384;
        if (i22 != 0) {
        }
        i23 = i21;
        if ((i2 & 458752) == 0) {
        }
        if ((i4 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue BasicTextField2$lambda$2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void TextFieldCursorHandle(@NotNull final TextFieldSelectionState textFieldSelectionState, @Nullable Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(773754631);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(773754631, i, -1, "androidx.compose.foundation.text2.TextFieldCursorHandle (BasicTextField2.kt:487)");
        }
        final TextFieldHandleState cursorHandle = textFieldSelectionState.getCursorHandle();
        if (cursorHandle.getVisible()) {
            long jM1156getPositionF1C5BW0 = cursorHandle.m1156getPositionF1C5BW0();
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-949361180);
            boolean zChanged = composerStartRestartGroup.changed(cursorHandle);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldCursorHandle$1$1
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
                        semanticsPropertyReceiver.set(SelectionHandlesKt.getSelectionHandleInfoKey(), new SelectionHandleInfo(Handle.Cursor, cursorHandle.m1156getPositionF1C5BW0(), SelectionHandleAnchor.Middle, true, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidCursorHandle_androidKt.m826CursorHandleULxng0E(jM1156getPositionF1C5BW0, SuspendingPointerInputFilterKt.pointerInput(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue, 1, null), textFieldSelectionState, new C08172(textFieldSelectionState, null)), null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.TextFieldCursorHandle.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i2) {
                    BasicTextField2Kt.TextFieldCursorHandle(textFieldSelectionState, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void TextFieldSelectionHandles(@NotNull final TextFieldSelectionState textFieldSelectionState, @Nullable Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1194626330);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1194626330, i, -1, "androidx.compose.foundation.text2.TextFieldSelectionHandles (BasicTextField2.kt:512)");
        }
        TextFieldHandleState startSelectionHandle = textFieldSelectionState.getStartSelectionHandle();
        composerStartRestartGroup.startReplaceableGroup(-1453543870);
        if (startSelectionHandle.getVisible()) {
            AndroidSelectionHandles_androidKt.SelectionHandle(new OffsetProvider() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.TextFieldSelectionHandles.1
                @Override // androidx.compose.foundation.text.selection.OffsetProvider
                /* renamed from: provide-F1C5BW0 */
                public final long mo827provideF1C5BW0() {
                    return textFieldSelectionState.getStartSelectionHandle().m1156getPositionF1C5BW0();
                }
            }, true, startSelectionHandle.getDirection(), startSelectionHandle.getHandlesCrossed(), SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, textFieldSelectionState, new C08192(textFieldSelectionState, null)), composerStartRestartGroup, 48);
        }
        composerStartRestartGroup.endReplaceableGroup();
        TextFieldHandleState endSelectionHandle = textFieldSelectionState.getEndSelectionHandle();
        if (endSelectionHandle.getVisible()) {
            AndroidSelectionHandles_androidKt.SelectionHandle(new OffsetProvider() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.TextFieldSelectionHandles.3
                @Override // androidx.compose.foundation.text.selection.OffsetProvider
                /* renamed from: provide-F1C5BW0 */
                public final long mo827provideF1C5BW0() {
                    return textFieldSelectionState.getEndSelectionHandle().m1156getPositionF1C5BW0();
                }
            }, false, endSelectionHandle.getDirection(), endSelectionHandle.getHandlesCrossed(), SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, textFieldSelectionState, new C08214(textFieldSelectionState, null)), composerStartRestartGroup, 48);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.TextFieldSelectionHandles.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i2) {
                    BasicTextField2Kt.TextFieldSelectionHandles(textFieldSelectionState, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    private static /* synthetic */ void getDefaultTextFieldDecorator$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0153  */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75, types: [androidx.compose.foundation.text2.TextFieldDecorator] */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v26, types: [androidx.compose.foundation.text2.TextFieldDecorator] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r57v0, types: [androidx.compose.foundation.text2.TextFieldDecorator] */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField2(@NotNull final TextFieldState textFieldState, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable InputTransformation inputTransformation, @Nullable TextStyle textStyle, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, @Nullable TextFieldLineLimits textFieldLineLimits, @Nullable Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable CodepointTransformation codepointTransformation, @Nullable TextFieldDecorator textFieldDecorator, @Nullable ScrollState scrollState, @Nullable Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        boolean z4;
        InputTransformation inputTransformation2;
        int i10;
        int i11;
        KeyboardOptions keyboardOptions2;
        int i12;
        KeyboardActions keyboardActions2;
        int i13;
        TextFieldLineLimits textFieldLineLimits2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        CodepointTransformation codepointTransformation2;
        int i22;
        KeyboardActions keyboardActions3;
        TextFieldLineLimits textFieldLineLimits3;
        final MutableInteractionSource mutableInteractionSource2;
        boolean z5;
        int i23;
        CodepointTransformation codepointTransformation3;
        Brush solidColor;
        CodepointTransformation codepointTransformation4;
        CodepointTransformation codepointTransformation5;
        final boolean z6;
        final Brush brush2;
        final ScrollState scrollStateRememberScrollState;
        boolean z7;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function22;
        int i24;
        final TextStyle textStyle2;
        MutableInteractionSource mutableInteractionSource3;
        boolean zChanged;
        Object objRememberedValue;
        CodepointTransformation codepointTransformation6;
        boolean zChanged2;
        final TransformedTextFieldState transformedTextFieldState;
        Density density;
        final ?? r14;
        final KeyboardActions keyboardActions4;
        Composer composer2;
        final InputTransformation inputTransformation3;
        final Modifier modifier3;
        final CodepointTransformation codepointTransformation7;
        final TextFieldLineLimits textFieldLineLimits4;
        final Brush brush3;
        final boolean z8;
        final boolean z9;
        final ScrollState scrollState2;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function23;
        final KeyboardOptions keyboardOptions3;
        final TextStyle textStyle3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(437246650);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 14) == 0) {
            i4 = i | (composerStartRestartGroup.changed(textFieldState) ? 4 : 2);
        } else {
            i4 = i;
        }
        int i25 = i3 & 2;
        if (i25 != 0) {
            i6 = 48;
            i5 = 6;
            i7 = i4 | 48;
            modifier2 = modifier;
        } else {
            if ((i & 112) == 0) {
                i5 = 6;
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            } else {
                i5 = 6;
                modifier2 = modifier;
            }
            i6 = 48;
            i7 = i4;
        }
        int i26 = i3 & 4;
        if (i26 != 0) {
            i7 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            z3 = z;
            i8 = 8;
        } else {
            i8 = 8;
            if ((i & 896) == 0) {
                z3 = z;
                i7 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
            } else {
                z3 = z;
            }
        }
        int i27 = i3 & 8;
        if (i27 != 0) {
            i7 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i & 7168) == 0) {
                i7 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            i9 = i3 & 16;
            if (i9 == 0) {
                i7 |= 24576;
                z4 = true;
                inputTransformation2 = inputTransformation;
            } else {
                z4 = true;
                inputTransformation2 = inputTransformation;
                if ((i & 57344) == 0) {
                    i7 |= composerStartRestartGroup.changed(inputTransformation2) ? 16384 : 8192;
                }
            }
            i10 = i3 & 32;
            if (i10 == 0) {
                i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & 458752) == 0) {
                i7 |= composerStartRestartGroup.changed(textStyle) ? 131072 : 65536;
            }
            i11 = i3 & 64;
            if (i11 == 0) {
                i7 |= 1572864;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i & 3670016) == 0) {
                    i7 |= composerStartRestartGroup.changed(keyboardOptions2) ? 1048576 : 524288;
                }
            }
            i12 = i3 & 128;
            if (i12 == 0) {
                i7 |= 12582912;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i & 29360128) == 0) {
                    i7 |= composerStartRestartGroup.changed(keyboardActions2) ? 8388608 : 4194304;
                }
            }
            i13 = i3 & 256;
            if (i13 == 0) {
                i7 |= 100663296;
                textFieldLineLimits2 = textFieldLineLimits;
            } else {
                textFieldLineLimits2 = textFieldLineLimits;
                if ((i & 234881024) == 0) {
                    i7 |= composerStartRestartGroup.changed(textFieldLineLimits2) ? 67108864 : 33554432;
                }
            }
            i14 = i3 & 512;
            if (i14 == 0) {
                i7 |= 805306368;
                i15 = i14;
            } else if ((i & 1879048192) == 0) {
                i15 = i14;
                i7 |= composerStartRestartGroup.changedInstance(function2) ? 536870912 : 268435456;
            } else {
                i15 = i14;
            }
            i16 = i3 & 1024;
            if (i16 == 0) {
                i17 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                i17 = i2 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2);
            } else {
                i17 = i2;
            }
            i18 = i3 & 2048;
            if (i18 == 0) {
                i17 |= 48;
            } else if ((i2 & 112) == 0) {
                i17 |= composerStartRestartGroup.changed(brush) ? 32 : 16;
            }
            int i28 = i17;
            i19 = i3 & 4096;
            if (i19 == 0) {
                i20 = i28 | RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                int i29 = i28;
                if ((i2 & 896) == 0) {
                    i29 |= composerStartRestartGroup.changed(codepointTransformation) ? 256 : 128;
                }
                i20 = i29;
            }
            i21 = i3 & 8192;
            if (i21 != 0) {
                if ((i2 & 7168) == 0) {
                    codepointTransformation2 = textFieldDecorator;
                    i20 |= composerStartRestartGroup.changed(codepointTransformation2) ? 2048 : 1024;
                }
                if ((i2 & 57344) == 0) {
                    i22 = i20 | (((i3 & 16384) == 0 && composerStartRestartGroup.changed(scrollState)) ? 16384 : 8192);
                } else {
                    i22 = i20;
                }
                if ((1533916891 & i7) == 306783378 && (i22 & 46811) == 9362 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    r14 = codepointTransformation2;
                    keyboardOptions3 = keyboardOptions2;
                    z8 = z3;
                    textFieldLineLimits4 = textFieldLineLimits2;
                    keyboardActions4 = keyboardActions2;
                    composer2 = composerStartRestartGroup;
                    inputTransformation3 = inputTransformation2;
                    modifier3 = modifier2;
                    z9 = z2;
                    textStyle3 = textStyle;
                    function23 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush3 = brush;
                    codepointTransformation7 = codepointTransformation;
                    scrollState2 = scrollState;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((16384 & i3) != 0) {
                            i22 &= -57345;
                        }
                        z6 = z2;
                        textStyle2 = textStyle;
                        function22 = function2;
                        brush2 = brush;
                        scrollStateRememberScrollState = scrollState;
                        codepointTransformation5 = codepointTransformation2;
                        z7 = z3;
                        textFieldLineLimits3 = textFieldLineLimits2;
                        keyboardActions3 = keyboardActions2;
                        i24 = i22;
                        mutableInteractionSource2 = mutableInteractionSource;
                        codepointTransformation4 = codepointTransformation;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i26 != 0) {
                            z3 = z4;
                        }
                        boolean z10 = i27 == 0 ? false : z2;
                        if (i9 != 0) {
                            inputTransformation2 = null;
                        }
                        TextStyle textStyle4 = i10 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        keyboardActions3 = i12 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
                        textFieldLineLimits3 = i13 == 0 ? TextFieldLineLimits.INSTANCE.getDefault() : textFieldLineLimits2;
                        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function24 = i15 == 0 ? null : function2;
                        mutableInteractionSource2 = i16 == 0 ? null : mutableInteractionSource;
                        if (i18 == 0) {
                            i23 = i21;
                            z5 = z10;
                            codepointTransformation3 = null;
                            solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                        } else {
                            z5 = z10;
                            i23 = i21;
                            codepointTransformation3 = null;
                            solidColor = brush;
                        }
                        codepointTransformation4 = i19 == 0 ? codepointTransformation3 : codepointTransformation;
                        codepointTransformation5 = i23 == 0 ? codepointTransformation3 : textFieldDecorator;
                        if ((16384 & i3) == 0) {
                            z6 = z5;
                            brush2 = solidColor;
                            z7 = z3;
                            function22 = function24;
                            i24 = i22 & (-57345);
                            scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, z4 ? 1 : 0);
                        } else {
                            z6 = z5;
                            brush2 = solidColor;
                            scrollStateRememberScrollState = scrollState;
                            z7 = z3;
                            function22 = function24;
                            i24 = i22;
                        }
                        textStyle2 = textStyle4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(437246650, i7, i24, "androidx.compose.foundation.text2.BasicTextField2 (BasicTextField2.kt:334)");
                    }
                    Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                    WindowInfo windowInfo = (WindowInfo) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalWindowInfo());
                    final boolean zAreEqual = Intrinsics.areEqual(textFieldLineLimits3, TextFieldLineLimits.SingleLine.INSTANCE);
                    composerStartRestartGroup.startReplaceableGroup(-957633428);
                    if (mutableInteractionSource2 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue2;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Orientation orientation = !zAreEqual ? Orientation.Horizontal : Orientation.Vertical;
                    final boolean zBooleanValue = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, 0).getValue().booleanValue();
                    final boolean zIsWindowFocused = windowInfo.isWindowFocused();
                    composerStartRestartGroup.startReplaceableGroup(1618982084);
                    zChanged = composerStartRestartGroup.changed(textFieldState) | composerStartRestartGroup.changed(inputTransformation2) | composerStartRestartGroup.changed(codepointTransformation4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        if (codepointTransformation4 != null) {
                            codepointTransformation6 = SingleLineCodepointTransformation.INSTANCE;
                            if (!zAreEqual) {
                                codepointTransformation6 = null;
                            }
                        } else {
                            codepointTransformation6 = codepointTransformation4;
                        }
                        objRememberedValue = new TransformedTextFieldState(textFieldState, inputTransformation2, codepointTransformation6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    TransformedTextFieldState transformedTextFieldState2 = (TransformedTextFieldState) objRememberedValue;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    zChanged2 = composerStartRestartGroup.changed(transformedTextFieldState2);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        Object obj = objRememberedValue3;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            TextLayoutState textLayoutState = new TextLayoutState();
                            composerStartRestartGroup.updateRememberedValue(textLayoutState);
                            obj = textLayoutState;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        final TextLayoutState textLayoutState2 = (TextLayoutState) obj;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        boolean zChanged3 = composerStartRestartGroup.changed(transformedTextFieldState2);
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            boolean z11 = z7;
                            boolean z12 = z6;
                            objRememberedValue4 = new TextFieldSelectionState(transformedTextFieldState2, textLayoutState2, density2, z11, z12, zBooleanValue && zIsWindowFocused);
                            transformedTextFieldState = transformedTextFieldState2;
                            textLayoutState2 = textLayoutState2;
                            density = density2;
                            z7 = z11;
                            z6 = z12;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            density = density2;
                            transformedTextFieldState = transformedTextFieldState2;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        final TextFieldSelectionState textFieldSelectionState = (TextFieldSelectionState) objRememberedValue4;
                        final HapticFeedback hapticFeedback = (HapticFeedback) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalHapticFeedback());
                        final ClipboardManager clipboardManager = (ClipboardManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalClipboardManager());
                        final Density density3 = density;
                        final TextToolbar textToolbar = (TextToolbar) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextToolbar());
                        final boolean z13 = z7;
                        final boolean z14 = z6;
                        EffectsKt.SideEffect(new Function0<Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.BasicTextField2.3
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
                                textFieldSelectionState.update(hapticFeedback, clipboardManager, textToolbar, density3, z13, z14);
                            }
                        }, composerStartRestartGroup, 0);
                        EffectsKt.DisposableEffect(textFieldSelectionState, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.BasicTextField2.4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final DisposableEffectResult invoke(@NotNull DisposableEffectScope disposableEffectScope) {
                                final TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$4$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        textFieldSelectionState2.dispose();
                                    }
                                };
                            }
                        }, composerStartRestartGroup, i8);
                        final boolean z15 = z7;
                        final Orientation orientation2 = orientation;
                        Modifier modifierScrollable$default = ScrollableKt.scrollable$default(FocusableKt.focusable(modifier2.then(new TextFieldDecoratorModifier(transformedTextFieldState, textLayoutState2, textFieldSelectionState, inputTransformation2, z15, z6, keyboardOptions2, keyboardActions3, zAreEqual)), z15, mutableInteractionSource3), scrollStateRememberScrollState, orientation2, z15 && scrollStateRememberScrollState.getMaxValue() > 0 && textFieldSelectionState.getDraggingHandle() == null, ScrollableDefaults.INSTANCE.reverseDirection(layoutDirection, orientation, false), null, mutableInteractionSource3, 16, null);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composerStartRestartGroup, i6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierScrollable$default);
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
                        CodepointTransformation codepointTransformation8 = codepointTransformation4;
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        final TextFieldLineLimits textFieldLineLimits5 = textFieldLineLimits3;
                        (codepointTransformation5 == null ? DefaultTextFieldDecorator : codepointTransformation5).Decoration(ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1476233751, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$5$1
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

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@Nullable Composer composer3, int i30) {
                                int minHeightInLines;
                                int maxHeightInLines;
                                if ((i30 & 11) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1476233751, i30, -1, "androidx.compose.foundation.text2.BasicTextField2.<anonymous>.<anonymous> (BasicTextField2.kt:426)");
                                }
                                TextFieldLineLimits textFieldLineLimits6 = textFieldLineLimits5;
                                if (textFieldLineLimits6 instanceof TextFieldLineLimits.MultiLine) {
                                    minHeightInLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits6).getMinHeightInLines();
                                    maxHeightInLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits5).getMaxHeightInLines();
                                } else {
                                    minHeightInLines = 1;
                                    maxHeightInLines = 1;
                                }
                                Modifier modifierThen = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m591heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState2.m1131getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle2, minHeightInLines, maxHeightInLines), textStyle2)).then(new TextFieldCoreModifier(zBooleanValue && zIsWindowFocused, textLayoutState2, transformedTextFieldState, textFieldSelectionState, brush2, z15 && !z6, scrollStateRememberScrollState, orientation2));
                                TextLayoutState textLayoutState3 = textLayoutState2;
                                TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                TextStyle textStyle5 = textStyle2;
                                boolean z16 = zAreEqual;
                                Function2<Density, Function0<TextLayoutResult>, Unit> function25 = function22;
                                boolean z17 = z15;
                                boolean z18 = zBooleanValue;
                                boolean z19 = zIsWindowFocused;
                                TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                                boolean z20 = z6;
                                composer3.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer3, 48);
                                composer3.startReplaceableGroup(-1323940314);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierThen);
                                if (composer3.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor2);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer3);
                                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                                composer3.startReplaceableGroup(2058660585);
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                BoxKt.Box(new TextFieldTextLayoutModifier(textLayoutState3, transformedTextFieldState3, textStyle5, z16, function25), composer3, 0);
                                composer3.startReplaceableGroup(-39277302);
                                if (z17 && z18 && z19 && textFieldSelectionState2.isInTouchMode()) {
                                    BasicTextField2Kt.TextFieldSelectionHandles(textFieldSelectionState2, composer3, 8);
                                    if (!z20) {
                                        BasicTextField2Kt.TextFieldCursorHandle(textFieldSelectionState2, composer3, 8);
                                    }
                                }
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), composerStartRestartGroup, i5);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        r14 = codepointTransformation5;
                        keyboardActions4 = keyboardActions3;
                        composer2 = composerStartRestartGroup;
                        inputTransformation3 = inputTransformation2;
                        modifier3 = modifier2;
                        codepointTransformation7 = codepointTransformation8;
                        textFieldLineLimits4 = textFieldLineLimits5;
                        brush3 = brush2;
                        z8 = z15;
                        z9 = z6;
                        scrollState2 = scrollStateRememberScrollState;
                        function23 = function22;
                        keyboardOptions3 = keyboardOptions2;
                        textStyle3 = textStyle2;
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt.BasicTextField2.6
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

                        public final void invoke(@Nullable Composer composer3, int i30) {
                            BasicTextField2Kt.BasicTextField2(textFieldState, modifier3, z8, z9, inputTransformation3, textStyle3, keyboardOptions3, keyboardActions4, textFieldLineLimits4, function23, mutableInteractionSource2, brush3, codepointTransformation7, r14, scrollState2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                    return;
                }
                return;
            }
            i20 |= ConfigPackage.FRAME_SIZE_4;
            codepointTransformation2 = textFieldDecorator;
            if ((i2 & 57344) == 0) {
            }
            if ((1533916891 & i7) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i25 != 0) {
                    }
                    if (i26 != 0) {
                    }
                    if (i27 == 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 == 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i15 == 0) {
                    }
                    if (i16 == 0) {
                    }
                    if (i18 == 0) {
                    }
                    if (i19 == 0) {
                    }
                    if (i23 == 0) {
                    }
                    if ((16384 & i3) == 0) {
                    }
                    textStyle2 = textStyle4;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Density density22 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                    WindowInfo windowInfo2 = (WindowInfo) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalWindowInfo());
                    final boolean zAreEqual2 = Intrinsics.areEqual(textFieldLineLimits3, TextFieldLineLimits.SingleLine.INSTANCE);
                    composerStartRestartGroup.startReplaceableGroup(-957633428);
                    if (mutableInteractionSource2 != null) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (!zAreEqual2) {
                    }
                    final boolean zBooleanValue2 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, 0).getValue().booleanValue();
                    final boolean zIsWindowFocused2 = windowInfo2.isWindowFocused();
                    composerStartRestartGroup.startReplaceableGroup(1618982084);
                    zChanged = composerStartRestartGroup.changed(textFieldState) | composerStartRestartGroup.changed(inputTransformation2) | composerStartRestartGroup.changed(codepointTransformation4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        if (codepointTransformation4 != null) {
                        }
                        objRememberedValue = new TransformedTextFieldState(textFieldState, inputTransformation2, codepointTransformation6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        composerStartRestartGroup.endReplaceableGroup();
                        TransformedTextFieldState transformedTextFieldState22 = (TransformedTextFieldState) objRememberedValue;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        zChanged2 = composerStartRestartGroup.changed(transformedTextFieldState22);
                        Object objRememberedValue32 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i9 = i3 & 16;
        if (i9 == 0) {
        }
        i10 = i3 & 32;
        if (i10 == 0) {
        }
        i11 = i3 & 64;
        if (i11 == 0) {
        }
        i12 = i3 & 128;
        if (i12 == 0) {
        }
        i13 = i3 & 256;
        if (i13 == 0) {
        }
        i14 = i3 & 512;
        if (i14 == 0) {
        }
        i16 = i3 & 1024;
        if (i16 == 0) {
        }
        i18 = i3 & 2048;
        if (i18 == 0) {
        }
        int i282 = i17;
        i19 = i3 & 4096;
        if (i19 == 0) {
        }
        i21 = i3 & 8192;
        if (i21 != 0) {
        }
        codepointTransformation2 = textFieldDecorator;
        if ((i2 & 57344) == 0) {
        }
        if ((1533916891 & i7) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }
}
