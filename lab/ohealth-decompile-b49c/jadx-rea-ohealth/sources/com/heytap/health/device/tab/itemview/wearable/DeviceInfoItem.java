package com.heytap.health.device.tab.itemview.wearable;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.DeviceInfoItem;
import com.heytap.health.device.tab.watchface.a;
import com.heytap.health.device.tab.watchface.b;
import com.heytap.health.device_settings.impl.R$dimen;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.view.WatchView;
import com.heytap.sporthealth.blib.weiget.BatteryIconViewKt;
import com.oplus.aiunit.vision.blo;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gs5;
import com.oplus.aiunit.vision.hkb;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jk3;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lua;
import com.oplus.aiunit.vision.n6p;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.xq5;
import com.oplus.aiunit.vision.zji;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u0019JO\u0010\"\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00052\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010\u0019J\u000f\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010\u0019J\u000f\u0010)\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010\u0019J\u000f\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010\u0019J\u0013\u0010-\u001a\u00020\u0002*\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u0002*\u00020,H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00102\u001a\u00020\u00142\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0002H\u0016¢\u0006\u0004\b7\u0010\u0019J\u000f\u00108\u001a\u00020\u0002H\u0016¢\u0006\u0004\b8\u0010\u0019J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020<H\u0016¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020,H\u0014¢\u0006\u0004\bA\u0010.J\u0017\u0010B\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0002¢\u0006\u0004\bD\u0010\u0019J\r\u0010E\u001a\u00020\u0002¢\u0006\u0004\bE\u0010\u0019J\u0015\u0010F\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\bF\u0010\u000eJ\u000f\u0010G\u001a\u00020\u0002H\u0016¢\u0006\u0004\bG\u0010\u0019J\u000f\u0010H\u001a\u00020\u0002H\u0016¢\u0006\u0004\bH\u0010\u0019J#\u0010J\u001a\u00020\u00022\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\bJ\u0010KR>\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140Lj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014`M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0017\u0010W\u001a\u00020<8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010>R\u0017\u0010Z\u001a\u00020<8\u0006¢\u0006\f\n\u0004\bX\u0010U\u001a\u0004\bY\u0010>R\u0018\u0010]\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010AR\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010UR\u0016\u0010h\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010UR\u0014\u0010l\u001a\u00020i8\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020i8\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010kR\u0014\u0010p\u001a\u00020i8\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010kR\u0016\u0010r\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010UR\u0016\u0010t\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010UR\u0016\u0010v\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010UR\u0016\u0010x\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010wR\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010wR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u0081\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bU\u0010\u0080\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u008a\u0001\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0019\u0010\u0091\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b8\u0010\u008d\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0084\u0001R\u0018\u0010\u0094\u0001\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bw\u0010\u0087\u0001R\u001a\u0010\u0096\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0084\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u008d\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u008d\u0001R\u001a\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001a\u0010¤\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010\u008d\u0001R\u001a\u0010¦\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010\u008d\u0001R\u0019\u0010¨\u0001\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010\u0087\u0001¨\u0006©\u0001"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/DeviceInfoItem;", "Lcom/oplus/aiunit/vision/k61;", "", "Landroidx/lifecycle/Observer;", "", "", "Lcom/heytap/health/device/tab/watchface/b;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "device", Node.I_TAG, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "data", "J1", "deviceInfo", "s1", "info", "", "w1", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Z", "d1", "G1", "()V", "f1", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "leftButtonText", "Lkotlin/Function0;", "leftClick", "rightButtonText", "rightClick", "C1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "faceBeanWrapper", "u1", "(Lcom/heytap/health/device/tab/watchface/b;)V", "l1", "m1", "r1", "Q1", "t1", "Landroid/view/View;", "y1", "(Landroid/view/View;)V", "g1", "Lcom/oplus/aiunit/vision/w07;", "type", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "j", "X", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "", UserInfo.SEX_OTHER, "()I", "r", "itemView", "J", "h1", "(Lkotlin/Unit;)V", "F1", "z1", "B1", "B0", "A0", "value", "o1", "(Ljava/util/Map;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getFirstLaunchMap", "()Ljava/util/HashMap;", "setFirstLaunchMap", "(Ljava/util/HashMap;)V", "firstLaunchMap", CmcdData.STREAMING_FORMAT_SS, "I", "getPadding_startend", "padding_startend", "t", "getDp12", "dp12", "u", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "mCurrentUserDeviceInfo", "", "v", "mUpdateBatteryTimeStamp", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "w", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "scrollListener", "x", "originalPreviewHeight", "y", "originalPreviewWidth", "", "z", UserInfo.SEX_FEMALE, "maxHeightReduceDp", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "maxAlphaReduce", "B", "hideScrollDistanceDp", "C", "maxHeightReduce", "D", "hideScrollDistance", ExifInterface.LONGITUDE_EAST, "totalScrollDistance", "Z", "showIwatchTips", "G", "showingPriorityTip", "Landroidx/appcompat/app/AlertDialog;", "H", "Landroidx/appcompat/app/AlertDialog;", "deviceStateErrorDialog", "Lcom/heytap/health/watchpair/view/WatchView;", "Lcom/heytap/health/watchpair/view/WatchView;", "mWatchView", "Landroid/widget/ImageView;", "L", "Landroid/widget/ImageView;", "mThirdImg", "M", "Landroid/view/View;", "mCurrImg", "Q", "mGroupWearable", "Landroid/widget/TextView;", "R", "Landroid/widget/TextView;", "mTvStatue", ExifInterface.LONGITUDE_WEST, "mTvThirdStatue", "mTvName", "Y", "mIvDeviceExpand", "mLayoutDeviceName", "d0", "mIvPoint", "e0", "mTvReconnect", "Lcom/airbnb/lottie/LottieAnimationView;", "f0", "Lcom/airbnb/lottie/LottieAnimationView;", "mLottieAnimationView", "g0", "mTvBattery", "Landroidx/compose/ui/platform/ComposeView;", "h0", "Landroidx/compose/ui/platform/ComposeView;", "mHorizBatteryView", "i0", "mTvTip", "j0", "mTvStateErrorTip", "k0", "mViewDivider", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfoItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfoItem.kt\ncom/heytap/health/device/tab/itemview/wearable/DeviceInfoItem\n+ 2 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,828:1\n47#2,2:829\n1#3:831\n296#4:832\n298#4,2:833\n296#4:835\n298#4,2:836\n*S KotlinDebug\n*F\n+ 1 DeviceInfoItem.kt\ncom/heytap/health/device/tab/itemview/wearable/DeviceInfoItem\n*L\n191#1:829,2\n818#1:832\n819#1:833,2\n824#1:835\n825#1:836,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceInfoItem extends k61<Unit> implements Observer<Map<String, b>> {

    /* renamed from: A, reason: from kotlin metadata */
    public final float maxAlphaReduce;

    /* renamed from: B, reason: from kotlin metadata */
    public final float hideScrollDistanceDp;

    /* renamed from: C, reason: from kotlin metadata */
    public int maxHeightReduce;

    /* renamed from: D, reason: from kotlin metadata */
    public int hideScrollDistance;

    /* renamed from: E, reason: from kotlin metadata */
    public int totalScrollDistance;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean showIwatchTips;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean showingPriorityTip;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public AlertDialog deviceStateErrorDialog;

    /* renamed from: I, reason: from kotlin metadata */
    public WatchView mWatchView;

    /* renamed from: L, reason: from kotlin metadata */
    public ImageView mThirdImg;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public View mCurrImg;

    /* renamed from: Q, reason: from kotlin metadata */
    public View mGroupWearable;

    /* renamed from: R, reason: from kotlin metadata */
    public TextView mTvStatue;

    /* renamed from: W, reason: from kotlin metadata */
    public TextView mTvThirdStatue;

    /* renamed from: X, reason: from kotlin metadata */
    public TextView mTvName;

    /* renamed from: Y, reason: from kotlin metadata */
    public ImageView mIvDeviceExpand;

    /* renamed from: Z, reason: from kotlin metadata */
    public View mLayoutDeviceName;

    /* renamed from: d0, reason: from kotlin metadata */
    public ImageView mIvPoint;

    /* renamed from: e0, reason: from kotlin metadata */
    public TextView mTvReconnect;

    /* renamed from: f0, reason: from kotlin metadata */
    public LottieAnimationView mLottieAnimationView;

    /* renamed from: g0, reason: from kotlin metadata */
    public TextView mTvBattery;

    /* renamed from: h0, reason: from kotlin metadata */
    public ComposeView mHorizBatteryView;

    /* renamed from: i0, reason: from kotlin metadata */
    public TextView mTvTip;

    /* renamed from: j0, reason: from kotlin metadata */
    public TextView mTvStateErrorTip;

    /* renamed from: k0, reason: from kotlin metadata */
    public View mViewDivider;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public HashMap<String, Boolean> firstLaunchMap;

    /* renamed from: s, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: t, reason: from kotlin metadata */
    public final int dp12;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public UserDeviceInfo mCurrentUserDeviceInfo;

    /* renamed from: v, reason: from kotlin metadata */
    public long mUpdateBatteryTimeStamp;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public RecyclerView.OnScrollListener scrollListener;

    /* renamed from: x, reason: from kotlin metadata */
    public int originalPreviewHeight;

    /* renamed from: y, reason: from kotlin metadata */
    public int originalPreviewWidth;

    /* renamed from: z, reason: from kotlin metadata */
    public final float maxHeightReduceDp;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 DeviceInfoItem.kt\ncom/heytap/health/device/tab/itemview/wearable/DeviceInfoItem\n*L\n1#1,71:1\n192#2,21:72\n*E\n"})
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            String string = DeviceInfoItem.this.o().getString(R$string.device_settings_device_linked_state);
            TextView textView = DeviceInfoItem.this.mTvStatue;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
                textView = null;
            }
            if (string.equals(textView.getText())) {
                f2b.c(DeviceInfoItem.this.getMTag(), "mTvStatue show connected, no trigger connect");
                return;
            }
            UserDeviceInfo userDeviceInfoN0 = DeviceInfoItem.this.n0();
            if (userDeviceInfoN0 == null) {
                f2b.g(DeviceInfoItem.this.getMTag(), "reconnect not select wearable device");
                Unit unit = Unit.INSTANCE;
                return;
            }
            userDeviceInfoN0.setConnectionState(101);
            DeviceInfoItem.this.Q();
            u1o.b(2, 1);
            if (DeviceInfoItem.Z0(DeviceInfoItem.this) instanceof DeviceTabAdapterController) {
                ((DeviceTabAdapterController) DeviceInfoItem.Z0(DeviceInfoItem.this)).H0(userDeviceInfoN0, "DeviceInfoItem");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoItem(@NotNull DeviceTabAdapterController controller) {
        super("DeviceInfoItem", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.firstLaunchMap = new HashMap<>();
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(R$dimen.device_settings_start_end_padding);
        this.dp12 = oth.a(o(), 12.0f);
        this.maxHeightReduceDp = 100.0f;
        this.maxAlphaReduce = 0.5f;
        this.hideScrollDistanceDp = 100.0f;
    }

    public static final void A1(DeviceInfoItem deviceInfoItem) {
        LottieAnimationView lottieAnimationView = deviceInfoItem.mLottieAnimationView;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.v();
    }

    public static final void D1(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void E1(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final Unit H1(UserDeviceInfo userDeviceInfo, DeviceInfoItem deviceInfoItem) {
        if (userDeviceInfo != null) {
            userDeviceInfo.setConnectionState(101);
            deviceInfoItem.Q();
            if (deviceInfoItem.p() instanceof DeviceTabAdapterController) {
                ((DeviceTabAdapterController) deviceInfoItem.p()).H0(userDeviceInfo, "DeviceInfoItemStateError");
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean I1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M() && applyInfo.Z8();
    }

    public static final hkb K1(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.o7();
    }

    public static final boolean L1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final boolean M1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.L8();
    }

    public static final boolean N1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final void O1(DeviceInfoItem deviceInfoItem, View view) {
        u1.c().a("/operation/report/OperationWebViewActivity").withString("jumpUrl", "watch-connection-tips/index.html").navigation(deviceInfoItem.o());
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit P1(int i, UserDeviceInfo userDeviceInfo, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-418205515, i2, -1, "com.heytap.health.device.tab.itemview.wearable.DeviceInfoItem.updateDeviceConnectState.<anonymous> (DeviceInfoItem.kt:419)");
            }
            BatteryIconViewKt.c(i / 100.0f, userDeviceInfo.isCharge(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean S1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    public static final /* synthetic */ gs5 Z0(DeviceInfoItem deviceInfoItem) {
        return deviceInfoItem.p();
    }

    public static final void e1(DeviceInfoItem deviceInfoItem, View view) {
        deviceInfoItem.G1();
    }

    private final void g1(View view) {
        if (view.getVisibility() == 8) {
            return;
        }
        view.setVisibility(8);
    }

    public static final Unit i1(final DeviceInfoItem deviceInfoItem, final UserDeviceInfo userDeviceInfo, final String newUrl) {
        Intrinsics.checkNotNullParameter(newUrl, "newUrl");
        WatchView watchView = deviceInfoItem.mWatchView;
        if (watchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
            watchView = null;
        }
        watchView.post(new Runnable() { // from class: com.oplus.aiunit.vision.ax5
            @Override // java.lang.Runnable
            public final void run() {
                DeviceInfoItem.j1(userDeviceInfo, deviceInfoItem, newUrl);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void j1(UserDeviceInfo userDeviceInfo, DeviceInfoItem deviceInfoItem, String str) {
        String mac = userDeviceInfo.getMac();
        WatchView watchView = deviceInfoItem.mWatchView;
        WatchView watchView2 = null;
        if (watchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
            watchView = null;
        }
        if (Intrinsics.areEqual(mac, watchView.getDeviceMac())) {
            String model = userDeviceInfo.getModel();
            WatchView watchView3 = deviceInfoItem.mWatchView;
            if (watchView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView3 = null;
            }
            if (Intrinsics.areEqual(model, watchView3.getDeviceModel())) {
                OobeAbility.b bVarC = gjd.c(userDeviceInfo.getModel());
                WatchView watchView4 = deviceInfoItem.mWatchView;
                if (watchView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                } else {
                    watchView2 = watchView4;
                }
                bVarC.O5(watchView2, str, false);
            }
        }
    }

    public static final void k1(DeviceInfoItem deviceInfoItem) {
        View view = deviceInfoItem.mCurrImg;
        if (view != null) {
            deviceInfoItem.originalPreviewHeight = view.getHeight();
            int width = view.getWidth();
            deviceInfoItem.originalPreviewWidth = width;
            view.setPivotX(width / 2.0f);
            view.setPivotY(deviceInfoItem.originalPreviewHeight);
        }
    }

    public static final void n1(DeviceInfoItem deviceInfoItem, View view) {
        if (deviceInfoItem.p().c()) {
            deviceInfoItem.p().h(deviceInfoItem.o());
        }
    }

    public static final boolean p1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    public static final void q1() {
        lo4.businessApi.requestDeviceBattery(lo4.managerApi.p(tq5.a.c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v1(Ref.ObjectRef objectRef, DeviceInfoItem deviceInfoItem) {
        WatchView watchView = null;
        if (((CharSequence) objectRef.element).length() == 0) {
            WatchView watchView2 = deviceInfoItem.mWatchView;
            if (watchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
            } else {
                watchView = watchView2;
            }
            watchView.D();
            Unit unit = Unit.INSTANCE;
            return;
        }
        FragmentActivity activity = deviceInfoItem.p().getActivity();
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            WatchView watchView3 = deviceInfoItem.mWatchView;
            if (watchView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView3 = null;
            }
            if (watchView3.getFaceView().isAttachedToWindow()) {
                File file = new File((String) objectRef.element);
                if (file.isFile()) {
                    WatchView watchView4 = deviceInfoItem.mWatchView;
                    if (watchView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                        watchView4 = null;
                    }
                    hxg hxgVarM0 = com.bumptech.glide.a.u(watchView4.getFaceView()).u(file).m0(if8.j(file));
                    WatchView watchView5 = deviceInfoItem.mWatchView;
                    if (watchView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                    } else {
                        watchView = watchView5;
                    }
                    hxgVarM0.I0(watchView.getFaceView());
                    return;
                }
                WatchView watchView6 = deviceInfoItem.mWatchView;
                if (watchView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                    watchView6 = null;
                }
                hxg<Drawable> hxgVarX = com.bumptech.glide.a.u(watchView6.getFaceView()).x((String) objectRef.element);
                WatchView watchView7 = deviceInfoItem.mWatchView;
                if (watchView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                } else {
                    watchView = watchView7;
                }
                hxgVarX.I0(watchView.getFaceView());
                return;
            }
        }
        f2b.v(deviceInfoItem.getMTag(), "skip load watch face, activity invalid or faceView detached");
    }

    public static final boolean x1(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    private final void y1(View view) {
        if (view.getVisibility() == 8) {
            view.setVisibility(0);
        }
    }

    @Override // com.oplus.aiunit.vision.k61
    public void A0() {
        super.A0();
        Q();
    }

    @Override // com.oplus.aiunit.vision.k61
    public void B0() {
        super.B0();
        if (this.showIwatchTips && ((Boolean) ur5.b(n0()).a(new Function1() { // from class: com.oplus.aiunit.vision.ow5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceInfoItem.I1((uv5) obj));
            }
        })).booleanValue()) {
            this.showIwatchTips = false;
        }
        Q();
    }

    public final void B1(@NotNull UserDeviceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
        View view = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = this.mLottieAnimationView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.u();
        TextView textView = this.mTvReconnect;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView = this.mIvPoint;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPoint");
            imageView = null;
        }
        imageView.setVisibility(0);
        TextView textView2 = this.mTvStatue;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
            textView2 = null;
        }
        textView2.setVisibility(0);
        ComposeView composeView = this.mHorizBatteryView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHorizBatteryView");
            composeView = null;
        }
        composeView.setVisibility(0);
        TextView textView3 = this.mTvBattery;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.mTvTip;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvTip");
            textView4 = null;
        }
        textView4.setVisibility(8);
        View view2 = this.mViewDivider;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewDivider");
        } else {
            view = view2;
        }
        view.setVisibility(0);
        d1(info);
    }

    public final void C1(String title, String content, String leftButtonText, final Function0<Unit> leftClick, String rightButtonText, final Function0<Unit> rightClick) {
        f1();
        FragmentActivity fragmentActivityN = n();
        if (fragmentActivityN.isFinishing() || fragmentActivityN.isDestroyed()) {
            return;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(fragmentActivityN).setTitle(title).setMessage(content).f0(80).setPositiveButton(leftButtonText, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tw5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DeviceInfoItem.D1(leftClick, dialogInterface, i);
            }
        }).setNegativeButton(rightButtonText, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vw5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DeviceInfoItem.E1(rightClick, dialogInterface, i);
            }
        }).create();
        this.deviceStateErrorDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
    }

    public final void F1() {
        LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
        View view = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = this.mLottieAnimationView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.u();
        TextView textView = this.mTvReconnect;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView = this.mIvPoint;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPoint");
            imageView = null;
        }
        imageView.setVisibility(8);
        TextView textView2 = this.mTvStatue;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
            textView2 = null;
        }
        textView2.setVisibility(8);
        ComposeView composeView = this.mHorizBatteryView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHorizBatteryView");
            composeView = null;
        }
        composeView.setVisibility(8);
        TextView textView3 = this.mTvBattery;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
            textView3 = null;
        }
        textView3.setVisibility(8);
        TextView textView4 = this.mTvTip;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvTip");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.mTvStateErrorTip;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView5 = null;
        }
        textView5.setOnClickListener(null);
        TextView textView6 = this.mTvStateErrorTip;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView6 = null;
        }
        textView6.setVisibility(8);
        View view2 = this.mViewDivider;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewDivider");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void G1() {
        final UserDeviceInfo userDeviceInfoN0 = n0();
        Context contextA = jf8.a();
        String string = contextA.getString(R$string.device_settings_device_bt_dis);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = contextA.getString(R$string.device_settings_wearos_bt_disconnected_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (userDeviceInfoN0 != null) {
            if (userDeviceInfoN0.isDisconnectedByOppo() && userDeviceInfoN0.isConnectedByWearosCloud()) {
                string2 = contextA.getString(R$string.device_settings_device_state_error_oppodis_wearoscloud_new);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            } else if (userDeviceInfoN0.isConnectedByWearosCloud()) {
                string2 = contextA.getString(R$string.device_settings_device_state_error_wearoscloud_new);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            } else if (userDeviceInfoN0.isDisconnectedByOppo()) {
                string2 = contextA.getString(R$string.device_settings_device_state_error_oppodis_new);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            } else if (userDeviceInfoN0.isDisconnectedByWearos()) {
                string = contextA.getString(R$string.device_settings_device_state_error_wearosdis_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                string2 = contextA.getString(R$string.device_settings_device_state_error_wearosdis_new);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        }
        String str = string;
        String str2 = string2 + "\n" + contextA.getString(R$string.device_settings_device_state_error_dialog_tip);
        String string3 = contextA.getString(R$string.device_settings_device_relink);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.rw5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceInfoItem.H1(userDeviceInfoN0, this);
            }
        };
        String string4 = contextA.getString(com.heytap.health.base.R$string.lib_base_close);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        C1(str, str2, string3, function0, string4, null);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.group_device_wearable);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mGroupWearable = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R$id.watch_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mWatchView = (WatchView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R$id.third_device_img);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mThirdImg = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R$id.layout_device_tip_device_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mLayoutDeviceName = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R$id.tv_device_tip_device_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mTvName = (TextView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R$id.iv_device_tip_device_expand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.mIvDeviceExpand = (ImageView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R$id.iv_device_tip_point);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.mIvPoint = (ImageView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R$id.tv_device_tip_mode);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.mTvStatue = (TextView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R$id.tv_third_device_tip_mode);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.mTvThirdStatue = (TextView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R$id.tv_device_reconnect);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.mTvReconnect = (TextView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R$id.tv_device_tip_battery);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.mTvBattery = (TextView) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R$id.iv_device_battery);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.mHorizBatteryView = (ComposeView) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R$id.lottie_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.mLottieAnimationView = (LottieAnimationView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(R$id.view_divider_connect);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.mViewDivider = viewFindViewById14;
        View viewFindViewById15 = itemView.findViewById(R$id.tv_device_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.mTvTip = (TextView) viewFindViewById15;
        View viewFindViewById16 = itemView.findViewById(R$id.tv_state_error_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.mTvStateErrorTip = (TextView) viewFindViewById16;
        TextView textView = this.mTvReconnect;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
            textView = null;
        }
        ih2.b(textView);
        TextView textView2 = this.mTvReconnect;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
            textView2 = null;
        }
        blo.a(textView2, new a());
        View view2 = this.mLayoutDeviceName;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutDeviceName");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                DeviceInfoItem.n1(this.i, view3);
            }
        });
        l1();
        m1();
    }

    public final void J1(final UserDeviceInfo data) {
        f2b.o(getMTag(), d7b.a(data.getMac()) + " connect state:" + data.getConnectionState() + "   currentCapacity:" + data.getCapacityPercent() + " chargeStatus:" + data.getChargeStatus());
        final int capacityPercent = data.getCapacityPercent();
        boolean zIsConnecting = data.isConnecting();
        boolean zIsConnect = data.isConnect();
        TextView textView = this.mTvStatue;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
            textView = null;
        }
        textView.setOnClickListener(null);
        String string = zIsConnecting ? o().getString(R$string.device_settings_device_linking) : zIsConnect ? o().getString(R$string.device_settings_device_linked_state) : o().getString(R$string.device_settings_device_disconnect);
        Intrinsics.checkNotNull(string);
        TextView textView2 = this.mTvStatue;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
            textView2 = null;
        }
        textView2.setText(string);
        f2b.c(getMTag(), "mTvStatue " + string);
        if (zIsConnecting) {
            z1();
            return;
        }
        B1(data);
        if (zIsConnect) {
            TextView textView3 = this.mTvReconnect;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
                textView3 = null;
            }
            textView3.setClickable(false);
            TextView textView4 = this.mTvBattery;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
                textView4 = null;
            }
            textView4.setVisibility(0);
            TextView textView5 = this.mTvReconnect;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
                textView5 = null;
            }
            textView5.setVisibility(8);
            jk3 jk3VarB = ur5.b(data);
            if (UserDeviceInfo.isConnectedBLE(data.getConnectionState())) {
                int i = ((hkb) ur5.e(data.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.cx5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceInfoItem.K1((DeviceModel) obj);
                    }
                })) == lua.a ? R$string.settings_mode_smart_weak : R$string.settings_device_linked_model_01;
                TextView textView6 = this.mTvStatue;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
                    textView6 = null;
                }
                textView6.setText(i);
            } else if ((((Boolean) jk3VarB.a(new Function1() { // from class: com.oplus.aiunit.vision.dx5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceInfoItem.L1((uv5) obj));
                }
            })).booleanValue() && data.isDisconnectedByOppo() && data.isConnectedByWearos()) || (UserDeviceInfo.isConnectedBT(data.getConnectionState()) && ((Boolean) jk3VarB.a(new Function1() { // from class: com.oplus.aiunit.vision.kw5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceInfoItem.M1((uv5) obj));
                }
            })).booleanValue())) {
                TextView textView7 = this.mTvStatue;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
                    textView7 = null;
                }
                textView7.setText(o().getString(R$string.settings_mode_smart));
            }
            if (((Boolean) jk3VarB.a(new Function1() { // from class: com.oplus.aiunit.vision.lw5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceInfoItem.N1((uv5) obj));
                }
            })).booleanValue()) {
                TextView textView8 = this.mTvStatue;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
                    textView8 = null;
                }
                textView8.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mw5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DeviceInfoItem.O1(this.i, view);
                    }
                });
            }
            String strF = capacityPercent >= 0 ? c3d.f(capacityPercent) : "\u202a--%\u202c";
            data.getChargeStatus();
            TextView textView9 = this.mTvBattery;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
                textView9 = null;
            }
            textView9.setText(strF);
            ComposeView composeView = this.mHorizBatteryView;
            if (composeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHorizBatteryView");
                composeView = null;
            }
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-418205515, true, new Function2() { // from class: com.oplus.aiunit.vision.nw5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceInfoItem.P1(capacityPercent, data, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        } else {
            TextView textView10 = this.mTvBattery;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
                textView10 = null;
            }
            textView10.setVisibility(8);
            ComposeView composeView2 = this.mHorizBatteryView;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHorizBatteryView");
                composeView2 = null;
            }
            composeView2.setVisibility(8);
            TextView textView11 = this.mTvReconnect;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
                textView11 = null;
            }
            textView11.setVisibility(0);
            TextView textView12 = this.mTvReconnect;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
                textView12 = null;
            }
            textView12.setClickable(true);
        }
        ImageView imageView2 = this.mIvPoint;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPoint");
        } else {
            imageView = imageView2;
        }
        imageView.setImageResource(zIsConnect ? R$drawable.device_settings_state_connect : R$drawable.device_settings_state_disconnect);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public boolean K(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return !q0();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return R$layout.device_settings_viewholder_tip;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        return new Rect(i, 0, i, this.dp12);
    }

    public final void Q1() {
        RecyclerView.LayoutManager layoutManager = p().getRecyclerView().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.findFirstVisibleItemPosition() != 0) {
            t1();
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
        if (viewFindViewByPosition != null && Intrinsics.areEqual(viewFindViewByPosition, u())) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(-viewFindViewByPosition.getTop(), 0);
            float f = iCoerceAtLeast;
            float f2 = 0.0f;
            float fCoerceIn = RangesKt.coerceIn(f / this.totalScrollDistance, 0.0f, 1.0f);
            if (fCoerceIn <= 0.0f) {
                t1();
                return;
            }
            float fCoerceIn2 = RangesKt.coerceIn(f / this.maxHeightReduce, 0.0f, 1.0f);
            float fCoerceIn3 = iCoerceAtLeast > this.maxHeightReduce ? RangesKt.coerceIn((iCoerceAtLeast - r6) / this.hideScrollDistance, 0.0f, 1.0f) : 0.0f;
            int i = this.maxHeightReduce;
            if (iCoerceAtLeast <= i) {
                i = (int) (i * fCoerceIn2);
            }
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.originalPreviewHeight - i, 0);
            int i2 = this.originalPreviewHeight;
            float f3 = i2 > 0 ? iCoerceAtLeast2 / i2 : 1.0f;
            if (iCoerceAtLeast <= this.maxHeightReduce) {
                f2 = 1.0f - (fCoerceIn2 * this.maxAlphaReduce);
            } else if (iCoerceAtLeast <= this.totalScrollDistance) {
                f2 = (1.0f - this.maxAlphaReduce) * (1.0f - fCoerceIn3);
            }
            View view = this.mCurrImg;
            if (view != null) {
                view.setScaleX(f3);
                view.setScaleY(f3);
                view.setAlpha(f2);
                if (fCoerceIn >= 1.0f) {
                    view.setVisibility(4);
                } else {
                    view.setVisibility(0);
                }
            }
        }
    }

    public final void R1(UserDeviceInfo device) {
        WatchView watchView = this.mWatchView;
        TextView textView = null;
        if (watchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
            watchView = null;
        }
        watchView.L(0.0f, oth.a(o(), 256.0f));
        String name = device.getName();
        TextView textView2 = this.mTvName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvName");
            textView2 = null;
        }
        if (device.getVirtualAccountData() != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = BaseApplication.a().getString(R$string.settings_device_of_new);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            name = String.format(string, Arrays.copyOf(new Object[]{device.getVirtualAccountData().getNikcName(), name}, 2));
            Intrinsics.checkNotNullExpressionValue(name, "format(...)");
        }
        textView2.setText(name);
        if (h0(device)) {
            this.showingPriorityTip = false;
            F1();
            return;
        }
        if (((Boolean) ur5.b(device).a(new Function1() { // from class: com.oplus.aiunit.vision.bx5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceInfoItem.S1((uv5) obj));
            }
        })).booleanValue()) {
            this.showingPriorityTip = true;
            TextView textView3 = this.mTvStateErrorTip;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView3 = null;
            }
            textView3.setOnClickListener(null);
            TextView textView4 = this.mTvStateErrorTip;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView4 = null;
            }
            textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(AppCompatResources.getDrawable(o(), R$drawable.device_settings_ic_tip), (Drawable) null, AppCompatResources.getDrawable(o(), R$drawable.device_settings_right), (Drawable) null);
            TextView textView5 = this.mTvStateErrorTip;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView5 = null;
            }
            textView5.setText("");
            TextView textView6 = this.mTvStateErrorTip;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            } else {
                textView = textView6;
            }
            textView.setVisibility(0);
        } else if (this.showIwatchTips) {
            this.showingPriorityTip = true;
            TextView textView7 = this.mTvStateErrorTip;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView7 = null;
            }
            textView7.setOnClickListener(null);
            TextView textView8 = this.mTvStateErrorTip;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView8 = null;
            }
            textView8.setCompoundDrawablesRelativeWithIntrinsicBounds(AppCompatResources.getDrawable(o(), R$drawable.device_settings_ic_tip), (Drawable) null, (Drawable) null, (Drawable) null);
            TextView textView9 = this.mTvStateErrorTip;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView9 = null;
            }
            textView9.setText("OPPO Health Connect");
            TextView textView10 = this.mTvStateErrorTip;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            } else {
                textView = textView10;
            }
            textView.setVisibility(0);
        } else {
            this.showingPriorityTip = false;
        }
        J1(device);
        if (this.mCurrentUserDeviceInfo == null) {
            this.mCurrentUserDeviceInfo = device;
        }
        UserDeviceInfo userDeviceInfo = this.mCurrentUserDeviceInfo;
        if (userDeviceInfo == null || UserDeviceInfo.isSameDevice(userDeviceInfo, device.getMac())) {
            return;
        }
        this.mCurrentUserDeviceInfo = userDeviceInfo;
        s1(device);
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Z(Unit.INSTANCE);
        if ((Intrinsics.areEqual(type, w07.c.a) || this.showIwatchTips) && ((Boolean) ur5.b(n0()).a(new Function1() { // from class: com.oplus.aiunit.vision.ww5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceInfoItem.p1((uv5) obj));
            }
        })).booleanValue()) {
            this.showIwatchTips = true;
            f2b.c(getMTag(), "showIwatchTips");
        } else {
            this.showIwatchTips = false;
        }
        return super.V(type);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void X() {
        super.X();
        if (Math.abs(System.currentTimeMillis() - this.mUpdateBatteryTimeStamp) > 60000) {
            f2b.c(getMTag(), "onResume requestDeviceBattery");
            this.mUpdateBatteryTimeStamp = System.currentTimeMillis();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.jw5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceInfoItem.q1();
                }
            });
        }
    }

    public final void d1(UserDeviceInfo info) {
        if (this.showingPriorityTip) {
            return;
        }
        TextView textView = null;
        if (!w1(info)) {
            TextView textView2 = this.mTvStateErrorTip;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
                textView2 = null;
            }
            textView2.setOnClickListener(null);
            TextView textView3 = this.mTvStateErrorTip;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            } else {
                textView = textView3;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView4 = this.mTvStateErrorTip;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView4 = null;
        }
        textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(AppCompatResources.getDrawable(o(), R$drawable.device_settings_ic_tip), (Drawable) null, AppCompatResources.getDrawable(o(), R$drawable.device_settings_right), (Drawable) null);
        TextView textView5 = this.mTvStateErrorTip;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView5 = null;
        }
        textView5.setText(o().getString(R$string.device_settings_device_state_error_tip));
        TextView textView6 = this.mTvStateErrorTip;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView6 = null;
        }
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceInfoItem.e1(this.i, view);
            }
        });
        TextView textView7 = this.mTvStateErrorTip;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
        } else {
            textView = textView7;
        }
        textView.setVisibility(0);
    }

    public final void f1() {
        AlertDialog alertDialog = this.deviceStateErrorDialog;
        if (alertDialog != null) {
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        this.deviceStateErrorDialog = null;
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) throws Resources.NotFoundException {
        MutableLiveData<Map<String, b>> mutableLiveDataM0;
        MutableLiveData<Map<String, b>> mutableLiveDataM02;
        Map<String, b> value;
        b bVar;
        Intrinsics.checkNotNullParameter(data, "data");
        d61<?> d61VarM0 = m0();
        if (d61VarM0 == null) {
            f2b.g(getMTag(), "init data not select device");
            return;
        }
        DeviceWatchFaceItem deviceWatchFaceItem = (DeviceWatchFaceItem) p().k(DeviceWatchFaceItem.class);
        if (deviceWatchFaceItem == null) {
            f2b.g(getMTag(), "not find DeviceWatchFaceItem");
        }
        ImageView imageView = this.mIvDeviceExpand;
        WatchView watchView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvDeviceExpand");
            imageView = null;
        }
        g1(imageView);
        if (d61VarM0 instanceof n6p) {
            ImageView imageView2 = this.mThirdImg;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mThirdImg");
                imageView2 = null;
            }
            g1(imageView2);
            TextView textView = this.mTvThirdStatue;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvThirdStatue");
                textView = null;
            }
            g1(textView);
            View view = this.mGroupWearable;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGroupWearable");
                view = null;
            }
            y1(view);
            WatchView watchView2 = this.mWatchView;
            if (watchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView2 = null;
            }
            y1(watchView2);
            WatchView watchView3 = this.mWatchView;
            if (watchView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView3 = null;
            }
            this.mCurrImg = watchView3;
            n6p n6pVar = (n6p) d61VarM0;
            final UserDeviceInfo userDeviceInfoC = n6pVar.c();
            WatchView watchView4 = this.mWatchView;
            if (watchView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView4 = null;
            }
            watchView4.E(userDeviceInfoC.getMac(), userDeviceInfoC.getModel());
            if (h0(userDeviceInfoC) || userDeviceInfoC.isSecondary()) {
                OobeAbility.a aVarA = gjd.a(userDeviceInfoC);
                WatchView watchView5 = this.mWatchView;
                if (watchView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                } else {
                    watchView = watchView5;
                }
                aVarA.n0(watchView);
                Unit unit = Unit.INSTANCE;
            } else if (deviceWatchFaceItem == null || (mutableLiveDataM02 = deviceWatchFaceItem.M0()) == null || (value = mutableLiveDataM02.getValue()) == null || (bVar = value.get(n6pVar.getCurrDeviceMac())) == null) {
                WatchView watchView6 = this.mWatchView;
                if (watchView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                } else {
                    watchView = watchView6;
                }
                watchView.D();
                Unit unit2 = Unit.INSTANCE;
            } else {
                u1(bVar);
            }
            Boolean bool = this.firstLaunchMap.get(userDeviceInfoC.getMac());
            if (bool == null || bool.booleanValue()) {
                DeviceIdManager deviceIdManager = DeviceIdManager.a;
                deviceIdManager.e(userDeviceInfoC.getMac(), userDeviceInfoC.getModel(), deviceIdManager.g(userDeviceInfoC.getMac(), userDeviceInfoC.getModel()), true, userDeviceInfoC.getSkuCode(), userDeviceInfoC.getDeviceType(), new Function1() { // from class: com.oplus.aiunit.vision.yw5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceInfoItem.i1(this.i, userDeviceInfoC, (String) obj);
                    }
                });
            }
            this.firstLaunchMap.put(userDeviceInfoC.getMac(), Boolean.FALSE);
            R1(userDeviceInfoC);
            if (deviceWatchFaceItem != null && (mutableLiveDataM0 = deviceWatchFaceItem.M0()) != null) {
                mutableLiveDataM0.observe(p().getActivity(), this);
            }
        }
        View view2 = this.mCurrImg;
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.oplus.aiunit.vision.zw5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceInfoItem.k1(this.i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void j() {
        super.j();
        this.mUpdateBatteryTimeStamp = 0L;
        f1();
        r1();
        t1();
        DeviceWatchFaceItem deviceWatchFaceItem = (DeviceWatchFaceItem) p().k(DeviceWatchFaceItem.class);
        if (deviceWatchFaceItem != null) {
            deviceWatchFaceItem.M0().observe(p().getActivity(), this);
        } else {
            f2b.g(getMTag(), "not find DeviceWatchFaceItem");
        }
        WatchView watchView = this.mWatchView;
        if (watchView != null) {
            if (watchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView = null;
            }
            watchView.C(null);
        }
    }

    public final void l1() {
        Context contextO = o();
        this.maxHeightReduce = oth.a(contextO, this.maxHeightReduceDp);
        int iA = oth.a(contextO, this.hideScrollDistanceDp);
        this.hideScrollDistance = iA;
        this.totalScrollDistance = this.maxHeightReduce + iA;
    }

    public final void m1() {
        this.scrollListener = new RecyclerView.OnScrollListener() { // from class: com.heytap.health.device.tab.itemview.wearable.DeviceInfoItem$initScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                this.a.Q1();
            }
        };
        RecyclerView recyclerView = p().getRecyclerView();
        RecyclerView.OnScrollListener onScrollListener = this.scrollListener;
        Intrinsics.checkNotNull(onScrollListener);
        recyclerView.addOnScrollListener(onScrollListener);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull Map<String, b> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        d61<?> d61VarM0 = m0();
        if (d61VarM0 == null) {
            f2b.g(getMTag(), "onChanged not find wearable device");
            return;
        }
        if (d61VarM0.e()) {
            b bVar = value.get(d61VarM0.getCurrDeviceMac());
            if (bVar != null) {
                u1(bVar);
                return;
            }
            f2b.g(getMTag(), "onChanged not find " + d7b.a(d61VarM0.getCurrDeviceMac()) + " wf");
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 8;
    }

    public final void r1() {
        RecyclerView.OnScrollListener onScrollListener = this.scrollListener;
        if (onScrollListener != null) {
            p().getRecyclerView().removeOnScrollListener(onScrollListener);
            this.scrollListener = null;
        }
    }

    public final void s1(UserDeviceInfo deviceInfo) {
        u1o.e(new xq5(deviceInfo.getFirmwareVersion(), deviceInfo.getModel(), deviceInfo.getDeviceSn(), deviceInfo.getMac()), 2, null, 4, -1);
    }

    public final void t1() {
        View view = this.mCurrImg;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setAlpha(1.0f);
            view.setVisibility(0);
            int i = this.originalPreviewWidth;
            if (i <= 0 || this.originalPreviewHeight <= 0) {
                return;
            }
            view.setPivotX(i / 2.0f);
            view.setPivotY(this.originalPreviewHeight);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1(b faceBeanWrapper) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        List<a.C0341a> listA = faceBeanWrapper.a();
        if (listA == null || listA.isEmpty()) {
            List<zji> listB = faceBeanWrapper.b();
            if (listB != null && !listB.isEmpty()) {
                String strA = faceBeanWrapper.b().get(0).a();
                T t = str;
                if (strA != null) {
                    t = strA;
                }
                objectRef.element = t;
            }
        } else {
            String strA2 = faceBeanWrapper.a().get(0).a();
            T t2 = str;
            if (strA2 != null) {
                t2 = strA2;
            }
            objectRef.element = t2;
        }
        boolean z = this.mWatchView != null;
        f2b.o(getMTag(), "firstWF:" + objectRef.element + " initialized:" + z);
        if (z) {
            WatchView watchView = this.mWatchView;
            if (watchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatchView");
                watchView = null;
            }
            watchView.C(new Runnable() { // from class: com.oplus.aiunit.vision.uw5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceInfoItem.v1(objectRef, this);
                }
            });
        }
    }

    public final boolean w1(UserDeviceInfo info) {
        if (!((Boolean) ur5.e(info.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.sw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceInfoItem.x1((DeviceModel) obj));
            }
        })).booleanValue() || info.isDisconnected() || info.isConnectBLE()) {
            return false;
        }
        return info.isDisconnectedByOppo() || info.isDisconnectedByWearos() || info.isConnectedByWearosCloud();
    }

    public final void z1() {
        LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
        TextView textView = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = this.mLottieAnimationView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
            lottieAnimationView2 = null;
        }
        if (!lottieAnimationView2.s()) {
            LottieAnimationView lottieAnimationView3 = this.mLottieAnimationView;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLottieAnimationView");
                lottieAnimationView3 = null;
            }
            lottieAnimationView3.post(new Runnable() { // from class: com.oplus.aiunit.vision.qw5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceInfoItem.A1(this.i);
                }
            });
        }
        View view = this.mViewDivider;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewDivider");
            view = null;
        }
        view.setVisibility(8);
        TextView textView2 = this.mTvReconnect;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvReconnect");
            textView2 = null;
        }
        textView2.setVisibility(8);
        ImageView imageView = this.mIvPoint;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPoint");
            imageView = null;
        }
        imageView.setVisibility(8);
        TextView textView3 = this.mTvStatue;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStatue");
            textView3 = null;
        }
        textView3.setVisibility(0);
        ComposeView composeView = this.mHorizBatteryView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHorizBatteryView");
            composeView = null;
        }
        composeView.setVisibility(8);
        TextView textView4 = this.mTvBattery;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvBattery");
            textView4 = null;
        }
        textView4.setVisibility(8);
        TextView textView5 = this.mTvTip;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvTip");
            textView5 = null;
        }
        textView5.setVisibility(8);
        if (this.showingPriorityTip) {
            return;
        }
        TextView textView6 = this.mTvStateErrorTip;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
            textView6 = null;
        }
        textView6.setOnClickListener(null);
        TextView textView7 = this.mTvStateErrorTip;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateErrorTip");
        } else {
            textView = textView7;
        }
        textView.setVisibility(8);
    }
}
