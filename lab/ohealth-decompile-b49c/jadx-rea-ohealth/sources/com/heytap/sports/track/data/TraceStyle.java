package com.heytap.sports.track.data;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.track.TrackAniViewModelKt;
import com.heytap.sports.track.widget.SImageView;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.gzg;
import com.oplus.aiunit.vision.hsl;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.x63;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0010H\u0086@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010$R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b0\u0010$R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u0010$R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u00105\u001a\u0004\b6\u00107R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\b8\u00107R\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b*\u0010$R$\u0010>\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b-\u0010<\"\u0004\b3\u0010=R$\u0010A\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b@\u0010<\"\u0004\b1\u0010=R\"\u0010B\u001a\u00020\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010+\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/heytap/sports/track/data/TraceStyle;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "id", "", "color", "startMarker", "endMarker", "cover", "", "anchorX", "anchorY", "name", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFLjava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Bitmap;", "o", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "viewHolder", "p1", "", "", "p2", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "p3", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", CmcdData.STREAMING_FORMAT_HLS, "j", "Ljava/lang/String;", "getColor", "k", CmcdData.STREAM_TYPE_LIVE, "f", CmcdData.OBJECT_TYPE_MANIFEST, "getCover", UserInfo.SEX_FEMALE, "c", "()F", "d", TtmlNode.TAG_P, "q", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "startBitmap", "r", "g", "finishBitmap", "colorInt", "e", "setColorInt", "(I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"SupportAnnotationUsage"})
/* loaded from: classes7.dex */
public final /* data */ class TraceStyle extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int id;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @SerializedName("color")
    @NotNull
    private final String color;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @SerializedName("startMarker")
    @NotNull
    private final String startMarker;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @SerializedName("endMarker")
    @NotNull
    private final String endMarker;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @SerializedName("cover")
    @NotNull
    private final String cover;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @SerializedName("anchorX")
    private final float anchorX;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @SerializedName("anchorY")
    private final float anchorY;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    @NotNull
    private final String name;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public transient Bitmap startBitmap;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public transient Bitmap finishBitmap;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/track/data/TraceStyle$a", "Lcom/oplus/aiunit/vision/x63;", "Lcom/oplus/aiunit/vision/cn1;", "pool", "Landroid/graphics/Bitmap;", "toTransform", "", "outWidth", "outHeight", "c", "(Lcom/oplus/aiunit/vision/cn1;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends x63 {
        @Override // com.oplus.aiunit.vision.x63, com.oplus.aiunit.vision.fn1
        public Bitmap c(cn1 pool, Bitmap toTransform, int outWidth, int outHeight) {
            Intrinsics.checkNotNullParameter(pool, "pool");
            Intrinsics.checkNotNullParameter(toTransform, "toTransform");
            Bitmap bitmapC = super.c(pool, toTransform, outWidth, outHeight);
            Intrinsics.checkNotNullExpressionValue(bitmapC, "transform(...)");
            return hsl.d(bitmapC, null, 1, null);
        }
    }

    public TraceStyle() {
        this(0, null, null, null, null, 0.0f, 0.0f, null, 255, null);
    }

    @Nullable
    public final Object b(@NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TraceStyle$finishBitmap$2(this, null), continuation);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.track_custom_style_item;
    }

    /* renamed from: c, reason: from getter */
    public final float getAnchorX() {
        return this.anchorX;
    }

    /* renamed from: d, reason: from getter */
    public final float getAnchorY() {
        return this.anchorY;
    }

    public final int e() {
        boolean zStartsWith$default = StringsKt.startsWith$default(this.color, "#", false, 2, (Object) null);
        String str = this.color;
        return zStartsWith$default ? Color.parseColor(str) : Integer.parseInt(str);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceStyle)) {
            return false;
        }
        TraceStyle traceStyle = (TraceStyle) other;
        return this.id == traceStyle.id && Intrinsics.areEqual(this.color, traceStyle.color) && Intrinsics.areEqual(this.startMarker, traceStyle.startMarker) && Intrinsics.areEqual(this.endMarker, traceStyle.endMarker) && Intrinsics.areEqual(this.cover, traceStyle.cover) && Float.compare(this.anchorX, traceStyle.anchorX) == 0 && Float.compare(this.anchorY, traceStyle.anchorY) == 0 && Intrinsics.areEqual(this.name, traceStyle.name);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getEndMarker() {
        return this.endMarker;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Bitmap getFinishBitmap() {
        return this.finishBitmap;
    }

    /* renamed from: h, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.color.hashCode()) * 31) + this.startMarker.hashCode()) * 31) + this.endMarker.hashCode()) * 31) + this.cover.hashCode()) * 31) + Float.hashCode(this.anchorX)) * 31) + Float.hashCode(this.anchorY)) * 31) + this.name.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Bitmap getStartBitmap() {
        return this.startBitmap;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getStartMarker() {
        return this.startMarker;
    }

    public final void l(@Nullable Bitmap bitmap) {
        this.finishBitmap = bitmap;
    }

    public final void m(@Nullable Bitmap bitmap) {
        this.startBitmap = bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@NotNull Continuation<? super Bitmap> continuation) {
        TraceStyle$startBitmap$1 traceStyle$startBitmap$1;
        if (continuation instanceof TraceStyle$startBitmap$1) {
            traceStyle$startBitmap$1 = (TraceStyle$startBitmap$1) continuation;
            int i = traceStyle$startBitmap$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                traceStyle$startBitmap$1.label = i - Integer.MIN_VALUE;
            } else {
                traceStyle$startBitmap$1 = new TraceStyle$startBitmap$1(this, continuation);
            }
        }
        Object objWithContext = traceStyle$startBitmap$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = traceStyle$startBitmap$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TraceStyle$startBitmap$2 traceStyle$startBitmap$2 = new TraceStyle$startBitmap$2(this, null);
            traceStyle$startBitmap$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, traceStyle$startBitmap$2, traceStyle$startBitmap$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final Bitmap o(Drawable drawable) {
        return DrawableKt.toBitmap$default(drawable, RangesKt.coerceAtLeast(drawable.getIntrinsicWidth(), hsl.a), RangesKt.coerceAtLeast(drawable.getIntrinsicHeight(), hsl.a), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder viewHolder, int p1, @Nullable List<Object> p2, @Nullable OnViewClickListener<?> p3) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        int i = R$id.custom_style_item_ic;
        ImageView imageView = (SImageView) viewHolder.getView(i);
        if (StringsKt.contains$default((CharSequence) this.cover, (CharSequence) "usercenter-avatar", false, 2, (Object) null)) {
            imageView.setBackgroundResource(R$drawable.ic_track_style_bg);
            int iB = w0h.b(18.0f);
            imageView.setPadding(iB, iB, iB, iB);
            hsl.e(this.cover).s0(new a()).b0(hsl.a).I0(imageView);
            if (this.startBitmap == null) {
                R r = com.bumptech.glide.a.t(jf8.a()).e().Q0(this.cover).s0(new x63()).b0(hsl.a).W0().get();
                Intrinsics.checkNotNullExpressionValue(r, "get(...)");
                Bitmap bitmapD = hsl.d((Bitmap) r, null, 1, null);
                this.startBitmap = bitmapD;
                this.finishBitmap = bitmapD;
            }
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(cc2.a(viewHolder.getActivity()) ? "#5C5C5C" : "#EDEDED"));
            gradientDrawable.setCornerRadius(w0h.b(18.0f));
            imageView.setBackground(gradientDrawable);
            Integer num = gzg.a().get(this.cover);
            Intrinsics.checkNotNull(num);
            imageView.setImageResource(num.intValue());
        }
        viewHolder.itemView.setEnabled(TrackAniViewModelKt.a().getTraceStyle().id != this.id);
        ((ImageView) viewHolder.getView(i)).setSelected(TrackAniViewModelKt.a().getTraceStyle().id == this.id);
        int i2 = R$id.custom_style_item_name;
        Integer num2 = gzg.a().get(this.name);
        Intrinsics.checkNotNull(num2);
        viewHolder.setText(i2, num2.intValue());
    }

    @NotNull
    public String toString() {
        return "TraceStyle(id=" + this.id + ", color=" + this.color + ", startMarker=" + this.startMarker + ", endMarker=" + this.endMarker + ", cover=" + this.cover + ", anchorX=" + this.anchorX + ", anchorY=" + this.anchorY + ", name=" + this.name + ")";
    }

    public /* synthetic */ TraceStyle(int i, String str, String str2, String str3, String str4, float f, float f2, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "#29CD68" : str, (i2 & 4) != 0 ? "ic_line_start_run" : str2, (i2 & 8) != 0 ? "ic_line_finish" : str3, (i2 & 16) != 0 ? "ic_track_style_def" : str4, (i2 & 32) != 0 ? 0.5f : f, (i2 & 64) != 0 ? 0.8f : f2, (i2 & 128) != 0 ? "sports_track_style_def" : str5);
    }

    public TraceStyle(int i, @ColorInt @NotNull String color, @NotNull String startMarker, @NotNull String endMarker, @NotNull String cover, float f, float f2, @NotNull String name) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(startMarker, "startMarker");
        Intrinsics.checkNotNullParameter(endMarker, "endMarker");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.color = color;
        this.startMarker = startMarker;
        this.endMarker = endMarker;
        this.cover = cover;
        this.anchorX = f;
        this.anchorY = f2;
        this.name = name;
    }
}
