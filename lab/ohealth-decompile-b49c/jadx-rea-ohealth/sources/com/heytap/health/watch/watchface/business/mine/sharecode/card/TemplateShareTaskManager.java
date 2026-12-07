package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.LocalShareTask;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSession;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSessionStore;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateResp;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.oplus.aiunit.vision.ActiveShareTask;
import com.oplus.aiunit.vision.ShareTaskSnapshot;
import com.oplus.aiunit.vision.TemplateSharePreSignSession;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bei;
import com.oplus.aiunit.vision.fai;
import com.oplus.aiunit.vision.h0n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mei;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qom;
import com.oplus.aiunit.vision.s9i;
import com.oplus.aiunit.vision.yei;
import com.oplus.aiunit.vision.zai;
import com.oplus.aiunit.vision.zbi;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b6\u00107J!\u00108\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010\u0003J+\u0010B\u001a\u00020A2\u0006\u0010%\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020A2\u0006\u0010D\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bK\u0010\u0014J\u0017\u0010M\u001a\u0004\u0018\u00010\u00112\u0006\u0010L\u001a\u00020>¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u0004\u0018\u00010\u00112\u0006\u0010O\u001a\u00020>¢\u0006\u0004\bP\u0010NJ\u0015\u0010Q\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\bQ\u0010\u001aJ\r\u0010R\u001a\u00020\u0004¢\u0006\u0004\bR\u0010\u0003J\u0015\u0010S\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\bS\u0010\u001aJ\u001f\u0010T\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010.\u001a\u00020\u001e¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\bV\u0010\u001aJ\u0015\u0010X\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001e¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\bZ\u0010[J\u0015\u0010\\\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\\\u0010\u001aJ\u0015\u0010]\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b]\u0010\u001aJ\u0015\u0010^\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b^\u0010[J\r\u0010_\u001a\u00020\u0004¢\u0006\u0004\b_\u0010\u0003J\u001d\u0010a\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010`\u001a\u00020=¢\u0006\u0004\ba\u0010bJ\u001b\u0010d\u001a\u00020\u00042\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\"04¢\u0006\u0004\bd\u0010eJ\u001d\u0010g\u001a\u00020\u00042\u0006\u0010f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u0004\u0018\u0001052\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\bi\u0010jJ\u001b\u0010m\u001a\u00020\u00042\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00040k¢\u0006\u0004\bm\u0010nJ\u001b\u0010o\u001a\u00020\u00042\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00040k¢\u0006\u0004\bo\u0010nJ\r\u0010p\u001a\u00020\u0004¢\u0006\u0004\bp\u0010\u0003J\u0013\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001c04¢\u0006\u0004\bq\u00107J\u0015\u0010s\u001a\u00020\u00042\u0006\u0010r\u001a\u00020>¢\u0006\u0004\bs\u0010tR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020=0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020A0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010wR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020A0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010wR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020A0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010wR\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020A0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010wR\u0017\u0010\u0083\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0086\u0001\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R5\u0010\u008f\u0001\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u008b\u0001j\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011`\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R5\u0010\u0094\u0001\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0090\u0001j\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010 \u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R#\u0010§\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040k0¥\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010wR%\u0010¬\u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0005\u0012\u00030©\u00010¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0019\u0010²\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010´\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R\u0018\u0010µ\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010±\u0001R\u0018\u0010¶\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010±\u0001R\u001a\u0010¸\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010·\u0001R5\u0010º\u0001\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0090\u0001j\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u0093\u0001R(\u0010¾\u0001\u001a\u0014\u0012\u0004\u0012\u00020\n0»\u0001j\t\u0012\u0004\u0012\u00020\n`¼\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010½\u0001R#\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u000205040¿\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010À\u0001R(\u0010Æ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u000205040Â\u00018\u0006¢\u0006\u000f\n\u0005\b&\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001¨\u0006Ç\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;", "", "<init>", "()V", "", "o0", "q0", "L", "K", "", "", "shareIds", "I", "(Ljava/util/Collection;)V", "shareId", "G", "(J)J", "Lcom/oplus/aiunit/vision/zr;", "task", "h0", "(Lcom/oplus/aiunit/vision/zr;)V", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;", "resp", "b0", "(Lcom/oplus/aiunit/vision/zr;Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;)V", "v0", "(J)V", UserInfo.SEX_FEMALE, "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "local", "", "R", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;)Z", "j0", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "i0", "(J)Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "status", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JLcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "failure", "", StravaActivity.ERROR, "e0", "(Lcom/oplus/aiunit/vision/zr;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;Ljava/lang/Throwable;)V", StravaActivity.FORCE, "H", "(JZ)Z", "now", "Y", "(JJ)V", "", "Lcom/oplus/aiunit/vision/afi;", ExifInterface.LONGITUDE_EAST, "()Ljava/util/List;", "C", "(Lcom/oplus/aiunit/vision/zr;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;)Lcom/oplus/aiunit/vision/afi;", "D", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;)Lcom/oplus/aiunit/vision/afi;", "J", "", "", "code", "expireTimeMillis", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "u0", "(ILjava/lang/String;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "stage", "y", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "Landroid/content/Context;", "context", "P", "(Landroid/content/Context;)V", "n0", "hash", "N", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/zr;", "packageName", "u", "w0", "M", "d0", "k0", "(JZ)V", "c0", "visible", "s0", "(Z)V", "Q", "(J)Z", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "X", "S", "U", "targetStatus", "w", "(JI)V", "statuses", "z", "(Ljava/util/List;)V", "oldShareId", "f0", "(JLcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;)V", "t0", "(J)Lcom/oplus/aiunit/vision/afi;", "Lkotlin/Function0;", "listener", "v", "(Lkotlin/jvm/functions/Function0;)V", "r0", "x0", ExifInterface.GPS_DIRECTION_TRUE, "reason", "m0", "(Ljava/lang/String;)V", "", "b", "Ljava/util/Set;", "completedStatuses", "c", "failedStages", "d", "terminalStages", "e", "pollableStages", "f", "uploadingStages", "g", "Ljava/lang/Object;", "lock", CmcdData.STREAMING_FORMAT_HLS, "Landroid/content/Context;", "appContext", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore;", "localStore", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "j", "Ljava/util/LinkedHashMap;", "active", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "shareIdAliases", "Lcom/oplus/aiunit/vision/mei;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/mei;", "uploader", "Lcom/oplus/aiunit/vision/yei;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/yei;", "statusRepository", "Lcom/oplus/aiunit/vision/fai;", "n", "Lcom/oplus/aiunit/vision/fai;", "actionRepository", "Lkotlinx/coroutines/CoroutineScope;", "o", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", TtmlNode.TAG_P, "listeners", "", "Lkotlinx/coroutines/Job;", "q", "Ljava/util/Map;", "pollJobs", "r", "Ljava/lang/Long;", "detailShareId", CmcdData.STREAMING_FORMAT_SS, "Z", "hostVisible", "t", "appForeground", "appLifecycleRegistered", "networkCallbackRegistered", "Ljava/lang/String;", "ownerKey", "x", "lastReconcileAt", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "serverBackDialogShown", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_snapshots", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", UserInfo.SEX_OTHER, "()Lkotlinx/coroutines/flow/StateFlow;", "snapshots", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1092:1\n1#2:1093\n1869#3,2:1094\n1563#3:1096\n1634#3,3:1097\n774#3:1100\n865#3,2:1101\n1869#3,2:1103\n295#3,2:1105\n528#3,7:1107\n774#3:1114\n865#3,2:1115\n1563#3:1117\n1634#3,3:1118\n1869#3,2:1121\n1869#3,2:1123\n1869#3,2:1125\n774#3:1127\n865#3,2:1128\n1563#3:1130\n1634#3,3:1131\n1869#3,2:1134\n1563#3:1136\n1634#3,3:1137\n774#3:1140\n865#3,2:1141\n1563#3:1143\n1634#3,3:1144\n1869#3,2:1147\n1563#3:1149\n1634#3,3:1150\n1869#3,2:1153\n1869#3,2:1155\n1869#3,2:1157\n1869#3,2:1159\n1869#3,2:1161\n*S KotlinDebug\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager\n*L\n216#1:1094,2\n227#1:1096\n227#1:1097,3\n254#1:1100\n254#1:1101,2\n254#1:1103,2\n285#1:1105,2\n301#1:1107,7\n500#1:1114\n500#1:1115,2\n501#1:1117\n501#1:1118,3\n503#1:1121,2\n695#1:1123,2\n704#1:1125,2\n720#1:1127\n720#1:1128,2\n720#1:1130\n720#1:1131,3\n721#1:1134,2\n731#1:1136\n731#1:1137,3\n745#1:1140\n745#1:1141,2\n745#1:1143\n745#1:1144,3\n746#1:1147,2\n758#1:1149\n758#1:1150,3\n810#1:1153,2\n1001#1:1155,2\n1003#1:1157,2\n1006#1:1159,2\n1059#1:1161,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareTaskManager {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final StateFlow<List<ShareTaskSnapshot>> snapshots;
    public static final int B;

    @NotNull
    public static final TemplateShareTaskManager a = new TemplateShareTaskManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> completedStatuses = SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 4});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<ShareTaskStage> failedStages = SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.UPLOAD_FAILED, ShareTaskStage.CREATE_FAILED});

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<ShareTaskStage> terminalStages = SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.SHARING, ShareTaskStage.PAUSED, ShareTaskStage.OFFLINE, ShareTaskStage.EXPIRED, ShareTaskStage.AUDIT_REJECTED});

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Set<ShareTaskStage> pollableStages;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Set<ShareTaskStage> uploadingStages;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Object lock;

    /* renamed from: h, reason: from kotlin metadata */
    public static volatile Context appContext;

    /* renamed from: i, reason: from kotlin metadata */
    public static volatile LocalShareTaskStore localStore;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<Long, ActiveShareTask> active;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<Long, Long> shareIdAliases;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final mei uploader;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final yei statusRepository;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final fai actionRepository;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope scope;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Set<Function0<Unit>> listeners;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Map<Long, Job> pollJobs;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public static volatile Long detailShareId;

    /* renamed from: s, reason: from kotlin metadata */
    public static volatile boolean hostVisible;

    /* renamed from: t, reason: from kotlin metadata */
    public static volatile boolean appForeground;

    /* renamed from: u, reason: from kotlin metadata */
    public static volatile boolean appLifecycleRegistered;

    /* renamed from: v, reason: from kotlin metadata */
    public static volatile boolean networkCallbackRegistered;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public static volatile String ownerKey;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<Long, Long> lastReconcileAt;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final HashSet<Long> serverBackDialogShown;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<List<ShareTaskSnapshot>> _snapshots;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareTaskStage.values().length];
            try {
                iArr[ShareTaskStage.REVIEWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareTaskStage.SHARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ ActiveShareTask i;

        public b(ActiveShareTask activeShareTask) {
            this.i = activeShareTask;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareCreateResp resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            TemplateShareTaskManager.a.b0(this.i, resp);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ ActiveShareTask i;

        public c(ActiveShareTask activeShareTask) {
            this.i = activeShareTask;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TemplateShareTaskManager.a.e0(this.i, ShareTaskFailure.CREATE, it);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$d", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "", "onAvailable", "(Landroid/net/Network;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends ConnectivityManager.NetworkCallback {
        public d() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            if (TemplateShareTaskManager.hostVisible) {
                TemplateShareTaskManager.this.m0("network_reconnect");
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ ActiveShareTask i;

        public e(ActiveShareTask activeShareTask) {
            this.i = activeShareTask;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Unit it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TemplateShareTaskManager.a.h0(this.i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ ActiveShareTask i;

        public f(ActiveShareTask activeShareTask) {
            this.i = activeShareTask;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TemplateShareTaskManager.a.e0(this.i, ShareTaskFailure.UPLOAD, it);
        }
    }

    static {
        ShareTaskStage shareTaskStage = ShareTaskStage.CREATING;
        pollableStages = SetsKt.setOf((Object[]) new ShareTaskStage[]{shareTaskStage, ShareTaskStage.REVIEWING});
        uploadingStages = SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.PRESIGNED, ShareTaskStage.UPLOADING, shareTaskStage});
        lock = new Object();
        active = new LinkedHashMap<>();
        shareIdAliases = new HashMap<>();
        uploader = new mei();
        statusRepository = new yei();
        actionRepository = new fai();
        scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        listeners = new LinkedHashSet();
        pollJobs = new LinkedHashMap();
        lastReconcileAt = new HashMap<>();
        serverBackDialogShown = new HashSet<>();
        MutableStateFlow<List<ShareTaskSnapshot>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        _snapshots = MutableStateFlow;
        snapshots = MutableStateFlow;
        B = 8;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.heytap.health.watch.watchface.business.mine.sharecode.card.LocalShareTask] */
    public static final LocalShareTask B(Ref.BooleanRef booleanRef, ShareStatusResp shareStatusResp, long j, boolean z, Ref.ObjectRef objectRef, LocalShareTask old) {
        Intrinsics.checkNotNullParameter(old, "old");
        booleanRef.element = terminalStages.contains(a.u0(old.getShareStatus(), old.getShareCode(), old.getExpireTimeMillis())) && zbi.c(shareStatusResp.getShareStatus());
        String shareCode = shareStatusResp.getShareCode();
        if (shareCode == null) {
            shareCode = old.getShareCode();
        }
        String str = shareCode;
        int shareStatus = booleanRef.element ? old.getShareStatus() : shareStatusResp.getShareStatus();
        Long expireTimemillis = shareStatusResp.getExpireTimemillis();
        if (expireTimemillis == null) {
            expireTimemillis = old.getExpireTimeMillis();
        }
        Long l = expireTimemillis;
        String coverUrl = shareStatusResp.getCoverUrl();
        if (coverUrl == null) {
            coverUrl = old.getCoverUrl();
        }
        ?? Copy$default = LocalShareTask.copy$default(old, 0L, str, shareStatus, null, null, null, null, 0, 0L, j, l, coverUrl, null, 0L, 0L, z ? j : old.getViewedVersion(), false, null, 225785, null);
        objectRef.element = Copy$default;
        return Copy$default;
    }

    public static final LocalShareTask W(LocalShareTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LocalShareTask.copy$default(it, 0L, null, 0, null, null, null, null, 0, 0L, 0L, null, null, null, 0L, 0L, 0L, true, null, 196607, null);
    }

    public static /* synthetic */ void Z(TemplateShareTaskManager templateShareTaskManager, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = System.currentTimeMillis();
        }
        templateShareTaskManager.Y(j, j2);
    }

    public static final LocalShareTask a0(long j, LocalShareTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Long lValueOf = Long.valueOf(it.getUpdateTimemillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        return LocalShareTask.copy$default(it, 0L, null, 0, null, null, null, null, 0, 0L, 0L, null, null, null, 0L, 0L, lValueOf != null ? lValueOf.longValue() : j, false, null, 229375, null);
    }

    public static final LocalShareTask g0(LocalShareTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LocalShareTask.copy$default(it, 0L, null, 0, null, null, null, null, 0, 0L, 0L, null, null, null, 0L, 0L, it.getUpdateTimemillis(), false, null, 229375, null);
    }

    public static /* synthetic */ void l0(TemplateShareTaskManager templateShareTaskManager, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        templateShareTaskManager.k0(j, z);
    }

    public static final void p0() {
        Object objM4889constructorimpl;
        final TemplateShareTaskManager templateShareTaskManager = a;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager$registerAppLifecycle$register$1$1$1
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onCreate(LifecycleOwner lifecycleOwner) {
                    super.onCreate(lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onDestroy(LifecycleOwner lifecycleOwner) {
                    super.onDestroy(lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onPause(LifecycleOwner lifecycleOwner) {
                    super.onPause(lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onResume(LifecycleOwner lifecycleOwner) {
                    super.onResume(lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onStart(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    TemplateShareTaskManager.appForeground = true;
                    if (TemplateShareTaskManager.hostVisible || TemplateShareTaskManager.detailShareId != null) {
                        this.i.m0("app_foreground");
                    }
                    this.i.M();
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onStop(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    TemplateShareTaskManager.appForeground = false;
                }
            });
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateShareTaskManager", "register process lifecycle failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public static final LocalShareTask x(int i, long j, LocalShareTask old) {
        Intrinsics.checkNotNullParameter(old, "old");
        return LocalShareTask.copy$default(old, 0L, null, i, null, null, null, null, 0, 0L, j, null, null, null, 0L, 0L, i == 1 ? j : old.getViewedVersion(), false, null, 228859, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long shareId, final ShareStatusResp status) {
        ShareTaskStage shareTaskStageU0;
        boolean zContainsKey;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean zQ = Q(shareId);
        Long updateTimemillis = status.getUpdateTimemillis();
        if (updateTimemillis != null) {
            jCurrentTimeMillis = updateTimemillis.longValue();
        }
        final long j = jCurrentTimeMillis;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ShareTaskStage shareTaskStage = ShareTaskStage.PRESIGNED;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Object obj = lock;
        synchronized (obj) {
            try {
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                localShareTaskStore.i(shareId, new Function1() { // from class: com.oplus.aiunit.vision.e1n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TemplateShareTaskManager.B(booleanRef, status, j, zQ, objectRef, (LocalShareTask) obj2);
                    }
                });
                LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(shareId));
                if (objectRef.element == 0 && activeShareTask != null && terminalStages.contains(activeShareTask.getStage())) {
                    booleanRef.element = zbi.c(status.getShareStatus());
                }
                LocalShareTask localShareTask = (LocalShareTask) objectRef.element;
                shareTaskStageU0 = localShareTask != null ? a.u0(localShareTask.getShareStatus(), localShareTask.getShareCode(), localShareTask.getExpireTimeMillis()) : (!booleanRef.element || activeShareTask == null) ? a.u0(status.getShareStatus(), status.getShareCode(), status.getExpireTimemillis()) : activeShareTask.getStage();
                ActiveShareTask activeShareTask2 = linkedHashMap.get(Long.valueOf(shareId));
                if (activeShareTask2 != null) {
                    linkedHashMap.put(Long.valueOf(shareId), ActiveShareTask.b(activeShareTask2, 0L, null, shareTaskStageU0, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, activeShareTask2.getViewed() || (zQ && terminalStages.contains(shareTaskStageU0)), null, 46137339, null));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        J();
        if (shareTaskStageU0 != ShareTaskStage.REVIEWING) {
            if (pollableStages.contains(shareTaskStageU0)) {
                return;
            }
            F(shareId);
        } else {
            synchronized (obj) {
                zContainsKey = pollJobs.containsKey(Long.valueOf(shareId));
            }
            if (zContainsKey) {
                return;
            }
            v0(shareId);
        }
    }

    public final ShareTaskSnapshot C(ActiveShareTask task, LocalShareTask local) {
        String shareCode;
        String previewPath;
        String str;
        int i;
        String str2;
        String str3;
        Long l;
        long j;
        Long l2;
        boolean z;
        String str4;
        ShareTaskFailure shareTaskFailure;
        long shareId = task.getShareId();
        ShareTaskStage shareTaskStageY = y(task.getStage(), local != null ? local.getExpireTimeMillis() : null);
        if (local == null || (shareCode = local.getShareCode()) == null) {
            shareCode = task.getShareCode();
        }
        int shareStatus = local != null ? local.getShareStatus() : 5;
        if (local == null || (previewPath = local.getLocalPreviewPath()) == null) {
            previewPath = task.getPreviewPath();
        }
        String coverUrl = local != null ? local.getCoverUrl() : null;
        Long uploadStartedAt = task.getUploadStartedAt();
        long updateTimemillis = local != null ? local.getUpdateTimemillis() : task.getCreatedAt();
        Long expireTimeMillis = local != null ? local.getExpireTimeMillis() : null;
        boolean z2 = false;
        if (task.getViewed() || (local != null && local.getViewedVersion() >= local.getUpdateTimemillis())) {
            str = shareCode;
            i = shareStatus;
            str2 = previewPath;
            str3 = coverUrl;
            l = uploadStartedAt;
            j = updateTimemillis;
            l2 = expireTimeMillis;
            z = true;
        } else {
            str = shareCode;
            i = shareStatus;
            str2 = previewPath;
            str3 = coverUrl;
            l = uploadStartedAt;
            j = updateTimemillis;
            l2 = expireTimeMillis;
            z = false;
        }
        ShareTaskFailure failure = task.getFailure();
        if (task.getBackDialogShown() || (local != null && local.getBackDialogShown())) {
            z2 = true;
        }
        String templateId = task.getTemplateId();
        if (templateId != null) {
            str4 = templateId;
            shareTaskFailure = failure;
        } else if (local != null) {
            templateId = local.getTemplateId();
            str4 = templateId;
            shareTaskFailure = failure;
        } else {
            shareTaskFailure = failure;
            str4 = null;
        }
        String wfName = task.getWfName();
        String deviceMac = task.getDeviceMac();
        if (deviceMac == null) {
            deviceMac = local != null ? local.getDeviceMac() : null;
        }
        return new ShareTaskSnapshot(shareId, shareTaskStageY, str, i, str2, str3, l, j, l2, z, shareTaskFailure, z2, str4, wfName, deviceMac);
    }

    public final ShareTaskSnapshot D(LocalShareTask local) {
        return new ShareTaskSnapshot(local.getShareId(), u0(local.getShareStatus(), local.getShareCode(), local.getExpireTimeMillis()), local.getShareCode(), local.getShareStatus(), local.getLocalPreviewPath(), local.getCoverUrl(), Long.valueOf(local.getUploadStartedAt()), local.getUpdateTimemillis(), local.getExpireTimeMillis(), local.getViewedVersion() >= local.getUpdateTimemillis(), null, local.getBackDialogShown(), local.getTemplateId(), null, local.getDeviceMac());
    }

    public final List<ShareTaskSnapshot> E() {
        LocalShareTaskStore localShareTaskStore = localStore;
        if (localShareTaskStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localStore");
            localShareTaskStore = null;
        }
        List<LocalShareTask> listA = localShareTaskStore.a();
        HashMap map = new HashMap(listA.size() * 2);
        List<LocalShareTask> list = listA;
        for (LocalShareTask localShareTask : list) {
            map.put(Long.valueOf(localShareTask.getShareId()), localShareTask);
        }
        LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
        ArrayList arrayList = new ArrayList(linkedHashMap.size() + map.size());
        Collection<ActiveShareTask> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (ActiveShareTask activeShareTask : collectionValues) {
            TemplateShareTaskManager templateShareTaskManager = a;
            Intrinsics.checkNotNull(activeShareTask);
            arrayList.add(templateShareTaskManager.C(activeShareTask, (LocalShareTask) map.get(Long.valueOf(activeShareTask.getShareId()))));
        }
        for (LocalShareTask localShareTask2 : list) {
            if (!active.containsKey(Long.valueOf(localShareTask2.getShareId()))) {
                arrayList.add(a.D(localShareTask2));
            }
        }
        return arrayList;
    }

    public final void F(long shareId) {
        Job jobRemove;
        synchronized (lock) {
            jobRemove = pollJobs.remove(Long.valueOf(shareId));
        }
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
    }

    public final long G(long shareId) {
        Long l;
        int i = 0;
        while (i < 8 && (l = shareIdAliases.get(Long.valueOf(shareId))) != null) {
            long jLongValue = l.longValue();
            if (jLongValue == shareId) {
                break;
            }
            i++;
            shareId = jLongValue;
        }
        return shareId;
    }

    public final boolean H(long shareId, boolean force) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (lock) {
            HashMap<Long, Long> map = lastReconcileAt;
            Long l = map.get(Long.valueOf(shareId));
            long jLongValue = l != null ? l.longValue() : 0L;
            if (!force && jCurrentTimeMillis - jLongValue < BasicTooltipDefaults.TooltipDuration) {
                return false;
            }
            map.put(Long.valueOf(shareId), Long.valueOf(jCurrentTimeMillis));
            return true;
        }
    }

    public final void I(Collection<Long> shareIds) {
        Object objM4889constructorimpl;
        File file;
        if (shareIds.isEmpty()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            file = new File(context.getFilesDir(), "share_card");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (file.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : shareIds) {
                if (((Number) obj).longValue() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = CollectionsKt.distinct(arrayList).iterator();
            while (it.hasNext()) {
                new File(file, "preview_" + ((Number) it.next()).longValue() + ".png").delete();
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateShareTaskManager", "delete preview copies failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final void J() {
        List<Function0> list;
        Object objM4889constructorimpl;
        synchronized (lock) {
            _snapshots.setValue(a.E());
            list = CollectionsKt.toList(listeners);
            Unit unit = Unit.INSTANCE;
        }
        for (Function0 function0 : list) {
            try {
                Result.Companion companion = Result.INSTANCE;
                function0.invoke();
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateShareTaskManager", "snapshot listener failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final void K() {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Object objM4889constructorimpl3;
        Object objM4889constructorimpl4;
        if (localStore == null) {
            return;
        }
        s9i s9iVar = s9i.a;
        String strB = s9iVar.b();
        if (!s9iVar.c(strB) || Intrinsics.areEqual(ownerKey, strB)) {
            return;
        }
        synchronized (lock) {
            try {
                if (Intrinsics.areEqual(ownerKey, strB)) {
                    return;
                }
                boolean z = (ownerKey == null && active.isEmpty()) ? false : true;
                ownerKey = strB;
                Context context = null;
                if (z) {
                    active.clear();
                    shareIdAliases.clear();
                    Iterator<T> it = pollJobs.values().iterator();
                    while (it.hasNext()) {
                        Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                    }
                    pollJobs.clear();
                    detailShareId = null;
                    lastReconcileAt.clear();
                    serverBackDialogShown.clear();
                }
                Unit unit = Unit.INSTANCE;
                ArrayList arrayList = new ArrayList();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    LocalShareTaskStore localShareTaskStore = localStore;
                    if (localShareTaskStore == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localStore");
                        localShareTaskStore = null;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(localShareTaskStore.b());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    hnp.g("TemplateShareTaskManager", "clear other account tasks failed: " + thM4892exceptionOrNullimpl.getMessage());
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                List list = (List) objM4889constructorimpl;
                if (list != null) {
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Long.valueOf(((LocalShareTask) it2.next()).getShareId()));
                    }
                    arrayList.addAll(arrayList2);
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Context context2 = appContext;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    } else {
                        context = context2;
                    }
                    new TemplateShareSessionStore(context).c();
                    objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                if (thM4892exceptionOrNullimpl2 != null) {
                    hnp.g("TemplateShareTaskManager", "clear other account sessions failed: " + thM4892exceptionOrNullimpl2.getMessage());
                }
                if (z) {
                    try {
                        bei.a.a(true);
                        objM4889constructorimpl4 = Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th3));
                    }
                    Throwable thM4892exceptionOrNullimpl3 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl4);
                    if (thM4892exceptionOrNullimpl3 != null) {
                        hnp.g("TemplateShareTaskManager", "clear local share resources failed: " + thM4892exceptionOrNullimpl3.getMessage());
                    }
                    I(arrayList);
                } else {
                    try {
                        objM4889constructorimpl3 = Result.m4889constructorimpl(bei.a.i(true));
                    } catch (Throwable th4) {
                        Result.Companion companion6 = Result.INSTANCE;
                        objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th4));
                    }
                    Throwable thM4892exceptionOrNullimpl4 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl3);
                    if (thM4892exceptionOrNullimpl4 != null) {
                        hnp.g("TemplateShareTaskManager", "clear foreign account resources failed: " + thM4892exceptionOrNullimpl4.getMessage());
                    }
                    List listEmptyList = CollectionsKt.emptyList();
                    if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
                        objM4889constructorimpl3 = listEmptyList;
                    }
                    I(CollectionsKt.plus((Collection) arrayList, (Iterable) objM4889constructorimpl3));
                }
                if (z) {
                    J();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void L() {
        if (localStore == null) {
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            P(contextA);
        }
        K();
    }

    public final void M() {
        ArrayList arrayList;
        L();
        synchronized (lock) {
            try {
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                List<LocalShareTask> listA = localShareTaskStore.a();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listA) {
                    if (a.R((LocalShareTask) obj)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((LocalShareTask) it.next()).getShareId()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a.v0(((Number) it2.next()).longValue());
        }
    }

    @Nullable
    public final ActiveShareTask N(@NotNull String hash) {
        Object next;
        ActiveShareTask activeShareTask;
        Intrinsics.checkNotNullParameter(hash, "hash");
        L();
        synchronized (lock) {
            try {
                Collection<ActiveShareTask> collectionValues = active.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ActiveShareTask activeShareTask2 = (ActiveShareTask) next;
                    if (Intrinsics.areEqual(activeShareTask2.getContentHash(), hash) && !failedStages.contains(activeShareTask2.getStage())) {
                        break;
                    }
                }
                activeShareTask = (ActiveShareTask) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return activeShareTask;
    }

    @NotNull
    public final StateFlow<List<ShareTaskSnapshot>> O() {
        return snapshots;
    }

    public final void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            try {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                appContext = applicationContext;
                if (localStore == null) {
                    Context context2 = appContext;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context2 = null;
                    }
                    localStore = new LocalShareTaskStore(context2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        o0();
        q0();
        K();
        J();
    }

    public final boolean Q(long shareId) {
        boolean z;
        if (appForeground) {
            synchronized (lock) {
                Long l = detailShareId;
                long jG = a.G(shareId);
                if (l != null) {
                    if (l.longValue() == jG) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean R(LocalShareTask local) {
        return !local.isExpired() && u0(local.getShareStatus(), local.getShareCode(), local.getExpireTimeMillis()) == ShareTaskStage.REVIEWING;
    }

    public final boolean S(long shareId) {
        boolean zContains;
        if (shareId <= 0) {
            return false;
        }
        synchronized (lock) {
            zContains = serverBackDialogShown.contains(Long.valueOf(shareId));
        }
        return zContains;
    }

    @NotNull
    public final List<LocalShareTask> T() {
        L();
        LocalShareTaskStore localShareTaskStore = localStore;
        if (localShareTaskStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localStore");
            localShareTaskStore = null;
        }
        return localShareTaskStore.a();
    }

    public final void U() {
        Iterator it;
        L();
        synchronized (lock) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                for (LocalShareTask localShareTask : localShareTaskStore.a()) {
                    if (completedStatuses.contains(Integer.valueOf(localShareTask.getShareStatus())) && localShareTask.getViewedVersion() < localShareTask.getUpdateTimemillis()) {
                        LocalShareTaskStore localShareTaskStore2 = localStore;
                        if (localShareTaskStore2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("localStore");
                            localShareTaskStore2 = null;
                        }
                        Long lValueOf = Long.valueOf(localShareTask.getUpdateTimemillis());
                        if (lValueOf.longValue() <= 0) {
                            lValueOf = null;
                        }
                        localShareTaskStore2.g(LocalShareTask.copy$default(localShareTask, 0L, null, 0, null, null, null, null, 0, 0L, 0L, null, null, null, 0L, 0L, lValueOf != null ? lValueOf.longValue() : jCurrentTimeMillis, false, null, 229375, null));
                    }
                }
                Collection<ActiveShareTask> collectionValues = active.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator it2 = CollectionsKt.toList(collectionValues).iterator();
                while (it2.hasNext()) {
                    ActiveShareTask activeShareTask = (ActiveShareTask) it2.next();
                    if (failedStages.contains(activeShareTask.getStage())) {
                        it = it2;
                        active.put(Long.valueOf(activeShareTask.getShareId()), ActiveShareTask.b(activeShareTask, 0L, null, null, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, true, null, 50331647, null));
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        J();
    }

    public final void V(long shareId) {
        L();
        synchronized (lock) {
            try {
                long jG = a.G(shareId);
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                localShareTaskStore.i(jG, new Function1() { // from class: com.oplus.aiunit.vision.b1n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemplateShareTaskManager.W((LocalShareTask) obj);
                    }
                });
                LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(jG));
                if (activeShareTask != null) {
                    linkedHashMap.put(Long.valueOf(jG), ActiveShareTask.b(activeShareTask, 0L, null, null, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, true, false, null, 58720255, null));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        J();
    }

    public final void X(long shareId) {
        if (shareId <= 0) {
            return;
        }
        synchronized (lock) {
            serverBackDialogShown.add(Long.valueOf(shareId));
        }
    }

    public final void Y(long shareId, final long now) {
        LocalShareTaskStore localShareTaskStore = localStore;
        if (localShareTaskStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localStore");
            localShareTaskStore = null;
        }
        localShareTaskStore.i(shareId, new Function1() { // from class: com.oplus.aiunit.vision.z0n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateShareTaskManager.a0(now, (LocalShareTask) obj);
            }
        });
        LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
        ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(shareId));
        if (activeShareTask != null) {
            linkedHashMap.put(Long.valueOf(shareId), ActiveShareTask.b(activeShareTask, 0L, null, null, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, true, null, 50331647, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(ActiveShareTask task, ShareCreateResp resp) {
        LinkedHashMap<Long, ActiveShareTask> linkedHashMap;
        boolean z;
        ActiveShareTask activeShareTask;
        String shareCode;
        TemplateShareSession templateShareSession;
        Object objM4889constructorimpl;
        L();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(resp.getShareId());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : task.getShareId();
        Object obj = lock;
        synchronized (obj) {
            linkedHashMap = active;
            if (!linkedHashMap.containsKey(Long.valueOf(task.getShareId()))) {
                z = linkedHashMap.containsKey(Long.valueOf(jLongValue));
            }
        }
        if (!z) {
            hnp.d("TemplateShareTaskManager", "create finished for removed task shareId=" + task.getShareId());
            return;
        }
        boolean z2 = Q(jLongValue) || (jLongValue != task.getShareId() && Q(task.getShareId()));
        synchronized (obj) {
            activeShareTask = linkedHashMap.get(Long.valueOf(task.getShareId()));
            if (activeShareTask == null) {
                activeShareTask = linkedHashMap.get(Long.valueOf(jLongValue));
                if (activeShareTask == null) {
                    activeShareTask = task;
                }
            }
        }
        String shareCode2 = resp.getShareCode();
        if (shareCode2 == null || (shareCode = StringsKt.trim((CharSequence) shareCode2).toString()) == null) {
            shareCode = activeShareTask.getShareCode();
        } else {
            if (shareCode.length() <= 0) {
                shareCode = null;
            }
            if (shareCode == null) {
            }
        }
        String previewPath = activeShareTask.getPreviewPath();
        bei.a.j(new bei.Entry(jLongValue, activeShareTask.getPackageDirPath(), activeShareTask.getPackageName(), activeShareTask.getTemplateId(), activeShareTask.getConfigFileName(), 0L, activeShareTask.getPerShareDir(), null, Opcodes.IF_ICMPNE, null));
        ShareTaskStage shareTaskStageU0 = u0(resp.getShareStatus(), shareCode, null);
        synchronized (obj) {
            try {
                ActiveShareTask activeShareTask2 = linkedHashMap.get(Long.valueOf(jLongValue));
                ActiveShareTask activeShareTask3 = (activeShareTask2 == null && (activeShareTask2 = linkedHashMap.get(Long.valueOf(task.getShareId()))) == null) ? activeShareTask : activeShareTask2;
                boolean z3 = activeShareTask3.getViewed() || (z2 || a.Q(jLongValue));
                boolean backDialogShown = activeShareTask3.getBackDialogShown();
                int shareStatus = resp.getShareStatus();
                String contentHash = activeShareTask3.getContentHash();
                String templateId = activeShareTask3.getTemplateId();
                String str = shareCode;
                String packageName = activeShareTask3.getPackageName();
                String deviceMac = activeShareTask3.getDeviceMac();
                int shareDays = activeShareTask3.getShareDays();
                long createdAt = activeShareTask3.getCreatedAt();
                Long uploadStartedAt = activeShareTask3.getUploadStartedAt();
                LocalShareTask localShareTask = new LocalShareTask(jLongValue, str, shareStatus, contentHash, templateId, packageName, deviceMac, shareDays, jCurrentTimeMillis, jCurrentTimeMillis, null, null, previewPath, createdAt, uploadStartedAt != null ? uploadStartedAt.longValue() : jCurrentTimeMillis, z3 ? jCurrentTimeMillis : 0L, backDialogShown, null, 131072, null);
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                localShareTaskStore.g(localShareTask);
                templateShareSession = new TemplateShareSession(activeShareTask3.getTemplateId(), activeShareTask3.getPackageName(), activeShareTask3.getDeviceMac(), jLongValue, str, resp.getShareStatus(), activeShareTask3.getContentHash(), jCurrentTimeMillis, jCurrentTimeMillis, null, 512, null);
                if (task.getShareId() != jLongValue) {
                    linkedHashMap.remove(Long.valueOf(task.getShareId()));
                    shareIdAliases.put(Long.valueOf(task.getShareId()), Long.valueOf(jLongValue));
                    Long l = detailShareId;
                    long shareId = task.getShareId();
                    if (l != null && l.longValue() == shareId) {
                        detailShareId = Long.valueOf(jLongValue);
                    }
                }
                Long lValueOf2 = Long.valueOf(jLongValue);
                Long uploadStartedAt2 = activeShareTask3.getUploadStartedAt();
                linkedHashMap.put(lValueOf2, ActiveShareTask.b(activeShareTask3, jLongValue, null, shareTaskStageU0, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, Long.valueOf(uploadStartedAt2 != null ? uploadStartedAt2.longValue() : jCurrentTimeMillis), null, backDialogShown, z3, null, 35651578, null));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            new TemplateShareSessionStore(context).g(templateShareSession);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateShareTaskManager", "save share session failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        J();
        int i = a.$EnumSwitchMapping$0[shareTaskStageU0.ordinal()];
        if (i == 1) {
            v0(jLongValue);
        } else {
            if (i != 2) {
                return;
            }
            j0(jLongValue);
        }
    }

    public final void c0(long shareId) {
        synchronized (lock) {
            try {
                long jG = a.G(shareId);
                Long l = detailShareId;
                if (l != null && l.longValue() == jG) {
                    detailShareId = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d0(long shareId) {
        long jG;
        boolean z;
        boolean z2;
        L();
        synchronized (lock) {
            try {
                TemplateShareTaskManager templateShareTaskManager = a;
                jG = templateShareTaskManager.G(shareId);
                detailShareId = Long.valueOf(jG);
                LocalShareTaskStore localShareTaskStore = localStore;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                LocalShareTask localShareTaskC = localShareTaskStore.c(jG);
                ActiveShareTask activeShareTask = active.get(Long.valueOf(jG));
                z = true;
                if ((localShareTaskC == null || !completedStatuses.contains(Integer.valueOf(localShareTaskC.getShareStatus()))) && (activeShareTask == null || !failedStages.contains(activeShareTask.getStage()))) {
                    z2 = false;
                } else {
                    Z(templateShareTaskManager, jG, 0L, 2, null);
                    z2 = true;
                }
                if (localShareTaskC == null || !templateShareTaskManager.R(localShareTaskC)) {
                    if (!pollJobs.containsKey(Long.valueOf(jG))) {
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            J();
        }
        if (z) {
            v0(jG);
        }
        l0(this, jG, false, 2, null);
    }

    public final void e0(ActiveShareTask task, ShareTaskFailure failure, Throwable error) {
        hnp.b("TemplateShareTaskManager", "share " + failure.name() + " failed shareId=" + task.getShareId() + ": " + error.getMessage());
        ShareTaskFailure shareTaskFailure = ShareTaskFailure.UPLOAD;
        if (failure == shareTaskFailure) {
            new File(task.getZipPath()).delete();
        }
        synchronized (lock) {
            try {
                LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(task.getShareId()));
                if (activeShareTask == null) {
                    return;
                }
                linkedHashMap.put(Long.valueOf(task.getShareId()), ActiveShareTask.b(activeShareTask, 0L, null, failure == shareTaskFailure ? ShareTaskStage.UPLOAD_FAILED : ShareTaskStage.CREATE_FAILED, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, failure, false, activeShareTask.getViewed() || a.Q(task.getShareId()), null, 46137339, null));
                Unit unit = Unit.INSTANCE;
                J();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(long oldShareId, @NotNull ShareCreateResp resp) {
        LocalShareTask localShareTaskC;
        ActiveShareTask activeShareTask;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        bei.Entry aVarC;
        String str;
        String packageName;
        String str2;
        String configFileName;
        String absolutePath;
        File file;
        File parentFile;
        Intrinsics.checkNotNullParameter(resp, "resp");
        L();
        Long lValueOf = Long.valueOf(resp.getShareId());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (lock) {
                try {
                    LocalShareTaskStore localShareTaskStore = localStore;
                    if (localShareTaskStore == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localStore");
                        localShareTaskStore = null;
                    }
                    localShareTaskC = localShareTaskStore.c(oldShareId);
                    LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                    activeShareTask = linkedHashMap.get(Long.valueOf(oldShareId));
                    LocalShareTaskStore localShareTaskStore2 = localStore;
                    if (localShareTaskStore2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localStore");
                        localShareTaskStore2 = null;
                    }
                    localShareTaskStore2.i(oldShareId, new Function1() { // from class: com.oplus.aiunit.vision.c1n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TemplateShareTaskManager.g0((LocalShareTask) obj);
                        }
                    });
                    if (activeShareTask != null) {
                        linkedHashMap.remove(Long.valueOf(oldShareId));
                        shareIdAliases.put(Long.valueOf(oldShareId), lValueOf);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ActiveShareTask activeShareTask2 = activeShareTask;
            if (localShareTaskC != null) {
                LocalShareTaskStore localShareTaskStore3 = localStore;
                if (localShareTaskStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore3 = null;
                }
                String shareCode = resp.getShareCode();
                if (shareCode == null) {
                    shareCode = localShareTaskC.getShareCode();
                }
                localShareTaskStore3.g(LocalShareTask.copy$default(localShareTaskC, jLongValue, shareCode, resp.getShareStatus(), null, null, null, null, 0, jCurrentTimeMillis, jCurrentTimeMillis, null, null, null, 0L, jCurrentTimeMillis, 0L, false, null, 145656, null));
            } else if (activeShareTask2 != null) {
                LocalShareTaskStore localShareTaskStore4 = localStore;
                if (localShareTaskStore4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore4 = null;
                }
                localShareTaskStore4.g(new LocalShareTask(jLongValue, resp.getShareCode(), resp.getShareStatus(), activeShareTask2.getContentHash(), activeShareTask2.getTemplateId(), activeShareTask2.getPackageName(), activeShareTask2.getDeviceMac(), activeShareTask2.getShareDays(), jCurrentTimeMillis, jCurrentTimeMillis, null, null, activeShareTask2.getPreviewPath(), jCurrentTimeMillis, jCurrentTimeMillis, 0L, false, activeShareTask2.getAccountKey(), 98304, null));
            } else {
                hnp.d("TemplateShareTaskManager", "reshare tracked as server-only newShareId=" + jLongValue + " old=" + oldShareId);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Context context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                try {
                    new TemplateShareSessionStore(context).h(oldShareId, jLongValue, resp.getShareCode(), resp.getShareStatus(), jCurrentTimeMillis);
                    jLongValue = jLongValue;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    jLongValue = jLongValue;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    bei beiVar = bei.a;
                    aVarC = beiVar.c(oldShareId);
                    if (aVarC == null) {
                        if (activeShareTask2 == null) {
                        }
                    }
                    if (str != null) {
                        if (aVarC != null) {
                            if (activeShareTask2 == null) {
                            }
                            if (packageName == null) {
                            }
                            String str3 = packageName;
                            if (aVarC == null) {
                                if (fileC == null) {
                                    if (aVarC == null) {
                                        if (activeShareTask2 == null) {
                                        }
                                    }
                                }
                            } else {
                                if (fileC == null) {
                                }
                            }
                        }
                    }
                    J();
                    if (u0(resp.getShareStatus(), resp.getShareCode(), null) != ShareTaskStage.REVIEWING) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateShareTaskManager", "update session share failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
            bei beiVar2 = bei.a;
            aVarC = beiVar2.c(oldShareId);
            if (aVarC == null && (packageDirPath = aVarC.getOverrideRootDir()) != null) {
                str = packageDirPath;
            } else if (activeShareTask2 == null) {
                String packageDirPath = activeShareTask2.getPackageDirPath();
                str = packageDirPath;
            } else {
                str = null;
            }
            if (str != null && !StringsKt.isBlank(str)) {
                if (aVarC != null || (packageName = aVarC.getPackageName()) == null) {
                    packageName = activeShareTask2 == null ? activeShareTask2.getPackageName() : null;
                    if (packageName == null) {
                        packageName = "";
                    }
                }
                String str32 = packageName;
                File fileC = ((!(aVarC == null && aVarC.getPerShareDir()) && (activeShareTask2 == null || !activeShareTask2.getPerShareDir())) || StringsKt.isBlank(str32) || (parentFile = (file = new File(str)).getParentFile()) == null) ? null : h0n.a.c(file, parentFile, str32, jLongValue);
                String str4 = (fileC == null || (absolutePath = fileC.getAbsolutePath()) == null) ? str : absolutePath;
                if (aVarC == null && (templateId = aVarC.getTemplateId()) != null) {
                    str2 = templateId;
                    if (aVarC == null) {
                    }
                } else if (activeShareTask2 == null) {
                    String templateId = activeShareTask2.getTemplateId();
                    str2 = templateId;
                    if (aVarC == null || (configFileName = aVarC.getConfigFileName()) == null) {
                        configFileName = activeShareTask2 == null ? activeShareTask2.getConfigFileName() : null;
                        if (configFileName == null) {
                            configFileName = "";
                        }
                    }
                    beiVar2.j(new bei.Entry(jLongValue, str4, str32, str2, configFileName, jCurrentTimeMillis, fileC != null, null, 128, null));
                } else {
                    str2 = null;
                    if (aVarC == null) {
                        if (activeShareTask2 == null) {
                        }
                        if (configFileName == null) {
                        }
                        beiVar2.j(new bei.Entry(jLongValue, str4, str32, str2, configFileName, jCurrentTimeMillis, fileC != null, null, 128, null));
                    }
                }
            }
            J();
            if (u0(resp.getShareStatus(), resp.getShareCode(), null) != ShareTaskStage.REVIEWING) {
                v0(jLongValue);
            }
        }
    }

    public final void h0(ActiveShareTask task) {
        L();
        File parentFile = new File(task.getPackageDirPath()).getParentFile();
        if (parentFile != null) {
            String absolutePath = parentFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            qom.e(absolutePath, task.getPackageName());
        }
        synchronized (lock) {
            LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
            ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(task.getShareId()));
            if (activeShareTask != null) {
                ActiveShareTask activeShareTaskB = ActiveShareTask.b(activeShareTask, 0L, null, ShareTaskStage.CREATING, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, false, null, 62914555, null);
                linkedHashMap.put(Long.valueOf(task.getShareId()), activeShareTaskB);
                J();
                actionRepository.a(activeShareTaskB.getCreateReq()).y(pz8.b("wf_share_create")).b(new b(activeShareTaskB), new c(activeShareTaskB));
                return;
            }
            hnp.d("TemplateShareTaskManager", "upload finished for removed task shareId=" + task.getShareId());
        }
    }

    public final ShareStatusResp i0(long shareId) {
        ShareStatusResp shareStatusRespC = statusRepository.a(shareId).z(10000L, TimeUnit.MILLISECONDS).c();
        Intrinsics.checkNotNullExpressionValue(shareStatusRespC, "blockingGet(...)");
        return shareStatusRespC;
    }

    public final void j0(long shareId) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TemplateShareTaskManager$queryStatusOnce$1(shareId, null), 3, null);
    }

    public final void k0(long shareId, boolean force) {
        long jG;
        L();
        synchronized (lock) {
            jG = a.G(shareId);
        }
        ShareTaskSnapshot shareTaskSnapshotT0 = t0(jG);
        if (shareTaskSnapshotT0 == null || failedStages.contains(shareTaskSnapshotT0.getStage()) || uploadingStages.contains(shareTaskSnapshotT0.getStage()) || !H(jG, force)) {
            return;
        }
        j0(jG);
    }

    public final void m0(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        L();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TemplateShareTaskManager$refreshActiveTasks$1(reason, null), 3, null);
    }

    public final void n0(@NotNull ActiveShareTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        L();
        String strB = ownerKey;
        if (strB == null) {
            strB = s9i.a.b();
        }
        synchronized (lock) {
            LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
            Long lValueOf = Long.valueOf(task.getShareId());
            String accountKey = task.getAccountKey();
            linkedHashMap.put(lValueOf, ActiveShareTask.b(task, 0L, null, null, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, false, accountKey == null ? strB : accountKey, 33554431, null));
            Unit unit = Unit.INSTANCE;
        }
        J();
    }

    public final void o0() {
        synchronized (lock) {
            if (appLifecycleRegistered) {
                return;
            }
            appLifecycleRegistered = true;
            Unit unit = Unit.INSTANCE;
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.a1n
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateShareTaskManager.p0();
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
        }
    }

    public final void q0() {
        Object objM4889constructorimpl;
        Context context = appContext;
        Unit unit = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        synchronized (lock) {
            if (networkCallbackRegistered) {
                return;
            }
            networkCallbackRegistered = true;
            Unit unit2 = Unit.INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                if (connectivityManager != null) {
                    connectivityManager.registerDefaultNetworkCallback(new d());
                    unit = Unit.INSTANCE;
                }
                objM4889constructorimpl = Result.m4889constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateShareTaskManager", "register network callback failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final void r0(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (lock) {
            listeners.remove(listener);
        }
    }

    public final void s0(boolean visible) {
        synchronized (lock) {
            hostVisible = visible;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    public final ShareTaskSnapshot t0(long shareId) {
        ShareTaskSnapshot shareTaskSnapshotD;
        L();
        synchronized (lock) {
            try {
                TemplateShareTaskManager templateShareTaskManager = a;
                long jG = templateShareTaskManager.G(shareId);
                LocalShareTaskStore localShareTaskStore = localStore;
                shareTaskSnapshotD = null;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                LocalShareTask localShareTaskC = localShareTaskStore.c(jG);
                ActiveShareTask activeShareTask = active.get(Long.valueOf(jG));
                if (activeShareTask != null) {
                    shareTaskSnapshotD = templateShareTaskManager.C(activeShareTask, localShareTaskC);
                } else if (localShareTaskC != null) {
                    shareTaskSnapshotD = templateShareTaskManager.D(localShareTaskC);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return shareTaskSnapshotD;
    }

    @Nullable
    public final ActiveShareTask u(@NotNull String packageName) {
        ActiveShareTask activeShareTask;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        L();
        Object obj = null;
        if (StringsKt.isBlank(packageName)) {
            return null;
        }
        synchronized (lock) {
            try {
                Collection<ActiveShareTask> collectionValues = active.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (Object obj2 : collectionValues) {
                    ActiveShareTask activeShareTask2 = (ActiveShareTask) obj2;
                    if (Intrinsics.areEqual(activeShareTask2.getPackageName(), packageName) && uploadingStages.contains(activeShareTask2.getStage())) {
                        obj = obj2;
                    }
                }
                activeShareTask = (ActiveShareTask) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return activeShareTask;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareTaskStage u0(int status, String code, Long expireTimeMillis) {
        ShareTaskStage shareTaskStage;
        boolean zA = zai.a(code);
        if (status == 0) {
            shareTaskStage = zA ? ShareTaskStage.SHARING : ShareTaskStage.REVIEWING;
        } else if (status == 1) {
            shareTaskStage = ShareTaskStage.PAUSED;
        } else if (status == 2) {
            shareTaskStage = ShareTaskStage.OFFLINE;
        } else if (status == 3) {
            shareTaskStage = ShareTaskStage.REVIEWING;
        } else if (status == 4) {
            shareTaskStage = ShareTaskStage.AUDIT_REJECTED;
        } else if (status != 5) {
            shareTaskStage = ShareTaskStage.REVIEWING;
        }
        return y(shareTaskStage, expireTimeMillis);
    }

    public final void v(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (lock) {
            listeners.add(listener);
        }
    }

    public final void v0(long shareId) {
        Job jobPut;
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, CoroutineStart.LAZY, new TemplateShareTaskManager$startPolling$job$1(shareId, null), 1, null);
        synchronized (lock) {
            jobPut = pollJobs.put(Long.valueOf(shareId), jobLaunch$default);
        }
        if (jobPut != null) {
            Job.DefaultImpls.cancel$default(jobPut, (CancellationException) null, 1, (Object) null);
        }
        jobLaunch$default.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(long shareId, final int targetStatus) {
        TemplateShareTaskManager templateShareTaskManager;
        long jG;
        Context context;
        long j;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        TemplateShareTaskManager templateShareTaskManager2;
        L();
        Object obj = lock;
        synchronized (obj) {
            templateShareTaskManager = a;
            jG = templateShareTaskManager.G(shareId);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (obj) {
            try {
                LocalShareTaskStore localShareTaskStore = localStore;
                context = null;
                if (localShareTaskStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore = null;
                }
                localShareTaskStore.i(jG, new Function1() { // from class: com.oplus.aiunit.vision.d1n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TemplateShareTaskManager.x(targetStatus, jCurrentTimeMillis, (LocalShareTask) obj2);
                    }
                });
                LocalShareTaskStore localShareTaskStore2 = localStore;
                if (localShareTaskStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore2 = null;
                }
                LocalShareTask localShareTaskC = localShareTaskStore2.c(jG);
                String shareCode = localShareTaskC != null ? localShareTaskC.getShareCode() : null;
                LocalShareTaskStore localShareTaskStore3 = localStore;
                if (localShareTaskStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localStore");
                    localShareTaskStore3 = null;
                }
                LocalShareTask localShareTaskC2 = localShareTaskStore3.c(jG);
                Long expireTimeMillis = localShareTaskC2 != null ? localShareTaskC2.getExpireTimeMillis() : null;
                LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(jG));
                if (activeShareTask != null) {
                    linkedHashMap.put(Long.valueOf(jG), ActiveShareTask.b(activeShareTask, 0L, null, templateShareTaskManager.u0(targetStatus, shareCode, expireTimeMillis), null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, activeShareTask.getViewed() || targetStatus == 1, null, 50331643, null));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context2 = appContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
            } else {
                context = context2;
            }
            j = jG;
            try {
                new TemplateShareSessionStore(context).i(j, targetStatus, jCurrentTimeMillis);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (targetStatus != 1) {
                }
                templateShareTaskManager2.J();
            }
        } catch (Throwable th3) {
            th = th3;
            j = jG;
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateShareTaskManager", "update session status failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (targetStatus != 1) {
            templateShareTaskManager2 = this;
            templateShareTaskManager2.F(j);
        } else {
            templateShareTaskManager2 = this;
        }
        templateShareTaskManager2.J();
    }

    public final void w0(long shareId) {
        L();
        synchronized (lock) {
            long jG = a.G(shareId);
            LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
            ActiveShareTask activeShareTask = linkedHashMap.get(Long.valueOf(jG));
            if (activeShareTask == null) {
                return;
            }
            if (activeShareTask.getStage() != ShareTaskStage.PRESIGNED) {
                return;
            }
            ActiveShareTask activeShareTaskB = ActiveShareTask.b(activeShareTask, 0L, null, ShareTaskStage.UPLOADING, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, Long.valueOf(System.currentTimeMillis()), null, false, false, null, 65011707, null);
            linkedHashMap.put(Long.valueOf(jG), activeShareTaskB);
            J();
            uploader.l(new TemplateSharePreSignSession(activeShareTaskB.getShareId(), activeShareTaskB.getShareCode(), activeShareTaskB.getUploadUrl(), activeShareTaskB.getOcsUrl(), activeShareTaskB.getPreUploadId(), activeShareTaskB.getZipPath(), "fullPackage.zip", activeShareTaskB.getFileSize(), activeShareTaskB.getContentMd5Base64(), 0L, 512, null)).y(pz8.b("wf_share_upload")).b(new e(activeShareTaskB), new f(activeShareTaskB));
        }
    }

    public final void x0() {
        L();
        synchronized (lock) {
            _snapshots.setValue(a.E());
            Unit unit = Unit.INSTANCE;
        }
    }

    public final ShareTaskStage y(ShareTaskStage stage, Long expireTimeMillis) {
        return ((stage == ShareTaskStage.SHARING || stage == ShareTaskStage.PAUSED) && zbi.b(expireTimeMillis)) ? ShareTaskStage.EXPIRED : stage;
    }

    public final void z(@NotNull List<ShareStatusResp> statuses) {
        boolean z;
        ShareTaskStage shareTaskStage;
        Intrinsics.checkNotNullParameter(statuses, "statuses");
        L();
        if (statuses.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (lock) {
            try {
                z = false;
                for (ShareStatusResp shareStatusResp : statuses) {
                    Long shareId = shareStatusResp.getShareId();
                    if (shareId != null) {
                        LocalShareTaskStore localShareTaskStore = null;
                        if (shareId.longValue() <= 0) {
                            shareId = null;
                        }
                        if (shareId != null) {
                            long jLongValue = shareId.longValue();
                            LocalShareTaskStore localShareTaskStore2 = localStore;
                            if (localShareTaskStore2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("localStore");
                                localShareTaskStore2 = null;
                            }
                            LocalShareTask localShareTaskC = localShareTaskStore2.c(jLongValue);
                            if (localShareTaskC != null) {
                                TemplateShareTaskManager templateShareTaskManager = a;
                                if (templateShareTaskManager.u0(localShareTaskC.getShareStatus(), localShareTaskC.getShareCode(), localShareTaskC.getExpireTimeMillis()) == ShareTaskStage.REVIEWING) {
                                    String shareCode = shareStatusResp.getShareCode();
                                    if (shareCode == null) {
                                        shareCode = localShareTaskC.getShareCode();
                                    }
                                    String str = shareCode;
                                    Long expireTimemillis = shareStatusResp.getExpireTimemillis();
                                    if (expireTimemillis == null) {
                                        expireTimemillis = localShareTaskC.getExpireTimeMillis();
                                    }
                                    ShareTaskStage shareTaskStageU0 = templateShareTaskManager.u0(shareStatusResp.getShareStatus(), str, expireTimemillis);
                                    if (terminalStages.contains(shareTaskStageU0)) {
                                        Long updateTimemillis = shareStatusResp.getUpdateTimemillis();
                                        long jLongValue2 = updateTimemillis != null ? updateTimemillis.longValue() : jCurrentTimeMillis;
                                        LocalShareTaskStore localShareTaskStore3 = localStore;
                                        if (localShareTaskStore3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("localStore");
                                        } else {
                                            localShareTaskStore = localShareTaskStore3;
                                        }
                                        int shareStatus = shareStatusResp.getShareStatus();
                                        String coverUrl = shareStatusResp.getCoverUrl();
                                        if (coverUrl == null) {
                                            coverUrl = localShareTaskC.getCoverUrl();
                                        }
                                        localShareTaskStore.g(LocalShareTask.copy$default(localShareTaskC, 0L, str, shareStatus, null, null, null, null, 0, 0L, jLongValue2, expireTimemillis, coverUrl, null, 0L, 0L, jLongValue2, false, null, 225785, null));
                                        LinkedHashMap<Long, ActiveShareTask> linkedHashMap = active;
                                        ActiveShareTask activeShareTask = linkedHashMap.get(shareId);
                                        if (activeShareTask != null) {
                                            shareTaskStage = shareTaskStageU0;
                                            linkedHashMap.put(shareId, ActiveShareTask.b(activeShareTask, 0L, null, shareTaskStageU0, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, 0L, null, 0L, null, null, false, true, null, 46137339, null));
                                        } else {
                                            shareTaskStage = shareTaskStageU0;
                                        }
                                        if (!pollableStages.contains(shareTaskStage)) {
                                            templateShareTaskManager.F(jLongValue);
                                        }
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            J();
        }
    }
}
