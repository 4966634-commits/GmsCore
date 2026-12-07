package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.format.DateFormat;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$menu;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.SleepHabit;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.w0h;
import com.platform.account.webview.constant.Constants;
import com.support.appcompat.R$drawable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0011\u001a\u00020\u0010*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0002\b\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0010*\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel;", "<init>", "()V", "", "time", "", "t2", "(I)Ljava/lang/CharSequence;", "Landroid/widget/TextView;", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "sleepRest", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", "M3", "(Landroid/widget/TextView;Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;Lkotlin/jvm/functions/Function1;)V", "D", "Landroidx/lifecycle/LiveData;", "Q3", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", "Landroidx/preference/PreferenceScreen;", "J2", "(Landroidx/preference/PreferenceScreen;Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)V", "Landroid/widget/FrameLayout;", "p0", "(Landroid/widget/FrameLayout;)V", Constants.JS_ACTION_ON_RESUME, "s0", "()Ljava/lang/Integer;", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAllRestUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,303:1\n1869#2,2:304\n1761#2,3:309\n1740#2,3:314\n41#3,3:306\n256#4,2:312\n256#4,2:318\n256#4,2:320\n1#5:317\n200#6:322\n*S KotlinDebug\n*F\n+ 1 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestFragment\n*L\n175#1:304,2\n127#1:309,3\n161#1:314,3\n189#1:306,3\n128#1:312,2\n229#1:318,2\n234#1:320,2\n249#1:322\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepAllRestFragment extends BasicPreferenceFragment<SleepAllRestViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    public static final Unit A3(final SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest sleepRest, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepAllRestFragment.M3(textView, sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.kti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.B3(this.i, (SleepSettingBean.SleepRest) obj);
            }
        });
        sleepAllRestFragment.preferenceTitleStyle(textView, Float.valueOf(24.0f));
        return Unit.INSTANCE;
    }

    public static final Boolean B2(SleepHabit changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf((changeBy.getEditMode() || changeBy.d().isEmpty()) ? false : true);
    }

    public static final CharSequence B3(SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest updateTextWith) {
        Intrinsics.checkNotNullParameter(updateTextWith, "$this$updateTextWith");
        return sleepAllRestFragment.t2(updateTextWith.getWakeUpTime());
    }

    public static final Unit C3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final void E2(SleepAllRestFragment sleepAllRestFragment, boolean z) {
        sleepAllRestFragment.getToolbar().getMenu().findItem(R$id.edit).setVisible(z);
    }

    public static final Unit E3(SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepAllRestFragment.M3(textView, sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.ssi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.F3(sleepRest, (SleepSettingBean.SleepRest) obj);
            }
        });
        ViewDsl.M4(sleepAllRestFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final CharSequence F3(SleepSettingBean.SleepRest sleepRest, SleepSettingBean.SleepRest updateTextWith) {
        Intrinsics.checkNotNullParameter(updateTextWith, "$this$updateTextWith");
        if (sleepRest.getRestType() == 1) {
            return "";
        }
        String strH = b.h(updateTextWith.getUserDefinedDate());
        Intrinsics.checkNotNullExpressionValue(strH, "getHabitsDateStr(...)");
        return strH;
    }

    public static final Boolean G2(SleepHabit changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getEditMode());
    }

    public static final void H2(SleepAllRestFragment sleepAllRestFragment, boolean z) {
        sleepAllRestFragment.getToolbar().setIsTitleCenterStyle(z);
        sleepAllRestFragment.getToolbar().getMenu().findItem(R$id.cancel).setVisible(z);
        sleepAllRestFragment.getToolbar().getMenu().findItem(R$id.select).setVisible(z);
        sleepAllRestFragment.getToolbar().getMenu().findItem(R$id.edit).setVisible(!z);
        sleepAllRestFragment.x0(!z);
    }

    public static final Unit K2(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, final HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        sleepAllRestFragment.r0(sleepAllRestFragment.Q3(sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.csi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SleepAllRestFragment.L2((SleepSettingBean.SleepRest) obj));
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.dsi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.M2(category, ((Boolean) obj).booleanValue());
            }
        });
        category.setOrder((int) sleepRest.getCreateTime());
        PrefDsl.W5(sleepAllRestFragment, category, 0, false, false, new Function1() { // from class: com.oplus.aiunit.vision.esi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.N2(this.i, sleepRest, (LinearLayout) obj);
            }
        }, 7, null);
        PrefDsl.W5(sleepAllRestFragment, category, 0, false, false, new Function1() { // from class: com.oplus.aiunit.vision.fsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.l3(this.i, sleepRest, (LinearLayout) obj);
            }
        }, 7, null);
        return Unit.INSTANCE;
    }

    public static final boolean L2(SleepSettingBean.SleepRest sleepRest) {
        return sleepRest != null;
    }

    public static final void M2(HCOUIPreferenceCategory hCOUIPreferenceCategory, boolean z) {
        hCOUIPreferenceCategory.setVisible(z);
    }

    public static final Unit N2(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setOrientation(0);
        sleepAllRestFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.isi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.O2(this.i, sleepRest, (TextView) obj);
            }
        });
        sleepAllRestFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ksi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.T2(this.i, (ImageView) obj);
            }
        });
        ViewDsl.C0(sleepAllRestFragment, layoutDsl, 0, new Function1() { // from class: com.oplus.aiunit.vision.lsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.a3(this.i, sleepRest, (COUICheckBox) obj);
            }
        }, 1, null);
        layoutDsl.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.msi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepAllRestFragment.j3(this.i, sleepRest, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit O2(SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest sleepRest, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.F4(sleepAllRestFragment, textView, null, 1, null);
        textView.setGravity(16);
        sleepAllRestFragment.M3(textView, sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.osi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.P2((SleepSettingBean.SleepRest) obj);
            }
        });
        ViewDsl.I1(sleepAllRestFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.psi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.S2((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final CharSequence O3(Function1 function1, SleepSettingBean.SleepRest sleepRest) {
        CharSequence charSequence;
        return (sleepRest == null || (charSequence = (CharSequence) function1.invoke(sleepRest)) == null) ? "" : charSequence;
    }

    public static final CharSequence P2(SleepSettingBean.SleepRest updateTextWith) {
        Intrinsics.checkNotNullParameter(updateTextWith, "$this$updateTextWith");
        String name = updateTextWith.getName();
        return name != null ? name : "";
    }

    public static final void P3(TextView textView, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        textView.setText(it);
    }

    public static final Unit S2(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        linearParam.height = w0h.b(22.0f);
        return Unit.INSTANCE;
    }

    public static final Unit T2(SleepAllRestFragment sleepAllRestFragment, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.coui_btn_next);
        sleepAllRestFragment.r0(sleepAllRestFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.zsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.U2((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ati
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.Y2(icon, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static final Boolean U2(SleepHabit changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getEditMode());
    }

    public static final Object V3(Function1 function1, SleepSettingBean.SleepRest sleepRest, SleepHabit changeBy) {
        Object next;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        Iterator<T> it = changeBy.d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SleepSettingBean.SleepRest) next).getCreateTime() == sleepRest.getCreateTime()) {
                break;
            }
        }
        return function1.invoke(next);
    }

    public static final void Y2(ImageView imageView, boolean z) {
        imageView.setVisibility(!z ? 0 : 8);
    }

    public static final Unit a3(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, final COUICheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "$this$checkBox");
        sleepAllRestFragment.r0(sleepAllRestFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.tsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.b3((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.vsi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.c3(checkBox, ((Boolean) obj).booleanValue());
            }
        });
        sleepAllRestFragment.r0(sleepAllRestFragment.Q3(sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.wsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SleepAllRestFragment.d3((SleepSettingBean.SleepRest) obj));
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.xsi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.g3(checkBox, ((Boolean) obj).booleanValue());
            }
        });
        checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ysi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepAllRestFragment.h3(this.i, sleepRest, checkBox, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Boolean b3(SleepHabit changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getEditMode());
    }

    public static final void c3(COUICheckBox cOUICheckBox, boolean z) {
        cOUICheckBox.setVisibility(z ? 0 : 8);
    }

    public static final boolean d3(SleepSettingBean.SleepRest sleepRest) {
        return sleepRest != null && sleepRest.isSelected;
    }

    public static final void g3(COUICheckBox cOUICheckBox, boolean z) {
        cOUICheckBox.setChecked(z);
    }

    public static final Unit h2(final SleepAllRestFragment sleepAllRestFragment, final COUINavigationView navigation) {
        Intrinsics.checkNotNullParameter(navigation, "$this$navigation");
        navigation.f(R$menu.settings_sleep_rest_navigation_tool_del);
        sleepAllRestFragment.frameLayoutParam(navigation, -1, -2, new Function1() { // from class: com.oplus.aiunit.vision.rti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.m2((FrameLayout.LayoutParams) obj);
            }
        });
        sleepAllRestFragment.r0(sleepAllRestFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.zri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.n2((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.asi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.p2(navigation, ((Boolean) obj).booleanValue());
            }
        });
        navigation.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.bsi
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return SleepAllRestFragment.s2(this.i, menuItem);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void h3(SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest sleepRest, COUICheckBox cOUICheckBox, View view) {
        sleepAllRestFragment.q0().U0(sleepRest, cOUICheckBox.isChecked());
    }

    public static final void j3(SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest sleepRest, View view) {
        if (sleepAllRestFragment.q0().X().getEditMode()) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = sleepAllRestFragment.requireActivity();
        if (!(fragmentActivityRequireActivity instanceof SleepAllRestActivity)) {
            fragmentActivityRequireActivity = null;
        }
        SleepAllRestActivity sleepAllRestActivity = (SleepAllRestActivity) fragmentActivityRequireActivity;
        Intrinsics.checkNotNull(sleepAllRestActivity);
        sleepAllRestActivity.Ra(sleepRest);
    }

    public static final Unit l3(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        ViewDsl.B8(sleepAllRestFragment, layoutDsl, 0, w0h.b(57.0f), new Function1() { // from class: com.oplus.aiunit.vision.gsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.m3(this.i, sleepRest, (COUICheckedLinearLayout) obj);
            }
        }, 1, null);
        ViewDsl.S8(sleepAllRestFragment, layoutDsl, 0, w0h.b(4.0f), 0, null, 13, null);
        sleepAllRestFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.hsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.E3(this.i, sleepRest, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m2(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 80;
        return Unit.INSTANCE;
    }

    public static final Unit m3(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.E0(sleepAllRestFragment, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.qsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.n3(this.i, sleepRest, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        ViewDsl.E0(sleepAllRestFragment, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.rsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.v3(this.i, sleepRest, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean n2(SleepHabit changeBy) {
        boolean z;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        if (changeBy.getEditMode()) {
            List<SleepSettingBean.SleepRest> listD = changeBy.d();
            if ((listD instanceof Collection) && listD.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    if (((SleepSettingBean.SleepRest) it.next()).isSelected) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Unit n3(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        sleepAllRestFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.hti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.q3(this.i, (TextView) obj);
            }
        });
        sleepAllRestFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.iti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.s3(this.i, sleepRest, (TextView) obj);
            }
        });
        ViewDsl.I1(sleepAllRestFragment, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.jti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.u3((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final void p2(COUINavigationView cOUINavigationView, boolean z) {
        cOUINavigationView.setVisibility(z ? 0 : 8);
    }

    public static final Unit q3(SleepAllRestFragment sleepAllRestFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_user_habit_bed_time_desc);
        ViewDsl.M4(sleepAllRestFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final boolean s2(SleepAllRestFragment sleepAllRestFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sleepAllRestFragment), null, null, new SleepAllRestFragment$addViewToFrontContent$1$4$1(sleepAllRestFragment, null), 3, null);
        return true;
    }

    public static final Unit s3(final SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest sleepRest, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepAllRestFragment.M3(textView, sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.lti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.t3(this.i, (SleepSettingBean.SleepRest) obj);
            }
        });
        sleepAllRestFragment.preferenceTitleStyle(textView, Float.valueOf(24.0f));
        return Unit.INSTANCE;
    }

    public static final CharSequence t3(SleepAllRestFragment sleepAllRestFragment, SleepSettingBean.SleepRest updateTextWith) {
        Intrinsics.checkNotNullParameter(updateTextWith, "$this$updateTextWith");
        return sleepAllRestFragment.t2(updateTextWith.getBedTime());
    }

    public static final Unit u3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit v3(final SleepAllRestFragment sleepAllRestFragment, final SleepSettingBean.SleepRest sleepRest, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        sleepAllRestFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.dti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.w3(this.i, (TextView) obj);
            }
        });
        sleepAllRestFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.eti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.A3(this.i, sleepRest, (TextView) obj);
            }
        });
        ViewDsl.I1(sleepAllRestFragment, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.gti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.C3((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Boolean w2(SleepHabit changeBy) {
        boolean z;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        if (!changeBy.getEditMode()) {
            z = false;
            break;
        }
        List<SleepSettingBean.SleepRest> listD = changeBy.d();
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                if (!((SleepSettingBean.SleepRest) it.next()).isSelected) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public static final Unit w3(SleepAllRestFragment sleepAllRestFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_user_habit_wake_up_time_desc);
        ViewDsl.M4(sleepAllRestFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final void x2(SleepAllRestFragment sleepAllRestFragment, boolean z) {
        sleepAllRestFragment.getToolbar().getMenu().findItem(R$id.select).setTitle(z ? R$string.settings_menu_deselect_all : R$string.settings_menu_select_all);
    }

    public static final void z2(SleepAllRestFragment sleepAllRestFragment, PreferenceScreen preferenceScreen, SleepSettingBean.SleepRest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        sleepAllRestFragment.J2(preferenceScreen, it);
    }

    public final void J2(PreferenceScreen preferenceScreen, final SleepSettingBean.SleepRest sleepRest) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.qti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.K2(this.i, sleepRest, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void M3(final TextView textView, SleepSettingBean.SleepRest sleepRest, final Function1<? super SleepSettingBean.SleepRest, ? extends CharSequence> function1) {
        r0(Q3(sleepRest, new Function1() { // from class: com.oplus.aiunit.vision.bti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.O3(function1, (SleepSettingBean.SleepRest) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.cti
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.P3(textView, (CharSequence) obj);
            }
        });
    }

    public final <D> LiveData<D> Q3(final SleepSettingBean.SleepRest sleepRest, final Function1<? super SleepSettingBean.SleepRest, ? extends D> on) {
        return (LiveData<D>) q0().x(new Function1() { // from class: com.oplus.aiunit.vision.nsi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.V3(on, sleepRest, (SleepHabit) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.edit) {
            q0().W0(true);
        } else if (item.getItemId() == R$id.cancel) {
            q0().W0(false);
        } else if (item.getItemId() == R$id.select) {
            q0().Z0();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ViewDsl.x7(this, getListView(), 0, 0, 0, w0h.b(60.0f), 7, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void p0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        navigation(frameLayout, new Function1() { // from class: com.oplus.aiunit.vision.pti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.h2(this.i, (COUINavigationView) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @NotNull
    public Integer s0() {
        return Integer.valueOf(R$menu.settings_menu_rest_edit);
    }

    public final CharSequence t2(int time) throws Resources.NotFoundException {
        int iE = pcj.e(time);
        int iG = pcj.g(time);
        boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext());
        if (!zIs24HourFormat && iE > 12) {
            iE -= 12;
        }
        String string = requireContext().getResources().getString(R$string.settings_bed_time_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (zIs24HourFormat) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iE), Integer.valueOf(iG)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        puj.c(spannableStringBuilder, 14, w0h.j(time > 3072 ? R$string.settings_pm : R$string.settings_am));
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iE), Integer.valueOf(iG)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        spannableStringBuilder.append((CharSequence) str2);
        return new SpannedString(spannableStringBuilder);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull final PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        r0(q0().x(new Function1() { // from class: com.oplus.aiunit.vision.yri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.B2((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.jsi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.E2(this.i, ((Boolean) obj).booleanValue());
            }
        });
        r0(q0().x(new Function1() { // from class: com.oplus.aiunit.vision.usi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.G2((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.fti
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.H2(this.i, ((Boolean) obj).booleanValue());
            }
        });
        r0(q0().x(new Function1() { // from class: com.oplus.aiunit.vision.mti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestFragment.w2((SleepHabit) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.nti
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.x2(this.i, ((Boolean) obj).booleanValue());
            }
        });
        r0(q0().Q0(), new Observer() { // from class: com.oplus.aiunit.vision.oti
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepAllRestFragment.z2(this.i, preferenceScreen, (SleepSettingBean.SleepRest) obj);
            }
        });
        Iterator<T> it = q0().X().d().iterator();
        while (it.hasNext()) {
            J2(preferenceScreen, (SleepSettingBean.SleepRest) it.next());
        }
    }
}
