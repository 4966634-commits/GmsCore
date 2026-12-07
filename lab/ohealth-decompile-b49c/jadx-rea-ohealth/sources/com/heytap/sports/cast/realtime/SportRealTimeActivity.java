package com.heytap.sports.cast.realtime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.model.SportCastViewModel;
import com.heytap.sports.cast.realtime.SportRealTimeActivity;
import com.heytap.sports.cast.realtime.a;
import com.heytap.sports.cast.realtime.c;
import com.heytap.sports.cast.realtime.f;
import com.heytap.sports.cast.realtime.h;
import com.heytap.sports.cast.util.SportCastTimeoutJob;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.heytap.sports.cast.watch.protocol.EndConfirmDecision;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.EndRejection;
import com.oplus.aiunit.vision.SportCastControlState;
import com.oplus.aiunit.vision.SportCastRealtimeUiState;
import com.oplus.aiunit.vision.SportDistanceCalibrationEndResult;
import com.oplus.aiunit.vision.SportEndCalibrationSelection;
import com.oplus.aiunit.vision.SportEndSyncNavigationDecision;
import com.oplus.aiunit.vision.SportEndSyncResult;
import com.oplus.aiunit.vision.WatchRealtimeActionRequest;
import com.oplus.aiunit.vision.WatchRealtimeActionResolution;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o8k;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.ox6;
import com.oplus.aiunit.vision.pjk;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qjk;
import com.oplus.aiunit.vision.qmd;
import com.oplus.aiunit.vision.r1p;
import com.oplus.aiunit.vision.r8k;
import com.oplus.aiunit.vision.tjk;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u8k;
import com.oplus.aiunit.vision.w1k;
import com.oplus.aiunit.vision.zde;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sport_cast/SportRealTimeActivity")
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0004½\u0001Á\u0001\b\u0007\u0018\u0000 Ç\u00012\u00020\u0001:\u0002È\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010'\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020 2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\bJ'\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0003J\u0015\u00100\u001a\u0004\u0018\u00010\u001d*\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\bJ\u0017\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\bJ\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0003J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u0010\bJ\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010\bJ\u0017\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010\bJ\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020 2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010\bJ\u0017\u0010C\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u0004\u0018\u00010\u001d*\u00020\u0004H\u0002¢\u0006\u0004\bE\u00101J\u000f\u0010F\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010\u0003J\u000f\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010\u0003J\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003J\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010\rJ\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010\u0003J\u0017\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020 H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010\u0003J\u000f\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010\u0003J\u0017\u0010W\u001a\u00020\u00062\u0006\u0010K\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ\u0019\u0010[\u001a\u00020\u00062\b\u0010Z\u001a\u0004\u0018\u00010YH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b]\u0010\u0003J\u000f\u0010^\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010\u0003J\u000f\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\b_\u0010\u0003J\u000f\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\u0003J\u000f\u0010a\u001a\u00020\u0006H\u0002¢\u0006\u0004\ba\u0010\u0003J\u000f\u0010b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bb\u0010\u0003J\u000f\u0010c\u001a\u00020\tH\u0002¢\u0006\u0004\bc\u0010\rJ\u000f\u0010d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010\u0003J!\u0010e\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\tH\u0016¢\u0006\u0004\bg\u0010\rJ\u000f\u0010h\u001a\u00020\tH\u0016¢\u0006\u0004\bh\u0010\rJ\u000f\u0010i\u001a\u00020\tH\u0016¢\u0006\u0004\bi\u0010\rJ\u000f\u0010j\u001a\u00020\tH\u0014¢\u0006\u0004\bj\u0010\rJ\u0019\u0010l\u001a\u00020\u00062\b\u0010k\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\bn\u0010\bJ\u000f\u0010o\u001a\u00020\u0006H\u0014¢\u0006\u0004\bo\u0010\u0003J\u000f\u0010p\u001a\u00020\u0006H\u0014¢\u0006\u0004\bp\u0010\u0003J\u000f\u0010q\u001a\u00020\u0006H\u0014¢\u0006\u0004\bq\u0010\u0003J\u0017\u0010s\u001a\u00020\u00062\u0006\u0010r\u001a\u00020\tH\u0016¢\u0006\u0004\bs\u0010DJ\u000f\u0010t\u001a\u00020\u0006H\u0014¢\u0006\u0004\bt\u0010\u0003R\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010~\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0093\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R!\u0010\u0096\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0090\u0001\u001a\u0006\b\u0095\u0001\u0010\u0092\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R \u0010\u009e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001f\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u009d\u0001R!\u0010¦\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0090\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010©\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R\u0019\u0010®\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0019\u0010°\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u00ad\u0001R\u0019\u0010²\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u00ad\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¸\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u00ad\u0001R\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010À\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0016\u0010Æ\u0001\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\r¨\u0006Ë\u0001²\u0006\u000e\u0010Ê\u0001\u001a\u00030É\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportRealTimeActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "gc", "(Landroid/content/Intent;)V", "", "Rc", "(Landroid/content/Intent;)Z", "Qc", "()Z", "kb", "Pc", "pc", "Cc", "tb", "Bc", "jc", "Lcom/heytap/sports/realtimeui/RealtimeAction;", Constants.EXTRA_INTENT_ACTION, "nc", "(Lcom/heytap/sports/realtimeui/RealtimeAction;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "kc", "(Lcom/oplus/aiunit/vision/o3p;)V", "", "Ab", "()Ljava/lang/Long;", "", "Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;", "stage", "Landroid/os/Bundle;", "extras", "Lkotlin/Function0;", "onRejected", "qc", "(Ljava/lang/String;Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;Landroid/os/Bundle;Lkotlin/jvm/functions/Function0;)V", "Zb", zzfjs.zzad, "success", "oc", "(JLcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;Z)V", "ub", "Nc", "hc", "(Landroid/content/Intent;)Ljava/lang/Long;", "lb", "ac", "bc", "Yb", "Xb", "Wb", "Lcom/oplus/aiunit/vision/nx6;", "rejection", "yc", "(Lcom/oplus/aiunit/vision/nx6;)V", "zb", "(Lcom/oplus/aiunit/vision/nx6;)Ljava/lang/String;", "Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "decision", "lc", "(Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;)V", "Vb", "pb", "(Z)V", "yb", "ic", "Kb", "Ic", "cc", "Lcom/oplus/aiunit/vision/w8k;", "result", "qb", "(Lcom/oplus/aiunit/vision/w8k;)V", "Hb", "Bb", "Jc", "clientDataId", "Ib", "(Ljava/lang/String;)V", "Jb", "E8", "Lcom/oplus/aiunit/vision/j8k;", "mb", "(Lcom/oplus/aiunit/vision/j8k;)V", "Lcom/oplus/aiunit/vision/s8k;", "selection", "vc", "(Lcom/oplus/aiunit/vision/s8k;)V", "dc", "Dc", "Fc", "ec", "Kc", "Mc", "xc", "Cb", "tc", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "isFullScreen", "allowViewSizeControl", "isNavigationBarColorTransparent", "canBeHorizontal", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onStart", "onStop", com.platform.account.webview.constant.Constants.JS_ACTION_ON_RESUME, "hasFocus", "onWindowFocusChanged", "onDestroy", "Lcom/heytap/sports/cast/model/SportCastViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/cast/model/SportCastViewModel;", "viewModel", "Landroidx/appcompat/app/AlertDialog;", "j", "Landroidx/appcompat/app/AlertDialog;", "loadingDialog", "k", "endRejectionDialog", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/nx6;", "activeEndRejection", "Lcom/oplus/aiunit/vision/u8k;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/u8k;", "endConfirmationCoordinator", "Lcom/heytap/sports/cast/realtime/b;", "n", "Lcom/heytap/sports/cast/realtime/b;", "endSyncCoordinator", "Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator;", "o", "Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator;", "endCalibrationCoordinator", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "Fb", "()Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "syncTimeout", "q", "Db", "calibrationTimeout", "Lcom/oplus/aiunit/vision/r1p;", "r", "Lcom/oplus/aiunit/vision/r1p;", "realtimeActionTracker", "Landroidx/compose/runtime/MutableState;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/compose/runtime/MutableState;", "realtimePendingAction", "", "t", "notificationPermissionRefreshToken", "Lcom/oplus/aiunit/vision/o8k;", "u", "Eb", "()Lcom/oplus/aiunit/vision/o8k;", "endCalibrationDialog", "v", "Ljava/lang/String;", "currentEntryMode", "w", "endReadyRecordId", "x", "Z", "waitingEntryMode", "y", "skipLaunchConsentAck", "z", "sportResInvalid", "Lcom/heytap/sports/cast/realtime/e;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/sports/cast/realtime/e;", "lastFinalEndCalibrationResult", "B", "pendingOverlayPermissionShow", "Ljava/lang/Runnable;", "C", "Ljava/lang/Runnable;", "overlayFocusWaitTimeout", "com/heytap/sports/cast/realtime/SportRealTimeActivity$sportActionReceiver$1", "D", "Lcom/heytap/sports/cast/realtime/SportRealTimeActivity$sportActionReceiver$1;", "sportActionReceiver", "com/heytap/sports/cast/realtime/SportRealTimeActivity$recordRefreshReceiver$1", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/sports/cast/realtime/SportRealTimeActivity$recordRefreshReceiver$1;", "recordRefreshReceiver", "Gb", "waitingForSync", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/x1k;", "sharedState", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRealTimeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRealTimeActivity.kt\ncom/heytap/sports/cast/realtime/SportRealTimeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1093:1\n1#2:1094\n1869#3,2:1095\n1869#3,2:1097\n1761#3,3:1149\n81#4:1099\n77#5:1100\n1225#6,6:1101\n1225#6,6:1107\n1225#6,6:1113\n1225#6,6:1119\n1225#6,6:1125\n1225#6,6:1131\n1225#6,6:1137\n1225#6,6:1143\n*S KotlinDebug\n*F\n+ 1 SportRealTimeActivity.kt\ncom/heytap/sports/cast/realtime/SportRealTimeActivity\n*L\n841#1:1095,2\n916#1:1097,2\n799#1:1149,3\n276#1:1099\n275#1:1100\n292#1:1101,6\n303#1:1107,6\n311#1:1113,6\n314#1:1119,6\n319#1:1125,6\n324#1:1131,6\n329#1:1137,6\n334#1:1143,6\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRealTimeActivity extends BaseActivity {
    public static final int G = 8;
    public static long H;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public SportFinalEndCalibrationResult lastFinalEndCalibrationResult;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean pendingOverlayPermissionShow;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public AlertDialog loadingDialog;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public AlertDialog endRejectionDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public EndRejection activeEndRejection;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String endReadyRecordId;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean waitingEntryMode;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean skipLaunchConsentAck;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean sportResInvalid;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SportCastViewModel viewModel = new SportCastViewModel();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final u8k endConfirmationCoordinator = new u8k();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.sports.cast.realtime.b endSyncCoordinator = new com.heytap.sports.cast.realtime.b(10000);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final SportDistanceCalibrationEndCoordinator endCalibrationCoordinator = new SportDistanceCalibrationEndCoordinator(60000);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy syncTimeout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gik
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRealTimeActivity.Oc(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy calibrationTimeout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oik
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRealTimeActivity.sb(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final r1p realtimeActionTracker = new r1p();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<RealtimeAction> realtimePendingAction = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> notificationPermissionRefreshToken = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy endCalibrationDialog = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pik
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRealTimeActivity.vb(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String currentEntryMode = "running";

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Runnable overlayFocusWaitTimeout = new Runnable() { // from class: com.oplus.aiunit.vision.qik
        @Override // java.lang.Runnable
        public final void run() {
            SportRealTimeActivity.fc(this.i);
        }
    };

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final SportRealTimeActivity$sportActionReceiver$1 sportActionReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.realtime.SportRealTimeActivity$sportActionReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctx, Intent intent) {
            f fVarA = g.a(intent != null ? intent.getAction() : null);
            if (Intrinsics.areEqual(fVarA, f.a.a)) {
                this.a.ec();
                return;
            }
            if (fVarA != null) {
                throw new NoWhenBranchMatchedException();
            }
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -1837845254:
                        if (action.equals("com.heytap.sports.ACTION_REALTIME_CONTROL_RESOLVED")) {
                            this.a.Zb(intent);
                            return;
                        }
                        return;
                    case -1447775993:
                        if (action.equals("com.heytap.sports.ACTION_RECORD_SYNC_FAILED")) {
                            this.a.bc();
                            return;
                        }
                        return;
                    case -364824621:
                        if (action.equals("com.heytap.sports.ACTION_FINAL_END_CALIBRATION_RESULT")) {
                            this.a.Xb(intent);
                            return;
                        }
                        return;
                    case 92131919:
                        if (action.equals("com.heytap.sports.ACTION_END_CONFIRM_RESOLVED")) {
                            this.a.Vb(intent);
                            return;
                        }
                        return;
                    case 487368873:
                        if (action.equals("com.heytap.sports.ACTION_RECORD_READY")) {
                            this.a.ac(intent);
                            return;
                        }
                        return;
                    case 614169315:
                        if (action.equals("com.heytap.sports.ACTION_SPORT_RES_INVALID_SHOW")) {
                            this.a.dc();
                            return;
                        }
                        return;
                    case 858880910:
                        if (action.equals("com.heytap.sports.ACTION_ENTER_END_WAITING")) {
                            if (this.a.sportResInvalid) {
                                f2b.o("SportRealTimeActivity", "ACTION_ENTER_END_WAITING ignored while sportResInvalid");
                                return;
                            }
                            SportRealTimeActivity sportRealTimeActivity = this.a;
                            sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.a());
                            this.a.ub();
                            this.a.waitingEntryMode = true;
                            this.a.Ic();
                            return;
                        }
                        return;
                    case 977165574:
                        if (action.equals("com.heytap.sports.ACTION_PRE_END_CALIBRATION_RESULT")) {
                            this.a.Yb(intent);
                            return;
                        }
                        return;
                    case 1039831062:
                        if (action.equals("com.heytap.sports.ACTION_END_REJECTED")) {
                            this.a.Wb(intent);
                            return;
                        }
                        return;
                    case 1180354140:
                        if (action.equals("com.heytap.sports.ACTION_SPORT_CONTROL_APPLIED")) {
                            this.a.lb(intent);
                            return;
                        }
                        return;
                    case 1203160418:
                        if (action.equals("com.heytap.sports.ACTION_WATCH_PRE_STOP")) {
                            WatchSportDisplayData data = w1k.a.f().getValue().getData();
                            boolean zD = this.a.endCalibrationCoordinator.d();
                            SportDistanceCalibrationEndResult sportDistanceCalibrationEndResultM = this.a.endCalibrationCoordinator.m(r8k.a.g(data));
                            f2b.o("SportRealTimeActivity", "ACTION_WATCH_PRE_STOP: sportMode=" + data.getSportMode() + ", hadPendingCalibration=" + zD + ", effects=" + sportDistanceCalibrationEndResultM.a().size());
                            this.a.mb(sportDistanceCalibrationEndResultM);
                            return;
                        }
                        return;
                    case 1530527414:
                        if (action.equals("com.heytap.sports.ACTION_FINISH_REAL_TIME") && !this.a.sportResInvalid) {
                            this.a.Cb();
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    };

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final SportRealTimeActivity$recordRefreshReceiver$1 recordRefreshReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.realtime.SportRealTimeActivity$recordRefreshReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctx, Intent intent) {
            if (Intrinsics.areEqual("com.heytap.health.action_data_refresh", intent != null ? intent.getAction() : null) && intent.getIntExtra("refresh_type", 0) == 22 && this.a.Gb()) {
                f2b.o("SportRealTimeActivity", "received TODAY_RECORD_REFRESH while waiting");
                this.a.cc();
            }
        }
    };

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[RealtimeAction.values().length];
            try {
                iArr[RealtimeAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimeAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EndConfirmDecision.values().length];
            try {
                iArr2[EndConfirmDecision.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EndConfirmDecision.END_WITHOUT_SAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SportRealtimeTaskExit.values().length];
            try {
                iArr3[SportRealtimeTaskExit.RemoveFromRecents.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[SportRealtimeTaskExit.FinishOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/cast/realtime/SportRealTimeActivity$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            f2b.o("SportRealTimeActivity", "overlay permission granted, switching to float window");
            SportRealTimeActivity.uc(SportRealTimeActivity.this, "com.heytap.sports.ACTION_SWITCH_TO_FLOAT", null, 2, null);
            SportRealTimeActivity.this.moveTaskToBack(true);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            f2b.o("SportRealTimeActivity", "permissionDialog no permission");
        }
    }

    public static final void Ac(SportRealTimeActivity sportRealTimeActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        sportRealTimeActivity.endRejectionDialog = null;
        sportRealTimeActivity.lc(EndConfirmDecision.END_WITHOUT_SAVE);
    }

    private final void E8() {
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.loadingDialog = null;
    }

    public static final void Ec(SportRealTimeActivity sportRealTimeActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        f2b.o("SportRealTimeActivity", "sport res invalid confirmed, dismissing sport UI and finishing");
        uc(sportRealTimeActivity, "com.heytap.sports.ACTION_SPORT_RES_INVALID", null, 2, null);
        sportRealTimeActivity.Cb();
    }

    public static final void Gc(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void Hc(SportRealTimeActivity sportRealTimeActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        pqc.a().a("moduleid", 5).b();
        uc(sportRealTimeActivity, "com.heytap.sports.ACTION_STOP_LOCAL_DISPLAY", null, 2, null);
        sportRealTimeActivity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit Lb(SportRealTimeActivity sportRealTimeActivity, TrackMetadataStat trackMetadataStat) {
        String clientDataId = trackMetadataStat != null ? trackMetadataStat.getClientDataId() : null;
        SportEndSyncResult w8kVarE = sportRealTimeActivity.endSyncCoordinator.e(clientDataId);
        List<com.heytap.sports.cast.realtime.c> listA = w8kVarE.a();
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                if (((com.heytap.sports.cast.realtime.c) it.next()) instanceof c.NavigateToRecordDetails) {
                    f2b.o("SportRealTimeActivity", "query success, navigating to record details: " + clientDataId);
                    break;
                }
            }
            if (w8kVarE.a().contains(c.d.a)) {
                f2b.o("SportRealTimeActivity", "query returned no record, navigating to sport tab");
            }
        } else if (w8kVarE.a().contains(c.d.a)) {
        }
        sportRealTimeActivity.qb(w8kVarE);
        return Unit.INSTANCE;
    }

    public static final void Lc(SportRealTimeActivity sportRealTimeActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        sportRealTimeActivity.finish();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Mb(final SportRealTimeActivity sportRealTimeActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-729349583, i, -1, "com.heytap.sports.cast.realtime.SportRealTimeActivity.onCreate.<anonymous> (SportRealTimeActivity.kt:274)");
            }
            Configuration configuration = (Configuration) composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            State stateCollectAsState = SnapshotStateKt.collectAsState(w1k.a.f(), null, composer, 0, 1);
            final WatchSportDisplayData data = Tb(stateCollectAsState).getData();
            SportRealtimeUiState sportRealtimeUiStateA = SportRealtimeUiState.INSTANCE.a(data, (48 & 2) != 0 ? CollectionsKt.emptyList() : Tb(stateCollectAsState).h(), (48 & 4) != 0 ? 0 : Tb(stateCollectAsState).getStartCountdownToken(), (48 & 8) != 0 ? 0 : Tb(stateCollectAsState).getTrackCameraFitToken(), (48 & 16) != 0 ? false : false, (48 & 32) == 0 ? false : false, (48 & 64) != 0 ? SportRealtimeLayoutProfile.PHONE : tjk.c(configuration.smallestScreenWidthDp, configuration.screenWidthDp, configuration.screenHeightDp));
            Boolean boolValueOf = Boolean.valueOf(data.getIsPaused());
            Boolean boolValueOf2 = Boolean.valueOf(data.getIsWatchConnected());
            boolean zChangedInstance = composer.changedInstance(data) | composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SportRealTimeActivity$onCreate$1$1$1(data, sportRealTimeActivity, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) objRememberedValue, composer, 0);
            RealtimeAction value = sportRealTimeActivity.realtimePendingAction.getValue();
            int iIntValue = sportRealTimeActivity.notificationPermissionRefreshToken.getValue().intValue();
            Object objRememberedValue2 = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.xhk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRealTimeActivity.Ub(((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            boolean zChangedInstance2 = composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.yhk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Nb(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            boolean zChangedInstance3 = composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.zhk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Ob(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function0 function02 = (Function0) objRememberedValue4;
            boolean zChangedInstance4 = composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.aik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Pb(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function0 function03 = (Function0) objRememberedValue5;
            boolean zChangedInstance5 = composer.changedInstance(sportRealTimeActivity) | composer.changedInstance(data);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.bik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Qb(this.i, data);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            Function0 function04 = (Function0) objRememberedValue6;
            boolean zChangedInstance6 = composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.cik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Rb(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            Function0 function05 = (Function0) objRememberedValue7;
            boolean zChangedInstance7 = composer.changedInstance(sportRealTimeActivity);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue8 == companion.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.oplus.aiunit.vision.dik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.Sb(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            pjk.r(sportRealtimeUiStateA, value, iIntValue, function1, function0, function02, function03, function04, function05, (Function0) objRememberedValue8, composer, ConfigPackage.FRAME_SIZE_4, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Nb(SportRealTimeActivity sportRealTimeActivity) {
        twc.d(sportRealTimeActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Ob(SportRealTimeActivity sportRealTimeActivity) {
        if (sportRealTimeActivity.waitingEntryMode) {
            return Unit.INSTANCE;
        }
        sportRealTimeActivity.nc(RealtimeAction.PAUSE);
        return Unit.INSTANCE;
    }

    public static final SportCastTimeoutJob Oc(SportRealTimeActivity sportRealTimeActivity) {
        return new SportCastTimeoutJob(LifecycleOwnerKt.getLifecycleScope(sportRealTimeActivity));
    }

    public static final Unit Pb(SportRealTimeActivity sportRealTimeActivity) {
        if (sportRealTimeActivity.waitingEntryMode) {
            return Unit.INSTANCE;
        }
        sportRealTimeActivity.nc(RealtimeAction.RESUME);
        return Unit.INSTANCE;
    }

    public static final Unit Qb(SportRealTimeActivity sportRealTimeActivity, WatchSportDisplayData watchSportDisplayData) {
        if (sportRealTimeActivity.waitingEntryMode) {
            return Unit.INSTANCE;
        }
        sportRealTimeActivity.kc(watchSportDisplayData);
        return Unit.INSTANCE;
    }

    public static final Unit Rb(SportRealTimeActivity sportRealTimeActivity) {
        if (sportRealTimeActivity.waitingEntryMode) {
            return Unit.INSTANCE;
        }
        sportRealTimeActivity.Mc();
        pqc.a().a("moduleid", 3).b();
        return Unit.INSTANCE;
    }

    public static final Unit Sb(SportRealTimeActivity sportRealTimeActivity) throws Resources.NotFoundException {
        if (sportRealTimeActivity.waitingEntryMode) {
            return Unit.INSTANCE;
        }
        sportRealTimeActivity.Fc();
        return Unit.INSTANCE;
    }

    public static final SportCastRealtimeUiState Tb(State<SportCastRealtimeUiState> state) {
        return state.getValue();
    }

    public static final Unit Ub(int i) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB == null) {
            f2b.c("SportRealTimeActivity", "ignore consumed countdown: manager unavailable, token=" + i);
        } else {
            sportNotifyManagerB.x1(i);
        }
        return Unit.INSTANCE;
    }

    public static final void fc(SportRealTimeActivity sportRealTimeActivity) {
        if (sportRealTimeActivity.pendingOverlayPermissionShow) {
            sportRealTimeActivity.pendingOverlayPermissionShow = false;
            if (sportRealTimeActivity.isFinishing() || sportRealTimeActivity.isDestroyed()) {
                return;
            }
            f2b.v("SportRealTimeActivity", "window focus wait timeout, show overlay permission anyway");
            sportRealTimeActivity.Bc();
        }
    }

    public static final Unit mc(SportRealTimeActivity sportRealTimeActivity) {
        sportRealTimeActivity.pb(false);
        return Unit.INSTANCE;
    }

    public static final Unit nb(SportRealTimeActivity sportRealTimeActivity) {
        sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.k());
        return Unit.INSTANCE;
    }

    public static final Unit ob(SportRealTimeActivity sportRealTimeActivity) {
        f2b.o("SportRealTimeActivity", "end calibration timeout after 60000ms");
        sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.e());
        return Unit.INSTANCE;
    }

    public static final Unit rb(SportRealTimeActivity sportRealTimeActivity) {
        SportEndSyncResult w8kVarH = sportRealTimeActivity.endSyncCoordinator.h();
        if (w8kVarH.a().contains(c.d.a) && sportRealTimeActivity.Hb()) {
            f2b.o("SportRealTimeActivity", "sync timeout after 10000ms, navigating to sport tab");
        }
        sportRealTimeActivity.qb(w8kVarH);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void rc(SportRealTimeActivity sportRealTimeActivity, String str, WatchRealtimeActionStage watchRealtimeActionStage, Bundle bundle, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = new Bundle();
        }
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.oplus.aiunit.vision.eik
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportRealTimeActivity.sc();
                }
            };
        }
        sportRealTimeActivity.qc(str, watchRealtimeActionStage, bundle, function0);
    }

    public static final SportCastTimeoutJob sb(SportRealTimeActivity sportRealTimeActivity) {
        return new SportCastTimeoutJob(LifecycleOwnerKt.getLifecycleScope(sportRealTimeActivity));
    }

    public static final Unit sc() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean uc(SportRealTimeActivity sportRealTimeActivity, String str, Bundle EMPTY, int i, Object obj) {
        if ((i & 2) != 0) {
            EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        return sportRealTimeActivity.tc(str, EMPTY);
    }

    public static final o8k vb(final SportRealTimeActivity sportRealTimeActivity) {
        return new o8k(sportRealTimeActivity, new Function1() { // from class: com.oplus.aiunit.vision.vik
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRealTimeActivity.wb(this.i, (SportEndCalibrationSelection) obj);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.whk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportRealTimeActivity.xb(this.i);
            }
        });
    }

    public static final Unit wb(SportRealTimeActivity sportRealTimeActivity, SportEndCalibrationSelection selection) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.f(selection));
        return Unit.INSTANCE;
    }

    public static final Unit wc(SportRealTimeActivity sportRealTimeActivity) {
        sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.i());
        return Unit.INSTANCE;
    }

    public static final Unit xb(SportRealTimeActivity sportRealTimeActivity) {
        sportRealTimeActivity.mb(sportRealTimeActivity.endCalibrationCoordinator.f(null));
        return Unit.INSTANCE;
    }

    public static final void zc(SportRealTimeActivity sportRealTimeActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        sportRealTimeActivity.endRejectionDialog = null;
        sportRealTimeActivity.lc(EndConfirmDecision.CONTINUE);
    }

    public final Long Ab() {
        Long lE = this.realtimeActionTracker.e();
        if (lE != null) {
            return Long.valueOf(lE.longValue());
        }
        WatchRealtimeActionRequest watchRealtimeActionRequestA = this.realtimeActionTracker.a(RealtimeAction.REQUEST_END);
        if (watchRealtimeActionRequestA == null) {
            return null;
        }
        Nc();
        return Long.valueOf(watchRealtimeActionRequestA.getToken());
    }

    public final void Bb() {
        if (Gb()) {
            AlertDialog alertDialog = this.loadingDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                f2b.o("SportRealTimeActivity", "ensureSyncLoadingVisibleIfWaiting: restore loading dialog");
                Jc();
            }
        }
    }

    public final void Bc() {
        f2b.o("SportRealTimeActivity", "permissionDialog show via PermissionRequestDialog");
        new zde.d(this, 5).o(new String[]{"android.permission.SYSTEM_ALERT_WINDOW"}).n(new c()).t();
    }

    public final void Cb() {
        int i = b.$EnumSwitchMapping$2[qjk.a(isTaskRoot()).ordinal()];
        if (i == 1) {
            f2b.o("SportRealTimeActivity", "finishAndRemoveTask");
            finishAndRemoveTask();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            finish();
        }
    }

    public final void Cc() {
        tb();
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (hasWindowFocus()) {
            Bc();
        } else {
            this.pendingOverlayPermissionShow = true;
            getWindow().getDecorView().postDelayed(this.overlayFocusWaitTimeout, 800L);
        }
    }

    public final SportCastTimeoutJob Db() {
        return (SportCastTimeoutJob) this.calibrationTimeout.getValue();
    }

    public final void Dc() {
        new HealthAlertDialogBuilder(this).setTitle(R$string.sport_cast_watch_result_invalid_message).setPositiveButton(R$string.sport_cast_watch_result_invalid_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.iik
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.Ec(this.i, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    public final o8k Eb() {
        return (o8k) this.endCalibrationDialog.getValue();
    }

    public final SportCastTimeoutJob Fb() {
        return (SportCastTimeoutJob) this.syncTimeout.getValue();
    }

    public final void Fc() throws Resources.NotFoundException {
        new HealthAlertDialogBuilder(this).setTitle(R$string.sport_cast_stop_receiving_realtime_data).setMessage(R$string.sport_cast_stop_receiving_realtime_data_message).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jik
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.Gc(dialogInterface, i);
            }
        }).setPositiveButton(R$string.sport_cast_stop_receiving_realtime_data_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.kik
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.Hc(this.i, dialogInterface, i);
            }
        }).show();
    }

    public final boolean Gb() {
        return this.endSyncCoordinator.getWaitingForSync();
    }

    public final boolean Hb() {
        return getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED);
    }

    public final void Ib(String clientDataId) {
        qmd.c().a(Uri.parse("healthap://app/path=165?EXTRA_KEY_RECORD_SPORT=" + clientDataId), null);
        Cb();
    }

    public final void Ic() {
        SportEndSyncResult w8kVarC = this.endSyncCoordinator.c();
        qb(w8kVarC);
        if (w8kVarC.a().contains(c.h.a)) {
            f2b.o("SportRealTimeActivity", "showSyncLoadingAndWait: waiting entered, interactive=" + Hb() + ", timeout=10000ms");
        }
    }

    public final void Jb() {
        qmd.c().a(Uri.parse("healthap://app/path=100?tab=2"), null);
        Cb();
    }

    public final void Jc() {
        E8();
        af2 af2Var = af2.a;
        String string = getString(R$string.sport_cast_watch_syncing_record);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.loadingDialog = af2Var.c(this, string);
    }

    public final void Kb() {
        this.viewModel.p().observe(this, new h.a(new Function1() { // from class: com.oplus.aiunit.vision.hik
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRealTimeActivity.Lb(this.i, (TrackMetadataStat) obj);
            }
        }));
    }

    public final void Kc() {
        new HealthAlertDialogBuilder(this).setTitle(R$string.sport_cast_watch_disconnected_exit_message).setPositiveButton(R$string.sport_cast_exit, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vhk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.Lc(this.i, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    public final void Mc() {
        f2b.o("SportRealTimeActivity", "switchToFloatWindowKeepingPage");
        Bc();
    }

    public final void Nc() {
        this.realtimePendingAction.setValue(this.realtimeActionTracker.d());
    }

    public final void Pc(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("extra_source")) == null || !Intrinsics.areEqual(stringExtra, "notification")) {
            return;
        }
        intent.removeExtra("extra_source");
        if (intent.getBooleanExtra("extra_switch_to_float", false)) {
            return;
        }
        f2b.o("SportRealTimeActivity", "trackNotificationClick: content_click from notification");
        pqc.a().a("pageid", "cast.SportNotificationHelper").a("moduleid", 2).a("element", 1).b();
    }

    public final boolean Qc() {
        if (!Intrinsics.areEqual(this.currentEntryMode, "end_record_ready")) {
            return false;
        }
        String str = this.endReadyRecordId;
        f2b.o("SportRealTimeActivity", "entry mode is END_RECORD_READY, navigate/dismiss: recordId=" + str);
        uc(this, "com.heytap.sports.ACTION_RECORD_READY_CLICKED", null, 2, null);
        if (str == null || str.length() == 0) {
            f2b.v("SportRealTimeActivity", "END_RECORD_READY without recordId, dismiss notification only");
            return true;
        }
        Ib(str);
        return true;
    }

    public final boolean Rc(Intent intent) {
        if (!Intrinsics.areEqual(this.currentEntryMode, "watch_disconnect_timeout_exit")) {
            return false;
        }
        if (intent != null) {
            intent.removeExtra("extra_entry_mode");
        }
        ec();
        return true;
    }

    public final void Vb(Intent intent) {
        Long lYb = yb(intent);
        if (lYb != null) {
            long jLongValue = lYb.longValue();
            if (this.endConfirmationCoordinator.e(jLongValue)) {
                pb(intent.getBooleanExtra("extra_end_confirm_success", false));
                return;
            }
            f2b.o("SportRealTimeActivity", "stale end confirmation result ignored: sessionId=" + jLongValue);
        }
    }

    public final void Wb(Intent intent) {
        Long lYb;
        EndRejection nx6Var;
        EndRejection nx6VarE;
        EndRejection nx6VarD = ox6.d(intent);
        if (nx6VarD == null || (lYb = yb(intent)) == null) {
            return;
        }
        long jLongValue = lYb.longValue();
        if (this.endConfirmationCoordinator.g(jLongValue)) {
            this.activeEndRejection = nx6VarD;
            ub();
            mb(this.endCalibrationCoordinator.l());
            yc(nx6VarD);
            return;
        }
        if (this.endConfirmationCoordinator.e(jLongValue) && (nx6Var = this.activeEndRejection) != null && (nx6VarE = ox6.e(nx6Var, nx6VarD)) != nx6Var) {
            this.activeEndRejection = nx6VarE;
            AlertDialog alertDialog = this.endRejectionDialog;
            if (alertDialog != null) {
                alertDialog.setMessage(zb(nx6VarE));
            }
        }
        f2b.o("SportRealTimeActivity", "duplicate end rejection ignored: state=" + this.endConfirmationCoordinator.getState());
    }

    public final void Xb(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("extra_final_end_success", false);
        Long lHc = hc(intent);
        if (lHc != null) {
            oc(lHc.longValue(), WatchRealtimeActionStage.FINAL_END, booleanExtra);
        }
        SportFinalEndCalibrationResult sportFinalEndCalibrationResultA = SportFinalEndCalibrationResult.INSTANCE.a(booleanExtra, intent.hasExtra("extra_end_reason_code") ? Integer.valueOf(intent.getIntExtra("extra_end_reason_code", 0)) : null);
        this.lastFinalEndCalibrationResult = sportFinalEndCalibrationResultA;
        f2b.o("SportRealTimeActivity", "ACTION_FINAL_END_CALIBRATION_RESULT: success=" + sportFinalEndCalibrationResultA.getSuccess() + ", reasonCode=" + sportFinalEndCalibrationResultA.getReasonCode() + ", reason=" + sportFinalEndCalibrationResultA.getReason());
        mb(booleanExtra ? this.endCalibrationCoordinator.h() : this.endCalibrationCoordinator.i());
    }

    public final void Yb(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("extra_pre_end_success", false);
        Long lHc = hc(intent);
        if (lHc != null) {
            oc(lHc.longValue(), WatchRealtimeActionStage.PRE_END, booleanExtra);
        }
        f2b.o("SportRealTimeActivity", "ACTION_PRE_END_CALIBRATION_RESULT: success=" + booleanExtra);
        mb(booleanExtra ? this.endCalibrationCoordinator.j() : this.endCalibrationCoordinator.k());
    }

    public final void Zb(Intent intent) {
        Long lHc = hc(intent);
        if (lHc != null) {
            oc(lHc.longValue(), WatchRealtimeActionStage.CONTROL, intent.getBooleanExtra("extra_realtime_action_success", false));
        }
    }

    public final void ac(Intent intent) {
        String stringExtra = intent.getStringExtra("extra_record_id");
        if (stringExtra == null || stringExtra.length() == 0) {
            f2b.v("SportRealTimeActivity", "ACTION_RECORD_READY ignored: empty recordId");
            return;
        }
        f2b.o("SportRealTimeActivity", "ACTION_RECORD_READY: " + stringExtra);
        qb(this.endSyncCoordinator.e(stringExtra));
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    public final void bc() {
        f2b.o("SportRealTimeActivity", "ACTION_RECORD_SYNC_FAILED: fallback to sport tab");
        qb(this.endSyncCoordinator.h());
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public boolean canBeHorizontal() {
        return tjk.a(getResources().getConfiguration().smallestScreenWidthDp);
    }

    public final void cc() {
        SportEndSyncResult w8kVarF = this.endSyncCoordinator.f();
        if (w8kVarF.a().contains(c.e.a)) {
            f2b.o("SportRealTimeActivity", "onRecordSynced: querying latest record");
        }
        qb(w8kVarF);
    }

    public final void dc() {
        if (this.sportResInvalid) {
            return;
        }
        f2b.o("SportRealTimeActivity", "onSportResInvalid: result invalid, showing dialog");
        this.sportResInvalid = true;
        ub();
        mb(this.endCalibrationCoordinator.a());
        qb(this.endSyncCoordinator.a());
        Dc();
    }

    public final void ec() {
        f2b.o("SportRealTimeActivity", "onWatchDisconnectTimeoutExit: showing exit-only dialog");
        ub();
        qb(this.endSyncCoordinator.a());
        mb(this.endCalibrationCoordinator.a());
        Kc();
    }

    public final void gc(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("extra_entry_mode")) == null) {
            stringExtra = "running";
        }
        this.currentEntryMode = stringExtra;
        this.endReadyRecordId = intent != null ? intent.getStringExtra("extra_record_id") : null;
        this.waitingEntryMode = Intrinsics.areEqual(this.currentEntryMode, "end_waiting");
        boolean z = false;
        if (intent != null && intent.getBooleanExtra("extra_skip_launch_consent_ack", false)) {
            z = true;
        }
        this.skipLaunchConsentAck = z;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final Long hc(Intent intent) {
        if (intent.hasExtra("extra_realtime_action_token")) {
            return Long.valueOf(intent.getLongExtra("extra_realtime_action_token", 0L));
        }
        return null;
    }

    public final void ic() {
        orf.a(this, this.recordRefreshReceiver, new IntentFilter("com.heytap.health.action_data_refresh"), 4);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    public final void jc() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.ACTION_ENTER_END_WAITING");
        intentFilter.addAction("com.heytap.sports.ACTION_FINISH_REAL_TIME");
        intentFilter.addAction("com.heytap.sports.ACTION_SPORT_RES_INVALID_SHOW");
        intentFilter.addAction("com.heytap.sports.ACTION_RECORD_READY");
        intentFilter.addAction("com.heytap.sports.ACTION_RECORD_SYNC_FAILED");
        intentFilter.addAction("com.heytap.sports.ACTION_PRE_END_CALIBRATION_RESULT");
        intentFilter.addAction("com.heytap.sports.ACTION_WATCH_PRE_STOP");
        intentFilter.addAction("com.heytap.sports.ACTION_END_REJECTED");
        intentFilter.addAction("com.heytap.sports.ACTION_END_CONFIRM_RESOLVED");
        intentFilter.addAction("com.heytap.sports.ACTION_FINAL_END_CALIBRATION_RESULT");
        intentFilter.addAction("com.heytap.sports.ACTION_SPORT_CONTROL_APPLIED");
        intentFilter.addAction("com.heytap.sports.ACTION_REALTIME_CONTROL_RESOLVED");
        intentFilter.addAction("com.heytap.sports.ACTION_WATCH_DISCONNECT_TIMEOUT_EXIT");
        orf.a(this, this.sportActionReceiver, intentFilter, 4);
    }

    public final void kb() {
        SportNotifyManager sportNotifyManagerB;
        if (this.skipLaunchConsentAck) {
            f2b.o("SportRealTimeActivity", "skip launch consent ack: auto-launched realtime page");
        } else {
            if (!Intrinsics.areEqual(this.currentEntryMode, "running") || this.waitingEntryMode || this.sportResInvalid || (sportNotifyManagerB = SportSwitchManager.b.a.b()) == null) {
                return;
            }
            sportNotifyManagerB.D0();
        }
    }

    public final void kc(WatchSportDisplayData data) {
        WatchRealtimeActionRequest watchRealtimeActionRequestA = this.realtimeActionTracker.a(RealtimeAction.REQUEST_END);
        if (watchRealtimeActionRequestA == null) {
            return;
        }
        Nc();
        SportDistanceCalibrationEndResult j8kVarG = this.endCalibrationCoordinator.g(r8k.a.g(data));
        if (j8kVarG.a().isEmpty()) {
            this.realtimeActionTracker.b(watchRealtimeActionRequestA.getToken());
            Nc();
        } else {
            mb(j8kVarG);
            pqc.a().a("moduleid", 2).b();
        }
    }

    public final void lb(Intent intent) {
        if (this.waitingEntryMode) {
            f2b.c("SportRealTimeActivity", "ACTION_SPORT_CONTROL_APPLIED ignored: waitingEntryMode");
            return;
        }
        WatchSportDisplayData data = w1k.a.f().getValue().getData();
        boolean booleanExtra = intent.getBooleanExtra("extra_is_paused", data.getIsPaused());
        f2b.o("SportRealTimeActivity", "ACTION_SPORT_CONTROL_APPLIED: managerState=" + data.getIsPaused() + ", broadcastState=" + booleanExtra);
    }

    public final void lc(EndConfirmDecision decision) {
        Long lC;
        String str;
        if (this.endConfirmationCoordinator.a(decision) && (lC = this.endConfirmationCoordinator.getSessionId()) != null) {
            long jLongValue = lC.longValue();
            int i = b.$EnumSwitchMapping$1[decision.ordinal()];
            if (i == 1) {
                str = "com.heytap.sports.ACTION_CANCEL_END_CONFIRMATION";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "com.heytap.sports.ACTION_END_WITHOUT_SAVE";
            }
            WatchRealtimeActionStage watchRealtimeActionStage = WatchRealtimeActionStage.CONTROL;
            Bundle bundle = new Bundle();
            bundle.putLong("extra_session_id", jLongValue);
            Unit unit = Unit.INSTANCE;
            qc(str, watchRealtimeActionStage, bundle, new Function0() { // from class: com.oplus.aiunit.vision.nik
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportRealTimeActivity.mc(this.i);
                }
            });
        }
    }

    public final void mb(SportDistanceCalibrationEndResult result) {
        for (a aVar : result.a()) {
            if (aVar instanceof a.ShowCalibrationDialog) {
                Eb().e(((a.ShowCalibrationDialog) aVar).getSpec());
            } else if (Intrinsics.areEqual(aVar, a.e.a)) {
                rc(this, "com.heytap.sports.ACTION_PRE_END_CALIBRATION", WatchRealtimeActionStage.PRE_END, null, new Function0() { // from class: com.oplus.aiunit.vision.rik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.nb(this.i);
                    }
                }, 4, null);
            } else if (aVar instanceof a.ScheduleAutoEnd) {
                Db().c(((a.ScheduleAutoEnd) aVar).getDelayMs(), new Function0() { // from class: com.oplus.aiunit.vision.sik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.ob(this.i);
                    }
                });
            } else if (Intrinsics.areEqual(aVar, a.C0482a.a)) {
                Db().b();
            } else if (Intrinsics.areEqual(aVar, a.b.a)) {
                Eb().c();
            } else if (aVar instanceof a.SendEndWithCalibration) {
                vc(((a.SendEndWithCalibration) aVar).getSelection());
            } else {
                if (!Intrinsics.areEqual(aVar, a.f.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                rc(this, "com.heytap.sports.ACTION_STOP", WatchRealtimeActionStage.CONTROL, null, null, 12, null);
            }
        }
    }

    public final void nc(RealtimeAction action) {
        String str;
        WatchRealtimeActionRequest watchRealtimeActionRequestA = this.realtimeActionTracker.a(action);
        if (watchRealtimeActionRequestA == null) {
            return;
        }
        Nc();
        Bundle bundle = new Bundle();
        bundle.putLong("extra_realtime_action_token", watchRealtimeActionRequestA.getToken());
        int i = b.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            str = "PAUSE";
        } else {
            if (i != 2) {
                throw new IllegalStateException(("Unsupported pause/resume action: " + action).toString());
            }
            str = "RESUME";
        }
        bundle.putString("extra_ctrl_action", str);
        Unit unit = Unit.INSTANCE;
        if (tc("com.heytap.sports.ACTION_PAUSE_RESUME", bundle)) {
            pqc.a().a("moduleid", 1).b();
        } else {
            this.realtimeActionTracker.b(watchRealtimeActionRequestA.getToken());
            Nc();
        }
    }

    public final void oc(long token, WatchRealtimeActionStage stage, boolean success) {
        if (this.realtimeActionTracker.g(new WatchRealtimeActionResolution(token, stage, success))) {
            Nc();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        gc(getIntent());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!Intrinsics.areEqual(this.currentEntryMode, "end_record_ready")) {
            if (h.a(jElapsedRealtime - H, savedInstanceState != null)) {
                f2b.v("SportRealTimeActivity", "launch debounced, finish duplicate instance");
                finish();
                return;
            }
        }
        H = jElapsedRealtime;
        Pc(getIntent());
        if (Qc()) {
            Cb();
            return;
        }
        if (xc()) {
            f2b.o("SportRealTimeActivity", "closed invalid or no-record session, finish before content");
            Cb();
            return;
        }
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-729349583, true, new Function2() { // from class: com.oplus.aiunit.vision.tik
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportRealTimeActivity.Mb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        Kb();
        jc();
        ic();
        pc(getIntent());
        if (Rc(getIntent())) {
            f2b.o("SportRealTimeActivity", "onCreate: disconnect timeout entry mode, show exit dialog");
            return;
        }
        if (this.waitingEntryMode) {
            f2b.o("SportRealTimeActivity", "onCreate: waiting entry mode, show loading");
            Ic();
        }
        f2b.o("SportRealTimeActivity", "SportRealTimeActivity started, observing shared realtime state");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        tb();
        super.onDestroy();
        mb(this.endCalibrationCoordinator.a());
        ub();
        qb(this.endSyncCoordinator.a());
        Db().b();
        Fb().b();
        E8();
        AlertDialog alertDialog = this.endRejectionDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.endRejectionDialog = null;
        this.activeEndRejection = null;
        this.endConfirmationCoordinator.b();
        try {
            unregisterReceiver(this.sportActionReceiver);
        } catch (Exception unused) {
        }
        try {
            unregisterReceiver(this.recordRefreshReceiver);
        } catch (Exception unused2) {
        }
        f2b.o("SportRealTimeActivity", "onDestroy");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        gc(intent);
        if (Intrinsics.areEqual(this.currentEntryMode, "running")) {
            qb(this.endSyncCoordinator.g());
        }
        Pc(intent);
        if (Qc()) {
            Cb();
            return;
        }
        pc(intent);
        if (Rc(intent)) {
            f2b.o("SportRealTimeActivity", "onNewIntent: disconnect timeout entry mode, show exit dialog");
            return;
        }
        if (this.waitingEntryMode) {
            f2b.o("SportRealTimeActivity", "onNewIntent: waiting entry mode, show loading");
            Ic();
        }
        kb();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MutableState<Integer> mutableState = this.notificationPermissionRefreshToken;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + 1));
        Bb();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            SportNotifyManager.l3(sportNotifyManagerB, true, false, 2, null);
        }
        Bb();
        kb();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.k3(false, isChangingConfigurations());
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus && this.pendingOverlayPermissionShow) {
            tb();
            if (isFinishing() || isDestroyed()) {
                return;
            }
            Bc();
        }
    }

    public final void pb(boolean success) {
        boolean zF = this.endConfirmationCoordinator.f(success);
        AlertDialog alertDialog = this.endRejectionDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.endRejectionDialog = null;
        if (zF) {
            EndRejection nx6Var = this.activeEndRejection;
            if (nx6Var != null) {
                yc(nx6Var);
                return;
            }
            return;
        }
        if (success) {
            this.endConfirmationCoordinator.h();
            this.activeEndRejection = null;
        }
    }

    public final void pc(Intent intent) {
        boolean z = intent != null && intent.getBooleanExtra("extra_switch_to_float", false);
        boolean z2 = intent != null && intent.getBooleanExtra("extra_request_overlay_permission", false);
        if (z || z2) {
            if (intent != null) {
                intent.removeExtra("extra_switch_to_float");
            }
            if (intent != null) {
                intent.removeExtra("extra_request_overlay_permission");
            }
            Cc();
        }
    }

    public final void qb(SportEndSyncResult result) {
        SportEndSyncNavigationDecision sportEndSyncNavigationDecisionB = d.a.b(result.a(), Hb());
        if (sportEndSyncNavigationDecisionB.getFinishWithoutConsumingPanel()) {
            f2b.o("SportRealTimeActivity", "end sync auto-nav suppressed in background, finish without consuming panel");
        }
        for (com.heytap.sports.cast.realtime.c cVar : sportEndSyncNavigationDecisionB.a()) {
            if (Intrinsics.areEqual(cVar, c.h.a)) {
                Jc();
            } else if (Intrinsics.areEqual(cVar, c.b.a)) {
                E8();
            } else if (cVar instanceof c.ScheduleTimeout) {
                Fb().c(((c.ScheduleTimeout) cVar).getDelayMs(), new Function0() { // from class: com.oplus.aiunit.vision.uik
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRealTimeActivity.rb(this.i);
                    }
                });
            } else if (Intrinsics.areEqual(cVar, c.a.a)) {
                Fb().b();
            } else if (Intrinsics.areEqual(cVar, c.e.a)) {
                this.viewModel.o();
            } else if (Intrinsics.areEqual(cVar, c.g.a)) {
                uc(this, "com.heytap.sports.ACTION_RECORD_READY_CLICKED", null, 2, null);
            } else if (cVar instanceof c.NavigateToRecordDetails) {
                Ib(((c.NavigateToRecordDetails) cVar).getRecordId());
            } else {
                if (!Intrinsics.areEqual(cVar, c.d.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Jb();
            }
        }
        if (!sportEndSyncNavigationDecisionB.getFinishWithoutConsumingPanel() || isFinishing()) {
            return;
        }
        Cb();
    }

    public final void qc(String action, WatchRealtimeActionStage stage, Bundle extras, Function0<Unit> onRejected) {
        Long lAb = Ab();
        if (lAb != null) {
            long jLongValue = lAb.longValue();
            extras.putLong("extra_realtime_action_token", jLongValue);
            if (tc(action, extras)) {
                return;
            }
            oc(jLongValue, stage, false);
            onRejected.invoke();
        }
    }

    public final void tb() {
        this.pendingOverlayPermissionShow = false;
        getWindow().getDecorView().removeCallbacks(this.overlayFocusWaitTimeout);
    }

    public final boolean tc(String action, Bundle extras) {
        try {
            SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
            if (sportNotifyManagerB == null) {
                f2b.v("SportRealTimeActivity", "sendSportAction rejected: manager unavailable, action=" + action);
                return false;
            }
            sportNotifyManagerB.o2(action, extras);
            f2b.o("SportRealTimeActivity", "sendSportAction in transport: " + action);
            return true;
        } catch (Exception e) {
            f2b.v("SportRealTimeActivity", "sendSportAction failed: " + action + Consistents.SPLIT_DOS + e.getMessage());
            return false;
        }
    }

    public final void ub() {
        if (this.realtimeActionTracker.c()) {
            Nc();
        }
    }

    public final void vc(SportEndCalibrationSelection selection) {
        Bundle bundle = new Bundle();
        if (selection != null) {
            bundle.putString("extra_end_calibration_type", selection.getType().name());
            bundle.putInt("extra_end_calibration_value", selection.getValue());
        }
        qc("com.heytap.sports.ACTION_STOP_WITH_CALIBRATION", WatchRealtimeActionStage.FINAL_END, bundle, new Function0() { // from class: com.oplus.aiunit.vision.fik
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportRealTimeActivity.wc(this.i);
            }
        });
    }

    public final boolean xc() {
        SportCastControlState sportCastControlStateB1;
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB == null || (sportCastControlStateB1 = sportNotifyManagerB.B1()) == null) {
            return false;
        }
        return qjk.b(sportCastControlStateB1, this.currentEntryMode);
    }

    public final Long yb(Intent intent) {
        if (!intent.hasExtra("extra_session_id")) {
            return null;
        }
        Long lValueOf = Long.valueOf(intent.getLongExtra("extra_session_id", 0L));
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    public final void yc(EndRejection rejection) {
        AlertDialog alertDialog = this.endRejectionDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogCreate = new HealthAlertDialogBuilder(this).setTitle(R$string.sport_cast_end_rejected_title).setMessage(zb(rejection)).setNegativeButton(R$string.sport_cast_end_rejected_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lik
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.zc(this.i, dialogInterface, i);
            }
        }).setPositiveButton(R$string.sport_cast_end_rejected_end_anyway, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mik
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportRealTimeActivity.Ac(this.i, dialogInterface, i);
            }
        }).setCancelable(false).create();
        alertDialogCreate.show();
        this.endRejectionDialog = alertDialogCreate;
    }

    public final String zb(EndRejection rejection) {
        String strD = rejection.getEndTintMessage();
        String string = getString(R$string.sport_cast_end_rejected_generic_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return ox6.c(strD, string);
    }
}
