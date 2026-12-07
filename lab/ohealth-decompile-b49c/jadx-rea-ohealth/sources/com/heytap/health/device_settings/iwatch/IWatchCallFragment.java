package com.heytap.health.device_settings.iwatch;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.device_settings.iwatch.IWatchCallFragment;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.p0a;
import com.support.card.R$dimen;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0015¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000e*\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/device_settings/iwatch/IWatchCallFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/device_settings/iwatch/IWatchCallViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "preferenceScreen", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "onCreateAdapter", "(Landroidx/preference/PreferenceScreen;)Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Lcom/heytap/health/device_settings/iwatch/IWatchCallFragment$Decoration;", "q", "Lkotlin/Lazy;", "L0", "()Lcom/heytap/health/device_settings/iwatch/IWatchCallFragment$Decoration;", "itemDecoration", "Decoration", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIWatchCallActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IWatchCallActivity.kt\ncom/heytap/health/device_settings/iwatch/IWatchCallFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,113:1\n107#2,7:114\n*S KotlinDebug\n*F\n+ 1 IWatchCallActivity.kt\ncom/heytap/health/device_settings/iwatch/IWatchCallFragment\n*L\n72#1:114,7\n*E\n"})
/* loaded from: classes10.dex */
public final class IWatchCallFragment extends BasicPreferenceFragment<IWatchCallViewModel> {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy itemDecoration = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jy9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IWatchCallFragment.M0();
        }
    });

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0011\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/device_settings/iwatch/IWatchCallFragment$Decoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroidx/preference/PreferenceGroupAdapter;", "adapter", "<init>", "(Landroidx/preference/PreferenceGroupAdapter;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/preference/PreferenceGroupAdapter;", "getAdapter", "()Landroidx/preference/PreferenceGroupAdapter;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SuppressLint({"RestrictedApi"})
    public static final class Decoration extends RecyclerView.ItemDecoration {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public PreferenceGroupAdapter adapter;

        /* JADX WARN: Multi-variable type inference failed */
        public Decoration() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final void a(@Nullable PreferenceGroupAdapter preferenceGroupAdapter) {
            this.adapter = preferenceGroupAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            PreferenceGroupAdapter preferenceGroupAdapter = this.adapter;
            if ((preferenceGroupAdapter != null ? preferenceGroupAdapter.getItem(childAdapterPosition) : null) instanceof COUICardInstructionPreference) {
                Resources resources = view.getContext().getResources();
                int i = R$dimen.coui_component_card_entrance_large_horizontal_margin;
                outRect.left = resources.getDimensionPixelSize(i);
                outRect.right = resources.getDimensionPixelSize(i);
            }
        }

        public Decoration(@Nullable PreferenceGroupAdapter preferenceGroupAdapter) {
            this.adapter = preferenceGroupAdapter;
        }

        public /* synthetic */ Decoration(PreferenceGroupAdapter preferenceGroupAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : preferenceGroupAdapter);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 IWatchCallActivity.kt\ncom/heytap/health/device_settings/iwatch/IWatchCallFragment\n*L\n1#1,130:1\n200#2:131\n72#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            Intrinsics.checkNotNull(bool);
            bool.booleanValue();
            return bool;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public b(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.i = cOUISwitchLoadingPreference;
        }

        public final void a(Boolean bool) {
            this.i.j();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.i;
            Intrinsics.checkNotNull(bool);
            cOUISwitchLoadingPreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Decoration M0() {
        return new Decoration(null, 1, 0 == true ? 1 : 0);
    }

    public static final Unit P0(final IWatchCallFragment iWatchCallFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.u2(iWatchCallFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ny9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IWatchCallFragment.Q0(this.i, (COUICardInstructionPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q0(IWatchCallFragment iWatchCallFragment, COUICardInstructionPreference instruction) {
        Intrinsics.checkNotNullParameter(instruction, "$this$instruction");
        ArrayList arrayList = new ArrayList();
        Integer[] numArr = {Integer.valueOf(R$drawable.settings_iwatch_callswitch)};
        String string = iWatchCallFragment.getString(R$string.settings_iwatch_callswitch_tips);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new p0a(numArr, "", string));
        instruction.r(arrayList);
        return Unit.INSTANCE;
    }

    public static final Unit R0(final IWatchCallFragment iWatchCallFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(iWatchCallFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.my9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IWatchCallFragment.S0(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit S0(final IWatchCallFragment iWatchCallFragment, final HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.device_settings_iwatch_callitem);
        LiveData<Y> liveDataX = iWatchCallFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new IWatchCallFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        iWatchCallFragment.m7(switchLoading, new Function1() { // from class: com.oplus.aiunit.vision.oy9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IWatchCallFragment.T0(this.i, switchLoading, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit T0(IWatchCallFragment iWatchCallFragment, HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iWatchCallFragment), null, null, new IWatchCallFragment$showScreen$2$1$2$1(hCOUISwitchLoadingPreference, null), 3, null);
        return Unit.INSTANCE;
    }

    public final Decoration L0() {
        return (Decoration) this.itemDecoration.getValue();
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    @SuppressLint({"RestrictedApi"})
    @NotNull
    public RecyclerView.Adapter<?> onCreateAdapter(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "preferenceScreen");
        PreferenceGroupAdapter preferenceGroupAdapter = new PreferenceGroupAdapter(preferenceScreen);
        L0().a(preferenceGroupAdapter);
        return preferenceGroupAdapter;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView listView = getListView();
        listView.setItemViewCacheSize(0);
        listView.addItemDecoration(L0());
        listView.setPadding(0, 0, 0, listView.getResources().getDimensionPixelSize(R$dimen.coui_component_card_entrance_last_bottom_margin));
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ky9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IWatchCallFragment.P0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ly9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IWatchCallFragment.R0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
