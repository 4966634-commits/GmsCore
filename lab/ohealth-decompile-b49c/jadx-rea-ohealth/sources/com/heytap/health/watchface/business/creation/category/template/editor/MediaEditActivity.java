package com.heytap.health.watchface.business.creation.category.template.editor;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity;
import com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaCutoutOptionsPanelFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.panel.MediaStrokeOptionsPanelFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.LoadingDialogState;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.blo;
import com.oplus.aiunit.vision.gob;
import com.oplus.aiunit.vision.hob;
import com.oplus.aiunit.vision.iob;
import com.oplus.aiunit.vision.lob;
import com.oplus.aiunit.vision.nob;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0001^B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u0013\u0010 \u001a\u00020\u0005*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J#\u0010'\u001a\u00020\u00052\n\b\u0001\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020\u00162\n\b\u0001\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010-J\u0019\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0014¢\u0006\u0004\b3\u0010\u0004J\u0019\u00106\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010N\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010IR\u0016\u0010P\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010IR\u0018\u0010S\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "<init>", "()V", "", "Sa", "Za", "ab", "kb", "", "supportsCutout", "lb", "(Ljava/lang/Boolean;)V", "mb", "Ya", "cb", "db", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "La", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)V", "", "tag", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "factory", "jb", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "eb", "hb", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "Ka", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "Na", "Pa", "", "messageRes", "percent", "gb", "(Ljava/lang/Integer;I)V", "Qa", "(Ljava/lang/Integer;I)Ljava/lang/String;", "Oa", "isFullScreen", "()Z", "isNavigationBarColorTransparent", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onBackPressed", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "Ra", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Landroid/view/View;", "k", "Landroid/view/View;", "actionChangeRoot", "Landroid/widget/TextView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/TextView;", "tvDof", CmcdData.OBJECT_TYPE_MANIFEST, "tvCutout", "n", "tvStroke", "o", "tvMotion", TtmlNode.TAG_P, "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "currentEditKind", "q", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "cutoutOptionsSheet", "r", "strokeOptionsSheet", "Landroidx/appcompat/app/AlertDialog;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/appcompat/app/AlertDialog;", "progressLoadingDialog", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n+ 5 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 6 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 7 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n70#2,11:528\n256#3,2:539\n256#3,2:550\n256#3,2:552\n256#3,2:554\n47#4,2:541\n47#4,2:543\n56#5:545\n59#5:549\n49#5:556\n51#5:560\n49#5:561\n51#5:565\n49#5:566\n51#5:570\n49#5:571\n51#5:575\n49#5:576\n51#5:580\n56#5:581\n59#5:585\n49#5:586\n51#5:590\n49#5:591\n51#5:595\n49#5:596\n51#5:600\n46#6:546\n51#6:548\n46#6:557\n51#6:559\n46#6:562\n51#6:564\n46#6:567\n51#6:569\n46#6:572\n51#6:574\n46#6:577\n51#6:579\n46#6:582\n51#6:584\n46#6:587\n51#6:589\n46#6:592\n51#6:594\n46#6:597\n51#6:599\n105#7:547\n105#7:558\n105#7:563\n105#7:568\n105#7:573\n105#7:578\n105#7:583\n105#7:588\n105#7:593\n105#7:598\n1#8:601\n*S KotlinDebug\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n58#1:528,11\n135#1:539,2\n191#1:550,2\n197#1:552,2\n211#1:554,2\n143#1:541,2\n145#1:543,2\n156#1:545\n156#1:549\n215#1:556\n215#1:560\n220#1:561\n220#1:565\n224#1:566\n224#1:570\n229#1:571\n229#1:575\n231#1:576\n231#1:580\n233#1:581\n233#1:585\n235#1:586\n235#1:590\n274#1:591\n274#1:595\n284#1:596\n284#1:600\n156#1:546\n156#1:548\n215#1:557\n215#1:559\n220#1:562\n220#1:564\n224#1:567\n224#1:569\n229#1:572\n229#1:574\n231#1:577\n231#1:579\n233#1:582\n233#1:584\n235#1:587\n235#1:589\n274#1:592\n274#1:594\n284#1:597\n284#1:599\n156#1:547\n215#1:558\n220#1:563\n224#1:568\n229#1:573\n231#1:578\n233#1:583\n235#1:588\n274#1:593\n284#1:598\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaEditActivity extends BaseActivity implements ViewDsl {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int u = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIToolbar toolbar;

    /* renamed from: k, reason: from kotlin metadata */
    public View actionChangeRoot;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView tvDof;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView tvCutout;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView tvStroke;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView tvMotion;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public MediaEditKind currentEditKind;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment cutoutOptionsSheet;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment strokeOptionsSheet;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public AlertDialog progressLoadingDialog;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u009d\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0014\u0010(\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010\u001e¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "saveDir", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItems", "", "editIndex", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "Lcom/oplus/aiunit/vision/qnm;", "template", "Landroid/graphics/Bitmap;", "timeBitmap", "textBitmap", "topBitmaps", "backgroundBitmap", "", "motionEnabled", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;ILcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/qnm;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/util/List;Landroid/graphics/Bitmap;Z)Landroid/content/Intent;", "TAG", "Ljava/lang/String;", "TAG_CUTOUT_PANEL", "TAG_STROKE_PANEL", "EXTRA_SAVE_DIR", "EXTRA_TEMPLATE_ITEMS", "EXTRA_EDIT_INDEX", "EXTRA_RESULT_TEMPLATE_ITEM", "EXTRA_RESULT_TEMPLATE_ITEMS", "EXTRA_TIME_STATE", "EXTRA_MOTION_ENABLED", "EXTRA_OVERLAY_BINDER", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n1#2:528\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent b(Companion companion, Context context, String str, List list, int i, Proto.DeviceInfo deviceInfo, TemplateTimeState templateTimeState, qnm qnmVar, Bitmap bitmap, Bitmap bitmap2, List list2, Bitmap bitmap3, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            if ((i2 & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((i2 & 8) != 0) {
                i = 0;
            }
            if ((i2 & 16) != 0) {
                deviceInfo = null;
            }
            if ((i2 & 32) != 0) {
                templateTimeState = null;
            }
            if ((i2 & 64) != 0) {
                qnmVar = null;
            }
            if ((i2 & 128) != 0) {
                bitmap = null;
            }
            if ((i2 & 256) != 0) {
                bitmap2 = null;
            }
            if ((i2 & 512) != 0) {
                list2 = CollectionsKt.emptyList();
            }
            if ((i2 & 1024) != 0) {
                bitmap3 = null;
            }
            if ((i2 & 2048) != 0) {
                z = true;
            }
            return companion.a(context, str, list, i, deviceInfo, templateTimeState, qnmVar, bitmap, bitmap2, list2, bitmap3, z);
        }

        @NotNull
        public final Intent a(@NotNull Context context, @Nullable String saveDir, @NotNull List<TemplateImageItem> templateItems, int editIndex, @Nullable Proto.DeviceInfo deviceInfo, @Nullable TemplateTimeState timeState, @Nullable qnm template, @Nullable Bitmap timeBitmap, @Nullable Bitmap textBitmap, @NotNull List<Bitmap> topBitmaps, @Nullable Bitmap backgroundBitmap, boolean motionEnabled) {
            String widgetId;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(templateItems, "templateItems");
            Intrinsics.checkNotNullParameter(topBitmaps, "topBitmaps");
            Intent intent = new Intent(context, (Class<?>) MediaEditActivity.class);
            int iCoerceIn = RangesKt.coerceIn(editIndex, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(templateItems), 0));
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(templateItems, iCoerceIn);
            String str = null;
            if (templateImageItem != null && (widgetId = templateImageItem.getWidgetId()) != null && !StringsKt.isBlank(widgetId)) {
                str = widgetId;
            }
            if (template != null && str != null) {
                lob.a.b(str, template);
            }
            if (saveDir != null) {
                intent.putExtra("extra_save_dir", saveDir);
            }
            List<TemplateImageItem> list = templateItems;
            if (!list.isEmpty()) {
                intent.putParcelableArrayListExtra("extra_template_items", new ArrayList<>(list));
                intent.putExtra("extra_edit_index", iCoerceIn);
            }
            if (deviceInfo != null) {
                intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
            }
            if (timeState != null) {
                intent.putExtra("extra_time_state", timeState);
            }
            intent.putExtra("extra_motion_enabled", motionEnabled);
            if (timeBitmap == null && textBitmap == null && topBitmaps.isEmpty() && backgroundBitmap == null) {
                return intent;
            }
            iob iobVar = new iob();
            iobVar.h(timeBitmap);
            iobVar.g(textBitmap);
            iobVar.i(topBitmaps);
            iobVar.f(backgroundBitmap);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putBinder("extra_overlay_binder", iobVar);
            intent.putExtras(extras);
            return intent;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,71:1\n143#2:72\n*E\n"})
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            MediaEditActivity.this.Ra().J0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,71:1\n145#2:72\n*E\n"})
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            MediaEditActivity.this.Ra().R0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements FlowCollector {
        public d() {
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            TextView textView = MediaEditActivity.this.tvDof;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDof");
                textView = null;
            }
            textView.setSelected(z);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements FlowCollector {
        public e() {
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            TextView textView = MediaEditActivity.this.tvCutout;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCutout");
                textView = null;
            }
            textView.setSelected(z);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements FlowCollector {
        public f() {
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            TextView textView = MediaEditActivity.this.tvStroke;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStroke");
                textView = null;
            }
            textView.setSelected(z);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$15\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,527:1\n256#2,2:528\n*S KotlinDebug\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$15\n*L\n248#1:528,2\n*E\n"})
    public static final class g<T> implements FlowCollector {
        public g() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
            TemplateSlotMediaType mediaType;
            MediaEditActivity mediaEditActivity = MediaEditActivity.this;
            mediaEditActivity.lb(mediaEditActivity.Ra().D0().getValue().getSupportsCutout());
            MediaEditActivity.this.mb();
            TextView textView = null;
            if (templateImageItem == null || !templateImageItem.isCoop()) {
                TemplateImageItem templateImageItemU0 = MediaEditActivity.this.Ra().getOriginItem();
                boolean z = (templateImageItemU0 == null || (mediaType = templateImageItemU0.getMediaType()) == null || !mediaType.isVideoLike() || templateImageItemU0.isMulti() || templateImageItemU0.isLinkage()) ? false : true;
                TextView textView2 = MediaEditActivity.this.tvMotion;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
                    textView2 = null;
                }
                textView2.setVisibility(z ? 0 : 8);
                if (z) {
                    TemplateSlotMediaType mediaType2 = templateImageItemU0.getMediaType();
                    TemplateSlotMediaType templateSlotMediaType = TemplateSlotMediaType.LIVEPHOTO;
                    int i = mediaType2 == templateSlotMediaType ? R$drawable.watch_face_icon_live_photo : R$drawable.watch_face_icon_video;
                    TextView textView3 = MediaEditActivity.this.tvMotion;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
                        textView3 = null;
                    }
                    textView3.setCompoundDrawablesWithIntrinsicBounds(0, i, 0, 0);
                    int i2 = templateImageItemU0.getMediaType() == templateSlotMediaType ? R$string.watch_face_img_edit_motion_livephoto : R$string.watch_face_img_edit_motion_video;
                    TextView textView4 = MediaEditActivity.this.tvMotion;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
                        textView4 = null;
                    }
                    textView4.setText(i2);
                    yr6 yr6Var = yr6.a;
                    boolean z2 = templateImageItemU0.getMediaType() == templateSlotMediaType;
                    yr6Var.d("MediaEditActivity", "tvMotion livePhoto=" + z2 + " text=" + MediaEditActivity.this.getString(i2));
                    TextView textView5 = MediaEditActivity.this.tvMotion;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
                    } else {
                        textView = textView5;
                    }
                    textView.setSelected(templateImageItemU0.getMotionEnabled() && MediaEditActivity.this.Ra().getMotionEnabled());
                }
            } else {
                TextView textView6 = MediaEditActivity.this.tvDof;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDof");
                    textView6 = null;
                }
                textView6.setText(R$string.watch_face_img_move_top);
                TextView textView7 = MediaEditActivity.this.tvDof;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDof");
                } else {
                    textView = textView7;
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(0, R$drawable.watch_face_icon_move_top, 0, 0);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,527:1\n256#2,2:528\n*S KotlinDebug\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$2\n*L\n217#1:528,2\n*E\n"})
    public static final class h<T> implements FlowCollector {
        public h() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
            TextView textView = MediaEditActivity.this.tvDof;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDof");
                textView = null;
            }
            textView.setVisibility(bool != null ? 0 : 8);
            TextView textView3 = MediaEditActivity.this.tvDof;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDof");
            } else {
                textView2 = textView3;
            }
            textView2.setEnabled(Intrinsics.areEqual(bool, Boxing.boxBoolean(true)));
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements FlowCollector {
        public i() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
            MediaEditActivity.this.lb(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$6\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,527:1\n256#2,2:528\n*S KotlinDebug\n*F\n+ 1 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity$observeActionBar$6\n*L\n226#1:528,2\n*E\n"})
    public static final class j<T> implements FlowCollector {
        public j() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
            TextView textView = MediaEditActivity.this.tvStroke;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStroke");
                textView = null;
            }
            textView.setVisibility(bool != null ? 0 : 8);
            TextView textView3 = MediaEditActivity.this.tvStroke;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStroke");
            } else {
                textView2 = textView3;
            }
            textView2.setEnabled(Intrinsics.areEqual(bool, Boxing.boxBoolean(true)));
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements FlowCollector {
        public k() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Pair<Boolean, Boolean> pair, Continuation<? super Unit> continuation) {
            MediaEditActivity.this.mb();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T> implements FlowCollector {
        public l() {
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(MediaEditKind mediaEditKind, Continuation<? super Unit> continuation) {
            MediaEditActivity.this.La(mediaEditKind);
            MediaEditActivity.this.kb();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T> implements FlowCollector {
        public m() {
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            yr6.a.d("MediaEditActivity", "observePanels cutoutPanelVisible=" + z);
            if (z) {
                MediaEditActivity.this.eb();
            } else {
                MediaEditActivity.this.Na();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n<T> implements FlowCollector {
        public n() {
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            yr6.a.d("MediaEditActivity", "observePanels strokePanelVisible=" + z);
            if (z) {
                MediaEditActivity.this.hb();
            } else {
                MediaEditActivity.this.Pa();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public o(Function1 function) {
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

    public MediaEditActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(MediaEditViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final Fragment Ma(MediaEditKind mediaEditKind) {
        return gob.a.a(mediaEditKind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Na() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.cutoutOptionsSheet;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismissAllowingStateLoss();
        }
        this.cutoutOptionsSheet = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Pa() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.strokeOptionsSheet;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismissAllowingStateLoss();
        }
        this.strokeOptionsSheet = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaEditViewModel Ra() {
        return (MediaEditViewModel) this.viewModel.getValue();
    }

    private final void Sa() {
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.toolbar = cOUIToolbar;
        TextView textView = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        setSupportActionBar(cOUIToolbar);
        COUIToolbar cOUIToolbar2 = this.toolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setIsTitleCenterStyle(true);
        setTitle(R$string.watch_face_img_edit_title);
        COUIToolbar cOUIToolbar3 = this.toolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.xnb
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return MediaEditActivity.Ta(this.a, menuItem);
            }
        });
        COUIToolbar cOUIToolbar4 = this.toolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar4 = null;
        }
        cOUIToolbar4.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ynb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaEditActivity.Ua(this.i, view);
            }
        });
        View viewFindViewById2 = findViewById(R$id.action_change_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.actionChangeRoot = viewFindViewById2;
        if (viewFindViewById2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionChangeRoot");
            viewFindViewById2 = null;
        }
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = findViewById(R$id.action_dof);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvDof = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.action_cutout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvCutout = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.action_stroke);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvStroke = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.action_motion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvMotion = (TextView) viewFindViewById6;
        ((TextView) findViewById(R$id.action_change)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.znb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaEditActivity.Va(this.i, view);
            }
        });
        TextView textView2 = this.tvDof;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDof");
            textView2 = null;
        }
        blo.a(textView2, new b());
        TextView textView3 = this.tvCutout;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCutout");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaEditActivity.Wa(this.i, view);
            }
        });
        TextView textView4 = this.tvStroke;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStroke");
            textView4 = null;
        }
        blo.a(textView4, new c());
        TextView textView5 = this.tvMotion;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
        } else {
            textView = textView5;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaEditActivity.Xa(this.i, view);
            }
        });
    }

    public static final boolean Ta(MediaEditActivity mediaEditActivity, MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_cancel) {
            mediaEditActivity.Ra().G0();
            return true;
        }
        mediaEditActivity.Ra().L0();
        return true;
    }

    public static final void Ua(MediaEditActivity mediaEditActivity, View view) {
        mediaEditActivity.Ra().G0();
    }

    public static final void Va(MediaEditActivity mediaEditActivity, View view) {
        mediaEditActivity.Ra().P0();
    }

    public static final void Wa(MediaEditActivity mediaEditActivity, View view) {
        mediaEditActivity.Ra().H0();
    }

    public static final void Xa(MediaEditActivity mediaEditActivity, View view) {
        MediaEditViewModel mediaEditViewModelRa = mediaEditActivity.Ra();
        TextView textView = mediaEditActivity.tvMotion;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMotion");
            textView = null;
        }
        mediaEditViewModelRa.O0(!textView.isSelected());
    }

    public static final Unit bb(MediaEditActivity mediaEditActivity, LoadingDialogState loadingDialogState) {
        String string;
        mediaEditActivity.kb();
        if (!loadingDialogState.getIsShowing()) {
            mediaEditActivity.Oa();
            mediaEditActivity.closeDialogLoading();
        } else if (loadingDialogState.getProgress() != null) {
            mediaEditActivity.gb(loadingDialogState.getMessageRes(), loadingDialogState.getProgress().intValue());
        } else {
            mediaEditActivity.Oa();
            Integer messageRes = loadingDialogState.getMessageRes();
            if (messageRes == null || (string = mediaEditActivity.getString(messageRes.intValue())) == null) {
                string = mediaEditActivity.getString(R$string.watch_face_video_ai_matting);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            mediaEditActivity.showDialogLoading(string);
        }
        return Unit.INSTANCE;
    }

    public static final void fb(MediaEditActivity mediaEditActivity) {
        mediaEditActivity.cutoutOptionsSheet = null;
        mediaEditActivity.Ra().g0();
    }

    public static final void ib(MediaEditActivity mediaEditActivity) {
        mediaEditActivity.strokeOptionsSheet = null;
        mediaEditActivity.Ra().h0();
    }

    public final void Ka(COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment) {
        cOUIBottomSheetDialogFragment.setSupportExitBlockingAnimation(true);
        cOUIBottomSheetDialogFragment.setIsHandlePanel(false);
        cOUIBottomSheetDialogFragment.setIsShowInMaxHeight(false);
        cOUIBottomSheetDialogFragment.setSkipCollapsed(false);
        cOUIBottomSheetDialogFragment.setPeekHeight(w0h.b(114.0f));
    }

    public final void La(final MediaEditKind kind) {
        yr6.a.d("MediaEditActivity", "observePanels bindEditContainer=" + kind);
        if (kind == this.currentEditKind) {
            return;
        }
        jb(gob.a.b(kind), new Function0() { // from class: com.oplus.aiunit.vision.wnb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaEditActivity.Ma(kind);
            }
        });
        this.currentEditKind = kind;
    }

    public final void Oa() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.progressLoadingDialog;
        if (alertDialog2 != null && alertDialog2.isShowing() && (alertDialog = this.progressLoadingDialog) != null) {
            alertDialog.dismiss();
        }
        this.progressLoadingDialog = null;
    }

    public final String Qa(@StringRes Integer messageRes, int percent) {
        int i2;
        int i3 = R$string.watch_face_video_cover_detecting;
        if (messageRes != null && messageRes.intValue() == i3) {
            i2 = R$string.watch_face_video_cover_detecting_progress;
        } else {
            int i4 = R$string.watch_face_video_stroke_processing;
            if (messageRes != null && messageRes.intValue() == i4) {
                i2 = R$string.watch_face_video_stroke_processing_progress;
            } else {
                i2 = (messageRes != null && messageRes.intValue() == R$string.watch_face_video_ai_matting) ? R$string.watch_face_video_stroke_processing_progress : R$string.watch_face_video_stroke_processing_progress;
            }
        }
        String string = getString(i2, Integer.valueOf(percent));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void Ya() {
        final StateFlow<MediaEditUiState> stateFlowD0 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n215#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$1$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean supportsDof = ((MediaEditUiState) obj).getSupportsDof();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(supportsDof, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD0.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new h());
        final StateFlow<MediaEditUiState> stateFlowD02 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$2

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n220#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$2$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean supportsCutout = ((MediaEditUiState) obj).getSupportsCutout();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(supportsCutout, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD02.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new i());
        final StateFlow<MediaEditUiState> stateFlowD03 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$3

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n224#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$3$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean supportsStroke = ((MediaEditUiState) obj).getSupportsStroke();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(supportsStroke, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD03.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new j());
        final StateFlow<MediaEditUiState> stateFlowD04 = Ra().D0();
        observe(new Flow<Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$4

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n229#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$4$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$4$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        MediaEditUiState mediaEditUiState = (MediaEditUiState) obj;
                        Pair pair = TuplesKt.to(mediaEditUiState.getSupportsImageMatting(), mediaEditUiState.getSupportsVideoMatting());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends Boolean, ? extends Boolean>> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD04.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new k());
        final StateFlow<MediaEditUiState> stateFlowD05 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$5

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n231#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$5$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$5$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$5$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        MediaEditUiState mediaEditUiState = (MediaEditUiState) obj;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(mediaEditUiState.getDofState() && mediaEditUiState.getDofUserPrefer());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD05.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new d());
        final StateFlow<TemplateImageItem> stateFlowB0 = Ra().B0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$mapNotNull$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n57#2:50\n58#2:52\n233#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$mapNotNull$1$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                        Boolean boolBoxBoolean = templateImageItem != null ? Boxing.boxBoolean(templateImageItem.getCutoutEnabled()) : null;
                        if (boolBoxBoolean != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(boolBoxBoolean);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowB0.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new e());
        final StateFlow<MediaEditUiState> stateFlowD06 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$6

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n235#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$6$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$6$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeActionBar$$inlined$map$6$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(nob.a((MediaEditUiState) obj));
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD06.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new f());
        observe(Ra().B0(), new g());
    }

    public final void Za() {
        final StateFlow<TemplateImageItem> stateFlowB0 = Ra().B0();
        observe(new Flow<MediaEditKind>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeEditContainer$$inlined$mapNotNull$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n57#2:50\n58#2:52\n156#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeEditContainer$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeEditContainer$$inlined$mapNotNull$1$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observeEditContainer$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                        MediaEditKind mediaEditKindA = templateImageItem != null ? hob.a(templateImageItem) : null;
                        if (mediaEditKindA != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(mediaEditKindA);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(mediaEditKindA, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super MediaEditKind> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowB0.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new l());
    }

    public final void ab() {
        Ra().s0().observe(this, new o(new Function1() { // from class: com.oplus.aiunit.vision.cob
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaEditActivity.bb(this.i, (LoadingDialogState) obj);
            }
        }));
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
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i2, int i3, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i2, i3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    public final void cb() {
        final StateFlow<MediaEditUiState> stateFlowD0 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n274#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$1$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((MediaEditUiState) obj).getCutoutPanelVisible());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD0.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new m());
        final StateFlow<MediaEditUiState> stateFlowD02 = Ra().D0();
        observe(new Flow<Boolean>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$2

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditActivity\n*L\n1#1,49:1\n50#2:50\n284#3:51\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$2$2", f = "MediaEditActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditActivity$observePanels$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.i = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.i;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((MediaEditUiState) obj).getStrokePanelVisible());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowD02.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new n());
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i2, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i2, int i3, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i2, i3, function1);
    }

    public final void db() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MediaEditActivity$observeUiEffect$1(this, null), 3, null);
    }

    public final void eb() {
        Pa();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("MediaCutoutOptionsPanel");
        if (fragmentFindFragmentByTag != null) {
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.cutoutOptionsSheet;
            if (cOUIBottomSheetDialogFragment == null) {
                cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
            }
            if (cOUIBottomSheetDialogFragment != null) {
                this.cutoutOptionsSheet = cOUIBottomSheetDialogFragment;
                Dialog dialog = cOUIBottomSheetDialogFragment.getDialog();
                COUIBottomSheetDialog cOUIBottomSheetDialog = dialog instanceof COUIBottomSheetDialog ? (COUIBottomSheetDialog) dialog : null;
                if (cOUIBottomSheetDialog != null) {
                    cOUIBottomSheetDialog.show();
                    return;
                }
                return;
            }
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        Ka(cOUIBottomSheetDialogFragment2);
        setFinishOnTouchOutside(false);
        cOUIBottomSheetDialogFragment2.setMainPanelFragment(MediaCutoutOptionsPanelFragment.INSTANCE.a());
        cOUIBottomSheetDialogFragment2.setOnDismissListener(new COUIBottomSheetDialogFragment.OnDismissListener() { // from class: com.oplus.aiunit.vision.dob
            @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment.OnDismissListener
            public final void onDismiss() {
                MediaEditActivity.fb(this.a);
            }
        });
        this.cutoutOptionsSheet = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.show(getSupportFragmentManager(), "MediaCutoutOptionsPanel");
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i2, int i3, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i2, i3, function1);
    }

    public final void gb(@StringRes Integer messageRes, int percent) {
        View decorView;
        TextView textView;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        closeDialogLoading();
        String strQa = Qa(messageRes, percent);
        AlertDialog alertDialog = this.progressLoadingDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            this.progressLoadingDialog = af2.a.c(this, strQa);
            return;
        }
        Window window = alertDialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null || (textView = (TextView) decorView.findViewById(com.support.dialog.R$id.progress_tips)) == null) {
            return;
        }
        textView.setText(strQa);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        Na();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("MediaStrokeOptionsPanel");
        if (fragmentFindFragmentByTag != null) {
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.strokeOptionsSheet;
            if (cOUIBottomSheetDialogFragment == null) {
                cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
            }
            if (cOUIBottomSheetDialogFragment != null) {
                this.strokeOptionsSheet = cOUIBottomSheetDialogFragment;
                Dialog dialog = cOUIBottomSheetDialogFragment.getDialog();
                COUIBottomSheetDialog cOUIBottomSheetDialog = dialog instanceof COUIBottomSheetDialog ? (COUIBottomSheetDialog) dialog : null;
                if (cOUIBottomSheetDialog != null) {
                    cOUIBottomSheetDialog.show();
                    return;
                }
                return;
            }
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        Ka(cOUIBottomSheetDialogFragment2);
        cOUIBottomSheetDialogFragment2.setMainPanelFragment(MediaStrokeOptionsPanelFragment.INSTANCE.c());
        cOUIBottomSheetDialogFragment2.setOnDismissListener(new COUIBottomSheetDialogFragment.OnDismissListener() { // from class: com.oplus.aiunit.vision.eob
            @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment.OnDismissListener
            public final void onDismiss() {
                MediaEditActivity.ib(this.a);
            }
        });
        this.strokeOptionsSheet = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.show(getSupportFragmentManager(), "MediaStrokeOptionsPanel");
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    public final void jb(String tag, Function0<? extends Fragment> factory) {
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out).replace(R$id.edit_container, factory.invoke(), tag).commitAllowingStateLoss();
    }

    public final void kb() {
        View view = this.actionChangeRoot;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionChangeRoot");
            view = null;
        }
        view.setVisibility(Ra().B0().getValue() != null ? 0 : 8);
    }

    public final void lb(Boolean supportsCutout) {
        TemplateImageItem value = Ra().B0().getValue();
        boolean z = value != null && value.isCoop();
        TextView textView = this.tvCutout;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCutout");
            textView = null;
        }
        textView.setVisibility(!z && supportsCutout != null ? 0 : 8);
        TextView textView3 = this.tvCutout;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCutout");
        } else {
            textView2 = textView3;
        }
        textView2.setEnabled(!z && Intrinsics.areEqual(supportsCutout, Boolean.TRUE));
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i2, int i3, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i2, i3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i2, int i3, float f2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i2, i3, f2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i2, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i2, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mb() {
        boolean z;
        MediaEditUiState value = Ra().D0().getValue();
        TemplateImageItem value2 = Ra().B0().getValue();
        if (value2 != null) {
            if (value2.isCoop()) {
                Boolean supportsImageMatting = value.getSupportsImageMatting();
                Boolean bool = Boolean.FALSE;
                z = Intrinsics.areEqual(supportsImageMatting, bool) && Intrinsics.areEqual(value.getSupportsVideoMatting(), bool);
            }
        }
        View viewFindViewById = findViewById(R$id.action_change);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(z ? 8 : 0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T> void observe(@NotNull Flow<? extends T> flow, @NotNull FlowCollector<? super T> flowCollector) {
        super.observe(flow, flowCollector);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Ra().G0();
        super.onBackPressed();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(ViewCompat.MEASURED_STATE_MASK);
        getWindow().setNavigationBarContrastEnforced(false);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        windowInsetsControllerCompat.setAppearanceLightStatusBars(false);
        windowInsetsControllerCompat.setAppearanceLightNavigationBars(false);
        setContentView(R$layout.watch_face_activity_media_edit);
        Sa();
        MediaEditViewModel mediaEditViewModelRa = Ra();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        mediaEditViewModelRa.e0(intent);
        Za();
        Ya();
        ab();
        cb();
        db();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_hand_paint, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Na();
        Pa();
        Oa();
        closeDialogLoading();
        super.onDestroy();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i2, int i3) {
        super.pading(t, i2, i3);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f2) {
        super.preferenceSummaryStyle(textView, f2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f2) {
        super.preferenceTitleStyle(textView, f2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i2, int i3, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i2, i3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i2, int i3, int i4, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i2, i3, i4, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i2, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i2, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i2, int i3, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i2, i3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i2, int i3, int i4, int i5) {
        super.pading(t, i2, i3, i4, i5);
    }
}
