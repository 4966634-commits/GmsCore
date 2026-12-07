package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteAllCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aî\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u000123\b\u0002\u0010\u001e\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0002\b ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b H\u0001¢\u0006\u0002\u0010$\u001a0\u0010%\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010&\u001a\u00020'2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0002\b H\u0003¢\u0006\u0002\u0010)\u001a\u001d\u0010*\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'2\u0006\u0010+\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\u0010.\u001a\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u000201H\u0002\u001a\u0010\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u000204H\u0000\u001a \u00105\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00106\u001a\u000207H\u0002\u001a0\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020:2\u0006\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00106\u001a\u000207H\u0002\u001a \u0010;\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0001H\u0002\u001a2\u0010?\u001a\u00020\u0003*\u00020@2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000f2\u0006\u00106\u001a\u000207H\u0080@¢\u0006\u0002\u0010D\u001a\u001c\u0010E\u001a\u00020\t*\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u0010&\u001a\u00020'H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006F²\u0006\n\u0010G\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"USE_WINDOW_FOCUS_ENABLED", "", "CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "maxLines", "", "minLines", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZIILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "CoreTextFieldRootBox", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", DataCollection.CONTENT, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionToolbarAndHandles", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "endInputSession", "state", "Landroidx/compose/foundation/text/TextFieldState;", "isWindowFocusedBehindFlag", "windowInfo", "Landroidx/compose/ui/platform/WindowInfo;", "notifyFocusedRect", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "startInputSession", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "bringSelectionEndIntoView", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "textLayoutResult", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewKeyEventToDeselectOnBack", "foundation_release", "writeable"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1195:1\n25#2:1196\n50#2:1216\n49#2:1217\n36#2:1224\n25#2:1231\n25#2:1238\n25#2:1252\n25#2:1263\n456#2,8:1287\n464#2,3:1301\n467#2,3:1307\n36#2:1313\n1116#3,6:1197\n1116#3,6:1210\n1116#3,6:1218\n1116#3,6:1225\n1116#3,6:1232\n1116#3,6:1239\n1116#3,3:1253\n1119#3,3:1259\n1116#3,6:1264\n1116#3,6:1314\n1116#3,6:1321\n74#4:1203\n74#4:1204\n74#4:1205\n74#4:1206\n74#4:1207\n74#4:1208\n74#4:1209\n74#4:1245\n74#4:1246\n74#4:1247\n74#4:1320\n487#5,4:1248\n491#5,2:1256\n495#5:1262\n487#6:1258\n68#7,6:1270\n74#7:1304\n78#7:1311\n78#8,11:1276\n91#8:1310\n3737#9,6:1295\n30#10,2:1305\n1#11:1312\n495#12,4:1327\n500#12:1336\n129#13,5:1331\n81#14:1337\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n*L\n215#1:1196\n236#1:1216\n236#1:1217\n249#1:1224\n278#1:1231\n281#1:1238\n293#1:1252\n294#1:1263\n748#1:1287,8\n748#1:1301,3\n748#1:1307,3\n1128#1:1313\n215#1:1197,6\n233#1:1210,6\n236#1:1218,6\n249#1:1225,6\n278#1:1232,6\n281#1:1239,6\n293#1:1253,3\n293#1:1259,3\n294#1:1264,6\n1128#1:1314,6\n1145#1:1321,6\n219#1:1203\n220#1:1204\n221#1:1205\n222#1:1206\n223#1:1207\n224#1:1208\n225#1:1209\n287#1:1245\n288#1:1246\n289#1:1247\n1129#1:1320\n293#1:1248,4\n293#1:1256,2\n293#1:1262\n293#1:1258\n748#1:1270,6\n748#1:1304\n748#1:1311\n748#1:1276,11\n748#1:1310\n748#1:1295,6\n749#1:1305,2\n1175#1:1327,4\n1175#1:1336\n1175#1:1331,5\n345#1:1337\n*E\n"})
/* loaded from: classes.dex */
public final class CoreTextFieldKt {
    public static final boolean USE_WINDOW_FOCUS_ENABLED = false;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2", f = "CoreTextField.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ImeOptions $imeOptions;
        final /* synthetic */ TextFieldSelectionManager $manager;
        final /* synthetic */ OffsetMapping $offsetMapping;
        final /* synthetic */ TextFieldState $state;
        final /* synthetic */ TextInputService $textInputService;
        final /* synthetic */ State<Boolean> $writeable$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TextFieldState textFieldState, State<Boolean> state, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, OffsetMapping offsetMapping, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$state = textFieldState;
            this.$writeable$delegate = state;
            this.$textInputService = textInputService;
            this.$manager = textFieldSelectionManager;
            this.$imeOptions = imeOptions;
            this.$offsetMapping = offsetMapping;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, this.$offsetMapping, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final State<Boolean> state = this.$writeable$delegate;
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            return Boolean.valueOf(CoreTextFieldKt.CoreTextField$lambda$8(state));
                        }
                    });
                    final TextFieldState textFieldState = this.$state;
                    final TextInputService textInputService = this.$textInputService;
                    final TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                    final ImeOptions imeOptions = this.$imeOptions;
                    final OffsetMapping offsetMapping = this.$offsetMapping;
                    FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.2.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        @Nullable
                        public final Object emit(boolean z, @NotNull Continuation<? super Unit> continuation) {
                            if (z && textFieldState.getHasFocus()) {
                                CoreTextFieldKt.startInputSession(textInputService, textFieldState, textFieldSelectionManager.getValue$foundation_release(), imeOptions, offsetMapping);
                            } else {
                                CoreTextFieldKt.endInputSession(textFieldState);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowSnapshotFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CoreTextFieldKt.endInputSession(this.$state);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                CoreTextFieldKt.endInputSession(this.$state);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1", f = "CoreTextField.kt", i = {}, l = {1134}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1, reason: invalid class name and case insensitive filesystem */
    public static final class C07941 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextFieldSelectionManager $manager;
        final /* synthetic */ TextDragObserver $observer;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1", f = "CoreTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PointerInputScope $$this$pointerInput;
            final /* synthetic */ TextFieldSelectionManager $manager;
            final /* synthetic */ TextDragObserver $observer;
            private /* synthetic */ Object L$0;
            int label;

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1$1", f = "CoreTextField.kt", i = {}, l = {1138}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C00461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PointerInputScope $$this$pointerInput;
                final /* synthetic */ TextDragObserver $observer;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00461(PointerInputScope pointerInputScope, TextDragObserver textDragObserver, Continuation<? super C00461> continuation) {
                    super(2, continuation);
                    this.$$this$pointerInput = pointerInputScope;
                    this.$observer = textDragObserver;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C00461(this.$$this$pointerInput, this.$observer, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PointerInputScope pointerInputScope = this.$$this$pointerInput;
                        TextDragObserver textDragObserver = this.$observer;
                        this.label = 1;
                        if (LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(pointerInputScope, textDragObserver, this) == coroutine_suspended) {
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

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C00461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1$2", f = "CoreTextField.kt", i = {}, l = {1141}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PointerInputScope $$this$pointerInput;
                final /* synthetic */ TextFieldSelectionManager $manager;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(PointerInputScope pointerInputScope, TextFieldSelectionManager textFieldSelectionManager, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$$this$pointerInput = pointerInputScope;
                    this.$manager = textFieldSelectionManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.$$this$pointerInput, this.$manager, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PointerInputScope pointerInputScope = this.$$this$pointerInput;
                        final TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                        Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.1.1.2.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                                m847invokek4lQ0M(offset.getPackedValue());
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                            public final void m847invokek4lQ0M(long j) {
                                textFieldSelectionManager.showSelectionToolbar$foundation_release();
                            }
                        };
                        this.label = 1;
                        if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, function1, this, 7, null) == coroutine_suspended) {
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

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00451(PointerInputScope pointerInputScope, TextDragObserver textDragObserver, TextFieldSelectionManager textFieldSelectionManager, Continuation<? super C00451> continuation) {
                super(2, continuation);
                this.$$this$pointerInput = pointerInputScope;
                this.$observer = textDragObserver;
                this.$manager = textFieldSelectionManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C00451 c00451 = new C00451(this.$$this$pointerInput, this.$observer, this.$manager, continuation);
                c00451.L$0 = obj;
                return c00451;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, coroutineStart, new C00461(this.$$this$pointerInput, this.$observer, null), 1, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, coroutineStart, new AnonymousClass2(this.$$this$pointerInput, this.$manager, null), 1, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((C00451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07941(TextDragObserver textDragObserver, TextFieldSelectionManager textFieldSelectionManager, Continuation<? super C07941> continuation) {
            super(2, continuation);
            this.$observer = textDragObserver;
            this.$manager = textFieldSelectionManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07941 c07941 = new C07941(this.$observer, this.$manager, continuation);
            c07941.L$0 = obj;
            return c07941;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull PointerInputScope pointerInputScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07941) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C00451 c00451 = new C00451((PointerInputScope) this.L$0, this.$observer, this.$manager, null);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(c00451, this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoreTextField(@NotNull final TextFieldValue textFieldValue, @NotNull final Function1<? super TextFieldValue, Unit> function1, @Nullable Modifier modifier, @Nullable TextStyle textStyle, @Nullable VisualTransformation visualTransformation, @Nullable Function1<? super TextLayoutResult, Unit> function12, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, boolean z, int i, int i2, @Nullable ImeOptions imeOptions, @Nullable KeyboardActions keyboardActions, boolean z2, boolean z3, @Nullable Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        TextStyle textStyle2;
        int i9;
        VisualTransformation visualTransformation2;
        int i10;
        Function1<? super TextLayoutResult, Unit> function13;
        int i11;
        MutableInteractionSource mutableInteractionSource2;
        int i12;
        final Brush solidColor;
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
        boolean z4;
        int i26;
        int i27;
        ImeOptions imeOptions2;
        KeyboardActions keyboardActions2;
        boolean z5;
        Modifier modifier3;
        int i28;
        final Function1<? super TextLayoutResult, Unit> function14;
        ImeOptions imeOptions3;
        MutableInteractionSource mutableInteractionSource3;
        boolean z6;
        Brush brush2;
        VisualTransformation visualTransformation3;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M845getLambda1$foundation_release;
        Brush brush3;
        Object objRememberedValue;
        Composer.Companion companion;
        final TextInputService textInputService;
        Density density;
        FontFamily.Resolver resolver;
        SoftwareKeyboardController softwareKeyboardController;
        final Orientation orientation;
        TextStyle textStyle3;
        boolean zChanged;
        Object objRememberedValue2;
        boolean zChanged2;
        Object objRememberedValue3;
        TextRange composition;
        ImeOptions imeOptions4;
        boolean z7;
        AnnotatedString text;
        RecomposeScope currentRecomposeScope;
        boolean zChanged3;
        Object objRememberedValue4;
        AnnotatedString annotatedString;
        TextStyle textStyle4;
        Density density2;
        FontFamily.Resolver resolver2;
        Object objRememberedValue5;
        boolean z8;
        Object objRememberedValue6;
        Object objRememberedValue7;
        Object objRememberedValue8;
        UndoManager undoManager;
        int i29;
        final TextInputService textInputService2;
        int i30;
        boolean z9;
        final int i31;
        final int i32;
        Composer composer2;
        final boolean z10;
        final Function1<? super TextLayoutResult, Unit> function15;
        final ImeOptions imeOptions5;
        final boolean z11;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z12;
        final KeyboardActions keyboardActions3;
        final Modifier modifier4;
        final VisualTransformation visualTransformation4;
        final TextStyle textStyle5;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-958708118);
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
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i3 & 7168) == 0) {
                        textStyle2 = textStyle;
                        i6 |= composerStartRestartGroup.changed(textStyle2) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                        visualTransformation2 = visualTransformation;
                    } else {
                        visualTransformation2 = visualTransformation;
                        if ((i3 & 57344) == 0) {
                            i6 |= composerStartRestartGroup.changed(visualTransformation2) ? 16384 : 8192;
                        }
                    }
                    i10 = i5 & 32;
                    if (i10 == 0) {
                        i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function13 = function12;
                    } else {
                        function13 = function12;
                        if ((i3 & 458752) == 0) {
                            i6 |= composerStartRestartGroup.changedInstance(function13) ? 131072 : 65536;
                        }
                    }
                    i11 = i5 & 64;
                    if (i11 == 0) {
                        i6 |= 1572864;
                        mutableInteractionSource2 = mutableInteractionSource;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if ((i3 & 3670016) == 0) {
                            i6 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 1048576 : 524288;
                        }
                    }
                    i12 = i5 & 128;
                    if (i12 == 0) {
                        i6 |= 12582912;
                        solidColor = brush;
                    } else {
                        solidColor = brush;
                        if ((i3 & 29360128) == 0) {
                            i6 |= composerStartRestartGroup.changed(solidColor) ? 8388608 : 4194304;
                        }
                    }
                    i13 = i5 & 256;
                    if (i13 == 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 234881024) == 0) {
                        i6 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                    }
                    i14 = i5 & 512;
                    if (i14 == 0) {
                        i6 |= 805306368;
                    } else {
                        if ((i3 & 1879048192) == 0) {
                            i15 = i14;
                            i6 |= composerStartRestartGroup.changed(i) ? 536870912 : 268435456;
                        }
                        i16 = i5 & 1024;
                        if (i16 != 0) {
                            i18 = i4 | 6;
                            i17 = i16;
                        } else if ((i4 & 14) == 0) {
                            i17 = i16;
                            i18 = i4 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
                        } else {
                            i17 = i16;
                            i18 = i4;
                        }
                        if ((i4 & 112) == 0) {
                            i18 |= ((i5 & 2048) == 0 && composerStartRestartGroup.changed(imeOptions)) ? 32 : 16;
                        }
                        int i33 = i18;
                        i19 = i5 & 4096;
                        if (i19 != 0) {
                            i20 = i33 | RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else {
                            int i34 = i33;
                            if ((i4 & 896) == 0) {
                                i34 |= composerStartRestartGroup.changed(keyboardActions) ? 256 : 128;
                            }
                            i20 = i34;
                        }
                        i21 = i5 & 8192;
                        if (i21 != 0) {
                            i22 = i20 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i35 = i20;
                            if ((i4 & 7168) == 0) {
                                i22 = i35 | (composerStartRestartGroup.changed(z2) ? 2048 : 1024);
                            } else {
                                i22 = i35;
                            }
                        }
                        i23 = i5 & 16384;
                        if (i23 == 0) {
                            if ((i4 & 57344) == 0) {
                                i24 = i22 | (composerStartRestartGroup.changed(z3) ? 16384 : 8192);
                            }
                            i25 = i5 & 32768;
                            if (i25 == 0) {
                                i24 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            } else if ((i4 & 458752) == 0) {
                                i24 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                            }
                            if ((i6 & 1533916891) != 306783378 && (i24 & 374491) == 74898 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                z12 = z;
                                imeOptions5 = imeOptions;
                                z11 = z2;
                                function32 = function3;
                                composer2 = composerStartRestartGroup;
                                textStyle5 = textStyle2;
                                visualTransformation4 = visualTransformation2;
                                function15 = function13;
                                mutableInteractionSource4 = mutableInteractionSource2;
                                modifier4 = modifier2;
                                i32 = i;
                                i31 = i2;
                                keyboardActions3 = keyboardActions;
                                z10 = z3;
                            } else {
                                composerStartRestartGroup.startDefaults();
                                if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i7 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    TextStyle textStyle6 = i8 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
                                    VisualTransformation none = i9 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                                    Function1<? super TextLayoutResult, Unit> function16 = i10 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1
                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                            invoke2(textLayoutResult);
                                            return Unit.INSTANCE;
                                        }
                                    } : function13;
                                    if (i11 != 0) {
                                        mutableInteractionSource2 = null;
                                    }
                                    if (i12 != 0) {
                                        solidColor = new SolidColor(Color.INSTANCE.m2095getUnspecified0d7_KjU(), null);
                                    }
                                    z4 = i13 == 0 ? true : z;
                                    i26 = i15 == 0 ? Integer.MAX_VALUE : i;
                                    i27 = i17 == 0 ? 1 : i2;
                                    if ((i5 & 2048) == 0) {
                                        imeOptions2 = ImeOptions.INSTANCE.getDefault();
                                        i24 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                    } else {
                                        imeOptions2 = imeOptions;
                                    }
                                    keyboardActions2 = i19 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                    boolean z13 = i21 == 0 ? true : z2;
                                    z5 = i23 == 0 ? false : z3;
                                    if (i25 == 0) {
                                        function3M845getLambda1$foundation_release = ComposableSingletons$CoreTextFieldKt.INSTANCE.m845getLambda1$foundation_release();
                                        VisualTransformation visualTransformation5 = none;
                                        textStyle2 = textStyle6;
                                        modifier3 = modifier2;
                                        i28 = i24;
                                        function14 = function16;
                                        imeOptions3 = imeOptions2;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        z6 = z13;
                                        brush2 = solidColor;
                                        visualTransformation3 = visualTransformation5;
                                    } else {
                                        VisualTransformation visualTransformation6 = none;
                                        textStyle2 = textStyle6;
                                        modifier3 = modifier2;
                                        i28 = i24;
                                        function14 = function16;
                                        imeOptions3 = imeOptions2;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        z6 = z13;
                                        brush2 = solidColor;
                                        visualTransformation3 = visualTransformation6;
                                        function3M845getLambda1$foundation_release = function3;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i5 & 2048) != 0) {
                                        i24 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                    }
                                    i26 = i;
                                    i27 = i2;
                                    keyboardActions2 = keyboardActions;
                                    z5 = z3;
                                    function3M845getLambda1$foundation_release = function3;
                                    brush2 = solidColor;
                                    visualTransformation3 = visualTransformation2;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    modifier3 = modifier2;
                                    i28 = i24;
                                    imeOptions3 = imeOptions;
                                    z6 = z2;
                                    function14 = function13;
                                    z4 = z;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    brush3 = brush2;
                                } else {
                                    brush3 = brush2;
                                    ComposerKt.traceEventStart(-958708118, i6, i28, "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:213)");
                                }
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                companion = Composer.INSTANCE;
                                if (objRememberedValue == companion.getEmpty()) {
                                    objRememberedValue = new FocusRequester();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
                                textInputService = (TextInputService) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextInputService());
                                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                resolver = (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                                long selectionBackgroundColor = ((SelectionColors) composerStartRestartGroup.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).getSelectionBackgroundColor();
                                FocusManager focusManager = (FocusManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFocusManager());
                                final WindowInfo windowInfo = (WindowInfo) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalWindowInfo());
                                softwareKeyboardController = (SoftwareKeyboardController) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
                                orientation = (i26 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
                                Object[] objArr = {orientation};
                                Saver<TextFieldScrollerPosition, Object> saver = TextFieldScrollerPosition.INSTANCE.getSaver();
                                textStyle3 = textStyle2;
                                composerStartRestartGroup.startReplaceableGroup(-272912543);
                                zChanged = composerStartRestartGroup.changed(orientation);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue2 == companion.getEmpty()) {
                                    objRememberedValue2 = new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        @NotNull
                                        public final TextFieldScrollerPosition invoke() {
                                            return new TextFieldScrollerPosition(orientation, 0.0f, 2, null);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) RememberSaveableKt.m1676rememberSaveable(objArr, (Saver) saver, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 72, 4);
                                composerStartRestartGroup.startReplaceableGroup(511388516);
                                zChanged2 = composerStartRestartGroup.changed(textFieldValue) | composerStartRestartGroup.changed(visualTransformation3);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                                    TransformedText transformedTextFilterWithValidation = ValidatingOffsetMappingKt.filterWithValidation(visualTransformation3, textFieldValue.getText());
                                    composition = textFieldValue.getComposition();
                                    imeOptions4 = imeOptions3;
                                    if (composition == null) {
                                        z7 = z4;
                                        objRememberedValue3 = TextFieldDelegate.INSTANCE.m901applyCompositionDecoration72CqOWE(composition.getPackedValue(), transformedTextFilterWithValidation);
                                        if (objRememberedValue3 == null) {
                                        }
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    } else {
                                        z7 = z4;
                                    }
                                    objRememberedValue3 = transformedTextFilterWithValidation;
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                } else {
                                    imeOptions4 = imeOptions3;
                                    z7 = z4;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final TransformedText transformedText = (TransformedText) objRememberedValue3;
                                text = transformedText.getText();
                                OffsetMapping offsetMapping = transformedText.getOffsetMapping();
                                currentRecomposeScope = ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                zChanged3 = composerStartRestartGroup.changed(softwareKeyboardController);
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3 || objRememberedValue4 == companion.getEmpty()) {
                                    annotatedString = text;
                                    textStyle4 = textStyle3;
                                    density2 = density;
                                    resolver2 = resolver;
                                    objRememberedValue4 = new TextFieldState(new TextDelegate(text, textStyle3, 0, 0, z7, 0, density, resolver, null, 300, null), currentRecomposeScope, softwareKeyboardController);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                } else {
                                    annotatedString = text;
                                    density2 = density;
                                    resolver2 = resolver;
                                    textStyle4 = textStyle3;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final TextFieldState textFieldState = (TextFieldState) objRememberedValue4;
                                boolean z14 = z7;
                                KeyboardActions keyboardActions4 = keyboardActions2;
                                textFieldState.m924updatefnh65Uc(textFieldValue.getText(), annotatedString, textStyle4, z14, density2, resolver2, function1, keyboardActions4, focusManager, selectionBackgroundColor);
                                textFieldState.getProcessor().reset(textFieldValue, textFieldState.getInputSession());
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue5 != companion.getEmpty()) {
                                    z8 = z6;
                                    objRememberedValue5 = new UndoManager(0, 1, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                } else {
                                    z8 = z6;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                UndoManager undoManager2 = (UndoManager) objRememberedValue5;
                                UndoManager.snapshotIfNeeded$default(undoManager2, textFieldValue, 0L, 2, null);
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue6 == companion.getEmpty()) {
                                    objRememberedValue6 = new TextFieldSelectionManager(undoManager2);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) objRememberedValue6;
                                textFieldSelectionManager.setOffsetMapping$foundation_release(offsetMapping);
                                textFieldSelectionManager.setVisualTransformation$foundation_release(visualTransformation3);
                                textFieldSelectionManager.setOnValueChange$foundation_release(textFieldState.getOnValueChange());
                                textFieldSelectionManager.setState$foundation_release(textFieldState);
                                textFieldSelectionManager.setValue$foundation_release(textFieldValue);
                                textFieldSelectionManager.setClipboardManager$foundation_release((ClipboardManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalClipboardManager()));
                                textFieldSelectionManager.setTextToolbar((TextToolbar) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextToolbar()));
                                textFieldSelectionManager.setHapticFeedBack((HapticFeedback) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalHapticFeedback()));
                                textFieldSelectionManager.setFocusRequester(focusRequester);
                                textFieldSelectionManager.setEditable(!z5);
                                composerStartRestartGroup.startReplaceableGroup(773894976);
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue7 == companion.getEmpty()) {
                                    objRememberedValue7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue8 == companion.getEmpty()) {
                                    objRememberedValue8 = BringIntoViewRequesterKt.BringIntoViewRequester();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue8;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                final boolean z15 = z8;
                                final OffsetMapping offsetMapping2 = offsetMapping;
                                final boolean z16 = z5;
                                final ImeOptions imeOptions6 = imeOptions4;
                                Modifier modifierTextFieldFocusModifier = TextFieldGestureModifiersKt.textFieldFocusModifier(companion2, z15, focusRequester, mutableInteractionSource3, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                        invoke2(focusState);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull FocusState focusState) {
                                        TextLayoutResultProxy layoutResult;
                                        if (textFieldState.getHasFocus() == focusState.isFocused()) {
                                            return;
                                        }
                                        textFieldState.setHasFocus(focusState.isFocused());
                                        if (textInputService != null) {
                                            if (textFieldState.getHasFocus() && z15 && !z16) {
                                                CoreTextFieldKt.startInputSession(textInputService, textFieldState, textFieldValue, imeOptions6, offsetMapping2);
                                            } else {
                                                CoreTextFieldKt.endInputSession(textFieldState);
                                            }
                                            if (focusState.isFocused() && (layoutResult = textFieldState.getLayoutResult()) != null) {
                                                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(bringIntoViewRequester, textFieldValue, textFieldState, layoutResult, offsetMapping2, null), 3, null);
                                            }
                                        }
                                        if (focusState.isFocused()) {
                                            return;
                                        }
                                        TextFieldSelectionManager.m1046deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
                                    }
                                });
                                composerStartRestartGroup.startReplaceableGroup(-55007276);
                                if (textInputService == null) {
                                    undoManager = undoManager2;
                                    State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z15 && !z5), composerStartRestartGroup, 0);
                                    Unit unit = Unit.INSTANCE;
                                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(textFieldState, stateRememberUpdatedState, textInputService, textFieldSelectionManager, imeOptions4, offsetMapping2, null);
                                    textInputService2 = textInputService;
                                    offsetMapping2 = offsetMapping2;
                                    i29 = i27;
                                    i30 = i28;
                                    EffectsKt.LaunchedEffect(unit, anonymousClass2, composerStartRestartGroup, 70);
                                } else {
                                    undoManager = undoManager2;
                                    i29 = i27;
                                    textInputService2 = textInputService;
                                    i30 = i28;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final OffsetMapping offsetMapping3 = offsetMapping2;
                                final boolean z17 = z5;
                                MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                                Modifier modifierPointerHoverIcon$default = PointerIconKt.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(SelectionGesturesKt.updateSelectionTouchMode(companion2, new Function1<Boolean, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                        invoke(bool.booleanValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(boolean z18) {
                                        textFieldState.setInTouchMode(z18);
                                    }
                                }), mutableInteractionSource3, z15, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                                        m846invokek4lQ0M(offset.getPackedValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                                    public final void m846invokek4lQ0M(long j) {
                                        CoreTextFieldKt.tapToFocus(textFieldState, focusRequester, !z17);
                                        if (textFieldState.getHasFocus()) {
                                            if (textFieldState.getHandleState() == HandleState.Selection) {
                                                textFieldSelectionManager.m1050deselect_kEHs6E$foundation_release(Offset.m1807boximpl(j));
                                                return;
                                            }
                                            TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                                            if (layoutResult != null) {
                                                TextFieldState textFieldState2 = textFieldState;
                                                TextFieldDelegate.INSTANCE.m903setCursorOffsetULxng0E$foundation_release(j, layoutResult, textFieldState2.getProcessor(), offsetMapping3, textFieldState2.getOnValueChange());
                                                if (textFieldState2.getTextDelegate().getText().length() > 0) {
                                                    textFieldState2.setHandleState(HandleState.Cursor);
                                                }
                                            }
                                        }
                                    }
                                }), textFieldSelectionManager.getMouseSelectionObserver(), textFieldSelectionManager.getTouchSelectionObserver()), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                                final Modifier modifierDrawBehind = DrawModifierKt.drawBehind(companion2, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                                        invoke2(drawScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull DrawScope drawScope) {
                                        TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                                        if (layoutResult != null) {
                                            TextFieldValue textFieldValue2 = textFieldValue;
                                            OffsetMapping offsetMapping4 = offsetMapping3;
                                            TextFieldState textFieldState2 = textFieldState;
                                            TextFieldDelegate.INSTANCE.draw$foundation_release(drawScope.getDrawContext().getCanvas(), textFieldValue2, offsetMapping4, layoutResult.getValue(), textFieldState2.getSelectionPaint());
                                        }
                                    }
                                });
                                final Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                        invoke2(layoutCoordinates);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull LayoutCoordinates layoutCoordinates) {
                                        textFieldState.setLayoutCoordinates(layoutCoordinates);
                                        TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                                        if (layoutResult != null) {
                                            layoutResult.setInnerTextFieldCoordinates(layoutCoordinates);
                                        }
                                        if (z15) {
                                            if (textFieldState.getHandleState() == HandleState.Selection) {
                                                if (textFieldState.getShowFloatingToolbar() && CoreTextFieldKt.isWindowFocusedBehindFlag(windowInfo)) {
                                                    textFieldSelectionManager.showSelectionToolbar$foundation_release();
                                                } else {
                                                    textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                                }
                                                textFieldState.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
                                                textFieldState.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false));
                                                textFieldState.setShowCursorHandle(TextRange.m3865getCollapsedimpl(textFieldValue.getSelection()));
                                            } else if (textFieldState.getHandleState() == HandleState.Cursor) {
                                                textFieldState.setShowCursorHandle(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
                                            }
                                            CoreTextFieldKt.notifyFocusedRect(textFieldState, textFieldValue, offsetMapping3);
                                            TextLayoutResultProxy layoutResult2 = textFieldState.getLayoutResult();
                                            if (layoutResult2 != null) {
                                                TextFieldState textFieldState2 = textFieldState;
                                                TextFieldValue textFieldValue2 = textFieldValue;
                                                OffsetMapping offsetMapping4 = offsetMapping3;
                                                TextInputSession inputSession = textFieldState2.getInputSession();
                                                if (inputSession == null || !textFieldState2.getHasFocus()) {
                                                    return;
                                                }
                                                TextFieldDelegate.INSTANCE.updateTextLayoutResult$foundation_release(inputSession, textFieldValue2, offsetMapping4, layoutResult2);
                                            }
                                        }
                                    }
                                });
                                final boolean z18 = visualTransformation3 instanceof PasswordVisualTransformation;
                                final boolean z19 = z5;
                                final ImeOptions imeOptions7 = imeOptions4;
                                Modifier modifierSemantics = SemanticsModifierKt.semantics(companion2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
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
                                    public final void invoke2(@NotNull final SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setEditableText(semanticsPropertyReceiver, transformedText.getText());
                                        SemanticsPropertiesKt.m3716setTextSelectionRangeFDrldGo(semanticsPropertyReceiver, textFieldValue.getSelection());
                                        if (!z15) {
                                            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
                                        }
                                        if (z18) {
                                            SemanticsPropertiesKt.password(semanticsPropertyReceiver);
                                        }
                                        final TextFieldState textFieldState2 = textFieldState;
                                        SemanticsPropertiesKt.getTextLayoutResult$default(semanticsPropertyReceiver, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            @NotNull
                                            public final Boolean invoke(@NotNull List<TextLayoutResult> list) {
                                                boolean z20;
                                                if (textFieldState2.getLayoutResult() != null) {
                                                    TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                                    Intrinsics.checkNotNull(layoutResult);
                                                    list.add(layoutResult.getValue());
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                return Boolean.valueOf(z20);
                                            }
                                        }, 1, null);
                                        final boolean z20 = z19;
                                        final boolean z21 = z15;
                                        final TextFieldState textFieldState3 = textFieldState;
                                        SemanticsPropertiesKt.setText$default(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            @NotNull
                                            public final Boolean invoke(@NotNull AnnotatedString annotatedString2) {
                                                Unit unit2;
                                                if (z20 || !z21) {
                                                    return Boolean.FALSE;
                                                }
                                                TextInputSession inputSession = textFieldState3.getInputSession();
                                                if (inputSession != null) {
                                                    TextFieldState textFieldState4 = textFieldState3;
                                                    TextFieldDelegate.INSTANCE.onEditCommand$foundation_release(CollectionsKt.listOf((Object[]) new EditCommand[]{new DeleteAllCommand(), new CommitTextCommand(annotatedString2, 1)}), textFieldState4.getProcessor(), textFieldState4.getOnValueChange(), inputSession);
                                                    unit2 = Unit.INSTANCE;
                                                } else {
                                                    unit2 = null;
                                                }
                                                if (unit2 == null) {
                                                    textFieldState3.getOnValueChange().invoke(new TextFieldValue(annotatedString2.getText(), TextRangeKt.TextRange(annotatedString2.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                        final boolean z22 = z19;
                                        final boolean z23 = z15;
                                        final TextFieldState textFieldState4 = textFieldState;
                                        final TextFieldValue textFieldValue2 = textFieldValue;
                                        SemanticsPropertiesKt.insertTextAtCursor$default(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            @NotNull
                                            public final Boolean invoke(@NotNull AnnotatedString annotatedString2) {
                                                Unit unit2;
                                                if (z22 || !z23) {
                                                    return Boolean.FALSE;
                                                }
                                                TextInputSession inputSession = textFieldState4.getInputSession();
                                                if (inputSession != null) {
                                                    TextFieldState textFieldState5 = textFieldState4;
                                                    TextFieldDelegate.INSTANCE.onEditCommand$foundation_release(CollectionsKt.listOf((Object[]) new EditCommand[]{new FinishComposingTextCommand(), new CommitTextCommand(annotatedString2, 1)}), textFieldState5.getProcessor(), textFieldState5.getOnValueChange(), inputSession);
                                                    unit2 = Unit.INSTANCE;
                                                } else {
                                                    unit2 = null;
                                                }
                                                if (unit2 == null) {
                                                    TextFieldValue textFieldValue3 = textFieldValue2;
                                                    textFieldState4.getOnValueChange().invoke(new TextFieldValue(StringsKt.replaceRange((CharSequence) textFieldValue3.getText(), TextRange.m3871getStartimpl(textFieldValue3.getSelection()), TextRange.m3866getEndimpl(textFieldValue3.getSelection()), (CharSequence) annotatedString2).toString(), TextRangeKt.TextRange(TextRange.m3871getStartimpl(textFieldValue3.getSelection()) + annotatedString2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                        final OffsetMapping offsetMapping4 = offsetMapping3;
                                        final boolean z24 = z15;
                                        final TextFieldValue textFieldValue3 = textFieldValue;
                                        final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                        final TextFieldState textFieldState5 = textFieldState;
                                        SemanticsPropertiesKt.setSelection$default(semanticsPropertyReceiver, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                                return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                                            }

                                            @NotNull
                                            public final Boolean invoke(int i36, int i37, boolean z25) {
                                                if (!z25) {
                                                    i36 = offsetMapping4.transformedToOriginal(i36);
                                                }
                                                if (!z25) {
                                                    i37 = offsetMapping4.transformedToOriginal(i37);
                                                }
                                                boolean z26 = false;
                                                if (z24 && (i36 != TextRange.m3871getStartimpl(textFieldValue3.getSelection()) || i37 != TextRange.m3866getEndimpl(textFieldValue3.getSelection()))) {
                                                    if (RangesKt.coerceAtMost(i36, i37) < 0 || RangesKt.coerceAtLeast(i36, i37) > textFieldValue3.getText().length()) {
                                                        textFieldSelectionManager2.exitSelectionMode$foundation_release();
                                                    } else {
                                                        if (z25 || i36 == i37) {
                                                            textFieldSelectionManager2.exitSelectionMode$foundation_release();
                                                        } else {
                                                            TextFieldSelectionManager.enterSelectionMode$foundation_release$default(textFieldSelectionManager2, false, 1, null);
                                                        }
                                                        textFieldState5.getOnValueChange().invoke(new TextFieldValue(textFieldValue3.getText(), TextRangeKt.TextRange(i36, i37), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                        z26 = true;
                                                    }
                                                }
                                                return Boolean.valueOf(z26);
                                            }
                                        }, 1, null);
                                        int imeAction = imeOptions7.getImeAction();
                                        final TextFieldState textFieldState6 = textFieldState;
                                        final ImeOptions imeOptions8 = imeOptions7;
                                        SemanticsPropertiesKt.m3712onImeAction9UiTYpY$default(semanticsPropertyReceiver, imeAction, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final Boolean invoke() {
                                                textFieldState6.getOnImeActionPerformed().invoke(ImeAction.m4032boximpl(imeOptions8.getImeAction()));
                                                return Boolean.TRUE;
                                            }
                                        }, 2, null);
                                        final TextFieldState textFieldState7 = textFieldState;
                                        final FocusRequester focusRequester2 = focusRequester;
                                        final boolean z25 = z19;
                                        SemanticsPropertiesKt.onClick$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final Boolean invoke() {
                                                CoreTextFieldKt.tapToFocus(textFieldState7, focusRequester2, !z25);
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                        final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager;
                                        SemanticsPropertiesKt.onLongClick$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final Boolean invoke() {
                                                TextFieldSelectionManager.enterSelectionMode$foundation_release$default(textFieldSelectionManager3, false, 1, null);
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                        if (!TextRange.m3865getCollapsedimpl(textFieldValue.getSelection()) && !z18) {
                                            final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager;
                                            SemanticsPropertiesKt.copyText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                                                {
                                                    super(0);
                                                }

                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                @NotNull
                                                public final Boolean invoke() {
                                                    TextFieldSelectionManager.copy$foundation_release$default(textFieldSelectionManager4, false, 1, null);
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                            if (z15 && !z19) {
                                                final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager;
                                                SemanticsPropertiesKt.cutText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.9
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        textFieldSelectionManager5.cut$foundation_release();
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                        if (!z15 || z19) {
                                            return;
                                        }
                                        final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager;
                                        SemanticsPropertiesKt.pasteText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.10
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final Boolean invoke() {
                                                textFieldSelectionManager6.paste$foundation_release();
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                });
                                Brush brush4 = brush3;
                                final Modifier modifierCursor = TextFieldCursorKt.cursor(companion2, textFieldState, textFieldValue, offsetMapping3, brush4, (z15 || z5 || !isWindowFocusedBehindFlag(windowInfo)) ? false : true);
                                final VisualTransformation visualTransformation7 = visualTransformation3;
                                EffectsKt.DisposableEffect(textFieldSelectionManager, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.3
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final DisposableEffectResult invoke(@NotNull DisposableEffectScope disposableEffectScope) {
                                        final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                                            @Override // androidx.compose.runtime.DisposableEffectResult
                                            public void dispose() {
                                                textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                            }
                                        };
                                    }
                                }, composerStartRestartGroup, 8);
                                EffectsKt.DisposableEffect(imeOptions7, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final DisposableEffectResult invoke(@NotNull DisposableEffectScope disposableEffectScope) {
                                        if (textInputService2 != null && textFieldState.getHasFocus()) {
                                            TextFieldState textFieldState2 = textFieldState;
                                            textFieldState2.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(textInputService2, textFieldValue, textFieldState2.getProcessor(), imeOptions7, textFieldState.getOnValueChange(), textFieldState.getOnImeActionPerformed()));
                                        }
                                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$invoke$$inlined$onDispose$1
                                            @Override // androidx.compose.runtime.DisposableEffectResult
                                            public void dispose() {
                                            }
                                        };
                                    }
                                }, composerStartRestartGroup, (i30 >> 3) & 14);
                                Modifier modifierTextFieldMagnifier = companion2;
                                Modifier modifierOnGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(previewKeyEventToDeselectOnBack(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(modifier3.then(modifierTextFieldFocusModifier), textFieldState, focusManager), textFieldState, textFieldSelectionManager).then(TextFieldKeyInputKt.m910textFieldKeyInput2WJ9YEU(companion2, textFieldState, textFieldSelectionManager, textFieldValue, textFieldState.getOnValueChange(), !z5, i26 != 1, offsetMapping3, undoManager, imeOptions7.getImeAction())), textFieldScrollerPosition, mutableInteractionSource5, z15).then(modifierPointerHoverIcon$default).then(modifierSemantics), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                        invoke2(layoutCoordinates);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull LayoutCoordinates layoutCoordinates) {
                                        TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                                        if (layoutResult == null) {
                                            return;
                                        }
                                        layoutResult.setDecorationBoxCoordinates(layoutCoordinates);
                                    }
                                });
                                z9 = !z15 && textFieldState.getHasFocus() && textFieldState.isInTouchMode() && isWindowFocusedBehindFlag(windowInfo);
                                if (z9) {
                                    modifierTextFieldMagnifier = TextFieldSelectionManager_androidKt.textFieldMagnifier(modifierTextFieldMagnifier, textFieldSelectionManager);
                                }
                                Modifier modifier5 = modifier3;
                                final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33 = function3M845getLambda1$foundation_release;
                                final boolean z20 = z5;
                                final TextStyle textStyle7 = textStyle4;
                                final Density density3 = density2;
                                final boolean z21 = z9;
                                final int i36 = i26;
                                final Modifier modifier6 = modifierTextFieldMagnifier;
                                final int i37 = i29;
                                CoreTextFieldRootBox(modifierOnGloballyPositioned2, textFieldSelectionManager, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -374338080, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5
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
                                    public final void invoke(@Nullable Composer composer3, int i38) {
                                        if ((i38 & 11) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-374338080, i38, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:642)");
                                        }
                                        Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function34 = function33;
                                        final TextFieldState textFieldState2 = textFieldState;
                                        final TextStyle textStyle8 = textStyle7;
                                        final int i39 = i37;
                                        final int i40 = i36;
                                        final TextFieldScrollerPosition textFieldScrollerPosition2 = textFieldScrollerPosition;
                                        final TextFieldValue textFieldValue2 = textFieldValue;
                                        final VisualTransformation visualTransformation8 = visualTransformation7;
                                        final Modifier modifier7 = modifierCursor;
                                        final Modifier modifier8 = modifierDrawBehind;
                                        final Modifier modifier9 = modifierOnGloballyPositioned;
                                        final Modifier modifier10 = modifier6;
                                        final BringIntoViewRequester bringIntoViewRequester2 = bringIntoViewRequester;
                                        final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                        final boolean z22 = z21;
                                        final boolean z23 = z20;
                                        final Function1<TextLayoutResult, Unit> function17 = function14;
                                        final OffsetMapping offsetMapping4 = offsetMapping3;
                                        final Density density4 = density3;
                                        function34.invoke(ComposableLambdaKt.composableLambda(composer3, 2032502107, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1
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
                                            public final void invoke(@Nullable Composer composer4, int i41) {
                                                if ((i41 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(2032502107, i41, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:645)");
                                                }
                                                Modifier modifierHeightInLines = HeightInLinesModifierKt.heightInLines(SizeKt.m591heightInVpY3zN4$default(Modifier.INSTANCE, textFieldState2.m922getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle8, i39, i40);
                                                TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition2;
                                                TextFieldValue textFieldValue3 = textFieldValue2;
                                                VisualTransformation visualTransformation9 = visualTransformation8;
                                                final TextFieldState textFieldState3 = textFieldState2;
                                                Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(modifierHeightInLines, textFieldScrollerPosition3, textFieldValue3, visualTransformation9, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @Nullable
                                                    public final TextLayoutResultProxy invoke() {
                                                        return textFieldState3.getLayoutResult();
                                                    }
                                                }).then(modifier7).then(modifier8), textStyle8).then(modifier9).then(modifier10), bringIntoViewRequester2);
                                                final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager2;
                                                final TextFieldState textFieldState4 = textFieldState2;
                                                final boolean z24 = z22;
                                                final boolean z25 = z23;
                                                final Function1<TextLayoutResult, Unit> function18 = function17;
                                                final TextFieldValue textFieldValue4 = textFieldValue2;
                                                final OffsetMapping offsetMapping5 = offsetMapping4;
                                                final Density density5 = density4;
                                                final int i42 = i40;
                                                SimpleLayoutKt.SimpleLayout(modifierBringIntoViewRequester, ComposableLambdaKt.composableLambda(composer4, -363167407, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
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

                                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                    @Composable
                                                    public final void invoke(@Nullable Composer composer5, int i43) {
                                                        if ((i43 & 11) == 2 && composer5.getSkipping()) {
                                                            composer5.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-363167407, i43, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:668)");
                                                        }
                                                        final TextFieldState textFieldState5 = textFieldState4;
                                                        final Function1<TextLayoutResult, Unit> function19 = function18;
                                                        final TextFieldValue textFieldValue5 = textFieldValue4;
                                                        final OffsetMapping offsetMapping6 = offsetMapping5;
                                                        final Density density6 = density5;
                                                        final int i44 = i42;
                                                        MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                                            public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> list, int i45) {
                                                                textFieldState5.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                return textFieldState5.getTextDelegate().getMaxIntrinsicWidth();
                                                            }

                                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                                            @NotNull
                                                            /* renamed from: measure-3p2s80s */
                                                            public MeasureResult mo31measure3p2s80s(@NotNull MeasureScope measureScope, @NotNull List<? extends Measurable> list, long j) {
                                                                Snapshot.Companion companion3 = Snapshot.INSTANCE;
                                                                TextFieldState textFieldState6 = textFieldState5;
                                                                Snapshot snapshotCreateNonObservableSnapshot = companion3.createNonObservableSnapshot();
                                                                try {
                                                                    Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                                                                    try {
                                                                        TextLayoutResultProxy layoutResult = textFieldState6.getLayoutResult();
                                                                        TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
                                                                        snapshotCreateNonObservableSnapshot.dispose();
                                                                        Triple<Integer, Integer, TextLayoutResult> tripleM902layout_EkL_Y$foundation_release = TextFieldDelegate.INSTANCE.m902layout_EkL_Y$foundation_release(textFieldState5.getTextDelegate(), j, measureScope.getLayoutDirection(), value);
                                                                        int iIntValue = tripleM902layout_EkL_Y$foundation_release.component1().intValue();
                                                                        int iIntValue2 = tripleM902layout_EkL_Y$foundation_release.component2().intValue();
                                                                        TextLayoutResult textLayoutResultComponent3 = tripleM902layout_EkL_Y$foundation_release.component3();
                                                                        if (!Intrinsics.areEqual(value, textLayoutResultComponent3)) {
                                                                            textFieldState5.setLayoutResult(new TextLayoutResultProxy(textLayoutResultComponent3));
                                                                            function19.invoke(textLayoutResultComponent3);
                                                                            CoreTextFieldKt.notifyFocusedRect(textFieldState5, textFieldValue5, offsetMapping6);
                                                                        }
                                                                        textFieldState5.m923setMinHeightForSingleLineField0680j_4(density6.mo302toDpu2uoSUM(i44 == 1 ? TextDelegateKt.ceilToIntPx(textLayoutResultComponent3.getLineBottom(0)) : 0));
                                                                        return measureScope.layout(iIntValue, iIntValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(textLayoutResultComponent3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(textLayoutResultComponent3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2$measure$2
                                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                            public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                                                invoke2(placementScope);
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        });
                                                                    } finally {
                                                                        snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                                                                    }
                                                                } catch (Throwable th) {
                                                                    snapshotCreateNonObservableSnapshot.dispose();
                                                                    throw th;
                                                                }
                                                            }
                                                        };
                                                        composer5.startReplaceableGroup(-1323940314);
                                                        Modifier.Companion companion3 = Modifier.INSTANCE;
                                                        boolean z26 = false;
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
                                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor = companion4.getConstructor();
                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion3);
                                                        if (composer5.getApplier() == null) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer5.startReusableNode();
                                                        if (composer5.getInserting()) {
                                                            composer5.createNode(constructor);
                                                        } else {
                                                            composer5.useNode();
                                                        }
                                                        Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer5);
                                                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion4.getSetMeasurePolicy());
                                                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                                                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer5)), composer5, 0);
                                                        composer5.startReplaceableGroup(2058660585);
                                                        composer5.endReplaceableGroup();
                                                        composer5.endNode();
                                                        composer5.endReplaceableGroup();
                                                        TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager3;
                                                        if (textFieldState4.getHandleState() != HandleState.None && textFieldState4.getLayoutCoordinates() != null) {
                                                            LayoutCoordinates layoutCoordinates = textFieldState4.getLayoutCoordinates();
                                                            Intrinsics.checkNotNull(layoutCoordinates);
                                                            if (layoutCoordinates.isAttached() && z24) {
                                                                z26 = true;
                                                            }
                                                        }
                                                        CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager4, z26, composer5, 8);
                                                        if (textFieldState4.getHandleState() == HandleState.Cursor && !z25 && z24) {
                                                            CoreTextFieldKt.TextFieldCursorHandle(textFieldSelectionManager3, composer5, 8);
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }), composer4, 48, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composer3, 6);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composerStartRestartGroup, 448);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                i31 = i37;
                                i32 = i36;
                                composer2 = composerStartRestartGroup;
                                z10 = z20;
                                function15 = function14;
                                imeOptions5 = imeOptions7;
                                z11 = z15;
                                mutableInteractionSource4 = mutableInteractionSource5;
                                z12 = z14;
                                keyboardActions3 = keyboardActions4;
                                modifier4 = modifier5;
                                solidColor = brush4;
                                visualTransformation4 = visualTransformation7;
                                textStyle5 = textStyle4;
                                function32 = function33;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.6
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

                                    public final void invoke(@Nullable Composer composer3, int i38) {
                                        CoreTextFieldKt.CoreTextField(textFieldValue, function1, modifier4, textStyle5, visualTransformation4, function15, mutableInteractionSource4, solidColor, z12, i32, i31, imeOptions5, keyboardActions3, z11, z10, function32, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i22 |= 24576;
                        i24 = i22;
                        i25 = i5 & 32768;
                        if (i25 == 0) {
                        }
                        if ((i6 & 1533916891) != 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) != 0) {
                                if (i7 != 0) {
                                }
                                if (i8 == 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i12 != 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i15 == 0) {
                                }
                                if (i17 == 0) {
                                }
                                if ((i5 & 2048) == 0) {
                                }
                                if (i19 == 0) {
                                }
                                if (i21 == 0) {
                                }
                                if (i23 == 0) {
                                }
                                if (i25 == 0) {
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                companion = Composer.INSTANCE;
                                if (objRememberedValue == companion.getEmpty()) {
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
                                textInputService = (TextInputService) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextInputService());
                                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                resolver = (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                                long selectionBackgroundColor2 = ((SelectionColors) composerStartRestartGroup.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).getSelectionBackgroundColor();
                                FocusManager focusManager2 = (FocusManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFocusManager());
                                final WindowInfo windowInfo2 = (WindowInfo) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalWindowInfo());
                                softwareKeyboardController = (SoftwareKeyboardController) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
                                if (i26 == 1) {
                                    Object[] objArr2 = {orientation};
                                    Saver<TextFieldScrollerPosition, Object> saver2 = TextFieldScrollerPosition.INSTANCE.getSaver();
                                    textStyle3 = textStyle2;
                                    composerStartRestartGroup.startReplaceableGroup(-272912543);
                                    zChanged = composerStartRestartGroup.changed(orientation);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged) {
                                        objRememberedValue2 = new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final TextFieldScrollerPosition invoke() {
                                                return new TextFieldScrollerPosition(orientation, 0.0f, 2, null);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        final TextFieldScrollerPosition textFieldScrollerPosition2 = (TextFieldScrollerPosition) RememberSaveableKt.m1676rememberSaveable(objArr2, (Saver) saver2, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 72, 4);
                                        composerStartRestartGroup.startReplaceableGroup(511388516);
                                        zChanged2 = composerStartRestartGroup.changed(textFieldValue) | composerStartRestartGroup.changed(visualTransformation3);
                                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                        if (zChanged2) {
                                            TransformedText transformedTextFilterWithValidation2 = ValidatingOffsetMappingKt.filterWithValidation(visualTransformation3, textFieldValue.getText());
                                            composition = textFieldValue.getComposition();
                                            imeOptions4 = imeOptions3;
                                            if (composition == null) {
                                            }
                                            objRememberedValue3 = transformedTextFilterWithValidation2;
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                            composerStartRestartGroup.endReplaceableGroup();
                                            final TransformedText transformedText2 = (TransformedText) objRememberedValue3;
                                            text = transformedText2.getText();
                                            OffsetMapping offsetMapping4 = transformedText2.getOffsetMapping();
                                            currentRecomposeScope = ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0);
                                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                                            zChanged3 = composerStartRestartGroup.changed(softwareKeyboardController);
                                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                            if (zChanged3) {
                                                annotatedString = text;
                                                textStyle4 = textStyle3;
                                                density2 = density;
                                                resolver2 = resolver;
                                                objRememberedValue4 = new TextFieldState(new TextDelegate(text, textStyle3, 0, 0, z7, 0, density, resolver, null, 300, null), currentRecomposeScope, softwareKeyboardController);
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                                composerStartRestartGroup.endReplaceableGroup();
                                                final TextFieldState textFieldState2 = (TextFieldState) objRememberedValue4;
                                                boolean z142 = z7;
                                                KeyboardActions keyboardActions42 = keyboardActions2;
                                                textFieldState2.m924updatefnh65Uc(textFieldValue.getText(), annotatedString, textStyle4, z142, density2, resolver2, function1, keyboardActions42, focusManager2, selectionBackgroundColor2);
                                                textFieldState2.getProcessor().reset(textFieldValue, textFieldState2.getInputSession());
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue5 != companion.getEmpty()) {
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                UndoManager undoManager22 = (UndoManager) objRememberedValue5;
                                                UndoManager.snapshotIfNeeded$default(undoManager22, textFieldValue, 0L, 2, null);
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue6 == companion.getEmpty()) {
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                final TextFieldSelectionManager textFieldSelectionManager2 = (TextFieldSelectionManager) objRememberedValue6;
                                                textFieldSelectionManager2.setOffsetMapping$foundation_release(offsetMapping4);
                                                textFieldSelectionManager2.setVisualTransformation$foundation_release(visualTransformation3);
                                                textFieldSelectionManager2.setOnValueChange$foundation_release(textFieldState2.getOnValueChange());
                                                textFieldSelectionManager2.setState$foundation_release(textFieldState2);
                                                textFieldSelectionManager2.setValue$foundation_release(textFieldValue);
                                                textFieldSelectionManager2.setClipboardManager$foundation_release((ClipboardManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalClipboardManager()));
                                                textFieldSelectionManager2.setTextToolbar((TextToolbar) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextToolbar()));
                                                textFieldSelectionManager2.setHapticFeedBack((HapticFeedback) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalHapticFeedback()));
                                                textFieldSelectionManager2.setFocusRequester(focusRequester2);
                                                textFieldSelectionManager2.setEditable(!z5);
                                                composerStartRestartGroup.startReplaceableGroup(773894976);
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue7 == companion.getEmpty()) {
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                final CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue8 == companion.getEmpty()) {
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                final BringIntoViewRequester bringIntoViewRequester2 = (BringIntoViewRequester) objRememberedValue8;
                                                Modifier.Companion companion22 = Modifier.INSTANCE;
                                                final boolean z152 = z8;
                                                final OffsetMapping offsetMapping22 = offsetMapping4;
                                                final boolean z162 = z5;
                                                final ImeOptions imeOptions62 = imeOptions4;
                                                Modifier modifierTextFieldFocusModifier2 = TextFieldGestureModifiersKt.textFieldFocusModifier(companion22, z152, focusRequester2, mutableInteractionSource3, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                                        invoke2(focusState);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull FocusState focusState) {
                                                        TextLayoutResultProxy layoutResult;
                                                        if (textFieldState2.getHasFocus() == focusState.isFocused()) {
                                                            return;
                                                        }
                                                        textFieldState2.setHasFocus(focusState.isFocused());
                                                        if (textInputService != null) {
                                                            if (textFieldState2.getHasFocus() && z152 && !z162) {
                                                                CoreTextFieldKt.startInputSession(textInputService, textFieldState2, textFieldValue, imeOptions62, offsetMapping22);
                                                            } else {
                                                                CoreTextFieldKt.endInputSession(textFieldState2);
                                                            }
                                                            if (focusState.isFocused() && (layoutResult = textFieldState2.getLayoutResult()) != null) {
                                                                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(bringIntoViewRequester2, textFieldValue, textFieldState2, layoutResult, offsetMapping22, null), 3, null);
                                                            }
                                                        }
                                                        if (focusState.isFocused()) {
                                                            return;
                                                        }
                                                        TextFieldSelectionManager.m1046deselect_kEHs6E$foundation_release$default(textFieldSelectionManager2, null, 1, null);
                                                    }
                                                });
                                                composerStartRestartGroup.startReplaceableGroup(-55007276);
                                                if (textInputService == null) {
                                                }
                                                composerStartRestartGroup.endReplaceableGroup();
                                                final OffsetMapping offsetMapping32 = offsetMapping22;
                                                final boolean z172 = z5;
                                                MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                                Modifier modifierPointerHoverIcon$default2 = PointerIconKt.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(SelectionGesturesKt.updateSelectionTouchMode(companion22, new Function1<Boolean, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$1
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                        invoke(bool.booleanValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(boolean z182) {
                                                        textFieldState2.setInTouchMode(z182);
                                                    }
                                                }), mutableInteractionSource3, z152, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                                                        m846invokek4lQ0M(offset.getPackedValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                                                    public final void m846invokek4lQ0M(long j) {
                                                        CoreTextFieldKt.tapToFocus(textFieldState2, focusRequester2, !z172);
                                                        if (textFieldState2.getHasFocus()) {
                                                            if (textFieldState2.getHandleState() == HandleState.Selection) {
                                                                textFieldSelectionManager2.m1050deselect_kEHs6E$foundation_release(Offset.m1807boximpl(j));
                                                                return;
                                                            }
                                                            TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                                            if (layoutResult != null) {
                                                                TextFieldState textFieldState22 = textFieldState2;
                                                                TextFieldDelegate.INSTANCE.m903setCursorOffsetULxng0E$foundation_release(j, layoutResult, textFieldState22.getProcessor(), offsetMapping32, textFieldState22.getOnValueChange());
                                                                if (textFieldState22.getTextDelegate().getText().length() > 0) {
                                                                    textFieldState22.setHandleState(HandleState.Cursor);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }), textFieldSelectionManager2.getMouseSelectionObserver(), textFieldSelectionManager2.getTouchSelectionObserver()), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                                                final Modifier modifierDrawBehind2 = DrawModifierKt.drawBehind(companion22, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                                                        invoke2(drawScope);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull DrawScope drawScope) {
                                                        TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                                        if (layoutResult != null) {
                                                            TextFieldValue textFieldValue2 = textFieldValue;
                                                            OffsetMapping offsetMapping42 = offsetMapping32;
                                                            TextFieldState textFieldState22 = textFieldState2;
                                                            TextFieldDelegate.INSTANCE.draw$foundation_release(drawScope.getDrawContext().getCanvas(), textFieldValue2, offsetMapping42, layoutResult.getValue(), textFieldState22.getSelectionPaint());
                                                        }
                                                    }
                                                });
                                                final Modifier modifierOnGloballyPositioned3 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion22, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                                        invoke2(layoutCoordinates);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull LayoutCoordinates layoutCoordinates) {
                                                        textFieldState2.setLayoutCoordinates(layoutCoordinates);
                                                        TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                                        if (layoutResult != null) {
                                                            layoutResult.setInnerTextFieldCoordinates(layoutCoordinates);
                                                        }
                                                        if (z152) {
                                                            if (textFieldState2.getHandleState() == HandleState.Selection) {
                                                                if (textFieldState2.getShowFloatingToolbar() && CoreTextFieldKt.isWindowFocusedBehindFlag(windowInfo2)) {
                                                                    textFieldSelectionManager2.showSelectionToolbar$foundation_release();
                                                                } else {
                                                                    textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                                                }
                                                                textFieldState2.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2, true));
                                                                textFieldState2.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2, false));
                                                                textFieldState2.setShowCursorHandle(TextRange.m3865getCollapsedimpl(textFieldValue.getSelection()));
                                                            } else if (textFieldState2.getHandleState() == HandleState.Cursor) {
                                                                textFieldState2.setShowCursorHandle(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2, true));
                                                            }
                                                            CoreTextFieldKt.notifyFocusedRect(textFieldState2, textFieldValue, offsetMapping32);
                                                            TextLayoutResultProxy layoutResult2 = textFieldState2.getLayoutResult();
                                                            if (layoutResult2 != null) {
                                                                TextFieldState textFieldState22 = textFieldState2;
                                                                TextFieldValue textFieldValue2 = textFieldValue;
                                                                OffsetMapping offsetMapping42 = offsetMapping32;
                                                                TextInputSession inputSession = textFieldState22.getInputSession();
                                                                if (inputSession == null || !textFieldState22.getHasFocus()) {
                                                                    return;
                                                                }
                                                                TextFieldDelegate.INSTANCE.updateTextLayoutResult$foundation_release(inputSession, textFieldValue2, offsetMapping42, layoutResult2);
                                                            }
                                                        }
                                                    }
                                                });
                                                final boolean z182 = visualTransformation3 instanceof PasswordVisualTransformation;
                                                final boolean z192 = z5;
                                                final ImeOptions imeOptions72 = imeOptions4;
                                                Modifier modifierSemantics2 = SemanticsModifierKt.semantics(companion22, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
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
                                                    public final void invoke2(@NotNull final SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                        SemanticsPropertiesKt.setEditableText(semanticsPropertyReceiver, transformedText2.getText());
                                                        SemanticsPropertiesKt.m3716setTextSelectionRangeFDrldGo(semanticsPropertyReceiver, textFieldValue.getSelection());
                                                        if (!z152) {
                                                            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
                                                        }
                                                        if (z182) {
                                                            SemanticsPropertiesKt.password(semanticsPropertyReceiver);
                                                        }
                                                        final TextFieldState textFieldState22 = textFieldState2;
                                                        SemanticsPropertiesKt.getTextLayoutResult$default(semanticsPropertyReceiver, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            @NotNull
                                                            public final Boolean invoke(@NotNull List<TextLayoutResult> list) {
                                                                boolean z202;
                                                                if (textFieldState22.getLayoutResult() != null) {
                                                                    TextLayoutResultProxy layoutResult = textFieldState22.getLayoutResult();
                                                                    Intrinsics.checkNotNull(layoutResult);
                                                                    list.add(layoutResult.getValue());
                                                                    z202 = true;
                                                                } else {
                                                                    z202 = false;
                                                                }
                                                                return Boolean.valueOf(z202);
                                                            }
                                                        }, 1, null);
                                                        final boolean z202 = z192;
                                                        final boolean z212 = z152;
                                                        final TextFieldState textFieldState3 = textFieldState2;
                                                        SemanticsPropertiesKt.setText$default(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            @NotNull
                                                            public final Boolean invoke(@NotNull AnnotatedString annotatedString2) {
                                                                Unit unit2;
                                                                if (z202 || !z212) {
                                                                    return Boolean.FALSE;
                                                                }
                                                                TextInputSession inputSession = textFieldState3.getInputSession();
                                                                if (inputSession != null) {
                                                                    TextFieldState textFieldState4 = textFieldState3;
                                                                    TextFieldDelegate.INSTANCE.onEditCommand$foundation_release(CollectionsKt.listOf((Object[]) new EditCommand[]{new DeleteAllCommand(), new CommitTextCommand(annotatedString2, 1)}), textFieldState4.getProcessor(), textFieldState4.getOnValueChange(), inputSession);
                                                                    unit2 = Unit.INSTANCE;
                                                                } else {
                                                                    unit2 = null;
                                                                }
                                                                if (unit2 == null) {
                                                                    textFieldState3.getOnValueChange().invoke(new TextFieldValue(annotatedString2.getText(), TextRangeKt.TextRange(annotatedString2.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 1, null);
                                                        final boolean z22 = z192;
                                                        final boolean z23 = z152;
                                                        final TextFieldState textFieldState4 = textFieldState2;
                                                        final TextFieldValue textFieldValue2 = textFieldValue;
                                                        SemanticsPropertiesKt.insertTextAtCursor$default(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            @NotNull
                                                            public final Boolean invoke(@NotNull AnnotatedString annotatedString2) {
                                                                Unit unit2;
                                                                if (z22 || !z23) {
                                                                    return Boolean.FALSE;
                                                                }
                                                                TextInputSession inputSession = textFieldState4.getInputSession();
                                                                if (inputSession != null) {
                                                                    TextFieldState textFieldState5 = textFieldState4;
                                                                    TextFieldDelegate.INSTANCE.onEditCommand$foundation_release(CollectionsKt.listOf((Object[]) new EditCommand[]{new FinishComposingTextCommand(), new CommitTextCommand(annotatedString2, 1)}), textFieldState5.getProcessor(), textFieldState5.getOnValueChange(), inputSession);
                                                                    unit2 = Unit.INSTANCE;
                                                                } else {
                                                                    unit2 = null;
                                                                }
                                                                if (unit2 == null) {
                                                                    TextFieldValue textFieldValue3 = textFieldValue2;
                                                                    textFieldState4.getOnValueChange().invoke(new TextFieldValue(StringsKt.replaceRange((CharSequence) textFieldValue3.getText(), TextRange.m3871getStartimpl(textFieldValue3.getSelection()), TextRange.m3866getEndimpl(textFieldValue3.getSelection()), (CharSequence) annotatedString2).toString(), TextRangeKt.TextRange(TextRange.m3871getStartimpl(textFieldValue3.getSelection()) + annotatedString2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 1, null);
                                                        final OffsetMapping offsetMapping42 = offsetMapping32;
                                                        final boolean z24 = z152;
                                                        final TextFieldValue textFieldValue3 = textFieldValue;
                                                        final TextFieldSelectionManager textFieldSelectionManager22 = textFieldSelectionManager2;
                                                        final TextFieldState textFieldState5 = textFieldState2;
                                                        SemanticsPropertiesKt.setSelection$default(semanticsPropertyReceiver, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(3);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function3
                                                            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                                                return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                                                            }

                                                            @NotNull
                                                            public final Boolean invoke(int i362, int i372, boolean z25) {
                                                                if (!z25) {
                                                                    i362 = offsetMapping42.transformedToOriginal(i362);
                                                                }
                                                                if (!z25) {
                                                                    i372 = offsetMapping42.transformedToOriginal(i372);
                                                                }
                                                                boolean z26 = false;
                                                                if (z24 && (i362 != TextRange.m3871getStartimpl(textFieldValue3.getSelection()) || i372 != TextRange.m3866getEndimpl(textFieldValue3.getSelection()))) {
                                                                    if (RangesKt.coerceAtMost(i362, i372) < 0 || RangesKt.coerceAtLeast(i362, i372) > textFieldValue3.getText().length()) {
                                                                        textFieldSelectionManager22.exitSelectionMode$foundation_release();
                                                                    } else {
                                                                        if (z25 || i362 == i372) {
                                                                            textFieldSelectionManager22.exitSelectionMode$foundation_release();
                                                                        } else {
                                                                            TextFieldSelectionManager.enterSelectionMode$foundation_release$default(textFieldSelectionManager22, false, 1, null);
                                                                        }
                                                                        textFieldState5.getOnValueChange().invoke(new TextFieldValue(textFieldValue3.getText(), TextRangeKt.TextRange(i362, i372), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                                        z26 = true;
                                                                    }
                                                                }
                                                                return Boolean.valueOf(z26);
                                                            }
                                                        }, 1, null);
                                                        int imeAction = imeOptions72.getImeAction();
                                                        final TextFieldState textFieldState6 = textFieldState2;
                                                        final ImeOptions imeOptions8 = imeOptions72;
                                                        SemanticsPropertiesKt.m3712onImeAction9UiTYpY$default(semanticsPropertyReceiver, imeAction, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            /* JADX WARN: Can't rename method to resolve collision */
                                                            @Override // kotlin.jvm.functions.Function0
                                                            @NotNull
                                                            public final Boolean invoke() {
                                                                textFieldState6.getOnImeActionPerformed().invoke(ImeAction.m4032boximpl(imeOptions8.getImeAction()));
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 2, null);
                                                        final TextFieldState textFieldState7 = textFieldState2;
                                                        final FocusRequester focusRequester22 = focusRequester2;
                                                        final boolean z25 = z192;
                                                        SemanticsPropertiesKt.onClick$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            /* JADX WARN: Can't rename method to resolve collision */
                                                            @Override // kotlin.jvm.functions.Function0
                                                            @NotNull
                                                            public final Boolean invoke() {
                                                                CoreTextFieldKt.tapToFocus(textFieldState7, focusRequester22, !z25);
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 1, null);
                                                        final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager2;
                                                        SemanticsPropertiesKt.onLongClick$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                                            {
                                                                super(0);
                                                            }

                                                            /* JADX WARN: Can't rename method to resolve collision */
                                                            @Override // kotlin.jvm.functions.Function0
                                                            @NotNull
                                                            public final Boolean invoke() {
                                                                TextFieldSelectionManager.enterSelectionMode$foundation_release$default(textFieldSelectionManager3, false, 1, null);
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 1, null);
                                                        if (!TextRange.m3865getCollapsedimpl(textFieldValue.getSelection()) && !z182) {
                                                            final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager2;
                                                            SemanticsPropertiesKt.copyText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                                                                {
                                                                    super(0);
                                                                }

                                                                /* JADX WARN: Can't rename method to resolve collision */
                                                                @Override // kotlin.jvm.functions.Function0
                                                                @NotNull
                                                                public final Boolean invoke() {
                                                                    TextFieldSelectionManager.copy$foundation_release$default(textFieldSelectionManager4, false, 1, null);
                                                                    return Boolean.TRUE;
                                                                }
                                                            }, 1, null);
                                                            if (z152 && !z192) {
                                                                final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager2;
                                                                SemanticsPropertiesKt.cutText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.9
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    @NotNull
                                                                    public final Boolean invoke() {
                                                                        textFieldSelectionManager5.cut$foundation_release();
                                                                        return Boolean.TRUE;
                                                                    }
                                                                }, 1, null);
                                                            }
                                                        }
                                                        if (!z152 || z192) {
                                                            return;
                                                        }
                                                        final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager2;
                                                        SemanticsPropertiesKt.pasteText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.10
                                                            {
                                                                super(0);
                                                            }

                                                            /* JADX WARN: Can't rename method to resolve collision */
                                                            @Override // kotlin.jvm.functions.Function0
                                                            @NotNull
                                                            public final Boolean invoke() {
                                                                textFieldSelectionManager6.paste$foundation_release();
                                                                return Boolean.TRUE;
                                                            }
                                                        }, 1, null);
                                                    }
                                                });
                                                if (z152) {
                                                    Brush brush42 = brush3;
                                                    final Modifier modifierCursor2 = TextFieldCursorKt.cursor(companion22, textFieldState2, textFieldValue, offsetMapping32, brush42, (z152 || z5 || !isWindowFocusedBehindFlag(windowInfo2)) ? false : true);
                                                    final VisualTransformation visualTransformation72 = visualTransformation3;
                                                    EffectsKt.DisposableEffect(textFieldSelectionManager2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.3
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        @NotNull
                                                        public final DisposableEffectResult invoke(@NotNull DisposableEffectScope disposableEffectScope) {
                                                            final TextFieldSelectionManager textFieldSelectionManager22 = textFieldSelectionManager2;
                                                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                                                                @Override // androidx.compose.runtime.DisposableEffectResult
                                                                public void dispose() {
                                                                    textFieldSelectionManager22.hideSelectionToolbar$foundation_release();
                                                                }
                                                            };
                                                        }
                                                    }, composerStartRestartGroup, 8);
                                                    EffectsKt.DisposableEffect(imeOptions72, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        @NotNull
                                                        public final DisposableEffectResult invoke(@NotNull DisposableEffectScope disposableEffectScope) {
                                                            if (textInputService2 != null && textFieldState2.getHasFocus()) {
                                                                TextFieldState textFieldState22 = textFieldState2;
                                                                textFieldState22.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(textInputService2, textFieldValue, textFieldState22.getProcessor(), imeOptions72, textFieldState2.getOnValueChange(), textFieldState2.getOnImeActionPerformed()));
                                                            }
                                                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$invoke$$inlined$onDispose$1
                                                                @Override // androidx.compose.runtime.DisposableEffectResult
                                                                public void dispose() {
                                                                }
                                                            };
                                                        }
                                                    }, composerStartRestartGroup, (i30 >> 3) & 14);
                                                    Modifier modifierTextFieldMagnifier2 = companion22;
                                                    Modifier modifierOnGloballyPositioned22 = OnGloballyPositionedModifierKt.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(previewKeyEventToDeselectOnBack(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(modifier3.then(modifierTextFieldFocusModifier2), textFieldState2, focusManager2), textFieldState2, textFieldSelectionManager2).then(TextFieldKeyInputKt.m910textFieldKeyInput2WJ9YEU(companion22, textFieldState2, textFieldSelectionManager2, textFieldValue, textFieldState2.getOnValueChange(), !z5, i26 != 1, offsetMapping32, undoManager, imeOptions72.getImeAction())), textFieldScrollerPosition2, mutableInteractionSource52, z152).then(modifierPointerHoverIcon$default2).then(modifierSemantics2), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                                            invoke2(layoutCoordinates);
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(@NotNull LayoutCoordinates layoutCoordinates) {
                                                            TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                                            if (layoutResult == null) {
                                                                return;
                                                            }
                                                            layoutResult.setDecorationBoxCoordinates(layoutCoordinates);
                                                        }
                                                    });
                                                    if (z152) {
                                                        if (z9) {
                                                        }
                                                        Modifier modifier52 = modifier3;
                                                        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function332 = function3M845getLambda1$foundation_release;
                                                        final boolean z202 = z5;
                                                        final TextStyle textStyle72 = textStyle4;
                                                        final Density density32 = density2;
                                                        final boolean z212 = z9;
                                                        final int i362 = i26;
                                                        final Modifier modifier62 = modifierTextFieldMagnifier2;
                                                        final int i372 = i29;
                                                        CoreTextFieldRootBox(modifierOnGloballyPositioned22, textFieldSelectionManager2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -374338080, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5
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
                                                            public final void invoke(@Nullable Composer composer3, int i38) {
                                                                if ((i38 & 11) == 2 && composer3.getSkipping()) {
                                                                    composer3.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-374338080, i38, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:642)");
                                                                }
                                                                Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function34 = function332;
                                                                final TextFieldState textFieldState22 = textFieldState2;
                                                                final TextStyle textStyle8 = textStyle72;
                                                                final int i39 = i372;
                                                                final int i40 = i362;
                                                                final TextFieldScrollerPosition textFieldScrollerPosition22 = textFieldScrollerPosition2;
                                                                final TextFieldValue textFieldValue2 = textFieldValue;
                                                                final VisualTransformation visualTransformation8 = visualTransformation72;
                                                                final Modifier modifier7 = modifierCursor2;
                                                                final Modifier modifier8 = modifierDrawBehind2;
                                                                final Modifier modifier9 = modifierOnGloballyPositioned3;
                                                                final Modifier modifier10 = modifier62;
                                                                final BringIntoViewRequester bringIntoViewRequester22 = bringIntoViewRequester2;
                                                                final TextFieldSelectionManager textFieldSelectionManager22 = textFieldSelectionManager2;
                                                                final boolean z22 = z212;
                                                                final boolean z23 = z202;
                                                                final Function1<? super TextLayoutResult, Unit> function17 = function14;
                                                                final OffsetMapping offsetMapping42 = offsetMapping32;
                                                                final Density density4 = density32;
                                                                function34.invoke(ComposableLambdaKt.composableLambda(composer3, 2032502107, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1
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
                                                                    public final void invoke(@Nullable Composer composer4, int i41) {
                                                                        if ((i41 & 11) == 2 && composer4.getSkipping()) {
                                                                            composer4.skipToGroupEnd();
                                                                            return;
                                                                        }
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(2032502107, i41, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:645)");
                                                                        }
                                                                        Modifier modifierHeightInLines = HeightInLinesModifierKt.heightInLines(SizeKt.m591heightInVpY3zN4$default(Modifier.INSTANCE, textFieldState22.m922getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle8, i39, i40);
                                                                        TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition22;
                                                                        TextFieldValue textFieldValue3 = textFieldValue2;
                                                                        VisualTransformation visualTransformation9 = visualTransformation8;
                                                                        final TextFieldState textFieldState3 = textFieldState22;
                                                                        Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(modifierHeightInLines, textFieldScrollerPosition3, textFieldValue3, visualTransformation9, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1
                                                                            {
                                                                                super(0);
                                                                            }

                                                                            /* JADX WARN: Can't rename method to resolve collision */
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            @Nullable
                                                                            public final TextLayoutResultProxy invoke() {
                                                                                return textFieldState3.getLayoutResult();
                                                                            }
                                                                        }).then(modifier7).then(modifier8), textStyle8).then(modifier9).then(modifier10), bringIntoViewRequester22);
                                                                        final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager22;
                                                                        final TextFieldState textFieldState4 = textFieldState22;
                                                                        final boolean z24 = z22;
                                                                        final boolean z25 = z23;
                                                                        final Function1<? super TextLayoutResult, Unit> function18 = function17;
                                                                        final TextFieldValue textFieldValue4 = textFieldValue2;
                                                                        final OffsetMapping offsetMapping5 = offsetMapping42;
                                                                        final Density density5 = density4;
                                                                        final int i42 = i40;
                                                                        SimpleLayoutKt.SimpleLayout(modifierBringIntoViewRequester, ComposableLambdaKt.composableLambda(composer4, -363167407, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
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

                                                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                                            @Composable
                                                                            public final void invoke(@Nullable Composer composer5, int i43) {
                                                                                if ((i43 & 11) == 2 && composer5.getSkipping()) {
                                                                                    composer5.skipToGroupEnd();
                                                                                    return;
                                                                                }
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(-363167407, i43, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:668)");
                                                                                }
                                                                                final TextFieldState textFieldState5 = textFieldState4;
                                                                                final Function1<? super TextLayoutResult, Unit> function19 = function18;
                                                                                final TextFieldValue textFieldValue5 = textFieldValue4;
                                                                                final OffsetMapping offsetMapping6 = offsetMapping5;
                                                                                final Density density6 = density5;
                                                                                final int i44 = i42;
                                                                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> list, int i45) {
                                                                                        textFieldState5.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                                        return textFieldState5.getTextDelegate().getMaxIntrinsicWidth();
                                                                                    }

                                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                    @NotNull
                                                                                    /* renamed from: measure-3p2s80s */
                                                                                    public MeasureResult mo31measure3p2s80s(@NotNull MeasureScope measureScope, @NotNull List<? extends Measurable> list, long j) {
                                                                                        Snapshot.Companion companion3 = Snapshot.INSTANCE;
                                                                                        TextFieldState textFieldState6 = textFieldState5;
                                                                                        Snapshot snapshotCreateNonObservableSnapshot = companion3.createNonObservableSnapshot();
                                                                                        try {
                                                                                            Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                                                                                            try {
                                                                                                TextLayoutResultProxy layoutResult = textFieldState6.getLayoutResult();
                                                                                                TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
                                                                                                snapshotCreateNonObservableSnapshot.dispose();
                                                                                                Triple<Integer, Integer, TextLayoutResult> tripleM902layout_EkL_Y$foundation_release = TextFieldDelegate.INSTANCE.m902layout_EkL_Y$foundation_release(textFieldState5.getTextDelegate(), j, measureScope.getLayoutDirection(), value);
                                                                                                int iIntValue = tripleM902layout_EkL_Y$foundation_release.component1().intValue();
                                                                                                int iIntValue2 = tripleM902layout_EkL_Y$foundation_release.component2().intValue();
                                                                                                TextLayoutResult textLayoutResultComponent3 = tripleM902layout_EkL_Y$foundation_release.component3();
                                                                                                if (!Intrinsics.areEqual(value, textLayoutResultComponent3)) {
                                                                                                    textFieldState5.setLayoutResult(new TextLayoutResultProxy(textLayoutResultComponent3));
                                                                                                    function19.invoke(textLayoutResultComponent3);
                                                                                                    CoreTextFieldKt.notifyFocusedRect(textFieldState5, textFieldValue5, offsetMapping6);
                                                                                                }
                                                                                                textFieldState5.m923setMinHeightForSingleLineField0680j_4(density6.mo302toDpu2uoSUM(i44 == 1 ? TextDelegateKt.ceilToIntPx(textLayoutResultComponent3.getLineBottom(0)) : 0));
                                                                                                return measureScope.layout(iIntValue, iIntValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(textLayoutResultComponent3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(textLayoutResultComponent3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2$measure$2
                                                                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                                    public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                                                                    }

                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                                                                        invoke2(placementScope);
                                                                                                        return Unit.INSTANCE;
                                                                                                    }
                                                                                                });
                                                                                            } finally {
                                                                                                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                                                                                            }
                                                                                        } catch (Throwable th) {
                                                                                            snapshotCreateNonObservableSnapshot.dispose();
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                };
                                                                                composer5.startReplaceableGroup(-1323940314);
                                                                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                                                                boolean z26 = false;
                                                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                                                                CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
                                                                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                                                                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                                                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion3);
                                                                                if (composer5.getApplier() == null) {
                                                                                    ComposablesKt.invalidApplier();
                                                                                }
                                                                                composer5.startReusableNode();
                                                                                if (composer5.getInserting()) {
                                                                                    composer5.createNode(constructor);
                                                                                } else {
                                                                                    composer5.useNode();
                                                                                }
                                                                                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer5);
                                                                                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion4.getSetMeasurePolicy());
                                                                                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                                                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                                                                                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                                                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                                                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                                                }
                                                                                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer5)), composer5, 0);
                                                                                composer5.startReplaceableGroup(2058660585);
                                                                                composer5.endReplaceableGroup();
                                                                                composer5.endNode();
                                                                                composer5.endReplaceableGroup();
                                                                                TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager3;
                                                                                if (textFieldState4.getHandleState() != HandleState.None && textFieldState4.getLayoutCoordinates() != null) {
                                                                                    LayoutCoordinates layoutCoordinates = textFieldState4.getLayoutCoordinates();
                                                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                                                    if (layoutCoordinates.isAttached() && z24) {
                                                                                        z26 = true;
                                                                                    }
                                                                                }
                                                                                CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager4, z26, composer5, 8);
                                                                                if (textFieldState4.getHandleState() == HandleState.Cursor && !z25 && z24) {
                                                                                    CoreTextFieldKt.TextFieldCursorHandle(textFieldSelectionManager3, composer5, 8);
                                                                                }
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                }
                                                                            }
                                                                        }), composer4, 48, 0);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                        }
                                                                    }
                                                                }), composer3, 6);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }), composerStartRestartGroup, 448);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                        }
                                                        i31 = i372;
                                                        i32 = i362;
                                                        composer2 = composerStartRestartGroup;
                                                        z10 = z202;
                                                        function15 = function14;
                                                        imeOptions5 = imeOptions72;
                                                        z11 = z152;
                                                        mutableInteractionSource4 = mutableInteractionSource52;
                                                        z12 = z142;
                                                        keyboardActions3 = keyboardActions42;
                                                        modifier4 = modifier52;
                                                        solidColor = brush42;
                                                        visualTransformation4 = visualTransformation72;
                                                        textStyle5 = textStyle4;
                                                        function32 = function332;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i15 = i14;
                    i16 = i5 & 1024;
                    if (i16 != 0) {
                    }
                    if ((i4 & 112) == 0) {
                    }
                    int i332 = i18;
                    i19 = i5 & 4096;
                    if (i19 != 0) {
                    }
                    i21 = i5 & 8192;
                    if (i21 != 0) {
                    }
                    i23 = i5 & 16384;
                    if (i23 == 0) {
                    }
                    i24 = i22;
                    i25 = i5 & 32768;
                    if (i25 == 0) {
                    }
                    if ((i6 & 1533916891) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                textStyle2 = textStyle;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                i10 = i5 & 32;
                if (i10 == 0) {
                }
                i11 = i5 & 64;
                if (i11 == 0) {
                }
                i12 = i5 & 128;
                if (i12 == 0) {
                }
                i13 = i5 & 256;
                if (i13 == 0) {
                }
                i14 = i5 & 512;
                if (i14 == 0) {
                }
                i15 = i14;
                i16 = i5 & 1024;
                if (i16 != 0) {
                }
                if ((i4 & 112) == 0) {
                }
                int i3322 = i18;
                i19 = i5 & 4096;
                if (i19 != 0) {
                }
                i21 = i5 & 8192;
                if (i21 != 0) {
                }
                i23 = i5 & 16384;
                if (i23 == 0) {
                }
                i24 = i22;
                i25 = i5 & 32768;
                if (i25 == 0) {
                }
                if ((i6 & 1533916891) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            textStyle2 = textStyle;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            i10 = i5 & 32;
            if (i10 == 0) {
            }
            i11 = i5 & 64;
            if (i11 == 0) {
            }
            i12 = i5 & 128;
            if (i12 == 0) {
            }
            i13 = i5 & 256;
            if (i13 == 0) {
            }
            i14 = i5 & 512;
            if (i14 == 0) {
            }
            i15 = i14;
            i16 = i5 & 1024;
            if (i16 != 0) {
            }
            if ((i4 & 112) == 0) {
            }
            int i33222 = i18;
            i19 = i5 & 4096;
            if (i19 != 0) {
            }
            i21 = i5 & 8192;
            if (i21 != 0) {
            }
            i23 = i5 & 16384;
            if (i23 == 0) {
            }
            i24 = i22;
            i25 = i5 & 32768;
            if (i25 == 0) {
            }
            if ((i6 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        modifier2 = modifier;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        textStyle2 = textStyle;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        i10 = i5 & 32;
        if (i10 == 0) {
        }
        i11 = i5 & 64;
        if (i11 == 0) {
        }
        i12 = i5 & 128;
        if (i12 == 0) {
        }
        i13 = i5 & 256;
        if (i13 == 0) {
        }
        i14 = i5 & 512;
        if (i14 == 0) {
        }
        i15 = i14;
        i16 = i5 & 1024;
        if (i16 != 0) {
        }
        if ((i4 & 112) == 0) {
        }
        int i332222 = i18;
        i19 = i5 & 4096;
        if (i19 != 0) {
        }
        i21 = i5 & 8192;
        if (i21 != 0) {
        }
        i23 = i5 & 16384;
        if (i23 == 0) {
        }
        i24 = i22;
        i25 = i5 & 32768;
        if (i25 == 0) {
        }
        if ((i6 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CoreTextField$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void CoreTextFieldRootBox(final Modifier modifier, final TextFieldSelectionManager textFieldSelectionManager, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-20551815);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-20551815, i, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:746)");
        }
        composerStartRestartGroup.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composerStartRestartGroup, 48);
        composerStartRestartGroup.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
        composerStartRestartGroup.startReplaceableGroup(-1985516685);
        function2.invoke(composerStartRestartGroup, Integer.valueOf(((((i >> 3) & 112) | 8) >> 3) & 14));
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endNode();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextFieldRootBox.2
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

                public final void invoke(@Nullable Composer composer2, int i2) {
                    CoreTextFieldKt.CoreTextFieldRootBox(modifier, textFieldSelectionManager, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void SelectionToolbarAndHandles(final TextFieldSelectionManager textFieldSelectionManager, final boolean z, Composer composer, final int i) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        Composer composerStartRestartGroup = composer.startRestartGroup(626339208);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(626339208, i, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1082)");
        }
        if (z) {
            TextFieldState state = textFieldSelectionManager.getState();
            TextLayoutResult textLayoutResult = null;
            if (state != null && (layoutResult = state.getLayoutResult()) != null && (value = layoutResult.getValue()) != null) {
                TextFieldState state2 = textFieldSelectionManager.getState();
                if (!(state2 != null ? state2.getIsLayoutResultStale() : true)) {
                    textLayoutResult = value;
                }
            }
            if (textLayoutResult != null) {
                if (!TextRange.m3865getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().getSelection())) {
                    int iOriginalToTransformed = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m3871getStartimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                    int iOriginalToTransformed2 = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m3866getEndimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                    ResolvedTextDirection bidiRunDirection = textLayoutResult.getBidiRunDirection(iOriginalToTransformed);
                    ResolvedTextDirection bidiRunDirection2 = textLayoutResult.getBidiRunDirection(Math.max(iOriginalToTransformed2 - 1, 0));
                    composerStartRestartGroup.startReplaceableGroup(-498386751);
                    TextFieldState state3 = textFieldSelectionManager.getState();
                    if (state3 != null && state3.getShowSelectionHandleStart()) {
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, composerStartRestartGroup, ScreenMirrorSportProto.DataType.DETAIL_AVG_STROKES_PER_MINUTE_VALUE);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    TextFieldState state4 = textFieldSelectionManager.getState();
                    if (state4 != null && state4.getShowSelectionHandleEnd()) {
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, composerStartRestartGroup, ScreenMirrorSportProto.DataType.DETAIL_AVG_STROKES_PER_MINUTE_VALUE);
                    }
                }
                TextFieldState state5 = textFieldSelectionManager.getState();
                if (state5 != null) {
                    if (textFieldSelectionManager.isTextChanged$foundation_release()) {
                        state5.setShowFloatingToolbar(false);
                    }
                    if (state5.getHasFocus()) {
                        if (state5.getShowFloatingToolbar()) {
                            textFieldSelectionManager.showSelectionToolbar$foundation_release();
                        } else {
                            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                        }
                    }
                }
            }
        } else {
            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.SelectionToolbarAndHandles.2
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
                    CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager, z, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void TextFieldCursorHandle(@NotNull final TextFieldSelectionManager textFieldSelectionManager, @Nullable Composer composer, final int i) {
        AnnotatedString transformedText$foundation_release;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1436003720);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1436003720, i, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1125)");
        }
        TextFieldState state = textFieldSelectionManager.getState();
        if (state != null && state.getShowCursorHandle() && (transformedText$foundation_release = textFieldSelectionManager.getTransformedText$foundation_release()) != null && transformedText$foundation_release.length() > 0) {
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged = composerStartRestartGroup.changed(textFieldSelectionManager);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = textFieldSelectionManager.cursorDragObserver$foundation_release();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            TextDragObserver textDragObserver = (TextDragObserver) objRememberedValue;
            final long jM1052getCursorPositiontuRUvjQ$foundation_release = textFieldSelectionManager.m1052getCursorPositiontuRUvjQ$foundation_release((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity()));
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, textDragObserver, new C07941(textDragObserver, textFieldSelectionManager, null));
            composerStartRestartGroup.startReplaceableGroup(-272875135);
            boolean zChanged2 = composerStartRestartGroup.changed(jM1052getCursorPositiontuRUvjQ$foundation_release);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1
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
                        semanticsPropertyReceiver.set(SelectionHandlesKt.getSelectionHandleInfoKey(), new SelectionHandleInfo(Handle.Cursor, jM1052getCursorPositiontuRUvjQ$foundation_release, SelectionHandleAnchor.Middle, true, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidCursorHandle_androidKt.m826CursorHandleULxng0E(jM1052getCursorPositiontuRUvjQ$foundation_release, SemanticsModifierKt.semantics$default(modifierPointerInput, false, (Function1) objRememberedValue2, 1, null), null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.3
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
                    CoreTextFieldKt.TextFieldCursorHandle(textFieldSelectionManager, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    @Nullable
    public static final Object bringSelectionEndIntoView(@NotNull BringIntoViewRequester bringIntoViewRequester, @NotNull TextFieldValue textFieldValue, @NotNull TextDelegate textDelegate, @NotNull TextLayoutResult textLayoutResult, @NotNull OffsetMapping offsetMapping, @NotNull Continuation<? super Unit> continuation) {
        int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m3868getMaximpl(textFieldValue.getSelection()));
        Object objBringIntoView = bringIntoViewRequester.bringIntoView(iOriginalToTransformed < textLayoutResult.getLayoutInput().getText().length() ? textLayoutResult.getBoundingBox(iOriginalToTransformed) : iOriginalToTransformed != 0 ? textLayoutResult.getBoundingBox(iOriginalToTransformed - 1) : new Rect(0.0f, 0.0f, 1.0f, IntSize.m4539getHeightimpl(TextFieldDelegateKt.computeSizeForDefaultText$default(textDelegate.getStyle(), textDelegate.getDensity(), textDelegate.getFontFamilyResolver(), null, 0, 24, null))), continuation);
        return objBringIntoView == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBringIntoView : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endInputSession(TextFieldState textFieldState) {
        TextInputSession inputSession = textFieldState.getInputSession();
        if (inputSession != null) {
            TextFieldDelegate.INSTANCE.onBlur$foundation_release(inputSession, textFieldState.getProcessor(), textFieldState.getOnValueChange());
        }
        textFieldState.setInputSession(null);
    }

    public static final boolean isWindowFocusedBehindFlag(@NotNull WindowInfo windowInfo) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyFocusedRect(TextFieldState textFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot snapshotCreateNonObservableSnapshot = Snapshot.INSTANCE.createNonObservableSnapshot();
        try {
            Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
            try {
                TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                if (layoutResult == null) {
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    snapshotCreateNonObservableSnapshot.dispose();
                    return;
                }
                TextInputSession inputSession = textFieldState.getInputSession();
                if (inputSession == null) {
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    snapshotCreateNonObservableSnapshot.dispose();
                    return;
                }
                LayoutCoordinates layoutCoordinates = textFieldState.getLayoutCoordinates();
                if (layoutCoordinates == null) {
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    snapshotCreateNonObservableSnapshot.dispose();
                } else {
                    TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState.getTextDelegate(), layoutResult.getValue(), layoutCoordinates, inputSession, textFieldState.getHasFocus(), offsetMapping);
                    Unit unit = Unit.INSTANCE;
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    snapshotCreateNonObservableSnapshot.dispose();
                }
            } catch (Throwable th) {
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotCreateNonObservableSnapshot.dispose();
            throw th2;
        }
    }

    private static final Modifier previewKeyEventToDeselectOnBack(Modifier modifier, final TextFieldState textFieldState, final TextFieldSelectionManager textFieldSelectionManager) {
        return KeyInputModifierKt.onPreviewKeyEvent(modifier, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.previewKeyEventToDeselectOnBack.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return m848invokeZmokQxo(keyEvent.m3050unboximpl());
            }

            @NotNull
            /* renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m848invokeZmokQxo(@NotNull android.view.KeyEvent keyEvent) {
                boolean z;
                if (textFieldState.getHandleState() == HandleState.Selection && KeyEventHelpers_androidKt.m850cancelsTextSelectionZmokQxo(keyEvent)) {
                    z = true;
                    TextFieldSelectionManager.m1046deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInputSession(TextInputService textInputService, TextFieldState textFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping) {
        textFieldState.setInputSession(TextFieldDelegate.INSTANCE.onFocus$foundation_release(textInputService, textFieldValue, textFieldState.getProcessor(), imeOptions, textFieldState.getOnValueChange(), textFieldState.getOnImeActionPerformed()));
        notifyFocusedRect(textFieldState, textFieldValue, offsetMapping);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tapToFocus(TextFieldState textFieldState, FocusRequester focusRequester, boolean z) {
        SoftwareKeyboardController keyboardController;
        if (!textFieldState.getHasFocus()) {
            focusRequester.requestFocus();
        } else {
            if (!z || (keyboardController = textFieldState.getKeyboardController()) == null) {
                return;
            }
            keyboardController.show();
        }
    }
}
