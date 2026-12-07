package com.oplus.aiunit.vision;

import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sports.track.TrackAniViewModelKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010\u001b¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/y8b;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "mapType", "", "styleDataPath", "styleExtraPath", "", CervicalMucusRecord.Sensation.LIGHT, "cover", "name", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "viewHolder", "p1", "", "", "p2", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "p3", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "b", "j", "Ljava/lang/String;", "getStyleDataPath", "k", "getStyleExtraPath", CmcdData.STREAM_TYPE_LIVE, "Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/Integer;", "getCover", "()Ljava/lang/Integer;", "n", "c", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.y8b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class MapStyle extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int mapType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String styleDataPath;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String styleExtraPath;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean light;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer cover;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    public MapStyle() {
        this(0, null, null, false, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getLight() {
        return this.light;
    }

    /* renamed from: b, reason: from getter */
    public final int getMapType() {
        return this.mapType;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.sports.R$layout.track_custom_style_item;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapStyle)) {
            return false;
        }
        MapStyle mapStyle = (MapStyle) other;
        return this.mapType == mapStyle.mapType && Intrinsics.areEqual(this.styleDataPath, mapStyle.styleDataPath) && Intrinsics.areEqual(this.styleExtraPath, mapStyle.styleExtraPath) && this.light == mapStyle.light && Intrinsics.areEqual(this.cover, mapStyle.cover) && Intrinsics.areEqual(this.name, mapStyle.name);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.mapType) * 31;
        String str = this.styleDataPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.styleExtraPath;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.light)) * 31;
        Integer num = this.cover;
        return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.name.hashCode();
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder viewHolder, int p1, @Nullable List<Object> p2, @Nullable OnViewClickListener<?> p3) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Integer num = this.cover;
        if (num != null) {
            ((ImageView) viewHolder.getView(com.heytap.sports.R$id.custom_style_item_ic)).setImageResource(num.intValue());
        }
        viewHolder.itemView.setEnabled(!Intrinsics.areEqual(TrackAniViewModelKt.a().getMapStyle().name, this.name));
        ((ImageView) viewHolder.getView(com.heytap.sports.R$id.custom_style_item_ic)).setSelected(TrackAniViewModelKt.a().getMapStyle().name.equals(this.name));
        viewHolder.setText(com.heytap.sports.R$id.custom_style_item_name, this.name);
    }

    @NotNull
    public String toString() {
        return "MapStyle(mapType=" + this.mapType + ", styleDataPath=" + this.styleDataPath + ", styleExtraPath=" + this.styleExtraPath + ", light=" + this.light + ", cover=" + this.cover + ", name=" + this.name + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MapStyle(int i, String str, String str2, boolean z, Integer num, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? 1 : i;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        z = (i2 & 8) != 0 ? true : z;
        num = (i2 & 16) != 0 ? null : num;
        if ((i2 & 32) != 0) {
            str3 = jf8.a().getString(com.heytap.sports.R$string.sports_map_normal_v2);
            Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
        }
        this(i, str, str2, z, num, str3);
    }

    public MapStyle(int i, @Nullable String str, @Nullable String str2, boolean z, @Nullable Integer num, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mapType = i;
        this.styleDataPath = str;
        this.styleExtraPath = str2;
        this.light = z;
        this.cover = num;
        this.name = name;
    }
}
