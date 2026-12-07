package com.heytap.health.watchface.business.creation.category.template;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.facekit.api.logging.FaceKitLogLevel;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.ui.ViewPager2Helper;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateLoadResult;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportContext;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.a;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.fragment.DataSourceCategoryBottomSheetDialogFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.DataSourceCategorySheetItem;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateCustomAssetStore;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.preview.EditMode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.CatalogRefreshResult;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewAdapter;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.ApplyBiSnapshot;
import com.oplus.aiunit.vision.TemplateConfig;
import com.oplus.aiunit.vision.TemplateEditSessionContext;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateTabConfig;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.ftm;
import com.oplus.aiunit.vision.gp9;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kum;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.l78;
import com.oplus.aiunit.vision.mvm;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qum;
import com.oplus.aiunit.vision.qym;
import com.oplus.aiunit.vision.tdi;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.tyg;
import com.oplus.aiunit.vision.u0n;
import com.oplus.aiunit.vision.vd7;
import com.oplus.aiunit.vision.wd7;
import com.oplus.aiunit.vision.yl0;
import com.oplus.aiunit.vision.z15;
import com.oplus.aiunit.vision.zl0;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/TemplateEditActivity")
@Metadata(d1 = {"\u0000¨\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u009c\u0002\b\u0007\u0018\u0000 à\u00022\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0002á\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0007J'\u0010#\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0007J\u001f\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020!2\u0006\u0010\t\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\n2\u0006\u0010+\u001a\u00020!2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u0007J\u001d\u00107\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b7\u00108J-\u0010>\u001a\u00020\n2\f\u0010;\u001a\b\u0018\u000109R\u00020:2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\nH\u0002¢\u0006\u0004\b@\u0010\u0007J\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\u0007J\u0017\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020FH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010\fJ\u001f\u0010T\u001a\u00020\b2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ!\u0010W\u001a\u00020\n2\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u000104H\u0002¢\u0006\u0004\bW\u00108J\u000f\u0010X\u001a\u00020\nH\u0002¢\u0006\u0004\bX\u0010\u0007J\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J\u001a\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010\\\u001a\u00020YH\u0082@¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u0004\u0018\u00010]2\u0006\u0010\\\u001a\u00020YH\u0002¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u0004\u0018\u00010B2\u0006\u0010b\u001a\u00020BH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\n2\u0006\u0010\\\u001a\u00020YH\u0002¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u0004\u0018\u00010B2\u0006\u0010\\\u001a\u00020YH\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010k\u001a\u00020F2\u0006\u0010i\u001a\u00020B2\u0006\u0010j\u001a\u00020BH\u0002¢\u0006\u0004\bk\u0010lJ\u001f\u0010o\u001a\u00020\n2\u0006\u0010n\u001a\u00020m2\u0006\u0010\\\u001a\u00020YH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\nH\u0002¢\u0006\u0004\bq\u0010\u0007J\u000f\u0010r\u001a\u00020\nH\u0002¢\u0006\u0004\br\u0010\u0007J\u001d\u0010u\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020B2\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ+\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0011\u0018\u00010{2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001104H\u0002¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020F2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0080\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\fJ\u0011\u0010\u0082\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0082\u0001\u0010\u0007J\u0019\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0083\u0001\u0010\fJ\u0011\u0010\u0084\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0007J\u0011\u0010\u0085\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0007J\u0011\u0010\u0086\u0001\u001a\u00020FH\u0002¢\u0006\u0005\b\u0086\u0001\u0010HJ\u0011\u0010\u0087\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u0007J\u001b\u0010\u0089\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001e\u0010\u008d\u0001\u001a\u00020\n2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0012\u0010\u008f\u0001\u001a\u00020!H\u0014¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020\u0003H\u0014¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00020BH\u0014¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020FH\u0016¢\u0006\u0005\b\u0095\u0001\u0010HJ\u001c\u0010\u0098\u0001\u001a\u00020\n2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00020F2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001e\u0010\u009c\u0001\u001a\u00020\n2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0014¢\u0006\u0006\b\u009c\u0001\u0010\u008e\u0001J\u001c\u0010\u009f\u0001\u001a\u00020F2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J4\u0010¥\u0001\u001a\u00020\n2\u0007\u0010¡\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020B2\u0007\u0010£\u0001\u001a\u00020,2\u0007\u0010¤\u0001\u001a\u00020F¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0019\u0010¨\u0001\u001a\u00020\n2\u0007\u0010§\u0001\u001a\u00020F¢\u0006\u0006\b¨\u0001\u0010\u008a\u0001J\u0011\u0010©\u0001\u001a\u00020\nH\u0000¢\u0006\u0005\b©\u0001\u0010\u0007J\"\u0010«\u0001\u001a\u00020\n2\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\b04H\u0096@¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001e\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\bH\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001e\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\bH\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J)\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\b2\b\u0010µ\u0001\u001a\u00030´\u0001H\u0096@¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0011\u0010¸\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b¸\u0001\u0010\u0007J\u001c\u0010»\u0001\u001a\u00020\n2\b\u0010º\u0001\u001a\u00030¹\u0001H\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001J(\u0010¾\u0001\u001a\u00020\n2\t\b\u0002\u0010½\u0001\u001a\u00020F2\u000b\b\u0002\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u000f\u0010À\u0001\u001a\u00020\n¢\u0006\u0005\bÀ\u0001\u0010\u0007J\u001d\u0010Á\u0001\u001a\u00020\n2\u000b\b\u0002\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u000f\u0010Ã\u0001\u001a\u00020\n¢\u0006\u0005\bÃ\u0001\u0010\u0007J\u0011\u0010Ä\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\bÄ\u0001\u0010\u0007J\u0011\u0010Å\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\bÅ\u0001\u0010\u0007J\u0011\u0010Æ\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\bÆ\u0001\u0010\u0007J\u001a\u0010È\u0001\u001a\u00020\n2\u0007\u0010Ç\u0001\u001a\u00020BH\u0016¢\u0006\u0005\bÈ\u0001\u0010EJ\u0011\u0010É\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\bÉ\u0001\u0010\u0007J&\u0010Î\u0001\u001a\u00020\n2\b\u0010Ë\u0001\u001a\u00030Ê\u00012\b\u0010Í\u0001\u001a\u00030Ì\u0001H\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ð\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\bÐ\u0001\u0010\u0007J\u001e\u0010Ó\u0001\u001a\u00020F2\n\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u0001H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u001c\u0010×\u0001\u001a\u00020F2\b\u0010Ö\u0001\u001a\u00030Õ\u0001H\u0016¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0011\u0010Ù\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\bÙ\u0001\u0010\u0007R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001b\u0010ß\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0019\u0010â\u0001\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001a\u0010æ\u0001\u001a\u00030ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001a\u0010ê\u0001\u001a\u00030ç\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010î\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0019\u0010ñ\u0001\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001a\u0010ó\u0001\u001a\u00030ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bò\u0001\u0010å\u0001R\u0019\u0010ö\u0001\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0019\u0010ø\u0001\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b÷\u0001\u0010õ\u0001R\u001a\u0010ü\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001a\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0019\u0010\u0085\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010á\u0001R\u0019\u0010\u0087\u0002\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0002\u0010õ\u0001R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0019\u0010\u008c\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010á\u0001R\u001b\u0010\u008e\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u0089\u0002R\u0019\u0010\u0090\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010á\u0001R\u0019\u0010\u0092\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010á\u0001R\u0019\u0010\u0093\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010á\u0001R\u0019\u0010\u0095\u0002\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010á\u0001R\u001a\u0010\u0098\u0002\u001a\u00030´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u001c\u0010\u009b\u0002\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0018\u0010\u009f\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001e\u0010£\u0002\u001a\t\u0012\u0004\u0012\u0002050 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001c\u0010«\u0002\u001a\u0005\u0018\u00010¨\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R!\u0010°\u0002\u001a\u00030¬\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002R\u0019\u0010²\u0002\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0002\u0010õ\u0001R\u001a\u0010¶\u0002\u001a\u00030³\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R\u001a\u0010º\u0002\u001a\u00030·\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u001b\u0010½\u0002\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u001c\u0010Á\u0002\u001a\u0005\u0018\u00010¾\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R!\u0010Æ\u0002\u001a\u00030Â\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0002\u0010\u00ad\u0002\u001a\u0006\bÄ\u0002\u0010Å\u0002R\u001c\u0010Ê\u0002\u001a\u0005\u0018\u00010Ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u001c\u0010Î\u0002\u001a\u0005\u0018\u00010Ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R!\u0010Ó\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00020Ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002R\u0018\u0010×\u0002\u001a\u00030Ô\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\u0018\u0010Û\u0002\u001a\u00030Ø\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001a\u0010ß\u0002\u001a\u0005\u0018\u00010Ü\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002¨\u0006â\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceSyncActivity;", "Lcom/oplus/aiunit/vision/gp9;", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateEditPresenter;", "Lcom/oplus/aiunit/vision/kym;", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper$b;", "<init>", "()V", "", "position", "", "tc", "(I)V", "wd", "dc", "pc", "yc", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "cc", "(ILcom/oplus/aiunit/vision/azm;)V", "Xd", "(Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/azm;", "xc", "Cd", "nc", "Sd", "Uc", "Dd", "Landroid/view/ViewGroup;", "root", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Landroid/view/View;", "toolbar", "gd", "(Landroid/view/ViewGroup;Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;Landroid/view/View;)V", "bc", "(Landroid/view/View;)V", "uc", "insetPx", "Zb", "Ic", "page", "", "ac", "(Landroid/view/View;F)V", "viewId", "scale", "Yb", "(Landroid/view/View;IF)V", "qd", "", "Lcom/oplus/aiunit/vision/b2n;", "configs", "Qc", "(Ljava/util/List;)V", "Lcom/google/android/material/tabs/TabLayout$TabView;", "Lcom/google/android/material/tabs/TabLayout;", "itemView", "startMargin", "endMargin", "Bd", "(Lcom/google/android/material/tabs/TabLayout$TabView;II)V", "Ec", "gc", "", "categoryId", "Xb", "(Ljava/lang/String;)V", "", "hc", "()Z", "Lcom/oplus/aiunit/vision/x2n;", "state", "fc", "(Lcom/oplus/aiunit/vision/x2n;)V", "hideLeadingIcon", "lc", "(Z)I", "frameCount", "be", "index", DataCollection.COUNT, "ed", "(II)I", "frames", "nd", "ic", "Lcom/oplus/aiunit/vision/bsm;", "td", "()Lcom/oplus/aiunit/vision/bsm;", "session", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "bd", "(Lcom/oplus/aiunit/vision/bsm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cd", "(Lcom/oplus/aiunit/vision/bsm;)Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "packageName", "md", "(Ljava/lang/String;)Ljava/lang/String;", "dd", "(Lcom/oplus/aiunit/vision/bsm;)V", "ud", "(Lcom/oplus/aiunit/vision/bsm;)Ljava/lang/String;", "rootDir", "configFileName", "ad", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", "result", "Dc", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;Lcom/oplus/aiunit/vision/bsm;)V", "Yd", "pd", "Lcom/oplus/aiunit/vision/qnm;", "template", "jc", "(Lcom/oplus/aiunit/vision/qnm;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "sc", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;)Ljava/lang/String;", "Lkotlin/Pair;", "sd", "(Ljava/util/List;)Lkotlin/Pair;", "Zc", "(I)Z", "retry", "vc", "Ac", "vd", "Ad", "rd", "Yc", "id", "hasFocus", "onWindowFocusChanged", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "z6", "(Landroid/os/Bundle;)V", "wa", "()Landroid/view/View;", "Hc", "()Lcom/heytap/health/watchface/business/creation/category/template/TemplateEditPresenter;", "xa", "()Ljava/lang/String;", "isFullScreen", "Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "configStatusBar", "(Lcom/heytap/health/base/base/BaseActivity;)V", "isStatusBarLight", "(Lcom/heytap/health/base/base/BaseActivity;)Z", "ta", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "stage", "text", "progress", XmlReader.VALUE_ENABLE, "Zd", "(ILjava/lang/String;FZ)V", "visible", "yd", "Vd", "videoSlotIndices", "k7", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "d8", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "w7", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "", "timeoutMs", "R9", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a4", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "isVideoSlot", "ld", "(ZLjava/lang/Integer;)V", "oc", "ec", "(Ljava/lang/Integer;)V", "qc", "onPause", Constants.JS_ACTION_ON_RESUME, "onStop", "message", "n2", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "plan", "Ljava/lang/Runnable;", "onConfirm", "R5", "(Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;Ljava/lang/Runnable;)V", "L0", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "o", "Lcom/oplus/aiunit/vision/bsm;", "sessionContext", TtmlNode.TAG_P, "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "pendingRestoreConfig", "q", "Z", "pendingAutoApply", "Landroidx/viewpager2/widget/ViewPager2;", "r", "Landroidx/viewpager2/widget/ViewPager2;", "previewViewPager", "Lcom/heytap/health/base/view/processbuttonview/ProgressView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/processbuttonview/ProgressView;", "progressView", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground;", "t", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground;", "previewBlurBackground", "u", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "v", "contentViewPager", "w", "Landroid/view/View;", "vTurnLeft", "x", "vTurnRight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;", "y", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;", "previewAdapter", "Lcom/oplus/aiunit/vision/ftm;", "z", "Lcom/oplus/aiunit/vision/ftm;", "vpRefreshCoordinator", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "currentPosition", "B", "applyVpInteractionLocked", "C", "applyBlockLayer", "D", "Ljava/lang/Integer;", "pendingVideoSaveVp", ExifInterface.LONGITUDE_EAST, "mediaEditVideoSaveVpPending", UserInfo.SEX_FEMALE, "mediaEditVideoSaveSlotIndex", "G", "mediaEditOverlayActive", "H", "templateEditPageShowReported", "templateReady", "L", "mediaEditDismissResumeOnly", "M", "J", "pendingVideoSaveFlushRequestedAtMs", "Q", "Ljava/lang/Runnable;", "pendingVideoSaveFlushRunnable", "com/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$previewPageChangeCallback$1", "R", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$previewPageChangeCallback$1;", "previewPageChangeCallback", "", ExifInterface.LONGITUDE_WEST, "Ljava/util/List;", "tabConfigs", "Lcom/google/android/material/tabs/TabLayoutMediator;", "X", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabLayoutMediator", "Lcom/heytap/health/base/ui/ViewPager2Helper;", "Y", "Lcom/heytap/health/base/ui/ViewPager2Helper;", "viewPager2Helper", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "Lkotlin/Lazy;", "Cc", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "templateViewModel", "d0", "dataSourceCapsule", "Landroid/widget/ImageView;", "e0", "Landroid/widget/ImageView;", "dataSourceCapsuleIcon", "Landroid/widget/TextView;", "f0", "Landroid/widget/TextView;", "dataSourceCapsuleTitle", "g0", "Ljava/lang/String;", "lastDataSourceCapsuleKey", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", "h0", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", "templateEngine", "Lcom/oplus/aiunit/vision/u0n;", "i0", "Bc", "()Lcom/oplus/aiunit/vision/u0n;", "shareFlowCoordinator", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper;", "j0", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper;", "templateResDebugHelper", "Landroidx/appcompat/app/AlertDialog;", "k0", "Landroidx/appcompat/app/AlertDialog;", "debugLoadingDialog", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/net/Uri;", "l0", "Landroidx/activity/result/ActivityResultLauncher;", "pickTemplateFolderLauncher", "Landroid/content/Context;", "I8", "()Landroid/content/Context;", "appContext", "Landroidx/lifecycle/LifecycleOwner;", "G8", "()Landroidx/lifecycle/LifecycleOwner;", "coroutineScopeOwner", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "m0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,1964:1\n70#2,11:1965\n1#3:1976\n1#3:2009\n1869#4:1977\n1870#4:1982\n1563#4:1984\n1634#4,3:1985\n295#4,2:1990\n1617#4,9:1998\n1869#4:2007\n1870#4:2010\n1626#4:2011\n1878#4,2:2012\n1761#4,3:2014\n1880#4:2017\n360#4,7:2018\n1761#4,3:2025\n360#4,7:2028\n326#5,4:1978\n254#5:1983\n256#5,2:1988\n256#5,2:1992\n256#5,2:1994\n256#5,2:1996\n375#5,2:2035\n387#5,2:2037\n326#5,4:2039\n200#6:2008\n*S KotlinDebug\n*F\n+ 1 TemplateEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity\n*L\n244#1:1965,11\n1508#1:2009\n693#1:1977\n693#1:1982\n1101#1:1984\n1101#1:1985,3\n1149#1:1990,2\n1508#1:1998,9\n1508#1:2007\n1508#1:2010\n1508#1:2011\n1641#1:2012,2\n1642#1:2014,3\n1641#1:2017\n1647#1:2018,7\n1659#1:2025,3\n1712#1:2028,7\n694#1:1978,4\n702#1:1983\n1145#1:1988,2\n1157#1:1992,2\n1165#1:1994,2\n1167#1:1996,2\n912#1:2035,2\n912#1:2037,2\n1939#1:2039,4\n1515#1:2008\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditActivity extends BaseWatchFaceSyncActivity<gp9, TemplateEditPresenter> implements kym, TemplateResDebugHelper.b {
    public static final int n0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int currentPosition;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean applyVpInteractionLocked;

    /* renamed from: C, reason: from kotlin metadata */
    public View applyBlockLayer;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Integer pendingVideoSaveVp;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean mediaEditVideoSaveVpPending;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public Integer mediaEditVideoSaveSlotIndex;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean mediaEditOverlayActive;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean templateEditPageShowReported;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean templateReady;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean mediaEditDismissResumeOnly;

    /* renamed from: M, reason: from kotlin metadata */
    public long pendingVideoSaveFlushRequestedAtMs;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public Runnable pendingVideoSaveFlushRunnable;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public ViewPager2Helper viewPager2Helper;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final Lazy templateViewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    public View dataSourceCapsule;

    /* renamed from: e0, reason: from kotlin metadata */
    public ImageView dataSourceCapsuleIcon;

    /* renamed from: f0, reason: from kotlin metadata */
    public TextView dataSourceCapsuleTitle;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public String lastDataSourceCapsuleKey;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public TemplateEngine templateEngine;

    /* renamed from: j0, reason: from kotlin metadata */
    @Nullable
    public TemplateResDebugHelper templateResDebugHelper;

    /* renamed from: k0, reason: from kotlin metadata */
    @Nullable
    public AlertDialog debugLoadingDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TemplateEditSessionContext sessionContext;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TemplateInstallConfig pendingRestoreConfig;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean pendingAutoApply;

    /* renamed from: r, reason: from kotlin metadata */
    public ViewPager2 previewViewPager;

    /* renamed from: s, reason: from kotlin metadata */
    public ProgressView progressView;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewBlurBackground previewBlurBackground;

    /* renamed from: u, reason: from kotlin metadata */
    public TabLayout tabLayout;

    /* renamed from: v, reason: from kotlin metadata */
    public ViewPager2 contentViewPager;

    /* renamed from: w, reason: from kotlin metadata */
    public View vTurnLeft;

    /* renamed from: x, reason: from kotlin metadata */
    public View vTurnRight;

    /* renamed from: y, reason: from kotlin metadata */
    public TemplatePreviewAdapter previewAdapter;

    /* renamed from: z, reason: from kotlin metadata */
    public ftm vpRefreshCoordinator;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final TemplateEditActivity$previewPageChangeCallback$1 previewPageChangeCallback = new TemplateEditActivity$previewPageChangeCallback$1(this);

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateTabConfig> tabConfigs = new ArrayList();

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final Lazy shareFlowCoordinator = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zqm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TemplateEditActivity.Gd(this.i);
        }
    });

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Uri> pickTemplateFolderLauncher = registerForActivityResult(new ActivityResultContracts.OpenDocumentTree(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.arm
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            TemplateEditActivity.hd(this.a, (Uri) obj);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateElementType.values().length];
            try {
                iArr[TemplateElementType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateElementType.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateElementType.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TemplateElementType.FRAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TemplateElementType.STICKER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TemplateElementType.WIDGET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TemplateElementType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$c", "Lcom/oplus/aiunit/vision/ftm$a;", "", "getCurrentPosition", "()I", "position", "", "c", "(I)V", "b", "frameCount", "d", "", "f", "()Z", "", "Lcom/oplus/aiunit/vision/azm;", "frames", "Lkotlin/Pair;", "e", "(Ljava/util/List;)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements ftm.a {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public boolean a(int position) {
            Integer num = TemplateEditActivity.this.pendingVideoSaveVp;
            if (num != null && num.intValue() == position) {
                return true;
            }
            if (TemplateEditActivity.this.mediaEditVideoSaveVpPending) {
                return TemplateEditActivity.this.Zc(position);
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public void b(int position) {
            TemplateEditActivity.this.tc(position);
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public void c(int position) {
            TemplateEditActivity.this.currentPosition = position;
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public void d(int frameCount) {
            TemplateEditActivity.this.be(frameCount);
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public Pair<Integer, TemplatePreviewFrame> e(List<TemplatePreviewFrame> frames) {
            Intrinsics.checkNotNullParameter(frames, "frames");
            return TemplateEditActivity.this.sd(frames);
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public boolean f() {
            return TemplateEditActivity.this.mediaEditVideoSaveVpPending;
        }

        @Override // com.oplus.aiunit.vision.ftm.a
        public int getCurrentPosition() {
            return TemplateEditActivity.this.currentPosition;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$d", "Lcom/oplus/aiunit/vision/vd7;", "Lcom/heytap/facekit/api/logging/FaceKitLogLevel;", DBPhysicalMentalAchievement.LEVEL, "", "tag", "message", "throwable", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/api/logging/FaceKitLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$setFaceKitLogger$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1964:1\n1#2:1965\n*E\n"})
    public static final class d implements vd7 {
        @Override // com.oplus.aiunit.vision.vd7
        public void a(FaceKitLogLevel level, String tag, String message, String throwable) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            if (throwable == null) {
                hnp.d(tag, message);
                return;
            }
            hnp.b(tag, message + " " + throwable);
        }
    }

    public TemplateEditActivity() {
        final Function0 function0 = null;
        this.templateViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(TemplateEditViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$special$$inlined$viewModels$default$3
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

    /* JADX INFO: Access modifiers changed from: private */
    public final TemplateEditViewModel Cc() {
        return (TemplateEditViewModel) this.templateViewModel.getValue();
    }

    public static final void Ed(DevicePageLayout devicePageLayout) {
        devicePageLayout.setPadding(devicePageLayout.getPaddingLeft(), 0, devicePageLayout.getPaddingRight(), devicePageLayout.getPaddingBottom());
    }

    public static final void Fc(TemplateEditActivity templateEditActivity, View view) {
        if (((TemplateEditPresenter) templateEditActivity.k).getIsTransferring()) {
            iin.e(templateEditActivity.getString(R$string.watch_face_album_operate_no_allow));
        } else {
            templateEditActivity.pd();
            ((TemplateEditPresenter) templateEditActivity.k).G0();
        }
    }

    public static final void Fd(TemplateEditActivity templateEditActivity, COUIToolbar cOUIToolbar, DevicePageLayout devicePageLayout) {
        templateEditActivity.uc(cOUIToolbar);
        templateEditActivity.bc(cOUIToolbar);
        Ed(devicePageLayout);
        Integer numValueOf = Integer.valueOf(cOUIToolbar.getHeight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            templateEditActivity.Zb(numValueOf.intValue());
        }
    }

    public static final void Gc(TemplateEditActivity templateEditActivity, String str, Bundle result) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.getString("key_category_id");
        if (string == null) {
            string = "";
        }
        templateEditActivity.Xb(string);
    }

    public static final u0n Gd(final TemplateEditActivity templateEditActivity) {
        return new u0n(templateEditActivity, new Function0() { // from class: com.oplus.aiunit.vision.crm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Hd(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.qpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Id(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.rpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Kd(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.spm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Ld(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.tpm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditActivity.Md(this.i, (qnm) obj);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.upm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Nd(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.vpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Od(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.wpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Pd(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.xpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Qd(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ypm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Rd(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ppm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditActivity.Jd(this.i, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final Proto.DeviceInfo Hd(TemplateEditActivity templateEditActivity) {
        return ((TemplateEditPresenter) templateEditActivity.k).s();
    }

    private final void Ic() {
        this.previewAdapter = new TemplatePreviewAdapter(((TemplateEditPresenter) this.k).s(), new Function1() { // from class: com.oplus.aiunit.vision.hqm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateEditActivity.Jc(this.i, ((Integer) obj).intValue()));
            }
        });
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        View view = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        ViewPager2 viewPager2 = this.previewViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager2 = null;
        }
        this.vpRefreshCoordinator = new ftm(templatePreviewAdapter, viewPager2, new c());
        VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
        vpLiveRecomposeTracker.g(new Function1() { // from class: com.oplus.aiunit.vision.iqm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditActivity.Kc(this.i, ((Integer) obj).intValue());
            }
        });
        vpLiveRecomposeTracker.h(new Function0() { // from class: com.oplus.aiunit.vision.jqm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditActivity.Lc(this.i);
            }
        });
        ViewPager2 viewPager22 = this.previewViewPager;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager22 = null;
        }
        viewPager22.setOffscreenPageLimit(2);
        ViewPager2 viewPager23 = this.previewViewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager23 = null;
        }
        viewPager23.setDescendantFocusability(393216);
        ViewPager2 viewPager24 = this.previewViewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager24 = null;
        }
        TemplatePreviewAdapter templatePreviewAdapter2 = this.previewAdapter;
        if (templatePreviewAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter2 = null;
        }
        viewPager24.setAdapter(templatePreviewAdapter2);
        ViewPager2 viewPager25 = this.previewViewPager;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager25 = null;
        }
        View childAt = viewPager25.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        ViewPager2 viewPager26 = this.previewViewPager;
        if (viewPager26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager26 = null;
        }
        viewPager26.registerOnPageChangeCallback(this.previewPageChangeCallback);
        TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
        if (templatePreviewAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter3 = null;
        }
        templatePreviewAdapter3.onPageSelected(this.currentPosition);
        ViewPager2 viewPager27 = this.previewViewPager;
        if (viewPager27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager27 = null;
        }
        viewPager27.setPageTransformer(new ViewPager2.PageTransformer() { // from class: com.oplus.aiunit.vision.lqm
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view2, float f) {
                TemplateEditActivity.Nc(this.a, view2, f);
            }
        });
        View view2 = this.vTurnLeft;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vTurnLeft");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mqm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TemplateEditActivity.Oc(this.i, view3);
            }
        });
        View view3 = this.vTurnRight;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vTurnRight");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nqm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                TemplateEditActivity.Pc(this.i, view4);
            }
        });
    }

    public static final TemplateUiState Id(TemplateEditActivity templateEditActivity) {
        return templateEditActivity.Cc().g1().getValue();
    }

    public static final boolean Jc(TemplateEditActivity templateEditActivity, int i) {
        Integer num = templateEditActivity.pendingVideoSaveVp;
        return num != null && num.intValue() == i;
    }

    public static final Unit Jd(TemplateEditActivity templateEditActivity, boolean z) {
        ((TemplateEditPresenter) templateEditActivity.k).a1(z);
        return Unit.INSTANCE;
    }

    public static final Unit Kc(TemplateEditActivity templateEditActivity, int i) {
        TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
        TemplatePreviewAdapter templatePreviewAdapter2 = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        TemplatePreviewAdapter templatePreviewAdapter3 = templateEditActivity.previewAdapter;
        if (templatePreviewAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
        } else {
            templatePreviewAdapter2 = templatePreviewAdapter3;
        }
        templatePreviewAdapter.A(templateEditActivity.ed(i, templatePreviewAdapter2.getJ()));
        return Unit.INSTANCE;
    }

    public static final qnm Kd(TemplateEditActivity templateEditActivity) {
        return templateEditActivity.Cc().g1().getValue().getTemplate();
    }

    public static final Unit Lc(final TemplateEditActivity templateEditActivity) {
        TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
        ViewPager2 viewPager2 = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        templatePreviewAdapter.getPackExportGate().v();
        ftm ftmVar = templateEditActivity.vpRefreshCoordinator;
        if (ftmVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpRefreshCoordinator");
            ftmVar = null;
        }
        Integer numF = ftmVar.f();
        if (numF != null) {
            int iIntValue = numF.intValue();
            TemplatePreviewAdapter templatePreviewAdapter2 = templateEditActivity.previewAdapter;
            if (templatePreviewAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter2 = null;
            }
            if (templatePreviewAdapter2.getJ() > 0) {
                TemplatePreviewAdapter templatePreviewAdapter3 = templateEditActivity.previewAdapter;
                if (templatePreviewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter3 = null;
                }
                final int iCoerceIn = RangesKt.coerceIn(iIntValue, 0, templatePreviewAdapter3.getJ() - 1);
                TemplatePreviewAdapter templatePreviewAdapter4 = templateEditActivity.previewAdapter;
                if (templatePreviewAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter4 = null;
                }
                final TemplatePreviewFrame templatePreviewFrameR = templatePreviewAdapter4.r(iCoerceIn);
                if (templatePreviewFrameR == null) {
                    return Unit.INSTANCE;
                }
                ViewPager2 viewPager22 = templateEditActivity.previewViewPager;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                } else {
                    viewPager2 = viewPager22;
                }
                viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.wqm
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateEditActivity.Mc(this.i, iCoerceIn, templatePreviewFrameR);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final List Ld(TemplateEditActivity templateEditActivity) {
        return templateEditActivity.Cc().a1().getValue();
    }

    public static final void Mc(TemplateEditActivity templateEditActivity, int i, TemplatePreviewFrame templatePreviewFrame) {
        TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
        TemplatePreviewAdapter templatePreviewAdapter2 = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        TemplatePreviewViewHolder templatePreviewViewHolderO = templatePreviewAdapter.o(i);
        if (templatePreviewViewHolderO != null) {
            hnp.a("TemplateEditActivity", "vp_preview catalog exit " + TemplatePreviewViewHolder.X(templatePreviewViewHolderO, templatePreviewFrame, false, null, 4, null) + " pos=" + i + " pageId=" + templatePreviewFrame.getPageId());
            return;
        }
        hnp.a("TemplateEditActivity", "vp_preview catalog exit no holder pos=" + i + " pageId=" + templatePreviewFrame.getPageId());
        TemplatePreviewAdapter templatePreviewAdapter3 = templateEditActivity.previewAdapter;
        if (templatePreviewAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
        } else {
            templatePreviewAdapter2 = templatePreviewAdapter3;
        }
        templatePreviewAdapter2.h(i);
    }

    public static final Unit Md(TemplateEditActivity templateEditActivity, qnm template) {
        Intrinsics.checkNotNullParameter(template, "template");
        ((TemplateEditPresenter) templateEditActivity.k).u0(template);
        return Unit.INSTANCE;
    }

    public static final void Nc(TemplateEditActivity templateEditActivity, View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        templateEditActivity.ac(page, f);
    }

    public static final String Nd(TemplateEditActivity templateEditActivity) {
        return ((TemplateEditPresenter) templateEditActivity.k).w0();
    }

    public static final void Oc(TemplateEditActivity templateEditActivity, View view) {
        if (templateEditActivity.applyVpInteractionLocked) {
            return;
        }
        int i = templateEditActivity.currentPosition - 1;
        templateEditActivity.currentPosition = i;
        if (i <= 0) {
            templateEditActivity.currentPosition = 0;
        }
        ViewPager2 viewPager2 = templateEditActivity.previewViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(templateEditActivity.currentPosition, true);
        od(templateEditActivity, null, 1, null);
    }

    public static final String Od(TemplateEditActivity templateEditActivity) {
        String strI = ((TemplateEditPresenter) templateEditActivity.k).x0().I();
        Intrinsics.checkNotNullExpressionValue(strI, "getTemplateShareDirPath(...)");
        return strI;
    }

    public static final void Pc(TemplateEditActivity templateEditActivity, View view) {
        if (templateEditActivity.applyVpInteractionLocked) {
            return;
        }
        int i = templateEditActivity.currentPosition + 1;
        templateEditActivity.currentPosition = i;
        TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        if (i >= templatePreviewAdapter.getJ() - 1) {
            TemplatePreviewAdapter templatePreviewAdapter2 = templateEditActivity.previewAdapter;
            if (templatePreviewAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter2 = null;
            }
            templateEditActivity.currentPosition = templatePreviewAdapter2.getJ() - 1;
        }
        ViewPager2 viewPager2 = templateEditActivity.previewViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(templateEditActivity.currentPosition, true);
        od(templateEditActivity, null, 1, null);
    }

    public static final String Pd(TemplateEditActivity templateEditActivity) {
        String strG = ((TemplateEditPresenter) templateEditActivity.k).x0().G();
        Intrinsics.checkNotNullExpressionValue(strG, "getTemplateRootDir(...)");
        return strG;
    }

    public static final String Qd(TemplateEditActivity templateEditActivity) {
        String strK = ((TemplateEditPresenter) templateEditActivity.k).x0().K();
        Intrinsics.checkNotNullExpressionValue(strK, "getTemplateTempDirPath(...)");
        return strK;
    }

    public static final void Rc(TemplateEditActivity templateEditActivity, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText(templateEditActivity.tabConfigs.get(i).getTitle());
        tab.view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.rqm
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return TemplateEditActivity.Sc(view);
            }
        });
        tab.view.setTooltipText(null);
        tab.view.setForeground(null);
    }

    public static final String Rd(TemplateEditActivity templateEditActivity) {
        String strD;
        TemplateEditSessionContext bsmVar = templateEditActivity.sessionContext;
        return (bsmVar == null || (strD = bsmVar.getConfigFileName()) == null) ? "template.json" : strD;
    }

    public static final boolean Sc(View view) {
        return true;
    }

    public static final void Tc(TemplateEditActivity templateEditActivity, int i) {
        Integer numValueOf;
        Integer numValueOf2;
        TabLayout tabLayout = templateEditActivity.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        int tabCount = tabLayout.getTabCount();
        for (int i2 = 0; i2 < tabCount; i2++) {
            TabLayout tabLayout2 = templateEditActivity.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            TabLayout.Tab tabAt = tabLayout2.getTabAt(i2);
            TabLayout.TabView tabView = tabAt != null ? tabAt.view : null;
            if (tabView != null) {
                tabView.setForeground(null);
            }
            if (tabCount == 1) {
                templateEditActivity.Bd(tabView, i, i);
            } else if (i2 == 0) {
                templateEditActivity.Bd(tabView, i, 0);
            } else if (i2 == tabCount - 1) {
                templateEditActivity.Bd(tabView, 0, i);
            }
            String TAG = templateEditActivity.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            Integer numValueOf3 = tabView != null ? Integer.valueOf(tabView.getPaddingStart()) : null;
            Integer numValueOf4 = tabView != null ? Integer.valueOf(tabView.getPaddingEnd()) : null;
            if (tabView != null) {
                ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
                numValueOf = Integer.valueOf(layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
            } else {
                numValueOf = null;
            }
            if (tabView != null) {
                ViewGroup.LayoutParams layoutParams2 = tabView.getLayoutParams();
                numValueOf2 = Integer.valueOf(layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0);
            } else {
                numValueOf2 = null;
            }
            hnp.a(TAG, "itemView " + tabView + " paddingStart " + numValueOf3 + " paddingEnd " + numValueOf4 + " marginStart " + numValueOf + " marginEnd " + numValueOf2);
        }
    }

    public static final void Td(DialogInterface dialogInterface, int i) {
    }

    private final void Uc() {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setSoftInputMode(50);
        getWindow().setStatusBarColor(0);
        View viewFindViewById = findViewById(R$id.vp_preview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.previewViewPager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.progress_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progressView = (ProgressView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tab_layout_template);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tabLayout = (TabLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.vp_template_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.contentViewPager = (ViewPager2) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.layout_data_source_capsule);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.dataSourceCapsule = viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.iv_data_source_capsule_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.dataSourceCapsuleIcon = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_data_source_capsule_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.dataSourceCapsuleTitle = (TextView) viewFindViewById7;
        View view = this.dataSourceCapsule;
        ProgressView progressView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsule");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oqm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateEditActivity.Wc(this.i, view2);
            }
        });
        View viewFindViewById8 = findViewById(R$id.apply_block_layer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.applyBlockLayer = viewFindViewById8;
        if (viewFindViewById8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyBlockLayer");
            viewFindViewById8 = null;
        }
        viewFindViewById8.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.pqm
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TemplateEditActivity.Xc(this.i, view2, motionEvent);
            }
        });
        ProgressView progressView2 = this.progressView;
        if (progressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            progressView = progressView2;
        }
        progressView.c();
        id();
        View viewFindViewById9 = findViewById(R$id.iv_turn_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.vTurnLeft = viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.iv_turn_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.vTurnRight = viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.template_edit_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.previewBlurBackground = new TemplatePreviewBlurBackground(viewFindViewById11);
        Dd();
    }

    public static final void Ud(TemplateEditActivity templateEditActivity, DialogInterface dialogInterface, int i) {
        templateEditActivity.finish();
    }

    public static final void Vc(DevicePageLayout devicePageLayout) {
        if (devicePageLayout != null) {
            devicePageLayout.setPadding(devicePageLayout.getPaddingLeft(), 0, devicePageLayout.getPaddingRight(), devicePageLayout.getPaddingBottom());
        }
    }

    public static final void Wc(TemplateEditActivity templateEditActivity, View view) {
        templateEditActivity.Vd();
    }

    public static final void Wd(Runnable runnable, DialogInterface dialogInterface, int i) {
        runnable.run();
    }

    public static final boolean Xc(TemplateEditActivity templateEditActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        iin.e(templateEditActivity.getString(R$string.watch_face_album_operate_no_allow));
        return true;
    }

    public static final void ae(TemplateEditActivity templateEditActivity, boolean z, int i, String str, float f) {
        ProgressView progressView = templateEditActivity.progressView;
        ProgressView progressView2 = null;
        if (progressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView = null;
        }
        progressView.setEnabled(z);
        ProgressView progressView3 = templateEditActivity.progressView;
        if (progressView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView3 = null;
        }
        progressView3.setState(i);
        ProgressView progressView4 = templateEditActivity.progressView;
        if (progressView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            progressView2 = progressView4;
        }
        progressView2.f(str, f);
    }

    public static final void fd(TemplateEditActivity templateEditActivity, int i) {
        if (templateEditActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            if (templateEditActivity.pendingVideoSaveVp != null || templateEditActivity.mediaEditVideoSaveVpPending) {
                templateEditActivity.mediaEditDismissResumeOnly = false;
                return;
            }
            if (!templateEditActivity.mediaEditOverlayActive && !templateEditActivity.mediaEditDismissResumeOnly) {
                TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
                if (templatePreviewAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter = null;
                }
                templatePreviewAdapter.P(i);
                return;
            }
            templateEditActivity.mediaEditDismissResumeOnly = false;
            templateEditActivity.vd(i);
            hnp.a("TemplateEditActivity", "vp_preview resume after mediaEdit overlay/dismiss pos=" + i + " (no rerender)");
        }
    }

    public static final void hd(TemplateEditActivity templateEditActivity, Uri uri) {
        TemplateResDebugHelper templateResDebugHelper;
        if (uri == null || (templateResDebugHelper = templateEditActivity.templateResDebugHelper) == null) {
            return;
        }
        templateResDebugHelper.d(uri);
    }

    public static final void jd(TemplateEditActivity templateEditActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        int paddingBottom = templateEditActivity.findViewById(R.id.content).getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = RangesKt.coerceAtLeast(i - paddingBottom, 0);
        view.setLayoutParams(layoutParams2);
    }

    public static final String kc(TemplateEditActivity templateEditActivity, qym qymVar) {
        return templateEditActivity.sc(qymVar.getType());
    }

    public static final WindowInsetsCompat kd(TemplateEditActivity templateEditActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        jd(templateEditActivity, view, insets);
        return insets;
    }

    public static final int mc(float f, int i) {
        return (int) (i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nc() {
        if (!Cc().V0().getValue().booleanValue() || ((TemplateEditPresenter) this.k).getIsTransferring()) {
            finish();
        } else {
            Sd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void od(TemplateEditActivity templateEditActivity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        templateEditActivity.nd(list);
    }

    public static final void rc(TemplateEditActivity templateEditActivity) {
        templateEditActivity.vc(0);
    }

    public static final void wc(TemplateEditActivity templateEditActivity, int i) {
        templateEditActivity.vc(i + 1);
    }

    public static final void xd(TemplateEditActivity templateEditActivity) {
        templateEditActivity.dc();
    }

    public static final void zc(TemplateEditActivity templateEditActivity, int i) {
        TemplatePreviewFrame templatePreviewFrameXd;
        TemplatePreviewAdapter templatePreviewAdapter = templateEditActivity.previewAdapter;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        List<TemplatePreviewFrame> currentList = templatePreviewAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.getOrNull(currentList, i);
        if (templatePreviewFrame == null || (templatePreviewFrameXd = templateEditActivity.Xd(templatePreviewFrame)) == null) {
            return;
        }
        templateEditActivity.cc(i, templatePreviewFrameXd);
    }

    public static final void zd(TemplateEditActivity templateEditActivity, boolean z) {
        if (templateEditActivity.previewViewPager == null) {
            return;
        }
        templateEditActivity.applyVpInteractionLocked = z;
        int itemCount = 0;
        TemplatePreviewAdapter templatePreviewAdapter = null;
        View view = null;
        if (z) {
            TemplatePreviewAdapter templatePreviewAdapter2 = templateEditActivity.previewAdapter;
            if (templatePreviewAdapter2 != null) {
                if (templatePreviewAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter2 = null;
                }
                templatePreviewAdapter2.M();
            }
            String string = templateEditActivity.getString(R$string.watch_face_template_res_matting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            templateEditActivity.n2(string);
            ViewPager2 viewPager2 = templateEditActivity.previewViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager2 = null;
            }
            viewPager2.setUserInputEnabled(false);
            View view2 = templateEditActivity.vTurnLeft;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnLeft");
                view2 = null;
            }
            view2.setEnabled(false);
            View view3 = templateEditActivity.vTurnRight;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnRight");
            } else {
                view = view3;
            }
            view.setEnabled(false);
        } else {
            templateEditActivity.h();
            ViewPager2 viewPager22 = templateEditActivity.previewViewPager;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager22 = null;
            }
            viewPager22.setUserInputEnabled(true);
            View view4 = templateEditActivity.vTurnLeft;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnLeft");
                view4 = null;
            }
            view4.setEnabled(true);
            View view5 = templateEditActivity.vTurnRight;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnRight");
                view5 = null;
            }
            view5.setEnabled(true);
            TemplatePreviewAdapter templatePreviewAdapter3 = templateEditActivity.previewAdapter;
            if (templatePreviewAdapter3 != null) {
                if (templatePreviewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                } else {
                    templatePreviewAdapter = templatePreviewAdapter3;
                }
                itemCount = templatePreviewAdapter.getJ();
            }
            templateEditActivity.be(itemCount);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("applyVpLoading visible=");
        sb.append(z);
        sb.append(" userInput=");
        sb.append(!z);
        hnp.d("TemplateEditActivity", sb.toString());
    }

    public final void Ac() {
        TemplatePreviewAdapter templatePreviewAdapter;
        int iIntValue;
        if (this.previewViewPager == null || (templatePreviewAdapter = this.previewAdapter) == null) {
            return;
        }
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        List<TemplatePreviewFrame> currentList = templatePreviewAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        if (currentList.isEmpty()) {
            return;
        }
        Integer num = this.mediaEditVideoSaveSlotIndex;
        Integer numValueOf = num != null ? Integer.valueOf(ed(num.intValue(), currentList.size())) : null;
        if (numValueOf == null || !CollectionsKt.getIndices(currentList).contains(numValueOf.intValue())) {
            Iterator<TemplatePreviewFrame> it = currentList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                TemplatePreviewFrame next = it.next();
                Intrinsics.checkNotNull(next);
                if (dzm.a(next)) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i);
            Integer num2 = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
            iIntValue = num2 != null ? num2.intValue() : RangesKt.coerceIn(this.currentPosition, 0, CollectionsKt.getLastIndex(currentList));
        } else {
            iIntValue = numValueOf.intValue();
        }
        TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.getOrNull(currentList, iIntValue);
        if (templatePreviewFrame != null && dzm.a(templatePreviewFrame)) {
            hnp.a("TemplateEditActivity", "vp_preview videoSave fallback catalog pos=" + iIntValue + " pageId=" + templatePreviewFrame.getPageId());
            cc(iIntValue, templatePreviewFrame);
        }
    }

    public final void Ad() {
        wd7.a.b(new d());
    }

    public final u0n Bc() {
        return (u0n) this.shareFlowCoordinator.getValue();
    }

    public final void Bd(TabLayout.TabView itemView, int startMargin, int endMargin) {
        if (itemView != null) {
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.weight = 0.0f;
                layoutParams2.setMarginStart(startMargin);
                layoutParams2.setMarginEnd(endMargin);
                itemView.setLayoutParams(layoutParams2);
            }
        }
    }

    public final void Cd() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$setupBackPressHandler$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                this.a.nc();
            }
        });
    }

    public final void Dc(TemplateLoadResult result, TemplateEditSessionContext session) {
        if (result instanceof TemplateLoadResult.a) {
            hnp.a("TemplateEditActivity", "template loading...");
            return;
        }
        if (!(result instanceof TemplateLoadResult.Success)) {
            if (!(result instanceof TemplateLoadResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            TemplateLoadResult.Failure failure = (TemplateLoadResult.Failure) result;
            hnp.b("TemplateEditActivity", "template load failed phase=" + failure.getPhase() + ": " + failure.getCause().getMessage());
            iin.e(getString(R$string.watch_face_store_install_install_failed_error_tips));
            this.templateReady = true;
            finish();
            return;
        }
        this.templateReady = true;
        qnm qnmVarA = ((TemplateLoadResult.Success) result).getTemplate();
        Cc().x0(qnmVarA);
        TemplateInstallConfig templateInstallConfig = this.pendingRestoreConfig;
        if (templateInstallConfig != null) {
            Cc().Q1(templateInstallConfig);
            this.pendingRestoreConfig = null;
        }
        hnp.d("TemplateEditActivity", "template loaded mode=" + session.getEditMode() + " pkg=" + session.getPackageName());
        List<TemplateTabConfig> listJc = jc(qnmVarA);
        if (listJc.isEmpty()) {
            hnp.g("TemplateEditActivity", "template " + qnmVarA.j() + " has no usable tabs");
        } else {
            Qc(listJc);
        }
        h();
        Yd();
    }

    public final void Dd() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.v_page_select);
        if (viewGroup == null) {
            return;
        }
        final DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.device_page_layout);
        if (devicePageLayout == null && (devicePageLayout = (DevicePageLayout) findViewById(com.heytap.health.base.R$id.device_page_layout)) == null) {
            return;
        }
        final COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar == null && (cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar)) == null) {
            return;
        }
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        viewGroup.setBackgroundColor(0);
        devicePageLayout.setClipChildren(false);
        devicePageLayout.setClipToPadding(false);
        devicePageLayout.setBackgroundColor(0);
        gd(viewGroup, devicePageLayout, cOUIToolbar);
        bc(cOUIToolbar);
        uc(cOUIToolbar);
        Ed(devicePageLayout);
        cOUIToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.tqm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditActivity.Fd(this.i, cOUIToolbar, devicePageLayout);
            }
        });
    }

    public final void Ec() {
        ProgressView progressView = this.progressView;
        ProgressView progressView2 = null;
        if (progressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView = null;
        }
        progressView.setState(0);
        ProgressView progressView3 = this.progressView;
        if (progressView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView3 = null;
        }
        progressView3.f(getString(R$string.watch_face_install_apply), 0.0f);
        ProgressView progressView4 = this.progressView;
        if (progressView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView4 = null;
        }
        progressView4.getProgressView().setProgressBtnBackgroundSecondColor(getColor(R$color.watch_face_progress_view_bg_gray));
        ProgressView progressView5 = this.progressView;
        if (progressView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView5 = null;
        }
        progressView5.getNormalButton().setDisabledColor(getColor(R$color.watch_face_progress_view_btn_disable_gray));
        ProgressView progressView6 = this.progressView;
        if (progressView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressView6 = null;
        }
        progressView6.setEnabled(false);
        ProgressView progressView7 = this.progressView;
        if (progressView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            progressView2 = progressView7;
        }
        progressView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sqm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateEditActivity.Fc(this.i, view);
            }
        });
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    @NotNull
    public LifecycleOwner G8() {
        return this;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Hc, reason: merged with bridge method [inline-methods] */
    public TemplateEditPresenter sa() {
        return new TemplateEditPresenter();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    @NotNull
    public Context I8() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    public void L0() {
        this.pickTemplateFolderLauncher.launch(null);
    }

    public final void Qc(List<TemplateTabConfig> configs) {
        this.tabConfigs.clear();
        this.tabConfigs.addAll(configs);
        ViewPager2 viewPager2 = this.contentViewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(new FragmentStateAdapter() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$initTabs$1
            {
                super(this.i);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int position) {
                return c2n.a.a((TemplateTabConfig) this.i.tabConfigs.get(position));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getJ() {
                return this.i.tabConfigs.size();
            }
        });
        ViewPager2 viewPager23 = this.contentViewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager23 = null;
        }
        viewPager23.setOffscreenPageLimit(this.tabConfigs.size() - 1);
        TabLayoutMediator tabLayoutMediator = this.tabLayoutMediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        tabLayout.setTabRippleColor(null);
        TabLayout tabLayout2 = this.tabLayout;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout2 = null;
        }
        ViewPager2 viewPager24 = this.contentViewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager24 = null;
        }
        TabLayoutMediator tabLayoutMediator2 = new TabLayoutMediator(tabLayout2, viewPager24, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.oplus.aiunit.vision.bqm
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                TemplateEditActivity.Rc(this.a, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator2;
        tabLayoutMediator2.attach();
        final int iDp2px = DensityUtil.dp2px(this, 16.0f);
        TabLayout tabLayout3 = this.tabLayout;
        if (tabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout3 = null;
        }
        tabLayout3.post(new Runnable() { // from class: com.oplus.aiunit.vision.cqm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditActivity.Tc(this.i, iDp2px);
            }
        });
        ViewPager2 viewPager25 = this.contentViewPager;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager25 = null;
        }
        ViewPager2Helper viewPager2Helper = new ViewPager2Helper(viewPager25);
        this.viewPager2Helper = viewPager2Helper;
        viewPager2Helper.c(this, this);
        ViewPager2 viewPager26 = this.contentViewPager;
        if (viewPager26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager26 = null;
        }
        viewPager26.setUserInputEnabled(false);
        ViewPager2 viewPager27 = this.contentViewPager;
        if (viewPager27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
        } else {
            viewPager22 = viewPager27;
        }
        viewPager22.setCurrentItem(0, false);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    public void R5(@NotNull TemplateDebugResourceHelper.ImportPlan plan, @NotNull final Runnable onConfirm) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        new HealthAlertDialogBuilder(this).setTitle(R$string.watch_face_template_debug_import_confirm_title).setMessage(getString(R$string.watch_face_template_debug_import_confirm_message, plan.getTemplateId())).setNegativeButton(R$string.watch_face_album_delete_cancle, null).setPositiveButton(R$string.watch_face_common_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gqm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TemplateEditActivity.Wd(onConfirm, dialogInterface, i);
            }
        }).create().show();
    }

    @Override // com.oplus.aiunit.vision.kym
    @Nullable
    public Object R9(int i, long j, @NotNull Continuation<? super TemplatePackExportContext> continuation) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter == null) {
            return null;
        }
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        return templatePreviewAdapter.getPackExportGate().g(i, j, continuation);
    }

    public final void Sd() {
        new HealthAlertDialogBuilder(this).setTitle(R$string.watch_face_flex_cancel_edit_title).setPositiveButton(R$string.watch_face_album_delete_cancle, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vqm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TemplateEditActivity.Td(dialogInterface, i);
            }
        }).setNegativeButton(R$string.watch_face_flex_cancel_edit, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xqm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TemplateEditActivity.Ud(this.i, dialogInterface, i);
            }
        }).create().show();
    }

    public final void Vd() {
        qnm qnmVarC1;
        if (hc() || (qnmVarC1 = Cc().c1()) == null) {
            return;
        }
        DataSource dataSource = qnmVarC1.getConfig().getDataSource();
        List<DataSourceCategory> options = dataSource != null ? dataSource.getOptions() : null;
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        if (!options.isEmpty() && getSupportFragmentManager().findFragmentByTag("DataSourceCategoryBottomSheet") == null) {
            String dataSourceCategoryId = Cc().g1().getValue().getDataSourceCategoryId();
            List<DataSourceCategory> list = options;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DataSourceCategory dataSourceCategory : list) {
                String strA = qnmVarC1.getResourceResolver().a(dataSourceCategory.getNameId());
                if (strA == null) {
                    strA = dataSourceCategory.getNameId();
                    if (StringsKt.isBlank(strA)) {
                        strA = dataSourceCategory.getCategoryId();
                    }
                }
                File fileC = qnmVarC1.getAssetLoader().c(StringsKt.trim((CharSequence) dataSourceCategory.getSrc()).toString());
                String absolutePath = fileC != null ? fileC.getAbsolutePath() : null;
                if (absolutePath == null) {
                    absolutePath = "";
                }
                arrayList.add(new DataSourceCategorySheetItem(dataSourceCategory.getCategoryId(), strA, absolutePath, Intrinsics.areEqual(dataSourceCategory.getCategoryId(), dataSourceCategoryId)));
            }
            ArrayList<DataSourceCategorySheetItem> arrayList2 = new ArrayList<>(arrayList);
            DataSourceCategoryBottomSheetDialogFragment.Companion aVar = DataSourceCategoryBottomSheetDialogFragment.INSTANCE;
            String string = getString(R$string.watch_face_template_image_source_match);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aVar.a(string, arrayList2).show(getSupportFragmentManager(), "DataSourceCategoryBottomSheet");
        }
    }

    public final void Xb(String categoryId) {
        if (StringsKt.isBlank(categoryId) || hc() || !z15.a.b(categoryId, Cc().g1().getValue().getDataSourceCategoryId())) {
            return;
        }
        Cc().b2(categoryId);
    }

    public final TemplatePreviewFrame Xd(TemplatePreviewFrame frame) {
        if (frame.getIsMultiImage()) {
            List<TemplateImageItem> listB = Cc().g1().getValue().getImage().b();
            if (!listB.isEmpty()) {
                g gVar = g.a;
                return TemplatePreviewFrame.c(frame, null, null, 0, 0, listB, false, null, gVar.b(listB) + gVar.b(frame.d()), null, null, null, 1903, null);
            }
        }
        return frame;
    }

    public final void Yb(View page, int viewId, float scale) {
        View viewFindViewById = page.findViewById(viewId);
        if (viewFindViewById != null) {
            viewFindViewById.setScaleX(scale);
            viewFindViewById.setScaleY(scale);
        }
    }

    public final boolean Yc() {
        return false;
    }

    public final void Yd() {
        if (this.pendingAutoApply) {
            this.pendingAutoApply = false;
            hnp.d("TemplateEditActivity", "autoApply after template load success");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateEditActivity$tryAutoApplyIfNeeded$1(this, null), 3, null);
        }
    }

    public final void Zb(int insetPx) {
        Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.vp_preview), Integer.valueOf(R$id.sticker_layout)}).iterator();
        while (it.hasNext()) {
            View viewFindViewById = findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = insetPx;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
    }

    public final boolean Zc(int position) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter == null) {
            return false;
        }
        String widgetId = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        List<TemplatePreviewFrame> currentList = templatePreviewAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.getOrNull(currentList, position);
        if (templatePreviewFrame == null || !dzm.a(templatePreviewFrame)) {
            return false;
        }
        Integer num = this.mediaEditVideoSaveSlotIndex;
        if (num != null) {
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(Cc().g1().getValue().getImage().b(), num.intValue());
            if (templateImageItem != null) {
                widgetId = templateImageItem.getWidgetId();
            }
        }
        if (widgetId == null) {
            return true;
        }
        List<TemplateImageItem> listE = templatePreviewFrame.e();
        if (!(listE instanceof Collection) || !listE.isEmpty()) {
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TemplateImageItem) it.next()).getWidgetId(), widgetId)) {
                    return true;
                }
            }
        }
        return position == this.currentPosition;
    }

    public final void Zd(final int stage, @NotNull final String text, final float progress, final boolean enable) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.templateReady) {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dqm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditActivity.ae(this.i, enable, stage, text, progress);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.kym
    public void a4() {
        if (this.previewAdapter == null) {
            yd(false);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new TemplateEditActivity$finishPackExport$1(this, null), 2, null);
        }
    }

    public final void ac(View page, float position) {
        float fCoerceAtMost = RangesKt.coerceAtMost(Math.abs(position), 1.0f);
        ViewParent parent = page.getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        page.setTranslationX((-position) * ((recyclerView == null || recyclerView.getWidth() <= 0) ? page.getWidth() : (recyclerView.getWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()));
        float f = 1.0f - (0.19999999f * fCoerceAtMost);
        Yb(page, R$id.preview_host, f);
        Yb(page, R$id.iv_template_preview, f);
        page.setAlpha(1.0f - fCoerceAtMost);
    }

    public final boolean ad(String rootDir, String configFileName) {
        String str = null;
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.trim((CharSequence) configFileName).toString(), '/', (String) null, 2, (Object) null);
        if (StringsKt.endsWith$default(strSubstringAfterLast$default, ".json", false, 2, (Object) null) && !StringsKt.isBlank(strSubstringAfterLast$default)) {
            str = strSubstringAfterLast$default;
        }
        if (str == null) {
            str = "template.json";
        }
        File file = new File(rootDir, str);
        return file.exists() && file.canRead() && file.length() > 0;
    }

    public final void bc(View toolbar) {
        Drawable navigationIcon;
        Drawable drawableMutate;
        toolbar.setElevation(0.0f);
        toolbar.setOutlineProvider(null);
        toolbar.setBackground(new ColorDrawable(0));
        toolbar.setBackgroundColor(0);
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setBackgroundColor(0);
        }
        COUIToolbar cOUIToolbar2 = this.mToolbar;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setBackground(new ColorDrawable(0));
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setBackgroundDrawable(new ColorDrawable(0));
        }
        COUIToolbar cOUIToolbar3 = this.mToolbar;
        if (cOUIToolbar3 != null) {
            cOUIToolbar3.setTitleTextColor(-1);
        }
        COUIToolbar cOUIToolbar4 = this.mToolbar;
        if (cOUIToolbar4 == null || (navigationIcon = cOUIToolbar4.getNavigationIcon()) == null || (drawableMutate = navigationIcon.mutate()) == null) {
            return;
        }
        DrawableCompat.setTint(drawableMutate, -1);
        COUIToolbar cOUIToolbar5 = this.mToolbar;
        if (cOUIToolbar5 != null) {
            cOUIToolbar5.setNavigationIcon(drawableMutate);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bd(TemplateEditSessionContext bsmVar, Continuation<? super TemplateInstallConfig> continuation) {
        Object objM4889constructorimpl;
        TemplateInstallConfig templateInstallConfigM;
        String str;
        String strH = bsmVar.getPackageName();
        if (strH == null) {
            return null;
        }
        String strC = bsmVar.getConfigData();
        if (strC == null) {
            strC = md(strH);
        }
        String strX0 = ((TemplateEditPresenter) this.k).X0(strH);
        if (strC != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl((TemplateInstallConfig) GsonUtil.a(strC, TemplateInstallConfig.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            templateInstallConfigM = (TemplateInstallConfig) objM4889constructorimpl;
            if (templateInstallConfigM == null) {
                templateInstallConfigM = strX0 != null ? mvm.a.m(strX0, bsmVar.getConfigFileName(), strH) : null;
                if (templateInstallConfigM == null) {
                    return null;
                }
            }
        }
        if (strX0 == null) {
            str = ((TemplateEditPresenter) this.k).x0().H() + "/" + bsmVar.getTemplateId();
        } else {
            str = strX0;
        }
        TemplateInstallConfig templateInstallConfigN = qum.a.n(templateInstallConfigM, str, strX0);
        return templateInstallConfigN.copy((16351 & 1) != 0 ? templateInstallConfigN.templateId : null, (16351 & 2) != 0 ? templateInstallConfigN.configFileName : null, (16351 & 4) != 0 ? templateInstallConfigN.packageName : null, (16351 & 8) != 0 ? templateInstallConfigN.dataSourceCategoryId : null, (16351 & 16) != 0 ? templateInstallConfigN.selectedTextSlotId : null, (16351 & 32) != 0 ? templateInstallConfigN.image : TemplateCustomAssetStore.a.k(templateInstallConfigN.getImage(), ((TemplateEditPresenter) this.k).S0()), (16351 & 64) != 0 ? templateInstallConfigN.time : null, (16351 & 128) != 0 ? templateInstallConfigN.textSlots : null, (16351 & 256) != 0 ? templateInstallConfigN.widgetSlots : null, (16351 & 512) != 0 ? templateInstallConfigN.selectedFrameId : null, (16351 & 1024) != 0 ? templateInstallConfigN.stickerSnapshots : null, (16351 & 2048) != 0 ? templateInstallConfigN.fromNfcTouch : false, (16351 & 4096) != 0 ? templateInstallConfigN.textColorStyleCurrent : null, (16351 & 8192) != 0 ? templateInstallConfigN.timeColorStyleCurrent : null);
    }

    public final void be(int frameCount) {
        View view = null;
        if (frameCount <= 1) {
            View view2 = this.vTurnLeft;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnLeft");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.vTurnRight;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vTurnRight");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            return;
        }
        int i = frameCount - 1;
        int iCoerceIn = RangesKt.coerceIn(this.currentPosition, 0, i);
        if (iCoerceIn != this.currentPosition) {
            this.currentPosition = iCoerceIn;
            ViewPager2 viewPager2 = this.previewViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager2 = null;
            }
            if (viewPager2.getCurrentItem() != iCoerceIn) {
                ViewPager2 viewPager22 = this.previewViewPager;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                    viewPager22 = null;
                }
                viewPager22.setCurrentItem(iCoerceIn, false);
            }
        }
        View view4 = this.vTurnLeft;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vTurnLeft");
            view4 = null;
        }
        view4.setVisibility(iCoerceIn > 0 ? 0 : 8);
        View view5 = this.vTurnRight;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vTurnRight");
        } else {
            view = view5;
        }
        view.setVisibility(iCoerceIn < i ? 0 : 8);
    }

    public final void cc(int position, TemplatePreviewFrame frame) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        TemplatePreviewAdapter templatePreviewAdapter2 = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        TemplatePreviewViewHolder templatePreviewViewHolderO = templatePreviewAdapter.o(position);
        if (templatePreviewViewHolderO == null) {
            hnp.b("TemplateEditActivity", "vp_preview videoSave catalog no holder pos=" + position + " pageId=" + frame.getPageId());
            return;
        }
        CatalogRefreshResult catalogRefreshResultX = TemplatePreviewViewHolder.X(templatePreviewViewHolderO, frame, true, null, 4, null);
        hnp.a("TemplateEditActivity", "vp_preview videoSave catalog " + catalogRefreshResultX + " pos=" + position + " pageId=" + frame.getPageId() + " requiresVideo=" + dzm.a(frame));
        if (catalogRefreshResultX == CatalogRefreshResult.Incremental) {
            TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
            if (templatePreviewAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            } else {
                templatePreviewAdapter2 = templatePreviewAdapter3;
            }
            templatePreviewAdapter2.R(position, frame);
        }
    }

    public final TemplateInstallConfig cd(TemplateEditSessionContext session) {
        TemplateInstallConfig templateInstallConfigM;
        String strG = session.getOverrideRootDir();
        if (strG != null) {
            if (StringsKt.isBlank(strG)) {
                strG = null;
            }
            if (strG == null || (templateInstallConfigM = mvm.a.m(strG, session.getConfigFileName(), new File(strG).getName())) == null) {
                return null;
            }
            TemplateInstallConfig templateInstallConfigN = qum.a.n(templateInstallConfigM, strG, strG);
            return templateInstallConfigN.copy((16351 & 1) != 0 ? templateInstallConfigN.templateId : null, (16351 & 2) != 0 ? templateInstallConfigN.configFileName : null, (16351 & 4) != 0 ? templateInstallConfigN.packageName : null, (16351 & 8) != 0 ? templateInstallConfigN.dataSourceCategoryId : null, (16351 & 16) != 0 ? templateInstallConfigN.selectedTextSlotId : null, (16351 & 32) != 0 ? templateInstallConfigN.image : TemplateCustomAssetStore.a.k(templateInstallConfigN.getImage(), ((TemplateEditPresenter) this.k).S0()), (16351 & 64) != 0 ? templateInstallConfigN.time : null, (16351 & 128) != 0 ? templateInstallConfigN.textSlots : null, (16351 & 256) != 0 ? templateInstallConfigN.widgetSlots : null, (16351 & 512) != 0 ? templateInstallConfigN.selectedFrameId : null, (16351 & 1024) != 0 ? templateInstallConfigN.stickerSnapshots : null, (16351 & 2048) != 0 ? templateInstallConfigN.fromNfcTouch : false, (16351 & 4096) != 0 ? templateInstallConfigN.textColorStyleCurrent : null, (16351 & 8192) != 0 ? templateInstallConfigN.timeColorStyleCurrent : null);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.v31
    public void configStatusBar(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        fitStatusBar(baseActivity, false, true);
    }

    @Override // com.oplus.aiunit.vision.kym
    @Nullable
    public TemplatePackExportSnapshot d8(int slotIndex) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter == null) {
            return null;
        }
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        return templatePreviewAdapter.getPackExportGate().D(slotIndex);
    }

    public final void dc() {
        if (this.pendingVideoSaveVp == null) {
            pc();
            return;
        }
        if (this.previewViewPager == null) {
            return;
        }
        ViewPager2 viewPager2 = null;
        if (!hasWindowFocus()) {
            ViewPager2 viewPager22 = this.previewViewPager;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            } else {
                viewPager2 = viewPager22;
            }
            Runnable runnable = this.pendingVideoSaveFlushRunnable;
            Intrinsics.checkNotNull(runnable);
            viewPager2.postDelayed(runnable, 32L);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.pendingVideoSaveFlushRequestedAtMs;
        if (jUptimeMillis < 480) {
            ViewPager2 viewPager23 = this.previewViewPager;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            } else {
                viewPager2 = viewPager23;
            }
            Runnable runnable2 = this.pendingVideoSaveFlushRunnable;
            Intrinsics.checkNotNull(runnable2);
            viewPager2.postDelayed(runnable2, 480 - jUptimeMillis);
            return;
        }
        hnp.a("TemplateEditActivity", "vp_preview videoSave flush settle ready elapsed=" + jUptimeMillis + "ms pos=" + this.pendingVideoSaveVp);
        pc();
        yc();
    }

    public final void dd(TemplateEditSessionContext session) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateEditActivity$loadTemplateAsync$1(this, session, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        View view;
        StickerLayout stickerLayout;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0 && (view = this.applyBlockLayer) != null) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applyBlockLayer");
                view = null;
            }
            if (view.getVisibility() != 0 && (stickerLayout = (StickerLayout) findViewById(R$id.sticker_layout)) != null && stickerLayout.isShown()) {
                int[] iArr = new int[2];
                stickerLayout.getLocationOnScreen(iArr);
                float rawX = ev.getRawX();
                float rawY = ev.getRawY();
                if (rawX < iArr[0] || rawX > r4 + stickerLayout.getWidth()) {
                    stickerLayout.x();
                } else {
                    if (rawY < iArr[1] || rawY > r1 + stickerLayout.getHeight()) {
                    }
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void ec(@Nullable Integer slotIndex) {
        this.mediaEditVideoSaveVpPending = true;
        this.mediaEditVideoSaveSlotIndex = slotIndex;
        this.mediaEditDismissResumeOnly = false;
    }

    public final int ed(int index, int count) {
        nva nvaVar = nva.a;
        return nvaVar.f(nvaVar.e(Cc().c1()), index, count);
    }

    public final void fc(TemplateUiState state) {
        Object next;
        a imagePalette;
        ImageContentType contentType;
        TemplateConfig config;
        DataSource dataSource;
        qnm template = state.getTemplate();
        ImageView imageView = null;
        List<DataSourceCategory> options = (template == null || (config = template.getConfig()) == null || (dataSource = config.getDataSource()) == null) ? null : dataSource.getOptions();
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        boolean z = true;
        if (!z15.a.c((template == null || (imagePalette = template.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null || !contentType.isLinkage()) ? false : true, options.size()) || template == null) {
            View view = this.dataSourceCapsule;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsule");
                view = null;
            }
            view.setVisibility(8);
            this.lastDataSourceCapsuleKey = null;
            return;
        }
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), state.getDataSourceCategoryId())) {
                    break;
                }
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) next;
        if (dataSourceCategory == null) {
            dataSourceCategory = (DataSourceCategory) CollectionsKt.first((List) options);
        }
        String strA = z15.a.a(template.getResourceResolver().a(dataSourceCategory.getNameId()), dataSourceCategory.getCategoryId());
        File fileC = template.getAssetLoader().c(StringsKt.trim((CharSequence) dataSourceCategory.getSrc()).toString());
        String absolutePath = fileC != null ? fileC.getAbsolutePath() : null;
        String str = state.getTemplateId() + "|" + dataSourceCategory.getCategoryId() + "|" + strA + "|" + (absolutePath == null ? "" : absolutePath);
        View view2 = this.dataSourceCapsule;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsule");
            view2 = null;
        }
        view2.setVisibility(0);
        if (Intrinsics.areEqual(str, this.lastDataSourceCapsuleKey)) {
            return;
        }
        this.lastDataSourceCapsuleKey = str;
        TextView textView = this.dataSourceCapsuleTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleTitle");
            textView = null;
        }
        if (absolutePath != null && !StringsKt.isBlank(absolutePath)) {
            z = false;
        }
        textView.setMaxWidth(lc(z));
        TextView textView2 = this.dataSourceCapsuleTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleTitle");
            textView2 = null;
        }
        textView2.setText(strA);
        View view3 = this.dataSourceCapsule;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsule");
            view3 = null;
        }
        view3.setContentDescription(strA);
        if (absolutePath == null || StringsKt.isBlank(absolutePath)) {
            ImageView imageView2 = this.dataSourceCapsuleIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
                imageView2 = null;
            }
            tyg tygVarU = com.bumptech.glide.a.u(imageView2);
            ImageView imageView3 = this.dataSourceCapsuleIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
                imageView3 = null;
            }
            tygVarU.l(imageView3);
            ImageView imageView4 = this.dataSourceCapsuleIcon;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
            } else {
                imageView = imageView4;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView5 = this.dataSourceCapsuleIcon;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
            imageView5 = null;
        }
        imageView5.setVisibility(0);
        ImageView imageView6 = this.dataSourceCapsuleIcon;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
            imageView6 = null;
        }
        hxg<Drawable> hxgVarU = com.bumptech.glide.a.u(imageView6).u(new File(absolutePath));
        ImageView imageView7 = this.dataSourceCapsuleIcon;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceCapsuleIcon");
        } else {
            imageView = imageView7;
        }
        Intrinsics.checkNotNull(hxgVarU.I0(imageView));
    }

    public final void gc() {
        ((TemplateEditPresenter) this.k).s0(Cc());
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateEditActivity$bindPresenterAndObserveState$1(this, null), 3, null);
    }

    public final void gd(ViewGroup root, DevicePageLayout devicePageLayout, View toolbar) {
        if (devicePageLayout.getParent() instanceof FrameLayout) {
            ViewParent parent = devicePageLayout.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            if (((FrameLayout) parent).findViewById(com.heytap.health.base.R$id.lib_base_toolbar) != null) {
                return;
            }
        }
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(root instanceof LinearLayout ? new LinearLayout.LayoutParams(-1, -1) : new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setBackgroundColor(0);
        ViewParent parent2 = devicePageLayout.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(devicePageLayout);
        }
        ViewParent parent3 = toolbar.getParent();
        ViewGroup viewGroup2 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(toolbar);
        }
        root.removeAllViews();
        root.addView(frameLayout);
        frameLayout.addView(devicePageLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(toolbar, new FrameLayout.LayoutParams(-1, -2, 48));
        toolbar.bringToFront();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    @Nullable
    public Proto.DeviceInfo getDeviceInfo() {
        return ((TemplateEditPresenter) this.k).s();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog;
        if (this.templateReady) {
            super.h();
            AlertDialog alertDialog2 = this.debugLoadingDialog;
            if (alertDialog2 != null && alertDialog2.isShowing() && (alertDialog = this.debugLoadingDialog) != null) {
                alertDialog.dismiss();
            }
            this.debugLoadingDialog = null;
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final boolean hc() {
        if (!((TemplateEditPresenter) this.k).getIsTransferring()) {
            return false;
        }
        iin.e(getString(R$string.watch_face_album_operate_no_allow));
        return true;
    }

    public final void ic() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateEditActivity$bootstrapSessionAndLoadTemplate$1(this, null), 3, null);
    }

    public final void id() {
        ViewPager2 viewPager2 = this.contentViewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager2 = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(viewPager2, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.uqm
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return TemplateEditActivity.kd(this.i, view, windowInsetsCompat);
            }
        });
        ViewPager2 viewPager23 = this.contentViewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
            viewPager23 = null;
        }
        ViewCompat.setWindowInsetsAnimationCallback(viewPager23, new WindowInsetsAnimationCompat.Callback() { // from class: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$pinProgressViewBelowIme$2
            {
                super(1);
            }

            @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
            public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
                Intrinsics.checkNotNullParameter(insets, "insets");
                Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                TemplateEditActivity templateEditActivity = this.i;
                ViewPager2 viewPager24 = templateEditActivity.contentViewPager;
                if (viewPager24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
                    viewPager24 = null;
                }
                TemplateEditActivity.jd(templateEditActivity, viewPager24, insets);
                return insets;
            }
        });
        ViewPager2 viewPager24 = this.contentViewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViewPager");
        } else {
            viewPager22 = viewPager24;
        }
        ViewCompat.requestApplyInsets(viewPager22);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isStatusBarLight(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.aiunit.vision.b2n] */
    public final List<TemplateTabConfig> jc(qnm template) {
        ImageContentType contentType;
        List<qym> listP = template.p();
        ArrayList arrayList = new ArrayList();
        for (final qym qymVar : listP) {
            String templateTabConfig = null;
            if (!(qymVar instanceof l78) || ((l78) qymVar).getShowTab()) {
                String id = qymVar.getId();
                String strQ = template.q(qymVar.getTitleId(), new Function0() { // from class: com.oplus.aiunit.vision.fqm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateEditActivity.kc(this.i, qymVar);
                    }
                });
                TemplateElementType type = qymVar.getType();
                if (!(qymVar instanceof a)) {
                    qymVar = null;
                }
                a aVar = (a) qymVar;
                if (aVar != null && (contentType = aVar.getContentType()) != null) {
                    templateTabConfig = contentType.getRaw();
                }
                templateTabConfig = new TemplateTabConfig(id, strQ, type, templateTabConfig);
            }
            if (templateTabConfig != null) {
                arrayList.add(templateTabConfig);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.kym
    @Nullable
    public Object k7(@NotNull List<Integer> list, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new TemplateEditActivity$prepareVpReleaseForParallelExport$2(this, list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final int lc(boolean hideLeadingIcon) {
        float f = getResources().getDisplayMetrics().density;
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().widthPixels - (mc(f, 84) + (hideLeadingIcon ? 0 : mc(f, 22))), mc(f, 48));
    }

    public final void ld(boolean isVideoSlot, @Nullable Integer slotIndex) {
        this.mediaEditOverlayActive = true;
        this.mediaEditDismissResumeOnly = false;
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter != null) {
            if (templatePreviewAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter = null;
            }
            templatePreviewAdapter.M();
        }
    }

    public final String md(String packageName) {
        dc4 dc4VarS;
        Proto.DeviceInfo deviceInfoS = ((TemplateEditPresenter) this.k).s();
        String deviceMac = deviceInfoS != null ? deviceInfoS.getDeviceMac() : null;
        if (deviceMac == null) {
            deviceMac = "";
        }
        if (StringsKt.isBlank(deviceMac) || (dc4VarS = eb4.a().s(deviceMac, packageName)) == null) {
            return null;
        }
        return dc4VarS.i;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper.b
    public void n2(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        h();
        af2 af2Var = af2.a;
        AlertDialog alertDialogC = af2Var.c(this, message);
        this.debugLoadingDialog = alertDialogC;
        af2Var.e(alertDialogC);
    }

    public final void nd(List<TemplatePreviewFrame> frames) {
        List<TemplatePreviewFrame> listEmptyList;
        TemplatePreviewBlurBackground templatePreviewBlurBackground = this.previewBlurBackground;
        if (templatePreviewBlurBackground == null) {
            hnp.g("TemplateEditActivity", "refreshPreviewBlurBackground skip: previewBlurBackground=null");
            return;
        }
        if (templatePreviewBlurBackground == null) {
            return;
        }
        TemplatePreviewAdapter templatePreviewAdapter = null;
        if (frames == null) {
            List<TemplatePreviewFrame> value = Cc().a1().getValue();
            if (value.isEmpty()) {
                value = null;
            }
            listEmptyList = value;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = frames;
        }
        if (!listEmptyList.isEmpty()) {
            int iCoerceIn = RangesKt.coerceIn(ed(this.currentPosition, listEmptyList.size()), 0, CollectionsKt.getLastIndex(listEmptyList));
            hnp.d("TemplateEditActivity", "refreshPreviewBlurBackground pos=" + iCoerceIn + "/" + listEmptyList.size() + " page=" + listEmptyList.get(iCoerceIn).getPageId() + " from=" + (frames != null ? "framesArg" : "viewModel"));
            templatePreviewBlurBackground.t(listEmptyList.get(iCoerceIn));
            return;
        }
        TemplatePreviewAdapter templatePreviewAdapter2 = this.previewAdapter;
        if (templatePreviewAdapter2 != null) {
            if (templatePreviewAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter2 = null;
            }
            if (templatePreviewAdapter2.getJ() > 0) {
                int i = this.currentPosition;
                TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
                if (templatePreviewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter3 = null;
                }
                int iCoerceIn2 = RangesKt.coerceIn(i, 0, templatePreviewAdapter3.getJ() - 1);
                TemplatePreviewAdapter templatePreviewAdapter4 = this.previewAdapter;
                if (templatePreviewAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter4 = null;
                }
                hnp.d("TemplateEditActivity", "refreshPreviewBlurBackground adapterFallback pos=" + iCoerceIn2 + "/" + templatePreviewAdapter4.getJ());
                TemplatePreviewAdapter templatePreviewAdapter5 = this.previewAdapter;
                if (templatePreviewAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                } else {
                    templatePreviewAdapter = templatePreviewAdapter5;
                }
                templatePreviewBlurBackground.t(templatePreviewAdapter.r(iCoerceIn2));
                return;
            }
        }
        hnp.d("TemplateEditActivity", "refreshPreviewBlurBackground empty → clear");
        templatePreviewBlurBackground.t(null);
    }

    public final void oc() {
        this.mediaEditOverlayActive = false;
        this.mediaEditVideoSaveVpPending = false;
        this.mediaEditVideoSaveSlotIndex = null;
        if (this.pendingVideoSaveVp != null) {
            hnp.a("TemplateEditActivity", "vp_preview videoSave discarded on mediaEdit clear");
            this.pendingVideoSaveVp = null;
        }
        pc();
        this.mediaEditDismissResumeOnly = true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ViewPager2Helper viewPager2Helper = this.viewPager2Helper;
        if (viewPager2Helper != null) {
            viewPager2Helper.e(newConfig);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem menuItemFindItem;
        MenuItem menuItemFindItem2;
        MenuItem menuItemFindItem3;
        Drawable drawableMutate;
        getMenuInflater().inflate(R$menu.watch_face_menu_template_edit, menu);
        Proto.DeviceInfo deviceInfoS = ((TemplateEditPresenter) this.k).s();
        String deviceMac = deviceInfoS != null ? deviceInfoS.getDeviceMac() : null;
        if (deviceMac == null) {
            deviceMac = "";
        }
        boolean zU6 = tkp.a(deviceMac).u6();
        if (menu != null && (menuItemFindItem3 = menu.findItem(R$id.menu_share)) != null) {
            menuItemFindItem3.setVisible(zU6);
            menuItemFindItem3.setEnabled(zU6);
            Drawable icon = menuItemFindItem3.getIcon();
            if (icon != null && (drawableMutate = icon.mutate()) != null) {
                DrawableCompat.setTint(drawableMutate, -1);
            }
        }
        boolean zYc = Yc();
        if (menu != null && (menuItemFindItem2 = menu.findItem(R$id.menu_share_debug_dump)) != null) {
            menuItemFindItem2.setVisible(zYc);
        }
        if (menu != null && (menuItemFindItem = menu.findItem(R$id.menu_load_external_template)) != null) {
            menuItemFindItem.setVisible(zYc);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        pc();
        TemplatePreviewBlurBackground templatePreviewBlurBackground = this.previewBlurBackground;
        if (templatePreviewBlurBackground != null) {
            templatePreviewBlurBackground.q();
        }
        TemplatePreviewAdapter templatePreviewAdapter = null;
        this.previewBlurBackground = null;
        TemplatePreviewAdapter templatePreviewAdapter2 = this.previewAdapter;
        if (templatePreviewAdapter2 != null) {
            if (templatePreviewAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter2 = null;
            }
            templatePreviewAdapter2.w();
            TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
            if (templatePreviewAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter3 = null;
            }
            templatePreviewAdapter3.I();
        }
        ViewPager2 viewPager2 = this.previewViewPager;
        if (viewPager2 != null) {
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager2 = null;
            }
            viewPager2.unregisterOnPageChangeCallback(this.previewPageChangeCallback);
        }
        TabLayoutMediator tabLayoutMediator = this.tabLayoutMediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        TemplatePreviewAdapter templatePreviewAdapter4 = this.previewAdapter;
        if (templatePreviewAdapter4 != null) {
            if (templatePreviewAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            } else {
                templatePreviewAdapter = templatePreviewAdapter4;
            }
            templatePreviewAdapter.O();
        }
        Bc().r();
        kum.a.b();
        tdi.a.d();
        super.onDestroy();
        h();
        rd();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            nc();
            return true;
        }
        if (item.getItemId() == R$id.menu_share) {
            if (ph6.c()) {
                return true;
            }
            BiEventUtil.INSTANCE.G();
            Bc().G();
            return true;
        }
        if (item.getItemId() == R$id.menu_share_debug_dump) {
            if (ph6.c()) {
                return true;
            }
            Bc().F();
            return true;
        }
        if (item.getItemId() != R$id.menu_load_external_template) {
            return super.onOptionsItemSelected(item);
        }
        if (ph6.c()) {
            return true;
        }
        if (this.templateResDebugHelper == null) {
            this.templateResDebugHelper = new TemplateResDebugHelper(this);
        }
        TemplateResDebugHelper templateResDebugHelper = this.templateResDebugHelper;
        if (templateResDebugHelper != null) {
            templateResDebugHelper.f();
        }
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter != null) {
            if (templatePreviewAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter = null;
            }
            templatePreviewAdapter.M();
        }
        super.onPause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        final int currentItem;
        super.onResume();
        if (!this.templateEditPageShowReported) {
            BiEventUtil.INSTANCE.E();
            this.templateEditPageShowReported = true;
        }
        if (this.previewAdapter != null) {
            ViewPager2 viewPager2 = this.previewViewPager;
            ViewPager2 viewPager22 = null;
            if (viewPager2 != null) {
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                    viewPager2 = null;
                }
                currentItem = viewPager2.getCurrentItem();
            } else {
                currentItem = this.currentPosition;
            }
            this.currentPosition = currentItem;
            ViewPager2 viewPager23 = this.previewViewPager;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            } else {
                viewPager22 = viewPager23;
            }
            viewPager22.post(new Runnable() { // from class: com.oplus.aiunit.vision.opm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditActivity.fd(this.i, currentItem);
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter != null) {
            if (templatePreviewAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter = null;
            }
            templatePreviewAdapter.M();
            if (!this.mediaEditOverlayActive) {
                TemplatePreviewAdapter templatePreviewAdapter2 = this.previewAdapter;
                if (templatePreviewAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter2 = null;
                }
                templatePreviewAdapter2.w();
                TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
                if (templatePreviewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                    templatePreviewAdapter3 = null;
                }
                TemplatePreviewAdapter.K(templatePreviewAdapter3, 0, 1, null);
            }
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus || this.pendingVideoSaveVp == null) {
            return;
        }
        wd();
    }

    public final void pc() {
        ViewPager2 viewPager2;
        this.pendingVideoSaveFlushRequestedAtMs = 0L;
        Runnable runnable = this.pendingVideoSaveFlushRunnable;
        if (runnable != null && (viewPager2 = this.previewViewPager) != null) {
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager2 = null;
            }
            viewPager2.removeCallbacks(runnable);
        }
        this.pendingVideoSaveFlushRunnable = null;
    }

    public final void pd() {
        try {
            ApplyBiSnapshot applyBiSnapshotB = yl0.b(yl0.a, Cc().g1().getValue(), 0, 2, null);
            String strX0 = Cc().get_initialApplyFingerprint();
            if (strX0 == null) {
                strX0 = applyBiSnapshotB.c();
            }
            BiEventUtil.INSTANCE.C(zl0.a.a(applyBiSnapshotB, strX0));
        } catch (Throwable th) {
            hnp.b("TemplateEditActivity", "reportTemplateEditApplyClickBi skipped: " + th.getMessage());
        }
    }

    public final void qc() {
        if (this.mediaEditVideoSaveVpPending) {
            ViewPager2 viewPager2 = this.previewViewPager;
            if (viewPager2 == null) {
                this.mediaEditVideoSaveVpPending = false;
                this.mediaEditVideoSaveSlotIndex = null;
            } else {
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                    viewPager2 = null;
                }
                viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.zpm
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateEditActivity.rc(this.i);
                    }
                });
            }
        }
    }

    public final void qd() {
        ViewPager2 viewPager2 = this.previewViewPager;
        if (viewPager2 != null) {
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager2 = null;
            }
            viewPager2.requestTransform();
        }
    }

    public final void rd() {
        wd7.a.a();
    }

    public final String sc(TemplateElementType type) {
        switch (b.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                String string = getString(R$string.watch_face_template_tab_image);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = getString(R$string.watch_face_template_tab_time);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = getString(R$string.watch_face_template_tab_text);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = getString(R$string.watch_face_template_tab_frame);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = getString(R$string.watch_face_template_tab_sticker);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = getString(R$string.watch_face_template_tab_widget);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, TemplatePreviewFrame> sd(List<TemplatePreviewFrame> frames) {
        String widgetId;
        if (frames.isEmpty()) {
            return null;
        }
        Integer num = this.mediaEditVideoSaveSlotIndex;
        if (num != null) {
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(Cc().g1().getValue().getImage().b(), num.intValue());
            widgetId = templateImageItem != null ? templateImageItem.getWidgetId() : null;
        }
        int i = 0;
        if (widgetId != null) {
            int i2 = 0;
            for (Object obj : frames) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) obj;
                if (dzm.a(templatePreviewFrame)) {
                    List<TemplateImageItem> listE = templatePreviewFrame.e();
                    if (!(listE instanceof Collection) || !listE.isEmpty()) {
                        Iterator<T> it = listE.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((TemplateImageItem) it.next()).getWidgetId(), widgetId)) {
                                return TuplesKt.to(Integer.valueOf(i2), templatePreviewFrame);
                            }
                        }
                    }
                }
                i2 = i3;
            }
        }
        Iterator<TemplatePreviewFrame> it2 = frames.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (dzm.a(it2.next())) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return TuplesKt.to(Integer.valueOf(i), frames.get(i));
        }
        return null;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) {
        super.ta(savedInstanceState);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        o84.a.j(cOUIToolbar);
        final DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(com.heytap.health.base.R$id.device_page_layout);
        if (cOUIToolbar != null) {
            cOUIToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.brm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditActivity.Vc(devicePageLayout);
                }
            });
        }
    }

    public final void tc(int position) {
        this.pendingVideoSaveVp = Integer.valueOf(position);
        hnp.a("TemplateEditActivity", "vp_preview videoSave deferred pos=" + position);
    }

    public final TemplateEditSessionContext td() {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        Intent intent = getIntent();
        String stringExtra4 = intent != null ? intent.getStringExtra("extra_template_id") : null;
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        if (StringsKt.isBlank(stringExtra4)) {
            stringExtra4 = "creation_album_001";
        }
        String str = stringExtra4;
        Intent intent2 = getIntent();
        String stringExtra5 = intent2 != null ? intent2.getStringExtra("extra_template_config_file") : null;
        String str2 = stringExtra5 != null ? stringExtra5 : "";
        if (StringsKt.isBlank(str2)) {
            str2 = "template.json";
        }
        String str3 = str2;
        Intent intent3 = getIntent();
        String str4 = (intent3 == null || (stringExtra3 = intent3.getStringExtra("extra_package_name")) == null || StringsKt.isBlank(stringExtra3)) ? null : stringExtra3;
        Intent intent4 = getIntent();
        String str5 = (intent4 == null || (stringExtra2 = intent4.getStringExtra("extra_override_root_dir")) == null || StringsKt.isBlank(stringExtra2)) ? null : stringExtra2;
        Intent intent5 = getIntent();
        String str6 = (intent5 == null || (stringExtra = intent5.getStringExtra("extra_config_Data")) == null || StringsKt.isBlank(stringExtra)) ? null : stringExtra;
        Intent intent6 = getIntent();
        boolean z = false;
        if (intent6 != null && intent6.getBooleanExtra("extra_auto_apply", false)) {
            z = true;
        }
        this.pendingAutoApply = z;
        return new TemplateEditSessionContext(str, str3, str4, str5, str6, false, (str4 == null || StringsKt.isBlank(str4)) ? EditMode.NEW : EditMode.REEDIT, 32, null);
    }

    public final void uc(View toolbar) {
        int iG;
        if (toolbar != null && (iG = oth.g()) > 0 && toolbar.getPaddingTop() < iG) {
            toolbar.setPadding(toolbar.getPaddingLeft(), iG, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
        }
    }

    public final String ud(TemplateEditSessionContext session) {
        String strH;
        String strG = session.getOverrideRootDir();
        if (strG != null) {
            if (StringsKt.isBlank(strG)) {
                strG = null;
            }
            if (strG != null) {
                if (ad(strG, session.getConfigFileName())) {
                    hnp.d("TemplateEditActivity", "template load root=override explicit=" + strG);
                    return strG;
                }
                hnp.g("TemplateEditActivity", "template load override invalid, skip: " + strG);
            }
        }
        if (session.j() && (strH = session.getPackageName()) != null && !StringsKt.isBlank(strH)) {
            String strX0 = ((TemplateEditPresenter) this.k).X0(session.getPackageName());
            if (strX0 != null && !StringsKt.isBlank(strX0) && ad(strX0, session.getConfigFileName())) {
                hnp.d("TemplateEditActivity", "template load root=packaged pkg=" + session.getPackageName() + " dir=" + strX0);
                return strX0;
            }
            hnp.g("TemplateEditActivity", "template load packaged root missing, fallback sample pkg=" + session.getPackageName());
        }
        hnp.a("TemplateEditActivity", "template load root=sample templateId=" + session.getTemplateId());
        return null;
    }

    public final void vc(final int retry) {
        Integer num = this.pendingVideoSaveVp;
        ViewPager2 viewPager2 = null;
        if (num != null) {
            this.mediaEditVideoSaveVpPending = false;
            this.mediaEditVideoSaveSlotIndex = null;
            xc();
            return;
        }
        if (this.mediaEditVideoSaveVpPending && retry < 16) {
            ViewPager2 viewPager22 = this.previewViewPager;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            } else {
                viewPager2 = viewPager22;
            }
            viewPager2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.aqm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditActivity.wc(this.i, retry);
                }
            }, 32L);
            return;
        }
        this.mediaEditVideoSaveVpPending = false;
        if (num == null) {
            hnp.g("TemplateEditActivity", "vp_preview videoSave mediaEdit flush timeout pending=null retry=" + retry);
            Ac();
        }
        this.mediaEditVideoSaveSlotIndex = null;
    }

    public final void vd(int position) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        TemplatePreviewAdapter templatePreviewAdapter2 = null;
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        List<TemplatePreviewFrame> currentList = templatePreviewAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.getOrNull(currentList, position);
        if (templatePreviewFrame == null || !dzm.a(templatePreviewFrame)) {
            TemplatePreviewAdapter templatePreviewAdapter3 = this.previewAdapter;
            if (templatePreviewAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            } else {
                templatePreviewAdapter2 = templatePreviewAdapter3;
            }
            templatePreviewAdapter2.Q(position);
            return;
        }
        TemplatePreviewAdapter templatePreviewAdapter4 = this.previewAdapter;
        if (templatePreviewAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter4 = null;
        }
        templatePreviewAdapter4.P(position);
        TemplatePreviewAdapter templatePreviewAdapter5 = this.previewAdapter;
        if (templatePreviewAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
        } else {
            templatePreviewAdapter2 = templatePreviewAdapter5;
        }
        templatePreviewAdapter2.R(position, templatePreviewFrame);
    }

    @Override // com.oplus.aiunit.vision.kym
    @Nullable
    public TemplatePackExportContext w7(int slotIndex) {
        TemplatePreviewAdapter templatePreviewAdapter = this.previewAdapter;
        if (templatePreviewAdapter == null) {
            return null;
        }
        if (templatePreviewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
            templatePreviewAdapter = null;
        }
        return templatePreviewAdapter.getPackExportGate().t(slotIndex);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public View wa() {
        View viewInflate = View.inflate(this, R$layout.watch_face_activity_template_edit, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void wd() {
        if (this.pendingVideoSaveVp == null || this.previewViewPager == null) {
            return;
        }
        if (this.pendingVideoSaveFlushRequestedAtMs == 0) {
            this.pendingVideoSaveFlushRequestedAtMs = SystemClock.uptimeMillis();
            hnp.a("TemplateEditActivity", "vp_preview videoSave flush deferred settle pos=" + this.pendingVideoSaveVp);
        }
        Runnable runnable = this.pendingVideoSaveFlushRunnable;
        ViewPager2 viewPager2 = null;
        if (runnable != null) {
            ViewPager2 viewPager22 = this.previewViewPager;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
                viewPager22 = null;
            }
            viewPager22.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.oplus.aiunit.vision.yqm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditActivity.xd(this.i);
            }
        };
        this.pendingVideoSaveFlushRunnable = runnable2;
        ViewPager2 viewPager23 = this.previewViewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
        } else {
            viewPager2 = viewPager23;
        }
        viewPager2.post(runnable2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public String xa() {
        String string = getString(R$string.watch_face_template_edit_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void xc() {
        wd();
    }

    public final void yc() {
        Integer num = this.pendingVideoSaveVp;
        if (num != null) {
            final int iIntValue = num.intValue();
            ViewPager2 viewPager2 = null;
            this.pendingVideoSaveVp = null;
            ViewPager2 viewPager22 = this.previewViewPager;
            if (viewPager22 == null) {
                return;
            }
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
            } else {
                viewPager2 = viewPager22;
            }
            viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.qqm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditActivity.zc(this.i, iIntValue);
                }
            });
        }
    }

    public final void yd(final boolean visible) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kqm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditActivity.zd(this.i, visible);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(@Nullable Bundle savedInstanceState) {
        l();
        Cd();
        Uc();
        getSupportFragmentManager().setFragmentResultListener("request_key_data_source_category", this, new FragmentResultListener() { // from class: com.oplus.aiunit.vision.eqm
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                TemplateEditActivity.Gc(this.a, str, bundle);
            }
        });
        Ic();
        Ec();
        gc();
        ic();
        if (this.templateResDebugHelper == null) {
            this.templateResDebugHelper = new TemplateResDebugHelper(this);
        }
        Ad();
    }
}
