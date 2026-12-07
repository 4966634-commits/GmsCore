package com.heytap.sports.record.details.cards;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.processor.CloudDeviceProcessor;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.BaseRecordHeaderCard;
import com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt;
import com.heytap.sports.record.details.vm.HeaderMapCardViewModel;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.SportSummaryBean;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.kza;
import com.oplus.aiunit.vision.mvk;
import com.oplus.aiunit.vision.ni7;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pkg;
import com.oplus.aiunit.vision.qfa;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yyk;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 d2\u00020\u0001:\u0002Â\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000fH\u0096@¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0017H\u0016¢\u0006\u0004\b+\u0010&J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\r¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J2\u00109\u001a\u00020\u000f2#\u00108\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u000f04¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\r¢\u0006\u0004\b;\u00100J%\u0010?\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0017H\u0016¢\u0006\u0004\bA\u0010&J\u000f\u0010B\u001a\u00020\u000fH\u0004¢\u0006\u0004\bB\u0010CJ\u0012\u0010E\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0004\bE\u0010!J\u000f\u0010F\u001a\u00020\u000fH\u0016¢\u0006\u0004\bF\u0010CJ\u000f\u0010G\u001a\u00020\u000fH\u0016¢\u0006\u0004\bG\u0010CJ\u000f\u0010H\u001a\u00020\u000fH\u0016¢\u0006\u0004\bH\u0010CJ\u000f\u0010I\u001a\u00020\u000fH\u0016¢\u0006\u0004\bI\u0010CJ\u000f\u0010J\u001a\u00020\u000fH\u0016¢\u0006\u0004\bJ\u0010CJ\u0019\u0010M\u001a\u00020\u000f2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u0017H\u0016¢\u0006\u0004\bP\u0010\u001cJ\u001f\u0010T\u001a\u00020\u000f2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010S\u001a\u000201¢\u0006\u0004\bT\u0010UJ\u0013\u0010W\u001a\u00020\u000f*\u00020VH\u0004¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u000fH\u0016¢\u0006\u0004\bY\u0010CJ\u000f\u0010Z\u001a\u00020\u0017H\u0016¢\u0006\u0004\bZ\u0010&J!\u0010_\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010]H\u0004¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u000fH\u0016¢\u0006\u0004\ba\u0010CR\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010s\u001a\u0002018\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u00103\"\u0004\bq\u0010rR\u001a\u0010x\u001a\u00020\n8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR$\u0010\u007f\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001d\u0010\u0081\u0001\u001a\u00020\u00178\u0004X\u0084\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010d\u001a\u0005\b\u0081\u0001\u0010&R6\u0010\u0089\u0001\u001a\u0004\u0018\u00010'2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010'8\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R5\u0010\u008f\u0001\u001a\u0004\u0018\u00010\r2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\r8\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u00100\"\u0006\b\u008d\u0001\u0010\u008e\u0001R8\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020=0\u0090\u00012\u000e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020=0\u0090\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\"\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u0096\u00018\u0006¢\u0006\u000f\n\u0005\b%\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R!\u0010\u000e\u001a\u0005\u0018\u00010\u009b\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R'\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u0096\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0097\u0001\u001a\u0006\b¢\u0001\u0010\u0099\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R&\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u0096\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0097\u0001\u001a\u0006\b¨\u0001\u0010\u0099\u0001R/\u0010¬\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010©\u00010\u0096\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0097\u0001\u001a\u0006\b«\u0001\u0010\u0099\u0001R.\u0010®\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010©\u00010\u0096\u00018\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\bo\u0010\u0097\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0099\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010³\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010dR\u0017\u0010´\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010dR\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010·\u0001R\u001e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010·\u0001R8\u0010Á\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010»\u00018\u0016@TX\u0096\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001¨\u0006Ã\u0001"}, d2 = {"Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "mOneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "mTrackMetaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;)V", "Landroid/content/Context;", "context", "", "totalDis", "totalTime", "", "runExtra", "", "q0", "(Landroid/content/Context;JJLjava/lang/String;)V", "Landroid/view/View;", "p0", "(Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "best", "", "s0", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)Z", "isBest", "Q", "(Z)V", "shareName", "t0", "(Ljava/lang/String;Z)V", "K0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "C", "()Z", "Lcom/heytap/health/account/AccountUserInfo;", "info", "M0", "(Landroid/content/Context;Lcom/heytap/health/account/AccountUserInfo;)V", "l0", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "U", "()Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "e0", "()Ljava/lang/String;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()I", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "callback", "J0", "(Lkotlin/jvm/functions/Function1;)V", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/oplus/aiunit/vision/eqk;", "list", "n0", "(Landroid/content/Context;Ljava/util/List;)V", "m0", "Y0", "()V", "Landroid/graphics/Bitmap;", "g0", "B0", "x0", "w0", "y0", "A0", "Landroid/os/Bundle;", "bundle", "u0", "(Landroid/os/Bundle;)V", "visibility", "U0", "Landroid/graphics/drawable/GradientDrawable;", ResourcesUtil.ResourceType.DRAWABLE, "sportMode", "S", "(Landroid/graphics/drawable/GradientDrawable;I)V", "Landroidx/compose/ui/platform/ComposeView;", "P0", "(Landroidx/compose/ui/platform/ComposeView;)V", "X0", "W0", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "viewModel", "D0", "(Landroidx/lifecycle/LifecycleOwner;Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;)V", "g", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Z", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "setMOneTimeSport", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "d0", "()Lcom/heytap/databaseengine/model/SportMetaData;", "setMTrackMetaData", "(Lcom/heytap/databaseengine/model/SportMetaData;)V", "v", "I", "a0", "setMSportMode", "(I)V", "mSportMode", "w", "J", "b0", "()J", "mStartTime", "x", "Landroid/graphics/Bitmap;", "f0", "()Landroid/graphics/Bitmap;", "T0", "(Landroid/graphics/Bitmap;)V", "mapBitmap", "y", "isPhone", "value", "z", "Lcom/heytap/health/account/AccountUserInfo;", "Y", "()Lcom/heytap/health/account/AccountUserInfo;", "setMAccountUserInfo", "(Lcom/heytap/health/account/AccountUserInfo;)V", "mAccountUserInfo", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/lang/String;", ExifInterface.LONGITUDE_WEST, "O0", "(Ljava/lang/String;)V", ServiceNodeBundleKeys.DEVICE_NAME, "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "B", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "c0", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "mSummaryList", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "getMSummaryShowMoreBt", "()Landroidx/compose/runtime/MutableState;", "mSummaryShowMoreBt", "Lcom/heytap/databaseengine/model/RunExtra;", "D", "Lcom/heytap/databaseengine/model/RunExtra;", "i0", "()Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/oplus/aiunit/vision/u9k;", ExifInterface.LONGITUDE_EAST, "X", "headCardState", UserInfo.SEX_FEMALE, "Landroidx/compose/ui/platform/ComposeView;", "mMainCardCompose", "G", "isFold", "Lkotlin/Function0;", "H", "k0", "sportInfoClick", "getMainDataClick", "mainDataClick", "L", "Landroid/view/View;", "gpsTipsButton", "M", "foldObserved", "bestRecordObserved", "Lcom/heytap/health/base/livedata/OLiveData;", "R", "Lcom/heytap/health/base/livedata/OLiveData;", "longestDistanceLiveData", "maximumDurationLiveData", "bestPaceLiveData", "Lcom/oplus/aiunit/vision/kqi;", "Lcom/oplus/aiunit/vision/kqi;", "j0", "()Lcom/oplus/aiunit/vision/kqi;", "V0", "(Lcom/oplus/aiunit/vision/kqi;)V", "skiField", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseRecordHeaderCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRecordHeaderCard.kt\ncom/heytap/sports/record/details/cards/BaseRecordHeaderCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,500:1\n1#2:501\n360#3,7:502\n1225#4,6:509\n1225#4,6:516\n1225#4,6:522\n77#5:515\n*S KotlinDebug\n*F\n+ 1 BaseRecordHeaderCard.kt\ncom/heytap/sports/record/details/cards/BaseRecordHeaderCard\n*L\n471#1:502,7\n384#1:509,6\n391#1:516,6\n394#1:522,6\n385#1:515\n*E\n"})
/* loaded from: classes7.dex */
public abstract class BaseRecordHeaderCard extends e0 {

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public String deviceName;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<SportSummaryBean> mSummaryList;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mSummaryShowMoreBt;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public final RunExtra runExtra;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final MutableState<SportHeadCardMainDataState> headCardState;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public ComposeView mMainCardCompose;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isFold;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Function0<Unit>> sportInfoClick;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Function0<Unit>> mainDataClick;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public View gpsTipsButton;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean foldObserved;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean bestRecordObserved;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<TrackMetadataStat> longestDistanceLiveData;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<TrackMetadataStat> maximumDurationLiveData;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<TrackMetadataStat> bestPaceLiveData;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public kqi skiField;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OneTimeSport mOneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public SportMetaData mTrackMetaData;

    /* renamed from: v, reason: from kotlin metadata */
    public int mSportMode;

    /* renamed from: w, reason: from kotlin metadata */
    public final long mStartTime;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Bitmap mapBitmap;

    /* renamed from: y, reason: from kotlin metadata */
    public final boolean isPhone;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public AccountUserInfo mAccountUserInfo;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/record/details/cards/BaseRecordHeaderCard$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.cards.BaseRecordHeaderCard$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", "open_water_swim_gps_tips").navigation();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/details/cards/BaseRecordHeaderCard$b", "Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", "", "result", "", "b", "(Ljava/lang/String;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CloudDeviceProcessor.a<String> {
        public final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super String, Unit> function1) {
            this.b = function1;
        }

        @Override // com.heytap.health.devicemanager.processor.CloudDeviceProcessor.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            BaseRecordHeaderCard.this.O0(result);
            this.b.invoke(result);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    public BaseRecordHeaderCard(@NotNull OneTimeSport mOneTimeSport, @Nullable SportMetaData sportMetaData) {
        Intrinsics.checkNotNullParameter(mOneTimeSport, "mOneTimeSport");
        this.mOneTimeSport = mOneTimeSport;
        this.mTrackMetaData = sportMetaData;
        this.mSportMode = mOneTimeSport.getSportMode();
        this.mStartTime = this.mOneTimeSport.getStartTimestamp();
        this.isPhone = ArraysKt.contains(new String[]{null, "Phone", "mobile", ""}, this.mOneTimeSport.getDeviceType());
        this.mSummaryList = new SnapshotStateList<>();
        Boolean bool = Boolean.TRUE;
        this.mSummaryShowMoreBt = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        SportMetaData mTrackMetaData = getMTrackMetaData();
        this.runExtra = (RunExtra) GsonUtil.a(mTrackMetaData != null ? mTrackMetaData.getRunExtra() : null, RunExtra.class);
        this.headCardState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SportHeadCardMainDataState(null, false, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33554431, null), null, 2, null);
        this.isFold = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.sportInfoClick = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.mainDataClick = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.longestDistanceLiveData = new OLiveData<>();
        this.maximumDurationLiveData = new OLiveData<>();
        this.bestPaceLiveData = new OLiveData<>();
    }

    public static final Unit F0(BaseRecordHeaderCard baseRecordHeaderCard, TrackMetadataStat trackMetadataStat) {
        baseRecordHeaderCard.Q(baseRecordHeaderCard.s0(trackMetadataStat));
        return Unit.INSTANCE;
    }

    public static final Unit G0(BaseRecordHeaderCard baseRecordHeaderCard, TrackMetadataStat trackMetadataStat) {
        baseRecordHeaderCard.t0("duration", baseRecordHeaderCard.s0(trackMetadataStat));
        return Unit.INSTANCE;
    }

    public static final Unit H0(BaseRecordHeaderCard baseRecordHeaderCard, TrackMetadataStat trackMetadataStat) {
        baseRecordHeaderCard.t0(Element.ELEMENT_NAME_AVG_PACE, baseRecordHeaderCard.s0(trackMetadataStat));
        return Unit.INSTANCE;
    }

    public static final Unit I0(BaseRecordHeaderCard baseRecordHeaderCard, NearUIConfig.Status status) {
        baseRecordHeaderCard.isFold.setValue(Boolean.valueOf(status == NearUIConfig.Status.FOLD));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object L0(BaseRecordHeaderCard baseRecordHeaderCard, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q0(final BaseRecordHeaderCard baseRecordHeaderCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1096895021, i, -1, "com.heytap.sports.record.details.cards.BaseRecordHeaderCard.setHeadCardContent.<anonymous> (BaseRecordHeaderCard.kt:383)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = rfa.a();
                composer.updateRememberedValue(objRememberedValue);
            }
            final qfa qfaVar = (qfa) objRememberedValue;
            final Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zBooleanValue = baseRecordHeaderCard.isFold.getValue().booleanValue();
            MutableState<SportHeadCardMainDataState> mutableState = baseRecordHeaderCard.headCardState;
            Function0<Unit> value = baseRecordHeaderCard.mainDataClick.getValue();
            Function0<Unit> value2 = baseRecordHeaderCard.sportInfoClick.getValue();
            boolean zW0 = baseRecordHeaderCard.W0();
            MutableState<Boolean> mutableState2 = baseRecordHeaderCard.mSummaryShowMoreBt;
            boolean zChangedInstance = composer.changedInstance(baseRecordHeaderCard);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ld1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BaseRecordHeaderCard.R0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            boolean zChangedInstance2 = composer.changedInstance(context) | composer.changedInstance(qfaVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.md1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BaseRecordHeaderCard.S0(context, qfaVar);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            SportRecordHeaderComposeKt.q0(zBooleanValue, mutableState, null, null, null, value2, value, function0, zW0, mutableState2, (Function0) objRememberedValue3, composer, 0, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(BaseRecordHeaderCard baseRecordHeaderCard) {
        Context mContext = baseRecordHeaderCard.getMContext();
        Activity activity = mContext instanceof Activity ? (Activity) mContext : null;
        if (activity != null) {
            rfa.a().l(activity);
        }
        return Unit.INSTANCE;
    }

    public static final Unit R0(BaseRecordHeaderCard baseRecordHeaderCard) {
        baseRecordHeaderCard.X0();
        return Unit.INSTANCE;
    }

    public static final Unit S0(Context context, qfa qfaVar) {
        if (context != null) {
            qfaVar.l(context);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object h0(BaseRecordHeaderCard baseRecordHeaderCard, Continuation<? super Bitmap> continuation) {
        return null;
    }

    public static final float o0(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return 3600.0f / f;
    }

    public static final Unit r0(BaseRecordHeaderCard baseRecordHeaderCard, Object valueObj, double d, String format) {
        RunExtra runExtra;
        Integer fatMode;
        Intrinsics.checkNotNullParameter(valueObj, "valueObj");
        Intrinsics.checkNotNullParameter(format, "format");
        String strValueOf = String.valueOf(valueObj);
        MutableState<SportHeadCardMainDataState> mutableState = baseRecordHeaderCard.headCardState;
        SportHeadCardMainDataState value = mutableState.getValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(format, Arrays.copyOf(new Object[]{valueObj}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableState.setValue(SportHeadCardMainDataState.b(value, null, false, false, null, strValueOf, (strValueOf.length() > 5 || !((runExtra = baseRecordHeaderCard.runExtra) == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1)) ? 42 : 48, StringsKt.replace$default(str, strValueOf, "", false, 4, (Object) null), false, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33554319, null));
        return Unit.INSTANCE;
    }

    public void A0() {
    }

    public void B0() {
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public boolean C() {
        return true;
    }

    public final void D0(@NotNull LifecycleOwner lifecycleOwner, @Nullable HeaderMapCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (!bfk.j(getMSportMode())) {
            f2b.c("BaseRecordHeaderCard", "queryBestRunningRecord skip: not run mode");
            return;
        }
        if (viewModel == null) {
            f2b.c("BaseRecordHeaderCard", "queryBestRunningRecord fail: viewModel is null");
            return;
        }
        if (!this.bestRecordObserved) {
            this.bestRecordObserved = true;
            this.longestDistanceLiveData.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.dd1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseRecordHeaderCard.F0(this.i, (TrackMetadataStat) obj);
                }
            }));
            this.maximumDurationLiveData.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.ed1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseRecordHeaderCard.G0(this.i, (TrackMetadataStat) obj);
                }
            }));
            this.bestPaceLiveData.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.fd1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseRecordHeaderCard.H0(this.i, (TrackMetadataStat) obj);
                }
            }));
        }
        viewModel.o(this.longestDistanceLiveData, "longest_distance");
        viewModel.o(this.maximumDurationLiveData, "max_duration");
        viewModel.o(this.bestPaceLiveData, "fastest_avg_pace");
    }

    public final void J0(@NotNull Function1<? super String, Unit> callback) {
        String string;
        String awName;
        Intrinsics.checkNotNullParameter(callback, "callback");
        b bVar = new b(callback);
        if (!Intrinsics.areEqual(this.mOneTimeSport.getDeviceType(), o56.i)) {
            CloudDeviceProcessor.c(this.mOneTimeSport.getDeviceUniqueId(), this.mOneTimeSport.getDeviceType(), bVar);
            return;
        }
        SportMetaData mTrackMetaData = getMTrackMetaData();
        RunExtra runExtra = (RunExtra) GsonUtil.a(mTrackMetaData != null ? mTrackMetaData.getRunExtra() : null, RunExtra.class);
        String awName2 = runExtra != null ? runExtra.getAwName() : null;
        String str = "";
        if (awName2 != null && awName2.length() != 0) {
            if (runExtra != null && (awName = runExtra.getAwName()) != null) {
                str = awName;
            }
            bVar.a(str);
            return;
        }
        Context mContext = getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_iwatch_default_name)) != null) {
            str = string;
        }
        bVar.a(str);
    }

    @Nullable
    public Object K0(@NotNull Continuation<? super Unit> continuation) {
        return L0(this, continuation);
    }

    public void M0(@Nullable Context context, @Nullable AccountUserInfo info) {
        this.mAccountUserInfo = info;
        if (info != null) {
            String str = info.userName;
            String str2 = info.avatarUrl;
            f2b.c("BaseRecordHeaderCard", "name | avatar : " + str + " | " + str2);
            MutableState<SportHeadCardMainDataState> mutableState = this.headCardState;
            mutableState.setValue(SportHeadCardMainDataState.b(mutableState.getValue(), null, false, false, null, null, 0, null, false, null, null, str == null ? "" : str, str2 == null ? "" : str2, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33551359, null));
        }
    }

    public final void O0(@Nullable String str) {
        this.deviceName = str;
    }

    public final void P0(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        this.mMainCardCompose = composeView;
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1096895021, true, new Function2() { // from class: com.oplus.aiunit.vision.jd1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseRecordHeaderCard.Q0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void Q(boolean isBest) {
        final BaseRecordHeaderCard baseRecordHeaderCard = this;
        boolean z = isBest && rfa.a().r();
        SportHeadCardMainDataState value = baseRecordHeaderCard.headCardState.getValue();
        if (value.getShowBestRecord() != isBest || value.getShowArrow() != z) {
            baseRecordHeaderCard.headCardState.setValue(SportHeadCardMainDataState.b(value, null, false, isBest, null, null, 0, null, z, null, null, null, null, null, false, null, null, false, false, 0, 0, 0, 0, null, 0L, null, 33554299, null));
            baseRecordHeaderCard = this;
        }
        baseRecordHeaderCard.mainDataClick.setValue(z ? new Function0() { // from class: com.oplus.aiunit.vision.hd1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseRecordHeaderCard.R(this.i);
            }
        } : null);
    }

    public final void S(@Nullable GradientDrawable drawable, int sportMode) {
        Context mContext = getMContext();
        if (mContext != null) {
            int color = mContext.getColor(bfk.a.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_run : bfk.e.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_ride : bfk.g.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_fitness : bfk.c.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_walk : bfk.l.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_snow : bfk.f.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_swim : bfk.m.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_water : bfk.h.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_yoga : bfk.i.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_dance : bfk.j.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_outdoor : bfk.k.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_ball : bfk.n.contains(Integer.valueOf(sportMode)) ? R$color.sports_record_head_bg_leisure : sportMode == 38 ? R$color.sports_record_head_bg_game : R$color.sports_record_head_bg_custom);
            if (drawable != null) {
                int[] colors = drawable.getColors();
                if (colors != null) {
                    if (!(colors.length == 0)) {
                        colors[0] = color;
                    }
                } else {
                    colors = null;
                }
                drawable.setColors(colors);
            }
        }
    }

    @NotNull
    public final String T() {
        Locale locale;
        Resources resources;
        Configuration configuration;
        LocaleList locales;
        kza.a();
        Context mContext = getMContext();
        if (mContext == null || (resources = mContext.getResources()) == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null) {
            locale = Locale.US;
        }
        String str = new SimpleDateFormat(CollectionsKt.listOf((Object[]) new String[]{"zh", "sv", "ja"}).contains(locale.getLanguage()) ? "yyyy-MM-dd HH:mm" : (Intrinsics.areEqual(locale.getLanguage(), "en") && Intrinsics.areEqual(locale.getCountry(), "US")) ? "MM-dd-yyyy HH:mm" : "dd-MM-yyyy HH:mm", Locale.getDefault()).format(Long.valueOf(getMStartTime()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void T0(@Nullable Bitmap bitmap) {
        this.mapBitmap = bitmap;
    }

    @Nullable
    public DataType U() {
        String mainValue;
        String mainValue2;
        SportHeadCardMainDataState value = this.headCardState.getValue();
        String mainUnit = value.getMainUnit();
        if (bfk.p.contains(Integer.valueOf(getMSportMode()))) {
            mainValue = value.getSportName();
            mainValue2 = mainValue;
        } else {
            mainValue = value.getMainValue();
            mainValue2 = value.getMainValue();
        }
        return new DataType(mainValue, true, true, mainUnit, mainValue2);
    }

    public void U0(boolean visibility) {
    }

    public int V() {
        return 0;
    }

    public void V0(@Nullable kqi kqiVar) {
        this.skiField = kqiVar;
    }

    @Nullable
    /* renamed from: W, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    public boolean W0() {
        return true;
    }

    @NotNull
    public final MutableState<SportHeadCardMainDataState> X() {
        return this.headCardState;
    }

    public void X0() {
    }

    @Nullable
    /* renamed from: Y, reason: from getter */
    public final AccountUserInfo getMAccountUserInfo() {
        return this.mAccountUserInfo;
    }

    public final void Y0() {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new BaseRecordHeaderCard$updateGpsTipsUI$1(this, null), 3, null);
        }
    }

    @NotNull
    /* renamed from: Z, reason: from getter */
    public final OneTimeSport getMOneTimeSport() {
        return this.mOneTimeSport;
    }

    /* renamed from: a0, reason: from getter */
    public int getMSportMode() {
        return this.mSportMode;
    }

    /* renamed from: b0, reason: from getter */
    public long getMStartTime() {
        return this.mStartTime;
    }

    @NotNull
    public final SnapshotStateList<SportSummaryBean> c0() {
        return this.mSummaryList;
    }

    @Nullable
    /* renamed from: d0, reason: from getter */
    public SportMetaData getMTrackMetaData() {
        return this.mTrackMetaData;
    }

    @NotNull
    public final String e0() {
        return this.headCardState.getValue().getMainValue();
    }

    @Nullable
    /* renamed from: f0, reason: from getter */
    public final Bitmap getMapBitmap() {
        return this.mapBitmap;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void g() {
        this.longestDistanceLiveData.h();
        this.maximumDurationLiveData.h();
        this.bestPaceLiveData.h();
        this.bestRecordObserved = false;
        ComposeView composeView = this.mMainCardCompose;
        if (composeView != null) {
            composeView.disposeComposition();
        }
        this.mMainCardCompose = null;
        super.g();
    }

    @Nullable
    public Object g0(@NotNull Continuation<? super Bitmap> continuation) {
        return h0(this, continuation);
    }

    @Nullable
    /* renamed from: i0, reason: from getter */
    public final RunExtra getRunExtra() {
        return this.runExtra;
    }

    @Nullable
    /* renamed from: j0, reason: from getter */
    public kqi getSkiField() {
        return this.skiField;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (cardView != null) {
            p0(cardView);
        }
        if (this.foldObserved) {
            return;
        }
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity != null) {
            this.foldObserved = true;
            com.heytap.health.base.resposiveui.config.a.m(baseActivity).p().observe(baseActivity, new c(new Function1() { // from class: com.oplus.aiunit.vision.gd1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseRecordHeaderCard.I0(this.i, (NearUIConfig.Status) obj);
                }
            }));
        }
    }

    @NotNull
    public final MutableState<Function0<Unit>> k0() {
        return this.sportInfoClick;
    }

    public boolean l0() {
        return false;
    }

    public boolean m0() {
        return false;
    }

    public void n0(@NotNull Context context, @NotNull List<SportSummaryBean> list) throws Resources.NotFoundException {
        double d;
        double avgPace;
        double bestPace;
        Float fA0;
        Integer fatMode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        f2b.o("BaseRecordHeaderCard", "mTrackMetaData is null(" + (getMTrackMetaData() == null) + ")");
        SportMetaData mTrackMetaData = getMTrackMetaData();
        if (mTrackMetaData != null) {
            q0(context, mTrackMetaData.getModifiedTotalDistance() != 0 ? mTrackMetaData.getModifiedTotalDistance() : mTrackMetaData.getTotalDistance(), mTrackMetaData.getTotalTime(), mTrackMetaData.getRunExtra());
            if (hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen")) {
                bestPace = hnh.m("sport_debug_mode_sp").j("sport_debug_yaxis_max");
            } else {
                if (mTrackMetaData.getAvgPace() == 0) {
                    avgPace = 0.0d;
                    d = 3600.0d;
                } else {
                    d = 3600.0d;
                    avgPace = 1 / (mTrackMetaData.getAvgPace() / 3600.0d);
                }
                bestPace = mTrackMetaData.getBestPace() == 0 ? 0.0d : 1 / (mTrackMetaData.getBestPace() / d);
                if (bestPace < avgPace) {
                    f2b.g("BaseRecordHeaderCard", "metadata maxSpeed exception " + bestPace);
                    SportChartDataViewModel viewModel = getViewModel();
                    if (viewModel != null && (fA0 = viewModel.a0(this.mOneTimeSport.getData(), new Function1() { // from class: com.oplus.aiunit.vision.id1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Float.valueOf(BaseRecordHeaderCard.o0(((Float) obj).floatValue()));
                        }
                    })) != null) {
                        Double dB = yyk.b(fA0.floatValue());
                        Intrinsics.checkNotNullExpressionValue(dB, "floatToDouble(...)");
                        bestPace = dB.doubleValue();
                    }
                }
            }
            double d2 = bestPace;
            boolean z = this.isPhone;
            int mSportMode = getMSportMode();
            String deviceType = this.mOneTimeSport.getDeviceType();
            RunExtra runExtra = (RunExtra) GsonUtil.a(mTrackMetaData.getRunExtra(), RunExtra.class);
            String data = this.mOneTimeSport.getData();
            mvk.w5(z, d2, mSportMode, deviceType, mTrackMetaData, runExtra, data, list, (256 & 256) != 0 ? mvk.v5(deviceType, mSportMode, data, runExtra) : false);
            MutableState<SportHeadCardMainDataState> mutableState = this.headCardState;
            SportHeadCardMainDataState value = mutableState.getValue();
            pkg pkgVar = pkg.a;
            String strT = pkg.t(pkgVar, getMSportMode() == 7 || getMSportMode() == 809, mTrackMetaData.getRunExtra(), null, 4, null);
            String strR = pkgVar.r(this.mOneTimeSport.getSportMode(), this.mOneTimeSport.getSource());
            SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
            String strX = mSportRecordViewModel != null ? mSportRecordViewModel.X() : null;
            if (strX == null) {
                strX = "";
            }
            String str = strX;
            String strT2 = T();
            RunExtra runExtra2 = this.runExtra;
            boolean z2 = (runExtra2 == null || (fatMode = runExtra2.getFatMode()) == null || fatMode.intValue() != 1) ? false : true;
            RunExtra runExtra3 = this.runExtra;
            int fatBurning = runExtra3 != null ? runExtra3.getFatBurning() : 0;
            RunExtra runExtra4 = this.runExtra;
            int totalCal = runExtra4 != null ? runExtra4.getTotalCal() : 0;
            RunExtra runExtra5 = this.runExtra;
            mutableState.setValue(SportHeadCardMainDataState.b(value, str, false, false, strT, null, 0, null, false, strT2, null, null, null, null, false, null, null, false, z2, fatBurning, totalCal, runExtra5 != null ? runExtra5.getAvgFatBurningRate() : 0, ni7.c(ni7.a, this.runExtra, mTrackMetaData.getTotalTime(), 0, 4, null), this.mSummaryList, 0L, strR, 8519414, null));
        }
    }

    public final void p0(View view) {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new BaseRecordHeaderCard$initGpsButton$1(view, this, null), 3, null);
        }
    }

    public final void q0(Context context, long totalDis, long totalTime, String runExtra) throws Resources.NotFoundException {
        DataHelper.a.i(context, false, getMSportMode(), totalDis, totalTime, runExtra, new Function3() { // from class: com.oplus.aiunit.vision.kd1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BaseRecordHeaderCard.r0(this.i, obj, ((Double) obj2).doubleValue(), (String) obj3);
            }
        });
    }

    public final boolean s0(TrackMetadataStat best) {
        if (best == null) {
            return false;
        }
        String clientDataId = this.mOneTimeSport.getClientDataId();
        String clientDataId2 = best.getClientDataId();
        return (clientDataId2 == null || clientDataId2.length() == 0 || !Intrinsics.areEqual(best.getClientDataId(), clientDataId)) ? false : true;
    }

    public final void t0(String shareName, boolean isBest) {
        Iterator<SportSummaryBean> it = this.mSummaryList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getShareName(), shareName)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0 || this.mSummaryList.get(i).getIsBest() == isBest) {
            return;
        }
        SnapshotStateList<SportSummaryBean> snapshotStateList = this.mSummaryList;
        snapshotStateList.set(i, SportSummaryBean.h(snapshotStateList.get(i), null, 0, null, 0, isBest, null, null, null, null, null, 1007, null));
    }

    public void u0(@Nullable Bundle bundle) {
    }

    public void w0() {
        Y0();
    }

    public void x0() {
        this.mSummaryShowMoreBt.setValue(Boolean.FALSE);
        View view = this.gpsTipsButton;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void y0() {
    }
}
