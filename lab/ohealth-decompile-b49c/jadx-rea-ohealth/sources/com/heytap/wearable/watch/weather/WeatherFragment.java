package com.heytap.wearable.watch.weather;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.Preference;
import com.allawn.weather.common.vo.CityVO;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.panel.COUIListBottomSheetDialog;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPagerFooterPreference;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.searchview.COUISearchView;
import com.google.android.material.chip.ChipGroup;
import com.heytap.health.base.R$string;
import com.heytap.health.base.R$style;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.wearable.watch.R$array;
import com.heytap.wearable.watch.R$id;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.R$xml;
import com.heytap.wearable.watch.weather.WeatherCitySearchAdapter;
import com.heytap.wearable.watch.weather.WeatherFragment;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.bcp;
import com.oplus.aiunit.vision.d0o;
import com.oplus.aiunit.vision.ecp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0003R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u00100\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010/R\u001d\u00103\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010%R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010%R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "<init>", "()V", "", "b1", "Lcom/oplus/aiunit/vision/bcp$c;", "ability", "X0", "(Lcom/oplus/aiunit/vision/bcp$c;)V", "o1", "U0", "e1", "j1", "X1", "S1", "A1", "Z1", "C1", "", "searchCityName", "z1", "(Ljava/lang/String;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "v1", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroid/text/SpannableString;", "T0", "()Landroid/text/SpannableString;", "Landroid/os/Bundle;", "savedInstanceState", "rootKey", "onCreatePreferences", "(Landroid/os/Bundle;Ljava/lang/String;)V", Node.I_TAG, "k", "Ljava/lang/String;", "tag", "Lcom/heytap/wearable/watch/weather/WeatherViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "S0", "()Lcom/heytap/wearable/watch/weather/WeatherViewModel;", "mViewModel", CmcdData.OBJECT_TYPE_MANIFEST, "Q0", "()Ljava/lang/String;", "mDeviceMac", "n", "R0", "mDeviceModel", "o", "mCurrCityName", "Lcom/heytap/wearable/watch/weather/api/WeatherApiImpl;", TtmlNode.TAG_P, "Lcom/heytap/wearable/watch/weather/api/WeatherApiImpl;", "mWeatherApiImpl", "q", "mSearchCityName", "Lcom/heytap/wearable/watch/weather/WeatherSearchCityView;", "r", "Lcom/heytap/wearable/watch/weather/WeatherSearchCityView;", "mWeatherSearchCityView", "Lcom/google/android/material/chip/ChipGroup;", CmcdData.STREAMING_FORMAT_SS, "Lcom/google/android/material/chip/ChipGroup;", "chipGroup", "", "", "t", "Ljava/util/List;", "ids", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeatherActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherActivity.kt\ncom/heytap/wearable/watch/weather/WeatherFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,424:1\n13537#2,3:425\n13537#2,3:428\n37#3:431\n36#3,3:432\n*S KotlinDebug\n*F\n+ 1 WeatherActivity.kt\ncom/heytap/wearable/watch/weather/WeatherFragment\n*L\n297#1:425,3\n303#1:428,3\n378#1:431\n378#1:432,3\n*E\n"})
/* loaded from: classes7.dex */
public final class WeatherFragment extends COUIPreferenceFragment {

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String mCurrCityName;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String mSearchCityName;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public WeatherSearchCityView mWeatherSearchCityView;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public ChipGroup chipGroup;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String tag = "HtWeather_WeatherActivity";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fdp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherFragment.u1(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceMac = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gdp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherFragment.s1(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hdp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherFragment.t1(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final WeatherApiImpl mWeatherApiImpl = new WeatherApiImpl();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> ids = CollectionsKt.mutableListOf(Integer.valueOf(R$id.chip10), Integer.valueOf(R$id.chip11), Integer.valueOf(R$id.chip12), Integer.valueOf(R$id.chip13), Integer.valueOf(R$id.chip14), Integer.valueOf(R$id.chip15), Integer.valueOf(R$id.chip16), Integer.valueOf(R$id.chip17), Integer.valueOf(R$id.chip18));

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/wearable/watch/weather/WeatherFragment$a", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements zde.f {
        public final /* synthetic */ AppCompatActivity a;
        public final /* synthetic */ WeatherFragment b;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/wearable/watch/weather/WeatherFragment$a$a", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.weather.WeatherFragment$a$a, reason: collision with other inner class name */
        public static final class C0502a implements zde.f {
            public final /* synthetic */ WeatherFragment a;

            public C0502a(WeatherFragment weatherFragment) {
                this.a = weatherFragment;
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void a() {
                this.a.R1();
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void b() {
            }
        }

        public a(AppCompatActivity appCompatActivity, WeatherFragment weatherFragment) {
            this.a = appCompatActivity;
            this.b = weatherFragment;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            new zde.d(this.a, 13).o(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}).r(true).n(new C0502a(this.b)).t();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/wearable/watch/weather/WeatherFragment$c", "Lcom/oplus/weatherservicesdk/BaseCallBack;", "", "Lcom/allawn/weather/common/vo/CityVO;", "newItems", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "p0", "onFail", "(Ljava/lang/String;)V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements BaseCallBack<List<? extends CityVO>> {
        public c() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<? extends CityVO> newItems) {
            f2b.c(WeatherFragment.this.tag, "searched city size: " + (newItems != null ? Integer.valueOf(newItems.size()) : null));
            List<? extends CityVO> list = newItems;
            if (list == null || list.isEmpty()) {
                WeatherSearchCityView weatherSearchCityView = WeatherFragment.this.mWeatherSearchCityView;
                if (weatherSearchCityView != null) {
                    weatherSearchCityView.setViewType(2);
                    return;
                }
                return;
            }
            WeatherSearchCityView weatherSearchCityView2 = WeatherFragment.this.mWeatherSearchCityView;
            if (weatherSearchCityView2 != null) {
                weatherSearchCityView2.setViewType(1);
            }
            WeatherSearchCityView weatherSearchCityView3 = WeatherFragment.this.mWeatherSearchCityView;
            if (weatherSearchCityView3 != null) {
                weatherSearchCityView3.setItems(newItems);
            }
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String p0) {
            f2b.g(WeatherFragment.this.tag, p0);
            WeatherSearchCityView weatherSearchCityView = WeatherFragment.this.mWeatherSearchCityView;
            if (weatherSearchCityView != null) {
                weatherSearchCityView.setViewType(2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/wearable/watch/weather/WeatherFragment$d", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "Lcom/allawn/weather/common/vo/CityVO;", "city", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/allawn/weather/common/vo/CityVO;)V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements WeatherCitySearchAdapter.a {
        public final /* synthetic */ BaseNearBottomSheetDialog a;
        public final /* synthetic */ WeatherFragment b;

        public d(BaseNearBottomSheetDialog baseNearBottomSheetDialog, WeatherFragment weatherFragment) {
            this.a = baseNearBottomSheetDialog;
            this.b = weatherFragment;
        }

        @Override // com.heytap.wearable.watch.weather.WeatherCitySearchAdapter.a
        public void a(CityVO city) {
            Intrinsics.checkNotNullParameter(city, "city");
            this.a.dismiss(true);
            WeatherViewModel weatherViewModelS0 = this.b.S0();
            String cityName = city.getCityName();
            Intrinsics.checkNotNullExpressionValue(cityName, "getCityName(...)");
            weatherViewModelS0.G(cityName);
            WeatherViewModel weatherViewModelS02 = this.b.S0();
            String locationKey = city.getLocationKey();
            Intrinsics.checkNotNullExpressionValue(locationKey, "getLocationKey(...)");
            weatherViewModelS02.H(locationKey, this.b.Q0());
        }
    }

    public static final void B1(WeatherFragment weatherFragment, DialogInterface dialogInterface, int i) {
        if (lo4.managerApi.isConnected(weatherFragment.Q0())) {
            WeatherViewModel weatherViewModelS0 = weatherFragment.S0();
            String strQ0 = weatherFragment.Q0();
            Intrinsics.checkNotNull(strQ0);
            weatherViewModelS0.F(strQ0, i);
        } else {
            iin.e(weatherFragment.getString(R$string.lib_base_device_disconnected_retry_later));
        }
        dialogInterface.dismiss();
    }

    public static final boolean L1(WeatherFragment weatherFragment, DevicePageLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.z1(weatherFragment.mSearchCityName);
        return false;
    }

    public static final void N1(WeatherFragment weatherFragment, String str, BaseNearBottomSheetDialog baseNearBottomSheetDialog, View view) {
        f2b.o(weatherFragment.tag, "hotCityClicked: " + str);
        if (!wrc.f(weatherFragment.getContext())) {
            iin.e(weatherFragment.getString(R$string.lib_base_network_error_and_tips));
            return;
        }
        WeatherViewModel weatherViewModelS0 = weatherFragment.S0();
        Intrinsics.checkNotNull(str);
        weatherViewModelS0.G(str);
        weatherFragment.S0().E(str, weatherFragment.Q0());
        baseNearBottomSheetDialog.dismiss(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Q0() {
        return (String) this.mDeviceMac.getValue();
    }

    public static final void U1(WeatherFragment weatherFragment, DialogInterface dialogInterface, int i) {
        if (lo4.managerApi.isConnected(weatherFragment.Q0())) {
            WeatherViewModel weatherViewModelS0 = weatherFragment.S0();
            String strQ0 = weatherFragment.Q0();
            Intrinsics.checkNotNull(strQ0);
            weatherViewModelS0.I(strQ0, i);
        } else {
            iin.e(weatherFragment.getString(R$string.lib_base_device_disconnected_retry_later));
        }
        dialogInterface.dismiss();
    }

    public static final Unit V0(COUIJumpPreference cOUIJumpPreference, WeatherFragment weatherFragment, Integer num) {
        Integer[] numArrA = d0o.a();
        Intrinsics.checkNotNull(num);
        cOUIJumpPreference.setSummary(weatherFragment.getString(numArrA[num.intValue()].intValue()));
        return Unit.INSTANCE;
    }

    public static final boolean W0(WeatherFragment weatherFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.A1();
        return true;
    }

    public static final void Y1(WeatherFragment weatherFragment, DialogInterface dialogInterface, int i) {
        if (lo4.managerApi.isConnected(weatherFragment.Q0())) {
            WeatherViewModel weatherViewModelS0 = weatherFragment.S0();
            String strQ0 = weatherFragment.Q0();
            Intrinsics.checkNotNull(strQ0);
            weatherViewModelS0.K(strQ0, i);
        } else {
            iin.e(weatherFragment.getString(R$string.lib_base_device_disconnected_retry_later));
        }
        dialogInterface.dismiss();
    }

    public static final Unit Z0(COUIJumpPreference cOUIJumpPreference, WeatherFragment weatherFragment, String str) {
        if (TextUtils.isEmpty(str)) {
            cOUIJumpPreference.setSummary(weatherFragment.getString(com.heytap.wearable.watch.R$string.watch_interconnection_not_select));
        } else {
            cOUIJumpPreference.setSummary(str);
            weatherFragment.mCurrCityName = str;
        }
        return Unit.INSTANCE;
    }

    public static final boolean a1(WeatherFragment weatherFragment, Preference it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.C1();
        return true;
    }

    public static final boolean c1(WeatherFragment weatherFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = weatherFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        weatherFragment.v1((AppCompatActivity) activity);
        return true;
    }

    public static final Unit f1(COUIJumpPreference cOUIJumpPreference, WeatherFragment weatherFragment, Integer num) {
        Integer[] numArrB = d0o.b();
        Intrinsics.checkNotNull(num);
        cOUIJumpPreference.setSummary(weatherFragment.getString(numArrB[num.intValue()].intValue()));
        return Unit.INSTANCE;
    }

    public static final void h2(WeatherFragment weatherFragment, DialogInterface dialogInterface, int i) {
        if (lo4.managerApi.isConnected(weatherFragment.Q0())) {
            WeatherViewModel weatherViewModelS0 = weatherFragment.S0();
            String strQ0 = weatherFragment.Q0();
            Intrinsics.checkNotNull(strQ0);
            weatherViewModelS0.L(strQ0, i);
        } else {
            iin.e(weatherFragment.getString(R$string.lib_base_device_disconnected_retry_later));
        }
        dialogInterface.dismiss();
    }

    public static final boolean i1(WeatherFragment weatherFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.S1();
        return true;
    }

    public static final Unit k1(COUIJumpPreference cOUIJumpPreference, WeatherFragment weatherFragment, Integer num) {
        Integer[] numArrC = d0o.c();
        Intrinsics.checkNotNull(num);
        cOUIJumpPreference.setSummary(weatherFragment.getString(numArrC[num.intValue()].intValue()));
        if (lo4.managerApi.isConnected(weatherFragment.Q0())) {
            f2b.o(weatherFragment.tag, "debounced, ready to sync weather");
            LocalBroadcastManager.getInstance(cOUIJumpPreference.getContext()).sendBroadcast(new Intent("com.op.smartwear.native.weather.RECEIVER"));
        } else {
            f2b.v(weatherFragment.tag, "disconnected, can't sync weather");
        }
        return Unit.INSTANCE;
    }

    public static final boolean n1(WeatherFragment weatherFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.X1();
        return true;
    }

    public static final Unit q1(COUIJumpPreference cOUIJumpPreference, WeatherFragment weatherFragment, Integer num) {
        Integer[] numArrD = d0o.d();
        Intrinsics.checkNotNull(num);
        cOUIJumpPreference.setSummary(weatherFragment.getString(numArrD[num.intValue()].intValue()));
        return Unit.INSTANCE;
    }

    public static final boolean r1(WeatherFragment weatherFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherFragment.Z1();
        return true;
    }

    public static final String s1(WeatherFragment weatherFragment) {
        Bundle arguments = weatherFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("currentMac");
        }
        return null;
    }

    public static final String t1(WeatherFragment weatherFragment) {
        Bundle arguments = weatherFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("settingsDeviceMacType");
        }
        return null;
    }

    public static final WeatherViewModel u1(WeatherFragment weatherFragment) {
        return (WeatherViewModel) ViewModelProviders.of(weatherFragment).get(WeatherViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z1(String searchCityName) {
        WeatherSearchCityView weatherSearchCityView = this.mWeatherSearchCityView;
        if (weatherSearchCityView != null) {
            weatherSearchCityView.setVisibility(0);
        }
        ChipGroup chipGroup = this.chipGroup;
        if (chipGroup != null) {
            chipGroup.setVisibility(8);
        }
        if (!wrc.f(getActivity())) {
            WeatherSearchCityView weatherSearchCityView2 = this.mWeatherSearchCityView;
            if (weatherSearchCityView2 != null) {
                weatherSearchCityView2.setViewType(3);
                return;
            }
            return;
        }
        WeatherSearchCityView weatherSearchCityView3 = this.mWeatherSearchCityView;
        if (weatherSearchCityView3 != null) {
            weatherSearchCityView3.setViewType(0);
        }
        f2b.c(this.tag, "search city, name: " + searchCityName);
        this.mWeatherApiImpl.k0(searchCityName, new c());
    }

    public final void A1() {
        WeatherViewModel weatherViewModelS0 = S0();
        String strQ0 = Q0();
        Intrinsics.checkNotNull(strQ0);
        COUIListBottomSheetDialog cOUIListBottomSheetDialogCreateDialog = new COUIListBottomSheetDialog.Builder(getContext(), R$style.lib_base_AppTheme).setTitle((CharSequence) getString(com.heytap.wearable.watch.R$string.watch_interconnection_air_pressure_title)).setSingleChoiceItems((CharSequence[]) afp.h(d0o.a()), weatherViewModelS0.s(strQ0), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ndp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WeatherFragment.B1(this.i, dialogInterface, i);
            }
        }).createDialog();
        Intrinsics.checkNotNullExpressionValue(cOUIListBottomSheetDialogCreateDialog, "createDialog(...)");
        cOUIListBottomSheetDialogCreateDialog.show();
    }

    public final void C1() throws Resources.NotFoundException {
        ChipGroup chipGroup;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            final BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(activity, com.support.panel.R$style.DefaultBottomSheetDialog);
            View viewInflate = LayoutInflater.from(activity).inflate(R$layout.layout_weather_city_dialog, (ViewGroup) null);
            int i = 0;
            baseNearBottomSheetDialog.getBehavior().setDraggable(false);
            WeatherSearchCityView weatherSearchCityView = (WeatherSearchCityView) viewInflate.findViewById(R$id.weather_search_city_view);
            this.mWeatherSearchCityView = weatherSearchCityView;
            if (weatherSearchCityView != null) {
                weatherSearchCityView.setOnItemClickListener(new d(baseNearBottomSheetDialog, this));
            }
            WeatherSearchCityView weatherSearchCityView2 = this.mWeatherSearchCityView;
            if (weatherSearchCityView2 != null) {
                weatherSearchCityView2.setOnRetryListener(new Function1() { // from class: com.oplus.aiunit.vision.idp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(WeatherFragment.L1(this.i, (DevicePageLayout) obj));
                    }
                });
            }
            this.chipGroup = (ChipGroup) viewInflate.findViewById(R$id.rv_hot_city);
            String strV = S0().v();
            String[] stringArray = getResources().getStringArray(R$array.watch_interconnection_international_hot_cities);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            int length = stringArray.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i3 + 1;
                if (Intrinsics.areEqual(stringArray[i2], strV) && (chipGroup = this.chipGroup) != null) {
                    chipGroup.check(this.ids.get(i3).intValue());
                }
                i2++;
                i3 = i4;
            }
            int length2 = stringArray.length;
            int i5 = 0;
            while (i < length2) {
                final String str = stringArray[i];
                int i6 = i5 + 1;
                COUIChip cOUIChip = (COUIChip) viewInflate.findViewById(this.ids.get(i5).intValue());
                if (cOUIChip != null) {
                    cOUIChip.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jdp
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WeatherFragment.N1(this.i, str, baseNearBottomSheetDialog, view);
                        }
                    });
                }
                i++;
                i5 = i6;
            }
            View viewFindViewById = viewInflate.findViewById(R$id.sv_city);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((COUISearchView) viewFindViewById).setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.heytap.wearable.watch.weather.WeatherFragment$showCityDialog$1$5
                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextChange(String newText) {
                    if (!TextUtils.isEmpty(newText)) {
                        this.a.mSearchCityName = newText;
                        WeatherFragment weatherFragment = this.a;
                        weatherFragment.z1(weatherFragment.mSearchCityName);
                        return true;
                    }
                    ChipGroup chipGroup2 = this.a.chipGroup;
                    if (chipGroup2 != null) {
                        chipGroup2.setVisibility(0);
                    }
                    WeatherSearchCityView weatherSearchCityView3 = this.a.mWeatherSearchCityView;
                    if (weatherSearchCityView3 == null) {
                        return true;
                    }
                    weatherSearchCityView3.setVisibility(8);
                    return true;
                }

                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextSubmit(String query) {
                    return true;
                }
            });
            baseNearBottomSheetDialog.setContentView(viewInflate);
            baseNearBottomSheetDialog.setTitle(com.heytap.wearable.watch.R$string.watch_interconnection_add_city_2);
            baseNearBottomSheetDialog.setCancelable(true);
            baseNearBottomSheetDialog.show();
        }
    }

    public final String R0() {
        return (String) this.mDeviceModel.getValue();
    }

    public final void R1() {
        iin.e(getString(com.heytap.wearable.watch.R$string.watch_interconnection_loc_permission_granted));
    }

    public final WeatherViewModel S0() {
        return (WeatherViewModel) this.mViewModel.getValue();
    }

    public final void S1() {
        WeatherViewModel weatherViewModelS0 = S0();
        String strQ0 = Q0();
        Intrinsics.checkNotNull(strQ0);
        COUIListBottomSheetDialog cOUIListBottomSheetDialogCreateDialog = new COUIListBottomSheetDialog.Builder(getContext(), R$style.lib_base_AppTheme).setTitle((CharSequence) getString(com.heytap.wearable.watch.R$string.watch_interconnection_wind_title)).setSingleChoiceItems((CharSequence[]) afp.h(d0o.b()), weatherViewModelS0.x(strQ0), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.kdp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WeatherFragment.U1(this.i, dialogInterface, i);
            }
        }).createDialog();
        Intrinsics.checkNotNullExpressionValue(cOUIListBottomSheetDialogCreateDialog, "createDialog(...)");
        cOUIListBottomSheetDialogCreateDialog.show();
    }

    public final SpannableString T0() {
        String string = getString(com.heytap.wearable.watch.R$string.watch_interconnection_always_allow);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(com.heytap.wearable.watch.R$string.watch_interconnection_location_permission_desc_2, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null);
        int length = string.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(string2);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(activity, R$color.coui_color_primary_blue)), iIndexOf$default, length, 18);
        }
        return spannableString;
    }

    public final void U0(bcp.c ability) {
        final COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("ll_air_pressure");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_air_pressure_title));
            S0().t().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.sdp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WeatherFragment.V0(cOUIJumpPreference, this, (Integer) obj);
                }
            }));
        } else {
            cOUIJumpPreference = null;
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.tdp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.W0(this.a, preference);
                }
            });
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(ability.c1());
        }
    }

    public final void X0(bcp.c ability) {
        final COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("ll_city");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_default_city));
            S0().u().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.qdp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WeatherFragment.Z0(cOUIJumpPreference, this, (String) obj);
                }
            }));
        } else {
            cOUIJumpPreference = null;
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.rdp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.a1(this.a, preference);
                }
            });
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(ability.d6());
        }
    }

    public final void X1() {
        WeatherViewModel weatherViewModelS0 = S0();
        String strQ0 = Q0();
        Intrinsics.checkNotNull(strQ0);
        COUIListBottomSheetDialog cOUIListBottomSheetDialogCreateDialog = new COUIListBottomSheetDialog.Builder(getContext(), R$style.lib_base_AppTheme).setTitle((CharSequence) getString(com.heytap.wearable.watch.R$string.watch_interconnection_temperature_title)).setSingleChoiceItems((CharSequence[]) afp.h(d0o.c()), weatherViewModelS0.A(strQ0), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mdp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WeatherFragment.Y1(this.i, dialogInterface, i);
            }
        }).createDialog();
        Intrinsics.checkNotNullExpressionValue(cOUIListBottomSheetDialogCreateDialog, "createDialog(...)");
        cOUIListBottomSheetDialogCreateDialog.show();
    }

    public final void Z1() {
        WeatherViewModel weatherViewModelS0 = S0();
        String strQ0 = Q0();
        Intrinsics.checkNotNull(strQ0);
        COUIListBottomSheetDialog cOUIListBottomSheetDialogCreateDialog = new COUIListBottomSheetDialog.Builder(getContext(), R$style.lib_base_AppTheme).setTitle((CharSequence) getString(com.heytap.wearable.watch.R$string.watch_interconnection_visibility_title)).setSingleChoiceItems((CharSequence[]) afp.h(d0o.d()), weatherViewModelS0.C(strQ0), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ldp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WeatherFragment.h2(this.i, dialogInterface, i);
            }
        }).createDialog();
        Intrinsics.checkNotNullExpressionValue(cOUIListBottomSheetDialogCreateDialog, "createDialog(...)");
        cOUIListBottomSheetDialogCreateDialog.show();
    }

    public final void b1() {
        COUIPagerFooterPreference cOUIPagerFooterPreference = (COUIPagerFooterPreference) findPreference("location_foot");
        if (cOUIPagerFooterPreference != null) {
            cOUIPagerFooterPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_location_permission));
            cOUIPagerFooterPreference.setSummary(T0());
        } else {
            cOUIPagerFooterPreference = null;
        }
        if (cOUIPagerFooterPreference != null) {
            cOUIPagerFooterPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.pdp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.c1(this.a, preference);
                }
            });
        }
    }

    public final void e1(bcp.c ability) {
        final COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("ll_speed");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_wind_title));
            S0().y().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ddp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WeatherFragment.f1(cOUIJumpPreference, this, (Integer) obj);
                }
            }));
        } else {
            cOUIJumpPreference = null;
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.odp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.i1(this.a, preference);
                }
            });
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(ability.z0());
        }
    }

    public final void j1(bcp.c ability) {
        final COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("ll_unit");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_temperature_title));
            S0().B().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.wdp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WeatherFragment.k1(cOUIJumpPreference, this, (Integer) obj);
                }
            }));
        } else {
            cOUIJumpPreference = null;
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.edp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.n1(this.a, preference);
                }
            });
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(ability.T0());
        }
    }

    public final void o1(bcp.c ability) {
        final COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("ll_visibility");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setTitle(getString(com.heytap.wearable.watch.R$string.watch_interconnection_visibility_title));
            S0().D().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.udp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WeatherFragment.q1(cOUIJumpPreference, this, (Integer) obj);
                }
            }));
        } else {
            cOUIJumpPreference = null;
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.vdp
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return WeatherFragment.r1(this.a, preference);
                }
            });
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(ability.g3());
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        f2b.o(this.tag, "onCreatePreferences: ");
        addPreferencesFromResource(R$xml.preference_weather);
        bcp.c cVarB = ecp.b(R0());
        j1(cVarB);
        e1(cVarB);
        U0(cVarB);
        o1(cVarB);
        X0(cVarB);
        b1();
        String strQ0 = Q0();
        if (strQ0 != null) {
            S0().N(strQ0);
        }
    }

    public final void v1(AppCompatActivity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        new zde.d(activity, 13).o((String[]) arrayList.toArray(new String[0])).n(new a(activity, this)).t();
    }
}
