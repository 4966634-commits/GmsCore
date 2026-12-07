package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerTabViewModel;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.afl;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jfl;
import com.oplus.aiunit.vision.lfl;
import com.oplus.aiunit.vision.ode;
import com.oplus.aiunit.vision.rel;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J!\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "W0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "itemData", "X0", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", "", "position", "spanIndex", "itemSpacingPx", "titleTopPx", "Landroid/graphics/Rect;", "b1", "(IIII)Landroid/graphics/Rect;", "V0", "a1", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "U0", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel;", "stickerViewModel", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "recvAdapter", "", "n", "Ljava/util/List;", "currentUiItems", "", "o", "Z", "hasRecent", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n172#2,9:204\n200#3:213\n200#3:215\n200#3:216\n1#4:214\n*S KotlinDebug\n*F\n+ 1 StickerTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment\n*L\n39#1:204,9\n48#1:213\n142#1:215\n148#1:216\n*E\n"})
/* loaded from: classes2.dex */
public final class StickerTabFragment extends BaseTemplateTabFragment implements OnViewClickListener<JViewBean> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy stickerViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public JVBrecvAdapter<JViewBean> recvAdapter;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public List<? extends JViewBean> currentUiItems;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean hasRecent;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment;", "TAG", "Ljava/lang/String;", "", "MAX_STICKER_COUNT", "I", "SPAN_COUNT", "", "ITEM_SPACING_DP", UserInfo.SEX_FEMALE, "TITLE_TOP_MARGIN_WITH_RECENT_DP", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StickerTabFragment a(@NotNull String title, @NotNull String elementId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            StickerTabFragment stickerTabFragment = new StickerTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            stickerTabFragment.setArguments(bundle);
            return stickerTabFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/StickerTabFragment$b", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements zde.f {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            StickerTabFragment.this.U0().B(true);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public StickerTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_sticker);
        final Function0 function0 = null;
        this.stickerViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(StickerTabViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment$special$$inlined$activityViewModels$default$3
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
        this.currentUiItems = CollectionsKt.emptyList();
    }

    private final void W0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new StickerTabFragment$observeUiItemsForAdapter$1(this, null), 3, null);
    }

    public static final Rect Z0(StickerTabFragment stickerTabFragment, int i, int i2, int i3, int i4) {
        return stickerTabFragment.b1(i3, i4, i, i2);
    }

    public final StickerTabViewModel U0() {
        return (StickerTabViewModel) this.stickerViewModel.getValue();
    }

    public final void V0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new StickerTabFragment$observePermissionEffect$1(this, null), 3, null);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@NotNull View view, @NotNull JViewBean itemData) {
        List<StickerSnapshot> listB;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (F0()) {
            return;
        }
        jfl jflVar = (jfl) (!(itemData instanceof jfl) ? null : itemData);
        if (jflVar != null) {
            if (jflVar.getNeedPermission()) {
                U0().C();
                return;
            }
            return;
        }
        if (!(itemData instanceof afl)) {
            itemData = null;
        }
        afl aflVar = (afl) itemData;
        if (aflVar == null) {
            return;
        }
        StickerSnapshot snapshot = aflVar.getSnapshot();
        TemplateStickerLayer sticker = p0().g1().getValue().getSticker();
        int size = (sticker == null || (listB = sticker.b()) == null) ? 0 : listB.size();
        hnp.d("StickerTabFragment", "onStickerClick id=" + snapshot.getId() + "  sticker size:" + size);
        if (size >= 15) {
            xt7.m(getString(R$string.watch_face_sticker_limit_max, 15));
        } else {
            U0().v(snapshot);
        }
    }

    public final void a1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        ode.a(appCompatActivity, 6, new b(), true);
    }

    public final Rect b1(int position, int spanIndex, int itemSpacingPx, int titleTopPx) {
        JViewBean jViewBean = (JViewBean) CollectionsKt.getOrNull(this.currentUiItems, position);
        if (jViewBean instanceof afl) {
            return new Rect((spanIndex * itemSpacingPx) / 5, itemSpacingPx, itemSpacingPx - (((spanIndex + 1) * itemSpacingPx) / 5), 0);
        }
        if (!(jViewBean instanceof lfl)) {
            return jViewBean instanceof jfl ? new Rect(0, 0, 0, 0) : new Rect(0, 0, 0, 0);
        }
        if (((lfl) jViewBean).getRecent() || !this.hasRecent) {
            titleTopPx = 0;
        }
        return new Rect(0, titleTopPx, 0, 0);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final int iB = w0h.b(5.0f);
        final int iB2 = w0h.b(16.0f);
        if (!(view instanceof COUIRecyclerView)) {
            view = null;
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) view;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setOverScrollEnable(false);
            cOUIRecyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 5));
            cOUIRecyclerView.addItemDecoration(new rel(5, new Function2() { // from class: com.oplus.aiunit.vision.ifl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StickerTabFragment.Z0(this.i, iB, iB2, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            }));
            JVBrecvAdapter<JViewBean> jVBrecvAdapter = new JVBrecvAdapter<>(new ArrayList(), this);
            cOUIRecyclerView.setAdapter(jVBrecvAdapter);
            this.recvAdapter = jVBrecvAdapter;
        }
        W0();
        V0();
    }
}
