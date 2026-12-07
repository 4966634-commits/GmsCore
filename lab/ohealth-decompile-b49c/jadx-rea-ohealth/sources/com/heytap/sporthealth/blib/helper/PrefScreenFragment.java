package com.heytap.sporthealth.blib.helper;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.PrefScreenFragment;
import com.heytap.sporthealth.blib.helper.a;
import com.oplus.aiunit.vision.cue;
import com.oplus.aiunit.vision.gse;
import com.oplus.aiunit.vision.xse;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/PrefScreenFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "k0", "()Ljava/lang/String;", "rootKey", "", "onCreatePreferences", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Lcom/heytap/sporthealth/blib/helper/PreViewModel;", "o", "Lkotlin/Lazy;", "A0", "()Lcom/heytap/sporthealth/blib/helper/PreViewModel;", "vm", TtmlNode.TAG_P, "Companion", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preferences.kt\ncom/heytap/sporthealth/blib/helper/PrefScreenFragment\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n75#2,13:166\n1869#3,2:179\n1869#3,2:181\n*S KotlinDebug\n*F\n+ 1 Preferences.kt\ncom/heytap/sporthealth/blib/helper/PrefScreenFragment\n*L\n87#1:166,13\n108#1:179,2\n103#1:181,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PrefScreenFragment extends COUIPreferenceWithAppbarFragment implements PrefDsl {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fue
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PrefScreenFragment.R0(this.i);
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/PrefScreenFragment$Companion;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "context", "", DBHealthReviewPlan.TITLE, "Lcom/oplus/aiunit/vision/cue;", "prefScreen", "Lcom/heytap/sporthealth/blib/helper/PrefScreenFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/appcompat/app/AppCompatActivity;ILcom/oplus/aiunit/vision/cue;)Lcom/heytap/sporthealth/blib/helper/PrefScreenFragment;", "Lcom/heytap/sporthealth/blib/helper/PreViewModel;", "vm", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preferences.kt\ncom/heytap/sporthealth/blib/helper/PrefScreenFragment$Companion\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,165:1\n75#2,13:166\n*S KotlinDebug\n*F\n+ 1 Preferences.kt\ncom/heytap/sporthealth/blib/helper/PrefScreenFragment$Companion\n*L\n80#1:166,13\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final PreViewModel b(Lazy<PreViewModel> lazy) {
            return lazy.getValue();
        }

        @NotNull
        public final PrefScreenFragment a(@NotNull final AppCompatActivity context, int title, @NotNull cue prefScreen) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(prefScreen, "prefScreen");
            final Function0 function0 = null;
            ViewModelLazy viewModelLazy = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PreViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$Companion$get$$inlined$viewModels$default$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ViewModelStore invoke() {
                    return context.getStore();
                }
            }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$Companion$get$$inlined$viewModels$default$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ViewModelProvider.Factory invoke() {
                    return context.getDefaultViewModelProviderFactory();
                }
            }, new Function0<CreationExtras>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$Companion$get$$inlined$viewModels$default$3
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
                    return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? context.getDefaultViewModelCreationExtras() : creationExtras;
                }
            });
            b(viewModelLazy).r(title);
            b(viewModelLazy).p(prefScreen);
            return new PrefScreenFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sporthealth/blib/helper/PrefScreenFragment$a", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements COUISwitch.d {
        public final /* synthetic */ Function2<COUISwitchLoadingPreference, Boolean, Unit> a;
        public final /* synthetic */ HCOUISwitchLoadingPreference b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super COUISwitchLoadingPreference, ? super Boolean, Unit> function2, HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference) {
            this.a = function2;
            this.b = hCOUISwitchLoadingPreference;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            Function2<COUISwitchLoadingPreference, Boolean, Unit> function2 = this.a;
            HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference = this.b;
            function2.invoke(hCOUISwitchLoadingPreference, Boolean.valueOf(hCOUISwitchLoadingPreference.isChecked()));
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static final Unit B0(final PrefScreenFragment prefScreenFragment, PreferenceScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "$this$screen");
        for (final xse xseVar : prefScreenFragment.A0().getPrefScreen().a()) {
            PrefDsl.c5(prefScreenFragment, screen, false, new Function1() { // from class: com.oplus.aiunit.vision.hue
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefScreenFragment.D0(xseVar, prefScreenFragment, (HCOUIPreferenceCategory) obj);
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit D0(xse xseVar, PrefScreenFragment prefScreenFragment, final HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        Integer title = xseVar.getTitle();
        if (title != null) {
            category.setTitle(title.intValue());
        }
        for (final com.heytap.sporthealth.blib.helper.a aVar : xseVar.b()) {
            if (aVar instanceof a.C0469a) {
                PrefDsl.F5(prefScreenFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.iue
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PrefScreenFragment.I0(aVar, (HCOUIJumpPreference) obj);
                    }
                }, 1, null);
            } else if (aVar instanceof a.b) {
                PrefDsl.N6(prefScreenFragment, category, ((a.b) aVar).getLayout(), false, new Function1() { // from class: com.oplus.aiunit.vision.jue
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PrefScreenFragment.M0(aVar, category, (ViewGroup) obj);
                    }
                }, 2, null);
            } else if (aVar instanceof a.c) {
                PrefDsl.r3(prefScreenFragment, category, ((a.c) aVar).getKey(), false, new Function1() { // from class: com.oplus.aiunit.vision.kue
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PrefScreenFragment.F0(aVar, (HCOUISwitchPreference) obj);
                    }
                }, 2, null);
            } else {
                if (!(aVar instanceof a.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                PrefDsl.F9(prefScreenFragment, category, ((a.d) aVar).getKey(), false, new Function1() { // from class: com.oplus.aiunit.vision.lue
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PrefScreenFragment.H0(aVar, (HCOUISwitchLoadingPreference) obj);
                    }
                }, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit F0(com.heytap.sporthealth.blib.helper.a aVar, final HCOUISwitchPreference hCOUISwitchPreference) {
        Intrinsics.checkNotNullParameter(hCOUISwitchPreference, "$this$switch");
        a.c cVar = (a.c) aVar;
        Function1<COUISwitchPreference, Unit> function1A = cVar.a();
        if (function1A != null) {
            function1A.invoke(hCOUISwitchPreference);
        }
        hCOUISwitchPreference.setTitle(cVar.getTitle());
        final Function2<COUISwitchPreference, Boolean, Unit> function2C = cVar.c();
        if (function2C != null) {
            hCOUISwitchPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.mue
                @Override // androidx.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return PrefScreenFragment.G0(function2C, hCOUISwitchPreference, preference, obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final boolean G0(Function2 function2, HCOUISwitchPreference hCOUISwitchPreference, Preference preference, Object obj) {
        function2.invoke(hCOUISwitchPreference, Boolean.valueOf(Boolean.parseBoolean(obj.toString())));
        return true;
    }

    public static final Unit H0(com.heytap.sporthealth.blib.helper.a aVar, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        a.d dVar = (a.d) aVar;
        Function1<COUISwitchLoadingPreference, Unit> function1A = dVar.a();
        if (function1A != null) {
            function1A.invoke(switchLoading);
        }
        switchLoading.setTitle(dVar.getTitle());
        Function2<COUISwitchLoadingPreference, Boolean, Unit> function2C = dVar.c();
        if (function2C != null) {
            switchLoading.setOnLoadingStateChangedListener(new a(function2C, switchLoading));
        }
        return Unit.INSTANCE;
    }

    public static final Unit I0(final com.heytap.sporthealth.blib.helper.a aVar, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        a.C0469a c0469a = (a.C0469a) aVar;
        Function1<COUIJumpPreference, Unit> function1A = c0469a.a();
        if (function1A != null) {
            function1A.invoke(jump);
        }
        jump.setTitle(c0469a.getTitle());
        Integer iconRes = c0469a.getIconRes();
        if (iconRes != null) {
            jump.setIcon(iconRes.intValue());
        }
        jump.setOnPreciseClickListener(new gse.c() { // from class: com.oplus.aiunit.vision.eue
            @Override // com.oplus.aiunit.vision.gse.c
            public final void a(View view, int i, int i2) {
                PrefScreenFragment.L0(aVar, view, i, i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void L0(com.heytap.sporthealth.blib.helper.a aVar, View view, int i, int i2) {
        Function1<View, Unit> function1C = ((a.C0469a) aVar).c();
        if (function1C != null) {
            Intrinsics.checkNotNull(view);
            function1C.invoke(view);
        }
    }

    public static final Unit M0(com.heytap.sporthealth.blib.helper.a aVar, final HCOUIPreferenceCategory hCOUIPreferenceCategory, ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        final Function1<COUIPreferenceCategory, Unit> function1B = ((a.b) aVar).b();
        if (function1B != null) {
            hCOUIPreferenceCategory.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.nue
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return PrefScreenFragment.P0(function1B, hCOUIPreferenceCategory, preference);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final boolean P0(Function1 function1, HCOUIPreferenceCategory hCOUIPreferenceCategory, Preference preference) {
        function1.invoke(hCOUIPreferenceCategory);
        return true;
    }

    public static final void Q0(PrefScreenFragment prefScreenFragment) {
        COUIToolbar toolbar = prefScreenFragment.getToolbar();
        if (toolbar != null) {
            toolbar.setTitleTextSize(21.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final PreViewModel R0(PrefScreenFragment prefScreenFragment) {
        final FragmentActivity fragmentActivityRequireActivity = prefScreenFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        final Function0 function0 = null;
        return (PreViewModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PreViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$vm_delegate$lambda$0$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return fragmentActivityRequireActivity.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$vm_delegate$lambda$0$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.sporthealth.blib.helper.PrefScreenFragment$vm_delegate$lambda$0$$inlined$viewModels$default$3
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
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? fragmentActivityRequireActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        }).getValue();
    }

    @NotNull
    public final PreViewModel A0() {
        return (PreViewModel) this.vm.getValue();
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void E1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIMenuPreference, Unit> function1) {
        super.E1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void F1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICardInstructionPreference, Unit> function1) {
        super.F1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void G7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull String str) {
        super.G7(preferenceScreen, z, str);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void H6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.H6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchPreference, Unit> function1) {
        super.I2(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I3(@NotNull PreferenceScreen preferenceScreen, boolean z, boolean z2, @NotNull CharSequence charSequence) {
        super.I3(preferenceScreen, z, z2, charSequence);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void M7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function1<? super COUINumberPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.M7(cOUIPreferenceCategory, str, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void P1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super HCOUIJumpPreference, Unit> function1) {
        super.P1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void W2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, @NotNull Function1<? super HCOUIPreference, Unit> function1) {
        super.W2(cOUIPreferenceCategory, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void Y8(@NotNull PreferenceFragmentCompat preferenceFragmentCompat, boolean z, @NotNull Function1<? super PreferenceScreen, Unit> function1) {
        super.Y8(preferenceFragmentCompat, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void b7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull Function1<? super COUITimeLimitPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.b7(cOUIPreferenceCategory, str, function0, i, function02, function03, function1, z, function12);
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

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICheckBoxPreference, Unit> function1) {
        super.d1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull Function1<? super HCOUIPreferenceCategory, Unit> function1) {
        super.d7(preferenceScreen, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void h1(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, @NotNull Function1<? super ViewGroup, Unit> function1) {
        super.h1(preferenceGroup, i, z, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    @NotNull
    public String k0() {
        String string = getString(A0().getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void l6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUISwitchWithDividerPreference, Unit> function1) {
        super.l6(cOUIPreferenceCategory, str, z, function1);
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

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIListPreference, Unit> function1) {
        super.m6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        PrefDsl.b8(this, this, false, new Function1() { // from class: com.oplus.aiunit.vision.due
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrefScreenFragment.B0(this.i, (PreferenceScreen) obj);
            }
        }, 1, null);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gue
            @Override // java.lang.Runnable
            public final void run() {
                PrefScreenFragment.Q0(this.i);
            }
        });
        return viewOnCreateView;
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

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void r5(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Calendar calendar, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.r5(cOUIPreferenceCategory, str, calendar, z, function1);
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

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void v9(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkWithDividerPreference, Unit> function1) {
        super.v9(cOUIPreferenceCategory, z, function1);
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

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void w1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkPreference, Unit> function1) {
        super.w1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void x1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIInputPreference, Unit> function1) {
        super.x1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    @Nullable
    public PrefDsl.LayoutPreference x3(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        return super.x3(preferenceGroup, i, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void z0(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchLoadingPreference, Unit> function1) {
        super.z0(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
