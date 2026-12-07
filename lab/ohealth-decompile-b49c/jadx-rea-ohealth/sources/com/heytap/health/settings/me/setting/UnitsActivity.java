package com.heytap.health.settings.me.setting;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.router.UnitSystem;
import com.heytap.health.base.router.UnitType;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.setting.UnitsActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter;
import com.oplus.aiunit.vision.UnitBean;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r1o;
import com.oplus.aiunit.vision.t1o;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y12;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/me/UnitsActivity")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 B2\u00020\u0001:\u0002CDB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003R\"\u0010*\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\b0\b0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010,\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\b0\b0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\"\u0010.\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\b0\b0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)R\"\u00100\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u000e0\u000e0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010)R\"\u00102\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u00110\u00110&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010)R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lcom/heytap/health/settings/me/setting/UnitsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "bb", "Lcom/heytap/health/base/router/UnitSystem;", DBIndicatorStat.UNIT, "Xa", "(Lcom/heytap/health/base/router/UnitSystem;)V", "ab", "Ya", "Lcom/heytap/health/base/router/ConsumeUnit;", "Va", "(Lcom/heytap/health/base/router/ConsumeUnit;)V", "Lcom/heytap/health/base/router/TemperatureUnit;", "Za", "(Lcom/heytap/health/base/router/TemperatureUnit;)V", "Landroid/view/View;", "view", "", DBHealthReviewPlan.TITLE, "Wa", "(Landroid/view/View;Ljava/lang/String;)V", "Ia", "Ua", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "heightUnitLiveData", "j", "weightUnitLiveData", "k", "lengthUnitLiveData", CmcdData.STREAM_TYPE_LIVE, "consumeUnitLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "temperatureUnitLiveData", "", "", "n", "Ljava/util/Set;", "unitChooseArray", "Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "o", "Lkotlin/Lazy;", "Ja", "()Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "deviceSetting", "Landroid/app/Dialog;", TtmlNode.TAG_P, "Landroid/app/Dialog;", "dialog", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class UnitsActivity extends BaseActivity {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<UnitSystem> heightUnitLiveData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<UnitSystem> weightUnitLiveData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<UnitSystem> lengthUnitLiveData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<ConsumeUnit> consumeUnitLiveData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<TemperatureUnit> temperatureUnitLiveData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> unitChooseArray;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceSetting;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Dialog dialog;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/settings/me/setting/UnitsActivity$b;", "", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "()Landroid/view/View;", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "c", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "subtitle", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final View itemView;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final TextView subtitle;

        public b(@NotNull View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.itemView = itemView;
            View viewFindViewById = itemView.findViewById(R$id.settings_units_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.settings_units_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.subtitle = (TextView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final View getItemView() {
            return this.itemView;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TextView getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[UnitSystem.values().length];
            try {
                iArr[UnitSystem.METRIC_SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnitSystem.BRITISH_SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ConsumeUnit.values().length];
            try {
                iArr2[ConsumeUnit.K_CALORIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ConsumeUnit.K_JOULES.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TemperatureUnit.values().length];
            try {
                iArr3[TemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[TemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/me/setting/UnitsActivity$e", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sportmeasurementunitsetting/UnitTypeAdapter$a;", "Lcom/oplus/aiunit/vision/c0o;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c0o;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements UnitTypeAdapter.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ UnitsActivity b;

        public e(int i, UnitsActivity unitsActivity) {
            this.a = i;
            this.b = unitsActivity;
        }

        public static final void c(Boolean bool) {
        }

        @Override // com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter.a
        public void a(UnitBean item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ConsumeUnit consumeUnit = item.getType() == this.a ? ConsumeUnit.K_CALORIE : ConsumeUnit.K_JOULES;
            if (consumeUnit != this.b.consumeUnitLiveData.getValue()) {
                t1o.a.i(consumeUnit);
                this.b.consumeUnitLiveData.postValue(consumeUnit);
                this.b.Ja().R2(3, consumeUnit == ConsumeUnit.K_CALORIE ? Integer.parseInt("1") : Integer.parseInt("2"), new ci3() { // from class: com.oplus.aiunit.vision.m1o
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        UnitsActivity.e.c((Boolean) obj);
                    }
                });
                this.b.unitChooseArray.add(Integer.valueOf(UnitType.CONSUME.getType()));
            }
            this.b.Ia();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/me/setting/UnitsActivity$f", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sportmeasurementunitsetting/UnitTypeAdapter$a;", "Lcom/oplus/aiunit/vision/c0o;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c0o;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements UnitTypeAdapter.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ UnitsActivity b;

        public f(int i, UnitsActivity unitsActivity) {
            this.a = i;
            this.b = unitsActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool) {
        }

        @Override // com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter.a
        public void a(UnitBean item) {
            Intrinsics.checkNotNullParameter(item, "item");
            UnitSystem unitSystem = item.getType() == this.a ? UnitSystem.METRIC_SYSTEM : UnitSystem.BRITISH_SYSTEM;
            if (unitSystem != this.b.heightUnitLiveData.getValue()) {
                t1o.a.j(unitSystem);
                this.b.heightUnitLiveData.postValue(unitSystem);
                this.b.Ja().R2(4, unitSystem == UnitSystem.METRIC_SYSTEM ? Integer.parseInt("1") : Integer.parseInt("2"), new ci3() { // from class: com.oplus.aiunit.vision.n1o
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        UnitsActivity.f.c((Boolean) obj);
                    }
                });
                this.b.unitChooseArray.add(Integer.valueOf(UnitType.HEIGHT.getType()));
            }
            this.b.Ia();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/me/setting/UnitsActivity$g", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sportmeasurementunitsetting/UnitTypeAdapter$a;", "Lcom/oplus/aiunit/vision/c0o;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c0o;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements UnitTypeAdapter.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ UnitsActivity c;

        public g(int i, TextView textView, UnitsActivity unitsActivity) {
            this.a = i;
            this.b = textView;
            this.c = unitsActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool) {
        }

        @Override // com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter.a
        public void a(UnitBean item) {
            UnitSystem unitSystem;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getType() == this.a) {
                unitSystem = UnitSystem.METRIC_SYSTEM;
                this.b.setText(this.c.getString(R$string.settings_units_dialog_subtitle_metric));
            } else {
                unitSystem = UnitSystem.BRITISH_SYSTEM;
                this.b.setText(this.c.getString(R$string.settings_units_dialog_subtitle_british));
            }
            if (unitSystem != this.c.lengthUnitLiveData.getValue()) {
                t1o.a.k(unitSystem);
                this.c.unitChooseArray.add(Integer.valueOf(UnitType.LENGTH.getType()));
                this.c.lengthUnitLiveData.postValue(unitSystem);
                this.c.Ja().R2(1, unitSystem == UnitSystem.METRIC_SYSTEM ? Integer.parseInt("1") : Integer.parseInt("2"), new ci3() { // from class: com.oplus.aiunit.vision.o1o
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        UnitsActivity.g.c((Boolean) obj);
                    }
                });
            }
            this.c.Ia();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/me/setting/UnitsActivity$h", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sportmeasurementunitsetting/UnitTypeAdapter$a;", "Lcom/oplus/aiunit/vision/c0o;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c0o;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements UnitTypeAdapter.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ UnitsActivity b;

        public h(int i, UnitsActivity unitsActivity) {
            this.a = i;
            this.b = unitsActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool) {
        }

        @Override // com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter.a
        public void a(UnitBean item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TemperatureUnit temperatureUnit = item.getType() == this.a ? TemperatureUnit.CELSIUS : TemperatureUnit.FAHRENHEIT;
            if (temperatureUnit != this.b.temperatureUnitLiveData.getValue()) {
                t1o.a.l(temperatureUnit);
                this.b.temperatureUnitLiveData.postValue(temperatureUnit);
                this.b.Ja().R2(5, temperatureUnit == TemperatureUnit.CELSIUS ? Integer.parseInt("1") : Integer.parseInt("2"), new ci3() { // from class: com.oplus.aiunit.vision.p1o
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        UnitsActivity.h.c((Boolean) obj);
                    }
                });
                this.b.unitChooseArray.add(Integer.valueOf(UnitType.TEMPER.getType()));
            }
            this.b.Ia();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/me/setting/UnitsActivity$i", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sportmeasurementunitsetting/UnitTypeAdapter$a;", "Lcom/oplus/aiunit/vision/c0o;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c0o;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i implements UnitTypeAdapter.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ UnitsActivity b;

        public i(int i, UnitsActivity unitsActivity) {
            this.a = i;
            this.b = unitsActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool) {
        }

        @Override // com.heytap.health.settings.watch.sporthealthsettings2.sportmeasurementunitsetting.UnitTypeAdapter.a
        public void a(UnitBean item) {
            Intrinsics.checkNotNullParameter(item, "item");
            UnitSystem unitSystem = item.getType() == this.a ? UnitSystem.METRIC_SYSTEM : UnitSystem.BRITISH_SYSTEM;
            if (unitSystem != this.b.weightUnitLiveData.getValue()) {
                this.b.unitChooseArray.add(Integer.valueOf(UnitType.WEIGHT.getType()));
                t1o.a.m(unitSystem);
                this.b.weightUnitLiveData.postValue(unitSystem);
                this.b.Ja().R2(2, unitSystem == UnitSystem.METRIC_SYSTEM ? Integer.parseInt("1") : Integer.parseInt("2"), new ci3() { // from class: com.oplus.aiunit.vision.q1o
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        UnitsActivity.i.c((Boolean) obj);
                    }
                });
            }
            this.b.Ia();
        }
    }

    public UnitsActivity() {
        UnitSystem unitSystem = UnitSystem.METRIC_SYSTEM;
        this.heightUnitLiveData = new MutableLiveData<>(unitSystem);
        this.weightUnitLiveData = new MutableLiveData<>(unitSystem);
        this.lengthUnitLiveData = new MutableLiveData<>(unitSystem);
        this.consumeUnitLiveData = new MutableLiveData<>(ConsumeUnit.K_CALORIE);
        this.temperatureUnitLiveData = new MutableLiveData<>(TemperatureUnit.CELSIUS);
        this.unitChooseArray = new LinkedHashSet();
        this.deviceSetting = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UnitsActivity.Ha();
            }
        });
    }

    public static final IDeviceSettingService Ha() {
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        return (IDeviceSettingService) objNavigation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ia() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static final Unit Ka(TextView textView, UnitSystem unitSystem) {
        int i2 = unitSystem == null ? -1 : c.$EnumSwitchMapping$0[unitSystem.ordinal()];
        if (i2 == 1) {
            textView.setText(R$string.settings_unit_cm);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            textView.setText(R$string.settings_unit_foot_and_inch);
        }
        return Unit.INSTANCE;
    }

    public static final void La(UnitsActivity unitsActivity, View view) {
        TemperatureUnit value = unitsActivity.temperatureUnitLiveData.getValue();
        Intrinsics.checkNotNull(value);
        unitsActivity.Za(value);
    }

    public static final void Ma(UnitsActivity unitsActivity, View view) {
        UnitSystem value = unitsActivity.heightUnitLiveData.getValue();
        Intrinsics.checkNotNull(value);
        unitsActivity.Xa(value);
    }

    public static final Unit Na(TextView textView, UnitSystem unitSystem) {
        int i2 = unitSystem == null ? -1 : c.$EnumSwitchMapping$0[unitSystem.ordinal()];
        if (i2 == 1) {
            textView.setText(R$string.settings_unit_kg);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            textView.setText(R$string.settings_unit_pound);
        }
        return Unit.INSTANCE;
    }

    public static final void Oa(UnitsActivity unitsActivity, View view) {
        UnitSystem value = unitsActivity.weightUnitLiveData.getValue();
        Intrinsics.checkNotNull(value);
        unitsActivity.ab(value);
    }

    public static final Unit Pa(b bVar, UnitSystem unitSystem) {
        int i2 = unitSystem == null ? -1 : c.$EnumSwitchMapping$0[unitSystem.ordinal()];
        if (i2 == 1) {
            bVar.getSubtitle().setText(R$string.settings_units_of_metric_system);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bVar.getSubtitle().setText(R$string.settings_units_of_imperial);
        }
        return Unit.INSTANCE;
    }

    public static final void Qa(UnitsActivity unitsActivity, View view) {
        UnitSystem value = unitsActivity.lengthUnitLiveData.getValue();
        Intrinsics.checkNotNull(value);
        unitsActivity.Ya(value);
    }

    public static final Unit Ra(b bVar, ConsumeUnit consumeUnit) {
        int i2 = consumeUnit == null ? -1 : c.$EnumSwitchMapping$1[consumeUnit.ordinal()];
        if (i2 == 1) {
            bVar.getSubtitle().setText(R$string.settings_units_of_kcal);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bVar.getSubtitle().setText(R$string.settings_units_of_kilojoules);
        }
        return Unit.INSTANCE;
    }

    public static final void Sa(UnitsActivity unitsActivity, View view) {
        ConsumeUnit value = unitsActivity.consumeUnitLiveData.getValue();
        Intrinsics.checkNotNull(value);
        unitsActivity.Va(value);
    }

    public static final Unit Ta(b bVar, TemperatureUnit temperatureUnit) {
        int i2 = temperatureUnit == null ? -1 : c.$EnumSwitchMapping$2[temperatureUnit.ordinal()];
        if (i2 == 1) {
            bVar.getSubtitle().setText(R$string.settings_degrees_celsius);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bVar.getSubtitle().setText(R$string.settings_degrees_fahrenheit);
        }
        return Unit.INSTANCE;
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.settings_units_title));
        initToolbar(cOUIToolbar, true);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.units_item_1);
        int i2 = R$id.settings_units_title;
        TextView textView = (TextView) viewFindViewById.findViewById(i2);
        int i3 = R$id.settings_units_subtitle;
        final TextView textView2 = (TextView) viewFindViewById.findViewById(i3);
        textView.setText(getString(R$string.settings_unit_height_title));
        this.heightUnitLiveData.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.d1o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnitsActivity.Ka(textView2, (UnitSystem) obj);
            }
        }));
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e1o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitsActivity.Ma(this.i, view);
            }
        });
        View viewFindViewById2 = findViewById(R$id.units_item_2);
        TextView textView3 = (TextView) viewFindViewById2.findViewById(i2);
        final TextView textView4 = (TextView) viewFindViewById2.findViewById(i3);
        textView3.setText(getString(R$string.settings_unit_weight_title));
        this.weightUnitLiveData.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.f1o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnitsActivity.Na(textView4, (UnitSystem) obj);
            }
        }));
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.g1o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitsActivity.Oa(this.i, view);
            }
        });
        View viewFindViewById3 = findViewById(R$id.units_item_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        final b bVar = new b(viewFindViewById3);
        bVar.getTitle().setText(R$string.settings_units_of_measurement_length);
        this.lengthUnitLiveData.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.h1o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnitsActivity.Pa(bVar, (UnitSystem) obj);
            }
        }));
        bVar.getItemView().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i1o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitsActivity.Qa(this.i, view);
            }
        });
        View viewFindViewById4 = findViewById(R$id.units_item_4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        final b bVar2 = new b(viewFindViewById4);
        bVar2.getTitle().setText(R$string.settings_units_of_measurement_consume);
        this.consumeUnitLiveData.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.j1o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnitsActivity.Ra(bVar2, (ConsumeUnit) obj);
            }
        }));
        bVar2.getItemView().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k1o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitsActivity.Sa(this.i, view);
            }
        });
        View viewFindViewById5 = findViewById(R$id.units_item_5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        final b bVar3 = new b(viewFindViewById5);
        bVar3.getTitle().setText(R$string.settings_wrist_temperature_unit);
        this.temperatureUnitLiveData.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.l1o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnitsActivity.Ta(bVar3, (TemperatureUnit) obj);
            }
        }));
        bVar3.getItemView().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.c1o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitsActivity.La(this.i, view);
            }
        });
        bb();
    }

    public final IDeviceSettingService Ja() {
        return (IDeviceSettingService) this.deviceSetting.getValue();
    }

    public final void Ua() {
        f2b.c("UnitsActivity", "sendUnitChangeBroadcast() array:" + this.unitChooseArray);
        Intent intent = new Intent("ACTION_UNIT_CHANGE");
        intent.setPackage(getPackageName());
        intent.putExtra("unit_type", CollectionsKt.toIntArray(this.unitChooseArray));
        y12.b(this, intent);
    }

    public final void Va(ConsumeUnit unit) {
        View viewInflate = View.inflate(this, R$layout.setting_dialog_units_choice, null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        String string = getString(R$string.settings_units_of_kcal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnitBean unitBean = new UnitBean(string, unit == ConsumeUnit.K_CALORIE, 0);
        String string2 = getString(R$string.settings_units_of_kilojoules);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UnitTypeAdapter unitTypeAdapter = new UnitTypeAdapter(CollectionsKt.listOf((Object[]) new UnitBean[]{unitBean, new UnitBean(string2, unit == ConsumeUnit.K_JOULES, 1)}));
        recyclerView.setAdapter(unitTypeAdapter);
        unitTypeAdapter.setOnItemSelectedListener(new e(0, this));
        Intrinsics.checkNotNull(viewInflate);
        String string3 = getString(R$string.settings_units_of_measurement_consume);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Wa(viewInflate, string3);
    }

    public final void Wa(View view, String title) {
        AlertDialog alertDialogCreate = new BaseNearAlertDialog.Builder(this).f0(80).setTitle(title).setView(view).setCancelable(true).create();
        this.dialog = alertDialogCreate;
        Intrinsics.checkNotNull(alertDialogCreate);
        alertDialogCreate.setCanceledOnTouchOutside(true);
        Dialog dialog = this.dialog;
        Intrinsics.checkNotNull(dialog);
        dialog.show();
    }

    public final void Xa(UnitSystem unit) {
        View viewInflate = View.inflate(this, R$layout.setting_dialog_units_choice, null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        String string = getString(R$string.settings_unit_cm);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnitBean unitBean = new UnitBean(string, unit == UnitSystem.METRIC_SYSTEM, 0);
        String string2 = getString(R$string.settings_unit_foot_and_inch);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UnitTypeAdapter unitTypeAdapter = new UnitTypeAdapter(CollectionsKt.listOf((Object[]) new UnitBean[]{unitBean, new UnitBean(string2, unit == UnitSystem.BRITISH_SYSTEM, 1)}));
        recyclerView.setAdapter(unitTypeAdapter);
        unitTypeAdapter.setOnItemSelectedListener(new f(0, this));
        Intrinsics.checkNotNull(viewInflate);
        String string3 = getString(R$string.settings_unit_height_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Wa(viewInflate, string3);
    }

    public final void Ya(UnitSystem unit) {
        View viewInflate = View.inflate(this, R$layout.setting_dialog_units_choice, null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.dialog_tv_subtitle);
        textView.setVisibility(0);
        UnitSystem unitSystem = UnitSystem.METRIC_SYSTEM;
        textView.setText(getString(unit == unitSystem ? R$string.settings_units_dialog_subtitle_metric : R$string.settings_units_dialog_subtitle_british));
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        String string = getString(R$string.settings_units_of_metric_system);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnitBean unitBean = new UnitBean(string, unit == unitSystem, 0);
        String string2 = getString(R$string.settings_units_of_imperial);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UnitTypeAdapter unitTypeAdapter = new UnitTypeAdapter(CollectionsKt.listOf((Object[]) new UnitBean[]{unitBean, new UnitBean(string2, unit == UnitSystem.BRITISH_SYSTEM, 1)}));
        recyclerView.setAdapter(unitTypeAdapter);
        unitTypeAdapter.setOnItemSelectedListener(new g(0, textView, this));
        Intrinsics.checkNotNull(viewInflate);
        String string3 = getString(R$string.settings_units_of_measurement_length);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Wa(viewInflate, string3);
    }

    public final void Za(TemperatureUnit unit) {
        View viewInflate = View.inflate(this, R$layout.setting_dialog_units_choice, null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        String string = getString(R$string.settings_degrees_celsius);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnitBean unitBean = new UnitBean(string, unit == TemperatureUnit.CELSIUS, 0);
        String string2 = getString(R$string.settings_degrees_fahrenheit);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UnitTypeAdapter unitTypeAdapter = new UnitTypeAdapter(CollectionsKt.listOf((Object[]) new UnitBean[]{unitBean, new UnitBean(string2, unit == TemperatureUnit.FAHRENHEIT, 1)}));
        recyclerView.setAdapter(unitTypeAdapter);
        unitTypeAdapter.setOnItemSelectedListener(new h(0, this));
        Intrinsics.checkNotNull(viewInflate);
        String string3 = getString(R$string.settings_wrist_temperature_unit);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Wa(viewInflate, string3);
    }

    public final void ab(UnitSystem unit) {
        View viewInflate = View.inflate(this, R$layout.setting_dialog_units_choice, null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        String string = getString(R$string.settings_unit_kg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnitBean unitBean = new UnitBean(string, unit == UnitSystem.METRIC_SYSTEM, 0);
        String string2 = getString(R$string.settings_unit_pound);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        UnitTypeAdapter unitTypeAdapter = new UnitTypeAdapter(CollectionsKt.listOf((Object[]) new UnitBean[]{unitBean, new UnitBean(string2, unit == UnitSystem.BRITISH_SYSTEM, 1)}));
        recyclerView.setAdapter(unitTypeAdapter);
        unitTypeAdapter.setOnItemSelectedListener(new i(0, this));
        Intrinsics.checkNotNull(viewInflate);
        String string3 = getString(R$string.settings_unit_weight_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Wa(viewInflate, string3);
    }

    public final void bb() {
        r1o r1oVar = r1o.a;
        UnitSystem unitSystemC = r1oVar.c(this);
        t1o t1oVar = t1o.a;
        this.heightUnitLiveData.postValue(t1oVar.d(unitSystemC));
        this.weightUnitLiveData.postValue(t1oVar.h(unitSystemC));
        this.lengthUnitLiveData.postValue(t1oVar.e(unitSystemC));
        this.consumeUnitLiveData.postValue(t1o.c(t1oVar, null, 1, null));
        this.temperatureUnitLiveData.postValue(r1oVar.f(this));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Ua();
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_units);
        changeStatusBarStyle(this, getColor(R$color.settings_page_bg_F3F4F6));
        initToolbar();
        initView();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        Ua();
        finish();
        return true;
    }
}
