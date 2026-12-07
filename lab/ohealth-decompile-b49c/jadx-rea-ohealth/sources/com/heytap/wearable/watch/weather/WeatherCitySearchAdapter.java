package com.heytap.wearable.watch.weather;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.allawn.weather.common.vo.CityVO;
import com.heytap.wearable.watch.R$id;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.weather.WeatherCitySearchAdapter;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$ViewHolder;", "holder", "position", "", "u", "(Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$ViewHolder;I)V", "", "Lcom/allawn/weather/common/vo/CityVO;", "newItems", "x", "(Ljava/util/List;)V", "getItemCount", "()I", "Landroid/content/Context;", "context", "cityVO", "Landroid/text/SpannableString;", "t", "(Landroid/content/Context;Lcom/allawn/weather/common/vo/CityVO;)Landroid/text/SpannableString;", "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "getOnItemClickListener", "()Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "setOnItemClickListener", "(Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;)V", "onItemClickListener", "", "j", "Ljava/util/List;", "items", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ViewHolder", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WeatherCitySearchAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public a onItemClickListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<CityVO> items = new ArrayList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "G", "()Landroid/widget/TextView;", "tvCity", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView tvCity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_city);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvCity = (TextView) viewFindViewById;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getTvCity() {
            return this.tvCity;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherCitySearchAdapter$a;", "", "Lcom/allawn/weather/common/vo/CityVO;", "city", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/allawn/weather/common/vo/CityVO;)V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull CityVO city);
    }

    public static final void v(WeatherCitySearchAdapter weatherCitySearchAdapter, CityVO cityVO, View view) {
        a aVar = weatherCitySearchAdapter.onItemClickListener;
        if (aVar != null) {
            aVar.a(cityVO);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    public final void setOnItemClickListener(@Nullable a aVar) {
        this.onItemClickListener = aVar;
    }

    public final SpannableString t(Context context, CityVO cityVO) {
        String str;
        String cityName = cityVO.getCityName();
        if (TextUtils.isEmpty(cityVO.getTertiaryName())) {
            str = cityName;
        } else {
            str = cityName + "，" + cityVO.getTertiaryName();
        }
        if (!TextUtils.isEmpty(cityVO.getSecondaryName())) {
            str = str + "，" + cityVO.getSecondaryName();
        }
        if (!TextUtils.isEmpty(cityVO.getCountryName())) {
            str = str + "，" + cityVO.getCountryName();
        }
        String str2 = str;
        SpannableString spannableString = new SpannableString(str2);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getColor(R$color.coui_color_primary_blue));
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(cityName);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, cityName, 0, false, 6, (Object) null);
        spannableString.setSpan(foregroundColorSpan, iIndexOf$default, cityName.length() + iIndexOf$default, 33);
        return spannableString;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final CityVO cityVO = this.items.get(position);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zcp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeatherCitySearchAdapter.v(this.i, cityVO, view);
            }
        });
        TextView tvCity = holder.getTvCity();
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tvCity.setText(t(context, cityVO));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_search_weather_city, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public final void x(@NotNull List<? extends CityVO> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items.clear();
        this.items.addAll(newItems);
        notifyDataSetChanged();
    }
}
