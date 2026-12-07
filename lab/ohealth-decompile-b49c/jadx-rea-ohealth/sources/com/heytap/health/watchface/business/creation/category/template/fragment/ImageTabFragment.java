package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.fragment.ImageTabFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.ImgLinkageContentItem;
import com.oplus.aiunit.vision.TemplateConfig;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.j1n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qtm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xzm;
import com.oplus.aiunit.vision.zzm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0002_`B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u001d\u0010\u0017\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJI\u0010%\u001a\u0004\u0018\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010-J!\u00102\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0006J\u0011\u00106\u001a\u0004\u0018\u000105H\u0014¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.2\u0006\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010=R\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010NR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010=R\u0016\u0010W\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010KR\"\u0010]\u001a\u0010\u0012\f\u0012\n Z*\u0004\u0018\u00010Y0Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "v1", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "r1", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/lang/String;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "k1", "(Ljava/util/List;)V", "n1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C1", "Lcom/oplus/aiunit/vision/u4a;", "i1", "q1", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "o1", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "Lcom/oplus/aiunit/vision/qnm;", "template", "categoryId", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "optionMap", "item", "", "slotIndex", "N1", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;Ljava/util/Map;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "id", "L1", "(Ljava/lang/String;)Ljava/lang/String;", "imageIndex", "", "B1", "(I)Z", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "D0", "()Ljava/lang/Object;", "itemData", "z1", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "allTemplateItems", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "currentPalette", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "contentListContainer", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment$b;", "o", "contentRows", TtmlNode.TAG_P, "Z", "presetBootstrapAttempted", "q", "Ljava/lang/String;", "lastObservedTemplateId", "r", "lastImageTabRefreshKey", CmcdData.STREAMING_FORMAT_SS, "lastBoundDataSourceCategoryId", "t", "dataSourceCategories", "u", "isMediaEditorActive", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "v", "Landroidx/activity/result/ActivityResultLauncher;", "mediaEditLauncher", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n1878#2,3:436\n1573#2:439\n1604#2,4:440\n1563#2:444\n1634#2,3:445\n1573#2:448\n1604#2,4:449\n1583#2,11:453\n1878#2,2:464\n1880#2:468\n1594#2:469\n1208#2,2:470\n1236#2,4:472\n1869#2,2:476\n1878#2,3:478\n1761#2,3:481\n1761#2,3:484\n295#2,2:487\n360#2,7:489\n360#2,7:496\n1#3:466\n1#3:467\n*S KotlinDebug\n*F\n+ 1 ImageTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment\n*L\n228#1:436,3\n254#1:439\n254#1:440,4\n257#1:444\n257#1:445,3\n259#1:448\n259#1:449,4\n261#1:453,11\n261#1:464,2\n261#1:468\n261#1:469\n270#1:470,2\n270#1:472,4\n274#1:476,2\n307#1:478,3\n342#1:481,3\n344#1:484,3\n355#1:487,2\n415#1:489,7\n112#1:496,7\n261#1:467\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageTabFragment extends BaseTemplateTabFragment implements ViewDsl, OnViewClickListener<JViewBean> {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int x = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateImageItem> allTemplateItems;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public com.heytap.health.watchface.business.creation.category.template.engine.palette.a currentPalette;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LinearLayout contentListContainer;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<b> contentRows;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean presetBootstrapAttempted;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String lastObservedTemplateId;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public String lastImageTabRefreshKey;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public String lastBoundDataSourceCategoryId;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public List<DataSourceCategory> dataSourceCategories;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isMediaEditorActive;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mediaEditLauncher;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "contentType", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "TAG", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BaseTemplateTabFragment a(@NotNull String title, @NotNull String elementId, @Nullable String contentType) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            ImageContentType imageContentTypeA = ImageContentType.INSTANCE.a(contentType);
            BaseTemplateTabFragment imageMultiTabFragment = imageContentTypeA.isMulti() ? new ImageMultiTabFragment() : imageContentTypeA == ImageContentType.NORMAL ? new ImageNormalTabFragment() : new ImageTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            imageMultiTabFragment.setArguments(bundle);
            return imageMultiTabFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageTabFragment$b;", "", "Landroid/view/View;", "view", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "Lcom/oplus/aiunit/vision/u4a;", "item", "<init>", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;Lcom/oplus/aiunit/vision/u4a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "c", "()Landroid/view/View;", "b", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "()Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "Lcom/oplus/aiunit/vision/u4a;", "()Lcom/oplus/aiunit/vision/u4a;", "d", "(Lcom/oplus/aiunit/vision/u4a;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final View view;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final JViewHolder holder;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public ImgLinkageContentItem item;

        public b(@NotNull View view, @NotNull JViewHolder holder, @NotNull ImgLinkageContentItem item) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            this.view = view;
            this.holder = holder;
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final JViewHolder getHolder() {
            return this.holder;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ImgLinkageContentItem getItem() {
            return this.item;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final View getView() {
            return this.view;
        }

        public final void d(@NotNull ImgLinkageContentItem u4aVar) {
            Intrinsics.checkNotNullParameter(u4aVar, "<set-?>");
            this.item = u4aVar;
        }
    }

    public ImageTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_image);
        this.allTemplateItems = new ArrayList();
        this.contentRows = new ArrayList();
        this.dataSourceCategories = CollectionsKt.emptyList();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.t3a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageTabFragment.t1(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.mediaEditLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public static final Unit A1(ImageTabFragment imageTabFragment, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        imageTabFragment.contentListContainer = column;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean B1(int imageIndex) {
        int i = 0;
        if (F0() || this.isMediaEditorActive) {
            return false;
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(p0().g1().getValue().getImage().b(), imageIndex);
        if (templateImageItem == null) {
            hnp.g("ImageTabFragment", "openImageEditor: item null index=" + imageIndex);
            return false;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        String strS0 = ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity).pa()).S0();
        if (strS0 == null || StringsKt.isBlank(strS0)) {
            hnp.g("ImageTabFragment", "openImageEditor: scopedRoot null index=" + imageIndex);
            return false;
        }
        TemplateTimeRenderState timeRender = p0().g1().getValue().getTimeRender();
        TemplateTimeState templateTimeStateG = timeRender.g(r1n.a(templateImageItem, imageIndex));
        if (templateTimeStateG == null) {
            templateTimeStateG = timeRender.f();
        }
        TemplateTimeState templateTimeState = templateTimeStateG;
        qnm qnmVarC1 = p0().c1();
        this.isMediaEditorActive = true;
        TemplateImageItem templateImageItemA = j1n.a(templateImageItem, qnmVarC1, p0().g1().getValue().getFrame().getSelectedItem());
        Iterator<TemplateImageItem> it = p0().g1().getValue().getImage().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getWidgetId(), templateImageItem.getWidgetId())) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity2).ld(templateImageItemA.isVideoSlot(), numValueOf);
        ActivityResultLauncher<Intent> activityResultLauncher = this.mediaEditLauncher;
        MediaEditActivity.Companion companion = MediaEditActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        List listListOf = CollectionsKt.listOf(templateImageItemA);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity3, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        activityResultLauncher.launch(MediaEditActivity.Companion.b(companion, contextRequireContext, strS0, listListOf, 0, ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity3).pa()).s(), templateTimeState, qnmVarC1, null, null, null, null, false, 3968, null));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C1() {
        ArrayList<Pair> arrayList;
        qnm qnmVarC1 = p0().c1();
        int i = 0;
        if (nva.a.e(qnmVarC1)) {
            List<TemplateImageItem> list = this.allTemplateItems;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(TuplesKt.to(Integer.valueOf(i), (TemplateImageItem) obj));
                i = i2;
            }
        } else {
            DataSourceCategory dataSourceCategoryO1 = o1();
            List<DataSourceOption> options = dataSourceCategoryO1 != null ? dataSourceCategoryO1.getOptions() : null;
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            List<DataSourceOption> list2 = options;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((DataSourceOption) it.next()).getId());
            }
            Set set = CollectionsKt.toSet(arrayList2);
            if (set.isEmpty()) {
                List<TemplateImageItem> list3 = this.allTemplateItems;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (Object obj2 : list3) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(TuplesKt.to(Integer.valueOf(i), (TemplateImageItem) obj2));
                    i = i3;
                }
            } else {
                List<TemplateImageItem> list4 = this.allTemplateItems;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list4) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TemplateImageItem templateImageItem = (TemplateImageItem) obj3;
                    String relatedId = templateImageItem.getRelatedId();
                    if (relatedId == null) {
                        relatedId = templateImageItem.getDataSourceId();
                        if (relatedId == null || StringsKt.isBlank(relatedId)) {
                            relatedId = null;
                        }
                    } else {
                        if (StringsKt.isBlank(relatedId)) {
                            relatedId = null;
                        }
                        if (relatedId == null) {
                        }
                    }
                    Pair pair = (relatedId == null || !set.contains(relatedId)) ? null : TuplesKt.to(Integer.valueOf(i), templateImageItem);
                    if (pair != null) {
                        arrayList3.add(pair);
                    }
                    i = i4;
                }
                arrayList = arrayList3;
            }
        }
        DataSourceCategory dataSourceCategoryO12 = o1();
        List<DataSourceOption> options2 = dataSourceCategoryO12 != null ? dataSourceCategoryO12.getOptions() : null;
        if (options2 == null) {
            options2 = CollectionsKt.emptyList();
        }
        List<DataSourceOption> list5 = options2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list5, 10)), 16));
        for (Object obj4 : list5) {
            linkedHashMap.put(((DataSourceOption) obj4).getId(), obj4);
        }
        String dataSourceCategoryId = p0().g1().getValue().getDataSourceCategoryId();
        TemplateFrameItem selectedItem = p0().g1().getValue().getFrame().getSelectedItem();
        String strB = selectedItem != null ? selectedItem.b() : null;
        ArrayList arrayList4 = new ArrayList();
        for (Pair pair2 : arrayList) {
            int iIntValue = ((Number) pair2.component1()).intValue();
            TemplateImageItem templateImageItem2 = (TemplateImageItem) pair2.component2();
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            DataSourceOption dataSourceOptionN1 = N1(qnmVarC1, dataSourceCategoryId, linkedHashMap2, templateImageItem2, iIntValue);
            arrayList4.add(new ImgLinkageContentItem(iIntValue, L1(dataSourceOptionN1 != null ? dataSourceOptionN1.getNameId() : null), L1(dataSourceOptionN1 != null ? dataSourceOptionN1.getProcessId() : null), otm.a.c(nva.a.i(templateImageItem2)), templateImageItem2, strB));
            linkedHashMap = linkedHashMap2;
        }
        nva nvaVar = nva.a;
        i1(nvaVar.d(nvaVar.e(qnmVarC1), arrayList4));
    }

    public static final void j1(ImageTabFragment imageTabFragment, int i, View view) {
        ImgLinkageContentItem item;
        b bVar = (b) CollectionsKt.getOrNull(imageTabFragment.contentRows, i);
        if (bVar == null || (item = bVar.getItem()) == null) {
            return;
        }
        Intrinsics.checkNotNull(view);
        imageTabFragment.onItemClicked(view, item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1(List<TemplateImageItem> items) {
        this.allTemplateItems.clear();
        this.allTemplateItems.addAll(items);
        int i = 0;
        for (Object obj : this.allTemplateItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            hnp.d("ImageTabFragment", "bindCurrentItems index=" + i + " widgetId=" + templateImageItem.getWidgetId() + " sourceUri=" + templateImageItem.getSourceUri() + " presetImagePath=" + templateImageItem.getPresetImagePath() + " userImagePath=" + templateImageItem.getUserImagePath() + " dof=" + templateImageItem.getDofEnabled() + " cutout=" + templateImageItem.getCutoutEnabled() + " bgColor=" + templateImageItem.getBgColor() + " scale=" + templateImageItem.getContentScale() + " tx=" + templateImageItem.getContentTranslateX() + " ty=" + templateImageItem.getContentTranslateY());
            i = i2;
        }
        q1();
        C1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n1(Continuation<? super List<TemplateImageItem>> continuation) {
        qnm qnmVarC1;
        com assetLoader;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.currentPalette;
        if (aVar != null && (qnmVarC1 = p0().c1()) != null && (assetLoader = qnmVarC1.getAssetLoader()) != null) {
            return qtm.a.a(aVar, assetLoader, qnmVarC1.getFramePalette(), qnmVarC1.getTimePalette(), p0().g1().getValue().getTimeRender().f().getTimeStyleId());
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String r1(TemplateUiState state) {
        List<TemplateImageItem> listB = state.getImage().b();
        g gVar = g.a;
        long jC = gVar.c(listB);
        long jD = gVar.d(listB);
        TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        if (id == null) {
            id = "";
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(listB, "|", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.s3a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageTabFragment.s1((TemplateImageItem) obj);
            }
        }, 30, null);
        return state.getTemplateId() + "|" + state.getDataSourceCategoryId() + "|" + id + "|" + jC + "|" + jD + "|" + listB.size() + "|" + strJoinToString$default;
    }

    public static final CharSequence s1(TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getWidgetId() + AbstractJsonLexerKt.COLON + item.getEditVersion() + AbstractJsonLexerKt.COLON + item.getFgPath() + AbstractJsonLexerKt.COLON + item.getBgPath() + AbstractJsonLexerKt.COLON + item.getUserImagePath() + AbstractJsonLexerKt.COLON + item.getDofEnabled() + AbstractJsonLexerKt.COLON + item.getCutoutEnabled() + AbstractJsonLexerKt.COLON + item.getBgColor() + AbstractJsonLexerKt.COLON + item.getContentScale() + AbstractJsonLexerKt.COLON + item.getContentTranslateX() + AbstractJsonLexerKt.COLON + item.getContentTranslateY() + AbstractJsonLexerKt.COLON + item.getTextureWindowVisibleW() + AbstractJsonLexerKt.COLON + item.getTextureWindowPanX() + AbstractJsonLexerKt.COLON + item.getTextureWindowPanY() + AbstractJsonLexerKt.COLON + item.getContentViewWidth() + AbstractJsonLexerKt.COLON + item.getMediaType() + AbstractJsonLexerKt.COLON + item.getSourceUri() + AbstractJsonLexerKt.COLON + item.getCover() + AbstractJsonLexerKt.COLON + item.getRelatedId() + AbstractJsonLexerKt.COLON + item.getDataSourceId();
    }

    public static final void t1(ImageTabFragment imageTabFragment, ActivityResult result) {
        int i;
        View view;
        Intrinsics.checkNotNullParameter(result, "result");
        int i2 = 0;
        imageTabFragment.isMediaEditorActive = false;
        FragmentActivity fragmentActivityRequireActivity = imageTabFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity).oc();
        if (result.getResultCode() != -1) {
            return;
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) zzm.a.d(result.getData(), "extra_result_template_item", TemplateImageItem.class);
        TemplateImageItem templateImageItemValidBitmap$default = templateImageItem != null ? TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null) : null;
        if (templateImageItemValidBitmap$default == null) {
            return;
        }
        Iterator<TemplateImageItem> it = imageTabFragment.p0().g1().getValue().getImage().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else {
                if (Intrinsics.areEqual(it.next().getWidgetId(), templateImageItemValidBitmap$default.getWidgetId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        if (i < 0) {
            hnp.g("ImageTabFragment", "mediaEdit result: widgetId not in list widget=" + templateImageItemValidBitmap$default.getWidgetId());
            return;
        }
        FragmentActivity fragmentActivityRequireActivity2 = imageTabFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        final TemplateEditActivity templateEditActivity = (TemplateEditActivity) fragmentActivityRequireActivity2;
        if (templateImageItemValidBitmap$default.isVideoSlot()) {
            templateEditActivity.ec(Integer.valueOf(i));
        }
        imageTabFragment.p0().D1(templateImageItemValidBitmap$default.getRelatedId(), templateImageItemValidBitmap$default.getDataSourceId(), Integer.valueOf(i));
        TemplateEditViewModel.B1(imageTabFragment.p0(), i, templateImageItemValidBitmap$default, false, 4, null);
        if (!templateImageItemValidBitmap$default.isVideoSlot() || (view = imageTabFragment.getView()) == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.oplus.aiunit.vision.u3a
            @Override // java.lang.Runnable
            public final void run() {
                ImageTabFragment.u1(templateEditActivity);
            }
        });
    }

    public static final void u1(TemplateEditActivity templateEditActivity) {
        templateEditActivity.qc();
    }

    private final void v1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageTabFragment$observeTemplateImages$1(this, null), 3, null);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @Nullable
    public Object D0() {
        return this.currentPalette;
    }

    public final String L1(String id) {
        xzm resourceResolver;
        String strA;
        if (id == null || StringsKt.isBlank(id)) {
            return "";
        }
        qnm qnmVarC1 = p0().c1();
        return (qnmVarC1 == null || (resourceResolver = qnmVarC1.getResourceResolver()) == null || (strA = resourceResolver.a(id)) == null) ? id : strA;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataSourceOption N1(qnm template, String categoryId, Map<String, DataSourceOption> optionMap, TemplateImageItem item, int slotIndex) {
        nva nvaVar = nva.a;
        if (nvaVar.e(template)) {
            return nvaVar.k(template, categoryId, slotIndex);
        }
        String relatedId = item.getRelatedId();
        if (relatedId == null) {
            relatedId = item.getDataSourceId();
            if (relatedId == null || StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId == null) {
                return null;
            }
        } else {
            if (StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId == null) {
            }
        }
        return optionMap.get(relatedId);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    public final void i1(List<ImgLinkageContentItem> items) {
        LinearLayout linearLayout = this.contentListContainer;
        if (linearLayout == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(linearLayout.getContext());
        while (this.contentRows.size() > items.size()) {
            List<b> list = this.contentRows;
            linearLayout.removeView(list.remove(CollectionsKt.getLastIndex(list)).getView());
        }
        final int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImgLinkageContentItem u4aVar = (ImgLinkageContentItem) obj;
            b bVar = (b) CollectionsKt.getOrNull(this.contentRows, i);
            if (bVar == null) {
                View viewInflate = layoutInflaterFrom.inflate(u4aVar.bindLayout(), (ViewGroup) linearLayout, false);
                JViewHolder jViewHolder = new JViewHolder(viewInflate);
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v3a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ImageTabFragment.j1(this.i, i, view);
                    }
                });
                u4aVar.onBindViewHolder(jViewHolder, u4aVar.getImageIndex(), CollectionsKt.emptyList(), this);
                linearLayout.addView(viewInflate);
                List<b> list2 = this.contentRows;
                Intrinsics.checkNotNull(viewInflate);
                list2.add(new b(viewInflate, jViewHolder, u4aVar));
            } else {
                ImgLinkageContentItem item = bVar.getItem();
                boolean z = item.areItemsTheSame(item, u4aVar) && item.areContentsTheSame(item, u4aVar);
                bVar.d(u4aVar);
                if (!z) {
                    u4aVar.onBindViewHolder(bVar.getHolder(), u4aVar.getImageIndex(), CollectionsKt.emptyList(), this);
                }
            }
            i = i2;
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    public final DataSourceCategory o1() {
        Object obj = null;
        if (this.dataSourceCategories.isEmpty()) {
            return null;
        }
        String dataSourceCategoryId = p0().g1().getValue().getDataSourceCategoryId();
        Iterator<T> it = this.dataSourceCategories.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), dataSourceCategoryId)) {
                obj = next;
                break;
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) obj;
        return dataSourceCategory == null ? (DataSourceCategory) CollectionsKt.firstOrNull((List) this.dataSourceCategories) : dataSourceCategory;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.contentRows.clear();
        this.contentListContainer = null;
        super.onDestroyView();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        final ImageTabFragment imageTabFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        this.currentPalette = q0();
        this.contentRows.clear();
        this.contentListContainer = null;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layout_template_image_content);
        if (linearLayout != null) {
            int iB = w0h.b(20.0f);
            int iB2 = w0h.b(70.0f);
            imageTabFragment = this;
            imageTabFragment.pading(linearLayout, iB, w0h.b(12.0f), w0h.b(20.0f), iB2);
            ViewDsl.E0(imageTabFragment, linearLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.r3a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageTabFragment.A1(this.i, (COUICheckedLinearLayout) obj);
                }
            }, 3, null);
        } else {
            imageTabFragment = this;
        }
        imageTabFragment.q1();
        imageTabFragment.v1();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q1() {
        String current;
        TemplateConfig config;
        qnm qnmVarC1 = p0().c1();
        String categoryId = null;
        DataSource dataSource = (qnmVarC1 == null || (config = qnmVarC1.getConfig()) == null) ? null : config.getDataSource();
        List<DataSourceCategory> options = dataSource != null ? dataSource.getOptions() : null;
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        this.dataSourceCategories = options;
        if (options.isEmpty()) {
            return;
        }
        String dataSourceCategoryId = p0().g1().getValue().getDataSourceCategoryId();
        if (dataSourceCategoryId != null) {
            List<DataSourceCategory> list = this.dataSourceCategories;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DataSourceCategory) it.next()).getCategoryId(), dataSourceCategoryId)) {
                        return;
                    }
                }
            }
        }
        if (dataSource == null || (current = dataSource.getCurrent()) == null) {
            DataSourceCategory dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) this.dataSourceCategories);
            if (dataSourceCategory != null) {
                categoryId = dataSourceCategory.getCategoryId();
            }
        } else {
            List<DataSourceCategory> list2 = this.dataSourceCategories;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                current = null;
                if (current == null) {
                }
            } else {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((DataSourceCategory) it2.next()).getCategoryId(), current)) {
                        break;
                    }
                }
                current = null;
                if (current == null) {
                    categoryId = current;
                }
            }
        }
        if (categoryId != null) {
            p0().b2(categoryId);
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: z1, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@NotNull View view, @NotNull JViewBean itemData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (!F0() && (itemData instanceof ImgLinkageContentItem)) {
            ImgLinkageContentItem u4aVar = (ImgLinkageContentItem) itemData;
            if (u4aVar.getImageIndex() < 0) {
                return;
            }
            B1(u4aVar.getImageIndex());
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
