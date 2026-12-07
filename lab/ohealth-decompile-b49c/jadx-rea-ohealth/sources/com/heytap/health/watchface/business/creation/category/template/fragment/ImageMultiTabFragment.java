package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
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
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity;
import com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.ImgAlbumItem;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.fen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.klc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.p3a;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qtm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xzm;
import com.oplus.aiunit.vision.zzm;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001XB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J!\u0010.\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0011\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\u0006\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0016078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010DR\"\u0010V\u001a\u0010\u0012\f\u0012\n S*\u0004\u0018\u00010R0R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageMultiTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "q1", "", StravaActivity.FORCE, "", "reason", "B1", "(ZLjava/lang/String;)V", "Lcom/oplus/aiunit/vision/x2n;", "state", "C1", "(Lcom/oplus/aiunit/vision/x2n;ZLjava/lang/String;)V", "j1", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/lang/String;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "f1", "(Ljava/util/List;)V", "i1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A1", "Lcom/oplus/aiunit/vision/t4a;", "item", "", "L1", "(Lcom/oplus/aiunit/vision/t4a;)I", "imageIndex", "z1", "(I)Z", "Lcom/oplus/aiunit/vision/qnm;", "template", "Landroid/graphics/Bitmap;", "N1", "(Lcom/oplus/aiunit/vision/qnm;)Landroid/graphics/Bitmap;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "", "D0", "()Ljava/lang/Object;", "itemData", "r1", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "allTemplateItems", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "currentPalette", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "n", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "recvAdapter", "o", "Z", "presetBootstrapAttempted", TtmlNode.TAG_P, "Ljava/lang/String;", "lastObservedTemplateId", "q", "lastImageTabRefreshKey", "Lkotlinx/coroutines/Job;", "r", "Lkotlinx/coroutines/Job;", "thumbnailGenJob", CmcdData.STREAMING_FORMAT_SS, "isMediaEditorActive", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "t", "Landroidx/activity/result/ActivityResultLauncher;", "mediaEditLauncher", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageMultiTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageMultiTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageMultiTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,415:1\n1878#2,3:416\n360#2,7:420\n360#2,7:427\n1563#2:434\n1634#2,3:435\n360#2,7:438\n1563#2:445\n1634#2,3:446\n360#2,7:449\n1208#2,2:456\n1236#2,4:458\n1563#2:462\n1634#2,3:463\n1#3:419\n200#4:466\n*S KotlinDebug\n*F\n+ 1 ImageMultiTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageMultiTabFragment\n*L\n272#1:416,3\n339#1:420,7\n342#1:427,7\n369#1:434\n369#1:435,3\n371#1:438,7\n84#1:445\n84#1:446,3\n95#1:449,7\n111#1:456,2\n111#1:458,4\n112#1:462\n112#1:463,3\n145#1:466\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageMultiTabFragment extends BaseTemplateTabFragment implements ViewDsl, OnViewClickListener<JViewBean> {
    public static final int v = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateImageItem> allTemplateItems;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public com.heytap.health.watchface.business.creation.category.template.engine.palette.a currentPalette;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public JVBrecvAdapter<JViewBean> recvAdapter;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean presetBootstrapAttempted;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public String lastObservedTemplateId;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String lastImageTabRefreshKey;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Job thumbnailGenJob;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isMediaEditorActive;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mediaEditLauncher;

    public ImageMultiTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_image);
        this.allTemplateItems = new ArrayList();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.t1a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageMultiTabFragment.n1(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.mediaEditLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public static final CharSequence k1(TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getWidgetId() + AbstractJsonLexerKt.COLON + item.getFgPath() + AbstractJsonLexerKt.COLON + item.getBgPath() + AbstractJsonLexerKt.COLON + item.getDofEnabled() + AbstractJsonLexerKt.COLON + item.getContentScale() + AbstractJsonLexerKt.COLON + item.getContentTranslateX() + AbstractJsonLexerKt.COLON + item.getContentTranslateY() + AbstractJsonLexerKt.COLON + item.getSourceUri() + AbstractJsonLexerKt.COLON + item.getUserImageReplaced() + AbstractJsonLexerKt.COLON + item.getUserImagePath() + AbstractJsonLexerKt.COLON + item.getDofBitmapPath() + AbstractJsonLexerKt.COLON + item.getTextureWindowVisibleW() + AbstractJsonLexerKt.COLON + item.getTextureWindowVisibleH() + AbstractJsonLexerKt.COLON + item.getTextureWindowPanX() + AbstractJsonLexerKt.COLON + item.getTextureWindowPanY() + AbstractJsonLexerKt.COLON + item.getBgColor() + AbstractJsonLexerKt.COLON + item.getEditVersion();
    }

    public static final void n1(ImageMultiTabFragment imageMultiTabFragment, ActivityResult result) {
        int i;
        View view;
        Intrinsics.checkNotNullParameter(result, "result");
        imageMultiTabFragment.isMediaEditorActive = false;
        Intent data = result.getData();
        List listEmptyList = null;
        TemplateImageItem templateImageItem = result.getResultCode() == -1 ? (TemplateImageItem) zzm.a.d(data, "extra_result_template_item", TemplateImageItem.class) : null;
        TemplateImageItem templateImageItemValidBitmap$default = templateImageItem != null ? TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null) : null;
        if (result.getResultCode() != -1 || data == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayListC = zzm.a.c(data, "extra_result_template_items", TemplateImageItem.class);
            if (arrayListC != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListC, 10));
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    arrayList.add(TemplateImageItem.validBitmap$default((TemplateImageItem) it.next(), null, 1, null));
                }
                listEmptyList = arrayList;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        FragmentActivity fragmentActivityRequireActivity = imageMultiTabFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity).oc();
        if (templateImageItemValidBitmap$default == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity2 = imageMultiTabFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        final TemplateEditActivity templateEditActivity = (TemplateEditActivity) fragmentActivityRequireActivity2;
        boolean zIsVideoSlot = templateImageItemValidBitmap$default.isVideoSlot();
        List<TemplateImageItem> listB = imageMultiTabFragment.p0().g1().getValue().getImage().b();
        Iterator<TemplateImageItem> it2 = listB.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else {
                if (Intrinsics.areEqual(it2.next().getWidgetId(), templateImageItemValidBitmap$default.getWidgetId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        if (i < 0) {
            hnp.g("ImageMultiTabFragment", "mediaEdit result: widgetId not in list widget=" + templateImageItemValidBitmap$default.getWidgetId());
            return;
        }
        if (zIsVideoSlot) {
            templateEditActivity.ec(Integer.valueOf(i));
        }
        imageMultiTabFragment.p0().D1(templateImageItemValidBitmap$default.getRelatedId(), templateImageItemValidBitmap$default.getDataSourceId(), Integer.valueOf(i));
        if (listEmptyList.isEmpty()) {
            TemplateEditViewModel.B1(imageMultiTabFragment.p0(), i, templateImageItemValidBitmap$default, false, 4, null);
        } else {
            List list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((TemplateImageItem) obj).getWidgetId(), obj);
            }
            List<TemplateImageItem> list2 = listB;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (TemplateImageItem templateImageItem2 : list2) {
                TemplateImageItem templateImageItem3 = (TemplateImageItem) linkedHashMap.get(templateImageItem2.getWidgetId());
                if (templateImageItem3 != null) {
                    templateImageItem2 = templateImageItem3;
                }
                arrayList2.add(templateImageItem2);
            }
            imageMultiTabFragment.p0().d2(arrayList2, false);
        }
        if (!zIsVideoSlot || (view = imageMultiTabFragment.getView()) == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.oplus.aiunit.vision.w1a
            @Override // java.lang.Runnable
            public final void run() {
                ImageMultiTabFragment.o1(templateEditActivity);
            }
        });
    }

    public static final void o1(TemplateEditActivity templateEditActivity) {
        templateEditActivity.qc();
    }

    public static final Unit s1(final ImageMultiTabFragment imageMultiTabFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.o3(imageMultiTabFragment, row, w0h.b(9.0f), 0, 2, null);
        row.setGravity(16);
        imageMultiTabFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.y1a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageMultiTabFragment.t1(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit t1(ImageMultiTabFragment imageMultiTabFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(imageMultiTabFragment.getString(R$string.watch_face_template_image_content_title));
        textView.setGravity(80);
        ViewDsl.I1(imageMultiTabFragment, textView, -2, 0, new Function1() { // from class: com.oplus.aiunit.vision.z1a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageMultiTabFragment.u1((LinearLayout.LayoutParams) obj);
            }
        }, 2, null);
        imageMultiTabFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit u1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit v1(ImageMultiTabFragment imageMultiTabFragment, COUIRecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "$this$recycleView");
        recycleView.setOverScrollEnable(false);
        recycleView.setOverScrollMode(2);
        recycleView.setLayoutManager(new GridLayoutManager(imageMultiTabFragment.requireActivity(), Math.max(1, MathKt.roundToInt(((oth.e(imageMultiTabFragment.requireActivity()) - w0h.b(40.0f)) + w0h.b(10.0f)) / (w0h.b(100.0f) + w0h.b(10.0f))))));
        RecyclerView.Adapter adapter = recycleView.getAdapter();
        if (!(adapter instanceof JVBrecvAdapter)) {
            adapter = null;
        }
        imageMultiTabFragment.recvAdapter = (JVBrecvAdapter) adapter;
        imageMultiTabFragment.A1();
        return Unit.INSTANCE;
    }

    public final void A1() {
        String str;
        ImageItem imageItem;
        ImageItem imageItemI;
        String titleId;
        xzm resourceResolver;
        String strA;
        File cacheDir = requireContext().getCacheDir();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.currentPalette;
        List<p3a> listE = aVar != null ? aVar.e() : null;
        if (listE == null) {
            listE = CollectionsKt.emptyList();
        }
        Proto.DeviceInfo deviceInfoM0 = m0();
        int screenWidth = deviceInfoM0 != null ? deviceInfoM0.getScreenWidth() : 0;
        Proto.DeviceInfo deviceInfoM02 = m0();
        int screenHeight = deviceInfoM02 != null ? deviceInfoM02.getScreenHeight() : 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : this.allTemplateItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            p3a p3aVar = (p3a) CollectionsKt.getOrNull(listE, i);
            if (p3aVar == null || (titleId = p3aVar.getTitleId()) == null) {
                str = null;
            } else {
                qnm qnmVarC1 = p0().c1();
                if (qnmVarC1 != null && (resourceResolver = qnmVarC1.getResourceResolver()) != null && (strA = resourceResolver.a(titleId)) != null) {
                    titleId = strA;
                }
                str = titleId;
            }
            String sourceUri = templateImageItem.getSourceUri();
            if (sourceUri == null) {
                sourceUri = "";
            }
            klc klcVar = klc.a;
            Intrinsics.checkNotNull(cacheDir);
            String strF = klcVar.f(cacheDir, templateImageItem);
            if (strF != null) {
                imageItemI = klcVar.i(strF, sourceUri);
            } else {
                arrayList2.add(Integer.valueOf(i));
                String strH = klcVar.h(templateImageItem);
                if (strH != null) {
                    imageItemI = klcVar.i(strH, sourceUri);
                } else {
                    imageItem = null;
                    arrayList.add(new ImgAlbumItem(m0(), imageItem, templateImageItem, i, str));
                    i = i2;
                }
            }
            imageItem = imageItemI;
            arrayList.add(new ImgAlbumItem(m0(), imageItem, templateImageItem, i, str));
            i = i2;
        }
        JVBrecvAdapter<JViewBean> jVBrecvAdapter = this.recvAdapter;
        if (jVBrecvAdapter != null) {
            jVBrecvAdapter.refreshAllData(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Job job = this.thumbnailGenJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.thumbnailGenJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageMultiTabFragment$refreshDisplayItems$2(this, arrayList2, cacheDir, screenWidth, screenHeight, null), 3, null);
    }

    public final void B1(boolean force, String reason) {
        C1(p0().g1().getValue(), force, reason);
    }

    public final void C1(TemplateUiState state, boolean force, String reason) {
        String strJ1 = j1(state);
        if (force || !Intrinsics.areEqual(strJ1, this.lastImageTabRefreshKey)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.lastImageTabRefreshKey = strJ1;
            hnp.a("ImageMultiTabFragment", "imageTab submit reason=" + reason + " force=" + force + " items=" + state.getImage().b().size());
            f1(state.getImage().b());
            hnp.a("ImageMultiTabFragment", "imageTab submitDone reason=" + reason + " cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @Nullable
    public Object D0() {
        return this.currentPalette;
    }

    public final int L1(ImgAlbumItem item) {
        TemplateImageItem templateImageItemC = item.getTemplate();
        if (templateImageItemC == null) {
            return item.getImageIndex();
        }
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        String widgetId = templateImageItemC.getWidgetId();
        int i = -1;
        if (widgetId != null) {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId != null) {
                Iterator<TemplateImageItem> it = listB.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getWidgetId(), widgetId)) {
                        break;
                    }
                    i2++;
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
            }
        }
        String sourceUri = templateImageItemC.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                Iterator<TemplateImageItem> it2 = listB.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it2.next().getSourceUri(), sourceUri)) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                Integer num = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
                if (num != null) {
                    return num.intValue();
                }
            }
        }
        return RangesKt.coerceIn(item.getImageIndex(), 0, RangesKt.coerceAtLeast(listB.size() - 1, 0));
    }

    public final Bitmap N1(qnm template) {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        TemplateImageItem templateImageItem;
        if (template == null || (imagePalette = template.getImagePalette()) == null || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) qtm.a.c(imagePalette, template.getAssetLoader()))) == null) {
            return null;
        }
        return templateImageItem.getOrigin();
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

    public final void f1(List<TemplateImageItem> items) {
        this.allTemplateItems.clear();
        this.allTemplateItems.addAll(items);
        A1();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    public final Object i1(Continuation<? super List<TemplateImageItem>> continuation) {
        qnm qnmVarC1;
        com assetLoader;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.currentPalette;
        if (aVar != null && (qnmVarC1 = p0().c1()) != null && (assetLoader = qnmVarC1.getAssetLoader()) != null) {
            return qtm.a.a(aVar, assetLoader, qnmVarC1.getFramePalette(), qnmVarC1.getTimePalette(), p0().g1().getValue().getTimeRender().f().getTimeStyleId());
        }
        return CollectionsKt.emptyList();
    }

    public final String j1(TemplateUiState state) {
        List<TemplateImageItem> listB = state.getImage().b();
        g gVar = g.a;
        long jC = gVar.c(listB);
        long jD = gVar.d(listB);
        TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        if (id == null) {
            id = "";
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(listB, "|", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.x1a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageMultiTabFragment.k1((TemplateImageItem) obj);
            }
        }, 30, null);
        return state.getTemplateId() + "|" + id + "|" + jC + "|" + jD + "|" + listB.size() + "|" + strJoinToString$default;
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

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isMediaEditorActive) {
            return;
        }
        B1(true, Constants.JS_ACTION_ON_RESUME);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ImageMultiTabFragment imageMultiTabFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        this.currentPalette = q0();
        ViewGroup viewGroup = (LinearLayout) view.findViewById(R$id.layout_template_image_content);
        if (viewGroup != null) {
            final ImageMultiTabFragment imageMultiTabFragment2 = this;
            ViewDsl.x7(imageMultiTabFragment2, viewGroup, w0h.b(15.0f), 0, w0h.b(15.0f), w0h.b(100.0f), 2, null);
            ViewDsl.B8(imageMultiTabFragment2, viewGroup, 0, w0h.b(32.0f), new Function1() { // from class: com.oplus.aiunit.vision.u1a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageMultiTabFragment.s1(this.i, (COUICheckedLinearLayout) obj);
                }
            }, 1, null);
            imageMultiTabFragment2.recycleView(viewGroup, new ArrayList<>(), imageMultiTabFragment2, new Function1() { // from class: com.oplus.aiunit.vision.v1a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageMultiTabFragment.v1(this.i, (COUIRecyclerView) obj);
                }
            });
            imageMultiTabFragment = imageMultiTabFragment2;
        } else {
            imageMultiTabFragment = this;
        }
        imageMultiTabFragment.q1();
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

    public final void q1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageMultiTabFragment$observeTemplateImages$1(this, null), 3, null);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@NotNull View view, @NotNull JViewBean itemData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (!F0() && (itemData instanceof ImgAlbumItem)) {
            ImgAlbumItem t4aVar = (ImgAlbumItem) itemData;
            if (t4aVar.getImageIndex() < 0) {
                return;
            }
            z1(L1(t4aVar));
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> function1) {
        super.recycleView(viewGroup, list, onViewClickListener, function1);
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
    @NotNull
    public TextView textView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super TextView, Unit> function1) {
        return super.textView(viewGroup, function1);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z1(int imageIndex) {
        List listEmptyList;
        if (F0() || this.isMediaEditorActive) {
            return false;
        }
        TemplateUiState value = p0().g1().getValue();
        List<TemplateImageItem> listB = value.getImage().b();
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB, imageIndex);
        if (templateImageItem == null) {
            hnp.g("ImageMultiTabFragment", "openImageEditor: templateItem null index=" + imageIndex);
            return false;
        }
        TemplateTimeRenderState timeRender = value.getTimeRender();
        TemplateTimeState templateTimeStateG = timeRender.g(r1n.a(templateImageItem, imageIndex));
        if (templateTimeStateG == null) {
            templateTimeStateG = timeRender.f();
        }
        TemplateTimeState templateTimeState = templateTimeStateG;
        qnm qnmVarC1 = p0().c1();
        this.isMediaEditorActive = true;
        TemplateFrameItem selectedItem = value.getFrame().getSelectedItem();
        String strF = selectedItem != null ? selectedItem.f() : null;
        Bitmap bitmapN1 = N1(qnmVarC1);
        List<TemplateImageItem> list = listB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TemplateImageItem.copy$default((TemplateImageItem) it.next(), null, null, null, null, null, null, strF, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -65, -1, 3, null));
        }
        Iterator<TemplateImageItem> it2 = listB.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it2.next().getWidgetId(), templateImageItem.getWidgetId())) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity).ld(templateImageItem.isVideoSlot(), num);
        fen fenVar = fen.a;
        Proto.DeviceInfo deviceInfoM0 = m0();
        int screenWidth = deviceInfoM0 != null ? deviceInfoM0.getScreenWidth() : 0;
        Proto.DeviceInfo deviceInfoM02 = m0();
        Bitmap bitmapA = fenVar.a(templateTimeState, screenWidth, deviceInfoM02 != null ? deviceInfoM02.getScreenHeight() : 0);
        MediaEditActivity.Companion companion = MediaEditActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        String strS0 = ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity2).pa()).S0();
        int iCoerceIn = RangesKt.coerceIn(imageIndex, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(arrayList), 0));
        Proto.DeviceInfo deviceInfoM03 = m0();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        if (bitmapA == null || (listEmptyList = CollectionsKt.listOf(bitmapA)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.mediaEditLauncher.launch(MediaEditActivity.Companion.b(companion, contextRequireContext, strS0, arrayList, iCoerceIn, deviceInfoM03, templateTimeState, qnmVarC1, null, bitmapCreateBitmap, listEmptyList, bitmapN1, false, 2176, null));
        return true;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
