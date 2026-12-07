package com.heytap.wearable.watch.weather;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.allawn.weather.common.vo.CityVO;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.wearable.watch.R$id;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.weather.WeatherCitySearchAdapter;
import com.heytap.wearable.watch.weather.WeatherSearchCityView;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.vki;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 C2\u00020\u0001:\u0001DB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J0\u0010 \u001a\u00020\u000e2!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019¢\u0006\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b:\u00107R\u001b\u0010?\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherSearchCityView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "showView", "", "setCurrView", "(Landroid/view/View;)V", "viewType", "setViewType", "(I)V", "", "Lcom/allawn/weather/common/vo/CityVO;", "newItems", "setItems", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "Lkotlin/ParameterName;", "name", "view", "", "onRetry", "setOnRetryListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "getOnItemClickListener", "()Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "setOnItemClickListener", "(Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;)V", "onItemClickListener", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Lkotlin/Lazy;", "getMRvHotCity", "()Landroidx/recyclerview/widget/RecyclerView;", "mRvHotCity", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter;", "k", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter;", "mAdapter", "Landroid/view/ViewStub;", CmcdData.STREAM_TYPE_LIVE, "getMLayoutEmpty", "()Landroid/view/ViewStub;", "mLayoutEmpty", CmcdData.OBJECT_TYPE_MANIFEST, "getMLayoutLoading", "mLayoutLoading", "n", "getMErrorPage", "()Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "mErrorPage", "o", "Landroid/view/View;", "mCurrView", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WeatherSearchCityView extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public WeatherCitySearchAdapter.a onItemClickListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRvHotCity;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public WeatherCitySearchAdapter mAdapter;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLayoutEmpty;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLayoutLoading;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mErrorPage;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View mCurrView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeatherSearchCityView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mRvHotCity = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.l(this.i);
            }
        });
        this.mLayoutEmpty = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.j(this.i);
            }
        });
        this.mLayoutLoading = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.k(this.i);
            }
        });
        this.mErrorPage = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.i(this.i);
            }
        });
        View.inflate(getContext(), R$layout.layout_weather_city_view, this);
        getMErrorPage().setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    private final DevicePageLayout getMErrorPage() {
        Object value = this.mErrorPage.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DevicePageLayout) value;
    }

    private final ViewStub getMLayoutEmpty() {
        Object value = this.mLayoutEmpty.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewStub) value;
    }

    private final ViewStub getMLayoutLoading() {
        Object value = this.mLayoutLoading.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewStub) value;
    }

    private final RecyclerView getMRvHotCity() {
        Object value = this.mRvHotCity.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public static final DevicePageLayout i(WeatherSearchCityView weatherSearchCityView) {
        return (DevicePageLayout) weatherSearchCityView.findViewById(R$id.error_page);
    }

    public static final ViewStub j(WeatherSearchCityView weatherSearchCityView) {
        return (ViewStub) weatherSearchCityView.findViewById(R$id.vs_empty_city);
    }

    public static final ViewStub k(WeatherSearchCityView weatherSearchCityView) {
        return (ViewStub) weatherSearchCityView.findViewById(R$id.vs_loading_city);
    }

    public static final RecyclerView l(WeatherSearchCityView weatherSearchCityView) {
        return (RecyclerView) weatherSearchCityView.findViewById(R$id.rv_search_city);
    }

    public static final void m(WeatherSearchCityView weatherSearchCityView, List list, vki it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherSearchCityView.setItems(list);
    }

    public static final boolean n(Function1 function1, DevicePageLayout devicePageLayout) {
        return ((Boolean) function1.invoke(devicePageLayout)).booleanValue();
    }

    public static final void o(WeatherSearchCityView weatherSearchCityView, View view, vki it) {
        Intrinsics.checkNotNullParameter(it, "it");
        weatherSearchCityView.setCurrView(view);
    }

    private final void setCurrView(View showView) {
        View view = this.mCurrView;
        if (view != null) {
            view.setVisibility(8);
        }
        showView.setVisibility(0);
        this.mCurrView = showView;
    }

    @Nullable
    public final WeatherCitySearchAdapter.a getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setItems(@NotNull final List<? extends CityVO> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        if (!Looper.getMainLooper().isCurrentThread()) {
            lki.f(new gli() { // from class: com.oplus.aiunit.vision.rep
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) {
                    WeatherSearchCityView.m(this.a, newItems, vkiVar);
                }
            }).y(oc0.b()).v();
            return;
        }
        if (this.mAdapter == null) {
            getMRvHotCity().setLayoutManager(new LinearLayoutManager(getContext()));
            WeatherCitySearchAdapter weatherCitySearchAdapter = new WeatherCitySearchAdapter();
            this.mAdapter = weatherCitySearchAdapter;
            weatherCitySearchAdapter.setOnItemClickListener(this.onItemClickListener);
            getMRvHotCity().setAdapter(this.mAdapter);
        }
        WeatherCitySearchAdapter weatherCitySearchAdapter2 = this.mAdapter;
        if (weatherCitySearchAdapter2 != null) {
            weatherCitySearchAdapter2.x(newItems);
        }
    }

    public final void setOnItemClickListener(@Nullable WeatherCitySearchAdapter.a aVar) {
        this.onItemClickListener = aVar;
    }

    public final void setOnRetryListener(@NotNull final Function1<? super DevicePageLayout, Boolean> onRetry) {
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        getMErrorPage().setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.tep
            @Override // com.oplus.aiunit.vision.hgd
            public final boolean e3(DevicePageLayout devicePageLayout) {
                return WeatherSearchCityView.n(onRetry, devicePageLayout);
            }
        });
    }

    public final void setViewType(int viewType) {
        final View mLayoutLoading = viewType != 0 ? viewType != 1 ? viewType != 2 ? viewType != 3 ? getMLayoutLoading() : getMErrorPage() : getMLayoutEmpty() : getMRvHotCity() : getMLayoutLoading();
        if (Looper.getMainLooper().isCurrentThread()) {
            setCurrView(mLayoutLoading);
        } else {
            Intrinsics.checkNotNull(lki.f(new gli() { // from class: com.oplus.aiunit.vision.sep
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) {
                    WeatherSearchCityView.o(this.a, mLayoutLoading, vkiVar);
                }
            }).y(oc0.b()).v());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeatherSearchCityView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mRvHotCity = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.l(this.i);
            }
        });
        this.mLayoutEmpty = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.j(this.i);
            }
        });
        this.mLayoutLoading = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.k(this.i);
            }
        });
        this.mErrorPage = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.i(this.i);
            }
        });
        View.inflate(getContext(), R$layout.layout_weather_city_view, this);
        getMErrorPage().setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeatherSearchCityView(@NotNull Context context, @NotNull AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mRvHotCity = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.l(this.i);
            }
        });
        this.mLayoutEmpty = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.j(this.i);
            }
        });
        this.mLayoutLoading = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.k(this.i);
            }
        });
        this.mErrorPage = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WeatherSearchCityView.i(this.i);
            }
        });
        View.inflate(getContext(), R$layout.layout_weather_city_view, this);
        getMErrorPage().setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }
}
