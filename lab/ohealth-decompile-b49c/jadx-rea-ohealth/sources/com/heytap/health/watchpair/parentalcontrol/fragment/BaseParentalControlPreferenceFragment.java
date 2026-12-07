package com.heytap.health.watchpair.parentalcontrol.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.Preference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.preference.HealthGreyPreferenceCategory;
import com.heytap.health.watchpair.R$xml;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.support.preference.R$layout;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010&\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010/\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\u001a\u00102\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u001a\u00105\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u0014\u00107\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u0010)R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010D\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010)\u001a\u0004\bA\u0010+\"\u0004\bB\u0010CR\"\u0010H\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010)\u001a\u0004\bF\u0010+\"\u0004\bG\u0010C¨\u0006I"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "rootKey", "onCreatePreferences", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateRecyclerView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onDestroy", "p0", "j0", "Lcom/heytap/health/preference/HealthGreyPreferenceCategory;", "preferenceCategory", "h0", "(Lcom/heytap/health/preference/HealthGreyPreferenceCategory;)V", "Lcom/oplus/aiunit/vision/k8e;", "itemBean", "Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;", "itemPreference", "", "isCheck", "i0", "(Lcom/oplus/aiunit/vision/k8e;Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;Z)V", "k", "Ljava/lang/String;", "m0", "()Ljava/lang/String;", "PREFERENCE_ENABLE", CmcdData.STREAM_TYPE_LIVE, "getPREFERENCE_ENABLE_TIPS", "PREFERENCE_ENABLE_TIPS", CmcdData.OBJECT_TYPE_MANIFEST, "l0", "PREFERENCE_APPLIST", "n", "getPREFERENCE_APPLIST_HEAD", "PREFERENCE_APPLIST_HEAD", "o", "TAG", "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", TtmlNode.TAG_P, "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "n0", "()Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "o0", "(Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;)V", "viewmodel", "q", "k0", "setMac", "(Ljava/lang/String;)V", IDeviceEvent.FLAG_MAC, "r", "getModel", "setModel", "model", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseParentalControlPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseParentalControlPreferenceFragment.kt\ncom/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1869#2,2:141\n*S KotlinDebug\n*F\n+ 1 BaseParentalControlPreferenceFragment.kt\ncom/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment\n*L\n94#1:141,2\n*E\n"})
/* loaded from: classes2.dex */
public class BaseParentalControlPreferenceFragment extends COUIPreferenceFragment {

    /* renamed from: p, reason: from kotlin metadata */
    public ParentalControlViewModel viewmodel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String PREFERENCE_ENABLE = "preference_enable";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String PREFERENCE_ENABLE_TIPS = "preference_enable_tips";

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String PREFERENCE_APPLIST = "preference_applist";

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String PREFERENCE_APPLIST_HEAD = "preference_applist_head";

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "BaseParentalControlPreferenceFragment";

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String mac = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String model = "";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public final /* synthetic */ ParentalControlsItemBean b;
        public final /* synthetic */ COUISwitchLoadingPreference c;

        public b(ParentalControlsItemBean parentalControlsItemBean, COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.b = parentalControlsItemBean;
            this.c = cOUISwitchLoadingPreference;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            BaseParentalControlPreferenceFragment.this.i0(this.b, this.c, !r3.isChecked());
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static final Unit q0(BaseParentalControlPreferenceFragment baseParentalControlPreferenceFragment, List list) {
        gp4.a(baseParentalControlPreferenceFragment.TAG, "getAppListLiveData " + list);
        baseParentalControlPreferenceFragment.j0();
        Preference preference = (HealthGreyPreferenceCategory) baseParentalControlPreferenceFragment.getPreferenceScreen().findPreference(baseParentalControlPreferenceFragment.PREFERENCE_APPLIST);
        if (preference != null) {
            baseParentalControlPreferenceFragment.getPreferenceScreen().removePreference(preference);
        }
        HealthGreyPreferenceCategory healthGreyPreferenceCategory = new HealthGreyPreferenceCategory(baseParentalControlPreferenceFragment.requireContext(), null);
        healthGreyPreferenceCategory.setIconSpaceReserved(false);
        healthGreyPreferenceCategory.setKey(baseParentalControlPreferenceFragment.PREFERENCE_APPLIST);
        baseParentalControlPreferenceFragment.h0(healthGreyPreferenceCategory);
        baseParentalControlPreferenceFragment.getPreferenceScreen().addPreference(healthGreyPreferenceCategory);
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParentalControlsItemBean parentalControlsItemBean = (ParentalControlsItemBean) it.next();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = new COUISwitchLoadingPreference(baseParentalControlPreferenceFragment.requireContext());
            cOUISwitchLoadingPreference.setChecked(parentalControlsItemBean.getEnable());
            cOUISwitchLoadingPreference.setEnabled(parentalControlsItemBean.getAvailable());
            cOUISwitchLoadingPreference.setTitle(parentalControlsItemBean.getAppName());
            cOUISwitchLoadingPreference.setOnLoadingStateChangedListener(baseParentalControlPreferenceFragment.new b(parentalControlsItemBean, cOUISwitchLoadingPreference));
            healthGreyPreferenceCategory.addPreference(cOUISwitchLoadingPreference);
        }
        return Unit.INSTANCE;
    }

    @CallSuper
    public void h0(@NotNull HealthGreyPreferenceCategory preferenceCategory) {
        Intrinsics.checkNotNullParameter(preferenceCategory, "preferenceCategory");
    }

    @CallSuper
    public void i0(@NotNull ParentalControlsItemBean itemBean, @NotNull COUISwitchLoadingPreference itemPreference, boolean isCheck) {
        Intrinsics.checkNotNullParameter(itemBean, "itemBean");
        Intrinsics.checkNotNullParameter(itemPreference, "itemPreference");
    }

    @CallSuper
    public void j0() {
    }

    @NotNull
    /* renamed from: k0, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    /* renamed from: l0, reason: from getter */
    public final String getPREFERENCE_APPLIST() {
        return this.PREFERENCE_APPLIST;
    }

    @NotNull
    /* renamed from: m0, reason: from getter */
    public final String getPREFERENCE_ENABLE() {
        return this.PREFERENCE_ENABLE;
    }

    @NotNull
    public final ParentalControlViewModel n0() {
        ParentalControlViewModel parentalControlViewModel = this.viewmodel;
        if (parentalControlViewModel != null) {
            return parentalControlViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewmodel");
        return null;
    }

    public final void o0(@NotNull ParentalControlViewModel parentalControlViewModel) {
        Intrinsics.checkNotNullParameter(parentalControlViewModel, "<set-?>");
        this.viewmodel = parentalControlViewModel;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        gp4.d(getClass().getSimpleName(), "onCreate " + hashCode());
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        addPreferencesFromResource(R$xml.parental_controls_preference);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    @NotNull
    public RecyclerView onCreateRecyclerView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = inflater.inflate(R$layout.coui_preference_recyclerview, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.recyclerview.widget.COUIRecyclerView");
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate;
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(onCreateLayoutManager());
        cOUIRecyclerView.setPadding(0, 0, 0, oth.a(jf8.a(), 16.0f));
        cc2.c(cOUIRecyclerView, false);
        return cOUIRecyclerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        gp4.d(getClass().getSimpleName(), "onDestroy " + hashCode());
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        gp4.d(getClass().getSimpleName(), "onDestroyView " + hashCode());
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("settingsDeviceMac", "")) == null) {
            string = "";
        }
        this.mac = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("settingsDeviceMacType", "")) != null) {
            str = string2;
        }
        this.model = str;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        o0((ParentalControlViewModel) ViewModelProviders.of((FragmentActivity) context, new ParentalControlViewModel.ParentalControlViewModelFactory(this.mac, this.model)).get(ParentalControlViewModel.class));
    }

    public final void p0() {
        n0().o().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.oplus.aiunit.vision.uc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseParentalControlPreferenceFragment.q0(this.i, (List) obj);
            }
        }));
    }
}
