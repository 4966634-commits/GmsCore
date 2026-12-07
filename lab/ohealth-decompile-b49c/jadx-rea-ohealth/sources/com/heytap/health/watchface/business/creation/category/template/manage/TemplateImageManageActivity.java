package com.heytap.health.watchface.business.creation.category.template.manage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity;
import com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageAdapter;
import com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleMatcher;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import com.oplus.aiunit.vision.MatchedTimeStyleItem;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.SmartTimeStyleMatchResult;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateVideoTrimJob;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.c4n;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip9;
import com.oplus.aiunit.vision.j1n;
import com.oplus.aiunit.vision.kum;
import com.oplus.aiunit.vision.lum;
import com.oplus.aiunit.vision.mum;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w53;
import com.oplus.aiunit.vision.x3a;
import com.oplus.aiunit.vision.zzm;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ¦\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0002§\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020'H\u0082@¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000&H\u0002¢\u0006\u0004\b2\u0010*J&\u00107\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030&2\u0006\u00106\u001a\u000205H\u0082@¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010\u0005J\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020'H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010\u0005J \u0010A\u001a\u00020\u000b2\u0006\u0010?\u001a\u0002032\u0006\u0010@\u001a\u000205H\u0082@¢\u0006\u0004\bA\u0010BJ\u001a\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010?\u001a\u000203H\u0082@¢\u0006\u0004\bD\u0010EJ\u001b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bI\u0010JJ+\u0010N\u001a\u0004\u0018\u0001032\u0006\u0010@\u001a\u0002052\u0006\u0010\u0017\u001a\u00020K2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000bH\u0002¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bQ\u0010\u0005J\u000f\u0010R\u001a\u00020\u000bH\u0002¢\u0006\u0004\bR\u0010\u0005J\u000f\u0010S\u001a\u00020\u000bH\u0002¢\u0006\u0004\bS\u0010\u0005J\u000f\u0010T\u001a\u00020\u000bH\u0002¢\u0006\u0004\bT\u0010\u0005J\u0017\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u0012H\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u000bH\u0002¢\u0006\u0004\bX\u0010\u0005J\u0017\u0010Z\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020#H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\\\u0010\u0005R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010fR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010x\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010wR\u0016\u0010}\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010|R\u0019\u0010\u0082\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u0002050\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0088\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0081\u0001R\u0019\u0010\u008a\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0081\u0001R\u0018\u0010\u008c\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010|R\u0018\u0010\u008e\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010|R\u0018\u0010\u0090\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010|R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0085\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001f\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001f\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u009e\u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u009e\u0001R\u001f\u0010¥\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u009e\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity;", "Lcom/heytap/health/watch/watchface/base/BaseDeviceInfoActivity;", "", "Lcom/oplus/aiunit/vision/lum;", "<init>", "()V", "Landroid/view/View;", "oa", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "", "ta", "(Landroid/os/Bundle;)V", "tb", "()Lcom/oplus/aiunit/vision/lum;", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "onDestroy", "sb", "fb", "qb", "ub", "Eb", "zb", "Ab", "", "Kb", "()I", "", "Landroid/net/Uri;", "uris", "Fb", "(Ljava/util/List;)V", "Mb", "Jb", "firstUri", "Bb", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "resultItems", "pb", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "videoItems", "", "scopedRoot", "ib", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Qb", "uri", "eb", "(Landroid/net/Uri;)V", "jb", "hb", "draft", "widgetId", "cb", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/umh;", "Nb", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "state", "Landroid/graphics/RectF;", "Lb", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/RectF;", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "Lcom/oplus/aiunit/vision/itm;", TypedValues.AttributesType.S_FRAME, "Pb", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;Lcom/oplus/aiunit/vision/itm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "gb", "Ub", "kb", "mb", "Sb", "isDeleteMode", "Vb", "(Z)V", "Gb", "contentCount", "Tb", "(I)V", "ob", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "n", "Landroid/view/View;", "emptyContainer", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "emptyTitleView", TtmlNode.TAG_P, "emptyDescView", "Lcom/coui/appcompat/button/COUIButton;", "q", "Lcom/coui/appcompat/button/COUIButton;", "deleteButton", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "r", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "normalToolbar", "Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter;", "adapter", "t", "Landroid/view/MenuItem;", "deleteMenuItem", "u", "selectAllMenuItem", "v", "Z", "modified", "w", "deleteMode", "x", "I", "maxImageCount", "Ljava/util/ArrayDeque;", "y", "Ljava/util/ArrayDeque;", "pendingUris", "z", "batchImportTotal", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "batchImportIndex", "B", "isMediaEditorActive", "C", "aiProcessingLoadingShown", "D", "batchHadOverQuotaVideoFrozen", ExifInterface.LONGITUDE_EAST, "Ljava/lang/String;", "pendingDraftWidgetId", "Lcom/oplus/aiunit/vision/b4n;", UserInfo.SEX_FEMALE, "pendingTrimJobs", "Landroidx/recyclerview/widget/ItemTouchHelper;", "G", "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemTouchHelper", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "H", "Landroidx/activity/result/ActivityResultLauncher;", "systemMultiPickLauncher", "Landroid/content/Intent;", "oppoGalleryLauncher", "L", "mediaEditLauncher", "M", "trimVideoLauncher", "Q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageManageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageManageActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1188:1\n774#2:1189\n865#2,2:1190\n1869#2:1192\n1870#2:1194\n1563#2:1195\n1634#2,3:1196\n774#2:1199\n865#2,2:1200\n1617#2,9:1202\n1869#2:1211\n1870#2:1213\n1626#2:1214\n774#2:1215\n865#2,2:1216\n1878#2,2:1218\n295#2,2:1220\n1880#2:1222\n1761#2,3:1223\n1788#2,4:1226\n1#3:1193\n1#3:1212\n*S KotlinDebug\n*F\n+ 1 TemplateImageManageActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity\n*L\n338#1:1189\n338#1:1190,2\n347#1:1192\n347#1:1194\n361#1:1195\n361#1:1196,3\n362#1:1199\n362#1:1200,2\n438#1:1202,9\n438#1:1211\n438#1:1213\n438#1:1214\n678#1:1215\n678#1:1216,2\n691#1:1218,2\n695#1:1220,2\n691#1:1222\n720#1:1223,3\n866#1:1226,4\n438#1:1212\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateImageManageActivity extends BaseDeviceInfoActivity<Object, lum> implements ip9 {

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int R = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int batchImportIndex;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isMediaEditorActive;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean aiProcessingLoadingShown;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean batchHadOverQuotaVideoFrozen;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public String pendingDraftWidgetId;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ItemTouchHelper itemTouchHelper;

    /* renamed from: m, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: n, reason: from kotlin metadata */
    public View emptyContainer;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView emptyTitleView;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView emptyDescView;

    /* renamed from: q, reason: from kotlin metadata */
    public COUIButton deleteButton;

    /* renamed from: r, reason: from kotlin metadata */
    public COUIToolbar normalToolbar;

    /* renamed from: s, reason: from kotlin metadata */
    public TemplateImageManageAdapter adapter;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public MenuItem deleteMenuItem;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public MenuItem selectAllMenuItem;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean modified;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean deleteMode;

    /* renamed from: z, reason: from kotlin metadata */
    public int batchImportTotal;

    /* renamed from: x, reason: from kotlin metadata */
    public int maxImageCount = 10;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<String> pendingUris = new ArrayDeque<>();

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<TemplateVideoTrimJob> pendingTrimJobs = new ArrayDeque<>();

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> systemMultiPickLauncher = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(10), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ytm
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            TemplateImageManageActivity.Ob(this.a, (List) obj);
        }
    });

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> oppoGalleryLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ztm
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            TemplateImageManageActivity.Ib(this.a, (ActivityResult) obj);
        }
    });

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mediaEditLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.aum
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            TemplateImageManageActivity.Cb(this.a, (ActivityResult) obj);
        }
    });

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> trimVideoLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.bum
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            TemplateImageManageActivity.Rb(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J}\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "", "scopedRoot", "", "allocatedWidgetIds", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "timeRenderMode", "", "supportsVideoDof", "supportsFrameSplit", "", "maxImageCount", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;ZZI)Landroid/content/Intent;", "EXTRA_RESULT_MODIFIED", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull List<TemplateImageItem> imageItems, @Nullable String scopedRoot, @NotNull Set<String> allocatedWidgetIds, @Nullable qnm template, @Nullable TemplateFrameItem frameItem, @Nullable TemplateTimeState timeState, @NotNull TimeRenderMode timeRenderMode, boolean supportsVideoDof, boolean supportsFrameSplit, int maxImageCount) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageItems, "imageItems");
            Intrinsics.checkNotNullParameter(allocatedWidgetIds, "allocatedWidgetIds");
            Intrinsics.checkNotNullParameter(timeRenderMode, "timeRenderMode");
            kum.a.a(imageItems, scopedRoot, allocatedWidgetIds, template, frameItem, timeState, timeRenderMode, supportsVideoDof, supportsFrameSplit, maxImageCount);
            return new Intent(context, (Class<?>) TemplateImageManageActivity.class);
        }

        public Companion() {
        }
    }

    private final void Ab() {
        try {
            this.systemMultiPickLauncher.launch(c4n.a.a());
        } catch (Exception e) {
            String TAG = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.b(TAG, "system picker launch failed: " + e);
            iin.e(getString(R$string.watch_face_video_save_fail));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Bb(Uri uri, Continuation<? super Boolean> continuation) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(uri.toString());
        listCreateListBuilder.addAll(this.pendingUris);
        List<String> listBuild = CollectionsKt.build(listCreateListBuilder);
        this.pendingUris.clear();
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        List<TemplateImageItem> listD = templateImageManageAdapter.D();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            String sourceUri = ((TemplateImageItem) it.next()).getSourceUri();
            if (sourceUri != null) {
                arrayList.add(sourceUri);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        String strH = kum.a.h();
        if (strH == null || StringsKt.isBlank(strH)) {
            iin.e(getString(R$string.watch_face_video_save_fail));
            return Boxing.boxBoolean(false);
        }
        for (String str : listBuild) {
            Uri uri2 = Uri.parse(str);
            c4n c4nVar = c4n.a;
            Intrinsics.checkNotNull(uri2);
            if (c4nVar.c(this, uri2)) {
                iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
            } else if (!c4nVar.e(this, uri2)) {
                arrayDeque2.addLast(str);
            } else if (!set.contains(str)) {
                q1n q1nVar = q1n.a;
                kum kumVar = kum.a;
                String strA = q1nVar.a(kumVar.c());
                kumVar.c().add(strA);
                String strH2 = q1nVar.H(strH, strA);
                TemplateSlotMediaType templateSlotMediaType = (c4nVar.f(this, uri2) || !c4nVar.d(this, uri2)) ? TemplateSlotMediaType.VIDEO : TemplateSlotMediaType.LIVEPHOTO;
                String absolutePath = new File(strH2, "template_trim_" + strA + ".mp4").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String absolutePath2 = new File(strH2, "template_trim_" + strA + "_cover.png").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                arrayDeque.addLast(new TemplateVideoTrimJob(strA, uri2, templateSlotMediaType, absolutePath, absolutePath2));
            }
        }
        this.pendingUris.addAll(arrayDeque2);
        if (arrayDeque.isEmpty()) {
            return Boxing.boxBoolean(false);
        }
        this.pendingTrimJobs.clear();
        this.pendingTrimJobs.addAll(arrayDeque);
        this.trimVideoLauncher.launch(TemplateVideoTrimActivity.INSTANCE.a(this, arrayDeque, (440 & 4) != 0 ? 5000L : C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, (440 & 8) != 0 ? 1000L : 0L, (440 & 16) != 0 ? 24 : 0, (440 & 32) != 0, (440 & 64) != 0 ? false : true, (440 & 128) != 0 ? false : false, (440 & 256) != 0 ? null : null));
        return Boxing.boxBoolean(true);
    }

    public static final void Cb(final TemplateImageManageActivity templateImageManageActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        templateImageManageActivity.isMediaEditorActive = false;
        Intent data = result.getData();
        RecyclerView recyclerView = null;
        TemplateImageItem templateImageItem = result.getResultCode() == -1 ? (TemplateImageItem) zzm.a.d(data, "extra_result_template_item", TemplateImageItem.class) : null;
        TemplateImageItem templateImageItemValidBitmap$default = templateImageItem != null ? TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null) : null;
        if (templateImageItemValidBitmap$default == null && zzm.a.a(data, "extra_result_template_item")) {
            iin.e(templateImageManageActivity.getString(R$string.watch_face_share_code_action_failed));
        }
        if (templateImageItemValidBitmap$default != null) {
            TemplateImageManageAdapter templateImageManageAdapter = templateImageManageActivity.adapter;
            if (templateImageManageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter = null;
            }
            templateImageManageAdapter.O(templateImageItemValidBitmap$default);
            kum kumVar = kum.a;
            TemplateImageManageAdapter templateImageManageAdapter2 = templateImageManageActivity.adapter;
            if (templateImageManageAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter2 = null;
            }
            kumVar.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter2.D()));
            String widgetId = templateImageItemValidBitmap$default.getWidgetId();
            if (widgetId != null) {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null) {
                    kumVar.c().add(widgetId);
                }
            }
            templateImageManageActivity.modified = true;
            String str = templateImageManageActivity.pendingDraftWidgetId;
            if (str != null) {
                x3a.a.c(str);
            }
        } else {
            String str2 = templateImageManageActivity.pendingDraftWidgetId;
            if (str2 != null) {
                x3a.a.c(str2);
            }
        }
        templateImageManageActivity.pendingDraftWidgetId = null;
        RecyclerView recyclerView2 = templateImageManageActivity.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.xtm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateImageManageActivity.Db(this.i);
            }
        });
    }

    public static final void Db(TemplateImageManageActivity templateImageManageActivity) {
        templateImageManageActivity.Mb();
    }

    private final void Fb(List<? extends Uri> uris) {
        if (uris.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : uris) {
            if (!c4n.a.c(this, (Uri) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < uris.size()) {
            iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        Iterator<T> it = templateImageManageAdapter.D().iterator();
        while (it.hasNext()) {
            String sourceUri = ((TemplateImageItem) it.next()).getSourceUri();
            if (sourceUri != null) {
                setCreateSetBuilder.add(sourceUri);
            }
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        Set set = CollectionsKt.toSet(this.pendingUris);
        int iKb = Kb();
        if (iKb <= 0) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(this.maxImageCount)));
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
        List listTake = CollectionsKt.take(listDistinct, iKb);
        if (listTake.size() < listDistinct.size()) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(this.maxImageCount)));
        }
        this.pendingUris.addAll(listTake);
        this.batchImportTotal = listTake.size();
        this.batchImportIndex = 0;
        Jb();
    }

    public static final void Hb(TemplateImageManageActivity templateImageManageActivity, DialogInterface dialogInterface, int i) {
        TemplateImageManageAdapter templateImageManageAdapter = templateImageManageActivity.adapter;
        TemplateImageManageAdapter templateImageManageAdapter2 = null;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.B()) {
            templateImageManageActivity.modified = true;
            kum kumVar = kum.a;
            TemplateImageManageAdapter templateImageManageAdapter3 = templateImageManageActivity.adapter;
            if (templateImageManageAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                templateImageManageAdapter2 = templateImageManageAdapter3;
            }
            kumVar.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter2.D()));
        }
        templateImageManageActivity.Sb();
        dialogInterface.dismiss();
        templateImageManageActivity.mb();
    }

    public static final void Ib(TemplateImageManageActivity templateImageManageActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() != -1) {
            templateImageManageActivity.Jb();
        } else {
            templateImageManageActivity.Fb(c4n.a.h(result.getData()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jb() {
        if (this.isMediaEditorActive) {
            return;
        }
        if (this.pendingUris.isEmpty()) {
            Qb();
            hb();
            this.batchImportTotal = 0;
            this.batchImportIndex = 0;
            return;
        }
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.C() >= this.maxImageCount) {
            this.pendingUris.clear();
            Qb();
            hb();
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(this.maxImageCount)));
            return;
        }
        Uri uri = Uri.parse(this.pendingUris.removeFirst());
        c4n c4nVar = c4n.a;
        Intrinsics.checkNotNull(uri);
        if (!c4nVar.c(this, uri)) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateImageManageActivity$pumpQueueIfIdle$1(this, uri, null), 3, null);
        } else {
            iin.e(getString(R$string.watch_face_nfc_share_not_support_file_tips_title));
            Jb();
        }
    }

    private final int Kb() {
        int i = this.maxImageCount;
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        return RangesKt.coerceAtLeast((i - templateImageManageAdapter.C()) - this.pendingUris.size(), 0);
    }

    private final RectF Lb(TemplateTimeState state) {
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

    private final void Mb() {
        if (!this.pendingUris.isEmpty()) {
            this.aiProcessingLoadingShown = false;
            jb();
        }
        Jb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Nb(TemplateImageItem templateImageItem, Continuation<? super SLRsp> continuation) {
        TemplateImageManageActivity$runSmartLayoutChain$1 templateImageManageActivity$runSmartLayoutChain$1;
        hen timePalette;
        w53<TimeStyleChoice> w53VarG;
        if (continuation instanceof TemplateImageManageActivity$runSmartLayoutChain$1) {
            templateImageManageActivity$runSmartLayoutChain$1 = (TemplateImageManageActivity$runSmartLayoutChain$1) continuation;
            int i = templateImageManageActivity$runSmartLayoutChain$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateImageManageActivity$runSmartLayoutChain$1.label = i - Integer.MIN_VALUE;
            } else {
                templateImageManageActivity$runSmartLayoutChain$1 = new TemplateImageManageActivity$runSmartLayoutChain$1(this, continuation);
            }
        }
        Object objWithContext = templateImageManageActivity$runSmartLayoutChain$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateImageManageActivity$runSmartLayoutChain$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                String TAG = this.l;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                hnp.d(TAG, "runSmartLayoutChain begin widgetId=" + templateImageItem.getWidgetId() + " mediaType=" + templateImageItem.getMediaType() + " motionEnabled=" + templateImageItem.getMotionEnabled() + " sourceUri=" + templateImageItem.getSourceUri());
                kum kumVar = kum.a;
                qnm qnmVarK = kumVar.k();
                TemplateFrameItem templateFrameItemD = kumVar.d();
                String strH = kumVar.h();
                if (strH == null) {
                    strH = "";
                }
                String str = strH;
                lum lumVar = (lum) this.k;
                Proto.DeviceInfo deviceInfoS = lumVar != null ? lumVar.s() : null;
                if (deviceInfoS == null) {
                    String TAG2 = this.l;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    hnp.g(TAG2, "runSmartLayoutChain skip: deviceInfo=null");
                    iin.e(getString(R$string.watch_face_video_save_fail));
                    return null;
                }
                List list = (qnmVarK == null || (timePalette = qnmVarK.getTimePalette()) == null || (w53VarG = timePalette.g()) == null) ? null : CollectionsKt.toList(w53VarG);
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                List list2 = list;
                RectF rectFLb = kumVar.l() == TimeRenderMode.SMART ? null : Lb(kumVar.m());
                TemplateImageItem templateImageItemA = j1n.a(templateImageItem, qnmVarK, templateFrameItemD);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TemplateImageManageActivity$runSmartLayoutChain$2 templateImageManageActivity$runSmartLayoutChain$2 = new TemplateImageManageActivity$runSmartLayoutChain$2(templateImageItemA, str, deviceInfoS, list2, rectFLb, null);
                templateImageManageActivity$runSmartLayoutChain$1.L$0 = templateImageItem;
                templateImageManageActivity$runSmartLayoutChain$1.L$1 = SpillingKt.nullOutSpilledVariable(qnmVarK);
                templateImageManageActivity$runSmartLayoutChain$1.L$2 = SpillingKt.nullOutSpilledVariable(templateFrameItemD);
                templateImageManageActivity$runSmartLayoutChain$1.L$3 = SpillingKt.nullOutSpilledVariable(str);
                templateImageManageActivity$runSmartLayoutChain$1.L$4 = SpillingKt.nullOutSpilledVariable(deviceInfoS);
                templateImageManageActivity$runSmartLayoutChain$1.L$5 = SpillingKt.nullOutSpilledVariable(list2);
                templateImageManageActivity$runSmartLayoutChain$1.L$6 = SpillingKt.nullOutSpilledVariable(rectFLb);
                templateImageManageActivity$runSmartLayoutChain$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItemA);
                templateImageManageActivity$runSmartLayoutChain$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, templateImageManageActivity$runSmartLayoutChain$2, templateImageManageActivity$runSmartLayoutChain$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return (SLRsp) objWithContext;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String TAG3 = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            hnp.b(TAG3, "runSmartLayoutChain failed widgetId=" + templateImageItem.getWidgetId() + " " + e2);
            return null;
        }
    }

    public static final void Ob(TemplateImageManageActivity templateImageManageActivity, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            templateImageManageActivity.Jb();
        } else {
            templateImageManageActivity.Fb(uris);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemplateImageItem Pb(String widgetId, ImageItem item, TemplateFrameItem frame) {
        int screenHeight;
        int screenWidth;
        Proto.DeviceInfo deviceInfoS;
        String previewUrl = item.getPreviewUrl();
        if (previewUrl == null || previewUrl.length() == 0) {
            return null;
        }
        lum lumVar = (lum) this.k;
        if (lumVar == null || (deviceInfoS = lumVar.s()) == null) {
            screenHeight = TemplateImageItem.DEFAULT_HEIGHT;
            screenWidth = TemplateImageItem.DEFAULT_WIDTH;
        } else {
            screenWidth = deviceInfoS.getScreenWidth();
            screenHeight = deviceInfoS.getScreenHeight();
        }
        int i = screenHeight;
        int i2 = screenWidth;
        String strD = frame != null ? frame.d() : null;
        boolean zE = frame != null ? frame.e() : false;
        Bitmap bitmapC = frame != null ? frame.c() : null;
        String strB = frame != null ? frame.b() : null;
        Bitmap bitmapI = frame != null ? frame.i() : null;
        String strH = frame != null ? frame.h() : null;
        Bitmap bitmapG = frame != null ? frame.g() : null;
        String strF = frame != null ? frame.f() : null;
        List<TemplateGuideLine> listJ = frame != null ? frame.j() : null;
        if (listJ == null) {
            listJ = CollectionsKt.emptyList();
        }
        return new TemplateImageItem(null, null, null, strB, strH, null, strF, null, null, bitmapC, bitmapI, null, bitmapG, null, 0, 0, i2, i, widgetId, null, null, null, previewUrl, null, false, null, previewUrl, true, true, true, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, strD, zE, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, listJ, -1011291737, -3073, 1, null);
    }

    private final void Qb() {
        if (this.batchHadOverQuotaVideoFrozen) {
            String TAG = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.d(TAG, "batch overQuota toast");
            iin.e(w0h.k(R$string.watch_face_template_video_motion_max_static_tips, 6));
            this.batchHadOverQuotaVideoFrozen = false;
        }
    }

    public static final void Rb(TemplateImageManageActivity templateImageManageActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        templateImageManageActivity.pendingTrimJobs.clear();
        if (result.getResultCode() != -1) {
            templateImageManageActivity.Jb();
            return;
        }
        ArrayList<TemplateVideoTrimResult> arrayListE = TemplateVideoTrimActivity.INSTANCE.e(result.getData());
        if (arrayListE.isEmpty()) {
            templateImageManageActivity.Jb();
        } else {
            templateImageManageActivity.pb(arrayListE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cb(TemplateImageItem templateImageItem, String str, Continuation<? super Unit> continuation) {
        TemplateImageManageActivity$appendImageViaSmartLayoutChain$1 templateImageManageActivity$appendImageViaSmartLayoutChain$1;
        Runnable runnable;
        SLRsp sLRsp;
        if (continuation instanceof TemplateImageManageActivity$appendImageViaSmartLayoutChain$1) {
            templateImageManageActivity$appendImageViaSmartLayoutChain$1 = (TemplateImageManageActivity$appendImageViaSmartLayoutChain$1) continuation;
            int i = templateImageManageActivity$appendImageViaSmartLayoutChain$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateImageManageActivity$appendImageViaSmartLayoutChain$1.label = i - Integer.MIN_VALUE;
            } else {
                templateImageManageActivity$appendImageViaSmartLayoutChain$1 = new TemplateImageManageActivity$appendImageViaSmartLayoutChain$1(this, continuation);
            }
        }
        Object objNb = templateImageManageActivity$appendImageViaSmartLayoutChain$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateImageManageActivity$appendImageViaSmartLayoutChain$1.label;
        RecyclerView recyclerView = null;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objNb);
                    templateImageManageActivity$appendImageViaSmartLayoutChain$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    templateImageManageActivity$appendImageViaSmartLayoutChain$1.L$1 = str;
                    templateImageManageActivity$appendImageViaSmartLayoutChain$1.label = 1;
                    objNb = Nb(templateImageItem, templateImageManageActivity$appendImageViaSmartLayoutChain$1);
                    if (objNb == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) templateImageManageActivity$appendImageViaSmartLayoutChain$1.L$1;
                    ResultKt.throwOnFailure(objNb);
                }
                sLRsp = (SLRsp) objNb;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String TAG = this.l;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                hnp.b(TAG, "appendImageViaSmartLayoutChain failed widgetId=" + str + " " + e2);
                x3a.a.c(str);
                hb();
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                runnable = new Runnable() { // from class: com.oplus.aiunit.vision.dum
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateImageManageActivity.db(this.i);
                    }
                };
            }
            if (sLRsp == null) {
                return Unit.INSTANCE;
            }
            TemplateImageItem templateImageItemValidBitmap$default = TemplateImageItem.validBitmap$default(sLRsp.getImageItem(), null, 1, null);
            String matchedTimeStyleId = sLRsp.getMatchedTimeStyleId();
            if (matchedTimeStyleId != null) {
                if (StringsKt.isBlank(matchedTimeStyleId)) {
                    matchedTimeStyleId = null;
                }
                if (matchedTimeStyleId != null) {
                    kum.a.g().put(str, matchedTimeStyleId);
                }
            }
            TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
            if (templateImageManageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter = null;
            }
            templateImageManageAdapter.O(templateImageItemValidBitmap$default);
            kum kumVar = kum.a;
            TemplateImageManageAdapter templateImageManageAdapter2 = this.adapter;
            if (templateImageManageAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter2 = null;
            }
            kumVar.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter2.D()));
            this.modified = true;
            String TAG2 = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            hnp.d(TAG2, "appendImageViaSmartLayoutChain ok widgetId=" + str + " matchedStyleId=" + sLRsp.getMatchedTimeStyleId() + " bgPath=" + templateImageItemValidBitmap$default.getBgPath());
            x3a.a.c(str);
            hb();
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            runnable = new Runnable() { // from class: com.oplus.aiunit.vision.dum
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateImageManageActivity.db(this.i);
                }
            };
            recyclerView.post(runnable);
            return Unit.INSTANCE;
        } finally {
            x3a.a.c(str);
            hb();
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.dum
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateImageManageActivity.db(this.i);
                }
            });
        }
    }

    public static final void db(TemplateImageManageActivity templateImageManageActivity) {
        templateImageManageActivity.Jb();
    }

    private final void hb() {
        if (this.aiProcessingLoadingShown) {
            closeDialogLoading();
            this.aiProcessingLoadingShown = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jb() {
        if (this.aiProcessingLoadingShown) {
            return;
        }
        showDialogLoading(w0h.j(R$string.watch_face_video_ai_matting));
        this.aiProcessingLoadingShown = true;
    }

    public static final void lb(TemplateImageManageActivity templateImageManageActivity) {
        COUIToolbar cOUIToolbar = templateImageManageActivity.normalToolbar;
        TemplateImageManageAdapter templateImageManageAdapter = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.clearMenu();
        ActionBar supportActionBar = templateImageManageActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        COUIToolbar cOUIToolbar2 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setIsTitleCenterStyle(true);
        COUIToolbar cOUIToolbar3 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.inflateMenu(R$menu.watch_face_menu_template_manage_edit);
        COUIToolbar cOUIToolbar4 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar4 = null;
        }
        templateImageManageActivity.selectAllMenuItem = cOUIToolbar4.getMenu().findItem(R$id.select_all);
        COUIButton cOUIButton = templateImageManageActivity.deleteButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            cOUIButton = null;
        }
        cOUIButton.setVisibility(0);
        TemplateImageManageAdapter templateImageManageAdapter2 = templateImageManageActivity.adapter;
        if (templateImageManageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateImageManageAdapter = templateImageManageAdapter2;
        }
        templateImageManageAdapter.P(true);
        templateImageManageActivity.Vb(true);
        templateImageManageActivity.Sb();
    }

    public static final void nb(TemplateImageManageActivity templateImageManageActivity) {
        COUIToolbar cOUIToolbar = templateImageManageActivity.normalToolbar;
        TemplateImageManageAdapter templateImageManageAdapter = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.clearMenu();
        COUIToolbar cOUIToolbar2 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setIsTitleCenterStyle(false);
        ActionBar supportActionBar = templateImageManageActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        COUIToolbar cOUIToolbar3 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.inflateMenu(R$menu.watch_face_editv2_menu_delete);
        COUIToolbar cOUIToolbar4 = templateImageManageActivity.normalToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar4 = null;
        }
        templateImageManageActivity.deleteMenuItem = cOUIToolbar4.getMenu().findItem(R$id.menu_del);
        templateImageManageActivity.selectAllMenuItem = null;
        templateImageManageActivity.fb();
        COUIButton cOUIButton = templateImageManageActivity.deleteButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            cOUIButton = null;
        }
        cOUIButton.setVisibility(8);
        TemplateImageManageAdapter templateImageManageAdapter2 = templateImageManageActivity.adapter;
        if (templateImageManageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateImageManageAdapter = templateImageManageAdapter2;
        }
        templateImageManageAdapter.P(false);
        templateImageManageActivity.Vb(false);
        templateImageManageActivity.Ub();
    }

    private final void pb(List<TemplateVideoTrimResult> resultItems) {
        this.isMediaEditorActive = true;
        this.batchHadOverQuotaVideoFrozen = false;
        jb();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateImageManageActivity$ingestTrimmedVideoBatch$1(this, resultItems, null), 3, null);
    }

    public static final void rb(TemplateImageManageActivity templateImageManageActivity, View view) throws Resources.NotFoundException {
        templateImageManageActivity.Gb();
    }

    private final void ub() {
        View viewFindViewById = findViewById(R$id.rv_template_manage_images);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.layout_template_manage_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.emptyContainer = viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_template_manage_empty_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.emptyTitleView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_template_manage_empty_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.emptyDescView = (TextView) viewFindViewById4;
        TextView textView = this.emptyTitleView;
        TemplateImageManageAdapter templateImageManageAdapter = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyTitleView");
            textView = null;
        }
        textView.setText(getString(R$string.watch_face_template_manage_empty_title));
        TextView textView2 = this.emptyDescView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyDescView");
            textView2 = null;
        }
        textView2.setText(getString(R$string.watch_face_template_manage_empty_desc));
        lum lumVar = (lum) this.k;
        TemplateImageManageAdapter templateImageManageAdapter2 = new TemplateImageManageAdapter(this, lumVar != null ? lumVar.s() : null);
        templateImageManageAdapter2.U(kum.a.e());
        templateImageManageAdapter2.T(new Function1() { // from class: com.oplus.aiunit.vision.eum
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateImageManageActivity.vb(this.i, ((Integer) obj).intValue());
            }
        });
        templateImageManageAdapter2.R(new Function1() { // from class: com.oplus.aiunit.vision.fum
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateImageManageActivity.wb(this.i, ((Integer) obj).intValue());
            }
        });
        templateImageManageAdapter2.Q(new Function0() { // from class: com.oplus.aiunit.vision.gum
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateImageManageActivity.xb(this.i);
            }
        });
        templateImageManageAdapter2.S(new Function1() { // from class: com.oplus.aiunit.vision.utm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateImageManageActivity.yb(this.i, (TemplateImageManageAdapter.ImageViewHolder) obj));
            }
        });
        this.adapter = templateImageManageAdapter2;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        TemplateImageManageAdapter templateImageManageAdapter3 = this.adapter;
        if (templateImageManageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter3 = null;
        }
        recyclerView2.setAdapter(templateImageManageAdapter3);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView3.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        RecyclerView.ItemAnimator itemAnimator2 = recyclerView4.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator2 instanceof DefaultItemAnimator ? (DefaultItemAnimator) itemAnimator2 : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setAddDuration(180L);
            defaultItemAnimator.setRemoveDuration(180L);
            defaultItemAnimator.setMoveDuration(220L);
        }
        gb();
        TemplateImageManageAdapter templateImageManageAdapter4 = this.adapter;
        if (templateImageManageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateImageManageAdapter = templateImageManageAdapter4;
        }
        Tb(templateImageManageAdapter.C());
        Ub();
    }

    public static final Unit vb(TemplateImageManageActivity templateImageManageActivity, int i) {
        if (templateImageManageActivity.deleteMode) {
            templateImageManageActivity.Sb();
        }
        return Unit.INSTANCE;
    }

    public static final Unit wb(TemplateImageManageActivity templateImageManageActivity, int i) {
        templateImageManageActivity.Tb(i);
        templateImageManageActivity.Ub();
        if (templateImageManageActivity.deleteMode) {
            if (i <= 0) {
                templateImageManageActivity.mb();
            } else {
                templateImageManageActivity.Sb();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit xb(TemplateImageManageActivity templateImageManageActivity) {
        templateImageManageActivity.Eb();
        return Unit.INSTANCE;
    }

    public static final boolean yb(TemplateImageManageActivity templateImageManageActivity, TemplateImageManageAdapter.ImageViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (templateImageManageActivity.deleteMode) {
            return false;
        }
        TemplateImageManageAdapter templateImageManageAdapter = templateImageManageActivity.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.F(holder.getBindingAdapterPosition())) {
            return false;
        }
        ItemTouchHelper itemTouchHelper = templateImageManageActivity.itemTouchHelper;
        if (itemTouchHelper == null) {
            return true;
        }
        itemTouchHelper.startDrag(holder);
        return true;
    }

    private final void zb() {
        int iKb = Kb();
        String TAG = this.l;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.d(TAG, "launchAlbumPicker remaining=" + iKb);
        if (iKb <= 0) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(this.maxImageCount)));
            return;
        }
        c4n c4nVar = c4n.a;
        if (!c4nVar.j(this)) {
            Ab();
            return;
        }
        try {
            this.oppoGalleryLauncher.launch(c4nVar.g(this, iKb));
        } catch (Exception e) {
            String TAG2 = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            hnp.b(TAG2, "oppo gallery launch failed: " + e);
            iin.e(getString(R$string.watch_face_video_save_fail));
            Ab();
        }
    }

    public final void Eb() {
        String TAG = this.l;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        boolean z = this.deleteMode;
        boolean z2 = this.isMediaEditorActive;
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        TemplateImageManageAdapter templateImageManageAdapter2 = null;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        hnp.d(TAG, "onAddClicked deleteMode=" + z + " editorActive=" + z2 + " count=" + templateImageManageAdapter.C() + " max=" + this.maxImageCount);
        if (this.deleteMode || this.isMediaEditorActive) {
            return;
        }
        TemplateImageManageAdapter templateImageManageAdapter3 = this.adapter;
        if (templateImageManageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateImageManageAdapter2 = templateImageManageAdapter3;
        }
        int iC = templateImageManageAdapter2.C();
        int i = this.maxImageCount;
        if (iC >= i) {
            iin.e(getString(R$string.watch_face_template_image_media_max_count, Integer.valueOf(i)));
        } else {
            zb();
        }
    }

    public final void Gb() throws Resources.NotFoundException {
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.E() <= 0) {
            iin.e(getString(R$string.watch_face_album_need_select));
        } else {
            new HealthAlertDialogBuilder(this).setTitle(getString(R$string.watch_face_livephoto_delete_message)).setPositiveButton(getString(R$string.watch_face_video_next), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wtm
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TemplateImageManageActivity.Hb(this.i, dialogInterface, i);
                }
            }).setNegativeButton(getString(R$string.watch_face_cancel), null).show();
        }
    }

    public final void Sb() {
        if (this.deleteMode) {
            TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
            COUIButton cOUIButton = null;
            if (templateImageManageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter = null;
            }
            int iE = templateImageManageAdapter.E();
            COUIToolbar cOUIToolbar = this.normalToolbar;
            if (cOUIToolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
                cOUIToolbar = null;
            }
            cOUIToolbar.setTitle(iE > 0 ? getString(R$string.watch_face_flex_select_title, Integer.valueOf(iE)) : getString(R$string.watch_face_template_manage_select_title));
            MenuItem menuItem = this.selectAllMenuItem;
            if (menuItem != null) {
                TemplateImageManageAdapter templateImageManageAdapter2 = this.adapter;
                if (templateImageManageAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    templateImageManageAdapter2 = null;
                }
                menuItem.setTitle(templateImageManageAdapter2.G() ? R$string.watch_face_template_manage_unselect_all : R$string.watch_face_template_manage_select_all);
            }
            COUIButton cOUIButton2 = this.deleteButton;
            if (cOUIButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            } else {
                cOUIButton = cOUIButton2;
            }
            cOUIButton.setEnabled(iE > 0);
        }
    }

    public final void Tb(int contentCount) {
        RecyclerView recyclerView = this.recyclerView;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        View view2 = this.emptyContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyContainer");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (contentCount > 0 || !this.deleteMode) {
            return;
        }
        mb();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ub() {
        boolean z;
        Drawable icon;
        Drawable icon2;
        if (this.deleteMode) {
            z = false;
        } else {
            TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
            if (templateImageManageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter = null;
            }
            if (templateImageManageAdapter.C() > 0) {
                z = true;
            }
        }
        MenuItem menuItem = this.deleteMenuItem;
        if (menuItem != null) {
            menuItem.setEnabled(z);
        }
        MenuItem menuItem2 = this.deleteMenuItem;
        if (menuItem2 != null && (icon2 = menuItem2.getIcon()) != null) {
            icon2.setTint(-1);
        }
        MenuItem menuItem3 = this.deleteMenuItem;
        if (menuItem3 == null || (icon = menuItem3.getIcon()) == null) {
            return;
        }
        icon.setAlpha(z ? 255 : 120);
    }

    public final void Vb(boolean isDeleteMode) {
        int iA = isDeleteMode ? oth.a(this, 96.0f) : oth.a(this, 16.0f);
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        int paddingLeft = recyclerView3.getPaddingLeft();
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        int paddingTop = recyclerView4.getPaddingTop();
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView.setPadding(paddingLeft, paddingTop, recyclerView2.getPaddingRight(), iA);
    }

    public final void eb(Uri uri) {
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        TemplateImageManageAdapter templateImageManageAdapter2 = null;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.C() >= this.maxImageCount) {
            Jb();
            return;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TemplateImageManageAdapter templateImageManageAdapter3 = this.adapter;
        if (templateImageManageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateImageManageAdapter2 = templateImageManageAdapter3;
        }
        List<TemplateImageItem> listD = templateImageManageAdapter2.D();
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TemplateImageItem) it.next()).getSourceUri(), string)) {
                    Jb();
                    return;
                }
            }
        }
        q1n q1nVar = q1n.a;
        kum kumVar = kum.a;
        String strA = q1nVar.a(kumVar.c());
        kumVar.c().add(strA);
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = string;
        imageItem.mName = uri.getLastPathSegment();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateImageManageActivity$appendPickedImage$2(this, string, strA, imageItem, null), 3, null);
    }

    public final void fb() {
        COUIToolbar cOUIToolbar = this.normalToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setBackgroundColor(0);
        COUIToolbar cOUIToolbar3 = this.normalToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setTitleTextColor(-1);
        COUIToolbar cOUIToolbar4 = this.normalToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        Drawable navigationIcon = cOUIToolbar2.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setTint(-1);
        }
    }

    public final void gb() {
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity$attachDragSortHelper$callback$1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder current, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(current, "current");
                Intrinsics.checkNotNullParameter(target, "target");
                TemplateImageManageAdapter templateImageManageAdapter = this.a.adapter;
                if (templateImageManageAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    templateImageManageAdapter = null;
                }
                return !templateImageManageAdapter.F(target.getBindingAdapterPosition());
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.endAnimations();
                }
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    childAt.setTranslationX(0.0f);
                }
                recyclerView.invalidateItemDecorations();
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                if (!this.a.deleteMode) {
                    TemplateImageManageAdapter templateImageManageAdapter = this.a.adapter;
                    TemplateImageManageAdapter templateImageManageAdapter2 = null;
                    if (templateImageManageAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        templateImageManageAdapter = null;
                    }
                    if (templateImageManageAdapter.C() > 1) {
                        TemplateImageManageAdapter templateImageManageAdapter3 = this.a.adapter;
                        if (templateImageManageAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            templateImageManageAdapter2 = templateImageManageAdapter3;
                        }
                        if (!templateImageManageAdapter2.F(bindingAdapterPosition)) {
                            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
                        }
                    }
                }
                return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isItemViewSwipeEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                int bindingAdapterPosition2 = target.getBindingAdapterPosition();
                if (bindingAdapterPosition != -1 && bindingAdapterPosition2 != -1) {
                    TemplateImageManageAdapter templateImageManageAdapter = this.a.adapter;
                    TemplateImageManageAdapter templateImageManageAdapter2 = null;
                    if (templateImageManageAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        templateImageManageAdapter = null;
                    }
                    if (!templateImageManageAdapter.F(bindingAdapterPosition)) {
                        TemplateImageManageAdapter templateImageManageAdapter3 = this.a.adapter;
                        if (templateImageManageAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            templateImageManageAdapter3 = null;
                        }
                        if (!templateImageManageAdapter3.F(bindingAdapterPosition2)) {
                            TemplateImageManageAdapter templateImageManageAdapter4 = this.a.adapter;
                            if (templateImageManageAdapter4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                templateImageManageAdapter4 = null;
                            }
                            if (!templateImageManageAdapter4.H(bindingAdapterPosition, bindingAdapterPosition2)) {
                                return false;
                            }
                            this.a.modified = true;
                            kum kumVar = kum.a;
                            TemplateImageManageAdapter templateImageManageAdapter5 = this.a.adapter;
                            if (templateImageManageAdapter5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            } else {
                                templateImageManageAdapter2 = templateImageManageAdapter5;
                            }
                            kumVar.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter2.D()));
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        });
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView);
        this.itemTouchHelper = itemTouchHelper;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ib(List<TemplateImageItem> list, String str, Continuation<? super Unit> continuation) {
        TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1 templateImageManageActivity$enqueuePendingSmartTimeForVideos$1;
        qnm qnmVarK;
        hen timePalette;
        List list2;
        Object next;
        String matchedTimeStyleId;
        if (continuation instanceof TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1) {
            templateImageManageActivity$enqueuePendingSmartTimeForVideos$1 = (TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1) continuation;
            int i = templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.label = i - Integer.MIN_VALUE;
            } else {
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1 = new TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1(this, continuation);
            }
        }
        Object objA = templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            kum kumVar = kum.a;
            if (kumVar.l() == TimeRenderMode.SMART && (qnmVarK = kumVar.k()) != null && (timePalette = qnmVarK.getTimePalette()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                    if (templateImageItem.isVideoSlot() && DefaultSmartTimeStyleMatcher.INSTANCE.a(templateImageItem)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return Unit.INSTANCE;
                }
                List list3 = CollectionsKt.toList(timePalette.g());
                String strJ = qnmVarK.j();
                Integer numBoxInt = Boxing.boxInt(((TemplateImageItem) CollectionsKt.first((List) arrayList)).getWidthPx());
                if (numBoxInt.intValue() <= 0) {
                    numBoxInt = null;
                }
                int iIntValue = numBoxInt != null ? numBoxInt.intValue() : TemplateImageItem.DEFAULT_WIDTH;
                Integer numBoxInt2 = Boxing.boxInt(((TemplateImageItem) CollectionsKt.first((List) arrayList)).getHeightPx());
                if (numBoxInt2.intValue() <= 0) {
                    numBoxInt2 = null;
                }
                SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = new SmartTimeStyleMatchRequest(arrayList, list3, strJ, iIntValue, numBoxInt2 != null ? numBoxInt2.intValue() : TemplateImageItem.DEFAULT_HEIGHT, str, null, 64, null);
                DefaultSmartTimeStyleMatcher defaultSmartTimeStyleMatcher = new DefaultSmartTimeStyleMatcher();
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$2 = SpillingKt.nullOutSpilledVariable(qnmVarK);
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$3 = SpillingKt.nullOutSpilledVariable(timePalette);
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$4 = arrayList;
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$5 = SpillingKt.nullOutSpilledVariable(smartTimeStyleMatchRequest);
                templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.label = 1;
                objA = defaultSmartTimeStyleMatcher.a(smartTimeStyleMatchRequest, templateImageManageActivity$enqueuePendingSmartTimeForVideos$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = arrayList;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list2 = (List) templateImageManageActivity$enqueuePendingSmartTimeForVideos$1.L$4;
        ResultKt.throwOnFailure(objA);
        SmartTimeStyleMatchResult smartTimeStyleMatchResult = (SmartTimeStyleMatchResult) objA;
        int i3 = 0;
        for (Object obj2 : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem2 = (TemplateImageItem) obj2;
            String widgetId = templateImageItem2.getWidgetId();
            if (widgetId != null) {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null) {
                    String strA = r1n.a(templateImageItem2, i3);
                    Iterator<T> it = smartTimeStyleMatchResult.b().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.areEqual(((MatchedTimeStyleItem) next).getImageKey(), strA)) {
                            break;
                        }
                    }
                    MatchedTimeStyleItem matchedTimeStyleItem = (MatchedTimeStyleItem) next;
                    if (matchedTimeStyleItem != null && (matchedTimeStyleId = matchedTimeStyleItem.getMatchedTimeStyleId()) != null) {
                        if (StringsKt.isBlank(matchedTimeStyleId)) {
                            matchedTimeStyleId = null;
                        }
                        if (matchedTimeStyleId != null) {
                            kum.a.g().put(widgetId, matchedTimeStyleId);
                            String TAG = this.l;
                            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                            hnp.d(TAG, "enqueuePendingSmartTimeForVideos widgetId=" + widgetId + " styleId=" + matchedTimeStyleId);
                        }
                    }
                }
            }
            i3 = i4;
        }
        return Unit.INSTANCE;
    }

    public final void kb() {
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        COUIToolbar cOUIToolbar = null;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        if (templateImageManageAdapter.C() <= 0 || this.deleteMode) {
            return;
        }
        this.deleteMode = true;
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.vtm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateImageManageActivity.lb(this.i);
            }
        };
        COUIToolbar cOUIToolbar2 = this.normalToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
        } else {
            cOUIToolbar = cOUIToolbar2;
        }
        cOUIToolbar.setTitle(getString(R$string.watch_face_template_manage_select_title));
        runnable.run();
    }

    public final void mb() {
        if (this.deleteMode) {
            this.deleteMode = false;
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.cum
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateImageManageActivity.nb(this.i);
                }
            };
            COUIToolbar cOUIToolbar = this.normalToolbar;
            if (cOUIToolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
                cOUIToolbar = null;
            }
            cOUIToolbar.setTitle(getString(R$string.watch_face_template_manage_content_title));
            runnable.run();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    public View oa() {
        View viewInflate = View.inflate(this, R$layout.watch_face_activity_template_image_manage, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void ob() {
        if (this.modified) {
            kum kumVar = kum.a;
            TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
            if (templateImageManageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateImageManageAdapter = null;
            }
            kumVar.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter.D()));
        }
        Intent intent = new Intent();
        intent.putExtra("extra_result_modified", this.modified);
        setResult(-1, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        if (this.deleteMode) {
            mb();
        } else {
            ob();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Drawable icon;
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (this.deleteMode) {
            return true;
        }
        getMenuInflater().inflate(R$menu.watch_face_editv2_menu_delete, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_del);
        this.deleteMenuItem = menuItemFindItem;
        if (menuItemFindItem != null && (icon = menuItemFindItem.getIcon()) != null) {
            icon.setTint(-1);
        }
        Ub();
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hb();
        String str = this.pendingDraftWidgetId;
        if (str != null) {
            x3a.a.c(str);
        }
        if (isFinishing()) {
            if (this.modified) {
                kum kumVar = kum.a;
                kumVar.p(null);
                kumVar.n(null);
                kumVar.q(null);
            } else {
                kum.a.b();
            }
        }
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            if (this.deleteMode) {
                mb();
            } else {
                ob();
            }
            return true;
        }
        if (itemId == R$id.menu_del) {
            kb();
            return true;
        }
        if (itemId == R$id.cancel_select) {
            mb();
            return true;
        }
        if (itemId != R$id.select_all) {
            return super.onOptionsItemSelected(item);
        }
        TemplateImageManageAdapter templateImageManageAdapter = this.adapter;
        if (templateImageManageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateImageManageAdapter = null;
        }
        templateImageManageAdapter.V();
        Sb();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (!this.deleteMode) {
            Ub();
        }
        return super.onPrepareOptionsMenu(menu);
    }

    public final void qb() {
        View viewFindViewById = findViewById(R$id.btn_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIButton cOUIButton = (COUIButton) viewFindViewById;
        this.deleteButton = cOUIButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            cOUIButton = null;
        }
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ttm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                TemplateImageManageActivity.rb(this.i, view);
            }
        });
    }

    public final void sb() {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.normalToolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(getString(R$string.watch_face_template_manage_content_title));
        COUIToolbar cOUIToolbar3 = this.normalToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setIsTitleCenterStyle(false);
        COUIToolbar cOUIToolbar4 = this.normalToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalToolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        initToolbar(this, cOUIToolbar2, true);
        fb();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) {
        this.maxImageCount = RangesKt.coerceAtLeast(kum.a.f(), 1);
        sb();
        qb();
        ub();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: tb, reason: merged with bridge method [inline-methods] */
    public lum sa() {
        return new mum();
    }
}
