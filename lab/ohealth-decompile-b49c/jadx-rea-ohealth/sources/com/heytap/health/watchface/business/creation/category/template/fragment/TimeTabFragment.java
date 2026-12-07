package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.ColorPickerInvertSampling;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.FontWeightChoice;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateUiSection;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TextColorDecision;
import com.oplus.aiunit.vision.TimeFontChoice;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.ah5;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.w53;
import com.oplus.aiunit.vision.ygj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ)\u0010%\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020*2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b0\u00101J!\u00104\u001a\u0004\u0018\u00010*2\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0016H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020#H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u00109\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0016H\u0002¢\u0006\u0004\b@\u0010/J\u000f\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010BJ\u0011\u0010C\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000bH\u0002¢\u0006\u0004\bE\u0010BJ\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020#0F2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bG\u0010HJ#\u0010J\u001a\u0004\u0018\u00010(2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bL\u0010\u001fJ)\u0010P\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bP\u0010QJ!\u0010T\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\bH\u0016¢\u0006\u0004\bV\u0010\u0003J\u0015\u0010X\u001a\b\u0012\u0004\u0012\u00020W0FH\u0014¢\u0006\u0004\bX\u0010YJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010^R\u0016\u0010g\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010bR\u0016\u0010i\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010^R\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010^R\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0081\u0001R\u001e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020<0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "<init>", "()V", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "styleImage", "Landroid/view/View;", "itemView", "", "s3", "(Lcom/coui/appcompat/imageview/COUIRoundImageView;Landroid/view/View;)Lkotlin/Unit;", "", "adaptImageDof", "releasePreviewHold", "v3", "(ZZ)V", "view", "bindViews", "(Landroid/view/View;)V", "c3", "d3", "S2", "", "imageIndex", "Lcom/oplus/aiunit/vision/azm;", "t3", "(I)Lcom/oplus/aiunit/vision/azm;", "l3", "Lcom/oplus/aiunit/vision/hen;", "palette", "Y1", "(Lcom/oplus/aiunit/vision/hen;)V", "X1", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "Lcom/oplus/aiunit/vision/ten;", "style", "U1", "(Lcom/oplus/aiunit/vision/hen;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/ten;)V", "pickSource", "", "paintHex", "", "brightness", "Z1", "(ILjava/lang/String;F)V", "S1", "(I)V", "u3", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)F", "baseColor", "finalColor", "J2", "(II)Ljava/lang/Float;", "id", "g3", "(Ljava/lang/String;)Z", "item", "n3", "(Lcom/oplus/aiunit/vision/ten;)V", "Lcom/oplus/aiunit/vision/odn;", "m3", "(Lcom/oplus/aiunit/vision/odn;)V", "progress", "q3", "j3", "()Z", "K2", "()Ljava/lang/String;", "h3", "", "O3", "(Lcom/oplus/aiunit/vision/hen;)Ljava/util/List;", "preferredId", "A3", "(Lcom/oplus/aiunit/vision/hen;Ljava/lang/String;)Ljava/lang/String;", "L2", "Landroid/graphics/Bitmap;", "preview", "isSelected", "h2", "(Landroid/view/View;Landroid/graphics/Bitmap;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/oplus/aiunit/vision/w2n;", "l0", "()Ljava/util/List;", "B3", "()Lcom/oplus/aiunit/vision/hen;", "Landroid/widget/TextView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/TextView;", "styleTv", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/recyclerview/widget/RecyclerView;", "styleRv", "n", "fontTv", "o", "fontRv", TtmlNode.TAG_P, "weightTv", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "q", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "weightSeekBar", "r", "Landroid/view/View;", "dividerTimeColor", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "colorPicker", "t", "colorTitleTv", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "u", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "timeScrollView", "Ljava/util/concurrent/atomic/AtomicInteger;", "v", "Ljava/util/concurrent/atomic/AtomicInteger;", "timeGen", "Lkotlinx/coroutines/Job;", "w", "Lkotlinx/coroutines/Job;", "defaultColorToolJob", "x", "toolColorApplyJob", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter;", "y", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter;", "styleAdapter", "z", "fontAdapter", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/hen;", "currentPalette", "B", "Lcom/oplus/aiunit/vision/ten;", "currentStyle", "C", "Ljava/lang/String;", "lastTimeColorRefreshKey", "Lcom/oplus/aiunit/vision/m2n;", "D", "Lcom/oplus/aiunit/vision/m2n;", "timeStyleResolver", ExifInterface.LONGITUDE_EAST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,870:1\n827#2:871\n855#2,2:872\n774#2:874\n865#2,2:875\n1617#2,9:877\n1869#2:886\n1870#2:888\n1626#2:889\n1617#2,9:890\n1869#2:899\n1870#2:901\n1626#2:902\n295#2,2:904\n774#2:906\n865#2,2:907\n1761#2,3:909\n295#2,2:912\n360#2,7:914\n360#2,7:921\n1#3:887\n1#3:900\n1#3:903\n*S KotlinDebug\n*F\n+ 1 TimeTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment\n*L\n488#1:871\n488#1:872,2\n489#1:874\n489#1:875,2\n490#1:877,9\n490#1:886\n490#1:888\n490#1:889\n516#1:890,9\n516#1:899\n516#1:901\n516#1:902\n521#1:904,2\n787#1:906\n787#1:907,2\n793#1:909,3\n795#1:912,2\n680#1:914,7\n682#1:921,7\n490#1:887\n516#1:900\n*E\n"})
/* loaded from: classes2.dex */
public final class TimeTabFragment extends BaseTemplateTabFragment {

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public hen currentPalette;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public TimeStyleChoice currentStyle;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public String lastTimeColorRefreshKey;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final m2n timeStyleResolver;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView styleTv;

    /* renamed from: m, reason: from kotlin metadata */
    public RecyclerView styleRv;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView fontTv;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerView fontRv;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView weightTv;

    /* renamed from: q, reason: from kotlin metadata */
    public COUISectionSeekBar weightSeekBar;

    /* renamed from: r, reason: from kotlin metadata */
    public View dividerTimeColor;

    /* renamed from: s, reason: from kotlin metadata */
    public ColorPickerView colorPicker;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView colorTitleTv;

    /* renamed from: u, reason: from kotlin metadata */
    public COUIScrollView timeScrollView;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger timeGen;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Job defaultColorToolJob;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Job toolColorApplyJob;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final OptionPickerAdapter<TimeStyleChoice> styleAdapter;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final OptionPickerAdapter<TimeFontChoice> fontAdapter;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment;", "TAG", "Ljava/lang/String;", "", "TIME_FONT_ITEM_WIDTH_DP", UserInfo.SEX_FEMALE, "TIME_FONT_IMAGE_WIDTH_DP", "TIME_FONT_IMAGE_MIN_HEIGHT_DP", "TIME_FONT_IMAGE_MAX_HEIGHT_DP", "TIME_FONT_ITEM_VERTICAL_PADDING_DP", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TimeTabFragment a(@NotNull String title, @NotNull String elementId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            TimeTabFragment timeTabFragment = new TimeTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            timeTabFragment.setArguments(bundle);
            return timeTabFragment;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextColorTab.values().length];
            try {
                iArr[TextColorTab.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextColorTab.REVERSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextColorTab.PRESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextColorTab.FIXED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/TimeTabFragment$c", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "seekBar", "", "progress", "", "fromUser", "", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "z9", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "y6", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISeekBar.l {
        public c() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void X6(COUISeekBar seekBar, int progress, boolean fromUser) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void y6(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            TimeTabFragment.this.q3(seekBar.getProgress());
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void z9(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        }
    }

    public TimeTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_time);
        this.timeGen = new AtomicInteger(0);
        this.styleAdapter = new OptionPickerAdapter<>(new Function1() { // from class: com.oplus.aiunit.vision.afn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.C3((ViewGroup) obj);
            }
        }, new Function3() { // from class: com.oplus.aiunit.vision.bfn
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TimeTabFragment.E3(this.i, (View) obj, (TimeStyleChoice) obj2, ((Boolean) obj3).booleanValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.F3((TimeStyleChoice) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.M3(this.i, (TimeStyleChoice) obj);
            }
        });
        this.fontAdapter = new OptionPickerAdapter<>(new Function1() { // from class: com.oplus.aiunit.vision.efn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.M2((ViewGroup) obj);
            }
        }, new Function3() { // from class: com.oplus.aiunit.vision.ffn
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TimeTabFragment.N2(this.i, (View) obj, (TimeFontChoice) obj2, ((Boolean) obj3).booleanValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.gfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.O2((TimeFontChoice) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.P2(this.i, (TimeFontChoice) obj);
            }
        });
        this.timeStyleResolver = new ah5();
    }

    public static final boolean B2(TimeTabFragment timeTabFragment, Object obj) {
        TimeStyleChoice timeStyleChoice = timeTabFragment.currentStyle;
        return timeStyleChoice != null && timeStyleChoice.getSupportWeight();
    }

    public static final View C3(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_time_style, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final Unit E2(TimeTabFragment timeTabFragment, boolean z) {
        COUISectionSeekBar cOUISectionSeekBar = timeTabFragment.weightSeekBar;
        if (cOUISectionSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar = null;
        }
        cOUISectionSeekBar.setEnabled(z);
        return Unit.INSTANCE;
    }

    public static final Unit E3(TimeTabFragment timeTabFragment, View itemView, TimeStyleChoice item, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) itemView.findViewById(R$id.iv_style);
        ImageView imageView = (ImageView) itemView.findViewById(R$id.iv_selector);
        cOUIRoundImageView.setImageBitmap(item.m());
        Proto.DeviceInfo deviceInfoM0 = timeTabFragment.m0();
        if (deviceInfoM0 != null) {
            if (deviceInfoM0.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL) {
                cOUIRoundImageView.setType(0);
                imageView.setBackgroundResource(R$drawable.watch_face_flexible_color_selector);
                Intrinsics.checkNotNull(cOUIRoundImageView);
                timeTabFragment.s3(cOUIRoundImageView, itemView);
            } else {
                cOUIRoundImageView.setType(1);
                imageView.setBackgroundResource(R$drawable.watch_face_template_time_font_select);
            }
        }
        imageView.setVisibility(z ? 0 : 4);
        return Unit.INSTANCE;
    }

    public static final String F3(TimeStyleChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static final boolean G2(TimeTabFragment timeTabFragment, Object obj) {
        TimeStyleChoice timeStyleChoice;
        hen henVar = obj instanceof hen ? (hen) obj : null;
        return (henVar == null || henVar.d().isEmpty() || (timeStyleChoice = timeTabFragment.currentStyle) == null || !timeStyleChoice.getSupportColor()) ? false : true;
    }

    public static final Unit H2(TimeTabFragment timeTabFragment, Object obj) {
        hen henVar = obj instanceof hen ? (hen) obj : null;
        if (henVar == null) {
            return Unit.INSTANCE;
        }
        timeTabFragment.U1(henVar, timeTabFragment.p0().g1().getValue().getTimeRender().f(), timeTabFragment.currentStyle);
        return Unit.INSTANCE;
    }

    public static final View M2(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_time_font, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final Unit M3(TimeTabFragment timeTabFragment, TimeStyleChoice item) {
        Intrinsics.checkNotNullParameter(item, "item");
        timeTabFragment.n3(item);
        return Unit.INSTANCE;
    }

    public static final Unit N2(TimeTabFragment timeTabFragment, View itemView, TimeFontChoice item, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        timeTabFragment.h2(itemView, item.f(), z);
        return Unit.INSTANCE;
    }

    public static final String O2(TimeFontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static final Unit P2(TimeTabFragment timeTabFragment, TimeFontChoice item) {
        Intrinsics.checkNotNullParameter(item, "item");
        timeTabFragment.m3(item);
        return Unit.INSTANCE;
    }

    public static final Unit T2(TimeTabFragment timeTabFragment, int i, int i2, int i3, int i4, float f) {
        if (timeTabFragment.F0()) {
            return Unit.INSTANCE;
        }
        otm otmVar = otm.a;
        String strA = otmVar.a(i);
        String strA2 = otmVar.a(i2);
        ColorPickerView colorPickerView = timeTabFragment.colorPicker;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        }
        if (colorPickerView.V()) {
            timeTabFragment.p0().O0(i2);
            return Unit.INSTANCE;
        }
        if (i4 == 0) {
            Job job = timeTabFragment.toolColorApplyJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            timeTabFragment.p0().w2(strA2);
        } else if (i4 == 1) {
            timeTabFragment.p0().w2("AUTO");
            if (Math.abs(f - 1.0f) < 0.001f) {
                Job job2 = timeTabFragment.toolColorApplyJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                LifecycleOwner viewLifecycleOwner = timeTabFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                timeTabFragment.toolColorApplyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TimeTabFragment$initColorPicker$1$1(timeTabFragment, null), 3, null);
                if (timeTabFragment.j3()) {
                    timeTabFragment.p0().t1(timeTabFragment.K2());
                } else {
                    w3(timeTabFragment, false, false, 3, null);
                }
                return Unit.INSTANCE;
            }
        } else if (i4 == 2) {
            Job job3 = timeTabFragment.toolColorApplyJob;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            timeTabFragment.p0().w2(strA2);
        } else if (i4 == 3) {
            timeTabFragment.p0().w2("REVERSED");
            if (Math.abs(f - 1.0f) < 0.001f) {
                Job job4 = timeTabFragment.toolColorApplyJob;
                if (job4 != null) {
                    Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
                }
                LifecycleOwner viewLifecycleOwner2 = timeTabFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                timeTabFragment.toolColorApplyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new TimeTabFragment$initColorPicker$1$2(timeTabFragment, null), 3, null);
                if (timeTabFragment.j3()) {
                    timeTabFragment.p0().t1(timeTabFragment.K2());
                } else {
                    w3(timeTabFragment, false, false, 3, null);
                }
                return Unit.INSTANCE;
            }
        }
        timeTabFragment.p0().u2(strA, f, strA2, i4);
        timeTabFragment.p0().F0();
        if (timeTabFragment.j3()) {
            timeTabFragment.p0().t1(timeTabFragment.K2());
        } else {
            w3(timeTabFragment, false, false, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Bitmap U2(TimeTabFragment timeTabFragment) {
        Bitmap dofBitmap;
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) timeTabFragment.p0().g1().getValue().getImage().b());
        if (templateImageItem != null && (dofBitmap = templateImageItem.getDofBitmap()) != null) {
            return dofBitmap;
        }
        if (templateImageItem != null) {
            return templateImageItem.getOrigin();
        }
        return null;
    }

    public static final ColorPickerView.InvertSamplingSource Y2(TimeTabFragment timeTabFragment) {
        TemplateImageItem templateImageItem;
        Bitmap origin;
        TemplateUiState value = timeTabFragment.p0().g1().getValue();
        TemplatePreviewFrame templatePreviewFrameT3 = timeTabFragment.t3(value.getSelectedPreviewPageIndex());
        if (templatePreviewFrameT3 == null) {
            return null;
        }
        TemplateTimeState time = templatePreviewFrameT3.getTime();
        if (time == null) {
            time = value.getTimeRender().f();
        }
        RectF rectFI = ColorPickerInvertSampling.a.i(time);
        if (rectFI == null || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrameT3.e())) == null || (origin = templateImageItem.getOrigin()) == null) {
            return null;
        }
        if (origin.isRecycled()) {
            origin = null;
        }
        if (origin == null) {
            return null;
        }
        return new ColorPickerView.InvertSamplingSource(origin, rectFI, RangesKt.coerceAtLeast(templatePreviewFrameT3.getScreenWidth(), 1), RangesKt.coerceAtLeast(templatePreviewFrameT3.getScreenHeight(), 1));
    }

    public static final Unit a3(TimeTabFragment timeTabFragment) {
        COUIScrollView cOUIScrollView;
        ColorPickerView colorPickerView;
        COUIScrollView cOUIScrollView2 = timeTabFragment.timeScrollView;
        if (cOUIScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeScrollView");
            cOUIScrollView = null;
        } else {
            cOUIScrollView = cOUIScrollView2;
        }
        ColorPickerView colorPickerView2 = timeTabFragment.colorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        } else {
            colorPickerView = colorPickerView2;
        }
        BaseTemplateTabFragment.x0(timeTabFragment, cOUIScrollView, colorPickerView, 0, 4, null);
        return Unit.INSTANCE;
    }

    public static final boolean b3(TimeTabFragment timeTabFragment, int i) {
        if (timeTabFragment.F0()) {
            return true;
        }
        if (i == 1) {
            timeTabFragment.p0().w2("AUTO");
            Job job = timeTabFragment.toolColorApplyJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LifecycleOwner viewLifecycleOwner = timeTabFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            timeTabFragment.toolColorApplyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TimeTabFragment$initColorPicker$5$1(timeTabFragment, null), 3, null);
            return true;
        }
        if (i != 3) {
            return false;
        }
        timeTabFragment.p0().w2("REVERSED");
        Job job2 = timeTabFragment.toolColorApplyJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        LifecycleOwner viewLifecycleOwner2 = timeTabFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        timeTabFragment.toolColorApplyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new TimeTabFragment$initColorPicker$5$2(timeTabFragment, null), 3, null);
        return true;
    }

    private final boolean g3(String id) {
        if (id == null || StringsKt.isBlank(id)) {
            return false;
        }
        return StringsKt.equals(id, "AUTO", true) || StringsKt.equals(id, "REVERSED", true) || StringsKt.equals(id, "PICK", true);
    }

    public static final boolean m2(Object obj) {
        hen henVar = obj instanceof hen ? (hen) obj : null;
        return (henVar == null || henVar.g().isEmpty() || !henVar.getShowStyleList()) ? false : true;
    }

    public static final Unit n2(TimeTabFragment timeTabFragment, Object obj) {
        timeTabFragment.Y1(obj instanceof hen ? (hen) obj : null);
        return Unit.INSTANCE;
    }

    public static final boolean p2(TimeTabFragment timeTabFragment, Object obj) {
        hen henVar = obj instanceof hen ? (hen) obj : null;
        if (henVar == null) {
            return false;
        }
        TimeStyleChoice timeStyleChoice = timeTabFragment.currentStyle;
        if (!henVar.c(timeStyleChoice != null ? timeStyleChoice.getId() : null).isEmpty()) {
            TimeStyleChoice timeStyleChoice2 = timeTabFragment.currentStyle;
            if (henVar.i(timeStyleChoice2 != null ? timeStyleChoice2.getId() : null)) {
                return true;
            }
        }
        return false;
    }

    public static final Unit s2(TimeTabFragment timeTabFragment, Object obj) {
        timeTabFragment.X1(obj instanceof hen ? (hen) obj : null);
        return Unit.INSTANCE;
    }

    public static final boolean t2(TimeTabFragment timeTabFragment, Object obj) {
        TimeStyleChoice timeStyleChoice = timeTabFragment.currentStyle;
        return timeStyleChoice != null && timeStyleChoice.getSupportFont();
    }

    private final TemplatePreviewFrame t3(int imageIndex) {
        List<TemplatePreviewFrame> value = p0().a1().getValue();
        if (value.isEmpty()) {
            return null;
        }
        return value.size() == 1 ? (TemplatePreviewFrame) CollectionsKt.first((List) value) : (TemplatePreviewFrame) CollectionsKt.getOrNull(value, imageIndex);
    }

    public static final Unit w2(TimeTabFragment timeTabFragment, boolean z) {
        RecyclerView recyclerView = timeTabFragment.fontRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRv");
            recyclerView = null;
        }
        recyclerView.setEnabled(z);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void w3(TimeTabFragment timeTabFragment, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        timeTabFragment.v3(z, z2);
    }

    public static final boolean x2(Object obj) {
        w53<FontWeightChoice> w53VarH;
        hen henVar = obj instanceof hen ? (hen) obj : null;
        return (henVar == null || (w53VarH = henVar.h()) == null || !(w53VarH.isEmpty() ^ true)) ? false : true;
    }

    public static final Unit z2(TimeTabFragment timeTabFragment, Object obj) {
        int i;
        COUISectionSeekBar cOUISectionSeekBar = null;
        hen henVar = obj instanceof hen ? (hen) obj : null;
        if (henVar != null) {
            w53<FontWeightChoice> w53VarH = henVar.h();
            COUISectionSeekBar cOUISectionSeekBar2 = timeTabFragment.weightSeekBar;
            if (cOUISectionSeekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
                cOUISectionSeekBar2 = null;
            }
            cOUISectionSeekBar2.setMax(RangesKt.coerceAtLeast(w53VarH.size() - 1, 1));
            String fontWeightId = timeTabFragment.p0().g1().getValue().getTimeRender().f().getFontWeightId();
            Iterator<FontWeightChoice> it = w53VarH.iterator();
            int iIntValue = 0;
            int i2 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().getId(), fontWeightId)) {
                    break;
                }
                i2++;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Iterator<FontWeightChoice> it2 = w53VarH.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it2.next().getId(), w53VarH.getDefaultId())) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf2.intValue() < 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                }
            }
            COUISectionSeekBar cOUISectionSeekBar3 = timeTabFragment.weightSeekBar;
            if (cOUISectionSeekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            } else {
                cOUISectionSeekBar = cOUISectionSeekBar3;
            }
            cOUISectionSeekBar.setProgress(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public final String A3(hen palette, String preferredId) {
        String id;
        List<TimeStyleChoice> listO3 = O3(palette);
        Object obj = null;
        if (listO3.isEmpty()) {
            return null;
        }
        if (preferredId != null) {
            List<TimeStyleChoice> list = listO3;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((TimeStyleChoice) it.next()).getId(), preferredId)) {
                        return preferredId;
                    }
                }
            }
        }
        String defaultId = palette.g().getDefaultId();
        Iterator<T> it2 = listO3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((TimeStyleChoice) next).getId(), defaultId)) {
                obj = next;
                break;
            }
        }
        TimeStyleChoice timeStyleChoice = (TimeStyleChoice) obj;
        return (timeStyleChoice == null || (id = timeStyleChoice.getId()) == null) ? ((TimeStyleChoice) CollectionsKt.first((List) listO3)).getId() : id;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @Nullable
    /* renamed from: B3, reason: from getter and merged with bridge method [inline-methods] */
    public hen D0() {
        return this.currentPalette;
    }

    public final Float J2(int baseColor, int finalColor) {
        float[] fArr = new float[3];
        float[] fArr2 = new float[3];
        Color.colorToHSV(baseColor, fArr);
        Color.colorToHSV(finalColor, fArr2);
        float fAbs = Math.abs(fArr[0] - fArr2[0]);
        if (Math.min(fAbs, 360.0f - fAbs) > 2.0f) {
            return null;
        }
        float fAbs2 = Math.abs(fArr[1] - fArr2[1]);
        float fAbs3 = Math.abs(fArr[2] - fArr2[2]);
        if (fAbs2 <= 0.08f && fArr2[1] >= 0.95f) {
            return Float.valueOf(RangesKt.coerceIn(RangesKt.coerceIn((fArr2[2] - 0.2f) / 0.8f, 0.0f, 1.0f) * 0.5f, 0.0f, 0.5f));
        }
        if (fAbs3 > 0.08f || fArr2[2] < 0.95f) {
            return null;
        }
        return Float.valueOf(RangesKt.coerceIn((RangesKt.coerceIn((1.0f - fArr2[1]) / 0.8f, 0.0f, 1.0f) * 0.5f) + 0.5f, 0.5f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String K2() {
        TemplateEditPresenter templateEditPresenter;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        TemplateEditActivity templateEditActivity = fragmentActivityRequireActivity instanceof TemplateEditActivity ? (TemplateEditActivity) fragmentActivityRequireActivity : null;
        if (templateEditActivity == null || (templateEditPresenter = (TemplateEditPresenter) templateEditActivity.pa()) == null) {
            return null;
        }
        return templateEditPresenter.S0();
    }

    public final void L2(hen palette) {
        TimeStyleChoice timeStyleChoice;
        TimeStyleChoice timeStyleChoice2;
        if (h3() || (timeStyleChoice = this.currentStyle) == null || !timeStyleChoice.getIsSmartComposition() || (timeStyleChoice2 = (TimeStyleChoice) CollectionsKt.firstOrNull((List) O3(palette))) == null) {
            return;
        }
        this.currentStyle = timeStyleChoice2;
        TemplateEditViewModel.B2(p0(), timeStyleChoice2.getId(), null, null, null, null, 30, null);
    }

    public final List<TimeStyleChoice> O3(hen palette) {
        if (h3()) {
            return palette.g();
        }
        w53<TimeStyleChoice> w53VarG = palette.g();
        ArrayList arrayList = new ArrayList();
        for (TimeStyleChoice timeStyleChoice : w53VarG) {
            if (!timeStyleChoice.getIsSmartComposition()) {
                arrayList.add(timeStyleChoice);
            }
        }
        return arrayList;
    }

    public final void S1(int pickSource) {
        Job job = this.defaultColorToolJob;
        if ((job == null || !job.isActive()) && p0().g1().getValue().t().isEmpty()) {
            if (pickSource == 1) {
                Job job2 = this.toolColorApplyJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TimeTabFragment$applyDefaultColorToolIfNeeded$1(this, null), 3, null);
                this.defaultColorToolJob = jobLaunch$default;
                this.toolColorApplyJob = jobLaunch$default;
                return;
            }
            if (pickSource != 3) {
                return;
            }
            Job job3 = this.toolColorApplyJob;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new TimeTabFragment$applyDefaultColorToolIfNeeded$2(this, null), 3, null);
            this.defaultColorToolJob = jobLaunch$default2;
            this.toolColorApplyJob = jobLaunch$default2;
        }
    }

    public final void S2() {
        ColorPickerView colorPickerView = this.colorPicker;
        ColorPickerView colorPickerView2 = null;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        }
        colorPickerView.setOnColorPickedDetailListener(new Function5() { // from class: com.oplus.aiunit.vision.jfn
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return TimeTabFragment.T2(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Float) obj5).floatValue());
            }
        });
        ColorPickerView colorPickerView3 = this.colorPicker;
        if (colorPickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView3 = null;
        }
        colorPickerView3.setEyedropperBitmapProvider(new Function0() { // from class: com.oplus.aiunit.vision.kfn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeTabFragment.U2(this.i);
            }
        });
        ColorPickerView colorPickerView4 = this.colorPicker;
        if (colorPickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView4 = null;
        }
        colorPickerView4.setInvertSamplingSourceProvider(new Function0() { // from class: com.oplus.aiunit.vision.lfn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeTabFragment.Y2(this.i);
            }
        });
        ColorPickerView colorPickerView5 = this.colorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView5 = null;
        }
        colorPickerView5.setOnListTonePickedListener(new Function0() { // from class: com.oplus.aiunit.vision.mfn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeTabFragment.a3(this.i);
            }
        });
        ColorPickerView colorPickerView6 = this.colorPicker;
        if (colorPickerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
        } else {
            colorPickerView2 = colorPickerView6;
        }
        colorPickerView2.setOnToolActionRequestedListener(new Function1() { // from class: com.oplus.aiunit.vision.nfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.b3(this.i, ((Integer) obj).intValue()));
            }
        });
    }

    public final void U1(hen palette, TemplateTimeState time, TimeStyleChoice style) {
        String paintHex;
        Object next;
        ColorChoice colorChoice;
        Integer argb;
        ColorPickerView colorPickerView = null;
        if (palette.getForceTintColorHex() != null) {
            ColorPickerView colorPickerView2 = this.colorPicker;
            if (colorPickerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            } else {
                colorPickerView = colorPickerView2;
            }
            colorPickerView.L(new ColorPickerView.PickerState(null, 0, 0, 0.0f, 15, null));
            return;
        }
        if (style == null || !style.getSupportColor()) {
            String defaultColorHex = style != null ? style.getDefaultColorHex() : null;
            p0().s2(defaultColorHex, 1.0f, defaultColorHex);
            ColorPickerView colorPickerView3 = this.colorPicker;
            if (colorPickerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            } else {
                colorPickerView = colorPickerView3;
            }
            colorPickerView.L(new ColorPickerView.PickerState(null, 0, 0, 0.0f, 15, null));
            return;
        }
        TextColorDecision textColorDecisionO1 = p0().O1();
        ColorPickerView colorPickerView4 = this.colorPicker;
        if (colorPickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView4 = null;
        }
        colorPickerView4.m0(textColorDecisionO1 != null && textColorDecisionO1.getShowAuto(), textColorDecisionO1 != null && textColorDecisionO1.getShowReversed(), false);
        w53<ColorChoice> w53VarD = palette.d();
        ArrayList arrayList = new ArrayList();
        for (ColorChoice colorChoice2 : w53VarD) {
            if (!g3(colorChoice2.getId())) {
                arrayList.add(colorChoice2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ColorChoice) obj).getArgb() != null) {
                arrayList2.add(obj);
            }
        }
        ColorPickerView colorPickerView5 = this.colorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView5 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Integer argb2 = ((ColorChoice) it.next()).getArgb();
            if (argb2 != null) {
                arrayList3.add(argb2);
            }
        }
        colorPickerView5.o0(arrayList3);
        if (textColorDecisionO1 == null) {
            return;
        }
        TemplateTimeState templateTimeStateI1 = p0().I1(time);
        if (p0().k1()) {
            paintHex = templateTimeStateI1.getFinalColorHex();
            if (paintHex == null) {
                paintHex = templateTimeStateI1.getColorHex();
            }
        } else {
            paintHex = textColorDecisionO1.getPaintHex();
        }
        int timeColorPickSource = p0().g1().getValue().getTimeColorPickSource();
        int i = b.$EnumSwitchMapping$0[textColorDecisionO1.getTab().ordinal()];
        if (i == 1) {
            Z1(1, paintHex, u3(templateTimeStateI1));
        } else if (i == 2) {
            Z1(3, paintHex, u3(templateTimeStateI1));
        } else if (i == 3) {
            otm otmVar = otm.a;
            Integer numC = otmVar.c(textColorDecisionO1.getPaintHex());
            if (numC == null) {
                numC = otmVar.c(paintHex);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Integer argb3 = ((ColorChoice) it2.next()).getArgb();
                if (argb3 != null) {
                    arrayList4.add(argb3);
                }
            }
            Integer numValueOf = Integer.valueOf(numC != null ? bg3.c(bg3.a, arrayList4, numC.intValue(), 0.0f, 4, null) : -1);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf == null || (colorChoice = (ColorChoice) CollectionsKt.getOrNull(arrayList2, numValueOf.intValue())) == null) {
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (Intrinsics.areEqual(((ColorChoice) next).getId(), textColorDecisionO1.getSelectedOptionId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                colorChoice = (ColorChoice) next;
            }
            float fA = numC != null ? bg3.a.a(numC.intValue()) : u3(templateTimeStateI1);
            ColorPickerView colorPickerView6 = this.colorPicker;
            if (colorPickerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            } else {
                colorPickerView = colorPickerView6;
            }
            if (colorChoice != null && (argb = colorChoice.getArgb()) != null) {
                numC = argb;
            }
            colorPickerView.L(new ColorPickerView.PickerState(numC, colorChoice != null ? arrayList2.indexOf(colorChoice) : -1, 0, fA));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ColorPickerView colorPickerView7 = this.colorPicker;
            if (colorPickerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            } else {
                colorPickerView = colorPickerView7;
            }
            colorPickerView.L(new ColorPickerView.PickerState(otm.a.c(paintHex), -1, 0, u3(templateTimeStateI1)));
        }
        S1(timeColorPickSource);
    }

    public final void X1(hen palette) {
        if (palette != null) {
            TimeStyleChoice timeStyleChoice = this.currentStyle;
            w53<TimeFontChoice> w53VarC = palette.c(timeStyleChoice != null ? timeStyleChoice.getId() : null);
            String fontId = p0().g1().getValue().getTimeRender().f().getFontId();
            if (fontId == null) {
                fontId = w53VarC.getDefaultId();
            }
            this.fontAdapter.y(w53VarC, fontId);
        }
    }

    public final void Y1(hen palette) {
        if (palette != null) {
            List<TimeStyleChoice> listO3 = O3(palette);
            String timeStyleId = p0().g1().getValue().getTimeRender().f().getTimeStyleId();
            if (timeStyleId == null) {
                timeStyleId = palette.g().getDefaultId();
            }
            this.styleAdapter.y(listO3, A3(palette, timeStyleId));
        }
    }

    public final void Z1(int pickSource, String paintHex, float brightness) {
        ColorPickerView colorPickerView = this.colorPicker;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
            colorPickerView = null;
        }
        colorPickerView.L(new ColorPickerView.PickerState(otm.a.c(paintHex), -1, pickSource, brightness));
    }

    public final void bindViews(View view) {
        View viewFindViewById = view.findViewById(R$id.tv_time_style_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.styleTv = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.rv_time_style);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.styleRv = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_time_font_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.fontTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.rv_time_font);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.fontRv = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.tv_time_weight_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.weightTv = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.sb_time_weight);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.weightSeekBar = (COUISectionSeekBar) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.divider_time_color);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.dividerTimeColor = viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_time_color_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.colorTitleTv = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.color_picker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.colorPicker = (ColorPickerView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R$id.sv_time_tab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.timeScrollView = (COUIScrollView) viewFindViewById10;
    }

    public final void c3() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RecyclerView recyclerView = this.styleRv;
        COUIScrollView cOUIScrollView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext, 0, false));
        RecyclerView recyclerView2 = this.styleRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRv");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.styleAdapter);
        RecyclerView recyclerView3 = this.styleRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRv");
            recyclerView3 = null;
        }
        recyclerView3.setOverScrollMode(2);
        RecyclerView recyclerView4 = this.fontRv;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRv");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(contextRequireContext, 0, false));
        RecyclerView recyclerView5 = this.fontRv;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRv");
            recyclerView5 = null;
        }
        recyclerView5.setAdapter(this.fontAdapter);
        RecyclerView recyclerView6 = this.fontRv;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRv");
            recyclerView6 = null;
        }
        recyclerView6.setOverScrollMode(2);
        COUIScrollView cOUIScrollView2 = this.timeScrollView;
        if (cOUIScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeScrollView");
        } else {
            cOUIScrollView = cOUIScrollView2;
        }
        cOUIScrollView.setOverScrollMode(2);
    }

    public final void d3() {
        COUISectionSeekBar cOUISectionSeekBar = this.weightSeekBar;
        if (cOUISectionSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar = null;
        }
        cOUISectionSeekBar.setOnSeekBarChangeListener(new c());
    }

    public final void h2(View itemView, Bitmap preview, boolean isSelected) {
        ImageView imageView = (ImageView) itemView.findViewById(R$id.iv_style);
        ImageView imageView2 = (ImageView) itemView.findViewById(R$id.iv_selector);
        float f = itemView.getResources().getDisplayMetrics().density;
        int i = (int) (100.0f * f);
        int iCoerceIn = (int) (48.0f * f);
        int i2 = (int) (200.0f * f);
        if (preview != null && preview.getWidth() > 0 && preview.getHeight() > 0) {
            iCoerceIn = RangesKt.coerceIn((int) ((i * preview.getHeight()) / preview.getWidth()), iCoerceIn, i2);
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(preview);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = i;
            marginLayoutParams.height = iCoerceIn;
            imageView.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.width = i;
            layoutParams2.height = iCoerceIn;
            imageView.setLayoutParams(layoutParams2);
        }
        int i3 = (int) (108.0f * f);
        int i4 = iCoerceIn + ((int) (f * 8.0f));
        ViewGroup.LayoutParams layoutParams3 = itemView.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = i3;
            layoutParams3.height = i4;
            itemView.setLayoutParams(layoutParams3);
        } else {
            itemView.setLayoutParams(new ViewGroup.LayoutParams(i3, i4));
        }
        imageView2.setVisibility(isSelected ? 0 : 4);
    }

    public final boolean h3() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return ygj.b(contextRequireContext);
    }

    public final boolean j3() {
        hen henVar = this.currentPalette;
        if (henVar == null) {
            return false;
        }
        TimeStyleChoice timeStyleChoice = this.currentStyle;
        return henVar.j(timeStyleChoice != null ? timeStyleChoice.getId() : null);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @NotNull
    public List<TemplateUiSection> l0() {
        TextView textView = this.styleTv;
        ColorPickerView colorPickerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleTv");
            textView = null;
        }
        RecyclerView recyclerView = this.styleRv;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleRv");
            recyclerView = null;
        }
        TemplateUiSection templateUiSection = new TemplateUiSection("time_styles", CollectionsKt.listOf((Object[]) new View[]{textView, recyclerView}), new Function1() { // from class: com.oplus.aiunit.vision.xen
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.m2(obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.n2(this.i, obj);
            }
        }, null, null, 48, null);
        TextView textView2 = this.fontTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontTv");
            textView2 = null;
        }
        RecyclerView recyclerView2 = this.fontRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRv");
            recyclerView2 = null;
        }
        TemplateUiSection templateUiSection2 = new TemplateUiSection("time_fonts", CollectionsKt.listOf((Object[]) new View[]{textView2, recyclerView2}), new Function1() { // from class: com.oplus.aiunit.vision.qfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.p2(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.s2(this.i, obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.sfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.t2(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.tfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.w2(this.i, ((Boolean) obj).booleanValue());
            }
        });
        TextView textView3 = this.weightTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightTv");
            textView3 = null;
        }
        COUISectionSeekBar cOUISectionSeekBar = this.weightSeekBar;
        if (cOUISectionSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar = null;
        }
        TemplateUiSection templateUiSection3 = new TemplateUiSection("time_weights", CollectionsKt.listOf((Object[]) new View[]{textView3, cOUISectionSeekBar}), new Function1() { // from class: com.oplus.aiunit.vision.ufn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.x2(obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.vfn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.z2(this.i, obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.yen
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.B2(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.zen
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.E2(this.i, ((Boolean) obj).booleanValue());
            }
        });
        View view = this.dividerTimeColor;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerTimeColor");
            view = null;
        }
        TextView textView4 = this.colorTitleTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorTitleTv");
            textView4 = null;
        }
        ColorPickerView colorPickerView2 = this.colorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
        } else {
            colorPickerView = colorPickerView2;
        }
        return CollectionsKt.listOf((Object[]) new TemplateUiSection[]{templateUiSection, templateUiSection2, templateUiSection3, new TemplateUiSection("time_colors", CollectionsKt.listOf((Object[]) new View[]{view, textView4, colorPickerView}), new Function1() { // from class: com.oplus.aiunit.vision.ifn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeTabFragment.G2(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ofn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeTabFragment.H2(this.i, obj);
            }
        }, null, null, 48, null)});
    }

    public final void l3() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TimeTabFragment$observeTimeColorSelection$1(this, null), 3, null);
    }

    public final void m3(TimeFontChoice item) {
        if (F0()) {
            return;
        }
        hnp.a("TimeTabFragment", "onFontStyleSelected item " + item);
        TemplateEditViewModel.B2(p0(), null, item.getId(), null, null, "begin time change", 13, null);
        if (j3()) {
            p0().t1(K2());
        } else {
            w3(this, false, true, 1, null);
        }
    }

    public final void n3(TimeStyleChoice item) {
        if (F0()) {
            return;
        }
        hnp.a("TimeTabFragment", "onTimeStyleSelected item " + item);
        this.currentStyle = item;
        X1(this.currentPalette);
        hen henVar = this.currentPalette;
        if (henVar == null) {
            return;
        }
        U1(henVar, p0().g1().getValue().getTimeRender().f(), item);
        if (j3()) {
            TemplateEditViewModel.B2(p0(), item.getId(), null, null, null, null, 30, null);
            p0().P0(item.getId());
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TimeTabFragment$onTimeStyleSelected$1(this, null), 3, null);
        } else {
            TemplateEditViewModel.B2(p0(), item.getId(), null, null, null, "begin time change", 14, null);
            p0().L0();
            w3(this, true, false, 2, null);
        }
        t0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ColorPickerView colorPickerView = this.colorPicker;
        if (colorPickerView != null) {
            if (colorPickerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                colorPickerView = null;
            }
            colorPickerView.f0();
        }
        super.onDestroyView();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        w53<TimeStyleChoice> w53VarA;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        bindViews(view);
        c3();
        d3();
        S2();
        hen henVarH0 = H0();
        this.currentPalette = henVarH0;
        TemplateTimeState templateTimeStateF = p0().g1().getValue().getTimeRender().f();
        if (henVarH0 == null || (w53VarA = henVarH0.g()) == null) {
            w53VarA = w53.INSTANCE.a();
        }
        String timeStyleId = templateTimeStateF.getTimeStyleId();
        if (timeStyleId == null) {
            timeStyleId = w53VarA.getDefaultId();
        }
        this.currentStyle = (TimeStyleChoice) w53VarA.h(timeStyleId);
        if (henVarH0 != null) {
            L2(henVarH0);
        }
        t0();
        l3();
        if (!j3()) {
            p0().L0();
            w3(this, false, false, 3, null);
        } else {
            TemplateEditViewModel templateEditViewModelP0 = p0();
            TimeStyleChoice timeStyleChoice = this.currentStyle;
            templateEditViewModelP0.P0(timeStyleChoice != null ? timeStyleChoice.getId() : null);
            p0().L1();
        }
    }

    public final void q3(int progress) {
        w53<FontWeightChoice> w53VarH;
        if (F0()) {
            return;
        }
        hnp.a("TimeTabFragment", "onWeightSeekBarSelected progress " + progress);
        hen henVar = this.currentPalette;
        if (henVar == null || (w53VarH = henVar.h()) == null || w53VarH.isEmpty()) {
            return;
        }
        TemplateEditViewModel.B2(p0(), null, null, ((FontWeightChoice) w53VarH.get(RangesKt.coerceIn(progress, 0, w53VarH.size() - 1))).getId(), null, null, 27, null);
        if (j3()) {
            p0().t1(K2());
        } else {
            w3(this, false, false, 3, null);
        }
    }

    public final Unit s3(COUIRoundImageView styleImage, View itemView) {
        ViewGroup.LayoutParams layoutParams = styleImage.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = layoutParams.width;
            styleImage.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = itemView.getLayoutParams();
        if (layoutParams2 == null) {
            return null;
        }
        layoutParams2.height = layoutParams2.width;
        itemView.setLayoutParams(layoutParams2);
        return Unit.INSTANCE;
    }

    public final float u3(TemplateTimeState time) {
        Float fJ2;
        float fCoerceIn = RangesKt.coerceIn(time.getColorShade(), 0.0f, 1.0f);
        otm otmVar = otm.a;
        Integer numC = otmVar.c(time.getColorHex());
        Integer numC2 = otmVar.c(time.getFinalColorHex());
        return (numC == null || numC2 == null || Intrinsics.areEqual(numC, numC2) || (fJ2 = J2(numC.intValue(), numC2.intValue())) == null) ? fCoerceIn : fJ2.floatValue();
    }

    public final void v3(boolean adaptImageDof, boolean releasePreviewHold) {
        qnm qnmVarO0 = o0();
        if (j3() || qnmVarO0 == null) {
            if (releasePreviewHold) {
                p0().G0();
            }
        } else {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), fw8.a.b("TimeTab"), null, new TimeTabFragment$resolveTimePreview$1(this, qnmVarO0, adaptImageDof, releasePreviewHold, null), 2, null);
        }
    }
}
