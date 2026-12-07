package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity;
import com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment;
import com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateVideoTrimJob;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.c4n;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j1n;
import com.oplus.aiunit.vision.kum;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w53;
import com.oplus.aiunit.vision.x3a;
import com.oplus.aiunit.vision.x4a;
import com.oplus.aiunit.vision.zzm;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 y2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001zB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u0006J\u0018\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020$H\u0082@¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0#H\u0002¢\u0006\u0004\b/\u0010'J\u000f\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010\u0006J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u0010\u0006J \u00108\u001a\u00020\r2\u0006\u00107\u001a\u0002062\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b;\u0010<J\u001b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b@\u0010AJ+\u0010E\u001a\u0004\u0018\u0001062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020B2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u0010\u0012J#\u0010J\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u00182\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010P\u001a\u00020\r2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\rH\u0016¢\u0006\u0004\bR\u0010\u0006J#\u0010T\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010L2\b\u0010S\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010^\u001a\u0010\u0012\f\u0012\n [*\u0004\u0018\u00010Z0Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010a\u001a\u0010\u0012\f\u0012\n [*\u0004\u0018\u00010_0_0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010]R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010WR\u0016\u0010k\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0018\u0010r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\"\u0010t\u001a\u0010\u0012\f\u0012\n [*\u0004\u0018\u00010_0_0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010]R\"\u0010v\u001a\u0010\u0012\f\u0012\n [*\u0004\u0018\u00010_0_0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010]R\"\u0010x\u001a\u0010\u0012\f\u0012\n [*\u0004\u0018\u00010_0_0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010]¨\u0006{"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "widgetId", "B3", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "", "Z1", "(Lcom/coui/appcompat/couiswitch/COUISwitch;)V", "", "M3", "()Z", "L2", "M2", "t3", "x2", "z2", "", "w3", "()I", "showToast", "m2", "(Z)Z", "G2", "Lcom/oplus/aiunit/vision/x4a;", "item", "A3", "(Lcom/oplus/aiunit/vision/x4a;)I", "", "Landroid/net/Uri;", "uris", "O2", "(Ljava/util/List;)V", "E3", "v3", "firstUri", "B2", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "resultItems", "t2", "Q3", "uri", "Y1", "(Landroid/net/Uri;)V", "s2", "p2", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "draft", "U1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/umh;", "F3", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "state", "Landroid/graphics/RectF;", "C3", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/RectF;", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "Lcom/oplus/aiunit/vision/itm;", TypedValues.AttributesType.S_FRAME, "P3", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;Lcom/oplus/aiunit/vision/itm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "w2", "imageIndex", "draftWidgetId", "q3", "(ILjava/lang/String;)Z", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "itemData", "P2", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "TAG", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/activity/result/ActivityResultLauncher;", "systemMultiPickLauncher", "Landroid/content/Intent;", "n", "oppoGalleryLauncher", "Ljava/util/ArrayDeque;", "Lcom/oplus/aiunit/vision/b4n;", "o", "Ljava/util/ArrayDeque;", "pendingTrimJobs", TtmlNode.TAG_P, "pendingDraftWidgetId", "q", "Z", "isMediaEditorActive", "r", "aiProcessingLoadingShown", CmcdData.STREAMING_FORMAT_SS, "batchHadOverQuotaVideoFrozen", "t", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "wristFreeScreenOnSwitch", "u", "mediaEditLauncher", "v", "trimVideoLauncher", "w", "manageLauncher", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,1224:1\n1#2:1225\n1#2:1262\n1#2:1301\n360#3,7:1226\n360#3,7:1233\n774#3:1240\n865#3,2:1241\n1869#3,2:1243\n1563#3:1245\n1634#3,3:1246\n774#3:1249\n865#3,2:1250\n1617#3,9:1252\n1869#3:1261\n1870#3:1263\n1626#3:1264\n1761#3,3:1265\n360#3,7:1270\n1788#3,4:1277\n360#3,7:1281\n1761#3,3:1288\n1617#3,9:1291\n1869#3:1300\n1870#3:1302\n1626#3:1303\n360#3,7:1304\n200#4:1268\n200#4:1269\n200#4:1311\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment\n*L\n711#1:1262\n270#1:1301\n589#1:1226,7\n592#1:1233,7\n600#1:1240\n600#1:1241,2\n609#1:1243,2\n625#1:1245\n625#1:1246,3\n625#1:1249\n625#1:1250,2\n711#1:1252,9\n711#1:1261\n711#1:1263\n711#1:1264\n982#1:1265,3\n1193#1:1270,7\n1199#1:1277,4\n172#1:1281,7\n211#1:1288,3\n270#1:1291,9\n270#1:1300\n270#1:1302\n270#1:1303\n308#1:1304,7\n1011#1:1268\n1017#1:1269\n375#1:1311\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment extends BaseTemplateTabFragment implements ViewDsl, OnViewClickListener<JViewBean> {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> systemMultiPickLauncher;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> oppoGalleryLauncher;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<TemplateVideoTrimJob> pendingTrimJobs;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public String pendingDraftWidgetId;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isMediaEditorActive;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean aiProcessingLoadingShown;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean batchHadOverQuotaVideoFrozen;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public COUISwitch wristFreeScreenOnSwitch;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mediaEditLauncher;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> trimVideoLauncher;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> manageLauncher;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$a;", "", "<init>", "()V", "", "", "allocatedIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Set;)Ljava/lang/String;", "", "USER_IMAGE_WIDGET_ID_START", "I", "USER_IMAGE_WIDGET_ID_STEP", "DEFAULT_MEDIA_MAX_COUNT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1224:1\n1617#2,9:1225\n1869#2:1234\n1870#2:1236\n1626#2:1237\n1#3:1235\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$Companion\n*L\n117#1:1225,9\n117#1:1234\n117#1:1236\n117#1:1237\n117#1:1235\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull Set<String> allocatedIds) {
            Intrinsics.checkNotNullParameter(allocatedIds, "allocatedIds");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = allocatedIds.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            int i = 100;
            while (CollectionsKt.toSet(arrayList).contains(Integer.valueOf(i))) {
                i += 100;
            }
            return String.valueOf(i);
        }

        public Companion() {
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

    public ImageNormalTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_image);
        this.TAG = "ImageNormalTabFragment";
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(10), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.a2a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageNormalTabFragment.O3(this.a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.systemMultiPickLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.l2a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageNormalTabFragment.u3(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.oppoGalleryLauncher = activityResultLauncherRegisterForActivityResult2;
        this.pendingTrimJobs = new ArrayDeque<>();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.q2a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageNormalTabFragment.H2(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult3, "registerForActivityResult(...)");
        this.mediaEditLauncher = activityResultLauncherRegisterForActivityResult3;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.r2a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageNormalTabFragment.V3(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult4, "registerForActivityResult(...)");
        this.trimVideoLauncher = activityResultLauncherRegisterForActivityResult4;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.s2a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ImageNormalTabFragment.E2(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult5, "registerForActivityResult(...)");
        this.manageLauncher = activityResultLauncherRegisterForActivityResult5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.CharSequence, java.lang.String] */
    public static final void E2(ImageNormalTabFragment imageNormalTabFragment, ActivityResult result) {
        Integer num;
        Intrinsics.checkNotNullParameter(result, "result");
        int i = -1;
        if (result.getResultCode() != -1) {
            kum.a.b();
            return;
        }
        Intent data = result.getData();
        if (data != null) {
            if (data.getBooleanExtra("extra_result_modified", false)) {
                List<TemplateImageItem> listB = imageNormalTabFragment.p0().g1().getValue().getImage().b();
                ArrayList arrayList = new ArrayList();
                Iterator it = listB.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ?? widgetId = ((TemplateImageItem) it.next()).getWidgetId();
                    if (widgetId != 0 && !StringsKt.isBlank(widgetId)) {
                        num = widgetId;
                    }
                    if (num != null) {
                        arrayList.add(num);
                    }
                }
                Set set = CollectionsKt.toSet(arrayList);
                kum kumVar = kum.a;
                List list = CollectionsKt.toList(kumVar.e());
                Map map = MapsKt.toMap(kumVar.g());
                Set set2 = CollectionsKt.toSet(kumVar.c());
                kumVar.b();
                imageNormalTabFragment.p0().T0().addAll(set2);
                LifecycleOwner viewLifecycleOwner = imageNormalTabFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$manageLauncher$1$1(imageNormalTabFragment, list, map, set, null), 3, null);
                Iterator it2 = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String widgetId2 = ((TemplateImageItem) it2.next()).getWidgetId();
                    if (widgetId2 != null && !StringsKt.isBlank(widgetId2) && !set.contains(widgetId2)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                Integer numValueOf = Integer.valueOf(i);
                num = numValueOf.intValue() >= 0 ? numValueOf : null;
                int iIntValue = num != null ? num.intValue() : 0;
                TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(list, iIntValue);
                if (templateImageItem != null) {
                    imageNormalTabFragment.p0().D1(templateImageItem.getRelatedId(), templateImageItem.getDataSourceId(), Integer.valueOf(iIntValue));
                    return;
                }
                return;
            }
        }
        kum.a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H2(final ImageNormalTabFragment imageNormalTabFragment, ActivityResult result) {
        String str;
        View view;
        Intrinsics.checkNotNullParameter(result, "result");
        imageNormalTabFragment.isMediaEditorActive = false;
        FragmentActivity fragmentActivityRequireActivity = imageNormalTabFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity).oc();
        TemplateImageItem templateImageItem = result.getResultCode() == -1 ? (TemplateImageItem) zzm.a.d(result.getData(), "extra_result_template_item", TemplateImageItem.class) : null;
        TemplateImageItem templateImageItemValidBitmap$default = templateImageItem != null ? TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null) : null;
        if (templateImageItemValidBitmap$default != null) {
            FragmentActivity fragmentActivityRequireActivity2 = imageNormalTabFragment.requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
            final TemplateEditActivity templateEditActivity = (TemplateEditActivity) fragmentActivityRequireActivity2;
            boolean zIsVideoSlot = templateImageItemValidBitmap$default.isVideoSlot();
            List<TemplateImageItem> mutableList = CollectionsKt.toMutableList((Collection) imageNormalTabFragment.p0().g1().getValue().getImage().b());
            Iterator<TemplateImageItem> it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getWidgetId(), templateImageItemValidBitmap$default.getWidgetId())) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            if (zIsVideoSlot) {
                templateEditActivity.ec(Integer.valueOf(iIntValue));
            }
            if (i >= 0) {
                imageNormalTabFragment.p0().D1(templateImageItemValidBitmap$default.getRelatedId(), templateImageItemValidBitmap$default.getDataSourceId(), Integer.valueOf(i));
                TemplateEditViewModel.B1(imageNormalTabFragment.p0(), i, templateImageItemValidBitmap$default, false, 4, null);
                LifecycleOwner viewLifecycleOwner = imageNormalTabFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$mediaEditLauncher$1$1(imageNormalTabFragment, null), 3, null);
            } else {
                mutableList.add(0, templateImageItemValidBitmap$default);
                imageNormalTabFragment.p0().d2(mutableList, false);
                imageNormalTabFragment.p0().D1(templateImageItemValidBitmap$default.getRelatedId(), templateImageItemValidBitmap$default.getDataSourceId(), 0);
                LifecycleOwner viewLifecycleOwner2 = imageNormalTabFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ImageNormalTabFragment$mediaEditLauncher$1$2(imageNormalTabFragment, null), 3, null);
            }
            if (zIsVideoSlot && (view = imageNormalTabFragment.getView()) != null) {
                view.post(new Runnable() { // from class: com.oplus.aiunit.vision.d2a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageNormalTabFragment.J2(templateEditActivity);
                    }
                });
            }
            String str2 = imageNormalTabFragment.pendingDraftWidgetId;
            if (str2 != null) {
                x3a.a.c(str2);
            }
        } else {
            List<TemplateImageItem> listB = imageNormalTabFragment.p0().g1().getValue().getImage().b();
            if ((listB instanceof Collection) && listB.isEmpty()) {
                str = imageNormalTabFragment.pendingDraftWidgetId;
                if (str != null) {
                }
            } else {
                Iterator<T> it2 = listB.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((TemplateImageItem) it2.next()).getWidgetId(), imageNormalTabFragment.pendingDraftWidgetId)) {
                        break;
                    }
                }
                str = imageNormalTabFragment.pendingDraftWidgetId;
                if (str != null) {
                    x3a.a.c(str);
                }
            }
        }
        imageNormalTabFragment.pendingDraftWidgetId = null;
        View view2 = imageNormalTabFragment.getView();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.oplus.aiunit.vision.e2a
                @Override // java.lang.Runnable
                public final void run() {
                    ImageNormalTabFragment.K2(this.i);
                }
            });
        }
    }

    public static final void J2(TemplateEditActivity templateEditActivity) {
        templateEditActivity.qc();
    }

    public static final void K2(ImageNormalTabFragment imageNormalTabFragment) {
        imageNormalTabFragment.E3();
    }

    public static final Unit N2(ImageNormalTabFragment imageNormalTabFragment, Unit unit) {
        hnp.g(imageNormalTabFragment.TAG, "wristFreeScreenOn sync fail");
        iin.e(imageNormalTabFragment.getString(R$string.watch_face_share_code_action_failed));
        return Unit.INSTANCE;
    }

    public static final void O3(ImageNormalTabFragment imageNormalTabFragment, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            imageNormalTabFragment.v3();
        } else {
            imageNormalTabFragment.O2(uris);
        }
    }

    public static final Unit S2(final ImageNormalTabFragment imageNormalTabFragment, final View view, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.o3(imageNormalTabFragment, row, w0h.b(9.0f), 0, 2, null);
        row.setGravity(16);
        imageNormalTabFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.h2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.T2(this.i, (TextView) obj);
            }
        });
        imageNormalTabFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.i2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.Y2(this.i, view, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit T2(ImageNormalTabFragment imageNormalTabFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(imageNormalTabFragment.getString(R$string.watch_face_template_image_content_title));
        textView.setGravity(80);
        ViewDsl.I1(imageNormalTabFragment, textView, -2, 0, new Function1() { // from class: com.oplus.aiunit.vision.m2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.U2((LinearLayout.LayoutParams) obj);
            }
        }, 2, null);
        imageNormalTabFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit U2(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final void V3(ImageNormalTabFragment imageNormalTabFragment, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        imageNormalTabFragment.pendingTrimJobs.clear();
        if (result.getResultCode() != -1) {
            imageNormalTabFragment.v3();
            return;
        }
        ArrayList<TemplateVideoTrimResult> arrayListE = TemplateVideoTrimActivity.INSTANCE.e(result.getData());
        if (arrayListE.isEmpty()) {
            imageNormalTabFragment.v3();
        } else {
            imageNormalTabFragment.t2(arrayListE);
        }
    }

    public static final void X1(ImageNormalTabFragment imageNormalTabFragment) {
        imageNormalTabFragment.v3();
    }

    public static final Unit Y2(final ImageNormalTabFragment imageNormalTabFragment, View view, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(imageNormalTabFragment.getString(R$string.watch_face_template_image_manage));
        textView.setGravity(80);
        ViewDsl.I1(imageNormalTabFragment, textView, -2, 0, null, 6, null);
        textView.setTextSize(12.0f);
        imageNormalTabFragment.fontMedium(textView);
        textView.setTextColor(ContextCompat.getColor(view.getContext(), R$color.watch_face_common_blue));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k2a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ImageNormalTabFragment.a3(this.i, view2);
            }
        });
        LifecycleOwner viewLifecycleOwner = imageNormalTabFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$onViewCreated$1$1$2$2(imageNormalTabFragment, textView, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void a3(ImageNormalTabFragment imageNormalTabFragment, View view) {
        if (imageNormalTabFragment.F0()) {
            return;
        }
        imageNormalTabFragment.t3();
    }

    public static final Unit b3(ImageNormalTabFragment imageNormalTabFragment, COUIRecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "$this$recycleView");
        recycleView.setOverScrollEnable(false);
        recycleView.setOverScrollMode(2);
        recycleView.setNestedScrollingEnabled(false);
        recycleView.setClipChildren(false);
        recycleView.setClipToPadding(false);
        recycleView.setLayoutManager(new GridLayoutManager(imageNormalTabFragment.requireActivity(), Math.max(1, MathKt.roundToInt(((oth.e(imageNormalTabFragment.requireActivity()) - w0h.b(40.0f)) + w0h.b(10.0f)) / (w0h.b(100.0f) + w0h.b(10.0f))))));
        RecyclerView.Adapter adapter = recycleView.getAdapter();
        if (!(adapter instanceof JVBrecvAdapter)) {
            adapter = null;
        }
        LifecycleOwner viewLifecycleOwner = imageNormalTabFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$onViewCreated$1$2$1(imageNormalTabFragment, (JVBrecvAdapter) adapter, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit c3(ImageNormalTabFragment imageNormalTabFragment, View line) {
        Intrinsics.checkNotNullParameter(line, "$this$line");
        line.setLayoutParams(ViewDsl.I1(imageNormalTabFragment, line, 0, w0h.b(0.33f), new Function1() { // from class: com.oplus.aiunit.vision.j2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.d3((LinearLayout.LayoutParams) obj);
            }
        }, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit d3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(12.0f);
        linearParam.bottomMargin = w0h.b(16.0f);
        linearParam.setMarginStart(w0h.b(9.0f));
        linearParam.setMarginEnd(w0h.b(9.0f));
        return Unit.INSTANCE;
    }

    public static final Unit g3(final ImageNormalTabFragment imageNormalTabFragment, final COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.o3(imageNormalTabFragment, row, w0h.b(5.0f), 0, 2, null);
        row.setGravity(16);
        ViewDsl.E0(imageNormalTabFragment, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.b2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.h3(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        ViewDsl.f4(imageNormalTabFragment, row, 0, 0, new Function0() { // from class: com.oplus.aiunit.vision.c2a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageNormalTabFragment.n3(row, imageNormalTabFragment);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h2(ImageNormalTabFragment imageNormalTabFragment, COUISwitch cOUISwitch, CompoundButton buttonView, boolean z) {
        TemplateEditPresenter templateEditPresenter;
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        if (imageNormalTabFragment.F0() || imageNormalTabFragment.M3()) {
            buttonView.setOnCheckedChangeListener(null);
            buttonView.setChecked(imageNormalTabFragment.p0().h1().getValue().booleanValue());
            imageNormalTabFragment.Z1(cOUISwitch);
            return;
        }
        hnp.d(imageNormalTabFragment.TAG, "switch toggled isOn=" + z);
        imageNormalTabFragment.p0().I2(z);
        FragmentActivity activity = imageNormalTabFragment.getActivity();
        TemplateEditActivity templateEditActivity = activity instanceof TemplateEditActivity ? (TemplateEditActivity) activity : null;
        if (templateEditActivity != null && (templateEditPresenter = (TemplateEditPresenter) templateEditActivity.pa()) != null) {
            templateEditPresenter.P0(z);
        }
        BiEventUtil.INSTANCE.I(z);
    }

    public static final Unit h3(final ImageNormalTabFragment imageNormalTabFragment, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        imageNormalTabFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.n2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.j3(this.i, (TextView) obj);
            }
        });
        ViewDsl.S8(imageNormalTabFragment, column, 0, w0h.b(2.0f), 0, null, 13, null);
        imageNormalTabFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.o2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.l3(this.i, (TextView) obj);
            }
        });
        ViewDsl.I1(imageNormalTabFragment, column, 0, -2, new Function1() { // from class: com.oplus.aiunit.vision.p2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.m3((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit j3(ImageNormalTabFragment imageNormalTabFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.watch_face_wrist_free_screen_on);
        ViewDsl.F4(imageNormalTabFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit l3(ImageNormalTabFragment imageNormalTabFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.watch_face_wrist_free_screen_on_summary);
        ViewDsl.M4(imageNormalTabFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit m3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean n2(ImageNormalTabFragment imageNormalTabFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return imageNormalTabFragment.m2(z);
    }

    public static final View n3(COUICheckedLinearLayout cOUICheckedLinearLayout, ImageNormalTabFragment imageNormalTabFragment) {
        COUISwitch cOUISwitch = new COUISwitch(cOUICheckedLinearLayout.getContext());
        imageNormalTabFragment.wristFreeScreenOnSwitch = cOUISwitch;
        cOUISwitch.setClickable(true);
        imageNormalTabFragment.Z1(cOUISwitch);
        return cOUISwitch;
    }

    public static /* synthetic */ boolean s3(ImageNormalTabFragment imageNormalTabFragment, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return imageNormalTabFragment.q3(i, str);
    }

    public static final void u3(ImageNormalTabFragment imageNormalTabFragment, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() != -1) {
            imageNormalTabFragment.v3();
        } else {
            imageNormalTabFragment.O2(c4n.a.h(result.getData()));
        }
    }

    public final int A3(x4a item) {
        TemplateImageItem template = item.getTemplate();
        if (template == null) {
            return item.getImageIndex();
        }
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        String widgetId = template.getWidgetId();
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
        String sourceUri = template.getSourceUri();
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B2(Uri uri, Continuation<? super Boolean> continuation) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        listCreateListBuilder.add(string);
        listCreateListBuilder.addAll(p0().Y0());
        List<String> listBuild = CollectionsKt.build(listCreateListBuilder);
        p0().Y0().clear();
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            String sourceUri = ((TemplateImageItem) it.next()).getSourceUri();
            if (sourceUri != null) {
                arrayList.add(sourceUri);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (String str : listBuild) {
            Uri uri2 = Uri.parse(str);
            c4n c4nVar = c4n.a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intrinsics.checkNotNull(uri2);
            if (c4nVar.c(contextRequireContext, uri2)) {
                iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
            } else {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                if (!c4nVar.e(contextRequireContext2, uri2)) {
                    arrayDeque2.addLast(str);
                } else if (!set.contains(str)) {
                    String strA = INSTANCE.a(p0().T0());
                    p0().T0().add(strA);
                    String strB3 = B3(strA);
                    if (strB3 == null || StringsKt.isBlank(strB3)) {
                        iin.e(getString(R$string.watch_face_video_save_fail));
                    } else {
                        Context contextRequireContext3 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        if (!c4nVar.f(contextRequireContext3, uri2)) {
                            Context contextRequireContext4 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                            TemplateSlotMediaType templateSlotMediaType = c4nVar.d(contextRequireContext4, uri2) ? TemplateSlotMediaType.LIVEPHOTO : TemplateSlotMediaType.VIDEO;
                            TemplateSlotMediaType templateSlotMediaType2 = templateSlotMediaType;
                            String absolutePath = new File(strB3, "template_trim_" + strA + ".mp4").getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            String absolutePath2 = new File(strB3, "template_trim_" + strA + "_cover.png").getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            arrayDeque.addLast(new TemplateVideoTrimJob(strA, uri2, templateSlotMediaType2, absolutePath, absolutePath2));
                        }
                    }
                }
            }
        }
        p0().Y0().addAll(arrayDeque2);
        if (arrayDeque.isEmpty()) {
            return Boxing.boxBoolean(false);
        }
        this.pendingTrimJobs.clear();
        this.pendingTrimJobs.addAll(arrayDeque);
        ActivityResultLauncher<Intent> activityResultLauncher = this.trimVideoLauncher;
        TemplateVideoTrimActivity.Companion companion = TemplateVideoTrimActivity.INSTANCE;
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        activityResultLauncher.launch(companion.a(contextRequireContext5, arrayDeque, (440 & 4) != 0 ? 5000L : C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, (440 & 8) != 0 ? 1000L : 0L, (440 & 16) != 0 ? 24 : 24, (440 & 32) != 0, (440 & 64) != 0 ? false : true, (440 & 128) != 0 ? false : false, (440 & 256) != 0 ? null : null));
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String B3(String widgetId) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        return TemplateEditPresenter.R0((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity).pa(), widgetId, 0, 2, null);
    }

    public final RectF C3(TemplateTimeState state) {
        Float startX;
        if (state == null || (startX = state.getStartX()) == null) {
            return null;
        }
        float fFloatValue = startX.floatValue();
        Float startY = state.getStartY();
        if (startY == null) {
            return null;
        }
        float fFloatValue2 = startY.floatValue();
        Float width = state.getWidth();
        if (width == null) {
            return null;
        }
        float fFloatValue3 = width.floatValue();
        Float height = state.getHeight();
        if (height == null) {
            return null;
        }
        float fFloatValue4 = height.floatValue();
        if (fFloatValue3 <= 0.0f || fFloatValue4 <= 0.0f) {
            return null;
        }
        return new RectF(fFloatValue, fFloatValue2, fFloatValue3 + fFloatValue, fFloatValue4 + fFloatValue2);
    }

    public final void E3() {
        if (!p0().Y0().isEmpty()) {
            this.aiProcessingLoadingShown = false;
            s2();
        }
        v3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F3(TemplateImageItem templateImageItem, Continuation<? super SLRsp> continuation) {
        ImageNormalTabFragment$runSmartLayoutChain$1 imageNormalTabFragment$runSmartLayoutChain$1;
        Object obj;
        hen timePalette;
        w53<TimeStyleChoice> w53VarG;
        TemplateImageItem templateImageItem2 = templateImageItem;
        if (continuation instanceof ImageNormalTabFragment$runSmartLayoutChain$1) {
            imageNormalTabFragment$runSmartLayoutChain$1 = (ImageNormalTabFragment$runSmartLayoutChain$1) continuation;
            int i = imageNormalTabFragment$runSmartLayoutChain$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imageNormalTabFragment$runSmartLayoutChain$1.label = i - Integer.MIN_VALUE;
            } else {
                imageNormalTabFragment$runSmartLayoutChain$1 = new ImageNormalTabFragment$runSmartLayoutChain$1(this, continuation);
            }
        }
        Object objWithContext = imageNormalTabFragment$runSmartLayoutChain$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imageNormalTabFragment$runSmartLayoutChain$1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    hnp.d(this.TAG, "runSmartLayoutChain begin widgetId=" + templateImageItem2.getWidgetId() + " mediaType=" + templateImageItem2.getMediaType() + " motionEnabled=" + templateImageItem2.getMotionEnabled() + " sourceUri=" + templateImageItem2.getSourceUri());
                    qnm qnmVarC1 = p0().c1();
                    TemplateFrameItem selectedItem = p0().g1().getValue().getFrame().getSelectedItem();
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
                    TemplateEditActivity templateEditActivity = (TemplateEditActivity) fragmentActivityRequireActivity;
                    String strS0 = ((TemplateEditPresenter) templateEditActivity.pa()).S0();
                    if (strS0 == null) {
                        strS0 = "";
                    }
                    String str = strS0;
                    Proto.DeviceInfo deviceInfoS = ((TemplateEditPresenter) templateEditActivity.pa()).s();
                    List list = (qnmVarC1 == null || (timePalette = qnmVarC1.getTimePalette()) == null || (w53VarG = timePalette.g()) == null) ? null : CollectionsKt.toList(w53VarG);
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                    List list2 = list;
                    TemplateTimeRenderState timeRender = p0().g1().getValue().getTimeRender();
                    ?? r11 = timeRender.getMode() == TimeRenderMode.SMART ? 1 : 0;
                    TemplateTimeState templateTimeStateF = timeRender.f();
                    RectF rectFC3 = r11 != 0 ? null : C3(templateTimeStateF);
                    TemplateImageItem templateImageItemA = j1n.a(templateImageItem2, qnmVarC1, selectedItem);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    obj = null;
                    try {
                        ImageNormalTabFragment$runSmartLayoutChain$2 imageNormalTabFragment$runSmartLayoutChain$2 = new ImageNormalTabFragment$runSmartLayoutChain$2(deviceInfoS, r11, templateTimeStateF, templateImageItemA, str, list2, rectFC3, null);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$0 = templateImageItem2;
                        imageNormalTabFragment$runSmartLayoutChain$1.L$1 = SpillingKt.nullOutSpilledVariable(qnmVarC1);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$2 = SpillingKt.nullOutSpilledVariable(selectedItem);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$3 = SpillingKt.nullOutSpilledVariable(templateEditActivity);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$5 = SpillingKt.nullOutSpilledVariable(deviceInfoS);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$6 = SpillingKt.nullOutSpilledVariable(list2);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$7 = SpillingKt.nullOutSpilledVariable(timeRender);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$8 = SpillingKt.nullOutSpilledVariable(templateTimeStateF);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$9 = SpillingKt.nullOutSpilledVariable(rectFC3);
                        imageNormalTabFragment$runSmartLayoutChain$1.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItemA);
                        imageNormalTabFragment$runSmartLayoutChain$1.I$0 = r11;
                        imageNormalTabFragment$runSmartLayoutChain$1.label = 1;
                        objWithContext = BuildersKt.withContext(io2, imageNormalTabFragment$runSmartLayoutChain$2, imageNormalTabFragment$runSmartLayoutChain$1);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        hnp.b(this.TAG, "runSmartLayoutChain failed widgetId=" + templateImageItem2.getWidgetId() + " " + e);
                        return obj;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    templateImageItem2 = (TemplateImageItem) imageNormalTabFragment$runSmartLayoutChain$1.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    obj = null;
                }
                return (SLRsp) objWithContext;
            } catch (Exception e2) {
                e = e2;
                obj = null;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final int G2() {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ0 = q0();
        if (aVarQ0 == null) {
            return 10;
        }
        Integer numValueOf = Integer.valueOf(aVarQ0.h());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 10;
    }

    public final void L2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$observeWristFreeScreenOn$1(this, null), 3, null);
    }

    public final void M2() {
        p0().i1().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.g2a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageNormalTabFragment.N2(this.i, (Unit) obj);
            }
        }));
    }

    public final boolean M3() {
        if (getContext() == null) {
            return false;
        }
        Proto.DeviceInfo deviceInfoM0 = m0();
        String deviceMac = deviceInfoM0 != null ? deviceInfoM0.getDeviceMac() : null;
        if (deviceMac == null) {
            deviceMac = "";
        }
        return !br3.a.c(r0, deviceMac);
    }

    public final void O2(List<? extends Uri> uris) {
        if (uris.isEmpty()) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : uris) {
            if (!c4n.a.c(contextRequireContext, (Uri) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < uris.size()) {
            iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            String sourceUri = ((TemplateImageItem) it.next()).getSourceUri();
            if (sourceUri != null) {
                setCreateSetBuilder.add(sourceUri);
            }
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        Set set = CollectionsKt.toSet(p0().Y0());
        int iG2 = G2();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((iG2 - listB.size()) - set.size(), 0);
        if (iCoerceAtLeast <= 0) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(iG2)));
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Uri) it2.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            String str = (String) obj2;
            if (!setBuild.contains(str) && !set.contains(str)) {
                arrayList3.add(obj2);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList3);
        if (listDistinct.isEmpty()) {
            return;
        }
        List<String> listTake = CollectionsKt.take(listDistinct, iCoerceAtLeast);
        if (listTake.size() < listDistinct.size()) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(iG2)));
        }
        p0().R0(listTake);
        p0().H1(listTake.size());
        v3();
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: P2, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@Nullable View view, @Nullable JViewBean itemData) {
        if (!F0() && (itemData instanceof x4a)) {
            x4a x4aVar = (x4a) itemData;
            if (x4aVar.getTemplate() != null) {
                s3(this, A3(x4aVar), null, 2, null);
            } else if (n2(this, false, 1, null)) {
                x2();
            }
        }
    }

    public final TemplateImageItem P3(String widgetId, ImageItem item, TemplateFrameItem frame) {
        int screenHeight;
        int screenWidth;
        String previewUrl = item.getPreviewUrl();
        if (previewUrl == null || previewUrl.length() == 0) {
            return null;
        }
        Bitmap bitmapI = frame != null ? frame.i() : null;
        Proto.DeviceInfo deviceInfoM0 = m0();
        if (deviceInfoM0 != null) {
            screenWidth = deviceInfoM0.getScreenWidth();
            screenHeight = deviceInfoM0.getScreenHeight();
        } else {
            screenHeight = TemplateImageItem.DEFAULT_HEIGHT;
            screenWidth = TemplateImageItem.DEFAULT_WIDTH;
        }
        int i = screenHeight;
        int i2 = screenWidth;
        String strD = frame != null ? frame.d() : null;
        boolean zE = frame != null ? frame.e() : false;
        Bitmap bitmapC = frame != null ? frame.c() : null;
        String strB = frame != null ? frame.b() : null;
        String strH = frame != null ? frame.h() : null;
        Bitmap bitmapG = frame != null ? frame.g() : null;
        String strF = frame != null ? frame.f() : null;
        List<TemplateGuideLine> listJ = frame != null ? frame.j() : null;
        if (listJ == null) {
            listJ = CollectionsKt.emptyList();
        }
        return new TemplateImageItem(null, null, null, strB, strH, null, strF, null, null, bitmapC, bitmapI, null, bitmapG, null, 0, 0, i2, i, widgetId, null, null, null, previewUrl, null, false, null, previewUrl, true, true, true, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, strD, zE, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, listJ, -1011291737, -3073, 1, null);
    }

    public final void Q3() {
        if (this.batchHadOverQuotaVideoFrozen) {
            hnp.d(this.TAG, "batch overQuota toast");
            iin.e(w0h.k(R$string.watch_face_template_video_motion_max_static_tips, 6));
            this.batchHadOverQuotaVideoFrozen = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x013f, code lost:
    
        if (r4.m0(r0) != r1) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U1(TemplateImageItem templateImageItem, String str, Continuation<? super Unit> continuation) throws Throwable {
        ImageNormalTabFragment$appendImageViaSmartLayoutChain$1 imageNormalTabFragment$appendImageViaSmartLayoutChain$1;
        View view;
        View view2;
        Runnable runnable;
        SLRsp sLRsp;
        List<TemplateImageItem> mutableList;
        TemplateImageItem templateImageItem2;
        TemplateImageItem templateImageItem3;
        if (continuation instanceof ImageNormalTabFragment$appendImageViaSmartLayoutChain$1) {
            imageNormalTabFragment$appendImageViaSmartLayoutChain$1 = (ImageNormalTabFragment$appendImageViaSmartLayoutChain$1) continuation;
            int i = imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label = i - Integer.MIN_VALUE;
            } else {
                imageNormalTabFragment$appendImageViaSmartLayoutChain$1 = new ImageNormalTabFragment$appendImageViaSmartLayoutChain$1(this, continuation);
            }
        }
        Object objF3 = imageNormalTabFragment$appendImageViaSmartLayoutChain$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e = e2;
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF3);
            imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1 = str;
            imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label = 1;
            objF3 = F3(templateImageItem, imageNormalTabFragment$appendImageViaSmartLayoutChain$1);
            if (objF3 == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                List<TemplateImageItem> list = (List) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$4;
                TemplateImageItem templateImageItem4 = (TemplateImageItem) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$3;
                SLRsp sLRsp2 = (SLRsp) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$2;
                String str2 = (String) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1;
                TemplateImageItem templateImageItem5 = (TemplateImageItem) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0;
                try {
                    ResultKt.throwOnFailure(objF3);
                    sLRsp = sLRsp2;
                    templateImageItem2 = templateImageItem5;
                    mutableList = list;
                    templateImageItem3 = templateImageItem4;
                    str = str2;
                    TemplateEditViewModel templateEditViewModelP0 = p0();
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1 = str;
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$2 = sLRsp;
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$3 = templateImageItem3;
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$4 = SpillingKt.nullOutSpilledVariable(mutableList);
                    imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label = 3;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    e = e4;
                    str = str2;
                    hnp.b(this.TAG, "appendImageViaSmartLayoutChain failed widgetId=" + str + " " + e);
                    x3a.a.c(str);
                    view2 = getView();
                    if (view2 != null) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    str = str2;
                    x3a.a.c(str);
                    view = getView();
                    if (view != null) {
                    }
                    throw th;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                templateImageItem3 = (TemplateImageItem) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$3;
                SLRsp sLRsp3 = (SLRsp) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$2;
                String str3 = (String) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1;
                try {
                    ResultKt.throwOnFailure(objF3);
                    sLRsp = sLRsp3;
                    str = str3;
                    p0().D1(templateImageItem3.getRelatedId(), templateImageItem3.getDataSourceId(), Boxing.boxInt(0));
                    hnp.d(this.TAG, "appendImageViaSmartLayoutChain ok widgetId=" + str + " matchedStyleId=" + sLRsp.getMatchedTimeStyleId() + " bgPath=" + templateImageItem3.getBgPath());
                    x3a.a.c(str);
                    view2 = getView();
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    e = e6;
                    str = str3;
                    hnp.b(this.TAG, "appendImageViaSmartLayoutChain failed widgetId=" + str + " " + e);
                    x3a.a.c(str);
                    view2 = getView();
                    if (view2 != null) {
                        runnable = new Runnable() { // from class: com.oplus.aiunit.vision.t2a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageNormalTabFragment.X1(this.i);
                            }
                        };
                        Boxing.boxBoolean(view2.post(runnable));
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    str = str3;
                    x3a.a.c(str);
                    view = getView();
                    if (view != null) {
                        Boxing.boxBoolean(view.post(new Runnable() { // from class: com.oplus.aiunit.vision.t2a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageNormalTabFragment.X1(this.i);
                            }
                        }));
                    }
                    throw th;
                }
                if (view2 != null) {
                    runnable = new Runnable() { // from class: com.oplus.aiunit.vision.t2a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageNormalTabFragment.X1(this.i);
                        }
                    };
                    Boxing.boxBoolean(view2.post(runnable));
                }
            }
            return Unit.INSTANCE;
        }
        str = (String) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1;
        templateImageItem = (TemplateImageItem) imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0;
        ResultKt.throwOnFailure(objF3);
        sLRsp = (SLRsp) objF3;
        if (sLRsp == null) {
            Unit unit = Unit.INSTANCE;
            x3a.a.c(str);
            View view3 = getView();
            if (view3 != null) {
                Boxing.boxBoolean(view3.post(new Runnable() { // from class: com.oplus.aiunit.vision.t2a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageNormalTabFragment.X1(this.i);
                    }
                }));
            }
            return unit;
        }
        TemplateImageItem templateImageItemValidBitmap$default = TemplateImageItem.validBitmap$default(sLRsp.getImageItem(), null, 1, null);
        mutableList = CollectionsKt.toMutableList((Collection) p0().g1().getValue().getImage().b());
        mutableList.add(0, templateImageItemValidBitmap$default);
        p0().d2(mutableList, false);
        TemplateEditViewModel templateEditViewModelP02 = p0();
        String matchedTimeStyleId = sLRsp.getMatchedTimeStyleId();
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1 = str;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$2 = sLRsp;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$3 = templateImageItemValidBitmap$default;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$4 = SpillingKt.nullOutSpilledVariable(mutableList);
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label = 2;
        if (templateEditViewModelP02.p0(templateImageItemValidBitmap$default, 0, matchedTimeStyleId, imageNormalTabFragment$appendImageViaSmartLayoutChain$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        templateImageItem2 = templateImageItem;
        templateImageItem3 = templateImageItemValidBitmap$default;
        TemplateEditViewModel templateEditViewModelP03 = p0();
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$1 = str;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$2 = sLRsp;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$3 = templateImageItem3;
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.L$4 = SpillingKt.nullOutSpilledVariable(mutableList);
        imageNormalTabFragment$appendImageViaSmartLayoutChain$1.label = 3;
    }

    public final void Y1(Uri uri) {
        if (!m2(false)) {
            v3();
            return;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        if (!(listB instanceof Collection) || !listB.isEmpty()) {
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TemplateImageItem) it.next()).getSourceUri(), string)) {
                    v3();
                    return;
                }
            }
        }
        TemplateFrameItem selectedItem = p0().g1().getValue().getFrame().getSelectedItem();
        String strA = INSTANCE.a(p0().T0());
        p0().T0().add(strA);
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = string;
        imageItem.mName = uri.getLastPathSegment();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$appendPickedImagesFromQueue$2(this, string, strA, imageItem, selectedItem, null), 3, null);
    }

    public final void Z1(final COUISwitch cOUISwitch) {
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.f2a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ImageNormalTabFragment.h2(this.i, cOUISwitch, compoundButton, z);
            }
        });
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
    public void fontMedium(@NotNull TextView textView) {
        super.fontMedium(textView);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void line(@NotNull T t, @NotNull Function1<? super View, Unit> function1) {
        super.line(t, function1);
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

    public final boolean m2(boolean showToast) {
        int iG2 = G2();
        if (p0().g1().getValue().getImage().b().size() < iG2) {
            return true;
        }
        if (!showToast) {
            return false;
        }
        iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(iG2)));
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        p2();
        super.onDestroyView();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        ImageNormalTabFragment imageNormalTabFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layout_template_image_content);
        if (linearLayout != null) {
            final ImageNormalTabFragment imageNormalTabFragment2 = this;
            ViewDsl.x7(imageNormalTabFragment2, linearLayout, w0h.b(15.0f), 0, w0h.b(15.0f), w0h.b(100.0f), 2, null);
            ViewDsl.B8(imageNormalTabFragment2, linearLayout, 0, w0h.b(32.0f), new Function1() { // from class: com.oplus.aiunit.vision.u2a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageNormalTabFragment.S2(this.i, view, (COUICheckedLinearLayout) obj);
                }
            }, 1, null);
            imageNormalTabFragment2.recycleView(linearLayout, new ArrayList<>(), imageNormalTabFragment2, new Function1() { // from class: com.oplus.aiunit.vision.v2a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageNormalTabFragment.b3(this.i, (COUIRecyclerView) obj);
                }
            });
            Proto.DeviceInfo deviceInfoM0 = imageNormalTabFragment2.m0();
            imageNormalTabFragment = imageNormalTabFragment2;
            if (deviceInfoM0 != null) {
                imageNormalTabFragment = imageNormalTabFragment2;
                if (tkp.a(deviceInfoM0.getDeviceMac()).Y2()) {
                    imageNormalTabFragment2.line(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.w2a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageNormalTabFragment.c3(this.i, (View) obj);
                        }
                    });
                    imageNormalTabFragment2.row(linearLayout, -1, w0h.b(64.0f), new Function1() { // from class: com.oplus.aiunit.vision.x2a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageNormalTabFragment.g3(this.i, (COUICheckedLinearLayout) obj);
                        }
                    });
                    imageNormalTabFragment = imageNormalTabFragment2;
                }
            }
        } else {
            imageNormalTabFragment = this;
        }
        if (!imageNormalTabFragment.getIsMediaEditorActive() && !imageNormalTabFragment.p0().Y0().isEmpty()) {
            imageNormalTabFragment.v3();
        }
        imageNormalTabFragment.L2();
        imageNormalTabFragment.M2();
    }

    public final void p2() {
        if (this.aiProcessingLoadingShown) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
                fragmentActivityRequireActivity = null;
            }
            BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
            if (baseActivity != null) {
                baseActivity.closeDialogLoading();
            }
            this.aiProcessingLoadingShown = false;
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q3(int imageIndex, String draftWidgetId) {
        int i;
        if (F0() || getIsMediaEditorActive()) {
            return false;
        }
        TemplateImageItem templateImageItemA = imageIndex >= 0 ? (TemplateImageItem) CollectionsKt.getOrNull(p0().g1().getValue().getImage().b(), imageIndex) : (draftWidgetId == null || StringsKt.isBlank(draftWidgetId)) ? null : x3a.a.a(draftWidgetId);
        if (templateImageItemA == null) {
            hnp.g(this.TAG, "openImageEditor: templateItem null index=" + imageIndex + " draft=" + draftWidgetId);
            return false;
        }
        TemplateTimeRenderState timeRender = p0().g1().getValue().getTimeRender();
        TemplateTimeState templateTimeStateG = timeRender.g(r1n.a(templateImageItemA, imageIndex));
        if (templateTimeStateG == null) {
            templateTimeStateG = timeRender.f();
        }
        TemplateTimeState templateTimeState = templateTimeStateG;
        qnm qnmVarC1 = p0().c1();
        this.pendingDraftWidgetId = templateImageItemA.getWidgetId();
        this.isMediaEditorActive = true;
        TemplateImageItem templateImageItemA2 = j1n.a(templateImageItemA, qnmVarC1, p0().g1().getValue().getFrame().getSelectedItem());
        Iterator<TemplateImageItem> it = p0().g1().getValue().getImage().b().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getWidgetId(), templateImageItemA.getWidgetId())) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        ((TemplateEditActivity) fragmentActivityRequireActivity).ld(templateImageItemA2.isVideoSlot(), num);
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (TemplateImageItem templateImageItem : listB) {
                if (templateImageItem.isVideoSlot() && !Intrinsics.areEqual(templateImageItem.getWidgetId(), templateImageItemA.getWidgetId()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        boolean z = i < 6;
        hnp.d(this.TAG, "openImageEditor otherVideoCount=" + i + " motionQuota=" + z + " widgetId=" + templateImageItemA.getWidgetId());
        MediaEditActivity.Companion companion = MediaEditActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        String strS0 = ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity2).pa()).S0();
        List listListOf = CollectionsKt.listOf(templateImageItemA2);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity3, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        this.mediaEditLauncher.launch(MediaEditActivity.Companion.b(companion, contextRequireContext, strS0, listListOf, 0, ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity3).pa()).s(), templateTimeState, qnmVarC1, null, null, null, null, z, 1920, null));
        return true;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> function1) {
        super.recycleView(viewGroup, list, onViewClickListener, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    public final void s2() {
        if (this.aiProcessingLoadingShown) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
            fragmentActivityRequireActivity = null;
        }
        BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
        if (baseActivity != null) {
            baseActivity.showDialogLoading(w0h.j(R$string.watch_face_video_ai_matting));
        }
        this.aiProcessingLoadingShown = true;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    public final void t2(List<TemplateVideoTrimResult> resultItems) {
        this.isMediaEditorActive = true;
        this.batchHadOverQuotaVideoFrozen = false;
        s2();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$ingestTrimmedVideoBatch$1(this, resultItems, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t3() {
        boolean z;
        if (F0()) {
            return;
        }
        List<TemplateImageItem> listB = p0().g1().getValue().getImage().b();
        if (listB.isEmpty()) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
        TemplateTimeRenderState timeRender = p0().g1().getValue().getTimeRender();
        TemplateImageManageActivity.Companion companion = TemplateImageManageActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strS0 = ((TemplateEditPresenter) ((TemplateEditActivity) fragmentActivityRequireActivity).pa()).S0();
        Set<String> setT0 = p0().T0();
        qnm qnmVarC1 = p0().c1();
        TemplateFrameItem selectedItem = p0().g1().getValue().getFrame().getSelectedItem();
        TemplateTimeState templateTimeStateF = timeRender.f();
        TimeRenderMode mode = timeRender.getMode();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ0 = q0();
        boolean z2 = false;
        if (aVarQ0 == null || !aVarQ0.getSupportsVideoDof()) {
            z = false;
        } else {
            z = false;
            z2 = true;
        }
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ02 = q0();
        this.manageLauncher.launch(companion.a(contextRequireContext, listB, strS0, setT0, qnmVarC1, selectedItem, templateTimeStateF, mode, z2, (aVarQ02 == null || !aVarQ02.getSupportsFrameSplit()) ? z : true, G2()));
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

    public final void v3() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(getParentFragmentManager().executePendingTransactions()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g(this.TAG, "executePendingTransactions skipped: " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (getIsMediaEditorActive()) {
            return;
        }
        TemplateEditViewModel templateEditViewModelP0 = p0();
        if (templateEditViewModelP0.Y0().isEmpty()) {
            Q3();
            p2();
            templateEditViewModelP0.D0();
            return;
        }
        if (!m2(false)) {
            templateEditViewModelP0.E0();
            Q3();
            p2();
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(G2())));
            return;
        }
        Uri uri = Uri.parse(templateEditViewModelP0.Y0().removeFirst());
        c4n c4nVar = c4n.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNull(uri);
        if (c4nVar.c(contextRequireContext, uri)) {
            iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
            v3();
        } else {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageNormalTabFragment$pumpQueueIfIdle$3(this, uri, null), 3, null);
        }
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

    /* renamed from: w2, reason: from getter */
    public final boolean getIsMediaEditorActive() {
        return this.isMediaEditorActive;
    }

    public final int w3() {
        return RangesKt.coerceAtLeast(G2() - (p0().g1().getValue().getImage().b().size() + p0().Y0().size()), 0);
    }

    public final void x2() {
        if (F0()) {
            return;
        }
        int iW3 = w3();
        if (iW3 <= 0) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(G2())));
            return;
        }
        c4n c4nVar = c4n.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!c4nVar.j(contextRequireContext)) {
            hnp.a(this.TAG, "systemMultiPickLauncher remaining=" + iW3);
            z2();
            return;
        }
        try {
            ActivityResultLauncher<Intent> activityResultLauncher = this.oppoGalleryLauncher;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            activityResultLauncher.launch(c4nVar.g(contextRequireContext2, iW3));
        } catch (ActivityNotFoundException unused) {
            iin.e(getString(R$string.watch_face_video_save_fail));
            z2();
        }
    }

    public final void z2() {
        this.systemMultiPickLauncher.launch(c4n.a.a());
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
