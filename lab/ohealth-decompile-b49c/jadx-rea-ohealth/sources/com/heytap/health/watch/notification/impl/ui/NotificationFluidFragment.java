package com.heytap.health.watch.notification.impl.ui;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.heytap.health.watch.notification.c;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.ui.NotificationFluidFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.FluidAppItem;
import com.oplus.aiunit.vision.NotificationFluidUIBean;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.p0a;
import com.support.card.R$dimen;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0015¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0015*\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "preferenceScreen", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "onCreateAdapter", "(Landroidx/preference/PreferenceScreen;)Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateRecyclerView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "w0", "(Landroidx/preference/PreferenceScreen;)V", "", "q", "Ljava/lang/String;", "tag", "Landroidx/preference/PreferenceGroupAdapter;", "r", "Landroidx/preference/PreferenceGroupAdapter;", "adapter", "Lcom/heytap/health/watch/notification/impl/ui/Decoration;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "L0", "()Lcom/heytap/health/watch/notification/impl/ui/Decoration;", "itemDecoration", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationFluidActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1#2:257\n1869#3,2:258\n*S KotlinDebug\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidFragment\n*L\n120#1:258,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationFluidFragment extends BasicPreferenceFragment<NotificationFluidViewModel> {

    /* renamed from: r, reason: from kotlin metadata */
    @SuppressLint({"RestrictedApi"})
    @Nullable
    public PreferenceGroupAdapter adapter;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_NotificationFluidFragment";

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy itemDecoration = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sxc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationFluidFragment.M0();
        }
    });

    public static final Decoration M0() {
        return new Decoration(null, 1, null);
    }

    public static final Unit P0(NotificationFluidUIBean notificationFluidUIBean, final NotificationFluidFragment notificationFluidFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        for (final FluidAppItem fluidAppItem : notificationFluidUIBean.a()) {
            PrefDsl.F9(notificationFluidFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.wxc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotificationFluidFragment.Q0(fluidAppItem, notificationFluidFragment, (HCOUISwitchLoadingPreference) obj);
                }
            }, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Q0(final FluidAppItem fluidAppItem, NotificationFluidFragment notificationFluidFragment, final HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(fluidAppItem.getAppName());
        Drawable icon = fluidAppItem.getIcon();
        if (icon != null) {
            switchLoading.setIcon(icon);
        }
        switchLoading.setChecked(fluidAppItem.getState());
        notificationFluidFragment.m7(switchLoading, new Function1() { // from class: com.oplus.aiunit.vision.xxc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationFluidFragment.R0(fluidAppItem, switchLoading, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit R0(FluidAppItem fluidAppItem, HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        hnh.m("NTF_SP").D(com.heytap.health.watch.notification.impl.whitelist.a.a.j(fluidAppItem.getPkg()), !hCOUISwitchLoadingPreference.isChecked());
        if (hCOUISwitchLoadingPreference.isChecked()) {
            c.a.a(fluidAppItem.getPkg());
        }
        hCOUISwitchLoadingPreference.o(true);
        return Unit.INSTANCE;
    }

    public static final Unit S0(final NotificationFluidFragment notificationFluidFragment, final NotificationFluidUIBean notificationFluidUIBean, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.u2(notificationFluidFragment, category, "fluid_header", false, new Function1() { // from class: com.oplus.aiunit.vision.vxc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationFluidFragment.T0(notificationFluidUIBean, notificationFluidFragment, (COUICardInstructionPreference) obj);
            }
        }, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit T0(NotificationFluidUIBean notificationFluidUIBean, NotificationFluidFragment notificationFluidFragment, COUICardInstructionPreference instruction) {
        Intrinsics.checkNotNullParameter(instruction, "$this$instruction");
        ArrayList arrayList = new ArrayList();
        Integer[] numArr = {Integer.valueOf(notificationFluidUIBean.getTipImageRes())};
        String string = notificationFluidFragment.getString(R$string.notification_fluid_tips_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new p0a(numArr, "", string));
        instruction.r(arrayList);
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
        this.adapter = preferenceGroupAdapter;
        L0().a(preferenceGroupAdapter);
        return preferenceGroupAdapter;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    @NotNull
    public RecyclerView onCreateRecyclerView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView recyclerViewOnCreateRecyclerView = super.onCreateRecyclerView(inflater, parent, savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(recyclerViewOnCreateRecyclerView, "onCreateRecyclerView(...)");
        if (recyclerViewOnCreateRecyclerView instanceof COUIRecyclerView) {
            ((COUIRecyclerView) recyclerViewOnCreateRecyclerView).setDispatchEventWhileScrolling(true);
        }
        return recyclerViewOnCreateRecyclerView;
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
        final NotificationFluidUIBean notificationFluidUIBeanX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.txc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationFluidFragment.S0(this.i, notificationFluidUIBeanX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.uxc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationFluidFragment.P0(notificationFluidUIBeanX, this, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
