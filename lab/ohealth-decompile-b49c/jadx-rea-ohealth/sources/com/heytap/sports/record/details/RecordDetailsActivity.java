package com.heytap.sports.record.details;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.RedDotMenuView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.sport.IWatchSportAutoJumpService;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$menu;
import com.heytap.sports.R$string;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.BaseRecordHeaderCard;
import com.heytap.sports.record.details.cards.HeaderMapCard;
import com.heytap.sports.record.details.cards.e0;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sports.record.merge.SkiMergeListActivity;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.SportSummaryBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.eja;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gpk;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.meh;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.my0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.oig;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q88;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.x31;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xt7;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.platform.account.webview.constant.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/RecordDetailsActivity")
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 ¹\u00012\u00020\u00012\u00020\u0002:\u0002º\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J-\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0005H\u0014¢\u0006\u0004\b$\u0010\tJ\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b%\u0010\tJ\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0004J\u001f\u00102\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\fJ\u0019\u00106\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b8\u0010,J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0004J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0004J\u0017\u0010?\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bB\u0010@J\u0019\u0010E\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010K\u001a\u00020\u0007H\u0002¢\u0006\u0004\bK\u0010\u0004J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0004J\u0010\u0010M\u001a\u00020\u0007H\u0082@¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00132\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bT\u0010UJ\u0018\u0010W\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\nH\u0082@¢\u0006\u0004\bW\u0010XJ)\u0010[\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b[\u0010\\J%\u0010b\u001a\u00020\u00072\u0006\u0010^\u001a\u00020]2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_H\u0002¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u0004\u0018\u00010O2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\nH\u0002¢\u0006\u0004\bg\u0010(J\u0017\u0010i\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u0010H\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0007H\u0002¢\u0006\u0004\bk\u0010\u0004J\u001f\u0010p\u001a\b\u0012\u0004\u0012\u00020o0n2\b\u0010m\u001a\u0004\u0018\u00010lH\u0002¢\u0006\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR(\u0010|\u001a\u0004\u0018\u00010v2\b\u0010w\u001a\u0004\u0018\u00010v8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0017\u0010\u0096\u0001\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010¢\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0095\u0001R\"\u0010¦\u0001\u001a\u000b\u0012\u0004\u0012\u00020l\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¨\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u0095\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010²\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0095\u0001R\u0019\u0010´\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u00ad\u0001R\u0017\u0010¶\u0001\u001a\u00020\u00138\u0002X\u0082D¢\u0006\b\n\u0006\bµ\u0001\u0010¯\u0001R\u0019\u0010¸\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u00ad\u0001¨\u0006»\u0001"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/health/base/view/RedDotMenuView$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "allowViewSizeControl", Constants.JS_ACTION_ON_RESUME, "finish", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onStart", "onStop", "outState", "onSaveInstanceState", "onRestoreInstanceState", "isShow", "T9", "(Z)V", "Landroid/content/Intent;", "intent", "startActivity", "(Landroid/content/Intent;)V", "Pa", "ob", "", "startTimestamp", "endTimestamp", "Ya", "(JJ)V", "Wa", "clientDataId", "Za", "(Ljava/lang/String;)V", "Na", "initView", "initToolbar", "Ua", "sb", "", "scrollOffset", "rb", "(F)V", "Fa", "mb", "Lcom/heytap/health/account/AccountUserInfo;", "result", "ab", "(Lcom/heytap/health/account/AccountUserInfo;)V", "kb", "(Landroid/view/MenuItem;)V", "qb", "Ia", "Ga", "Xa", "eb", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "bitmap", "jb", "(Landroid/graphics/Bitmap;)V", "key", "ib", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "hasRoute", "gb", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasLongImage", ServiceNodeBundleKeys.DEVICE_NAME, "hb", "(ZZLjava/lang/String;)V", "Lcom/heytap/health/base/share/SportShareDataBean;", "dataBean", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "dataTypes", "lb", "(Lcom/heytap/health/base/share/SportShareDataBean;Ljava/util/List;)V", "Ha", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "isNewRecord", "fb", "layoutId", "Oa", "(I)V", "nb", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "pb", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Ljava/util/List;", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "value", "j", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "Ma", "()Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard;", "k", "Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard;", "mHeaderCard", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mTool", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/Menu;", "mMenu", "Lcom/heytap/health/base/view/RedDotMenuView;", "n", "Lcom/heytap/health/base/view/RedDotMenuView;", "redDotMenuView", "Landroid/view/View;", "o", "Landroid/view/View;", "mTitleViewMask", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", TtmlNode.TAG_P, "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "mTopLineView", "q", "I", "mStandardScroll", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "r", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "model", "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "chartModel", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "u", "sportMode", "Landroidx/activity/result/ActivityResultLauncher;", "v", "Landroidx/activity/result/ActivityResultLauncher;", "mResultLauncher", "w", "mFrom", "x", "Lcom/heytap/health/account/AccountUserInfo;", "accountUserInfo", "y", "Z", "z", "Ljava/lang/String;", "id", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "trackType", "B", "jumpRecordDetailsChartActivity", "C", "JUMP_CHART", "D", "backToMain", ExifInterface.LONGITUDE_EAST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsActivity.kt\ncom/heytap/sports/record/details/RecordDetailsActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1014:1\n1869#2:1015\n1869#2:1016\n1740#2,3:1017\n1870#2:1020\n1870#2:1021\n1869#2,2:1022\n1869#2,2:1025\n1#3:1024\n*S KotlinDebug\n*F\n+ 1 RecordDetailsActivity.kt\ncom/heytap/sports/record/details/RecordDetailsActivity\n*L\n739#1:1015\n741#1:1016\n743#1:1017,3\n741#1:1020\n739#1:1021\n815#1:1022,2\n937#1:1025,2\n*E\n"})
/* loaded from: classes7.dex */
public final class RecordDetailsActivity extends BaseActivity implements RedDotMenuView.a {
    public static final int F = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int trackType;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean jumpRecordDetailsChartActivity;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean backToMain;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public BaseRecordHeaderCard mHeaderCard;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar mTool;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Menu mMenu;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public RedDotMenuView redDotMenuView;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View mTitleViewMask;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public CommonScrollTopLineView mTopLineView;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SportRecordViewModel model;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public SportChartDataViewModel chartModel;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport oneTimeSport;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public ActivityResultLauncher<OneTimeSport> mResultLauncher;

    /* renamed from: w, reason: from kotlin metadata */
    public int mFrom;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public AccountUserInfo accountUserInfo;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isNewRecord;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public String id;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("RecordDetailsActivity-io")));

    /* renamed from: q, reason: from kotlin metadata */
    public final int mStandardScroll = oth.a(v9k.a(), 100.0f);

    /* renamed from: u, reason: from kotlin metadata */
    public int sportMode = 10;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String JUMP_CHART = "jump_chart";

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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        public static final void c(RecordDetailsActivity recordDetailsActivity) {
            EvaluateHelper.a.i(recordDetailsActivity, recordDetailsActivity.getString(R$string.sports_running_goal));
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object obj = it.getObj();
            f2b.c("RecordDetailsActivity", "showEvaluateDialogIfNeed, " + it.getErrorCode());
            if (it.getErrorCode() == 0 && (obj instanceof List) && ((List) obj).size() >= 10) {
                final RecordDetailsActivity recordDetailsActivity = RecordDetailsActivity.this;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.whg
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecordDetailsActivity.c.c(recordDetailsActivity);
                    }
                }, 500L);
            }
        }
    }

    private final void Fa(float scrollOffset) {
        View titleView;
        float f = scrollOffset / this.mStandardScroll;
        if (f > 1.0d) {
            f = 1.0f;
        }
        f2b.c("RecordDetailsActivity", "changeToolBarTitle---dy: " + scrollOffset + ", alpha: " + f);
        COUIToolbar cOUIToolbar = this.mTool;
        if (cOUIToolbar == null || (titleView = cOUIToolbar.getTitleView()) == null) {
            return;
        }
        titleView.setAlpha(f);
    }

    private final void Ga() {
        if (q88.b(this.mFrom)) {
            eja.a(q88.b(this.mFrom));
        }
        finish();
    }

    public static final void Ja(final RecordDetailsActivity recordDetailsActivity, DialogInterface dialogInterface, int i) {
        OneTimeSport oneTimeSport;
        OneTimeSport oneTimeSport2 = recordDetailsActivity.oneTimeSport;
        if (Intrinsics.areEqual(oneTimeSport2 != null ? oneTimeSport2.getDeviceType() : null, "merge")) {
            iin.e(recordDetailsActivity.getString(R$string.sports_toast_record_delete_success));
            recordDetailsActivity.finish();
            return;
        }
        if (!wrc.f(recordDetailsActivity) || (oneTimeSport = recordDetailsActivity.oneTimeSport) == null) {
            iin.e(recordDetailsActivity.getString(com.heytap.health.base.R$string.lib_base_webview_network_not_connected));
            return;
        }
        SportRecordViewModel sportRecordViewModel = recordDetailsActivity.model;
        if (sportRecordViewModel != null) {
            Intrinsics.checkNotNull(oneTimeSport);
            MutableLiveData<Integer> mutableLiveDataI = sportRecordViewModel.I(oneTimeSport);
            if (mutableLiveDataI != null) {
                mutableLiveDataI.observe(recordDetailsActivity, new b(new Function1() { // from class: com.oplus.aiunit.vision.uhg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsActivity.Ka(this.i, (Integer) obj);
                    }
                }));
            }
        }
    }

    public static final Unit Ka(RecordDetailsActivity recordDetailsActivity, Integer num) {
        if (num != null && num.intValue() == 0) {
            iin.e(recordDetailsActivity.getString(R$string.sports_toast_record_delete_success));
            Intent intent = new Intent();
            intent.putExtra("EXTRA_KEY_RECORD_DELETE_SUCCESS", true);
            OneTimeSport oneTimeSport = recordDetailsActivity.oneTimeSport;
            recordDetailsActivity.setResult(oneTimeSport != null ? oneTimeSport.getSportMode() : 0, intent);
            recordDetailsActivity.finish();
        } else {
            iin.e(recordDetailsActivity.getString(R$string.sports_toast_record_delete_fail));
        }
        return Unit.INSTANCE;
    }

    public static final void La(DialogInterface dialogInterface, int i) {
    }

    private final void Na(Intent intent) {
        if (intent == null) {
            return;
        }
        if (!intent.hasExtra("action_launch_type")) {
            try {
                this.id = intent.getStringExtra("EXTRA_KEY_RECORD_SPORT");
                this.trackType = intent.getIntExtra("EXTRA_KEY_MOVEMENT_TYPE", 10);
            } catch (Exception e) {
                f2b.h("RecordDetailsActivity", "exception: ", e);
            }
        }
        boolean booleanExtra = intent.getBooleanExtra("EXTRA_KEY_BACK_TO_MAIN", false);
        this.backToMain = booleanExtra;
        f2b.c("RecordDetailsActivity", "handleIntent backToMain:" + booleanExtra);
    }

    private final void Pa() {
        this.mFrom = getIntent().getIntExtra("EXTRA_KEY_MOVEMENT_FROM", 0);
        this.model = (SportRecordViewModel) new ViewModelProvider(this).get(SportRecordViewModel.class);
        this.chartModel = (SportChartDataViewModel) new ViewModelProvider(this).get(SportChartDataViewModel.class);
        x31.O.set(getIntent().getIntExtra("visitFrom", Integer.MIN_VALUE));
        Na(getIntent());
        SportRecord sportRecord = new SportRecord();
        sportRecord.setClientDataId(this.id);
        sportRecord.setTrackType(this.trackType);
        this.isNewRecord = getIntent().getBooleanExtra("EXTRA_KEY_RECORD_IS_NEW", false);
        OneTimeSport oneTimeSport = (OneTimeSport) getIntent().getParcelableExtra("new_default_record");
        final SportRecordViewModel sportRecordViewModel = this.model;
        if (sportRecordViewModel != null) {
            sportRecordViewModel.Y();
            sportRecordViewModel.V(this.isNewRecord, sportRecord.getClientDataId(), oneTimeSport).observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.rhg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordDetailsActivity.Ra(this.i, sportRecordViewModel, (OneTimeSport) obj);
                }
            }));
            sportRecordViewModel.U().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.shg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordDetailsActivity.Ta(this.i, ((Integer) obj).intValue());
                }
            }));
            sportRecordViewModel.M().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.thg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordDetailsActivity.Qa(this.i, ((Integer) obj).intValue());
                }
            }));
        }
        ob();
    }

    public static final Unit Qa(RecordDetailsActivity recordDetailsActivity, int i) {
        OneTimeSport oneTimeSport;
        ActivityResultLauncher<OneTimeSport> activityResultLauncher;
        f2b.o("RecordDetailsActivity", "CardClickAction:" + i);
        if (i == 100 && (oneTimeSport = recordDetailsActivity.oneTimeSport) != null && (activityResultLauncher = recordDetailsActivity.mResultLauncher) != null) {
            activityResultLauncher.launch(oneTimeSport);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(final RecordDetailsActivity recordDetailsActivity, SportRecordViewModel sportRecordViewModel, OneTimeSport oneTimeSport) {
        Menu menu;
        MenuItem menuItemFindItem;
        if (oneTimeSport != null) {
            recordDetailsActivity.oneTimeSport = oneTimeSport;
            List<ChartUiKey> listPb = recordDetailsActivity.pb(oneTimeSport);
            SportChartDataViewModel sportChartDataViewModel = recordDetailsActivity.chartModel;
            if (sportChartDataViewModel != null) {
                sportChartDataViewModel.E(oneTimeSport.getData(), listPb, oneTimeSport.getStartTimestamp());
            }
            sportRecordViewModel.K().observe(recordDetailsActivity, new b(new Function1() { // from class: com.oplus.aiunit.vision.mhg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordDetailsActivity.Sa(this.i, (AccountUserInfo) obj);
                }
            }));
            pqc.d().a("moduleid", -1).a("element", sportRecordViewModel.X()).b();
            recordDetailsActivity.setTitle(sportRecordViewModel.X());
            recordDetailsActivity.Ya(oneTimeSport.getStartTimestamp(), oneTimeSport.getEndTimestamp());
            if (Intrinsics.areEqual("merge", oneTimeSport.getDeviceType()) && (menu = recordDetailsActivity.mMenu) != null && (menuItemFindItem = menu.findItem(R$id.share)) != null) {
                menuItemFindItem.setVisible(false);
            }
            recordDetailsActivity.Za(oneTimeSport.getClientDataId());
        } else {
            f2b.o("RecordDetailsActivity", "oneTimeSport is null ");
            iin.e(recordDetailsActivity.getString(com.heytap.health.base.R$string.lib_base_record_delete_success));
            recordDetailsActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Sa(RecordDetailsActivity recordDetailsActivity, AccountUserInfo accountUserInfo) {
        recordDetailsActivity.ab(accountUserInfo);
        return Unit.INSTANCE;
    }

    public static final Unit Ta(RecordDetailsActivity recordDetailsActivity, int i) {
        BaseRecordHeaderCard baseRecordHeaderCard = recordDetailsActivity.mHeaderCard;
        if (baseRecordHeaderCard instanceof HeaderMapCard) {
            Intrinsics.checkNotNull(baseRecordHeaderCard, "null cannot be cast to non-null type com.heytap.sports.record.details.cards.HeaderMapCard");
            ((HeaderMapCard) baseRecordHeaderCard).s2(i != 0);
        }
        return Unit.INSTANCE;
    }

    public static final void Va(RecordDetailsActivity recordDetailsActivity, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        View childAt;
        View titleView;
        if (nestedScrollView == null || (childAt = nestedScrollView.getChildAt(0)) == null || nestedScrollView.getHeight() + i2 != childAt.getHeight()) {
            float f = i2;
            recordDetailsActivity.mb(f);
            recordDetailsActivity.Fa(f);
        } else {
            COUIToolbar cOUIToolbar = recordDetailsActivity.mTool;
            if (cOUIToolbar != null && (titleView = cOUIToolbar.getTitleView()) != null) {
                titleView.setAlpha(1.0f);
            }
            View view = recordDetailsActivity.mTitleViewMask;
            if (view != null) {
                view.setAlpha(1.0f);
            }
        }
        recordDetailsActivity.qb();
    }

    public static final void bb(RecordDetailsActivity recordDetailsActivity, int i) {
        f2b.o("RecordDetailsActivity", "ski merger activity result:" + i);
        if (i == -1) {
            OneTimeSport oneTimeSportB = isn.a().b();
            recordDetailsActivity.oneTimeSport = oneTimeSportB;
            if (oneTimeSportB != null) {
                List<ChartUiKey> listPb = recordDetailsActivity.pb(oneTimeSportB);
                SportChartDataViewModel sportChartDataViewModel = recordDetailsActivity.chartModel;
                if (sportChartDataViewModel != null) {
                    sportChartDataViewModel.E(oneTimeSportB.getData(), listPb, oneTimeSportB.getStartTimestamp());
                }
            }
            Menu menu = recordDetailsActivity.mMenu;
            if (menu != null) {
                menu.removeItem(R$id.delete);
            }
        }
    }

    public static final void cb() {
        EvaluateHelper.a.h(xt7.j());
    }

    public static final void db(RecordDetailsActivity recordDetailsActivity) {
        EvaluateHelper.a.h(recordDetailsActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ib(String key, Bitmap bitmap) {
        f2b.o("RecordDetailsActivity", "send bitmap " + key + zzfjs.zzaO + bitmap.getByteCount());
        heh.b().g(new meh(key, bitmap));
    }

    private final void initToolbar() {
        this.mTool = (COUIToolbar) findViewById(R$id.include_toolbar);
        this.mTitleViewMask = findViewById(R$id.view_title_mask);
        this.mTopLineView = (CommonScrollTopLineView) findViewById(R$id.top_line_sports_record_detail);
        initToolbar(this, this.mTool, true);
        setTitle("");
        sb();
    }

    private final void initView() {
        initToolbar();
        Ua();
    }

    private final void mb(float scrollOffset) {
        float f = scrollOffset / this.mStandardScroll;
        if (f > 1.0d) {
            f = 1.0f;
        }
        f2b.c("RecordDetailsActivity", "setUpTitleViewMask---dy: " + scrollOffset + ", alpha: " + f);
        View view = this.mTitleViewMask;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    private final void qb() {
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard instanceof HeaderMapCard) {
            Intrinsics.checkNotNull(baseRecordHeaderCard, "null cannot be cast to non-null type com.heytap.sports.record.details.cards.HeaderMapCard");
            ((HeaderMapCard) baseRecordHeaderCard).r2();
        }
    }

    public final Bitmap Ha(Bitmap bitmap) {
        RecyclerView recyclerViewL;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        int iV = baseRecordHeaderCard != null ? baseRecordHeaderCard.V() : 0;
        int i = height - iV;
        RecyclerCardController recyclerCardController = this.cardController;
        Integer numValueOf = (recyclerCardController == null || (recyclerViewL = recyclerCardController.l()) == null) ? null : Integer.valueOf(recyclerViewL.getPaddingBottom());
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = i - numValueOf.intValue();
        if (iIntValue < 0) {
            return null;
        }
        return Bitmap.createBitmap(bitmap, 0, iV, width, iIntValue);
    }

    public final void Ia() {
        if (this.oneTimeSport != null) {
            new COUIAlertDialogBuilder(this).setTitle(R$string.sports_delete_record_confirm).setNeutralButton(R$string.sports_delete, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.nhg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    RecordDetailsActivity.Ja(this.i, dialogInterface, i);
                }
            }).setNegativeButton(R$string.sports_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ohg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    RecordDetailsActivity.La(dialogInterface, i);
                }
            }).create().show();
        } else {
            iin.e(getString(R$string.sports_toast_record_delete_fail));
            f2b.o("RecordDetailsActivity", "oneTimeSport == null");
        }
    }

    @Nullable
    /* renamed from: Ma, reason: from getter */
    public final RecyclerCardController getCardController() {
        return this.cardController;
    }

    public final void Oa(int layoutId) {
        Menu menu = this.mMenu;
        if (menu != null) {
            Intrinsics.checkNotNull(menu);
            menu.clear();
            getMenuInflater().inflate(layoutId, this.mMenu);
        }
    }

    @Override // com.heytap.health.base.view.RedDotMenuView.a
    public void T9(boolean isShow) {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
        hnh.m("preference_sport").D("key_sports_record_share_red_dot", false);
        RedDotMenuView redDotMenuView = this.redDotMenuView;
        if (redDotMenuView != null) {
            redDotMenuView.b(false);
        }
        Xa();
    }

    public final void Ua() {
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R$id.scroll_sports_record_details);
        View viewFindViewById = findViewById(R$id.recycler_card_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final RecyclerCardLayout recyclerCardLayout = (RecyclerCardLayout) viewFindViewById;
        this.cardController = new RecyclerCardController(this, recyclerCardLayout);
        CommonScrollTopLineView commonScrollTopLineView = this.mTopLineView;
        if (commonScrollTopLineView != null) {
            commonScrollTopLineView.m(this, nestedScrollView);
        }
        recyclerCardLayout.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.sports.record.details.RecordDetailsActivity$initRecyclerCardLayout$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                this.rb(recyclerCardLayout.computeVerticalScrollOffset());
            }
        });
        this.cardController = new RecyclerCardController(this, recyclerCardLayout);
        mb(0.0f);
        Fa(0.0f);
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.vhg
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView2, int i, int i2, int i3, int i4) {
                    RecordDetailsActivity.Va(this.a, nestedScrollView2, i, i2, i3, i4);
                }
            });
        }
    }

    public final boolean Wa() {
        Stack<Activity> stackM;
        List<Activity> list;
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("EXTRA_KEY_RECORD_SPORT") : null;
        if (stringExtra != null && stringExtra.length() != 0 && (stackM = bt.j().m()) != null && (list = CollectionsKt.toList(stackM)) != null) {
            for (Activity activity : list) {
                if (activity != this && (activity instanceof RecordDetailsActivity)) {
                    Intent intent2 = ((RecordDetailsActivity) activity).getIntent();
                    if (Intrinsics.areEqual(stringExtra, intent2 != null ? intent2.getStringExtra("EXTRA_KEY_RECORD_SPORT") : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Xa() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new RecordDetailsActivity$mapScreenShot$1(this, null), 3, null);
    }

    public final void Ya(long startTimestamp, long endTimestamp) {
        try {
            IWatchSportAutoJumpService iWatchSportAutoJumpService = (IWatchSportAutoJumpService) u1.c().g(IWatchSportAutoJumpService.class);
            if (iWatchSportAutoJumpService != null) {
                iWatchSportAutoJumpService.k3(startTimestamp, endTimestamp);
            }
        } catch (Exception e) {
            f2b.g("RecordDetailsActivity", "markViewedIfMatched exception: " + e.getMessage());
        }
    }

    public final void Za(String clientDataId) {
        if (clientDataId == null || clientDataId.length() == 0) {
            return;
        }
        try {
            sendBroadcast(new Intent("com.heytap.sports.ACTION_RECORD_READY_CLICKED").setPackage(getPackageName()).putExtra("extra_record_id", clientDataId));
        } catch (Exception e) {
            f2b.g("RecordDetailsActivity", "notifySportCastViewRecordConsumed exception: " + e.getMessage());
        }
    }

    public final void ab(AccountUserInfo result) {
        if (result == null) {
            f2b.g("RecordDetailsActivity", "onAccountUserInfo:用户信息获取失败");
            finish();
            return;
        }
        this.accountUserInfo = result;
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard == null || baseRecordHeaderCard == null) {
            return;
        }
        baseRecordHeaderCard.M0(this, result);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r13.K0(r0) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b6, code lost:
    
        if (gb(true, r0) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        if (gb(false, r0) == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object eb(Continuation<? super Unit> continuation) {
        RecordDetailsActivity$prepareMapForShare$1 recordDetailsActivity$prepareMapForShare$1;
        BaseRecordHeaderCard baseRecordHeaderCard;
        Bitmap bitmap;
        if (continuation instanceof RecordDetailsActivity$prepareMapForShare$1) {
            recordDetailsActivity$prepareMapForShare$1 = (RecordDetailsActivity$prepareMapForShare$1) continuation;
            int i = recordDetailsActivity$prepareMapForShare$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recordDetailsActivity$prepareMapForShare$1.label = i - Integer.MIN_VALUE;
            } else {
                recordDetailsActivity$prepareMapForShare$1 = new RecordDetailsActivity$prepareMapForShare$1(this, continuation);
            }
        }
        Object objG0 = recordDetailsActivity$prepareMapForShare$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recordDetailsActivity$prepareMapForShare$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG0);
            BaseRecordHeaderCard baseRecordHeaderCard2 = this.mHeaderCard;
            if (baseRecordHeaderCard2 != null) {
                if ((baseRecordHeaderCard2 != null ? Boxing.boxBoolean(baseRecordHeaderCard2.m0()) : null) != null) {
                    BaseRecordHeaderCard baseRecordHeaderCard3 = this.mHeaderCard;
                    if (baseRecordHeaderCard3 != null) {
                        recordDetailsActivity$prepareMapForShare$1.label = 1;
                    } else {
                        recordDetailsActivity$prepareMapForShare$1.label = 2;
                        if (DelayKt.delay(50L, recordDetailsActivity$prepareMapForShare$1) != coroutine_suspended) {
                            f2b.o("RecordDetailsActivity", "getMapScreenShot()");
                            baseRecordHeaderCard = this.mHeaderCard;
                            if (baseRecordHeaderCard != null) {
                            }
                            f2b.o("RecordDetailsActivity", "getMapScreenShot() bitmap==null");
                        }
                    }
                }
                return coroutine_suspended;
            }
            recordDetailsActivity$prepareMapForShare$1.label = 5;
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(objG0);
        } else if (i2 == 2) {
            ResultKt.throwOnFailure(objG0);
            f2b.o("RecordDetailsActivity", "getMapScreenShot()");
            baseRecordHeaderCard = this.mHeaderCard;
            if (baseRecordHeaderCard != null) {
                recordDetailsActivity$prepareMapForShare$1.label = 3;
                objG0 = baseRecordHeaderCard.g0(recordDetailsActivity$prepareMapForShare$1);
                if (objG0 != coroutine_suspended) {
                    bitmap = (Bitmap) objG0;
                    if (bitmap != null) {
                    }
                }
                return coroutine_suspended;
            }
            f2b.o("RecordDetailsActivity", "getMapScreenShot() bitmap==null");
            recordDetailsActivity$prepareMapForShare$1.label = 5;
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    ResultKt.throwOnFailure(objG0);
                    return Unit.INSTANCE;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG0);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objG0);
            bitmap = (Bitmap) objG0;
            if (bitmap != null) {
                jb(bitmap);
                f2b.o("RecordDetailsActivity", "getMapScreenShot() success");
                recordDetailsActivity$prepareMapForShare$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
                recordDetailsActivity$prepareMapForShare$1.I$0 = 0;
                recordDetailsActivity$prepareMapForShare$1.label = 4;
            }
            f2b.o("RecordDetailsActivity", "getMapScreenShot() bitmap==null");
            recordDetailsActivity$prepareMapForShare$1.label = 5;
        }
        Unit unit = Unit.INSTANCE;
        f2b.o("RecordDetailsActivity", "resetMap()");
        recordDetailsActivity$prepareMapForShare$1.label = 2;
        if (DelayKt.delay(50L, recordDetailsActivity$prepareMapForShare$1) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    public final void fb(boolean isNewRecord) {
        int sportMode;
        OneTimeSport oneTimeSport;
        if (!isNewRecord || (oneTimeSport = this.oneTimeSport) == null) {
            OneTimeSport oneTimeSport2 = this.oneTimeSport;
            sportMode = oneTimeSport2 != null ? oneTimeSport2.getSportMode() : 10;
        } else {
            Intrinsics.checkNotNull(oneTimeSport);
            sportMode = oneTimeSport.getSportMode();
        }
        if (sportMode == 10 || sportMode == 14 || sportMode == 16 || sportMode == 234 || sportMode == 18 || sportMode == 19) {
            Oa(R$menu.sports_menu_record_detail_delete_only);
            return;
        }
        TrackPoint trackPointJ = SportRecordDataFormatUtils.j(this.oneTimeSport);
        if (this.oneTimeSport == null || trackPointJ == null) {
            Oa(R$menu.sports_menu_record_detail_delete_only);
        } else if (ml0.n()) {
            Oa(R$menu.sports_menu_record_detail_with_output_gpx);
        } else {
            Oa(R$menu.sports_menu_record_detail);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.backToMain) {
            this.backToMain = false;
            try {
                f2b.o("RecordDetailsActivity", "Back to Main Page!");
                u1.c().a("/app/MainActivity").withFlags(603979776).withString("tab", "0").navigation(this);
            } catch (Exception e) {
                f2b.g("RecordDetailsActivity", "finish backToMain navigation exception: " + e.getMessage());
            }
        }
        super.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object gb(boolean z, Continuation<? super Unit> continuation) {
        RecordDetailsActivity$screenShotAndShare$1 recordDetailsActivity$screenShotAndShare$1;
        if (continuation instanceof RecordDetailsActivity$screenShotAndShare$1) {
            recordDetailsActivity$screenShotAndShare$1 = (RecordDetailsActivity$screenShotAndShare$1) continuation;
            int i = recordDetailsActivity$screenShotAndShare$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recordDetailsActivity$screenShotAndShare$1.label = i - Integer.MIN_VALUE;
            } else {
                recordDetailsActivity$screenShotAndShare$1 = new RecordDetailsActivity$screenShotAndShare$1(this, continuation);
            }
        }
        Object objWithContext = recordDetailsActivity$screenShotAndShare$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recordDetailsActivity$screenShotAndShare$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (this.accountUserInfo == null || this.oneTimeSport == null) {
                iin.e(getString(com.heytap.health.base.R$string.lib_base_http_exception_data_parse_error));
                Ga();
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            RecordDetailsActivity$screenShotAndShare$hasLongImage$1 recordDetailsActivity$screenShotAndShare$hasLongImage$1 = new RecordDetailsActivity$screenShotAndShare$hasLongImage$1(this, null);
            recordDetailsActivity$screenShotAndShare$1.Z$0 = z;
            recordDetailsActivity$screenShotAndShare$1.label = 1;
            objWithContext = BuildersKt.withContext(main, recordDetailsActivity$screenShotAndShare$hasLongImage$1, recordDetailsActivity$screenShotAndShare$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = recordDetailsActivity$screenShotAndShare$1.Z$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        String strW = baseRecordHeaderCard != null ? baseRecordHeaderCard.getDeviceName() : null;
        if (strW == null || strW.length() == 0) {
            strW = getString(com.heytap.health.base.R$string.lib_base_share_title_health);
        }
        hb(z, zBooleanValue, strW);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb(boolean hasRoute, boolean hasLongImage, String deviceName) {
        String str;
        String str2;
        kqi kqiVarJ0;
        List<com.heytap.health.base.view.recyclercard.a> listK;
        OneTimeSport oneTimeSport = this.oneTimeSport;
        AccountUserInfo accountUserInfo = this.accountUserInfo;
        String str3 = accountUserInfo != null ? accountUserInfo.avatarUrl : null;
        if (accountUserInfo != null) {
            String str4 = str3;
            str2 = accountUserInfo.userName;
            str = str4;
        } else {
            str = str3;
            str2 = null;
        }
        SportShareDataBean sportShareDataBeanC = gpk.c(oneTimeSport, str, str2, deviceName, hasRoute, hasLongImage, this);
        sportShareDataBeanC.setDeviceName(deviceName);
        OneTimeSport oneTimeSport2 = this.oneTimeSport;
        Integer numValueOf = oneTimeSport2 != null ? Integer.valueOf(oneTimeSport2.getSportMode()) : null;
        sportShareDataBeanC.setChangePicBg(true);
        List listMutableListOf = CollectionsKt.mutableListOf("max_speed", "ski_duration", "ski_max_drop", "trip_count");
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null) {
            if (baseRecordHeaderCard.c0().size() > 0) {
                ArrayList arrayList = new ArrayList();
                int size = baseRecordHeaderCard.c0().size();
                int i = 0;
                while (i < size) {
                    SportSummaryBean sportSummaryBean = baseRecordHeaderCard.c0().get(i);
                    if (numValueOf != null && numValueOf.intValue() == 705) {
                        arrayList.add(new DataType(sportSummaryBean.o().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity())), false, listMutableListOf.contains(sportSummaryBean.getShareName()), sportSummaryBean.p().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity())), sportSummaryBean.q().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity()))));
                    } else {
                        arrayList.add(new DataType(sportSummaryBean.o().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity())), false, i < 3, sportSummaryBean.p().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity())), sportSummaryBean.q().invoke(this, Integer.valueOf(sportSummaryBean.getQuantity()))));
                    }
                    i++;
                }
                RecyclerCardController recyclerCardController = this.cardController;
                if (recyclerCardController != null && (listK = recyclerCardController.k()) != null) {
                    for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
                        if (aVar.c() && (aVar instanceof e0)) {
                            for (DataType dataType : ((e0) aVar).w()) {
                                if (!arrayList.isEmpty()) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (Intrinsics.areEqual(dataType.getName(), ((DataType) it.next()).getName())) {
                                            break;
                                        }
                                    }
                                }
                                arrayList.add(dataType);
                            }
                        }
                    }
                }
                DataType dataTypeU = baseRecordHeaderCard.U();
                if (dataTypeU != null) {
                    if (numValueOf == null || !bfk.b(numValueOf.intValue())) {
                        arrayList.add(dataTypeU);
                    } else {
                        arrayList.add(new DataType(dataTypeU.getName(), dataTypeU.getStable(), dataTypeU.getSelected(), null, dataTypeU.getValue()));
                    }
                }
                sportShareDataBeanC.setDataTypes(nk8.g(arrayList));
                Intrinsics.checkNotNull(sportShareDataBeanC);
                lb(sportShareDataBeanC, arrayList);
            }
            if (numValueOf != null && numValueOf.intValue() == 705 && (kqiVarJ0 = baseRecordHeaderCard.getSkiField()) != null) {
                sportShareDataBeanC.setSticker(kqiVarJ0.getName());
                sportShareDataBeanC.setStickerDarkIcon(kqiVarJ0.getDarkIcon());
                sportShareDataBeanC.setStickerLightIcon(kqiVarJ0.getLightIcon());
            }
        }
        if ((numValueOf != null && numValueOf.intValue() == 1) || ((numValueOf != null && numValueOf.intValue() == 41) || (numValueOf != null && numValueOf.intValue() == 101))) {
            sportShareDataBeanC.setImgCardCode("02");
        } else if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 102)) {
            sportShareDataBeanC.setImgCardCode("03");
        } else if ((numValueOf != null && numValueOf.intValue() == 106) || ((numValueOf != null && numValueOf.intValue() == 36) || ((numValueOf != null && numValueOf.intValue() == 37) || (numValueOf != null && numValueOf.intValue() == 506)))) {
            sportShareDataBeanC.setImgCardCode("08");
        } else if ((numValueOf != null && numValueOf.intValue() == 100) || ((numValueOf != null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 40) || ((numValueOf != null && numValueOf.intValue() == 17) || ((numValueOf != null && numValueOf.intValue() == 13) || ((numValueOf != null && numValueOf.intValue() == 15) || ((numValueOf != null && numValueOf.intValue() == 21) || ((numValueOf != null && numValueOf.intValue() == 22) || (numValueOf != null && numValueOf.intValue() == 909))))))))) {
            sportShareDataBeanC.setImgCardCode("01");
        } else if ((numValueOf != null && numValueOf.intValue() == 113) || (numValueOf != null && numValueOf.intValue() == 1001)) {
            sportShareDataBeanC.setImgCardCode("09");
        } else {
            sportShareDataBeanC.setChangePicBg(false);
        }
        sportShareDataBeanC.setImgPageCode("3006");
        BaseRecordHeaderCard baseRecordHeaderCard2 = this.mHeaderCard;
        DataType dataTypeU2 = baseRecordHeaderCard2 != null ? baseRecordHeaderCard2.U() : null;
        sportShareDataBeanC.setDataUnit(dataTypeU2 != null ? dataTypeU2.getUnit() : null);
        sportShareDataBeanC.setMainData(dataTypeU2 != null ? dataTypeU2.getName() : null);
        OneTimeSport oneTimeSport3 = this.oneTimeSport;
        if (oneTimeSport3 != null) {
            sportShareDataBeanC.setClientId(oneTimeSport3.getClientDataId());
            SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport3.getMetaData(), SportMetaData.class);
            if (Intrinsics.areEqual(oneTimeSport3.getDeviceType(), o56.i)) {
                String sportName = sportMetaData != null ? sportMetaData.getSportName() : null;
                if (sportName != null && sportName.length() != 0) {
                    sportShareDataBeanC.setRecordListName(sportMetaData.getSportName());
                }
            }
        }
        u1.c().a("/sports/SportShareActivity").withParcelable("sportShareDataKey", sportShareDataBeanC).withInt("EXTRA_KEY_MOVEMENT_FROM", this.mFrom).withBoolean("EXTRA_KEY_RECORD_IS_NEW", this.isNewRecord).withParcelable("new_default_record", getIntent().getParcelableExtra("new_default_record")).navigation();
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    public final void jb(Bitmap bitmap) {
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new RecordDetailsActivity$sendMapScreenShot$1(this, bitmap, null), 3, null);
    }

    public final void kb(MenuItem item) {
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null) {
            Intrinsics.checkNotNull(baseRecordHeaderCard);
            if (baseRecordHeaderCard.m0()) {
                String strValueOf = String.valueOf(item.getTitle());
                int i = R$string.sports_hide_map;
                if (!TextUtils.equals(strValueOf, getString(i))) {
                    BaseRecordHeaderCard baseRecordHeaderCard2 = this.mHeaderCard;
                    Intrinsics.checkNotNull(baseRecordHeaderCard2);
                    baseRecordHeaderCard2.U0(true);
                    item.setTitle(getString(i));
                    return;
                }
                my0.e(this.sportMode);
                BaseRecordHeaderCard baseRecordHeaderCard3 = this.mHeaderCard;
                Intrinsics.checkNotNull(baseRecordHeaderCard3);
                baseRecordHeaderCard3.U0(false);
                item.setTitle(getString(R$string.sports_show_map));
            }
        }
    }

    public final void lb(SportShareDataBean dataBean, List<DataType> dataTypes) {
        ArrayList arrayList = new ArrayList();
        for (DataType dataType : dataTypes) {
            if (!dataType.getStable()) {
                arrayList.add(dataType);
            }
        }
        try {
            if (arrayList.size() > 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s%s\n%s", Arrays.copyOf(new Object[]{((DataType) arrayList.get(0)).getValue(), ((DataType) arrayList.get(0)).getUnit(), ((DataType) arrayList.get(0)).getName()}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dataBean.setSubInfoLeft(str);
            }
            if (arrayList.size() > 1) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("%s%s\n%s", Arrays.copyOf(new Object[]{((DataType) arrayList.get(1)).getValue(), ((DataType) arrayList.get(1)).getUnit(), ((DataType) arrayList.get(1)).getName()}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                dataBean.setSubInfoMiddle(str2);
            }
            if (arrayList.size() > 2) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String str3 = String.format("%s%s\n%s", Arrays.copyOf(new Object[]{((DataType) arrayList.get(2)).getValue(), ((DataType) arrayList.get(2)).getUnit(), ((DataType) arrayList.get(2)).getName()}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                dataBean.setSubInfoRight(str3);
            }
        } catch (Exception e) {
            f2b.g("RecordDetailsActivity", "setSubInfo error,message is " + e.getMessage());
        }
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        String strE0 = baseRecordHeaderCard != null ? baseRecordHeaderCard.e0() : null;
        if (strE0 == null) {
            strE0 = "";
        }
        dataBean.setMainInfo(strE0);
    }

    public final void nb() {
        Menu menu = this.mMenu;
        Intrinsics.checkNotNull(menu);
        int i = R$id.share;
        this.redDotMenuView = (RedDotMenuView) menu.findItem(i).getActionView();
        if (xim.z()) {
            RedDotMenuView redDotMenuView = this.redDotMenuView;
            Intrinsics.checkNotNull(redDotMenuView);
            redDotMenuView.setIcon(R$drawable.lib_base_menu_share_xiaomi);
        } else {
            RedDotMenuView redDotMenuView2 = this.redDotMenuView;
            Intrinsics.checkNotNull(redDotMenuView2);
            redDotMenuView2.setIcon(R$drawable.lib_base_menu_share);
        }
        boolean zH = hnh.m("preference_sport").h("key_sports_record_share_red_dot", true);
        RedDotMenuView redDotMenuView3 = this.redDotMenuView;
        Intrinsics.checkNotNull(redDotMenuView3);
        redDotMenuView3.b(zH);
        Menu menu2 = this.mMenu;
        Intrinsics.checkNotNull(menu2);
        menu2.findItem(i).setVisible(!iln.d());
        RedDotMenuView redDotMenuView4 = this.redDotMenuView;
        Intrinsics.checkNotNull(redDotMenuView4);
        redDotMenuView4.setListener(this);
    }

    public final void ob() {
        if (!EvaluateHelper.a.d()) {
            f2b.c("RecordDetailsActivity", "showEvaluateDialogIfNeed do not needShowEvaluate");
            return;
        }
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        long jM = companion.a(applicationContext, "sport_data_store").m("first_start_time", -1L);
        f2b.c("RecordDetailsActivity", "showEvaluateDialogIfNeed firstStartTime " + jM);
        if (jM > 0) {
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1041);
            dataReadOption.setReadSportMode(100);
            dataReadOption.setStartTime(jM);
            dataReadOption.setEndTime(System.currentTimeMillis());
            ((wdd) SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).h0(mqh.d()).P0(kfh.b(this))).d(new c());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        if (Wa()) {
            finish();
            return;
        }
        setContentView(R$layout.sports_activity_record_details);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        this.mResultLauncher = registerForActivityResult(new ActivityResultContract<OneTimeSport, Integer>() { // from class: com.heytap.sports.record.details.RecordDetailsActivity.onCreate.2
            @Override // androidx.activity.result.contract.ActivityResultContract
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Intent createIntent(Context context, OneTimeSport input) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input, "input");
                return SkiMergeListActivity.INSTANCE.a(context, input);
            }

            @Override // androidx.activity.result.contract.ActivityResultContract
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer parseResult(int resultCode, Intent intent) {
                return Integer.valueOf(resultCode);
            }
        }, new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.qhg
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RecordDetailsActivity.bb(this.a, ((Integer) obj).intValue());
            }
        });
        initView();
        Pa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.mMenu = menu;
        fb(getIntent().getBooleanExtra("EXTRA_KEY_RECORD_IS_NEW", false));
        MenuItem menuItemFindItem = menu.findItem(R$id.share);
        if (xim.z()) {
            menuItemFindItem.setIcon(R$drawable.lib_base_menu_share_xiaomi);
        } else {
            menuItemFindItem.setIcon(R$drawable.lib_base_menu_share);
        }
        nb();
        Menu menu2 = this.mMenu;
        Intrinsics.checkNotNull(menu2);
        return super.onCreateOptionsMenu(menu2);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R$id.map) {
            kb(item);
        } else if (itemId == R$id.delete) {
            Ia();
        } else if (itemId == R$id.share) {
            Xa();
        } else if (itemId == R$id.gpx && ml0.n()) {
            BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
            HeaderMapCard headerMapCard = baseRecordHeaderCard instanceof HeaderMapCard ? (HeaderMapCard) baseRecordHeaderCard : null;
            if (headerMapCard != null) {
                headerMapCard.B1();
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        f2b.c("RecordDetailsActivity", "onRequestPermissionsResult()");
        PermissionsUtil.e(requestCode, permissions, grantResults, this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        boolean z = savedInstanceState.getBoolean(this.JUMP_CHART);
        f2b.c("RecordDetailsActivity", "onRestoreInstanceState show " + z);
        if (z) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.phg
                @Override // java.lang.Runnable
                public final void run() {
                    RecordDetailsActivity.cb();
                }
            }, 800L);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.jumpRecordDetailsChartActivity) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lhg
                @Override // java.lang.Runnable
                public final void run() {
                    RecordDetailsActivity.db(this.i);
                }
            }, 800L);
            this.jumpRecordDetailsChartActivity = false;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null) {
            baseRecordHeaderCard.u0(outState);
        }
        f2b.c("RecordDetailsActivity", "onSaveInstanceState jumpRecordDetailsChartActivity " + this.jumpRecordDetailsChartActivity);
        outState.putBoolean(this.JUMP_CHART, this.jumpRecordDetailsChartActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null) {
            baseRecordHeaderCard.y0();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null) {
            baseRecordHeaderCard.A0();
        }
    }

    public final List<ChartUiKey> pb(OneTimeSport oneTimeSport) {
        SportRecordViewModel sportRecordViewModel = this.model;
        if (sportRecordViewModel != null) {
            sportRecordViewModel.C(oneTimeSport);
        }
        List<com.heytap.health.base.view.recyclercard.a> listA = oig.a.a(oneTimeSport);
        if (!listA.isEmpty() && (listA.get(0) instanceof BaseRecordHeaderCard)) {
            com.heytap.health.base.view.recyclercard.a aVar = listA.get(0);
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.heytap.sports.record.details.cards.BaseRecordHeaderCard");
            this.mHeaderCard = (BaseRecordHeaderCard) aVar;
        }
        BaseRecordHeaderCard baseRecordHeaderCard = this.mHeaderCard;
        if (baseRecordHeaderCard != null && baseRecordHeaderCard.l0()) {
            f2b.o("RecordDetailsActivity", "changeToolBar in record");
            Fa(0.0f);
        }
        RecyclerCardController recyclerCardController = this.cardController;
        if (recyclerCardController != null) {
            recyclerCardController.j(listA);
        }
        ArrayList arrayList = new ArrayList();
        for (com.heytap.health.base.view.recyclercard.a aVar2 : listA) {
            if (aVar2 instanceof e0) {
                e0 e0Var = (e0) aVar2;
                if (!e0Var.q().isEmpty()) {
                    arrayList.addAll(e0Var.q());
                }
            }
        }
        return arrayList;
    }

    public final void rb(float scrollOffset) {
        float f = scrollOffset / this.mStandardScroll;
        if (f > 1.0d) {
            f = 1.0f;
        }
        f2b.c("RecordDetailsActivity", "setUpTitleViewMask---dy: " + scrollOffset + ", alpha: " + f);
        View view = this.mTitleViewMask;
        Intrinsics.checkNotNull(view);
        view.setAlpha(f);
        COUIToolbar cOUIToolbar = this.mTool;
        View titleView = cOUIToolbar != null ? cOUIToolbar.getTitleView() : null;
        Intrinsics.checkNotNull(titleView, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) titleView).setAlpha(f);
    }

    public final void sb() {
        COUIToolbar cOUIToolbar = this.mTool;
        View titleView = cOUIToolbar != null ? cOUIToolbar.getTitleView() : null;
        Intrinsics.checkNotNull(titleView, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) titleView).setAlpha(0.0f);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(@Nullable Intent intent) {
        super.startActivity(intent);
        ComponentName component = intent != null ? intent.getComponent() : null;
        if (component != null) {
            boolean zAreEqual = Intrinsics.areEqual(component.getClassName(), RecordDetailsChartActivity.class.getName());
            this.jumpRecordDetailsChartActivity = zAreEqual;
            f2b.c("RecordDetailsActivity", "startActivity jumpRecordDetailsChartActivity " + zAreEqual);
        }
    }
}
