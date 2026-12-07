package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.google.common.base.Optional;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditViewPagerAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.AlbumEditView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.PhotoFormatEditView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleBooleanView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleGridView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleListView;
import com.oplus.aiunit.vision.PhotoTypeSlot;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 l2\u00020\u0001:\u0001AB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b+\u0010\"J\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.2\u0006\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0002002\b\u0010:\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u0002002\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020%0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR0\u0010O\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020.0Kj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020.`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR0\u0010Q\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020.0Kj\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020.`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR0\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020=0Kj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020=`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010NR0\u0010U\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020.0Kj\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020.`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010NR0\u0010V\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020=0Kj\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020=`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010NR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010]\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b[\u0010\"R\u001b\u0010^\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\\\u001a\u0004\bX\u0010\"R\u0016\u0010`\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010_R\u001c\u0010d\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010cR\u001c\u0010f\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u001c\u0010h\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010cR\u001c\u0010i\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010cR\u001c\u0010k\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010c¨\u0006m"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "mEditor", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", "<init>", "(Landroidx/viewpager/widget/ViewPager;Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "complicationSlotList", "", "v", "(Ljava/util/List;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "styleSettings", "z", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoType", "x", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)V", "Lcom/oplus/aiunit/vision/sje;", "photoSlot", "t", "(Lcom/oplus/aiunit/vision/sje;)V", "", "position", "Landroid/widget/ImageView;", "imageView", "q", "(ILandroid/widget/ImageView;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "object", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getCount", "getItemPosition", "(Ljava/lang/Object;)I", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "", "getPageTitle", "(I)Ljava/lang/CharSequence;", "slot", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;)Ljava/lang/String;", "str", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Z", "Landroid/graphics/drawable/Drawable;", "icon", "n", "(Landroid/graphics/drawable/Drawable;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/viewpager/widget/ViewPager;", "b", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "c", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "", "d", "Ljava/util/List;", "mDataList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "mComplicationSlotViewMap", "f", "mStyleViewMap", "g", "mComplicationHighlightMap", CmcdData.STREAMING_FORMAT_HLS, "mPhotoEditMap", "mStyleHighlightMap", "Landroid/view/ViewGroup$LayoutParams;", "j", "Landroid/view/ViewGroup$LayoutParams;", "mParams", "k", "Lkotlin/Lazy;", "mHighlightTint", "mBackgroundTint", "I", "mCurPosition", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Matcher;", "mColorMatcher", "o", "mTwoColorMatcher", TtmlNode.TAG_P, "mThreeColorMatcher", "mTwoGradientMatcher", "r", "mThreeGradientMatcher", CmcdData.STREAMING_FORMAT_SS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetsViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetsViewPagerAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditViewPagerAdapter\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,353:1\n32#2,2:354\n32#2,2:356\n1#3:358\n216#4:359\n217#4:363\n216#4:364\n217#4:368\n1878#5,3:360\n1878#5,3:365\n808#5,11:369\n*S KotlinDebug\n*F\n+ 1 WidgetsViewPagerAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditViewPagerAdapter\n*L\n71#1:354,2\n87#1:356,2\n288#1:359\n288#1:363\n297#1:364\n297#1:368\n290#1:360,3\n299#1:365,3\n328#1:369,11\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetsEditViewPagerAdapter extends PagerAdapter {
    public static final int t = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewPager mViewPager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LiveWatchFaceEditor mEditor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WidgetsEditActivity mActivity;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Object> mDataList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, View> mComplicationSlotViewMap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, View> mStyleViewMap;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, Drawable> mComplicationHighlightMap;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, View> mPhotoEditMap;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, Drawable> mStyleHighlightMap;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup.LayoutParams mParams;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHighlightTint;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBackgroundTint;

    /* renamed from: m, reason: from kotlin metadata */
    public int mCurPosition;

    /* renamed from: n, reason: from kotlin metadata */
    public final Matcher mColorMatcher;

    /* renamed from: o, reason: from kotlin metadata */
    public final Matcher mTwoColorMatcher;

    /* renamed from: p, reason: from kotlin metadata */
    public final Matcher mThreeColorMatcher;

    /* renamed from: q, reason: from kotlin metadata */
    public final Matcher mTwoGradientMatcher;

    /* renamed from: r, reason: from kotlin metadata */
    public final Matcher mThreeGradientMatcher;

    public WidgetsEditViewPagerAdapter(@NotNull ViewPager mViewPager, @NotNull LiveWatchFaceEditor mEditor, @NotNull WidgetsEditActivity mActivity) {
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        Intrinsics.checkNotNullParameter(mEditor, "mEditor");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.mViewPager = mViewPager;
        this.mEditor = mEditor;
        this.mActivity = mActivity;
        this.mDataList = new ArrayList();
        this.mComplicationSlotViewMap = new HashMap<>();
        this.mStyleViewMap = new HashMap<>();
        this.mComplicationHighlightMap = new HashMap<>();
        this.mPhotoEditMap = new HashMap<>();
        this.mStyleHighlightMap = new HashMap<>();
        this.mParams = new ViewGroup.LayoutParams(-1, -1);
        this.mHighlightTint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.irp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(WidgetsEditViewPagerAdapter.p());
            }
        });
        this.mBackgroundTint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jrp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(WidgetsEditViewPagerAdapter.o());
            }
        });
        this.mCurPosition = -1;
        this.mColorMatcher = Pattern.compile("^#([0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8})$").matcher("");
        this.mTwoColorMatcher = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){2}$").matcher("");
        this.mThreeColorMatcher = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){3}$").matcher("");
        this.mTwoGradientMatcher = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){2}R$").matcher("");
        this.mThreeGradientMatcher = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){3}R$").matcher("");
    }

    public static final void A(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter) throws Resources.NotFoundException {
        widgetsEditViewPagerAdapter.mViewPager.setOffscreenPageLimit(widgetsEditViewPagerAdapter.mDataList.size() - 1);
    }

    public static final int o() {
        return Color.parseColor("#80000000");
    }

    public static final int p() {
        return -1;
    }

    public static final Unit r(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter, int i, ImageView imageView, Optional it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isPresent() && widgetsEditViewPagerAdapter.mCurPosition == i) {
            imageView.setImageDrawable((Drawable) it.get());
        }
        return Unit.INSTANCE;
    }

    public static final Unit s(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter, Object obj, ImageView imageView, Optional it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isPresent()) {
            widgetsEditViewPagerAdapter.mStyleHighlightMap.put(((UserStyleSetting) obj).getId(), it.get());
            imageView.setImageDrawable((Drawable) it.get());
        }
        return Unit.INSTANCE;
    }

    public static final void u(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter) throws Resources.NotFoundException {
        widgetsEditViewPagerAdapter.mViewPager.setOffscreenPageLimit(widgetsEditViewPagerAdapter.mDataList.size() - 1);
    }

    public static final void w(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter) throws Resources.NotFoundException {
        widgetsEditViewPagerAdapter.mViewPager.setOffscreenPageLimit(widgetsEditViewPagerAdapter.mDataList.size() - 1);
    }

    public static final void y(WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter) throws Resources.NotFoundException {
        widgetsEditViewPagerAdapter.mViewPager.setOffscreenPageLimit(widgetsEditViewPagerAdapter.mDataList.size() - 1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mDataList.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        Iterator<Map.Entry<String, View>> it = this.mStyleViewMap.entrySet().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                for (Map.Entry<Integer, View> entry : this.mComplicationSlotViewMap.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), object)) {
                        int i2 = 0;
                        for (Object obj : this.mDataList) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            if ((obj instanceof ComplicationSlot) && ((ComplicationSlot) obj).getSlotId() == entry.getKey().intValue()) {
                                return i2;
                            }
                            i2 = i3;
                        }
                    }
                }
                return -2;
            }
            Map.Entry<String, View> next = it.next();
            if (Intrinsics.areEqual(next.getValue(), object)) {
                for (Object obj2 : this.mDataList) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if ((obj2 instanceof UserStyleSetting) && Intrinsics.areEqual(((UserStyleSetting) obj2).getId(), next.getKey())) {
                        return i;
                    }
                    i = i4;
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        Object obj = this.mDataList.get(position);
        if (obj instanceof ComplicationSlot) {
            return jf8.a().getString(R$string.watch_face_widgets_edit_complex, l((ComplicationSlot) obj));
        }
        if (obj instanceof UserStyleSetting) {
            return ((UserStyleSetting) obj).getDisplayName();
        }
        if ((obj instanceof LiveWatchFaceEditor.PhotoSupportType) || (obj instanceof PhotoTypeSlot)) {
            return jf8.a().getString(R$string.watch_face_photo_format_bg_title);
        }
        return null;
    }

    /* renamed from: i, reason: from getter */
    public final int getMCurPosition() {
        return this.mCurPosition;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, int position) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        View view2 = new View(container.getContext());
        Object obj = this.mDataList.get(position);
        if (obj instanceof PhotoTypeSlot) {
            if (!this.mPhotoEditMap.containsKey("internal_album")) {
                HashMap<String, View> map = this.mPhotoEditMap;
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                AlbumEditView albumEditView = new AlbumEditView(context, null, 0, 6, null);
                albumEditView.setActivity(this.mActivity);
                map.put("internal_album", albumEditView);
            }
            View view3 = this.mPhotoEditMap.get("internal_album");
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.AlbumEditView");
            AlbumEditView albumEditView2 = (AlbumEditView) view3;
            albumEditView2.N();
            view = albumEditView2;
        } else if (obj instanceof LiveWatchFaceEditor.PhotoSupportType) {
            if (!this.mPhotoEditMap.containsKey("photo_on_format")) {
                HashMap<String, View> map2 = this.mPhotoEditMap;
                Context context2 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                PhotoFormatEditView photoFormatEditView = new PhotoFormatEditView(context2, null, 0, 6, null);
                photoFormatEditView.setActivity(this.mActivity);
                map2.put("photo_on_format", photoFormatEditView);
            }
            View view4 = this.mPhotoEditMap.get("photo_on_format");
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.PhotoFormatEditView");
            PhotoFormatEditView photoFormatEditView2 = (PhotoFormatEditView) view4;
            photoFormatEditView2.setData((LiveWatchFaceEditor.PhotoSupportType) obj);
            view = photoFormatEditView2;
        } else if (obj instanceof ComplicationSlot) {
            ComplicationSlot complicationSlot = (ComplicationSlot) obj;
            if (!this.mComplicationSlotViewMap.containsKey(Integer.valueOf(complicationSlot.getSlotId()))) {
                HashMap<Integer, View> map3 = this.mComplicationSlotViewMap;
                Integer numValueOf = Integer.valueOf(complicationSlot.getSlotId());
                Context context3 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                WidgetsListView widgetsListView = new WidgetsListView(context3, null, 0, 6, null);
                widgetsListView.setEditor(this.mEditor);
                widgetsListView.setActivity(this.mActivity);
                widgetsListView.setName(String.valueOf(getPageTitle(position)));
                map3.put(numValueOf, widgetsListView);
            }
            View view5 = this.mComplicationSlotViewMap.get(Integer.valueOf(complicationSlot.getSlotId()));
            Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListView");
            WidgetsListView widgetsListView2 = (WidgetsListView) view5;
            widgetsListView2.setupData(complicationSlot);
            view = widgetsListView2;
        } else if (obj instanceof ComplicationsUserStyleSetting) {
            ComplicationsUserStyleSetting complicationsUserStyleSetting = (ComplicationsUserStyleSetting) obj;
            if (m(complicationsUserStyleSetting.getCurrentOption().getScreenReaderName())) {
                if (!this.mStyleViewMap.containsKey(complicationsUserStyleSetting.getId())) {
                    HashMap<String, View> map4 = this.mStyleViewMap;
                    String id = complicationsUserStyleSetting.getId();
                    Context context4 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    StyleColorView styleColorView = new StyleColorView(context4, null, 0, 6, null);
                    styleColorView.setEditor(this.mEditor);
                    styleColorView.setActivity(this.mActivity);
                    styleColorView.setName(String.valueOf(getPageTitle(position)));
                    map4.put(id, styleColorView);
                }
                View view6 = this.mStyleViewMap.get(complicationsUserStyleSetting.getId());
                Intrinsics.checkNotNull(view6, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorView");
                StyleColorView styleColorView2 = (StyleColorView) view6;
                styleColorView2.setupData(complicationsUserStyleSetting);
                view = styleColorView2;
            } else if (n(complicationsUserStyleSetting.getCurrentOption().getIcon())) {
                if (!this.mStyleViewMap.containsKey(complicationsUserStyleSetting.getId())) {
                    HashMap<String, View> map5 = this.mStyleViewMap;
                    String id2 = complicationsUserStyleSetting.getId();
                    Context context5 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    StyleListView styleListView = new StyleListView(context5, null, 0, 6, null);
                    styleListView.setEditor(this.mEditor);
                    styleListView.setActivity(this.mActivity);
                    styleListView.setName(String.valueOf(getPageTitle(position)));
                    map5.put(id2, styleListView);
                }
                View view7 = this.mStyleViewMap.get(complicationsUserStyleSetting.getId());
                Intrinsics.checkNotNull(view7, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleListView");
                StyleListView styleListView2 = (StyleListView) view7;
                styleListView2.setupData(complicationsUserStyleSetting);
                view = styleListView2;
            } else {
                if (!this.mStyleViewMap.containsKey(complicationsUserStyleSetting.getId())) {
                    HashMap<String, View> map6 = this.mStyleViewMap;
                    String id3 = complicationsUserStyleSetting.getId();
                    Context context6 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    StyleGridView styleGridView = new StyleGridView(context6, null, 0, 6, null);
                    styleGridView.setEditor(this.mEditor);
                    styleGridView.setActivity(this.mActivity);
                    styleGridView.setName(String.valueOf(getPageTitle(position)));
                    map6.put(id3, styleGridView);
                }
                View view8 = this.mStyleViewMap.get(complicationsUserStyleSetting.getId());
                Intrinsics.checkNotNull(view8, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleGridView");
                StyleGridView styleGridView2 = (StyleGridView) view8;
                styleGridView2.setupData(complicationsUserStyleSetting);
                view = styleGridView2;
            }
        } else if (obj instanceof ListUserStyleSetting) {
            ListUserStyleSetting listUserStyleSetting = (ListUserStyleSetting) obj;
            if (m(listUserStyleSetting.getCurrentOption().getScreenReaderName())) {
                if (!this.mStyleViewMap.containsKey(listUserStyleSetting.getId())) {
                    HashMap<String, View> map7 = this.mStyleViewMap;
                    String id4 = listUserStyleSetting.getId();
                    Context context7 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    StyleColorView styleColorView3 = new StyleColorView(context7, null, 0, 6, null);
                    styleColorView3.setEditor(this.mEditor);
                    styleColorView3.setActivity(this.mActivity);
                    styleColorView3.setName(String.valueOf(getPageTitle(position)));
                    map7.put(id4, styleColorView3);
                }
                View view9 = this.mStyleViewMap.get(listUserStyleSetting.getId());
                Intrinsics.checkNotNull(view9, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorView");
                StyleColorView styleColorView4 = (StyleColorView) view9;
                styleColorView4.setupData(listUserStyleSetting);
                view = styleColorView4;
            } else if (n(listUserStyleSetting.getCurrentOption().getIcon())) {
                if (!this.mStyleViewMap.containsKey(listUserStyleSetting.getId())) {
                    HashMap<String, View> map8 = this.mStyleViewMap;
                    String id5 = listUserStyleSetting.getId();
                    Context context8 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    StyleListView styleListView3 = new StyleListView(context8, null, 0, 6, null);
                    styleListView3.setEditor(this.mEditor);
                    styleListView3.setActivity(this.mActivity);
                    styleListView3.setName(String.valueOf(getPageTitle(position)));
                    map8.put(id5, styleListView3);
                }
                View view10 = this.mStyleViewMap.get(listUserStyleSetting.getId());
                Intrinsics.checkNotNull(view10, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleListView");
                StyleListView styleListView4 = (StyleListView) view10;
                styleListView4.setupData(listUserStyleSetting);
                view = styleListView4;
            } else {
                if (!this.mStyleViewMap.containsKey(listUserStyleSetting.getId())) {
                    HashMap<String, View> map9 = this.mStyleViewMap;
                    String id6 = listUserStyleSetting.getId();
                    Context context9 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    StyleGridView styleGridView3 = new StyleGridView(context9, null, 0, 6, null);
                    styleGridView3.setEditor(this.mEditor);
                    styleGridView3.setActivity(this.mActivity);
                    styleGridView3.setName(String.valueOf(getPageTitle(position)));
                    map9.put(id6, styleGridView3);
                }
                View view11 = this.mStyleViewMap.get(listUserStyleSetting.getId());
                Intrinsics.checkNotNull(view11, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleGridView");
                StyleGridView styleGridView4 = (StyleGridView) view11;
                styleGridView4.setupData(listUserStyleSetting);
                view = styleGridView4;
            }
        } else {
            view = view2;
            if (obj instanceof BooleanUserStyleSetting) {
                BooleanUserStyleSetting booleanUserStyleSetting = (BooleanUserStyleSetting) obj;
                if (!this.mStyleViewMap.containsKey(booleanUserStyleSetting.getId())) {
                    HashMap<String, View> map10 = this.mStyleViewMap;
                    String id7 = booleanUserStyleSetting.getId();
                    Context context10 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    StyleBooleanView styleBooleanView = new StyleBooleanView(context10, null, 0, 6, null);
                    styleBooleanView.setEditor(this.mEditor);
                    styleBooleanView.setActivity(this.mActivity);
                    styleBooleanView.setName(String.valueOf(getPageTitle(position)));
                    map10.put(id7, styleBooleanView);
                }
                View view12 = this.mStyleViewMap.get(booleanUserStyleSetting.getId());
                Intrinsics.checkNotNull(view12, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleBooleanView");
                StyleBooleanView styleBooleanView2 = (StyleBooleanView) view12;
                styleBooleanView2.setupData(booleanUserStyleSetting);
                view = styleBooleanView2;
            }
        }
        container.addView(view, this.mParams);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    public final int j() {
        return ((Number) this.mBackgroundTint.getValue()).intValue();
    }

    public final int k() {
        return ((Number) this.mHighlightTint.getValue()).intValue();
    }

    public final String l(ComplicationSlot slot) {
        List<Object> list = this.mDataList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ComplicationSlot) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            if (Intrinsics.areEqual((ComplicationSlot) it.next(), slot)) {
                break;
            }
        }
        return String.valueOf(i);
    }

    public final boolean m(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return this.mColorMatcher.reset(str).matches() || this.mTwoColorMatcher.reset(str).matches() || this.mThreeColorMatcher.reset(str).matches() || this.mTwoGradientMatcher.reset(str).matches() || this.mThreeGradientMatcher.reset(str).matches();
    }

    public final boolean n(Drawable icon) {
        return icon == null || icon.getIntrinsicHeight() <= 0 || icon.getIntrinsicWidth() <= 0;
    }

    public final void q(final int position, @NotNull final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (this.mDataList.size() > position && this.mCurPosition != position) {
            this.mCurPosition = position;
            imageView.setImageDrawable(null);
            final Object obj = this.mDataList.get(position);
            if (!(obj instanceof UserStyleSetting)) {
                if (obj instanceof ComplicationSlot) {
                    LiveWatchFaceEditor.getComplicationHighlight$default(this.mEditor, (ComplicationSlot) obj, k(), j(), 0, 0, 24, null).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.hrp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WidgetsEditViewPagerAdapter.r(this.i, position, imageView, (Optional) obj2);
                        }
                    });
                }
            } else {
                UserStyleSetting userStyleSetting = (UserStyleSetting) obj;
                if (this.mStyleHighlightMap.containsKey(userStyleSetting.getId())) {
                    imageView.setImageDrawable(this.mStyleHighlightMap.get(userStyleSetting.getId()));
                } else {
                    this.mEditor.getStyleHighlight(userStyleSetting, k(), j()).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.grp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WidgetsEditViewPagerAdapter.s(this.i, obj, imageView, (Optional) obj2);
                        }
                    });
                }
            }
        }
    }

    public final synchronized void t(@NotNull PhotoTypeSlot photoSlot) {
        Intrinsics.checkNotNullParameter(photoSlot, "photoSlot");
        this.mDataList.add(0, photoSlot);
        notifyDataSetChanged();
        this.mViewPager.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.krp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditViewPagerAdapter.u(this.i);
            }
        }, 800L);
    }

    public final synchronized void v(@NotNull List<? extends ComplicationSlot> complicationSlotList) {
        try {
            Intrinsics.checkNotNullParameter(complicationSlotList, "complicationSlotList");
            Iterator<Object> it = this.mDataList.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof ComplicationSlot) {
                    it.remove();
                }
            }
            this.mDataList.addAll(complicationSlotList);
            notifyDataSetChanged();
            this.mViewPager.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.lrp
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    WidgetsEditViewPagerAdapter.w(this.i);
                }
            }, 800L);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void x(@NotNull LiveWatchFaceEditor.PhotoSupportType photoType) {
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        if (photoType == LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE) {
            hnp.d("WidgetViewPagerAdapter", "updatePhotoSupportType SUPPORT_NONE");
            return;
        }
        this.mDataList.add(0, photoType);
        notifyDataSetChanged();
        this.mViewPager.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.nrp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditViewPagerAdapter.y(this.i);
            }
        }, 800L);
    }

    public final synchronized void z(@NotNull List<? extends UserStyleSetting> styleSettings) {
        Object next;
        try {
            Intrinsics.checkNotNullParameter(styleSettings, "styleSettings");
            Iterator<Object> it = this.mDataList.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof UserStyleSetting) {
                    it.remove();
                }
            }
            List<Object> list = this.mDataList;
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if ((next instanceof LiveWatchFaceEditor.PhotoSupportType) || (next instanceof PhotoTypeSlot)) {
                    break;
                }
            }
            list.addAll(next == null ? 0 : 1, styleSettings);
            notifyDataSetChanged();
            this.mViewPager.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.mrp
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    WidgetsEditViewPagerAdapter.A(this.i);
                }
            }, 800L);
        } catch (Throwable th) {
            throw th;
        }
    }
}
