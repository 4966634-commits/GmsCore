package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.FrameSlotListItem;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001(B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "W0", "S0", "T0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "itemData", "U0", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "R0", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabViewModel;", "frameViewModel", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "recvAdapter", "Lkotlinx/coroutines/channels/Channel;", "Lcom/oplus/aiunit/vision/itm;", "n", "Lkotlinx/coroutines/channels/Channel;", "frameRequests", "Lkotlinx/coroutines/Job;", "o", "Lkotlinx/coroutines/Job;", "frameApplyJob", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,187:1\n106#2,15:188\n200#3:203\n200#3:204\n*S KotlinDebug\n*F\n+ 1 FrameTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment\n*L\n46#1:188,15\n55#1:203\n64#1:204\n*E\n"})
/* loaded from: classes2.dex */
public final class FrameTabFragment extends BaseTemplateTabFragment implements ViewDsl, OnViewClickListener<JViewBean> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy frameViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public JVBrecvAdapter<JViewBean> recvAdapter;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Channel<TemplateFrameItem> frameRequests;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Job frameApplyJob;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabFragment;", "TAG", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FrameTabFragment a(@NotNull String title, @NotNull String elementId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            FrameTabFragment frameTabFragment = new FrameTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            frameTabFragment.setArguments(bundle);
            return frameTabFragment;
        }

        public Companion() {
        }
    }

    public FrameTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_image);
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function02 = null;
        this.frameViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(FrameTabViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m4732viewModels$lambda1(lazy).getStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function03 = function02;
                if (function03 != null && (creationExtras = (CreationExtras) function03.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM4732viewModels$lambda1 = FragmentViewModelLazyKt.m4732viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM4732viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM4732viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM4732viewModels$lambda1 = FragmentViewModelLazyKt.m4732viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM4732viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM4732viewModels$lambda1 : null;
                if (hasDefaultViewModelProviderFactory != null && (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) != null) {
                    return defaultViewModelProviderFactory;
                }
                ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory2;
            }
        });
        this.frameRequests = ChannelKt.Channel$default(-1, null, null, 6, null);
    }

    public static final Unit V0(FrameTabFragment frameTabFragment, COUIRecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "$this$recycleView");
        frameTabFragment.pading(recycleView, w0h.b(15.0f), w0h.b(10.0f), w0h.b(15.0f), w0h.b(100.0f));
        recycleView.setNestedScrollingEnabled(true);
        recycleView.setOverScrollEnable(false);
        recycleView.setOverScrollMode(2);
        recycleView.setLayoutManager(new GridLayoutManager(frameTabFragment.requireActivity(), Math.max(1, MathKt.roundToInt(((oth.e(frameTabFragment.requireActivity()) - w0h.b(40.0f)) + w0h.b(2.0f)) / (w0h.b(108.0f) + w0h.b(2.0f))))));
        RecyclerView.Adapter adapter = recycleView.getAdapter();
        if (!(adapter instanceof JVBrecvAdapter)) {
            adapter = null;
        }
        frameTabFragment.recvAdapter = (JVBrecvAdapter) adapter;
        return Unit.INSTANCE;
    }

    public final FrameTabViewModel R0() {
        return (FrameTabViewModel) this.frameViewModel.getValue();
    }

    public final void S0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new FrameTabFragment$observeStateForViewModel$1(this, null), 3, null);
    }

    public final void T0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new FrameTabFragment$observeUiItemsForAdapter$1(this, null), 3, null);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@NotNull View view, @NotNull JViewBean itemData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (F0()) {
            return;
        }
        FrameSlotListItem frameSlotListItem = itemData instanceof FrameSlotListItem ? (FrameSlotListItem) itemData : null;
        if (frameSlotListItem == null || frameSlotListItem.getIsSelected()) {
            return;
        }
        R0().p(frameSlotListItem.getItem());
        this.frameRequests.mo6364trySendJP2dKIU(frameSlotListItem.getItem());
        hnp.a("FrameTabFragment", "onFrameSelected id=" + frameSlotListItem.getItem().getId() + " relatedId=" + frameSlotListItem.getItem().getRelatedId());
    }

    public final void W0() {
        Job job = this.frameApplyJob;
        if (job == null || !job.isActive()) {
            this.frameApplyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FrameTabFragment$startFrameApplyConsumer$1(this, null), 3, null);
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.layout_template_image_content);
        if (!(viewFindViewById instanceof LinearLayout)) {
            viewFindViewById = null;
        }
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        if (linearLayout != null) {
            linearLayout.setClipToPadding(false);
            recycleView(linearLayout, new ArrayList(), this, new Function1() { // from class: com.oplus.aiunit.vision.t78
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FrameTabFragment.V0(this.i, (COUIRecyclerView) obj);
                }
            });
        }
        S0();
        T0();
        W0();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> function1) {
        super.recycleView(viewGroup, list, onViewClickListener, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
