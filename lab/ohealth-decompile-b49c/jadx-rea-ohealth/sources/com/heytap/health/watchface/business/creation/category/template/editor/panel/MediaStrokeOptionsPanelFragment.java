package com.heytap.health.watchface.business.creation.category.template.editor.panel;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.view.ColorPickerInvertSampling;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.MediaStrokeBean;
import com.oplus.aiunit.vision.dg3;
import com.oplus.aiunit.vision.rrb;
import com.oplus.aiunit.vision.w0h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "root", "", "bindViews", "(Landroid/view/View;)V", "", "", "supportedStyles", "bindStyleRadioGroup", "(Ljava/util/List;)V", "observeVm", "color", "bindColorPickerState", "(Ljava/lang/Integer;)V", "panelView", "initView", "", "isShowOnFirstPanel", "onShow", "(Ljava/lang/Boolean;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "strokeSwitch", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "Landroid/widget/RadioGroup;", "styleRadioGroup", "Landroid/widget/RadioGroup;", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "colorPicker", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "widthSeekBar", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "Landroid/widget/TextView;", "widthValueTv", "Landroid/widget/TextView;", "", "styleViewIdMap", "Ljava/util/Map;", "lastBoundStyles", "Ljava/util/List;", "suppressUiCallback", "Z", "lastUiModeConfig", "Landroid/content/res/Configuration;", "lastTones", "lastBoundColor", "Ljava/lang/Integer;", "lastEyedropperArgb", "Landroid/graphics/Bitmap;", "lastSubmittedSource", "Landroid/graphics/Bitmap;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStrokeOptionsPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStrokeOptionsPanelFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,285:1\n172#2,9:286\n256#3,2:295\n1869#4,2:297\n295#4,2:299\n*S KotlinDebug\n*F\n+ 1 MediaStrokeOptionsPanelFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment\n*L\n36#1:286,9\n53#1:295,2\n168#1:297,2\n107#1:299,2\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaStrokeOptionsPanelFragment extends COUIPanelFragment {
    private ColorPickerView colorPicker;

    @Nullable
    private Integer lastBoundColor;

    @Nullable
    private Integer lastEyedropperArgb;

    @Nullable
    private Bitmap lastSubmittedSource;

    @Nullable
    private Configuration lastUiModeConfig;
    private COUISwitch strokeSwitch;
    private RadioGroup styleRadioGroup;
    private boolean suppressUiCallback;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    private COUISeekBar widthSeekBar;
    private TextView widthValueTv;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private Map<Integer, Integer> styleViewIdMap = MapsKt.emptyMap();

    @NotNull
    private List<Integer> lastBoundStyles = CollectionsKt.emptyList();

    @NotNull
    private List<Integer> lastTones = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment;", "", "style", "b", "(I)Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @DrawableRes
        public final Integer b(int style) {
            switch (style) {
                case 1:
                case 4:
                    return Integer.valueOf(R$drawable.watch_face_stroke_style_1);
                case 2:
                case 5:
                    return Integer.valueOf(R$drawable.watch_face_stroke_style_2);
                case 3:
                case 6:
                    return Integer.valueOf(R$drawable.watch_face_stroke_style_3);
                default:
                    return null;
            }
        }

        @NotNull
        public final MediaStrokeOptionsPanelFragment c() {
            return new MediaStrokeOptionsPanelFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/editor/panel/MediaStrokeOptionsPanelFragment$b", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "seekBar", "", "progress", "", "fromUser", "", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "z9", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "y6", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISeekBar.l {
        public b() {
        }

        public static final StrokeParams b(int i, StrokeParams onStrokeParamsChange) {
            Intrinsics.checkNotNullParameter(onStrokeParamsChange, "$this$onStrokeParamsChange");
            return StrokeParams.copy$default(onStrokeParamsChange, false, false, 0, i, 0.0f, 0, 0, 119, null);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void X6(COUISeekBar seekBar, int progress, boolean fromUser) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            TextView textView = MediaStrokeOptionsPanelFragment.this.widthValueTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthValueTv");
                textView = null;
            }
            textView.setText(String.valueOf(progress));
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void y6(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            Fragment parentFragment = MediaStrokeOptionsPanelFragment.this.getParentFragment();
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.setDraggable(true);
            }
            if (MediaStrokeOptionsPanelFragment.this.suppressUiCallback) {
                return;
            }
            final int progress = seekBar.getProgress();
            MediaStrokeOptionsPanelFragment.this.getViewModel().V0(new Function1() { // from class: com.oplus.aiunit.vision.jtb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MediaStrokeOptionsPanelFragment.b.b(progress, (StrokeParams) obj);
                }
            });
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void z9(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            Fragment parentFragment = MediaStrokeOptionsPanelFragment.this.getParentFragment();
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.setDraggable(false);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1", f = "MediaStrokeOptionsPanelFragment.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1$1", f = "MediaStrokeOptionsPanelFragment.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MediaStrokeOptionsPanelFragment this$0;

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/oplus/aiunit/vision/mob;", "state", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/xsb;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lcom/oplus/aiunit/vision/mob;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1$1$1", f = "MediaStrokeOptionsPanelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C04431 extends SuspendLambda implements Function3<MediaEditUiState, TemplateImageItem, Continuation<? super Pair<? extends MediaStrokeBean, ? extends Bitmap>>, Object> {
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public C04431(Continuation<? super C04431> continuation) {
                    super(3, continuation);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Object invoke2(MediaEditUiState mediaEditUiState, TemplateImageItem templateImageItem, Continuation<? super Pair<MediaStrokeBean, Bitmap>> continuation) {
                    C04431 c04431 = new C04431(continuation);
                    c04431.L$0 = mediaEditUiState;
                    c04431.L$1 = templateImageItem;
                    return c04431.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Bitmap dofBitmap;
                    MediaEditUiState mediaEditUiState = (MediaEditUiState) this.L$0;
                    TemplateImageItem templateImageItem = (TemplateImageItem) this.L$1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (templateImageItem == null || (dofBitmap = templateImageItem.getOrigin()) == null) {
                        dofBitmap = templateImageItem != null ? templateImageItem.getDofBitmap() : null;
                    }
                    return TuplesKt.to(mediaEditUiState.getStroke(), dofBitmap);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(MediaEditUiState mediaEditUiState, TemplateImageItem templateImageItem, Continuation<? super Pair<? extends MediaStrokeBean, ? extends Bitmap>> continuation) {
                    return invoke2(mediaEditUiState, templateImageItem, (Continuation<? super Pair<MediaStrokeBean, Bitmap>>) continuation);
                }
            }

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$observeVm$1$1$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ MediaStrokeOptionsPanelFragment i;

                public a(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment) {
                    this.i = mediaStrokeOptionsPanelFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Pair<MediaStrokeBean, Bitmap> pair, Continuation<? super Unit> continuation) {
                    MediaStrokeBean mediaStrokeBeanComponent1 = pair.component1();
                    Bitmap bitmapComponent2 = pair.component2();
                    this.i.bindStyleRadioGroup(mediaStrokeBeanComponent1.d());
                    StrokeParams params = mediaStrokeBeanComponent1.getParams();
                    this.i.suppressUiCallback = true;
                    COUISwitch cOUISwitch = this.i.strokeSwitch;
                    RadioGroup radioGroup = null;
                    if (cOUISwitch == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("strokeSwitch");
                        cOUISwitch = null;
                    }
                    cOUISwitch.setChecked(params.getEnabled());
                    boolean enabled = params.getEnabled();
                    RadioGroup radioGroup2 = this.i.styleRadioGroup;
                    if (radioGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                        radioGroup2 = null;
                    }
                    radioGroup2.setEnabled(enabled);
                    RadioGroup radioGroup3 = this.i.styleRadioGroup;
                    if (radioGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                        radioGroup3 = null;
                    }
                    radioGroup3.setAlpha(enabled ? 1.0f : 0.4f);
                    RadioGroup radioGroup4 = this.i.styleRadioGroup;
                    if (radioGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                        radioGroup4 = null;
                    }
                    int childCount = radioGroup4.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        RadioGroup radioGroup5 = this.i.styleRadioGroup;
                        if (radioGroup5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                            radioGroup5 = null;
                        }
                        radioGroup5.getChildAt(i).setEnabled(enabled);
                    }
                    ColorPickerView colorPickerView = this.i.colorPicker;
                    if (colorPickerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                        colorPickerView = null;
                    }
                    colorPickerView.setEnabled(enabled);
                    ColorPickerView colorPickerView2 = this.i.colorPicker;
                    if (colorPickerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                        colorPickerView2 = null;
                    }
                    colorPickerView2.setAlpha(enabled ? 1.0f : 0.4f);
                    COUISeekBar cOUISeekBar = this.i.widthSeekBar;
                    if (cOUISeekBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                        cOUISeekBar = null;
                    }
                    cOUISeekBar.setEnabled(enabled);
                    COUISeekBar cOUISeekBar2 = this.i.widthSeekBar;
                    if (cOUISeekBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                        cOUISeekBar2 = null;
                    }
                    cOUISeekBar2.setAlpha(enabled ? 1.0f : 0.4f);
                    TextView textView = this.i.widthValueTv;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthValueTv");
                        textView = null;
                    }
                    textView.setEnabled(enabled);
                    TextView textView2 = this.i.widthValueTv;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthValueTv");
                        textView2 = null;
                    }
                    textView2.setAlpha(enabled ? 1.0f : 0.4f);
                    int iRoundToInt = MathKt.roundToInt(params.getStrokeWidth());
                    COUISeekBar cOUISeekBar3 = this.i.widthSeekBar;
                    if (cOUISeekBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                        cOUISeekBar3 = null;
                    }
                    int iCoerceIn = RangesKt.coerceIn(iRoundToInt, 0, cOUISeekBar3.getMax());
                    COUISeekBar cOUISeekBar4 = this.i.widthSeekBar;
                    if (cOUISeekBar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                        cOUISeekBar4 = null;
                    }
                    cOUISeekBar4.setProgress(iCoerceIn);
                    TextView textView3 = this.i.widthValueTv;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthValueTv");
                        textView3 = null;
                    }
                    textView3.setText(String.valueOf(iCoerceIn));
                    if (bitmapComponent2 != this.i.lastSubmittedSource) {
                        this.i.lastTones = CollectionsKt.emptyList();
                        ColorPickerView colorPickerView3 = this.i.colorPicker;
                        if (colorPickerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                            colorPickerView3 = null;
                        }
                        colorPickerView3.p0(bitmapComponent2);
                        this.i.lastSubmittedSource = bitmapComponent2;
                    }
                    this.i.bindColorPickerState(Boxing.boxInt(params.getColor()));
                    Integer num = (Integer) this.i.styleViewIdMap.get(Boxing.boxInt(params.getStyle()));
                    if (num == null) {
                        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(this.i.styleViewIdMap.entrySet());
                        num = entry != null ? (Integer) entry.getValue() : null;
                    }
                    if (num != null) {
                        RadioGroup radioGroup6 = this.i.styleRadioGroup;
                        if (radioGroup6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                        } else {
                            radioGroup = radioGroup6;
                        }
                        radioGroup.check(num.intValue());
                    } else {
                        RadioGroup radioGroup7 = this.i.styleRadioGroup;
                        if (radioGroup7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                        } else {
                            radioGroup = radioGroup7;
                        }
                        radioGroup.clearCheck();
                    }
                    this.i.suppressUiCallback = false;
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04421(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, Continuation<? super C04421> continuation) {
                super(2, continuation);
                this.this$0 = mediaStrokeOptionsPanelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04421(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.this$0.getViewModel().D0(), this.this$0.getViewModel().B0(), new C04431(null)));
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(aVar, this) == coroutine_suspended) {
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
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C04421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaStrokeOptionsPanelFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = MediaStrokeOptionsPanelFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.STARTED;
                C04421 c04421 = new C04421(MediaStrokeOptionsPanelFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, c04421, this) == coroutine_suspended) {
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
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MediaStrokeOptionsPanelFragment() {
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(MediaEditViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore store = this.requireActivity().getStore();
                Intrinsics.checkNotNullExpressionValue(store, "requireActivity().viewModelStore");
                return store;
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindColorPickerState(Integer color) {
        ColorPickerView colorPickerView = this.colorPicker;
        if (colorPickerView == null) {
            return;
        }
        this.lastBoundColor = color;
        boolean z = this.suppressUiCallback;
        this.suppressUiCallback = true;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        }
        colorPickerView.L(new ColorPickerView.PickerState(color, -1, dg3.a.d(color, this.lastTones, false, this.lastEyedropperArgb), 0.0f, 8, null));
        this.suppressUiCallback = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindStyleRadioGroup(List<Integer> supportedStyles) {
        if (Intrinsics.areEqual(supportedStyles, this.lastBoundStyles)) {
            RadioGroup radioGroup = this.styleRadioGroup;
            if (radioGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                radioGroup = null;
            }
            if (radioGroup.getChildCount() > 0) {
                return;
            }
        }
        List<Integer> list = supportedStyles;
        this.lastBoundStyles = CollectionsKt.toList(list);
        RadioGroup radioGroup2 = this.styleRadioGroup;
        if (radioGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
            radioGroup2 = null;
        }
        radioGroup2.removeAllViews();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iB = w0h.b(56.0f);
        int iB2 = w0h.b(12.0f);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer numB = INSTANCE.b(iIntValue);
            if (numB != null) {
                int iIntValue2 = numB.intValue();
                RadioButton radioButton = new RadioButton(requireContext());
                radioButton.setId(View.generateViewId());
                radioButton.setButtonDrawable((Drawable) null);
                radioButton.setText("");
                radioButton.setMinWidth(0);
                radioButton.setMinHeight(0);
                radioButton.setIncludeFontPadding(false);
                radioButton.setPadding(0, 0, 0, 0);
                radioButton.setBackgroundResource(R$drawable.watch_face_stroke_style_item_bg);
                radioButton.setForeground(ContextCompat.getDrawable(radioButton.getContext(), iIntValue2));
                radioButton.setForegroundGravity(17);
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(iB, iB);
                layoutParams.setMarginEnd(iB2);
                radioButton.setLayoutParams(layoutParams);
                linkedHashMap.put(Integer.valueOf(iIntValue), Integer.valueOf(radioButton.getId()));
                RadioGroup radioGroup3 = this.styleRadioGroup;
                if (radioGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
                    radioGroup3 = null;
                }
                radioGroup3.addView(radioButton);
            }
        }
        this.styleViewIdMap = linkedHashMap;
    }

    private final void bindViews(View root) {
        View viewFindViewById = root.findViewById(R$id.switch_stroke);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.strokeSwitch = (COUISwitch) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R$id.rg_stroke_styles);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.styleRadioGroup = (RadioGroup) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R$id.stroke_color_picker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.colorPicker = (ColorPickerView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R$id.seek_stroke_width);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.widthSeekBar = (COUISeekBar) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R$id.tv_stroke_width_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.widthValueTv = (TextView) viewFindViewById5;
        COUISeekBar cOUISeekBar = this.widthSeekBar;
        COUISeekBar cOUISeekBar2 = null;
        if (cOUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
            cOUISeekBar = null;
        }
        cOUISeekBar.setMax(MathKt.roundToInt(100.0f));
        COUISwitch cOUISwitch = this.strokeSwitch;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokeSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.btb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MediaStrokeOptionsPanelFragment.bindViews$lambda$0(this.i, compoundButton, z);
            }
        });
        RadioGroup radioGroup = this.styleRadioGroup;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRadioGroup");
            radioGroup = null;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.ctb
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                MediaStrokeOptionsPanelFragment.bindViews$lambda$3(this.a, radioGroup2, i);
            }
        });
        ColorPickerView colorPickerView = this.colorPicker;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        }
        colorPickerView.setOnColorPickedListener(new Function3() { // from class: com.oplus.aiunit.vision.dtb
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$5(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        ColorPickerView colorPickerView2 = this.colorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView2 = null;
        }
        colorPickerView2.setOnTonesExtractedListener(new Function1() { // from class: com.oplus.aiunit.vision.etb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$6(this.i, (List) obj);
            }
        });
        ColorPickerView colorPickerView3 = this.colorPicker;
        if (colorPickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView3 = null;
        }
        colorPickerView3.setOnEyedropperColorResolvedListener(new Function1() { // from class: com.oplus.aiunit.vision.ftb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$7(this.i, ((Integer) obj).intValue());
            }
        });
        ColorPickerView colorPickerView4 = this.colorPicker;
        if (colorPickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView4 = null;
        }
        TemplateImageItem originItem = getViewModel().getOriginItem();
        colorPickerView4.setEyedropperPreferDark(!(originItem != null && originItem.isLinkage()));
        ColorPickerView colorPickerView5 = this.colorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView5 = null;
        }
        colorPickerView5.setEyedropperBitmapProvider(new Function0() { // from class: com.oplus.aiunit.vision.gtb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$8(this.i);
            }
        });
        ColorPickerInvertSampling colorPickerInvertSampling = ColorPickerInvertSampling.a;
        ColorPickerView colorPickerView6 = this.colorPicker;
        if (colorPickerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView6 = null;
        }
        colorPickerInvertSampling.b(colorPickerView6, new Function0() { // from class: com.oplus.aiunit.vision.htb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$9(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.itb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MediaStrokeOptionsPanelFragment.bindViews$lambda$10(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.zsb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MediaStrokeOptionsPanelFragment.bindViews$lambda$11(this.i));
            }
        });
        ColorPickerView colorPickerView7 = this.colorPicker;
        if (colorPickerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView7 = null;
        }
        colorPickerView7.m0(true, true, false);
        COUISeekBar cOUISeekBar3 = this.widthSeekBar;
        if (cOUISeekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
        } else {
            cOUISeekBar2 = cOUISeekBar3;
        }
        cOUISeekBar2.setOnSeekBarChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViews$lambda$0(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, CompoundButton compoundButton, boolean z) {
        boolean enabled;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (mediaStrokeOptionsPanelFragment.suppressUiCallback || z == (enabled = mediaStrokeOptionsPanelFragment.getViewModel().D0().getValue().getStroke().getParams().getEnabled())) {
            return;
        }
        mediaStrokeOptionsPanelFragment.suppressUiCallback = true;
        COUISwitch cOUISwitch = mediaStrokeOptionsPanelFragment.strokeSwitch;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokeSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setChecked(enabled);
        mediaStrokeOptionsPanelFragment.suppressUiCallback = false;
        mediaStrokeOptionsPanelFragment.getViewModel().T0(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bindViews$lambda$10(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment) {
        TemplateImageItem value = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null) {
            return value.getWidthPx();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bindViews$lambda$11(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment) {
        TemplateImageItem value = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null) {
            return value.getHeightPx();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViews$lambda$3(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, RadioGroup radioGroup, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        if (mediaStrokeOptionsPanelFragment.suppressUiCallback || i == -1) {
            return;
        }
        Iterator<T> it = mediaStrokeOptionsPanelFragment.styleViewIdMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Number) ((Map.Entry) next).getValue()).intValue() == i) {
                    break;
                }
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            final int iIntValue = ((Number) entry.getKey()).intValue();
            mediaStrokeOptionsPanelFragment.getViewModel().V0(new Function1() { // from class: com.oplus.aiunit.vision.ysb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MediaStrokeOptionsPanelFragment.bindViews$lambda$3$lambda$2(iIntValue, (StrokeParams) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StrokeParams bindViews$lambda$3$lambda$2(int i, StrokeParams onStrokeParamsChange) {
        Intrinsics.checkNotNullParameter(onStrokeParamsChange, "$this$onStrokeParamsChange");
        return StrokeParams.copy$default(onStrokeParamsChange, true, false, 0, 0.0f, 0.0f, i, 0, 94, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$5(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, final int i, int i2, int i3) {
        if (mediaStrokeOptionsPanelFragment.suppressUiCallback) {
            return Unit.INSTANCE;
        }
        mediaStrokeOptionsPanelFragment.getViewModel().V0(new Function1() { // from class: com.oplus.aiunit.vision.atb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaStrokeOptionsPanelFragment.bindViews$lambda$5$lambda$4(i, (StrokeParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StrokeParams bindViews$lambda$5$lambda$4(int i, StrokeParams onStrokeParamsChange) {
        Intrinsics.checkNotNullParameter(onStrokeParamsChange, "$this$onStrokeParamsChange");
        return StrokeParams.copy$default(onStrokeParamsChange, false, false, i, 0.0f, 0.0f, 0, 0, 123, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$6(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, List tones) {
        Intrinsics.checkNotNullParameter(tones, "tones");
        mediaStrokeOptionsPanelFragment.lastTones = tones;
        mediaStrokeOptionsPanelFragment.bindColorPickerState(mediaStrokeOptionsPanelFragment.lastBoundColor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$7(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment, int i) {
        mediaStrokeOptionsPanelFragment.lastEyedropperArgb = Integer.valueOf(i);
        mediaStrokeOptionsPanelFragment.bindColorPickerState(mediaStrokeOptionsPanelFragment.lastBoundColor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap bindViews$lambda$8(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment) {
        Bitmap origin;
        TemplateImageItem value = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null && (origin = value.getOrigin()) != null) {
            return origin;
        }
        TemplateImageItem value2 = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value2 != null) {
            return value2.getDofBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap bindViews$lambda$9(MediaStrokeOptionsPanelFragment mediaStrokeOptionsPanelFragment) {
        Bitmap origin;
        TemplateImageItem value = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null && (origin = value.getOrigin()) != null) {
            return origin;
        }
        TemplateImageItem value2 = mediaStrokeOptionsPanelFragment.getViewModel().B0().getValue();
        if (value2 != null) {
            return value2.getDofBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaEditViewModel getViewModel() {
        return (MediaEditViewModel) this.viewModel.getValue();
    }

    private final void observeVm() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        View dragView = getDragView();
        Intrinsics.checkNotNullExpressionValue(dragView, "getDragView(...)");
        dragView.setVisibility(0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(requireContext());
        int i = R$layout.watch_face_fragment_image_stroke_options_panel;
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) contentView, false);
        View contentView2 = getContentView();
        ViewGroup viewGroup = contentView2 instanceof ViewGroup ? (ViewGroup) contentView2 : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        Intrinsics.checkNotNull(viewInflate);
        rrb.a(viewInflate);
        bindViews(viewInflate);
        observeVm();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (rrb.c(newConfig, this.lastUiModeConfig)) {
            this.lastUiModeConfig = new Configuration(newConfig);
            rrb.b(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ColorPickerView colorPickerView = this.colorPicker;
        if (colorPickerView != null) {
            if (colorPickerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                colorPickerView = null;
            }
            colorPickerView.f0();
        }
        this.lastUiModeConfig = null;
        this.lastTones = CollectionsKt.emptyList();
        this.lastBoundColor = null;
        this.lastEyedropperArgb = null;
        this.lastSubmittedSource = null;
        super.onDestroyView();
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void onShow(@Nullable Boolean isShowOnFirstPanel) {
        super.onShow(isShowOnFirstPanel);
        this.lastUiModeConfig = new Configuration(getResources().getConfiguration());
        rrb.b(this);
    }
}
