package com.heytap.health.watchface.business.creation.category.template.editor.panel;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.compose.runtime.internal.StabilityInferred;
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
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.view.ColorPickerInvertSampling;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dg3;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.rrb;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "root", "", "bindViews", "(Landroid/view/View;)V", "observeVm", "", "color", "bindColorPickerState", "(Ljava/lang/Integer;)V", "panelView", "initView", "", "isShowOnFirstPanel", "onShow", "(Ljava/lang/Boolean;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "cutoutSwitch", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "colorPicker", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "suppressUiCallback", "Z", "lastUiModeConfig", "Landroid/content/res/Configuration;", "", "lastTones", "Ljava/util/List;", "lastBoundColor", "Ljava/lang/Integer;", "lastEyedropperArgb", "Landroid/graphics/Bitmap;", "lastSubmittedSource", "Landroid/graphics/Bitmap;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaCutoutOptionsPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaCutoutOptionsPanelFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,172:1\n172#2,9:173\n256#3,2:182\n*S KotlinDebug\n*F\n+ 1 MediaCutoutOptionsPanelFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment\n*L\n26#1:173,9\n38#1:182,2\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaCutoutOptionsPanelFragment extends COUIPanelFragment {
    private ColorPickerView colorPicker;
    private COUISwitch cutoutSwitch;

    @Nullable
    private Integer lastBoundColor;

    @Nullable
    private Integer lastEyedropperArgb;

    @Nullable
    private Bitmap lastSubmittedSource;

    @NotNull
    private List<Integer> lastTones = CollectionsKt.emptyList();

    @Nullable
    private Configuration lastUiModeConfig;
    private boolean suppressUiCallback;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/business/creation/category/template/editor/panel/MediaCutoutOptionsPanelFragment;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MediaCutoutOptionsPanelFragment a() {
            return new MediaCutoutOptionsPanelFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$observeVm$1", f = "MediaCutoutOptionsPanelFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$observeVm$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$observeVm$1$1", f = "MediaCutoutOptionsPanelFragment.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$observeVm$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MediaCutoutOptionsPanelFragment this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$observeVm$1$1$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ MediaCutoutOptionsPanelFragment i;

                public a(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment) {
                    this.i = mediaCutoutOptionsPanelFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
                    this.i.suppressUiCallback = true;
                    COUISwitch cOUISwitch = this.i.cutoutSwitch;
                    ColorPickerView colorPickerView = null;
                    if (cOUISwitch == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutoutSwitch");
                        cOUISwitch = null;
                    }
                    cOUISwitch.setChecked(templateImageItem.getCutoutEnabled());
                    boolean cutoutEnabled = templateImageItem.getCutoutEnabled();
                    ColorPickerView colorPickerView2 = this.i.colorPicker;
                    if (colorPickerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                        colorPickerView2 = null;
                    }
                    colorPickerView2.setEnabled(cutoutEnabled);
                    ColorPickerView colorPickerView3 = this.i.colorPicker;
                    if (colorPickerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                        colorPickerView3 = null;
                    }
                    colorPickerView3.setAlpha(cutoutEnabled ? 1.0f : 0.4f);
                    Bitmap origin = templateImageItem.getOrigin();
                    if (origin == null) {
                        origin = templateImageItem.getDofBitmap();
                    }
                    Integer numC = otm.a.c(templateImageItem.getBgColor());
                    if (origin != this.i.lastSubmittedSource) {
                        this.i.lastTones = CollectionsKt.emptyList();
                        ColorPickerView colorPickerView4 = this.i.colorPicker;
                        if (colorPickerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                        } else {
                            colorPickerView = colorPickerView4;
                        }
                        colorPickerView.p0(origin);
                        this.i.lastSubmittedSource = origin;
                    }
                    this.i.bindColorPickerState(numC);
                    this.i.suppressUiCallback = false;
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04411(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment, Continuation<? super C04411> continuation) {
                super(2, continuation);
                this.this$0 = mediaCutoutOptionsPanelFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2) {
                return templateImageItem.getCutoutEnabled() == templateImageItem2.getCutoutEnabled() && Intrinsics.areEqual(templateImageItem.getBgColor(), templateImageItem2.getBgColor()) && templateImageItem.getOrigin() == templateImageItem2.getOrigin() && templateImageItem.getDofBitmap() == templateImageItem2.getDofBitmap();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04411(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(this.this$0.getViewModel().B0()), new Function2() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(MediaCutoutOptionsPanelFragment.AnonymousClass1.C04411.invokeSuspend$lambda$0((TemplateImageItem) obj2, (TemplateImageItem) obj3));
                        }
                    });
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
                return ((C04411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaCutoutOptionsPanelFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = MediaCutoutOptionsPanelFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.STARTED;
                C04411 c04411 = new C04411(MediaCutoutOptionsPanelFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, c04411, this) == coroutine_suspended) {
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

    public MediaCutoutOptionsPanelFragment() {
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(MediaEditViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment$special$$inlined$activityViewModels$default$3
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

    private final void bindViews(View root) {
        View viewFindViewById = root.findViewById(R$id.switch_cutout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cutoutSwitch = (COUISwitch) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R$id.cutout_color_picker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.colorPicker = (ColorPickerView) viewFindViewById2;
        COUISwitch cOUISwitch = this.cutoutSwitch;
        ColorPickerView colorPickerView = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.mnb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MediaCutoutOptionsPanelFragment.bindViews$lambda$1(this.i, compoundButton, z);
            }
        });
        ColorPickerView colorPickerView2 = this.colorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView2 = null;
        }
        colorPickerView2.setOnColorPickedListener(new Function3() { // from class: com.oplus.aiunit.vision.nnb
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MediaCutoutOptionsPanelFragment.bindViews$lambda$2(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        ColorPickerView colorPickerView3 = this.colorPicker;
        if (colorPickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView3 = null;
        }
        colorPickerView3.setOnTonesExtractedListener(new Function1() { // from class: com.oplus.aiunit.vision.onb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaCutoutOptionsPanelFragment.bindViews$lambda$3(this.i, (List) obj);
            }
        });
        ColorPickerView colorPickerView4 = this.colorPicker;
        if (colorPickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView4 = null;
        }
        colorPickerView4.setOnEyedropperColorResolvedListener(new Function1() { // from class: com.oplus.aiunit.vision.pnb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaCutoutOptionsPanelFragment.bindViews$lambda$4(this.i, ((Integer) obj).intValue());
            }
        });
        ColorPickerView colorPickerView5 = this.colorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView5 = null;
        }
        TemplateImageItem originItem = getViewModel().getOriginItem();
        colorPickerView5.setEyedropperPreferDark(!(originItem != null && originItem.isLinkage()));
        ColorPickerView colorPickerView6 = this.colorPicker;
        if (colorPickerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView6 = null;
        }
        colorPickerView6.setEyedropperBitmapProvider(new Function0() { // from class: com.oplus.aiunit.vision.qnb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaCutoutOptionsPanelFragment.bindViews$lambda$5(this.i);
            }
        });
        ColorPickerInvertSampling colorPickerInvertSampling = ColorPickerInvertSampling.a;
        ColorPickerView colorPickerView7 = this.colorPicker;
        if (colorPickerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView7 = null;
        }
        colorPickerInvertSampling.b(colorPickerView7, new Function0() { // from class: com.oplus.aiunit.vision.rnb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaCutoutOptionsPanelFragment.bindViews$lambda$6(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.snb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MediaCutoutOptionsPanelFragment.bindViews$lambda$7(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.tnb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MediaCutoutOptionsPanelFragment.bindViews$lambda$8(this.i));
            }
        });
        ColorPickerView colorPickerView8 = this.colorPicker;
        if (colorPickerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
        } else {
            colorPickerView = colorPickerView8;
        }
        colorPickerView.m0(true, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViews$lambda$1(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (mediaCutoutOptionsPanelFragment.suppressUiCallback) {
            return;
        }
        MediaEditViewModel viewModel = mediaCutoutOptionsPanelFragment.getViewModel();
        COUISwitch cOUISwitch = mediaCutoutOptionsPanelFragment.cutoutSwitch;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutSwitch");
            cOUISwitch = null;
        }
        viewModel.I0(cOUISwitch.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$2(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment, int i, int i2, int i3) {
        if (mediaCutoutOptionsPanelFragment.suppressUiCallback) {
            return Unit.INSTANCE;
        }
        mediaCutoutOptionsPanelFragment.getViewModel().t1(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$3(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment, List tones) {
        Intrinsics.checkNotNullParameter(tones, "tones");
        mediaCutoutOptionsPanelFragment.lastTones = tones;
        mediaCutoutOptionsPanelFragment.bindColorPickerState(mediaCutoutOptionsPanelFragment.lastBoundColor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViews$lambda$4(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment, int i) {
        mediaCutoutOptionsPanelFragment.lastEyedropperArgb = Integer.valueOf(i);
        mediaCutoutOptionsPanelFragment.bindColorPickerState(mediaCutoutOptionsPanelFragment.lastBoundColor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap bindViews$lambda$5(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment) {
        Bitmap origin;
        TemplateImageItem value = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null && (origin = value.getOrigin()) != null) {
            return origin;
        }
        TemplateImageItem value2 = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value2 != null) {
            return value2.getDofBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap bindViews$lambda$6(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment) {
        Bitmap origin;
        TemplateImageItem value = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null && (origin = value.getOrigin()) != null) {
            return origin;
        }
        TemplateImageItem value2 = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value2 != null) {
            return value2.getDofBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bindViews$lambda$7(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment) {
        TemplateImageItem value = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null) {
            return value.getWidthPx();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bindViews$lambda$8(MediaCutoutOptionsPanelFragment mediaCutoutOptionsPanelFragment) {
        TemplateImageItem value = mediaCutoutOptionsPanelFragment.getViewModel().B0().getValue();
        if (value != null) {
            return value.getHeightPx();
        }
        return 1;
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
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.setPadding(0, viewGroup.getPaddingTop(), 0, viewGroup.getPaddingBottom());
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(requireContext());
        int i = R$layout.watch_face_fragment_image_cutout_options_panel;
        View contentView2 = getContentView();
        Intrinsics.checkNotNull(contentView2, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) contentView2, false);
        View contentView3 = getContentView();
        ViewGroup viewGroup2 = contentView3 instanceof ViewGroup ? (ViewGroup) contentView3 : null;
        if (viewGroup2 != null) {
            viewGroup2.addView(viewInflate);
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
