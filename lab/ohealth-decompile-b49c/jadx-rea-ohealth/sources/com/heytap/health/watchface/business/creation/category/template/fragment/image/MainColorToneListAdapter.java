package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.view.FlexibleColorRoundView;
import com.heytap.health.watch.watchface.business.view.DominantToneSwatchView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickThumbView;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter;
import com.oplus.aiunit.vision.oin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0007\u0018\u0000 a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004bcdeBb\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u001fJ\u001f\u0010*\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020,2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b1\u0010\u0015J\u0015\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001b\u00107\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b=\u0010\u001cJ\u0015\u0010>\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b>\u0010\u001cJ\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\u001fJ\u001f\u0010E\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010FJ-\u0010J\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00042\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0GH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010+J\u0017\u0010M\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010\u0011RD\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00040G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010ER\u0016\u0010]\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ER\u0018\u0010`\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "color", "index", "", "onPick", "Lkotlin/Function1;", "toolType", "onToolClicked", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()I", "", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b;", "w", "()Ljava/util/List;", "oldItems", "newItems", "x", "(Ljava/util/List;Ljava/util/List;)V", "adapterPos", "D", "(I)V", CityBean.POS, "Q", "(I)I", "type", "R", "", "C", "(I)Z", "P", "toneIndex", "u", "holder", "position", "v", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;I)V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "z", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "y", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$c;", "visibility", "M", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$c;)V", "newTones", "N", "(Ljava/util/List;)V", "bgToneIndex", "bgColor", UserInfo.SEX_OTHER, "(ILjava/lang/Integer;)V", "K", "L", "B", "()V", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "I", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;", "", "", "payloads", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;ILjava/util/List;)V", ExifInterface.LONGITUDE_EAST, "J", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;)V", "getItemCount", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "j", "Lkotlin/jvm/functions/Function1;", "k", "Ljava/util/List;", "tones", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$c;", "toolVisibility", CmcdData.OBJECT_TYPE_MANIFEST, "selectedToneIndex", "n", "selectedToolType", "o", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;", "rainbowThumbViewHolder", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "b", "Holder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainColorToneListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainColorToneListAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,398:1\n1740#2,3:399\n1788#2,4:402\n1878#2,3:406\n360#2,7:409\n*S KotlinDebug\n*F\n+ 1 MainColorToneListAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter\n*L\n80#1:399,3\n95#1:402,4\n109#1:406,3\n225#1:409,7\n*E\n"})
/* loaded from: classes2.dex */
public final class MainColorToneListAdapter extends RecyclerView.Adapter<Holder> {
    public static final int q = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, Integer, Unit> onPick;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> onToolClicked;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> tones;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public ToolVisibility toolVisibility;

    /* renamed from: m, reason: from kotlin metadata */
    public int selectedToneIndex;

    /* renamed from: n, reason: from kotlin metadata */
    public int selectedToolType;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Holder rainbowThumbViewHolder;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/FrameLayout;", "root", "<init>", "(Landroid/widget/FrameLayout;)V", "Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView;", "J", "()Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView;", "swatch", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "icon", "Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", "k", "Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", "I", "()Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", "round", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", "H", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", "rainbowThumbView", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Holder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final DominantToneSwatchView swatch;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView icon;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final FlexibleColorRoundView round;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final HandPaintColorPickThumbView rainbowThumbView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull FrameLayout root) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = root.findViewById(R$id.watch_face_main_color_tone_swatch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.swatch = (DominantToneSwatchView) viewFindViewById;
            View viewFindViewById2 = root.findViewById(R$id.watch_face_main_color_tone_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.icon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = root.findViewById(R$id.watch_face_main_color_tone_round);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.round = (FlexibleColorRoundView) viewFindViewById3;
            this.rainbowThumbView = new HandPaintColorPickThumbView(root.getContext());
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final HandPaintColorPickThumbView getRainbowThumbView() {
            return this.rainbowThumbView;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final FlexibleColorRoundView getRound() {
            return this.round;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final DominantToneSwatchView getSwatch() {
            return this.swatch;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b;", "", "color", "toneIndex", "", "selected", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter$b$a, reason: from toString */
        public static final /* data */ class Color extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int color;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final int toneIndex;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean selected;

            public Color(int i, int i2, boolean z) {
                super(null);
                this.color = i;
                this.toneIndex = i2;
                this.selected = z;
            }

            /* renamed from: a, reason: from getter */
            public final int getColor() {
                return this.color;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getSelected() {
                return this.selected;
            }

            /* renamed from: c, reason: from getter */
            public final int getToneIndex() {
                return this.toneIndex;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Color)) {
                    return false;
                }
                Color color = (Color) other;
                return this.color == color.color && this.toneIndex == color.toneIndex && this.selected == color.selected;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.color) * 31) + Integer.hashCode(this.toneIndex)) * 31) + Boolean.hashCode(this.selected);
            }

            @NotNull
            public String toString() {
                return "Color(color=" + this.color + ", toneIndex=" + this.toneIndex + ", selected=" + this.selected + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b$b;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$b;", "", "type", "", "selected", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class Tool extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int type;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean selected;

            public Tool(int i, boolean z) {
                super(null);
                this.type = i;
                this.selected = z;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getSelected() {
                return this.selected;
            }

            /* renamed from: b, reason: from getter */
            public final int getType() {
                return this.type;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Tool)) {
                    return false;
                }
                Tool tool = (Tool) other;
                return this.type == tool.type && this.selected == tool.selected;
            }

            public int hashCode() {
                return (Integer.hashCode(this.type) * 31) + Boolean.hashCode(this.selected);
            }

            @NotNull
            public String toString() {
                return "Tool(type=" + this.type + ", selected=" + this.selected + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter$c;", "", "", "showEyedropper", "showInvert", "showRainbow", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter$c, reason: from toString */
    public static final /* data */ class ToolVisibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean showEyedropper;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showInvert;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean showRainbow;

        public ToolVisibility(boolean z, boolean z2, boolean z3) {
            this.showEyedropper = z;
            this.showInvert = z2;
            this.showRainbow = z3;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getShowEyedropper() {
            return this.showEyedropper;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getShowInvert() {
            return this.showInvert;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getShowRainbow() {
            return this.showRainbow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolVisibility)) {
                return false;
            }
            ToolVisibility toolVisibility = (ToolVisibility) other;
            return this.showEyedropper == toolVisibility.showEyedropper && this.showInvert == toolVisibility.showInvert && this.showRainbow == toolVisibility.showRainbow;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.showEyedropper) * 31) + Boolean.hashCode(this.showInvert)) * 31) + Boolean.hashCode(this.showRainbow);
        }

        @NotNull
        public String toString() {
            return "ToolVisibility(showEyedropper=" + this.showEyedropper + ", showInvert=" + this.showInvert + ", showRainbow=" + this.showRainbow + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MainColorToneListAdapter(@NotNull Function2<? super Integer, ? super Integer, Unit> onPick, @NotNull Function1<? super Integer, Unit> onToolClicked) {
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onToolClicked, "onToolClicked");
        this.onPick = onPick;
        this.onToolClicked = onToolClicked;
        this.tones = new ArrayList();
        this.toolVisibility = new ToolVisibility(true, true, true);
        this.selectedToneIndex = -1;
        this.selectedToolType = -1;
    }

    public static final void G(MainColorToneListAdapter mainColorToneListAdapter, int i, View view) {
        mainColorToneListAdapter.onToolClicked.invoke(Integer.valueOf(i));
    }

    public static final void H(MainColorToneListAdapter mainColorToneListAdapter, int i, int i2, View view) {
        mainColorToneListAdapter.K(i);
        mainColorToneListAdapter.onPick.invoke(Integer.valueOf(i2), Integer.valueOf(i));
    }

    public final int A() {
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(this.toolVisibility.getShowEyedropper()), Boolean.valueOf(this.toolVisibility.getShowInvert()), Boolean.valueOf(this.toolVisibility.getShowRainbow())});
        int i = 0;
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return 0;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final void B() {
        HandPaintColorPickThumbView rainbowThumbView;
        Holder holder = this.rainbowThumbViewHolder;
        if (holder == null || (rainbowThumbView = holder.getRainbowThumbView()) == null) {
            return;
        }
        rainbowThumbView.b();
    }

    public final boolean C(int pos) {
        return pos < A();
    }

    public final void D(int adapterPos) {
        if (adapterPos < 0 || adapterPos >= getJ()) {
            return;
        }
        notifyItemChanged(adapterPos, "selection");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull Holder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!C(position)) {
            final int iP = P(position);
            final int iIntValue = this.tones.get(iP).intValue();
            if (Intrinsics.areEqual(holder.getRainbowThumbView().getParent(), holder.getSwatch())) {
                holder.getSwatch().removeView(holder.getRainbowThumbView());
            }
            if (!Intrinsics.areEqual(holder.getRound().getParent(), holder.getSwatch())) {
                holder.getSwatch().addView(holder.getRound());
            }
            holder.getRainbowThumbView().setVisibility(8);
            holder.getIcon().setVisibility(8);
            holder.getRound().setVisibility(0);
            holder.getSwatch().setVisibility(0);
            holder.getRound().setColor(iIntValue);
            v(holder, position);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainColorToneListAdapter.H(this.i, iP, iIntValue, view);
                }
            });
            return;
        }
        final int iQ = Q(position);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainColorToneListAdapter.G(this.i, iQ, view);
            }
        });
        if (iQ == 2) {
            if (Intrinsics.areEqual(holder.getRound().getParent(), holder.getSwatch())) {
                holder.getSwatch().removeView(holder.getRound());
            }
            if (holder.getRainbowThumbView().getParent() == null) {
                holder.getSwatch().addView(holder.getRainbowThumbView(), new FrameLayout.LayoutParams(-1, -1));
            }
            holder.getIcon().setVisibility(8);
            holder.getRainbowThumbView().setVisibility(0);
            holder.getRainbowThumbView().b();
            this.rainbowThumbViewHolder = holder;
        } else {
            if (Intrinsics.areEqual(holder.getRainbowThumbView().getParent(), holder.getSwatch())) {
                holder.getSwatch().removeView(holder.getRainbowThumbView());
            }
            if (!Intrinsics.areEqual(holder.getRound().getParent(), holder.getSwatch())) {
                holder.getSwatch().addView(holder.getRound());
            }
            holder.getRound().setVisibility(8);
            holder.getIcon().setVisibility(0);
            ImageView icon = holder.getIcon();
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            icon.setImageDrawable(z(context, iQ));
        }
        holder.getSwatch().setVisibility(0);
        v(holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull Holder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.contains("selection")) {
            v(holder, position);
        } else {
            super.onBindViewHolder(holder, position, payloads);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_main_color_tone, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new Holder((FrameLayout) viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NotNull Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (Intrinsics.areEqual(this.rainbowThumbViewHolder, holder)) {
            this.rainbowThumbViewHolder = null;
        }
        super.onViewRecycled(holder);
    }

    public final void K(int index) {
        int iR;
        HandPaintColorPickThumbView rainbowThumbView;
        int iCoerceIn = RangesKt.coerceIn(index, -1, RangesKt.coerceAtLeast(this.tones.size() - 1, -1));
        int i = this.selectedToneIndex;
        int i2 = this.selectedToolType;
        if (i != iCoerceIn || (iCoerceIn >= 0 && i2 >= 0)) {
            this.selectedToneIndex = iCoerceIn;
            if (iCoerceIn >= 0 && i2 >= 0) {
                this.selectedToolType = -1;
                Holder holder = this.rainbowThumbViewHolder;
                if (holder != null && (rainbowThumbView = holder.getRainbowThumbView()) != null) {
                    rainbowThumbView.b();
                }
            }
            if (i >= 0 && i != this.selectedToneIndex) {
                D(u(i));
            }
            int i3 = this.selectedToneIndex;
            if (i3 >= 0) {
                D(u(i3));
            }
            if (i2 < 0 || this.selectedToolType >= 0 || (iR = R(i2)) < 0) {
                return;
            }
            D(iR);
        }
    }

    public final void L(int toolType) {
        int i = this.selectedToolType;
        int i2 = this.selectedToneIndex;
        if (i != toolType || (toolType >= 0 && i2 >= 0)) {
            int iR = R(i);
            int iR2 = R(toolType);
            this.selectedToolType = toolType;
            if (toolType >= 0 && i2 >= 0) {
                this.selectedToneIndex = -1;
                D(u(i2));
            }
            if (iR >= 0) {
                D(iR);
            }
            if (iR2 >= 0) {
                D(iR2);
            }
        }
    }

    public final void M(@NotNull ToolVisibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (Intrinsics.areEqual(this.toolVisibility, visibility)) {
            return;
        }
        List<b> listW = w();
        this.toolVisibility = visibility;
        if (!visibility.getShowRainbow()) {
            this.rainbowThumbViewHolder = null;
        }
        int i = this.selectedToolType;
        if (i >= 0 && R(i) < 0) {
            this.selectedToolType = -1;
        }
        x(listW, w());
    }

    public final void N(@NotNull List<Integer> newTones) {
        Intrinsics.checkNotNullParameter(newTones, "newTones");
        if (this.tones.size() == newTones.size()) {
            Iterable indices = CollectionsKt.getIndices(this.tones);
            if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                return;
            }
            Iterator it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (this.tones.get(iNextInt).intValue() == newTones.get(iNextInt).intValue()) {
                }
            }
            return;
        }
        List<b> listW = w();
        this.tones.clear();
        this.tones.addAll(newTones);
        this.selectedToneIndex = -1;
        x(listW, w());
    }

    public final void O(int bgToneIndex, @Nullable Integer bgColor) {
        int i = -1;
        if (this.tones.isEmpty()) {
            K(-1);
            return;
        }
        if (bgToneIndex >= 0 && bgToneIndex < this.tones.size() && bgColor != null && oin.b(this.tones.get(bgToneIndex).intValue()) == oin.b(bgColor.intValue())) {
            K(bgToneIndex);
            return;
        }
        if (bgColor == null) {
            if (bgToneIndex < 0 || bgToneIndex >= this.tones.size()) {
                K(-1);
                return;
            } else {
                K(bgToneIndex);
                return;
            }
        }
        int iB = oin.b(bgColor.intValue());
        Iterator<Integer> it = this.tones.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (oin.b(it.next().intValue()) == iB) {
                i = i2;
                break;
            }
            i2++;
        }
        K(i);
    }

    public final int P(int adapterPos) {
        return adapterPos - A();
    }

    public final int Q(int pos) {
        if (this.toolVisibility.getShowEyedropper()) {
            if (pos == 0) {
                return 0;
            }
            pos--;
        }
        if (this.toolVisibility.getShowInvert()) {
            if (pos == 0) {
                return 1;
            }
            pos--;
        }
        return (this.toolVisibility.getShowRainbow() && pos == 0) ? 2 : -1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    public final int R(int type) {
        if (type == 0) {
            return this.toolVisibility.getShowEyedropper() ? 0 : -1;
        }
        ?? showEyedropper = this.toolVisibility.getShowEyedropper();
        if (type == 1) {
            if (this.toolVisibility.getShowInvert()) {
                return showEyedropper;
            }
            return -1;
        }
        int i = showEyedropper;
        if (this.toolVisibility.getShowInvert()) {
            i = showEyedropper + 1;
        }
        if (type == 2 && this.toolVisibility.getShowRainbow()) {
            return i;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return A() + this.tones.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !C(position) ? 1 : 0;
    }

    public final int u(int toneIndex) {
        return A() + toneIndex;
    }

    public final void v(Holder holder, int position) {
        DominantToneSwatchView swatch = holder.getSwatch();
        boolean z = false;
        if (!C(position) ? P(position) == this.selectedToneIndex : this.selectedToolType == Q(position)) {
            z = true;
        }
        swatch.setToneSelected(z);
    }

    public final List<b> w() {
        ArrayList arrayList = new ArrayList(A() + this.tones.size());
        if (this.toolVisibility.getShowEyedropper()) {
            arrayList.add(new b.Tool(0, this.selectedToolType == 0));
        }
        if (this.toolVisibility.getShowInvert()) {
            arrayList.add(new b.Tool(1, this.selectedToolType == 1));
        }
        if (this.toolVisibility.getShowRainbow()) {
            arrayList.add(new b.Tool(2, this.selectedToolType == 2));
        }
        int i = 0;
        for (Object obj : this.tones) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new b.Color(((Number) obj).intValue(), i, i == this.selectedToneIndex));
            i = i2;
        }
        return arrayList;
    }

    public final void x(final List<? extends b> oldItems, final List<? extends b> newItems) {
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter$dispatchDiff$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return Intrinsics.areEqual(oldItems.get(oldItemPosition), newItems.get(newItemPosition));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                MainColorToneListAdapter.b bVar = oldItems.get(oldItemPosition);
                MainColorToneListAdapter.b bVar2 = newItems.get(newItemPosition);
                return bVar instanceof MainColorToneListAdapter.b.Tool ? (bVar2 instanceof MainColorToneListAdapter.b.Tool) && ((MainColorToneListAdapter.b.Tool) bVar).getType() == ((MainColorToneListAdapter.b.Tool) bVar2).getType() : (bVar instanceof MainColorToneListAdapter.b.Color) && (bVar2 instanceof MainColorToneListAdapter.b.Color) && ((MainColorToneListAdapter.b.Color) bVar).getToneIndex() == ((MainColorToneListAdapter.b.Color) bVar2).getToneIndex();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public Object getChangePayload(int oldItemPosition, int newItemPosition) {
                MainColorToneListAdapter.b bVar = oldItems.get(oldItemPosition);
                MainColorToneListAdapter.b bVar2 = newItems.get(newItemPosition);
                if (bVar instanceof MainColorToneListAdapter.b.Tool) {
                    if (bVar2 instanceof MainColorToneListAdapter.b.Tool) {
                        MainColorToneListAdapter.b.Tool tool = (MainColorToneListAdapter.b.Tool) bVar;
                        MainColorToneListAdapter.b.Tool tool2 = (MainColorToneListAdapter.b.Tool) bVar2;
                        if (tool.getType() == tool2.getType() && tool.getSelected() != tool2.getSelected()) {
                            return "selection";
                        }
                    }
                    return null;
                }
                if ((bVar instanceof MainColorToneListAdapter.b.Color) && (bVar2 instanceof MainColorToneListAdapter.b.Color)) {
                    MainColorToneListAdapter.b.Color color = (MainColorToneListAdapter.b.Color) bVar;
                    MainColorToneListAdapter.b.Color color2 = (MainColorToneListAdapter.b.Color) bVar2;
                    if (color.getToneIndex() == color2.getToneIndex() && color.getColor() == color2.getColor() && color.getSelected() != color2.getSelected()) {
                        return "selection";
                    }
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return newItems.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return oldItems.size();
            }
        }).dispatchUpdatesTo(this);
    }

    @NotNull
    public final List<Integer> y() {
        return CollectionsKt.toList(this.tones);
    }

    public final Drawable z(Context context, int toolType) {
        int i;
        if (toolType == 0) {
            i = R$drawable.watch_face_template_pick_color;
        } else {
            if (toolType != 1) {
                return null;
            }
            i = R$drawable.watch_face_template_time_revert_color;
        }
        return AppCompatResources.getDrawable(context, i);
    }
}
